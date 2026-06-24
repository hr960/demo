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

    // ==================== POI 数据 ====================
    private void initPois() {
        // ── 厦门 (6个) ──
        savePoi("鼓浪屿", "户外/风光", 4.8, 128,
                "国家5A级景区，万国建筑博览会。", "多数游客认为鼓浪屿建筑风格独特，适合拍照打卡。",
                "全天开放", "免费(船票35元)", "轮渡码头登船", "厦门景点TOP 1",
                24.4483, 118.065, "mountain", "#4ECDC4", false, "厦门",
                imgs("gulangyu", 3));
        savePoi("曾厝垵", "美食/文创", 4.5, 96,
                "中国最文艺渔村，美食与文创的天堂。", "曾厝垵汇聚了各地小吃和手工艺品，傍晚可看日落。",
                "全天开放", "免费", "公交29/47路", "厦门景点TOP 3",
                24.4367, 118.089, "camera", "#FF9F43", false, "厦门",
                imgs("zengcuoan", 2));
        savePoi("沙坡尾", "美食/文艺", 4.6, 78,
                "厦门发源地，文艺与美食的碰撞。", "沙坡尾是厦门最古老的渔港，适合午后逛独立书店和咖啡馆。",
                "全天开放", "免费", "公交71/86路", "厦门景点TOP 5",
                24.4417, 118.079, "silverware-fork-knife", "#4ECDC4", false, "厦门",
                imgs("shapowei", 2));
        savePoi("厦门大学", "人文/校园", 4.7, 156,
                "中国最美大学之一，芙蓉湖与芙蓉隧道。", "芙蓉湖和芙蓉隧道是必打卡点，需提前预约入校。",
                "需预约", "免费", "公交1/15路", "厦门景点TOP 2",
                24.4397, 118.087, "school", "#4ECDC4", true, "厦门",
                imgs("xmu", 2));
        savePoi("南普陀寺", "宗教/文化", 4.5, 89,
                "千年古刹，闽南佛教圣地。", "可以爬后山五老峰看厦门全景，寺内素饼非常有名。",
                "08:00-17:00", "免费", "公交1/15路", "厦门景点TOP 4",
                24.438, 118.09, "temple-buddhist", "#FF9F43", false, "厦门",
                imgs("nanputuo", 1));
        savePoi("环岛路", "户外/骑行", 4.6, 67,
                "最美海岸线骑行路线。", "从白城沙滩到黄厝沙滩，沿途风景绝美。",
                "全天开放", "免费", "公交29路", "厦门景点TOP 6",
                24.434, 118.095, "bike", "#4ECDC4", false, "厦门",
                imgs("huandao", 1));

        // ── 北京 (5个) ──
        savePoi("故宫", "人文/历史", 4.9, 256,
                "世界最大的古代宫殿建筑群。", "建议提前预约，从午门进神武门出，至少需要半天。",
                "08:30-17:00", "60元", "地铁1号线天安门东", "北京景点TOP 1",
                39.916, 116.397, "castle", "#E74C3C", true, "北京",
                imgs("gugong", 2));
        savePoi("长城（八达岭）", "户外/历史", 4.7, 198,
                "世界文化遗产，不到长城非好汉。", "建议早出发避开人流，穿运动鞋，北线风景更好。",
                "06:30-18:00", "40元", "公交877路", "北京景点TOP 2",
                40.357, 116.017, "mountain", "#4ECDC4", false, "北京",
                imgs("greatwall", 1));
        savePoi("颐和园", "园林/历史", 4.7, 145,
                "中国现存最大的皇家园林。", "昆明湖和万寿山是核心景区，建议安排半天游览。",
                "06:30-18:00", "30元", "地铁4号线北宫门", "北京景点TOP 3",
                39.999, 116.275, "flower", "#27AE60", false, "北京",
                imgs("summerpalace", 2));
        savePoi("天坛", "历史/建筑", 4.6, 112,
                "明清皇帝祭天场所，标志性蓝瓦建筑。", "祈年殿是必打卡地，回音壁和三音石很有趣。",
                "06:00-21:00", "15元", "地铁5号线天坛东门", "北京景点TOP 5",
                39.882, 116.407, "temple-buddhist", "#667eea", false, "北京",
                imgs("tiantan", 1));
        savePoi("南锣鼓巷", "美食/文艺", 4.4, 89,
                "北京最古老的胡同街区，文艺小店聚集地。", "适合慢逛吃小吃，推荐尝试老北京炸酱面和豆汁。",
                "全天开放", "免费", "地铁6号线南锣鼓巷", "北京景点TOP 7",
                39.937, 116.404, "camera", "#FF9F43", false, "北京",
                imgs("nanluoguxiang", 1));

        // ── 成都 (4个) ──
        savePoi("宽窄巷子", "美食/文化", 4.6, 134,
                "成都最具代表性的历史文化街区。", "宽巷子看老成都，窄巷子品慢生活，井巷子吃美食。",
                "全天开放", "免费", "地铁4号线宽窄巷子", "成都景点TOP 1",
                30.666, 104.054, "camera", "#FF9F43", true, "成都",
                imgs("kuanzhai", 2));
        savePoi("锦里古街", "美食/民俗", 4.5, 112,
                "仿古商业街，成都民俗文化汇集地。", "晚上灯笼亮起特别有氛围，三大炮和糖油果子必尝。",
                "全天开放", "免费", "公交1/57路", "成都景点TOP 3",
                30.645, 104.048, "silverware-fork-knife", "#E74C3C", false, "成都",
                imgs("jinli", 1));
        savePoi("熊猫基地", "自然/亲子", 4.8, 198,
                "近距离看大熊猫的最佳地点。", "建议上午9点前到，熊猫最活跃的时候在喂食时间。",
                "07:30-18:00", "55元", "地铁3号线熊猫大道站", "成都景点TOP 2",
                30.735, 104.145, "nature", "#27AE60", true, "成都",
                imgs("panda", 2));
        savePoi("青城山", "自然/人文", 4.6, 120,
                "道教名山，青城天下幽。", "前山问道后山观景，建议安排一整天深度游。",
                "08:00-17:30", "90元", "城际列车青城山站", "成都景点TOP 4",
                30.899, 103.571, "mountain", "#27AE60", false, "成都",
                imgs("qingcheng", 1));

        // ── 上海 (4个) ──
        savePoi("外滩", "风光/都市", 4.8, 210,
                "上海最具标志性的城市名片。", "建议傍晚前往，浦江两岸灯光亮起时最为壮观。",
                "全天开放", "免费", "地铁2号线南京东路", "上海景点TOP 1",
                31.240, 121.490, "camera", "#4ECDC4", true, "上海",
                imgs("waitan", 2));
        savePoi("豫园", "园林/美食", 4.5, 123,
                "上海最具江南韵味的古典园林。", "九曲桥和湖心亭是绝佳拍照点，附近城隍庙小吃值得一试。",
                "08:30-17:00", "40元", "地铁10号线豫园站", "上海景点TOP 3",
                31.229, 121.492, "flower", "#E74C3C", false, "上海",
                imgs("yuyuan", 1));
        savePoi("迪士尼乐园", "游乐园/亲子", 4.7, 320,
                "中国内地首座迪士尼主题乐园。", "建议提前下载APP抢FP，创极速光轮必玩。",
                "08:00-21:30", "399元起", "地铁11号线迪士尼站", "上海景点TOP 2",
                31.144, 121.660, "castle", "#667eea", false, "上海",
                imgs("disney", 1));
        savePoi("东方明珠", "地标/观光", 4.5, 186,
                "上海地标建筑，俯瞰浦江两岸。", "透明观光走廊很刺激，建议晴天傍晚登塔看日落。",
                "08:00-21:30", "180元", "地铁2号线陆家嘴站", "上海景点TOP 4",
                31.240, 121.500, "castle", "#E74C3C", false, "上海",
                imgs("dongfangmingzhu", 1));

        // ── 杭州 (4个) ──
        savePoi("西湖", "风光/自然", 4.8, 267,
                "世界文化遗产，杭州最著名的景点。", "建议骑行环湖，断桥残雪和苏堤春晓是经典打卡地。",
                "全天开放", "免费", "地铁1号线龙翔桥", "杭州景点TOP 1",
                30.243, 120.147, "mountain", "#4ECDC4", true, "杭州",
                imgs("westlake", 2));
        savePoi("灵隐寺", "宗教/自然", 4.6, 145,
                "中国十大古刹之一，飞来峰石刻世界闻名。", "建议上午前往，人少安静，可以感受禅意氛围。",
                "07:00-18:00", "75元", "公交7路", "杭州景点TOP 3",
                30.243, 120.098, "temple-buddhist", "#FF9F43", false, "杭州",
                imgs("lingyin", 1));
        savePoi("宋城", "演艺/亲子", 4.5, 98,
                "大型宋代文化主题公园，宋城千古情必看。", "宋城千古情演出非常震撼，建议买套票。",
                "09:00-21:00", "300元起", "公交308/189路", "杭州景点TOP 5",
                30.173, 120.053, "castle", "#667eea", false, "杭州",
                imgs("songcheng", 1));
        savePoi("雷峰塔", "历史/文化", 4.5, 134,
                "白娘子传说所在地，登塔俯瞰西湖。", "塔顶是拍西湖全景的最佳机位，塔内展品也很丰富。",
                "08:00-17:30", "40元", "公交4/12路", "杭州景点TOP 4",
                30.233, 120.148, "castle", "#FF9F43", false, "杭州",
                imgs("leifengta", 1));

        // ── 南京 (3个) ──
        savePoi("中山陵", "人文/历史", 4.7, 189,
                "孙中山先生陵寝，气势恢宏。", "392级台阶寓意深远，登顶可俯瞰整个紫金山。",
                "08:30-17:00", "免费", "地铁2号线苜蓿园站", "南京景点TOP 1",
                32.048, 118.848, "mountain", "#667eea", true, "南京",
                imgs("zhongshanling", 2));
        savePoi("夫子庙", "美食/文化", 4.5, 156,
                "南京历史文化地标，秦淮河畔繁华地。", "夜游秦淮河必体验，鸭血粉丝汤和盐水鸭不可错过。",
                "全天开放", "免费", "地铁3号线夫子庙站", "南京景点TOP 2",
                32.023, 118.789, "camera", "#E74C3C", false, "南京",
                imgs("fuzimiao", 2));
        savePoi("明孝陵", "历史/古迹", 4.6, 112,
                "明太祖朱元璋陵墓，世界文化遗产。", "神道石刻群气势磅礴，秋季石象路最美。",
                "06:30-18:00", "70元", "地铁2号线苜蓿园站", "南京景点TOP 3",
                32.055, 118.840, "castle", "#E74C3C", false, "南京",
                imgs("mingxiaoling", 1));

        // ── 西安 (3个) ──
        savePoi("兵马俑", "历史/古迹", 4.8, 312,
                "世界第八大奇迹，秦始皇陵陪葬坑。", "规模震撼人心，建议请讲解了解兵马俑背后的故事。",
                "08:30-17:00", "120元", "公交游5路", "西安景点TOP 1",
                34.385, 109.273, "castle", "#E74C3C", true, "西安",
                imgs("bingmayong", 3));
        savePoi("大雁塔", "历史/宗教", 4.6, 198,
                "唐代玄奘法师译经处，西安标志建筑。", "晚上音乐喷泉非常壮观，大慈恩寺也值得一逛。",
                "08:00-17:30", "50元", "地铁3号线大雁塔站", "西安景点TOP 2",
                34.220, 108.959, "temple-buddhist", "#FF9F43", false, "西安",
                imgs("dayanta", 2));
        savePoi("回民街", "美食/民俗", 4.5, 234,
                "西安小吃第一街，烟火气十足。", "肉夹馍、羊肉泡馍、biangbiang面必尝，晚上更热闹。",
                "全天开放", "免费", "地铁2号线钟楼站", "西安景点TOP 3",
                34.264, 108.943, "silverware-fork-knife", "#E74C3C", false, "西安",
                imgs("huiminjie", 2));

        // ── 重庆 (3个) ──
        savePoi("洪崖洞", "地标/夜景", 4.7, 267,
                "千与千寻同款吊脚楼，重庆最美夜景。", "建议晚上亮灯后去，从千厮门大桥拍摄角度最佳。",
                "全天开放", "免费", "地铁1号线小什字站", "重庆景点TOP 1",
                29.564, 106.583, "camera", "#FF9F43", true, "重庆",
                imgs("hongyadong", 2));
        savePoi("磁器口", "古镇/美食", 4.4, 178,
                "千年古镇，重庆民俗文化缩影。", "陈麻花是必买特产，古镇茶馆可以看川剧变脸。",
                "全天开放", "免费", "地铁1号线磁器口站", "重庆景点TOP 3",
                29.581, 106.444, "silverware-fork-knife", "#E74C3C", false, "重庆",
                imgs("ciqikou", 2));
        savePoi("解放碑", "购物/地标", 4.5, 145,
                "重庆CBD核心，抗战胜利纪念碑。", "周边商圈繁华，是重庆的时尚与历史交汇地。",
                "全天开放", "免费", "地铁1号线较场口站", "重庆景点TOP 5",
                29.558, 106.575, "castle", "#4ECDC4", false, "重庆",
                imgs("jiefangbei", 1));

        // ── 广州 (3个) ──
        savePoi("广州塔", "地标/观光", 4.6, 234,
                "广州地标小蛮腰，600米高空俯瞰全城。", "摩天轮和极速云霄很刺激，夜景日落都出片。",
                "09:00-22:30", "150元起", "地铁3号线广州塔站", "广州景点TOP 1",
                23.106, 113.324, "castle", "#667eea", true, "广州",
                imgs("guangzhouta", 2));
        savePoi("长隆欢乐世界", "游乐园/亲子", 4.7, 289,
                "国内顶级主题乐园，适合全家出游。", "垂直过山车和十环过山车非常刺激，水上乐园夏天必去。",
                "09:30-18:00", "250元", "地铁3号线汉溪长隆站", "广州景点TOP 2",
                23.004, 113.325, "castle", "#FF9F43", false, "广州",
                imgs("changlong", 1));
        savePoi("沙面", "建筑/文艺", 4.5, 123,
                "欧陆风情建筑群，广州最美街区。", "适合拍照散步，路边咖啡馆很有氛围。",
                "全天开放", "免费", "地铁6号线文化公园站", "广州景点TOP 4",
                23.110, 113.240, "camera", "#4ECDC4", false, "广州",
                imgs("shamian", 2));

        // ── 深圳 (3个) ──
        savePoi("世界之窗", "主题公园", 4.4, 198,
                "微缩世界景观，一天看遍全球。", "晚上有大型歌舞表演，埃菲尔铁塔灯光秀很不错。",
                "09:00-22:30", "220元", "地铁1号线世界之窗站", "深圳景点TOP 1",
                22.537, 113.975, "castle", "#4ECDC4", false, "深圳",
                imgs("shijiezhichuang", 2));
        savePoi("欢乐谷", "游乐园", 4.5, 167,
                "深圳最大的主题游乐园。", "雪域雄鹰过山车很出名，玛雅水公园夏天开放。",
                "09:30-21:00", "230元", "地铁1号线世界之窗站", "深圳景点TOP 3",
                22.542, 113.979, "castle", "#FF9F43", false, "深圳",
                imgs("huanlegu", 1));
        savePoi("深圳湾公园", "自然/休闲", 4.6, 156,
                "13公里滨海长廊，城市与自然交融。", "骑行或跑步都很舒服，对面可以看到香港元朗。",
                "全天开放", "免费", "地铁9号线深圳湾公园站", "深圳景点TOP 2",
                22.515, 113.949, "bike", "#27AE60", false, "深圳",
                imgs("shenzhenwan", 1));

        // ── 武汉 (3个) ──
        savePoi("黄鹤楼", "历史/地标", 4.6, 198,
                "天下江山第一楼，武汉城市名片。", "登楼远眺长江大桥，崔颢题诗李白搁笔典故在此。",
                "08:00-17:00", "70元", "公交10/61路", "武汉景点TOP 1",
                30.545, 114.305, "castle", "#E74C3C", true, "武汉",
                imgs("huanghelou", 2));
        savePoi("东湖", "自然/休闲", 4.6, 145,
                "中国最大城中湖，比西湖大6倍。", "绿道骑行非常惬意，春季樱花季美不胜收。",
                "全天开放", "免费", "地铁8号线梨园站", "武汉景点TOP 2",
                30.558, 114.372, "flower", "#27AE60", false, "武汉",
                imgs("donghu", 2));
        savePoi("户部巷", "美食/小吃", 4.4, 167,
                "武汉小吃第一巷，过早文化集中地。", "热干面、三鲜豆皮、面窝是武汉过早三件套。",
                "全天开放", "免费", "公交11/514路", "武汉景点TOP 5",
                30.547, 114.294, "silverware-fork-knife", "#FF9F43", false, "武汉",
                imgs("hubuxiang", 1));

        // ── 长沙 (3个) ──
        savePoi("橘子洲", "自然/人文", 4.6, 189,
                "湘江明珠，毛主席青年雕像所在地。", "周末烟花表演非常震撼（夏季），建议坐小火车游览。",
                "全天开放", "免费", "地铁2号线橘子洲站", "长沙景点TOP 1",
                28.195, 112.962, "mountain", "#27AE60", true, "长沙",
                imgs("juzizhou", 2));
        savePoi("岳麓山", "自然/人文", 4.5, 145,
                "南岳衡山72峰之尾，千年学府所在地。", "爱晚亭是必打卡点，秋季枫叶红遍山。",
                "全天开放", "免费", "公交132/202路", "长沙景点TOP 2",
                28.184, 112.932, "mountain", "#27AE60", false, "长沙",
                imgs("yuelushan", 1));
        savePoi("太平街", "美食/文化", 4.5, 178,
                "长沙最热闹的美食步行街。", "臭豆腐、糖油粑粑、口味虾，长沙夜生活从这里开始。",
                "全天开放", "免费", "地铁1号线黄兴广场站", "长沙景点TOP 3",
                28.194, 112.973, "silverware-fork-knife", "#E74C3C", false, "长沙",
                imgs("taipingjie", 2));

        // ── 昆明 (3个) ──
        savePoi("石林", "自然/地质", 4.6, 178,
                "世界自然遗产，喀斯特地貌奇观。", "阿诗玛的传说让石林更有魅力，建议请导游讲解。",
                "07:00-18:00", "175元", "昆明东部客运站大巴", "昆明景点TOP 1",
                24.826, 103.325, "mountain", "#4ECDC4", true, "昆明",
                imgs("shilin", 2));
        savePoi("滇池", "自然/风光", 4.5, 156,
                "云南最大淡水湖，高原明珠。", "冬季红嘴鸥过冬是独特风景，西山龙门俯瞰滇池最佳。",
                "全天开放", "免费", "公交24/44路", "昆明景点TOP 2",
                24.960, 102.673, "nature", "#27AE60", false, "昆明",
                imgs("dianchi", 2));
        savePoi("翠湖公园", "休闲/自然", 4.4, 89,
                "昆明城市绿肺，市民休闲好去处。", "冬季成千上万红嘴鸥来此过冬，喂海鸥是独特体验。",
                "全天开放", "免费", "公交1/101路", "昆明景点TOP 5",
                25.047, 102.706, "flower", "#4ECDC4", false, "昆明",
                imgs("cuihu", 1));

        // ── 青岛 (3个) ──
        savePoi("栈桥", "地标/风光", 4.5, 178,
                "青岛象征，百年经典地标。", "回澜阁是拍摄青岛湾日出的最佳机位。",
                "全天开放", "免费", "公交2/5路", "青岛景点TOP 1",
                36.062, 120.319, "camera", "#4ECDC4", true, "青岛",
                imgs("zhanqiao", 2));
        savePoi("崂山", "自然/人文", 4.6, 145,
                "海上第一名山，道教名山。", "太清宫和仰口景区是精华，崂山矿泉水闻名全国。",
                "06:00-17:00", "90元", "公交304路", "青岛景点TOP 2",
                36.160, 120.630, "mountain", "#27AE60", false, "青岛",
                imgs("laoshan", 1));
        savePoi("八大关", "建筑/文艺", 4.6, 98,
                "万国建筑博览，青岛最美街区。", "春秋两季最美，花石楼和公主楼是经典打卡点。",
                "全天开放", "免费", "公交26/31路", "青岛景点TOP 3",
                36.053, 120.348, "camera", "#FF9F43", false, "青岛",
                imgs("badaguan", 2));

        // ── 苏州 (3个) ──
        savePoi("拙政园", "园林/文化", 4.7, 198,
                "中国四大名园之一，江南园林代表作。", "一步一景，建议慢慢逛，每个角度都有不同的美。",
                "07:30-17:30", "80元", "公交1/5路", "苏州景点TOP 1",
                31.326, 120.630, "flower", "#27AE60", true, "苏州",
                imgs("zhuozhengyuan", 2));
        savePoi("虎丘", "历史/古迹", 4.5, 145,
                "吴中第一名胜，千年斜塔。", "虎丘塔比意大利比萨斜塔还早200多年。",
                "07:30-17:30", "70元", "公交游1路", "苏州景点TOP 2",
                31.337, 120.580, "castle", "#667eea", false, "苏州",
                imgs("huqiu", 1));
        savePoi("平江路", "古镇/文艺", 4.6, 134,
                "苏州保存最完整的历史街区。", "小桥流水人家，适合慢逛喝茶听评弹。",
                "全天开放", "免费", "地铁1号线相门站", "苏州景点TOP 3",
                31.313, 120.635, "camera", "#4ECDC4", false, "苏州",
                imgs("pingjianglu", 2));

        // ── 三亚 (3个) ──
        savePoi("亚龙湾", "海滩/度假", 4.7, 234,
                "天下第一湾，三亚最优质海滩。", "沙质细腻海水清澈，适合游泳和潜水。",
                "全天开放", "免费", "公交15/25路", "三亚景点TOP 1",
                18.227, 109.645, "nature", "#4ECDC4", true, "三亚",
                imgs("yalongwan", 2));
        savePoi("天涯海角", "地标/风光", 4.3, 198,
                "三亚标志性景点，浪漫之地。", "天涯石和海角石是必打卡，情侣最爱的地方。",
                "07:30-18:00", "80元", "公交6/26路", "三亚景点TOP 2",
                18.285, 109.349, "mountain", "#FF9F43", false, "三亚",
                imgs("tianyahaijiao", 2));
        savePoi("蜈支洲岛", "海岛/潜水", 4.6, 178,
                "中国最佳潜水基地之一。", "海水能见度极高，水上项目丰富，建议玩一整天。",
                "08:00-17:30", "140元", "蜈支洲岛码头乘船", "三亚景点TOP 3",
                18.308, 109.765, "nature", "#27AE60", false, "三亚",
                imgs("wuzhizhou", 1));

        // ── 桂林 (3个) ──
        savePoi("漓江", "风光/自然", 4.8, 289,
                "桂林山水甲天下，20元人民币背景地。", "杨堤到兴坪是精华段，建议坐竹筏慢慢欣赏。",
                "全天开放", "215元（竹筏）", "桂林汽车站大巴", "桂林景点TOP 1",
                25.089, 110.446, "mountain", "#27AE60", true, "桂林",
                imgs("lijiang", 3));
        savePoi("阳朔西街", "古镇/美食", 4.5, 167,
                "桂林最热闹的步行街，中西文化交融。", "啤酒鱼是必尝美食，晚上酒吧街很有氛围。",
                "全天开放", "免费", "桂林至阳朔大巴", "桂林景点TOP 2",
                24.778, 110.493, "camera", "#FF9F43", false, "桂林",
                imgs("yangshuo", 2));
        savePoi("龙脊梯田", "自然/人文", 4.7, 156,
                "世界梯田之冠，壮观人文景观。", "建议住一晚看日出，金坑大寨和平安壮寨各有特色。",
                "全天开放", "80元", "桂林至龙胜大巴", "桂林景点TOP 3",
                25.757, 110.130, "mountain", "#27AE60", false, "桂林",
                imgs("longjitian", 2));

        // ── 天津 (3个) ──
        savePoi("天津之眼", "地标/观光", 4.5, 156,
                "世界上唯一建在桥上的摩天轮。", "建议傍晚乘坐，俯瞰海河两岸夜景非常浪漫。",
                "09:30-21:30", "70元", "公交1/4路", "天津景点TOP 1",
                39.154, 117.181, "castle", "#667eea", true, "天津",
                imgs("tianjinzhijian", 2));
        savePoi("意式风情区", "建筑/文艺", 4.4, 112,
                "亚洲唯一意大利式建筑群。", "马可波罗广场是中心，周边西餐厅和酒吧很多。",
                "全天开放", "免费", "地铁2号线建国道站", "天津景点TOP 3",
                39.135, 117.195, "camera", "#FF9F43", false, "天津",
                imgs("yishifengqing", 1));
        savePoi("五大道", "建筑/历史", 4.5, 98,
                "万国建筑博览会，天津历史缩影。", "建议租马车或骑行游览，每栋小洋楼都有故事。",
                "全天开放", "免费", "地铁1号线小白楼站", "天津景点TOP 2",
                39.110, 117.199, "camera", "#4ECDC4", false, "天津",
                imgs("wudadao", 2));

        // ── 哈尔滨 (3个) ──
        savePoi("冰雪大世界", "冰雪/主题", 4.8, 312,
                "世界最大冰雪主题乐园，冬日奇观。", "建议晚上亮灯后去，冰雕在灯光下如梦如幻。",
                "11:00-21:30", "330元", "公交29/88路", "哈尔滨景点TOP 1",
                45.776, 126.583, "castle", "#667eea", true, "哈尔滨",
                imgs("bingxue", 3));
        savePoi("中央大街", "建筑/美食", 4.6, 198,
                "亚洲最长步行街，百年欧式建筑群。", "马迭尔冰棍必尝，俄式西餐也很有特色。",
                "全天开放", "免费", "公交2/13路", "哈尔滨景点TOP 2",
                45.769, 126.619, "camera", "#E74C3C", false, "哈尔滨",
                imgs("zhongyangdajie", 2));
        savePoi("圣索菲亚教堂", "建筑/宗教", 4.7, 167,
                "远东最大东正教堂，哈尔滨地标。", "拜占庭风格建筑非常震撼，内部壁画精美。",
                "08:30-17:00", "20元", "公交2/13路", "哈尔滨景点TOP 3",
                45.768, 126.623, "temple-buddhist", "#667eea", false, "哈尔滨",
                imgs("shengsuofeiya", 2));

        // ── 大连 (3个) ──
        savePoi("星海广场", "地标/休闲", 4.6, 167,
                "亚洲最大城市广场。", "百年城雕和音乐喷泉是亮点，广场看海很惬意。",
                "全天开放", "免费", "公交16/23路", "大连景点TOP 1",
                38.881, 121.589, "camera", "#4ECDC4", true, "大连",
                imgs("xinghaiguangchang", 2));
        savePoi("老虎滩", "海洋/亲子", 4.5, 145,
                "大连最知名的海洋主题公园。", "极地馆的企鹅和白鲸表演很精彩。",
                "08:00-17:00", "220元", "公交2/4路", "大连景点TOP 2",
                38.872, 121.676, "nature", "#FF9F43", false, "大连",
                imgs("laohutan", 1));
        savePoi("金石滩", "海滩/地质", 4.5, 123,
                "国家级地质公园，大连最美海岸。", "金石园和十里黄金海岸是精华。",
                "全天开放", "联票90元", "快轨3号线金石滩站", "大连景点TOP 3",
                39.084, 121.992, "mountain", "#27AE60", false, "大连",
                imgs("jinshitan", 1));

        // ── 大理 (3个) ──
        savePoi("洱海", "自然/风光", 4.7, 234,
                "高原明珠，大理的灵魂所在。", "建议租车环湖，每个角度都是绝美画卷。",
                "全天开放", "免费", "大理古城出发", "大理景点TOP 1",
                25.608, 100.209, "mountain", "#4ECDC4", true, "大理",
                imgs("erhai", 3));
        savePoi("大理古城", "古镇/文化", 4.5, 198,
                "风花雪月之地，文艺青年终极目的地。", "人民路是精华，晚上酒吧街很热闹。",
                "全天开放", "免费", "公交8路", "大理景点TOP 2",
                25.681, 100.163, "camera", "#FF9F43", false, "大理",
                imgs("daligucheng", 2));
        savePoi("苍山", "自然/户外", 4.6, 145,
                "十九峰十八溪，大理的天然屏障。", "洗马潭索道俯瞰洱海全景，山间云雾缭绕很美。",
                "08:30-17:00", "280元（索道）", "大理古城打车", "大理景点TOP 3",
                25.673, 100.103, "mountain", "#27AE60", false, "大理",
                imgs("cangshan", 1));

        // ── 丽江 (3个) ──
        savePoi("丽江古城", "古镇/文化", 4.6, 256,
                "世界文化遗产，小桥流水人家。", "大水车和四方街是核心，晚上酒吧街很热闹。",
                "全天开放", "古城维护费50元", "公交1/2路", "丽江景点TOP 1",
                26.872, 100.230, "camera", "#E74C3C", true, "丽江",
                imgs("lijianggucheng", 3));
        savePoi("玉龙雪山", "自然/户外", 4.7, 234,
                "北半球最近赤道的终年积雪山脉。", "冰川公园大索道需要提前抢票，海拔较高注意高反。",
                "07:00-17:00", "100元+索道", "丽江古城至雪山大巴", "丽江景点TOP 2",
                27.093, 100.178, "mountain", "#4ECDC4", false, "丽江",
                imgs("yulongxueshan", 2));
        savePoi("束河古镇", "古镇/休闲", 4.5, 134,
                "比大研更安静更原生态的古镇。", "适合想要避开人群的旅行者，骑马体验值得一试。",
                "全天开放", "免费", "公交6路", "丽江景点TOP 4",
                26.898, 100.212, "camera", "#FF9F43", false, "丽江",
                imgs("shuhe", 1));

        // ── 贵阳 (3个) ──
        savePoi("甲秀楼", "历史/地标", 4.4, 98,
                "贵阳标志性古建筑，南明河畔明珠。", "夜景比白天更美，是贵阳的城市名片。",
                "09:00-17:00", "免费", "公交1/2路", "贵阳景点TOP 1",
                26.577, 106.716, "castle", "#E74C3C", true, "贵阳",
                imgs("jiaxiulou", 2));
        savePoi("黔灵山公园", "自然/休闲", 4.5, 123,
                "贵阳城市绿肺，野生猕猴乐园。", "山上的猴子非常可爱但要注意安全，弘福寺也值得一逛。",
                "06:30-22:00", "5元", "公交1/2路", "贵阳景点TOP 2",
                26.598, 106.701, "mountain", "#27AE60", false, "贵阳",
                imgs("qianlingshan", 1));
        savePoi("青岩古镇", "古镇/美食", 4.4, 89,
                "贵州四大古镇之一，明清建筑保存完好。", "卤猪脚和玫瑰糖是必尝美食，石板路很有韵味。",
                "08:30-17:30", "10元", "公交210路", "贵阳景点TOP 3",
                26.338, 106.683, "camera", "#FF9F43", false, "贵阳",
                imgs("qingyan", 2));

        // ── 拉萨 (3个) ──
        savePoi("布达拉宫", "历史/宗教", 4.9, 345,
                "世界屋脊上的宫殿，西藏象征。", "需要提前预约，爬台阶注意高反，内部禁止拍照。",
                "09:00-16:00", "200元", "公交6/14路", "拉萨景点TOP 1",
                29.658, 91.117, "castle", "#E74C3C", true, "拉萨",
                imgs("budalagong", 3));
        savePoi("大昭寺", "宗教/历史", 4.8, 267,
                "藏传佛教圣地，信徒朝拜终点。", "释迦牟尼12岁等身像是镇寺之宝，转经道很震撼。",
                "07:00-17:30", "85元", "步行可达", "拉萨景点TOP 2",
                29.653, 91.131, "temple-buddhist", "#FF9F43", false, "拉萨",
                imgs("dazhaosi", 2));
        savePoi("八廓街", "民俗/购物", 4.6, 189,
                "拉萨最古老的转经道和商业街。", "可以买到唐卡、藏香等特色手工艺品，甜茶馆值得体验。",
                "全天开放", "免费", "步行可达", "拉萨景点TOP 3",
                29.655, 91.132, "camera", "#667eea", false, "拉萨",
                imgs("bakuojie", 2));

        // ── 郑州 (3个) ──
        savePoi("少林寺", "历史/武术", 4.6, 234,
                "天下第一名刹，少林武术发源地。", "武术表演很精彩，塔林和达摩洞值得一看。",
                "07:30-17:00", "80元", "郑州至登封大巴", "郑州景点TOP 1",
                34.506, 112.939, "temple-buddhist", "#FF9F43", true, "郑州",
                imgs("shaolinsi", 2));
        savePoi("嵩山", "自然/人文", 4.5, 145,
                "中岳嵩山，五岳之一。", "嵩阳书院和观星台是世界文化遗产，登山路线丰富。",
                "08:00-17:00", "80元", "郑州至登封大巴", "郑州景点TOP 2",
                34.478, 112.935, "mountain", "#27AE60", false, "郑州",
                imgs("songshan", 1));
        savePoi("河南博物院", "博物馆/历史", 4.7, 156,
                "国家级重点博物馆，中原文化宝库。", "贾湖骨笛和妇好鸮尊是镇馆之宝。",
                "09:00-17:30", "免费", "地铁1号线紫荆山站", "郑州景点TOP 3",
                34.762, 113.683, "castle", "#667eea", false, "郑州",
                imgs("henanbowuyuan", 1));

        // ── 南昌 (3个) ──
        savePoi("滕王阁", "历史/地标", 4.7, 213,
                "江南三大名楼之首，王勃《滕王阁序》诞生地。", "落霞与孤鹜齐飞，秋水共长天一色，夜景灯光秀尤为壮观。",
                "08:00-18:00", "50元", "地铁1号线滕王阁站", "南昌景点TOP 1",
                28.685, 115.876, "castle", "#E74C3C", true, "南昌",
                imgs("tengwangge", 3));
        savePoi("八一起义纪念馆", "历史/红色", 4.6, 156,
                "军旗升起的地方，南昌起义总指挥部旧址。", "了解红色历史的绝佳去处，陈列馆内容翔实。",
                "09:00-17:00", "免费", "地铁1号线八一馆站", "南昌景点TOP 2",
                28.678, 115.882, "flag", "#E74C3C", false, "南昌",
                imgs("bayiqiyi", 2));
        savePoi("绳金塔美食街", "美食/文化", 4.4, 178,
                "南昌地道小吃聚集地，千年古塔下的烟火气。", "瓦罐汤、南昌拌粉、藜蒿炒腊肉是必尝的南昌味道。",
                "全天开放", "免费", "公交5/25路", "南昌景点TOP 3",
                28.672, 115.894, "silverware-fork-knife", "#FF9F43", false, "南昌",
                imgs("shengjinta", 2));
    }

    // 图片工具方法
    private String imgs(String seed, int count) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 1; i <= count; i++) {
            if (i > 1) sb.append(",");
            sb.append("\"https://picsum.photos/seed/").append(seed).append(i).append("/750/560\"");
        }
        sb.append("]");
        return sb.toString();
    }

    private void savePoi(String name, String category, double rating, int commentCount,
                         String description, String aiSummary, String openTime, String ticketPrice,
                         String traffic, String topRank, double latitude, double longitude,
                         String iconType, String markerColor, boolean isFavorite, String city,
                         String images) {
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
        poi.setCity(city);
        poiRepository.save(poi);
    }

    // ==================== 评论数据 ====================
    private void initComments() {
        // 厦门 - 鼓浪屿
        saveComment(1L, "爱旅行的小王", "https://picsum.photos/seed/user1/100/100", 5,
                "真的太美了！每一条巷子都很有味道，日落时分去日光岩，风景绝美！",
                "[\"https://picsum.photos/seed/comment1a/200/200\"]", 56, false, "2024-05-10", "[]");
        saveComment(1L, "摄影师老王", "https://picsum.photos/seed/user2/100/100", 4,
                "建筑风格独特，很适合拍照。就是节假日人太多了。",
                "[\"https://picsum.photos/seed/comment2a/200/200\"]", 32, true, "2024-05-08", "[]");
        // 北京 - 故宫
        saveComment(7L, "历史文化迷", "https://picsum.photos/seed/bjuser1/100/100", 5,
                "故宫的恢宏气势让人震撼，珍宝馆和钟表馆一定要看！",
                "[\"https://picsum.photos/seed/bjcomment1/200/200\"]", 89, true, "2024-04-20", "[]");
        // 西安 - 兵马俑
        saveComment(15L, "考古爱好者", "https://picsum.photos/seed/xauser1/100/100", 5,
                "亲眼看到的震撼远超照片！每一个兵马俑面容都不同，太神奇了。",
                "[\"https://picsum.photos/seed/xacomment1/200/200\"]", 124, false, "2024-03-15", "[]");
        // 拉萨 - 布达拉宫
        saveComment(73L, "朝圣之路", "https://picsum.photos/seed/lsuser1/100/100", 5,
                "站在布达拉宫脚下才能真正感受到信仰的力量，此生必去的地方。",
                "[\"https://picsum.photos/seed/lscomment1/200/200\"]", 198, true, "2024-02-28", "[]");
        // 桂林 - 漓江
        saveComment(58L, "山水画中人", "https://picsum.photos/seed/gluser1/100/100", 5,
                "竹筏漂流漓江，两岸青山如画，真正理解了'桂林山水甲天下'。",
                "[\"https://picsum.photos/seed/glcomment1/200/200\"]", 76, false, "2024-04-05", "[]");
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

    // ==================== 社区数据 ====================
    private void initCommunities() {
        // ── 厦门 ──
        saveCommunity("厦门鼓浪屿一日游攻略🏝️美哭了", "https://picsum.photos/seed/xm_community1/400/300",
                "旅行达人小李", "https://picsum.photos/seed/avatar1/100/100", 1200, 88,
                "linear-gradient(135deg, #FF9F43, #FF6B6B)", "推荐", "厦门");
        saveCommunity("厦门大学拍照机位合集📸", "https://picsum.photos/seed/xm_community2/400/300",
                "摄影师老王", "https://picsum.photos/seed/avatar2/100/100", 856, 42,
                "linear-gradient(135deg, #4ECDC4, #44B09E)", "拍照", "厦门");
        // ── 北京 ──
        saveCommunity("故宫博物院深度游攻略🏯", "https://picsum.photos/seed/bj_community1/400/300",
                "历史文化迷", "https://picsum.photos/seed/bjavatar1/100/100", 3200, 245,
                "linear-gradient(135deg, #E74C3C, #C0392B)", "推荐", "北京");
        saveCommunity("八达岭长城一日游🚶", "https://picsum.photos/seed/bj_community2/400/300",
                "户外探险家", "https://picsum.photos/seed/bjavatar2/100/100", 1890, 134,
                "linear-gradient(135deg, #4ECDC4, #2A9D8F)", "户外", "北京");
        // ── 成都 ──
        saveCommunity("成都大熊猫基地实拍🐼萌化了", "https://picsum.photos/seed/cd_community1/400/300",
                "滚滚爱好者", "https://picsum.photos/seed/cdavatar1/100/100", 4521, 367,
                "linear-gradient(135deg, #27AE60, #1E8449)", "推荐", "成都");
        saveCommunity("宽窄巷子文艺打卡指南📖", "https://picsum.photos/seed/cd_community2/400/300",
                "文艺小清新", "https://picsum.photos/seed/cdavatar2/100/100", 1876, 123,
                "linear-gradient(135deg, #FF9F43, #E67E22)", "文艺", "成都");
        // ── 上海 ──
        saveCommunity("外滩夜景拍摄攻略📸绝美机位", "https://picsum.photos/seed/sh_community1/400/300",
                "城市摄影师", "https://picsum.photos/seed/shavatar1/100/100", 3567, 289,
                "linear-gradient(135deg, #4ECDC4, #3CB3AA)", "拍照", "上海");
        // ── 杭州 ──
        saveCommunity("杭州西湖一日游最佳路线🚴", "https://picsum.photos/seed/hz_community1/400/300",
                "骑行达人阿明", "https://picsum.photos/seed/hzavatar1/100/100", 2678, 198,
                "linear-gradient(135deg, #43e97b, #38f9d7)", "推荐", "杭州");
        // ── 南京 ──
        saveCommunity("南京中山陵明孝陵徒步攻略🍂", "https://picsum.photos/seed/nj_community1/400/300",
                "徒步爱好者小明", "https://picsum.photos/seed/njavatar1/100/100", 2345, 156,
                "linear-gradient(135deg, #667eea, #764ba2)", "推荐", "南京");
        // ── 西安 ──
        saveCommunity("西安兵马俑参观全攻略+避坑指南⚠️", "https://picsum.photos/seed/xa_community1/400/300",
                "历史探秘者", "https://picsum.photos/seed/xaavatar1/100/100", 4567, 345,
                "linear-gradient(135deg, #E74C3C, #C0392B)", "推荐", "西安");
        // ── 重庆 ──
        saveCommunity("重庆洪崖洞夜景拍摄最佳机位🌃", "https://picsum.photos/seed/cq_community1/400/300",
                "山城摄影师", "https://picsum.photos/seed/cqavatar1/100/100", 3789, 267,
                "linear-gradient(135deg, #FF9F43, #E67E22)", "拍照", "重庆");
        // ── 广州 ──
        saveCommunity("广州早茶地图🥟老广推荐", "https://picsum.photos/seed/gz_community1/400/300",
                "食在广州", "https://picsum.photos/seed/gzavatar1/100/100", 3890, 298,
                "linear-gradient(135deg, #f093fb, #f5576c)", "美食", "广州");
        // ── 深圳 ──
        saveCommunity("深圳湾公园骑行路线推荐🚴", "https://picsum.photos/seed/sz_community1/400/300",
                "科技园骑友", "https://picsum.photos/seed/szavatar1/100/100", 1567, 98,
                "linear-gradient(135deg, #4ECDC4, #44B09E)", "户外", "深圳");
        // ── 武汉 ──
        saveCommunity("武汉樱花季赏樱攻略🌸武大东湖", "https://picsum.photos/seed/wh_community1/400/300",
                "樱花追光者", "https://picsum.photos/seed/whavatar1/100/100", 2890, 210,
                "linear-gradient(135deg, #fa709a, #fee140)", "推荐", "武汉");
        // ── 长沙 ──
        saveCommunity("长沙美食地图🔥吃到停不下来", "https://picsum.photos/seed/cs_community1/400/300",
                "湘味猎人", "https://picsum.photos/seed/csavatar1/100/100", 4134, 334,
                "linear-gradient(135deg, #E74C3C, #FF6B6B)", "美食", "长沙");
        // ── 昆明 ──
        saveCommunity("昆明滇池喂海鸥🕊️冬季限定体验", "https://picsum.photos/seed/km_community1/400/300",
                "春城旅人", "https://picsum.photos/seed/kmavatar1/100/100", 1987, 145,
                "linear-gradient(135deg, #43e97b, #38f9d7)", "推荐", "昆明");
        // ── 青岛 ──
        saveCommunity("青岛啤酒节全攻略🍺嗨翻夏天", "https://picsum.photos/seed/qd_community1/400/300",
                "啤酒爱好者", "https://picsum.photos/seed/qdavatar1/100/100", 3120, 245,
                "linear-gradient(135deg, #FF9F43, #F7DC6F)", "推荐", "青岛");
        // ── 苏州 ──
        saveCommunity("苏州园林一日游路线🏯拙政园狮子林", "https://picsum.photos/seed/suz_community1/400/300",
                "园林漫步者", "https://picsum.photos/seed/suzavatar1/100/100", 2234, 167,
                "linear-gradient(135deg, #27AE60, #1E8449)", "推荐", "苏州");
        // ── 三亚 ──
        saveCommunity("三亚亲子度假攻略🏖️酒店+景点一篇搞定", "https://picsum.photos/seed/sy_community1/400/300",
                "海岛度假控", "https://picsum.photos/seed/syavatar1/100/100", 4567, 389,
                "linear-gradient(135deg, #4ECDC4, #2A9D8F)", "亲子", "三亚");
        // ── 桂林 ──
        saveCommunity("桂林阳朔3日游路线分享⛰️人在画中游", "https://picsum.photos/seed/gl_community1/400/300",
                "山水背包客", "https://picsum.photos/seed/glavatar1/100/100", 2678, 198,
                "linear-gradient(135deg, #43e97b, #38f9d7)", "推荐", "桂林");
        // ── 天津 ──
        saveCommunity("天津一日游精华路线🚲五大道意风区", "https://picsum.photos/seed/tj_community1/400/300",
                "哏都探索者", "https://picsum.photos/seed/tjavatar1/100/100", 1456, 89,
                "linear-gradient(135deg, #667eea, #764ba2)", "推荐", "天津");
        // ── 哈尔滨 ──
        saveCommunity("哈尔滨冰雪大世界实拍❄️梦幻冰城", "https://picsum.photos/seed/heb_community1/400/300",
                "冰雪奇缘", "https://picsum.photos/seed/hebavatar1/100/100", 5123, 456,
                "linear-gradient(135deg, #667eea, #a8c0ff)", "推荐", "哈尔滨");
        // ── 大连 ──
        saveCommunity("大连看海攻略🌊金石滩+星海广场", "https://picsum.photos/seed/dl_community1/400/300",
                "北方海滨控", "https://picsum.photos/seed/dlavatar1/100/100", 1876, 134,
                "linear-gradient(135deg, #4ECDC4, #3CB3AA)", "推荐", "大连");
        // ── 大理 ──
        saveCommunity("大理洱海环湖骑行攻略🚲一定要去", "https://picsum.photos/seed/dali_community1/400/300",
                "自在旅人", "https://picsum.photos/seed/daliavatar1/100/100", 3456, 278,
                "linear-gradient(135deg, #4ECDC4, #38f9d7)", "推荐", "大理");
        // ── 丽江 ──
        saveCommunity("丽江古城住宿推荐🏡选对客栈很重要", "https://picsum.photos/seed/lj_community1/400/300",
                "古城漫游者", "https://picsum.photos/seed/ljavatar1/100/100", 2345, 167,
                "linear-gradient(135deg, #f093fb, #f5576c)", "推荐", "丽江");
        // ── 贵阳 ──
        saveCommunity("贵阳美食攻略🌶️酸辣爱好者天堂", "https://picsum.photos/seed/gy_community1/400/300",
                "黔味探索家", "https://picsum.photos/seed/gyavatar1/100/100", 1678, 112,
                "linear-gradient(135deg, #E74C3C, #FF9F43)", "美食", "贵阳");
        // ── 拉萨 ──
        saveCommunity("拉萨朝圣之旅🙏布达拉宫+大昭寺攻略", "https://picsum.photos/seed/ls_community1/400/300",
                "高原追梦人", "https://picsum.photos/seed/lsavatar1/100/100", 4567, 398,
                "linear-gradient(135deg, #E74C3C, #667eea)", "推荐", "拉萨");
        // ── 郑州 ──
        saveCommunity("少林寺一日游攻略🥋功夫圣地探秘", "https://picsum.photos/seed/zz_community1/400/300",
                "功夫迷阿杰", "https://picsum.photos/seed/zzavatar1/100/100", 2123, 156,
                "linear-gradient(135deg, #FF9F43, #E67E22)", "推荐", "郑州");
        // ── 南昌 ──
        saveCommunity("南昌滕王阁日落绝美时刻🌅附最佳拍照机位", "https://picsum.photos/seed/nc_community1/400/300",
                "赣江追光者", "https://picsum.photos/seed/ncavatar1/100/100", 2456, 178,
                "linear-gradient(135deg, #E74C3C, #FF6B6B)", "推荐", "南昌");
    }

    private void saveCommunity(String title, String cover, String userName, String avatar,
                               int likeCount, int commentCount, String gradient, String tag, String city) {
        Community community = new Community();
        community.setTitle(title);
        community.setCover(cover);
        community.setUserName(userName);
        community.setAvatar(avatar);
        community.setLikeCount(likeCount);
        community.setCommentCount(commentCount);
        community.setGradient(gradient);
        community.setTag(tag);
        community.setCity(city);
        communityRepository.save(community);
    }

    // ==================== 行程数据 ====================
    private void initTrips() {
        saveTrip(1L, "厦门经典3日游", "https://picsum.photos/seed/xm_trip/400/240", 3, 8, "厦门", "2024-06-15", "planned");
        saveTrip(1L, "北京历史文化之旅", "https://picsum.photos/seed/bj_trip/400/240", 4, 10, "北京", "2024-05-20", "completed");
        saveTrip(1L, "成都美食周末游", "https://picsum.photos/seed/cd_trip/400/240", 2, 6, "成都", "2024-04-10", "completed");
        saveTrip(1L, "上海都市精华2日游", "https://picsum.photos/seed/sh_trip/400/240", 2, 5, "上海", "2024-09-01", "planned");
        saveTrip(1L, "杭州西湖人文之旅", "https://picsum.photos/seed/hz_trip/400/240", 3, 7, "杭州", "2024-03-15", "completed");
        saveTrip(1L, "南京民国文化3日游", "https://picsum.photos/seed/nj_trip/400/240", 3, 7, "南京", "2024-07-10", "planned");
        saveTrip(1L, "西安古都深度4日游", "https://picsum.photos/seed/xa_trip/400/240", 4, 9, "西安", "2024-08-05", "planned");
        saveTrip(1L, "重庆山城魔幻之旅", "https://picsum.photos/seed/cq_trip/400/240", 3, 7, "重庆", "2024-05-01", "completed");
        saveTrip(1L, "广州早茶美食之旅", "https://picsum.photos/seed/gz_trip/400/240", 3, 6, "广州", "2024-06-20", "planned");
        saveTrip(1L, "深圳现代都市探索", "https://picsum.photos/seed/sz_trip/400/240", 2, 5, "深圳", "2024-10-01", "planned");
        saveTrip(1L, "武汉江景樱花之旅", "https://picsum.photos/seed/wh_trip/400/240", 3, 6, "武汉", "2024-03-20", "completed");
        saveTrip(1L, "长沙吃货特种兵游", "https://picsum.photos/seed/cs_trip/400/240", 2, 5, "长沙", "2024-07-25", "planned");
        saveTrip(1L, "昆明四季如春之旅", "https://picsum.photos/seed/km_trip/400/240", 3, 6, "昆明", "2024-12-10", "planned");
        saveTrip(1L, "青岛啤酒海滩度假", "https://picsum.photos/seed/qd_trip/400/240", 3, 6, "青岛", "2024-08-15", "planned");
        saveTrip(1L, "苏州园林文化之旅", "https://picsum.photos/seed/suz_trip/400/240", 2, 5, "苏州", "2024-04-05", "completed");
        saveTrip(1L, "三亚阳光沙滩度假", "https://picsum.photos/seed/sy_trip/400/240", 4, 7, "三亚", "2024-01-20", "completed");
        saveTrip(1L, "桂林山水画卷之旅", "https://picsum.photos/seed/gl_trip/400/240", 3, 6, "桂林", "2024-09-10", "planned");
        saveTrip(1L, "天津卫文化之旅", "https://picsum.photos/seed/tj_trip/400/240", 2, 5, "天津", "2024-11-05", "planned");
        saveTrip(1L, "哈尔滨冰雪奇缘之旅", "https://picsum.photos/seed/heb_trip/400/240", 4, 7, "哈尔滨", "2024-01-10", "completed");
        saveTrip(1L, "大连海滨浪漫之旅", "https://picsum.photos/seed/dl_trip/400/240", 3, 5, "大连", "2024-07-15", "planned");
        saveTrip(1L, "大理风花雪月之旅", "https://picsum.photos/seed/dali_trip/400/240", 4, 7, "大理", "2024-06-01", "completed");
        saveTrip(1L, "丽江古城雪山之旅", "https://picsum.photos/seed/lj_trip/400/240", 4, 8, "丽江", "2024-05-10", "planned");
        saveTrip(1L, "贵阳清凉避暑之旅", "https://picsum.photos/seed/gy_trip/400/240", 2, 4, "贵阳", "2024-08-01", "planned");
        saveTrip(1L, "拉萨朝圣净化之旅", "https://picsum.photos/seed/ls_trip/400/240", 5, 8, "拉萨", "2024-09-20", "planned");
        saveTrip(1L, "郑州功夫文化之旅", "https://picsum.photos/seed/zz_trip/400/240", 2, 4, "郑州", "2024-10-10", "planned");
        saveTrip(1L, "南昌红色文化2日游", "https://picsum.photos/seed/nc_trip/400/240", 2, 6, "南昌", "2024-11-15", "planned");
    }

    private void saveTrip(Long userId, String name, String cover, int days, int poiCount,
                          String city, String createTime, String status) {
        Trip trip = new Trip();
        trip.setUserId(userId);
        trip.setName(name);
        trip.setCover(cover);
        trip.setDays(days);
        trip.setPoiCount(poiCount);
        trip.setCity(city);
        trip.setCreateTime(createTime);
        trip.setStatus(status);
        tripRepository.save(trip);
    }

    // ==================== 路线数据 ====================
    private void initRoutes() {
        // ── 厦门 ──
        saveRoute("厦门环岛骑行路线", "#4ECDC4",
                "[\"环岛路\",\"曾厝垵\",\"沙坡尾\",\"鼓浪屿\"]",
                "[{\"title\":\"骑游环岛路 → 曾厝垵美食 → 沙坡尾日落\",\"pois\":[{\"name\":\"环岛路\",\"desc\":\"最美马拉松赛道\"},{\"name\":\"曾厝垵\",\"desc\":\"文艺美食渔村\"},{\"name\":\"沙坡尾\",\"desc\":\"看日落绝佳\"}]},{\"title\":\"鼓浪屿一日游\",\"pois\":[{\"name\":\"鼓浪屿\",\"desc\":\"万国建筑博览\"}]}]",
                "厦门");
        // ── 北京 ──
        saveRoute("北京三日精华游", "#E74C3C",
                "[\"故宫\",\"天坛\",\"颐和园\",\"长城\"]",
                "[{\"title\":\"故宫 → 天坛 → 南锣鼓巷\",\"pois\":[{\"name\":\"故宫\",\"desc\":\"明清皇家宫殿\"},{\"name\":\"天坛\",\"desc\":\"祭天建筑群\"}]},{\"title\":\"八达岭长城\",\"pois\":[{\"name\":\"长城（八达岭）\",\"desc\":\"世界文化遗产\"}]},{\"title\":\"颐和园 → 返程\",\"pois\":[{\"name\":\"颐和园\",\"desc\":\"皇家园林\"}]}]",
                "北京");
        // ── 成都 ──
        saveRoute("成都慢生活路线", "#27AE60",
                "[\"宽窄巷子\",\"锦里\",\"熊猫基地\",\"青城山\"]",
                "[{\"title\":\"宽窄巷子 → 锦里夜游\",\"pois\":[{\"name\":\"宽窄巷子\",\"desc\":\"成都文化名片\"},{\"name\":\"锦里古街\",\"desc\":\"夜景美食\"}]},{\"title\":\"熊猫基地 → 火锅大餐\",\"pois\":[{\"name\":\"熊猫基地\",\"desc\":\"看国宝大熊猫\"}]}]",
                "成都");
        // ── 上海 ──
        saveRoute("上海都市精华游", "#4ECDC4",
                "[\"外滩\",\"豫园\",\"迪士尼\",\"东方明珠\"]",
                "[{\"title\":\"外滩 → 南京路\",\"pois\":[{\"name\":\"外滩\",\"desc\":\"上海地标夜景\"}]},{\"title\":\"豫园 → 迪士尼\",\"pois\":[{\"name\":\"豫园\",\"desc\":\"江南古典园林\"},{\"name\":\"迪士尼乐园\",\"desc\":\"全天游玩\"}]},{\"title\":\"东方明珠\",\"pois\":[{\"name\":\"东方明珠\",\"desc\":\"俯瞰浦江\"}]}]",
                "上海");
        // ── 杭州 ──
        saveRoute("杭州西湖人文游", "#667eea",
                "[\"西湖\",\"灵隐寺\",\"宋城\",\"雷峰塔\"]",
                "[{\"title\":\"西湖骑行环湖\",\"pois\":[{\"name\":\"西湖\",\"desc\":\"世界文化遗产\"}]},{\"title\":\"灵隐寺 → 宋城千古情\",\"pois\":[{\"name\":\"灵隐寺\",\"desc\":\"千年古刹\"},{\"name\":\"宋城\",\"desc\":\"穿越千年\"}]}]",
                "杭州");
        // ── 南京 ──
        saveRoute("南京古都文化游", "#667eea",
                "[\"中山陵\",\"夫子庙\",\"明孝陵\"]",
                "[{\"title\":\"中山陵 → 明孝陵\",\"pois\":[{\"name\":\"中山陵\",\"desc\":\"庄严陵寝\"},{\"name\":\"明孝陵\",\"desc\":\"世界遗产\"}]},{\"title\":\"夫子庙秦淮河\",\"pois\":[{\"name\":\"夫子庙\",\"desc\":\"夜游秦淮\"}]}]",
                "南京");
        // ── 西安 ──
        saveRoute("西安古都探秘游", "#E74C3C",
                "[\"兵马俑\",\"大雁塔\",\"回民街\"]",
                "[{\"title\":\"兵马俑 → 华清池\",\"pois\":[{\"name\":\"兵马俑\",\"desc\":\"世界奇迹\"}]},{\"title\":\"大雁塔 → 回民街美食\",\"pois\":[{\"name\":\"大雁塔\",\"desc\":\"唐代遗韵\"},{\"name\":\"回民街\",\"desc\":\"美食天堂\"}]}]",
                "西安");
        // ── 重庆 ──
        saveRoute("重庆魔幻3D游", "#FF9F43",
                "[\"洪崖洞\",\"磁器口\",\"解放碑\"]",
                "[{\"title\":\"解放碑 → 洪崖洞夜景\",\"pois\":[{\"name\":\"解放碑\",\"desc\":\"CBD核心\"},{\"name\":\"洪崖洞\",\"desc\":\"千与千寻\"}]},{\"title\":\"磁器口古镇\",\"pois\":[{\"name\":\"磁器口\",\"desc\":\"千年古镇\"}]}]",
                "重庆");
        // ── 广州 ──
        saveRoute("广州羊城精华游", "#667eea",
                "[\"广州塔\",\"长隆\",\"沙面\"]",
                "[{\"title\":\"广州塔 → 花城广场\",\"pois\":[{\"name\":\"广州塔\",\"desc\":\"城市地标\"}]},{\"title\":\"沙面 → 上下九\",\"pois\":[{\"name\":\"沙面\",\"desc\":\"欧陆风情\"}]}]",
                "广州");
        // ── 深圳 ──
        saveRoute("深圳都市休闲游", "#4ECDC4",
                "[\"世界之窗\",\"深圳湾公园\",\"欢乐谷\"]",
                "[{\"title\":\"世界之窗全天游\",\"pois\":[{\"name\":\"世界之窗\",\"desc\":\"微缩世界\"}]},{\"title\":\"深圳湾骑行\",\"pois\":[{\"name\":\"深圳湾公园\",\"desc\":\"滨海长廊\"}]}]",
                "深圳");
        // ── 武汉 ──
        saveRoute("武汉江城精华游", "#E74C3C",
                "[\"黄鹤楼\",\"东湖\",\"户部巷\"]",
                "[{\"title\":\"黄鹤楼 → 长江大桥\",\"pois\":[{\"name\":\"黄鹤楼\",\"desc\":\"天下名楼\"}]},{\"title\":\"东湖绿道骑行\",\"pois\":[{\"name\":\"东湖\",\"desc\":\"城中大湖\"}]},{\"title\":\"户部巷过早\",\"pois\":[{\"name\":\"户部巷\",\"desc\":\"小吃天堂\"}]}]",
                "武汉");
        // ── 长沙 ──
        saveRoute("长沙美食文化游", "#E74C3C",
                "[\"橘子洲\",\"岳麓山\",\"太平街\"]",
                "[{\"title\":\"岳麓山 → 橘子洲\",\"pois\":[{\"name\":\"岳麓山\",\"desc\":\"千年学府\"},{\"name\":\"橘子洲\",\"desc\":\"湘江明珠\"}]},{\"title\":\"太平街美食夜\",\"pois\":[{\"name\":\"太平街\",\"desc\":\"长沙夜生活\"}]}]",
                "长沙");
        // ── 昆明 ──
        saveRoute("昆明春城悠然游", "#27AE60",
                "[\"石林\",\"滇池\",\"翠湖\"]",
                "[{\"title\":\"石林一日游\",\"pois\":[{\"name\":\"石林\",\"desc\":\"喀斯特奇观\"}]},{\"title\":\"滇池 → 翠湖\",\"pois\":[{\"name\":\"滇池\",\"desc\":\"高原明珠\"},{\"name\":\"翠湖公园\",\"desc\":\"喂红嘴鸥\"}]}]",
                "昆明");
        // ── 青岛 ──
        saveRoute("青岛滨海度假游", "#4ECDC4",
                "[\"栈桥\",\"崂山\",\"八大关\"]",
                "[{\"title\":\"栈桥 → 八大关\",\"pois\":[{\"name\":\"栈桥\",\"desc\":\"百年地标\"},{\"name\":\"八大关\",\"desc\":\"万国建筑\"}]},{\"title\":\"崂山一日游\",\"pois\":[{\"name\":\"崂山\",\"desc\":\"海上仙山\"}]}]",
                "青岛");
        // ── 苏州 ──
        saveRoute("苏州园林雅致游", "#27AE60",
                "[\"拙政园\",\"虎丘\",\"平江路\"]",
                "[{\"title\":\"拙政园 → 苏州博物馆\",\"pois\":[{\"name\":\"拙政园\",\"desc\":\"名园之首\"}]},{\"title\":\"虎丘 → 平江路\",\"pois\":[{\"name\":\"虎丘\",\"desc\":\"千年斜塔\"},{\"name\":\"平江路\",\"desc\":\"小桥流水\"}]}]",
                "苏州");
        // ── 三亚 ──
        saveRoute("三亚海岛度假游", "#4ECDC4",
                "[\"亚龙湾\",\"天涯海角\",\"蜈支洲岛\"]",
                "[{\"title\":\"亚龙湾沙滩日\",\"pois\":[{\"name\":\"亚龙湾\",\"desc\":\"天下第一湾\"}]},{\"title\":\"天涯海角 → 蜈支洲岛\",\"pois\":[{\"name\":\"天涯海角\",\"desc\":\"浪漫地标\"},{\"name\":\"蜈支洲岛\",\"desc\":\"潜水胜地\"}]}]",
                "三亚");
        // ── 桂林 ──
        saveRoute("桂林山水画卷游", "#27AE60",
                "[\"漓江\",\"阳朔西街\",\"龙脊梯田\"]",
                "[{\"title\":\"漓江竹筏漂流\",\"pois\":[{\"name\":\"漓江\",\"desc\":\"山水甲天下\"}]},{\"title\":\"阳朔骑行\",\"pois\":[{\"name\":\"阳朔西街\",\"desc\":\"中西交融\"}]},{\"title\":\"龙脊梯田日出\",\"pois\":[{\"name\":\"龙脊梯田\",\"desc\":\"天梯奇观\"}]}]",
                "桂林");
        // ── 天津 ──
        saveRoute("天津卫一日游", "#667eea",
                "[\"天津之眼\",\"五大道\",\"意式风情区\"]",
                "[{\"title\":\"五大道 → 意风区\",\"pois\":[{\"name\":\"五大道\",\"desc\":\"万国建筑\"},{\"name\":\"意式风情区\",\"desc\":\"意式浪漫\"}]},{\"title\":\"天津之眼夜景\",\"pois\":[{\"name\":\"天津之眼\",\"desc\":\"桥上摩天轮\"}]}]",
                "天津");
        // ── 哈尔滨 ──
        saveRoute("哈尔滨冰雪童话游", "#667eea",
                "[\"冰雪大世界\",\"中央大街\",\"圣索菲亚教堂\"]",
                "[{\"title\":\"中央大街漫步\",\"pois\":[{\"name\":\"中央大街\",\"desc\":\"百年老街\"},{\"name\":\"圣索菲亚教堂\",\"desc\":\"拜占庭之美\"}]},{\"title\":\"冰雪大世界\",\"pois\":[{\"name\":\"冰雪大世界\",\"desc\":\"梦幻冰城\"}]}]",
                "哈尔滨");
        // ── 大连 ──
        saveRoute("大连浪漫海滨游", "#4ECDC4",
                "[\"星海广场\",\"老虎滩\",\"金石滩\"]",
                "[{\"title\":\"星海广场 → 滨海路\",\"pois\":[{\"name\":\"星海广场\",\"desc\":\"亚洲最大\"}]},{\"title\":\"老虎滩 → 金石滩\",\"pois\":[{\"name\":\"老虎滩\",\"desc\":\"海洋世界\"},{\"name\":\"金石滩\",\"desc\":\"黄金海岸\"}]}]",
                "大连");
        // ── 大理 ──
        saveRoute("大理风花雪月游", "#4ECDC4",
                "[\"洱海\",\"大理古城\",\"苍山\"]",
                "[{\"title\":\"洱海环湖骑行\",\"pois\":[{\"name\":\"洱海\",\"desc\":\"高原明珠\"}]},{\"title\":\"苍山 → 古城夜\",\"pois\":[{\"name\":\"苍山\",\"desc\":\"十九峰\"},{\"name\":\"大理古城\",\"desc\":\"文艺古都\"}]}]",
                "大理");
        // ── 丽江 ──
        saveRoute("丽江纳西风情游", "#E74C3C",
                "[\"丽江古城\",\"玉龙雪山\",\"束河古镇\"]",
                "[{\"title\":\"玉龙雪山一日\",\"pois\":[{\"name\":\"玉龙雪山\",\"desc\":\"冰峰巍峨\"}]},{\"title\":\"古城漫步 → 束河\",\"pois\":[{\"name\":\"丽江古城\",\"desc\":\"世界遗产\"},{\"name\":\"束河古镇\",\"desc\":\"宁静致远\"}]}]",
                "丽江");
        // ── 贵阳 ──
        saveRoute("贵阳清凉避暑游", "#27AE60",
                "[\"甲秀楼\",\"黔灵山\",\"青岩古镇\"]",
                "[{\"title\":\"甲秀楼 → 黔灵山\",\"pois\":[{\"name\":\"甲秀楼\",\"desc\":\"城市名片\"},{\"name\":\"黔灵山公园\",\"desc\":\"猕猴乐园\"}]},{\"title\":\"青岩古镇一日\",\"pois\":[{\"name\":\"青岩古镇\",\"desc\":\"明清古韵\"}]}]",
                "贵阳");
        // ── 拉萨 ──
        saveRoute("拉萨朝圣净化之旅", "#E74C3C",
                "[\"布达拉宫\",\"大昭寺\",\"八廓街\"]",
                "[{\"title\":\"布达拉宫朝圣\",\"pois\":[{\"name\":\"布达拉宫\",\"desc\":\"世界屋脊\"}]},{\"title\":\"大昭寺 → 八廓街\",\"pois\":[{\"name\":\"大昭寺\",\"desc\":\"藏传圣地\"},{\"name\":\"八廓街\",\"desc\":\"转经古道\"}]}]",
                "拉萨");
        // ── 郑州 ──
        saveRoute("郑州功夫文化游", "#FF9F43",
                "[\"少林寺\",\"嵩山\",\"河南博物院\"]",
                "[{\"title\":\"少林寺 → 嵩山\",\"pois\":[{\"name\":\"少林寺\",\"desc\":\"武术圣地\"},{\"name\":\"嵩山\",\"desc\":\"中岳名山\"}]},{\"title\":\"河南博物院\",\"pois\":[{\"name\":\"河南博物院\",\"desc\":\"中原宝库\"}]}]",
                "郑州");
        // ── 南昌 ──
        saveRoute("南昌红色文化之旅", "#E74C3C",
                "[\"滕王阁\",\"八一起义纪念馆\",\"绳金塔\"]",
                "[{\"title\":\"滕王阁 → 赣江夜景\",\"pois\":[{\"name\":\"滕王阁\",\"desc\":\"江南名楼\"}]},{\"title\":\"八一起义纪念馆 → 绳金塔美食\",\"pois\":[{\"name\":\"八一起义纪念馆\",\"desc\":\"红色记忆\"},{\"name\":\"绳金塔\",\"desc\":\"南昌味道\"}]}]",
                "南昌");
    }

    private void saveRoute(String name, String color, String pois, String days, String city) {
        Route route = new Route();
        route.setName(name);
        route.setColor(color);
        route.setPois(pois);
        route.setDays(days);
        route.setCity(city);
        routeRepository.save(route);
    }

    private void initChatMessages() {
        saveChatMessage(1L, "assistant",
                "你好！我是智旅AI规划师，可以帮你规划旅行路线、推荐景点和美食。想去哪里玩呢？😊",
                false, 1705305600000L);
        saveChatMessage(1L, "user",
                "推荐一下厦门3天怎么玩",
                false, 1705305660000L);
        saveChatMessage(1L, "assistant",
                "厦门3天经典路线推荐：\n\nDay1：鼓浪屿一日游 → 龙头路美食\nDay2：南普陀寺 → 厦门大学 → 沙坡尾 → 环岛路骑行\nDay3：曾厝垵 → 八市海鲜 → 中山路\n\n需要我详细规划某个景点吗？",
                false, 1705305720000L);
    }

    private void saveChatMessage(Long userId, String role, String content, boolean isStreaming, Long timestamp) {
        ChatMessage message = new ChatMessage();
        message.setUserId(userId);
        message.setRole(role);
        message.setContent(content);
        message.setIsStreaming(isStreaming);
        message.setTimestamp(timestamp);
        chatMessageRepository.save(message);
    }
}
