package com.example.demo.config;

import com.example.demo.entity.*;
import com.example.demo.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PoiRepository poiRepository;
    private final CommentRepository commentRepository;
    private final CommunityRepository communityRepository;
    private final TripRepository tripRepository;
    private final RouteRepository routeRepository;
    private final ChatMessageRepository chatMessageRepository;

    @Override
    public void run(String... args) {
        if (userRepository.count() > 0) return;

        initUsers();
        initPois();
        initComments();
        initCommunities();
        initTrips();
        initRoutes();
        initChatMessages();
    }

    private void initUsers() {
        User user = new User();
        user.setNickName("旅行者小张");
        user.setAvatar("https://picsum.photos/seed/myavatar/200/200");
        user.setLevel(5);
        user.setLevelText("探索等级 Lv.5");
        user.setRouteCount(12);
        user.setFavoriteCount(48);
        user.setPreferenceCount(156);
        user.setPhone("138****8888");
        user.setToken("mock_token_init");
        user.setIsLoggedIn(true);
        userRepository.save(user);
    }

    private void initPois() {
        savePoi("鼓浪屿", "户外/风光", 4.8, 128,
                "国家5A级景区，万国建筑博览会。",
                "多数游客认为鼓浪屿建筑风格独特，适合拍照打卡。岛上无机动车，非常安静，但建议避开节假日高峰期，体验感更佳。",
                "全天开放", "免费(船票35元)", "轮渡码头登船", "厦门景点TOP 1",
                24.4483, 118.065,
                "[\"https://picsum.photos/seed/gulangyu1/750/560\",\"https://picsum.photos/seed/gulangyu2/750/560\",\"https://picsum.photos/seed/gulangyu3/750/560\"]",
                "mountain", "#4ECDC4", false);

        savePoi("曾厝垵", "美食/文创", 4.5, 96,
                "中国最文艺渔村，美食与文创的天堂。",
                "曾厝垵是厦门最具文艺气息的渔村，汇聚了各地小吃和手工艺品。建议傍晚前往，可以看日落，夜市氛围更好。",
                "全天开放", "免费", "公交29/47路", "厦门景点TOP 3",
                24.4367, 118.089,
                "[\"https://picsum.photos/seed/zengcuoan1/750/560\",\"https://picsum.photos/seed/zengcuoan2/750/560\"]",
                "camera", "#FF9F43", false);

        savePoi("沙坡尾", "美食/文艺", 4.6, 78,
                "厦门发源地，文艺与美食的碰撞。",
                "沙坡尾是厦门最古老的渔港，如今已成为文艺青年聚集地。推荐午后到访，逛逛独立书店和咖啡馆，傍晚可以看渔船归港。",
                "全天开放", "免费", "公交71/86路", "厦门景点TOP 5",
                24.4417, 118.079,
                "[\"https://picsum.photos/seed/shapowei1/750/560\",\"https://picsum.photos/seed/shapowei2/750/560\"]",
                "silverware-fork-knife", "#4ECDC4", false);

        savePoi("厦门大学", "人文/校园", 4.7, 156,
                "中国最美大学之一，芙蓉湖与芙蓉隧道。",
                "厦门大学被誉为中国最美大学，芙蓉湖和芙蓉隧道是必打卡点。需提前预约入校，建议工作日前往避开人流。",
                "需预约", "免费", "公交1/15路", "厦门景点TOP 2",
                24.4397, 118.087,
                "[\"https://picsum.photos/seed/xmu1/750/560\",\"https://picsum.photos/seed/xmu2/750/560\"]",
                "school", "#4ECDC4", true);

        savePoi("南普陀寺", "宗教/文化", 4.5, 89,
                "千年古刹，闽南佛教圣地。",
                "南普陀寺是厦门最著名的佛教寺院，香火旺盛。可以爬后山五老峰看厦门全景，寺内素饼非常有名。",
                "08:00-17:00", "免费", "公交1/15路", "厦门景点TOP 4",
                24.438, 118.09,
                "[\"https://picsum.photos/seed/nanputuo1/750/560\"]",
                "temple-buddhist", "#FF9F43", false);

        savePoi("环岛路", "户外/骑行", 4.6, 67,
                "最美海岸线骑行路线。",
                "环岛路是厦门最美的海岸线，适合骑行和散步。推荐从白城沙滩出发到黄厝沙滩，沿途风景绝美。",
                "全天开放", "免费", "公交29路", "厦门景点TOP 6",
                24.434, 118.095,
                "[\"https://picsum.photos/seed/huandao1/750/560\"]",
                "bike", "#4ECDC4", false);
    }

    private void savePoi(String name, String category, double rating, int commentCount,
                         String description, String aiSummary, String openTime, String ticketPrice,
                         String traffic, String topRank, double latitude, double longitude,
                         String images, String iconType, String markerColor, boolean isFavorite) {
        Poi poi = new Poi();
        poi.setName(name);
        poi.setCategory(category);
        poi.setRating(rating);
        poi.setCommentCount(commentCount);
        poi.setDescription(description);
        poi.setAiSummary(aiSummary);
        poi.setOpenTime(openTime);
        poi.setTicketPrice(ticketPrice);
        poi.setTraffic(traffic);
        poi.setTopRank(topRank);
        poi.setLatitude(latitude);
        poi.setLongitude(longitude);
        poi.setImages(images);
        poi.setIconType(iconType);
        poi.setMarkerColor(markerColor);
        poi.setIsFavorite(isFavorite);
        poiRepository.save(poi);
    }

    private void initComments() {
        saveComment(1L, "爱旅行的小王", "https://picsum.photos/seed/user1/100/100", 5,
                "真的太美了！每一条巷子都很有味道，八卦楼一定要去，拍照绝绝子！",
                "[\"https://picsum.photos/seed/comment1a/200/200\",\"https://picsum.photos/seed/comment1b/200/200\"]",
                56, false, "2024-05-10", "[]");

        saveComment(1L, "摄影师老王", "https://picsum.photos/seed/user2/100/100", 4,
                "建筑风格独特，很适合拍照。就是节假日人太多了，建议工作日去。",
                "[\"https://picsum.photos/seed/comment2a/200/200\"]",
                32, true, "2024-05-08",
                "[{\"id\":201,\"userName\":\"旅行达人小李\",\"content\":\"同意！工作日去体验感好很多\",\"createTime\":\"2024-05-09\"}]");

        saveComment(1L, "吃货日记", "https://picsum.photos/seed/user3/100/100", 5,
                "岛上的小吃太丰富了！鱼丸汤和沙茶面必吃，推荐龙头路的那家老店。",
                "[]", 28, false, "2024-05-06", "[]");

        saveComment(1L, "文艺小清新", "https://picsum.photos/seed/user4/100/100", 4,
                "在鼓浪屿漫步真的太治愈了，每一栋建筑都有故事。推荐日落时分去日光岩，风景绝美！",
                "[\"https://picsum.photos/seed/comment4a/200/200\",\"https://picsum.photos/seed/comment4b/200/200\",\"https://picsum.photos/seed/comment4c/200/200\"]",
                45, false, "2024-05-04", "[]");

        saveComment(1L, "户外探险家", "https://picsum.photos/seed/user5/100/100", 5,
                "岛上没有机动车，空气特别好，适合慢慢走慢慢看。建议至少安排半天时间。",
                "[]", 19, false, "2024-05-02", "[]");
    }

    private void saveComment(Long poiId, String userName, String avatar, int rating,
                             String content, String images, int likeCount, boolean isLiked,
                             String createTime, String replies) {
        Comment comment = new Comment();
        comment.setPoiId(poiId);
        comment.setUserName(userName);
        comment.setAvatar(avatar);
        comment.setRating(rating);
        comment.setContent(content);
        comment.setImages(images);
        comment.setLikeCount(likeCount);
        comment.setIsLiked(isLiked);
        comment.setCreateTime(createTime);
        comment.setReplies(replies);
        commentRepository.save(comment);
    }

    private void initCommunities() {
        saveCommunity("厦门鼓浪屿一日游攻略🏝️美哭了", "https://picsum.photos/seed/community1/400/300",
                "旅行达人小李", "https://picsum.photos/seed/avatar1/100/100", 1200, 88,
                "linear-gradient(135deg, #FF9F43, #FF6B6B)", "推荐");

        saveCommunity("厦门大学拍照机位合集📸", "https://picsum.photos/seed/community2/400/300",
                "摄影师老王", "https://picsum.photos/seed/avatar2/100/100", 856, 42,
                "linear-gradient(135deg, #4ECDC4, #44B09E)", "拍照");

        saveCommunity("八市海鲜市场必吃榜💯", "https://picsum.photos/seed/community3/400/300",
                "吃货日记", "https://picsum.photos/seed/avatar3/100/100", 2100, 156,
                "linear-gradient(135deg, #667eea, #764ba2)", "美食");

        saveCommunity("环岛路骑行路线分享🚴", "https://picsum.photos/seed/community4/400/300",
                "户外探险家", "https://picsum.photos/seed/avatar4/100/100", 634, 28,
                "linear-gradient(135deg, #f093fb, #f5576c)", "户外");

        saveCommunity("沙坡尾文艺小店探店🎨", "https://picsum.photos/seed/community5/400/300",
                "文艺小清新", "https://picsum.photos/seed/avatar5/100/100", 967, 53,
                "linear-gradient(135deg, #43e97b, #38f9d7)", "文艺");

        saveCommunity("厦门亲子游3日路线👶", "https://picsum.photos/seed/community6/400/300",
                "小太阳麻麻", "https://picsum.photos/seed/avatar6/100/100", 1500, 112,
                "linear-gradient(135deg, #fa709a, #fee140)", "亲子");
    }

    private void saveCommunity(String title, String cover, String userName, String avatar,
                               int likeCount, int commentCount, String gradient, String tag) {
        Community community = new Community();
        community.setTitle(title);
        community.setCover(cover);
        community.setUserName(userName);
        community.setAvatar(avatar);
        community.setLikeCount(likeCount);
        community.setCommentCount(commentCount);
        community.setGradient(gradient);
        community.setTag(tag);
        communityRepository.save(community);
    }

    private void initTrips() {
        saveTrip(1L, "厦门文艺3日游", "https://picsum.photos/seed/trip1/400/300", 3, 8, "2024-05-10", "completed");
        saveTrip(1L, "厦门亲子周末游", "https://picsum.photos/seed/trip2/400/300", 2, 5, "2024-05-08", "planned");
        saveTrip(1L, "厦门美食之旅", "https://picsum.photos/seed/trip3/400/300", 1, 4, "2024-05-05", "planned");
    }

    private void saveTrip(Long userId, String name, String cover, int days, int poiCount,
                          String createTime, String status) {
        Trip trip = new Trip();
        trip.setUserId(userId);
        trip.setName(name);
        trip.setCover(cover);
        trip.setDays(days);
        trip.setPoiCount(poiCount);
        trip.setCreateTime(createTime);
        trip.setStatus(status);
        tripRepository.save(trip);
    }

    private void initRoutes() {
        Route route1 = new Route();
        route1.setName("文艺·美食3日游");
        route1.setColor("#4ECDC4");
        route1.setPois("[1,4,5,3,2,6]");
        route1.setDays("[{\"day\":1,\"title\":\"第一天\",\"items\":[\"鼓浪屿\",\"中山路步行街\",\"八市海鲜市场\"]},{\"day\":2,\"title\":\"第二天\",\"items\":[\"厦门大学\",\"南普陀寺\",\"沙坡尾\"]},{\"day\":3,\"title\":\"第三天\",\"items\":[\"曾厝垵\",\"环岛路骑行\",\"黄厝沙滩\"]}]");
        routeRepository.save(route1);

        Route route2 = new Route();
        route2.setName("亲子·休闲3日游");
        route2.setColor("#FF9F43");
        route2.setPois("[1,4,6,2]");
        route2.setDays("[{\"day\":1,\"title\":\"第一天\",\"items\":[\"鼓浪屿\",\"中山路步行街\"]},{\"day\":2,\"title\":\"第二天\",\"items\":[\"厦门大学\",\"环岛路骑行\"]},{\"day\":3,\"title\":\"第三天\",\"items\":[\"曾厝垵\",\"黄厝沙滩\"]}]");
        routeRepository.save(route2);
    }

    private void initChatMessages() {
        ChatMessage msg1 = new ChatMessage();
        msg1.setUserId(1L);
        msg1.setRole("assistant");
        msg1.setContent("你好！我是你的AI旅游助手。请问你想去哪里旅行？");
        msg1.setTimestamp(System.currentTimeMillis() - 60000);
        msg1.setIsStreaming(false);
        chatMessageRepository.save(msg1);

        ChatMessage msg2 = new ChatMessage();
        msg2.setUserId(1L);
        msg2.setRole("user");
        msg2.setContent("我想去厦门玩3天，喜欢拍照和美食");
        msg2.setTimestamp(System.currentTimeMillis() - 50000);
        msg2.setIsStreaming(false);
        chatMessageRepository.save(msg2);

        ChatMessage msg3 = new ChatMessage();
        msg3.setUserId(1L);
        msg3.setRole("assistant");
        msg3.setContent("根据您的偏好，我为您规划了一条【文艺·美食】3日游路线👇\n\n第一天：鼓浪屿 → 中山路步行街 → 八市海鲜市场\n第二天：厦门大学 → 南普陀寺 → 沙坡尾\n第三天：曾厝垵 → 环岛路骑行 → 黄厝沙滩");
        msg3.setTimestamp(System.currentTimeMillis() - 40000);
        msg3.setIsStreaming(false);
        chatMessageRepository.save(msg3);
    }
}
