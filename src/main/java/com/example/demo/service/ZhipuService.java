package com.example.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ZhipuService {

    @Value("${zhipu.api.key}")
    private String apiKey;

    @Value("${zhipu.api.url}")
    private String apiUrl;

    @Value("${zhipu.model}")
    private String model;

    private static final String SYSTEM_PROMPT = "你是\"智旅AI\"，一个专业的旅游规划助手。你的职责是：\n" +
            "1. 根据用户的需求，推荐旅游目的地、景点、美食\n" +
            "2. 帮助用户规划旅行路线和行程安排\n" +
            "3. 提供旅游攻略、交通建议、住宿推荐\n" +
            "4. 回答与旅游相关的问题\n\n" +
            "回答要求：\n" +
            "- 回答简洁实用，重点突出\n" +
            "- 推荐景点时附带简要说明\n" +
            "- 行程规划按天排列，清晰明了\n" +
            "- 语气友好热情，像朋友一样交流";

    public SseEmitter streamChat(List<Map<String, String>> messages) {
        SseEmitter emitter = new SseEmitter(120000L);

        new Thread(() -> {
            try {
                List<Map<String, String>> allMessages = new ArrayList<>();
                allMessages.add(Map.of("role", "system", "content", SYSTEM_PROMPT));
                allMessages.addAll(messages);

                Map<String, Object> requestBody = new HashMap<>();
                requestBody.put("model", model);
                requestBody.put("messages", allMessages);
                requestBody.put("stream", true);

                String jsonBody = toJson(requestBody);

                HttpURLConnection connection = (HttpURLConnection) URI.create(apiUrl).toURL().openConnection();
                connection.setRequestMethod("POST");
                connection.setRequestProperty("Content-Type", "application/json");
                connection.setRequestProperty("Authorization", "Bearer " + apiKey);
                connection.setDoOutput(true);

                try (OutputStream os = connection.getOutputStream()) {
                    os.write(jsonBody.getBytes(StandardCharsets.UTF_8));
                }

                StringBuilder fullText = new StringBuilder();
                try (BufferedReader reader = new BufferedReader(
                        new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        String trimmed = line.trim();
                        if (!trimmed.startsWith("data:")) continue;

                        String data = trimmed.substring(5).trim();
                        if ("[DONE]".equals(data)) {
                            emitter.send(SseEmitter.event().name("done").data("[DONE]"));
                            break;
                        }

                        try {
                            Map<String, Object> parsed = parseSimpleJson(data);
                            @SuppressWarnings("unchecked")
                            List<Map<String, Object>> choices = (List<Map<String, Object>>) parsed.get("choices");
                            if (choices != null && !choices.isEmpty()) {
                                Map<String, Object> choice = choices.get(0);
                                @SuppressWarnings("unchecked")
                                Map<String, Object> delta = (Map<String, Object>) choice.get("delta");
                                if (delta != null && delta.get("content") != null) {
                                    String content = (String) delta.get("content");
                                    fullText.append(content);
                                    emitter.send(SseEmitter.event().name("message").data(content));
                                }
                            }
                        } catch (Exception e) {
                            // skip invalid JSON
                        }
                    }
                }

                emitter.complete();
            } catch (Exception e) {
                emitter.completeWithError(e);
            }
        }).start();

        return emitter;
    }

    public String chat(List<Map<String, String>> messages) {
        try {
            List<Map<String, String>> allMessages = new ArrayList<>();
            allMessages.add(Map.of("role", "system", "content", SYSTEM_PROMPT));
            allMessages.addAll(messages);

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", model);
            requestBody.put("messages", allMessages);
            requestBody.put("stream", false);

            String jsonBody = toJson(requestBody);

            HttpURLConnection connection = (HttpURLConnection) URI.create(apiUrl).toURL().openConnection();
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Content-Type", "application/json");
            connection.setRequestProperty("Authorization", "Bearer " + apiKey);
            connection.setDoOutput(true);

            try (OutputStream os = connection.getOutputStream()) {
                os.write(jsonBody.getBytes(StandardCharsets.UTF_8));
            }

            StringBuilder response = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
            }

            Map<String, Object> parsed = parseSimpleJson(response.toString());
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> choices = (List<Map<String, Object>>) parsed.get("choices");
            if (choices != null && !choices.isEmpty()) {
                Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
                if (message != null) {
                    return (String) message.get("content");
                }
            }
            return "";
        } catch (Exception e) {
            return "抱歉，AI暂时无法回复，请稍后再试";
        }
    }

    private String toJson(Map<String, Object> map) {
        StringBuilder sb = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (!first) sb.append(",");
            first = false;
            sb.append("\"").append(entry.getKey()).append("\":");
            Object value = entry.getValue();
            if (value instanceof String) {
                sb.append("\"").append(escapeJson((String) value)).append("\"");
            } else if (value instanceof Boolean) {
                sb.append(value);
            } else if (value instanceof Number) {
                sb.append(value);
            } else if (value instanceof List) {
                sb.append(listToJson((List<?>) value));
            } else if (value instanceof Map) {
                sb.append(toJson((Map<String, Object>) value));
            }
        }
        sb.append("}");
        return sb.toString();
    }

    @SuppressWarnings("unchecked")
    private String listToJson(List<?> list) {
        StringBuilder sb = new StringBuilder("[");
        boolean first = true;
        for (Object item : list) {
            if (!first) sb.append(",");
            first = false;
            if (item instanceof Map) {
                sb.append(toJson((Map<String, Object>) item));
            } else if (item instanceof String) {
                sb.append("\"").append(escapeJson((String) item)).append("\"");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    private String escapeJson(String s) {
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }

    private Map<String, Object> parseSimpleJson(String json) {
        Map<String, Object> result = new HashMap<>();
        json = json.trim();
        if (json.startsWith("{") && json.endsWith("}")) {
            json = json.substring(1, json.length() - 1);
            parseKeyValuePairs(json, result);
        }
        return result;
    }

    private void parseKeyValuePairs(String json, Map<String, Object> result) {
        int i = 0;
        while (i < json.length()) {
            while (i < json.length() && json.charAt(i) == ' ') i++;
            if (i >= json.length() || json.charAt(i) != '"') break;
            i++;
            int keyStart = i;
            while (i < json.length() && json.charAt(i) != '"') {
                if (json.charAt(i) == '\\') i++;
                i++;
            }
            String key = unescapeJson(json.substring(keyStart, i));
            i++;
            while (i < json.length() && json.charAt(i) != ':') i++;
            i++;
            while (i < json.length() && json.charAt(i) == ' ') i++;

            if (i >= json.length()) break;

            char c = json.charAt(i);
            if (c == '"') {
                i++;
                int valStart = i;
                while (i < json.length() && json.charAt(i) != '"') {
                    if (json.charAt(i) == '\\') i++;
                    i++;
                }
                result.put(key, unescapeJson(json.substring(valStart, i)));
                i++;
            } else if (c == '[' || c == '{') {
                int depth = 0;
                int valStart = i;
                while (i < json.length()) {
                    if (json.charAt(i) == '"' && (i == 0 || json.charAt(i - 1) != '\\')) {
                        i++;
                        while (i < json.length() && (json.charAt(i) != '"' || json.charAt(i - 1) == '\\')) i++;
                    }
                    if (json.charAt(i) == '[' || json.charAt(i) == '{') depth++;
                    if (json.charAt(i) == ']' || json.charAt(i) == '}') depth--;
                    i++;
                    if (depth == 0) break;
                }
                String valueStr = json.substring(valStart, i);
                if (c == '[') {
                    result.put(key, parseSimpleArray(valueStr));
                } else {
                    result.put(key, parseSimpleJson(valueStr));
                }
            } else if (Character.isDigit(c) || c == '-') {
                int valStart = i;
                while (i < json.length() && json.charAt(i) != ',' && json.charAt(i) != '}') i++;
                String numStr = json.substring(valStart, i).trim();
                if (numStr.contains(".")) {
                    result.put(key, Double.parseDouble(numStr));
                } else {
                    result.put(key, Long.parseLong(numStr));
                }
            } else if (json.substring(i).startsWith("true")) {
                result.put(key, true);
                i += 4;
            } else if (json.substring(i).startsWith("false")) {
                result.put(key, false);
                i += 5;
            } else if (json.substring(i).startsWith("null")) {
                result.put(key, null);
                i += 4;
            }

            while (i < json.length() && json.charAt(i) != ',') i++;
            i++;
        }
    }

    private List<Object> parseSimpleArray(String json) {
        List<Object> result = new ArrayList<>();
        json = json.trim();
        if (json.startsWith("[") && json.endsWith("]")) {
            json = json.substring(1, json.length() - 1).trim();
            if (json.isEmpty()) return result;

            int i = 0;
            while (i < json.length()) {
                while (i < json.length() && json.charAt(i) == ' ') i++;
                if (i >= json.length()) break;

                char c = json.charAt(i);
                if (c == '{') {
                    int depth = 0;
                    int start = i;
                    while (i < json.length()) {
                        if (json.charAt(i) == '"') {
                            i++;
                            while (i < json.length() && (json.charAt(i) != '"' || json.charAt(i - 1) == '\\')) i++;
                        }
                        if (json.charAt(i) == '{') depth++;
                        if (json.charAt(i) == '}') depth--;
                        i++;
                        if (depth == 0) break;
                    }
                    result.add(parseSimpleJson(json.substring(start, i)));
                } else if (c == '"') {
                    i++;
                    int start = i;
                    while (i < json.length() && json.charAt(i) != '"') {
                        if (json.charAt(i) == '\\') i++;
                        i++;
                    }
                    result.add(unescapeJson(json.substring(start, i)));
                    i++;
                } else if (c == '[') {
                    int depth = 0;
                    int start = i;
                    while (i < json.length()) {
                        if (json.charAt(i) == '[') depth++;
                        if (json.charAt(i) == ']') depth--;
                        i++;
                        if (depth == 0) break;
                    }
                    result.add(parseSimpleArray(json.substring(start, i)));
                } else {
                    int start = i;
                    while (i < json.length() && json.charAt(i) != ',') i++;
                    String val = json.substring(start, i).trim();
                    if (val.equals("true")) result.add(true);
                    else if (val.equals("false")) result.add(false);
                    else if (val.equals("null")) result.add(null);
                    else if (val.contains(".")) result.add(Double.parseDouble(val));
                    else try { result.add(Long.parseLong(val)); } catch (NumberFormatException e) { result.add(val); }
                }
                while (i < json.length() && json.charAt(i) != ',') i++;
                i++;
            }
        }
        return result;
    }

    private String unescapeJson(String s) {
        return s.replace("\\\"", "\"")
                .replace("\\\\", "\\")
                .replace("\\n", "\n")
                .replace("\\r", "\r")
                .replace("\\t", "\t");
    }
}
