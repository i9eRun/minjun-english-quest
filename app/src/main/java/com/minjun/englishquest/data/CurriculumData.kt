package com.minjun.englishquest.data

import com.minjun.englishquest.model.DialogueLine
import com.minjun.englishquest.model.LessonDay

/**
 * 로블록스(Roblox), 브롤스타즈(Brawl Stars), 폴가이즈(Fall Guys) 등
 * 초등 4학년 민준이가 좋아하는 게임 스토리로 재구성한 30일 영어 회화 커리큘럼.
 * (2022 개정 초등 3~4학년군 필수 의사소통 표현 & 핵심 문법 100% 반영)
 */
object CurriculumData {

    val allDays: List<LessonDay> = listOf(
        // ==================== 1주차: 로블록스 어드벤처 (Roblox World) ====================
        LessonDay(
            day = 1, week = 1, gameTag = "로블록스",
            title = "로블록스 서버 첫인사",
            subtitle = "How are you? 게임 로비에서 반갑게 인사하기",
            badgeEmoji = "🧱",
            scene = "로블록스 광장 로비에 접속해 친구를 만났어요!",
            lines = listOf(
                DialogueLine("A", "Hello, Minjun! How are you?", "안녕, 민준아! 잘 지냈니?", "헬로우 민준, 하우 알 유"),
                DialogueLine("B", "Hi! I am great, thank you.", "안녕! 난 아주 좋아, 고마워.", "하이, 아이 엠 그레잇 땡큐"),
                DialogueLine("A", "Are you ready for Roblox?", "로블록스 할 준비 됐니?", "알 유 레디 포 로블록스"),
                DialogueLine("B", "Yes, I am! Let's play!", "응, 준비됐어! 같이 하자!", "예스 아이 엠, 렛츠 플레이"),
                DialogueLine("A", "See you in the game!", "게임 안에서 보자!", "씨 유 인 더 게임"),
                DialogueLine("B", "Goodbye! Have fun!", "잘 가! 재미있게 놀아!", "굿바이, 해브 펀")
            )
        ),
        LessonDay(
            day = 2, week = 1, gameTag = "로블록스",
            title = "닉네임과 자기소개",
            subtitle = "What's your name? 게임 친구에게 내 소개하기",
            badgeEmoji = "🪪",
            scene = "로블록스 친구 추가를 하며 서로 소개해요!",
            lines = listOf(
                DialogueLine("A", "Hi! What is your game name?", "안녕! 네 게임 닉네임이 뭐니?", "하이, 왓 이즈 유어 게임 네임"),
                DialogueLine("B", "My name is Minjun. Nice to meet you.", "내 이름은 민준이야. 반가워.", "마이 네임 이즈 민준, 나이스 투 밋 유"),
                DialogueLine("A", "Nice to meet you, too. How old are you?", "나도 반가워. 몇 살이니?", "나이스 투 밋 유 투, 하우 올드 알 유"),
                DialogueLine("B", "I am ten years old.", "나는 열 살이야.", "아이 엠 텐 이어스 올드"),
                DialogueLine("A", "What grade are you in?", "몇 학년이니?", "왓 그레이드 알 유 인"),
                DialogueLine("B", "I am in the fourth grade.", "나는 4학년이야.", "아이 엠 인 더 포스 그레이드")
            )
        ),
        LessonDay(
            day = 3, week = 1, gameTag = "폴가이즈",
            title = "결승선 통과! 기분 최고야",
            subtitle = "Are you happy? 게임 감정과 기분 표현하기",
            badgeEmoji = "🏁",
            scene = "폴가이즈 결승전을 마치고 신나게 이야기해요!",
            lines = listOf(
                DialogueLine("A", "Are you happy today?", "오늘 기분이 좋니?", "알 유 해피 투데이"),
                DialogueLine("B", "Yes, I am very excited!", "응, 나는 정말 신나!", "예스 아이 엠 베리 익사이티드"),
                DialogueLine("A", "Why are you so happy?", "왜 그렇게 기분이 좋아?", "와이 알 유 쏘 해피"),
                DialogueLine("B", "Because I won a gold crown!", "황금 왕관을 따냈거든!", "비커즈 아이 원 어 골드 크라운"),
                DialogueLine("A", "Are you tired now?", "지금 피곤하니?", "알 유 타이어드 나우"),
                DialogueLine("B", "No, I am not. I am ready!", "아니, 안 피곤해. 또 할 준비됐어!", "노 아이 엠 낫, 아이 엠 레디")
            )
        ),
        LessonDay(
            day = 4, week = 1, gameTag = "로블록스",
            title = "이 아이템은 뭐야?",
            subtitle = "What is this? 게임 아이템과 장비 묻고 답하기",
            badgeEmoji = "⚔️",
            scene = "로블록스 보물상자에서 새 장비를 발견했어요!",
            lines = listOf(
                DialogueLine("A", "What is this shiny item?", "이 반짝이는 아이템은 뭐야?", "왓 이즈 디스 샤이니 아이템"),
                DialogueLine("B", "It is my new magic sword.", "이건 내 새 마법 검이야.", "잇 이즈 마이 뉴 매직 소드"),
                DialogueLine("A", "Cool! What is in your bag?", "멋지다! 가방 안에는 뭐가 있어?", "쿨, 왓 이즈 인 유어 백"),
                DialogueLine("B", "A shield and two potions.", "방패 하나랑 물약 두 개가 있어.", "어 쉴드 앤 투 포션즈"),
                DialogueLine("A", "Do you have a jetpack?", "제트팩도 가지고 있니?", "두 유 해브 어 제트팩"),
                DialogueLine("B", "Yes, I do. Watch me fly!", "응, 있어. 내가 나는 거 봐!", "예스 아이 두, 왓치 미 플라이")
            )
        ),
        LessonDay(
            day = 5, week = 1, gameTag = "로블록스",
            title = "아이템 좀 빌려도 될까?",
            subtitle = "Can I use ~? 게임에서 매너 있게 부탁하기",
            badgeEmoji = "🤝",
            scene = "로블록스 협동 맵에서 친구의 장비를 빌려요!",
            lines = listOf(
                DialogueLine("A", "Can I use your speed boots?", "네 스피드 부츠 좀 써도 될까?", "캔 아이 유즈 유어 스피드 부츠"),
                DialogueLine("B", "Sure, here you are.", "물론이지, 여기 있어.", "슈어, 히어 유 알"),
                DialogueLine("A", "Thank you so much!", "정말 고마워!", "땡큐 쏘 머치"),
                DialogueLine("B", "You are welcome.", "천만에.", "유 알 웰컴"),
                DialogueLine("A", "Can I join your team?", "너희 팀에 들어가도 될까?", "캔 아이 조인 유어 팀"),
                DialogueLine("B", "Yes, please join us!", "응, 같이 하자!", "예스 플리즈 조인 어스")
            )
        ),
        LessonDay(
            day = 6, week = 1, gameTag = "폴가이즈",
            title = "어이쿠, 부딪혔네! 미안해",
            subtitle = "I am sorry. 게임 매너 사과와 배려 표현",
            badgeEmoji = "🤸",
            scene = "폴가이즈 점프 발판에서 친구와 쿵 부딪혔어요!",
            lines = listOf(
                DialogueLine("A", "Oops! I pushed you. I am sorry.", "어이쿠! 밀어버렸네. 미안해.", "웁스, 아이 푸시드 유, 아이 엠 쏘리"),
                DialogueLine("B", "That is OK. It is just a game.", "괜찮아. 그냥 게임이잖아.", "댓 이즈 오케이, 잇 이즈 저스트 어 게임"),
                DialogueLine("A", "Are you still on the track?", "아직 트랙 위에 남아 있니?", "알 유 스틸 온 더 트랙"),
                DialogueLine("B", "Yes, I am fine. Good luck!", "응, 난 괜찮아. 행운을 빌어!", "예스 아이 엠 파인, 굿 럭"),
                DialogueLine("A", "Thanks a lot, Minjun!", "정말 고마워, 민준아!", "땡스 어 랏 민준"),
                DialogueLine("B", "No problem! Be careful.", "별말씀을! 조심해서 점프해.", "노 프라블럼, 비 케어풀")
            )
        ),
        LessonDay(
            day = 7, week = 1, gameTag = "로블록스",
            title = "1주차 보스전: 오비(Obby) 점프맵",
            subtitle = "1주차 인사·소개·아이템·허락 종합 롤플레이",
            badgeEmoji = "🏆",
            scene = "1주차 보스 스테이지! 로블록스 점프맵을 함께 깨요!",
            lines = listOf(
                DialogueLine("A", "Hello! What is your name?", "안녕! 네 이름이 뭐니?", "헬로우, 왓 이즈 유어 네임"),
                DialogueLine("B", "I am Minjun. How are you?", "나는 민준이야. 잘 지내니?", "아이 엠 민준, 하우 알 유"),
                DialogueLine("A", "I am great! What is this?", "난 아주 좋아! 이건 뭐야?", "아이 엠 그레잇, 왓 이즈 디스"),
                DialogueLine("B", "It is my super jump coil.", "내 슈퍼 점프 코일이야.", "잇 이즈 마이 슈퍼 점프 코일"),
                DialogueLine("A", "Can I use it, please?", "내가 잠깐 써도 될까?", "캔 아이 유즈 잇 플리즈"),
                DialogueLine("B", "Sure! Here you are.", "물론이지! 여기 있어.", "슈어, 히어 유 알")
            )
        ),

        // ==================== 2주차: 브롤스타즈 배틀 아레나 (Brawl Stars) ====================
        LessonDay(
            day = 8, week = 2, gameTag = "브롤스타즈",
            title = "몇 시에 접속할까?",
            subtitle = "What time is it? 게임 약속 시간 말하기",
            badgeEmoji = "⏰",
            scene = "아침에 일어나 영어 공부와 게임 시간을 정해요!",
            lines = listOf(
                DialogueLine("A", "Wake up, Minjun! What time is it?", "일어나, 민준아! 지금 몇 시니?", "웨이크 업 민준, 왓 타임 이즈 잇"),
                DialogueLine("B", "It is nine o'clock.", "9시예요.", "잇 이즈 나인 어클락"),
                DialogueLine("A", "It is time for English quest!", "영어 퀘스트 할 시간이야!", "잇 이즈 타임 포 잉글리시 퀘스트"),
                DialogueLine("B", "Okay, I am ready!", "네, 준비됐어요!", "오케이, 아이 엠 레디"),
                DialogueLine("A", "What time do we play Brawl Stars?", "몇 시에 브롤스타즈 할까?", "왓 타임 두 위 플레이 브롤 스타즈"),
                DialogueLine("B", "At four o'clock after homework.", "숙제 끝내고 4시에 해요.", "앳 포 어클락 애프터 홈워크")
            )
        ),
        LessonDay(
            day = 9, week = 2, gameTag = "브롤스타즈",
            title = "프로 게이머의 하루 일과",
            subtitle = "What do you do? 공부도 게임도 척척 해내는 루틴",
            badgeEmoji = "🌅",
            scene = "멋진 게이머의 건강한 방학 일과를 이야기해요!",
            lines = listOf(
                DialogueLine("A", "What do you do in the morning?", "아침에 무엇을 하니?", "왓 두 유 두 인 더 모닝"),
                DialogueLine("B", "I study English and eat breakfast.", "영어 공부하고 아침을 먹어.", "아이 스터디 잉글리시 앤 잇 브렉퍼스트"),
                DialogueLine("A", "When do you play games?", "게임은 언제 하니?", "웬 두 유 플레이 게임즈"),
                DialogueLine("B", "I play games after homework.", "숙제를 끝낸 뒤에 게임을 해.", "아이 플레이 게임즈 애프터 홈워크"),
                DialogueLine("A", "What time do you go to bed?", "몇 시에 잠자리에 드니?", "왓 타임 두 유 고 투 베드"),
                DialogueLine("B", "I go to bed at ten.", "나는 10시에 자.", "아이 고 투 베드 앳 텐")
            )
        ),
        LessonDay(
            day = 10, week = 2, gameTag = "브롤스타즈",
            title = "좋아하는 게임과 캐릭터",
            subtitle = "Do you like ~? 최애 게임과 브롤러 이야기하기",
            badgeEmoji = "⭐",
            scene = "친구와 가장 좋아하는 게임과 캐릭터를 공유해요!",
            lines = listOf(
                DialogueLine("A", "Do you like Brawl Stars?", "너는 브롤스타즈 좋아하니?", "두 유 라이크 브롤 스타즈"),
                DialogueLine("B", "Yes, I love Brawl Stars!", "응, 나 브롤스타즈 엄청 좋아해!", "예스, 아이 러브 브롤 스타즈"),
                DialogueLine("A", "Do you like Fall Guys too?", "폴가이즈도 좋아하니?", "두 유 라이크 폴 가이즈 투"),
                DialogueLine("B", "Yes, it is super funny!", "응, 정말 웃기고 재미있어!", "예스, 잇 이즈 슈퍼 퍼니"),
                DialogueLine("A", "Who is your favorite brawler?", "가장 좋아하는 브롤러가 누구야?", "후 이즈 유어 페이버릿 브롤러"),
                DialogueLine("B", "I like Leon best!", "나는 레온이 제일 좋아!", "아이 라이크 레온 베스트")
            )
        ),
        LessonDay(
            day = 11, week = 2, gameTag = "브롤스타즈",
            title = "특수 스킬! 나도 할 수 있어",
            subtitle = "Can you ~? 게임 실력과 특기 말하기",
            badgeEmoji = "⚡",
            scene = "브롤스타즈 연습장에서 멋진 스킬을 뽐내요!",
            lines = listOf(
                DialogueLine("A", "Can you jump over that wall?", "저 벽을 뛰어넘을 수 있니?", "캔 유 점프 오버 댓 월"),
                DialogueLine("B", "Yes, I can jump very high.", "응, 아주 높이 점프할 수 있어.", "예스 아이 캔 점프 베리 하이"),
                DialogueLine("A", "Can you score a goal?", "골을 넣을 수 있니?", "캔 유 스코어 어 골"),
                DialogueLine("B", "Yes, I can! Pass the ball!", "응, 할 수 있어! 공을 패스해 줘!", "예스 아이 캔, 패스 더 볼"),
                DialogueLine("A", "Can you beat this boss?", "이 보스를 이길 수 있니?", "캔 유 빗 디스 보스"),
                DialogueLine("B", "Yes, we can win together!", "응, 우리가 함께 이길 수 있어!", "예스 위 캔 윈 투게더")
            )
        ),
        LessonDay(
            day = 12, week = 2, gameTag = "브롤스타즈",
            title = "브롤 볼 같이 하자!",
            subtitle = "Let's ~! 친구에게 게임 모드 제안하기",
            badgeEmoji = "⚽",
            scene = "브롤스타즈 팀을 꾸려 어떤 모드를 할지 정해요!",
            lines = listOf(
                DialogueLine("A", "Let's play Brawl Ball!", "우리 브롤 볼 하자!", "렛츠 플레이 브롤 볼"),
                DialogueLine("B", "Sounds great! I will defend.", "좋아! 내가 수비할게.", "사운즈 그레잇, 아이 윌 디펜드"),
                DialogueLine("A", "Let's grab ten gems next!", "다음엔 보석 10개 모으기 하자!", "렛츠 그랩 텐 젬즈 넥스트"),
                DialogueLine("B", "Good idea! Watch the bush.", "좋은 생각이야! 수풀을 조심해.", "굿 아이디어, 왓치 더 부시"),
                DialogueLine("A", "Let's open a star drop!", "스타 드롭을 열어 보자!", "렛츠 오픈 어 스타 드롭"),
                DialogueLine("B", "Awesome! Good luck to us!", "최고야! 우리에게 행운을!", "어썸, 굿 럭 투 어스")
            )
        ),
        LessonDay(
            day = 13, week = 2, gameTag = "폴가이즈",
            title = "멋진 스킨 색깔과 등번호",
            subtitle = "What's your favorite ~? 아바타 스킨 꾸미기",
            badgeEmoji = "🎨",
            scene = "폴가이즈 캐릭터의 스킨 색깔과 숫자를 골라요!",
            lines = listOf(
                DialogueLine("A", "What is your favorite color?", "가장 좋아하는 색깔이 뭐니?", "왓 이즈 유어 페이버릿 컬러"),
                DialogueLine("B", "I like blue and gold.", "나는 파란색이랑 황금색이 좋아.", "아이 라이크 블루 앤 골드"),
                DialogueLine("A", "What is your lucky number?", "네 행운의 숫자는 뭐니?", "왓 이즈 유어 럭키 넘버"),
                DialogueLine("B", "My lucky number is seven.", "내 행운의 숫자는 7이야.", "마이 럭키 넘버 이즈 세븐"),
                DialogueLine("A", "Do you like this dragon skin?", "이 드래곤 스킨 마음에 드니?", "두 유 라이크 디스 드래곤 스킨"),
                DialogueLine("B", "Yes, it looks really cool!", "응, 정말 멋져 보여!", "예스, 잇 룩스 리얼리 쿨")
            )
        ),
        LessonDay(
            day = 14, week = 2, gameTag = "브롤스타즈",
            title = "2주차 보스전: 트로피 챔피언전",
            subtitle = "2주차 시간·선호·능력·제안 종합 배틀",
            badgeEmoji = "🥇",
            scene = "2주차 보스 스테이지! 3대3 브롤 아레나 결승전!",
            lines = listOf(
                DialogueLine("A", "What time is it now?", "지금 몇 시야?", "왓 타임 이즈 잇 나우"),
                DialogueLine("B", "It is three o'clock.", "3시야.", "잇 이즈 쓰리 어클락"),
                DialogueLine("A", "Do you like Brawl Ball?", "브롤 볼 좋아하니?", "두 유 라이크 브롤 볼"),
                DialogueLine("B", "Yes, I do. Can you play?", "응, 좋아해. 너도 할 수 있어?", "예스 아이 두, 캔 유 플레이"),
                DialogueLine("A", "Yes, I can! Let's team up!", "응, 할 수 있어! 팀을 이루자!", "예스 아이 캔, 렛츠 팀 업"),
                DialogueLine("B", "Sounds great! Let's win!", "좋아! 이기자!", "사운즈 그레잇, 렛츠 윈")
            )
        ),

        // ==================== 3주차: 폴가이즈 파티 & 게임 상점 (Fall Guys & Shop) ====================
        LessonDay(
            day = 15, week = 3, gameTag = "폴가이즈",
            title = "눈보라 얼음 맵 탐험",
            subtitle = "How is the weather? 맵 날씨와 겨울 복장 말하기",
            badgeEmoji = "⛄",
            scene = "폴가이즈 겨울 시즌 얼음 맵이 시작됐어요!",
            lines = listOf(
                DialogueLine("A", "How is the weather on this map?", "이 맵의 날씨가 어때?", "하우 이즈 더 웨더 온 디스 맵"),
                DialogueLine("B", "It is cold and snowy.", "춥고 눈이 와요.", "잇 이즈 콜드 앤 스노위"),
                DialogueLine("A", "Put on your winter skin!", "겨울 스킨을 입어!", "풋 온 유어 윈터 스킨"),
                DialogueLine("B", "Okay! Watch out for the ice.", "좋아! 빙판길을 조심해.", "오케이, 왓치 아웃 포 더 아이스"),
                DialogueLine("A", "Can we slide down the hill?", "언덕 아래로 미끄러져 내려갈까?", "캔 위 슬라이드 다운 더 힐"),
                DialogueLine("B", "Yay! I love snow maps.", "야호! 나는 눈 맵이 좋아.", "예이, 아이 러브 스노우 맵스")
            )
        ),
        LessonDay(
            day = 16, week = 3, gameTag = "게임방",
            title = "내 헤드셋 어디 있지?",
            subtitle = "Where is ~? 방에서 게임 장비 위치 찾기",
            badgeEmoji = "🎧",
            scene = "게임을 시작하기 전에 헤드셋과 충전기를 찾아요!",
            lines = listOf(
                DialogueLine("A", "Where is my headset?", "내 헤드셋 어디 있지?", "웨어 이즈 마이 헤드셋"),
                DialogueLine("B", "It is on the desk.", "책상 위에 있어.", "잇 이즈 온 더 데스크"),
                DialogueLine("A", "Where is my game pad?", "내 게임 패드는 어디 있어?", "웨어 이즈 마이 게임 패드"),
                DialogueLine("B", "It is under the chair.", "의자 아래에 있어.", "잇 이즈 언더 더 체어"),
                DialogueLine("A", "Oh, where are my cards?", "어, 내 게임 카드들은 어디 있지?", "오, 웨어 알 마이 카즈"),
                DialogueLine("B", "They are in the box.", "상자 안에 있어.", "데이 알 인 더 박스")
            )
        ),
        LessonDay(
            day = 17, week = 3, gameTag = "로블록스",
            title = "로블록스 버거 타이쿤 주문",
            subtitle = "What do you want? 타이쿤 가게에서 음식 주문하기",
            badgeEmoji = "🍔",
            scene = "로블록스 햄버거 타이쿤 가게에서 손님과 대화해요!",
            lines = listOf(
                DialogueLine("A", "Welcome! What do you want?", "어서 오세요! 무엇을 원하시나요?", "웰컴, 왓 두 유 원트"),
                DialogueLine("B", "I want a cheese burger, please.", "치즈버거 하나 주세요.", "아이 원트 어 치즈 버거 플리즈"),
                DialogueLine("A", "Anything to drink?", "마실 것도 필요하세요?", "애니씽 투 드링크"),
                DialogueLine("B", "Orange juice, please.", "오렌지 주스 주세요.", "오렌지 주스 플리즈"),
                DialogueLine("A", "For here or to go?", "매장에서 드시나요, 포장인가요?", "포 히어 오어 투 고"),
                DialogueLine("B", "For here, thank you.", "여기서 먹을게요, 감사합니다.", "포 히어, 땡큐")
            )
        ),
        LessonDay(
            day = 18, week = 3, gameTag = "로블록스",
            title = "피자 파티 에너지 충전!",
            subtitle = "How is ~? 맛 표현과 간식 이야기하기",
            badgeEmoji = "🍕",
            scene = "게임 한 판 이기고 피자로 에너지를 채워요!",
            lines = listOf(
                DialogueLine("A", "How is the pizza?", "피자 맛이 어때?", "하우 이즈 더 피자"),
                DialogueLine("B", "It is so delicious!", "정말 맛있어요!", "잇 이즈 쏘 딜리셔스"),
                DialogueLine("A", "Do you want some more?", "좀 더 먹을래?", "두 유 원트 썸 모어"),
                DialogueLine("B", "Yes, please! One more slice.", "네, 주세요! 한 조각 더요.", "예스 플리즈, 원 모어 슬라이스"),
                DialogueLine("A", "How about this spicy chicken?", "이 매운 치킨은 어때?", "하우 어바웃 디스 스파이시 치킨"),
                DialogueLine("B", "It is spicy, but yummy!", "맵지만 맛있어요!", "잇 이즈 스파이시, 벗 야미")
            )
        ),
        LessonDay(
            day = 19, week = 3, gameTag = "로블록스",
            title = "아이템 상점 쇼핑하기",
            subtitle = "How much is ~? 스킨과 아이템 가격 묻고 사기",
            badgeEmoji = "💎",
            scene = "게임 상점에서 멋진 로봇 스킨 가격을 물어봐요!",
            lines = listOf(
                DialogueLine("A", "May I help you?", "무엇을 도와드릴까요?", "메이 아이 헬프 유"),
                DialogueLine("B", "Yes, please. How much is this skin?", "네. 이 스킨은 얼마인가요?", "예스 플리즈, 하우 머치 이즈 디스 스킨"),
                DialogueLine("A", "It is ten coins.", "10코인이에요.", "잇 이즈 텐 코인즈"),
                DialogueLine("B", "How much is that cape?", "저 망토는 얼마인가요?", "하우 머치 이즈 댓 케이프"),
                DialogueLine("A", "It is five coins.", "5코인이에요.", "잇 이즈 파이브 코인즈"),
                DialogueLine("B", "I will take the skin, please.", "스킨으로 살게요.", "아이 윌 테이크 더 스킨 플리즈")
            )
        ),
        LessonDay(
            day = 20, week = 3, gameTag = "폴가이즈",
            title = "주말 토너먼트는 무슨 요일?",
            subtitle = "What day is it? 요일과 주말 이벤트 계획 말하기",
            badgeEmoji = "📅",
            scene = "주말 폴가이즈 대회 일정을 확인해요!",
            lines = listOf(
                DialogueLine("A", "What day is it today?", "오늘 무슨 요일이야?", "왓 데이 이즈 잇 투데이"),
                DialogueLine("B", "It is Friday!", "금요일이야!", "잇 이즈 프라이데이"),
                DialogueLine("A", "Do you have plans on Saturday?", "토요일에 계획이 있니?", "두 유 해브 플랜즈 온 새러데이"),
                DialogueLine("B", "Yes, I will join the party cup.", "응, 파티 컵 대회에 참가할 거야.", "예스, 아이 윌 조인 더 파티 컵"),
                DialogueLine("A", "What about Sunday?", "일요일에는 뭐 해?", "왓 어바웃 선데이"),
                DialogueLine("B", "I will visit my grandma.", "할머니 댁에 갈 거야.", "아이 윌 비짓 마이 그랜마")
            )
        ),
        LessonDay(
            day = 21, week = 3, gameTag = "폴가이즈",
            title = "3주차 보스전: 크라운 쇼핑 페스티벌",
            subtitle = "3주차 날씨·위치·주문·쇼핑 종합 퀘스트",
            badgeEmoji = "👑",
            scene = "3주차 보스 스테이지! 게임 마을 상점과 식당 투어!",
            lines = listOf(
                DialogueLine("A", "How is the weather outside?", "밖의 날씨가 어때?", "하우 이즈 더 웨더 아웃사이드"),
                DialogueLine("B", "It is sunny! Let's go out.", "화창해요! 밖에 나가요.", "잇 이즈 써니, 렛츠 고 아웃"),
                DialogueLine("A", "What do you want to eat?", "뭐 먹고 싶어?", "왓 두 유 원트 투 잇"),
                DialogueLine("B", "I want pizza and juice.", "피자랑 주스가 먹고 싶어요.", "아이 원트 피자 앤 주스"),
                DialogueLine("A", "How much is this gold crown?", "이 황금 왕관은 얼마인가요?", "하우 머치 이즈 디스 골드 크라운"),
                DialogueLine("B", "It is four coins.", "4코인이에요.", "잇 이즈 포 코인즈")
            )
        ),

        // ==================== 4주차: 가족 협동·펫 시뮬·미래 게임 개발자 ====================
        LessonDay(
            day = 22, week = 4, gameTag = "로블록스",
            title = "우리 가족 스쿼드 소개",
            subtitle = "Who is he/she? 가족 소개하기",
            badgeEmoji = "👨‍👩‍👦",
            scene = "친구에게 우리 가족을 게임 스쿼드처럼 소개해요!",
            lines = listOf(
                DialogueLine("A", "Who is he in this photo?", "이 사진 속 남자분은 누구니?", "후 이즈 히 인 디스 포토"),
                DialogueLine("B", "He is my dad. He is very strong.", "우리 아빠야. 정말 힘이 세셔.", "히 이즈 마이 대드, 히 이즈 베리 스트롱"),
                DialogueLine("A", "Who is she?", "이 여자분은 누구니?", "후 이즈 쉬"),
                DialogueLine("B", "She is my mom. She cooks well.", "우리 엄마야. 요리를 잘하셔.", "쉬 이즈 마이 맘, 쉬 쿡스 웰"),
                DialogueLine("A", "Do you play games with family?", "가족이랑도 게임하니?", "두 유 플레이 게임즈 윗 패밀리"),
                DialogueLine("B", "Yes, I love my family very much.", "응, 나는 우리 가족을 정말 사랑해.", "예스, 아이 러브 마이 패밀리 베리 머치")
            )
        ),
        LessonDay(
            day = 23, week = 4, gameTag = "로블록스",
            title = "펫 시뮬레이터 동물원",
            subtitle = "How many ~? 귀여운 펫과 동물 숫자 세기",
            badgeEmoji = "🦁",
            scene = "로블록스 펫 시뮬레이터에서 희귀 펫들을 구경해요!",
            lines = listOf(
                DialogueLine("A", "Look over there! What are those?", "저기 봐! 저것들은 뭐야?", "룩 오버 데어, 왓 알 도즈"),
                DialogueLine("B", "They are huge lions!", "거대한 사자 펫들이야!", "데이 알 휴즈 라이언즈"),
                DialogueLine("A", "How many lions do you have?", "사자가 몇 마리 있니?", "하우 매니 라이언즈 두 유 해브"),
                DialogueLine("B", "I have three lions.", "사자 세 마리가 있어.", "아이 해브 쓰리 라이언즈"),
                DialogueLine("A", "What is your favorite pet?", "가장 좋아하는 펫이 뭐야?", "왓 이즈 유어 페이버릿 펫"),
                DialogueLine("B", "I like tigers and dragons.", "나는 호랑이랑 드래곤이 좋아.", "아이 라이크 타이거즈 앤 드래곤즈")
            )
        ),
        LessonDay(
            day = 24, week = 4, gameTag = "브롤스타즈",
            title = "지금 무슨 게임 중이야?",
            subtitle = "What are you doing? 현재 진행형으로 말하기",
            badgeEmoji = "📱",
            scene = "친구와 채팅하며 지금 무엇을 하는지 물어봐요!",
            lines = listOf(
                DialogueLine("A", "Hi, Minjun! What are you doing?", "안녕, 민준아! 지금 뭐 하고 있어?", "하이 민준, 왓 알 유 두잉"),
                DialogueLine("B", "I am building a Roblox house.", "로블록스 집을 짓고 있어.", "아이 엠 빌딩 어 로블록스 하우스"),
                DialogueLine("A", "Is it fun?", "재미있니?", "이즈 잇 펀"),
                DialogueLine("B", "Yes! What are you doing now?", "응! 너는 지금 뭐 해?", "예스, 왓 알 유 두잉 나우"),
                DialogueLine("A", "I am watching a game video.", "나는 게임 영상을 보고 있어.", "아이 엠 왓칭 어 게임 비디오"),
                DialogueLine("B", "Cool! Talk to you later.", "멋지다! 이따 또 얘기하자.", "쿨, 톡 투 유 레이터")
            )
        ),
        LessonDay(
            day = 25, week = 4, gameTag = "건강미션",
            title = "잠깐! 눈과 몸을 쉬어 주자",
            subtitle = "What is wrong? 아플 때 표현하고 쉬기",
            badgeEmoji = "🩺",
            scene = "게임을 오래 해서 피곤한 친구에게 휴식을 권해요!",
            lines = listOf(
                DialogueLine("A", "What is wrong? You look tired.", "무슨 일이야? 피곤해 보여.", "왓 이즈 롱, 유 룩 타이어드"),
                DialogueLine("B", "I have a cold.", "감기에 걸렸어.", "아이 해브 어 콜드"),
                DialogueLine("A", "Oh no! Do you have a headache?", "저런! 머리도 아프니?", "오 노, 두 유 해브 어 헤드에이크"),
                DialogueLine("B", "A little bit. My eyes are tired.", "조금 아파. 눈도 피곤해.", "어 리틀 빗, 마이 아이즈 알 타이어드"),
                DialogueLine("A", "Drink warm water and get some rest.", "따뜻한 물 마시고 푹 쉬어.", "드링크 웜 워터 앤 겟 썸 레스트"),
                DialogueLine("B", "Thank you for caring.", "걱정해 줘서 고마워.", "땡큐 포 케어링")
            )
        ),
        LessonDay(
            day = 26, week = 4, gameTag = "로블록스",
            title = "비밀 보물섬 길 안내하기",
            subtitle = "Go straight & turn left 맵 길 찾기 표현",
            badgeEmoji = "🧭",
            scene = "로블록스 거대 도시 맵에서 보물상자 길을 알려줘요!",
            lines = listOf(
                DialogueLine("A", "Excuse me. Where is the secret shop?", "실례합니다. 비밀 상점이 어디 있나요?", "익스큐즈 미, 웨어 이즈 더 시크릿 샵"),
                DialogueLine("B", "Go straight two blocks.", "두 블록 앞으로 쭉 가세요.", "고 스트레이트 투 블락스"),
                DialogueLine("A", "And then what?", "그다음에는요?", "앤 덴 왓"),
                DialogueLine("B", "Turn left at the tower.", "타워에서 왼쪽으로 도세요.", "턴 레프트 앳 더 타워"),
                DialogueLine("A", "Is it next to the park?", "공원 옆에 있나요?", "이즈 잇 넥스트 투 더 파크"),
                DialogueLine("B", "Yes! You can find it easily.", "네! 쉽게 찾으실 수 있어요.", "예스, 유 캔 파인드 잇 이질리")
            )
        ),
        LessonDay(
            day = 27, week = 4, gameTag = "미래의꿈",
            title = "나의 꿈은 멋진 게임 개발자!",
            subtitle = "What do you want to be? 장래희망 영어로 말하기",
            badgeEmoji = "🚀",
            scene = "커서 어떤 멋진 게임을 만들고 싶은지 이야기해요!",
            lines = listOf(
                DialogueLine("A", "What do you want to be?", "너는 커서 뭐가 되고 싶니?", "왓 두 유 원트 투 비"),
                DialogueLine("B", "I want to be a game maker.", "나는 게임 개발자가 되고 싶어.", "아이 원트 투 비 어 게임 메이커"),
                DialogueLine("A", "Wow! Why a game maker?", "우와! 왜 게임 개발자가 되고 싶어?", "와우, 와이 어 게임 메이커"),
                DialogueLine("B", "Because I want to make cool maps.", "멋진 게임 맵을 만들고 싶거든.", "비커즈 아이 원트 투 메이크 쿨 맵스"),
                DialogueLine("A", "You will be a great creator!", "넌 훌륭한 크리에이터가 될 거야!", "유 윌 비 어 그레잇 크리에이터"),
                DialogueLine("B", "Thank you! I will try my best.", "고마워! 최선을 다할게.", "땡큐, 아이 윌 트라이 마이 베스트")
            )
        ),
        LessonDay(
            day = 28, week = 4, gameTag = "로블록스",
            title = "4주차 보스전: 드래곤 아일랜드 탐험",
            subtitle = "4주차 가족·길 안내·펫 세기 종합 퀘스트",
            badgeEmoji = "🌟",
            scene = "4주차 보스 스테이지! 비밀 드래곤 섬을 탐험해요!",
            lines = listOf(
                DialogueLine("A", "Who is on your team today?", "오늘 누구랑 같은 팀이니?", "후 이즈 온 유어 팀 투데이"),
                DialogueLine("B", "I am here with my family.", "가족이랑 같이 왔어.", "아이 엠 히어 윗 마이 패밀리"),
                DialogueLine("A", "Where is the dragon gate?", "드래곤 게이트가 어디야?", "웨어 이즈 더 드래곤 게이트"),
                DialogueLine("B", "Go straight and turn right.", "쭉 가서 오른쪽으로 돌아.", "고 스트레이트 앤 턴 라이트"),
                DialogueLine("A", "How many dragons are there?", "드래곤이 몇 마리 있어?", "하우 매니 드래곤즈 알 데어"),
                DialogueLine("B", "There are two cute dragons!", "귀여운 드래곤 두 마리가 있어!", "데어 알 투 큐트 드래곤즈")
            )
        ),

        // ==================== 파이널: 글로벌 서버 & 그랜드 챔피언십 ====================
        LessonDay(
            day = 29, week = 4, gameTag = "글로벌서버",
            title = "글로벌 서버 외국인 친구 사귀기",
            subtitle = "배운 표현 총출동! 해외 게이머와 영어 대화",
            badgeEmoji = "🌍",
            scene = "글로벌 게임 서버에서 만난 외국인 친구와 대화해요!",
            lines = listOf(
                DialogueLine("A", "Hi! Where are you from?", "안녕! 어느 나라에서 왔니?", "하이, 웨어 알 유 프롬"),
                DialogueLine("B", "I am from Korea. My name is Minjun.", "한국에서 왔어. 내 이름은 민준이야.", "아이 엠 프롬 코리아, 마이 네임 이즈 민준"),
                DialogueLine("A", "Nice to meet you! What games do you like?", "반가워! 어떤 게임을 좋아해?", "나이스 투 밋 유, 왓 게임즈 두 유 라이크"),
                DialogueLine("B", "I like Roblox and Brawl Stars.", "나는 로블록스랑 브롤스타즈를 좋아해.", "아이 라이크 로블록스 앤 브롤 스타즈"),
                DialogueLine("A", "What is your favorite Korean food?", "가장 좋아하는 한국 음식은 뭐야?", "왓 이즈 유어 페이버릿 코리안 푸드"),
                DialogueLine("B", "I love bulgogi and tteokbokki!", "나는 불고기랑 떡볶이를 좋아해!", "아이 러브 불고기 앤 떡볶이")
            )
        ),
        LessonDay(
            day = 30, week = 4, gameTag = "그랜드파이널",
            title = "최종 보스전: 그랜드 영어 챔피언!",
            subtitle = "30일 올 클리어! 4학년 영어 마스터 졸업전",
            badgeEmoji = "👑",
            scene = "드디어 마지막 스테이지! 전설의 드래곤과 함께 챔피언 등극!",
            lines = listOf(
                DialogueLine("A", "Congratulations, Minjun! You cleared all stages!", "축하해, 민준아! 모든 스테이지를 깼어!", "콩그래츄레이션즈 민준, 유 클리어드 올 스테이지즈"),
                DialogueLine("B", "Thank you! Speaking English is fun now.", "고마워! 이제 영어 말하기가 재미있어.", "땡큐, 스피킹 잉글리시 이즈 펀 나우"),
                DialogueLine("A", "Are you ready for the fourth grade?", "4학년 될 준비 됐니?", "알 유 레디 포 더 포스 그레이드"),
                DialogueLine("B", "Yes, I am! I am very confident.", "응, 준비됐어! 자신감이 넘쳐.", "예스 아이 엠, 아이 엠 베리 컨피던트"),
                DialogueLine("A", "You are a true English champion!", "너는 진짜 영어 챔피언이야!", "유 알 어 트루 잉글리시 챔피언"),
                DialogueLine("B", "I am proud of myself! GG!", "나 자신이 자랑스러워! 최고의 게임!", "아이 엠 프라우드 오브 마이셀프, 지지")
            )
        )
    )

    fun getDay(dayNumber: Int): LessonDay =
        allDays.firstOrNull { it.day == dayNumber } ?: allDays.first()
}
