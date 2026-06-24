package com.example.demo.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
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

    private final HttpClient httpClient = HttpClient.newHttpClient();

    public String chat(List<Map<String, String>> messages) {
        try {
            StringBuilder json = new StringBuilder();
            json.append("{\"model\":\"").append(model).append("\",\"messages\":[");
            json.append("{\"role\":\"system\",\"content\":\"").append(escapeJson(SYSTEM_PROMPT)).append("\"}");
            for (Map<String, String> m : messages) {
                json.append(",{\"role\":\"").append(m.get("role")).append("\",");
                json.append("\"content\":\"").append(escapeJson(m.get("content"))).append("\"}");
            }
            json.append("],\"stream\":false}");
            String jsonBody = json.toString();

            log.info("Zhipu request: {}", jsonBody.substring(0, Math.min(200, jsonBody.length())));

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(apiUrl))
                    .header("Content-Type", "application/json; charset=utf-8")
                    .header("Authorization", "Bearer " + apiKey)
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody, StandardCharsets.UTF_8))
                    .build();

            HttpResponse<String> response = httpClient.send(request,
                    HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));

            String body = response.body();
            log.info("Zhipu response status: {}, body: {}", response.statusCode(), body);

            if (response.statusCode() == 200) {
                int contentStart = body.indexOf("\"content\":\"");
                if (contentStart > 0) {
                    int valueStart = contentStart + 11;
                    StringBuilder content = new StringBuilder();
                    for (int i = valueStart; i < body.length(); i++) {
                        char c = body.charAt(i);
                        if (c == '\\' && i + 1 < body.length()) {
                            char next = body.charAt(i + 1);
                            switch (next) {
                                case 'n': content.append('\n'); i++; break;
                                case 'r': content.append('\r'); i++; break;
                                case 't': content.append('\t'); i++; break;
                                case '"': content.append('"'); i++; break;
                                case '\\': content.append('\\'); i++; break;
                                case 'u':
                                    if (i + 5 < body.length()) {
                                        int codePoint = Integer.parseInt(body.substring(i + 2, i + 6), 16);
                                        content.append((char) codePoint);
                                        i += 5;
                                    }
                                    break;
                                default: content.append(c);
                            }
                        } else if (c == '"') {
                            break;
                        } else {
                            content.append(c);
                        }
                    }
                    return content.toString();
                }
                return body;
            }
            return "";
        } catch (Exception e) {
            log.error("智谱AI调用失败", e);
            return "抱歉，AI暂时无法回复，请稍后再试\n\n错误信息：" + e.getMessage();
        }
    }

    private String escapeJson(String s) {
        if (s == null) return "";
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '\\': sb.append("\\\\"); break;
                case '\"': sb.append("\\\""); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                default: sb.append(c);
            }
        }
        return sb.toString();
    }
}
