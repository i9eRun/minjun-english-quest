package com.minjun.englishquest.data

import com.minjun.englishquest.model.DialogueLine
import com.minjun.englishquest.model.LessonDay

object CurriculumData {

    val allDays: List<LessonDay> = listOf(
        // ==================== 1주차: 새 학년, 새 친구와 인사하기 ====================
        LessonDay(
            day = 1, week = 1,
            title = "반가운 첫인사",
            subtitle = "How are you? 안부 묻고 답하기",
            badgeEmoji = "👋",
            scene = "새 학기 교실에서 친구를 만났어요!",
            lines = listOf(
                DialogueLine("A", "Hello, Minjun! How are you?", "안녕, 민준아! 잘 지냈니?", "헬로우 민준, 하우 알 유"),
                DialogueLine("B", "Hi! I am great, thank you.", "안녕! 난 아주 좋아, 고마워.", "하이, 아이 엠 그레잇 땡큐"),
                DialogueLine("A", "Are you ready for school?", "학교 갈 준비 됐니?", "알 유 레디 포 스쿨"),
                DialogueLine("B", "Yes, I am! Let's go!", "응, 준비됐어! 같이 가자!", "예스 아이 엠, 렛츠 고"),
                DialogueLine("A", "See you later!", "나중에 또 보자!", "씨 유 레이터"),
                DialogueLine("B", "Goodbye! Have a nice day.", "잘 가! 좋은 하루 보내.", "굿바이, 해브 어 나이스 데이")
            )
        ),
        LessonDay(
            day = 2, week = 1,
            title = "멋진 자기소개",
            subtitle = "What's your name? 이름과 학년 소개하기",
            badgeEmoji = "🎒",
            scene = "새로 전학 온 외국인 친구에게 인사해요!",
            lines = listOf(
                DialogueLine("A", "Hi! What's your name?", "안녕! 네 이름이 뭐니?", "하이, 왓츠 유어 네임"),
                DialogueLine("B", "My name is Minjun. Nice to meet you.", "내 이름은 민준이야. 만나서 반가워.", "마이 네임 이즈 민준, 나이스 투 밋 유"),
                DialogueLine("A", "Nice to meet you, too. How old are you?", "나도 반가워. 너는 몇 살이니?", "나이스 투 밋 유 투, 하우 올드 알 유"),
                DialogueLine("B", "I am ten years old.", "나는 열 살이야.", "아이 엠 텐 이어스 올드"),
                DialogueLine("A", "What grade are you in?", "너는 몇 학년이니?", "왓 그레이드 알 유 인"),
                DialogueLine("B", "I am in the fourth grade.", "나는 4학년이야.", "아이 엠 인 더 포스 그레이드")
            )
        ),
        LessonDay(
            day = 3, week = 1,
            title = "오늘 기분 어때?",
            subtitle = "감정과 상태 묻고 말하기",
            badgeEmoji = "😄",
            scene = "쉬는 시간에 친구와 기분을 이야기해요.",
            lines = listOf(
                DialogueLine("A", "Are you happy today?", "오늘 기분이 좋니?", "알 유 해피 투데이"),
                DialogueLine("B", "Yes, I am very excited!", "응, 나는 정말 신나!", "예스 아이 엠 베리 익사이티드"),
                DialogueLine("A", "Why are you so happy?", "왜 그렇게 기분이 좋아?", "와이 알 유 쏘 해피"),
                DialogueLine("B", "Because we have gym class today.", "오늘 체육 시간이 있거든.", "비커즈 위 해브 짐 클래스 투데이"),
                DialogueLine("A", "Are you hungry now?", "지금 배고프니?", "알 유 헝그리 나우"),
                DialogueLine("B", "No, I am not. I am full.", "아니, 안 배고파. 배불러.", "노 아이 엠 낫, 아이 엠 풀")
            )
        ),
        LessonDay(
            day = 4, week = 1,
            title = "이건 뭐야? 학용품 탐험",
            subtitle = "What's this? 물건 묻고 답하기",
            badgeEmoji = "✏️",
            scene = "책상 위에 있는 새 학용품을 구경해요.",
            lines = listOf(
                DialogueLine("A", "What is this?", "이건 뭐야?", "왓 이즈 디스"),
                DialogueLine("B", "It is my new pencil case.", "이건 내 새 필통이야.", "잇 이즈 마이 뉴 펜슬 케이스"),
                DialogueLine("A", "Cool! What is in it?", "멋지다! 그 안에 뭐가 들었어?", "쿨, 왓 이즈 인 잇"),
                DialogueLine("B", "A ruler and two pencils.", "자 하나랑 연필 두 자루가 있어.", "어 룰러 앤 투 펜슬즈"),
                DialogueLine("A", "Do you have a glue stick?", "딱풀 가지고 있니?", "두 유 해브 어 글루 스틱"),
                DialogueLine("B", "Yes, I do. Look here.", "응, 있어. 여기 봐.", "예스 아이 두, 룩 히어")
            )
        ),
        LessonDay(
            day = 5, week = 1,
            title = "빌려줄 수 있어?",
            subtitle = "Can I use ~? 정중하게 허락 구하기",
            badgeEmoji = "🤝",
            scene = "미술 시간에 지우개와 가위가 필요해요.",
            lines = listOf(
                DialogueLine("A", "Can I use your eraser?", "네 지우개 좀 써도 될까?", "캔 아이 유즈 유어 이레이저"),
                DialogueLine("B", "Sure, here you are.", "물론이지, 여기 있어.", "슈어, 히어 유 알"),
                DialogueLine("A", "Thank you so much!", "정말 고마워!", "땡큐 쏘 머치"),
                DialogueLine("B", "You are welcome.", "천만에.", "유 알 웰컴"),
                DialogueLine("A", "Can I open the window?", "창문을 열어도 될까?", "캔 아이 오픈 더 윈도우"),
                DialogueLine("B", "Yes, please open it.", "응, 열어 줘.", "예스 플리즈 오픈 잇")
            )
        ),
        LessonDay(
            day = 6, week = 1,
            title = "미안해, 괜찮아!",
            subtitle = "사과하고 배려하며 답하기",
            badgeEmoji = "💛",
            scene = "복도에서 친구와 살짝 부딪혔어요.",
            lines = listOf(
                DialogueLine("A", "Oops! I am sorry.", "어이쿠! 미안해.", "웁스, 아이 엠 쏘리"),
                DialogueLine("B", "That is OK. Are you hurt?", "괜찮아. 다치지 않았니?", "댓 이즈 오케이, 알 유 허트"),
                DialogueLine("A", "No, I am fine. Thank you.", "아니, 괜찮아. 고마워.", "노 아이 엠 파인, 땡큐"),
                DialogueLine("B", "Here is your notebook.", "여기 네 공책 떨어졌어.", "히어 이즈 유어 노트북"),
                DialogueLine("A", "Thanks a lot, Minjun!", "정말 고마워, 민준아!", "땡스 어 랏 민준"),
                DialogueLine("B", "No problem! Be careful.", "별말씀을! 조심해.", "노 프라블럼, 비 케어풀")
            )
        ),
        LessonDay(
            day = 7, week = 1,
            title = "1주차 챌린지: 새 학기 교실",
            subtitle = "1주차 핵심 표현 종합 롤플레이",
            badgeEmoji = "🏆",
            scene = "1주차 보스 스테이지! 교실에서 친구와 자연스럽게 대화해요.",
            lines = listOf(
                DialogueLine("A", "Hello! What is your name?", "안녕! 네 이름이 뭐니?", "헬로우, 왓 이즈 유어 네임"),
                DialogueLine("B", "I am Minjun. How are you?", "나는 민준이야. 잘 지내니?", "아이 엠 민준, 하우 알 유"),
                DialogueLine("A", "I am great! What is this?", "난 아주 좋아! 이건 뭐야?", "아이 엠 그레잇, 왓 이즈 디스"),
                DialogueLine("B", "It is my robot eraser.", "내 로봇 지우개야.", "잇 이즈 마이 로봇 이레이저"),
                DialogueLine("A", "Can I use it, please?", "내가 잠깐 써도 될까?", "캔 아이 유즈 잇 플리즈"),
                DialogueLine("B", "Sure! Here you are.", "물론이지! 여기 있어.", "슈어, 히어 유 알")
            )
        ),

        // ==================== 2주차: 민준이의 신나는 하루와 취미 ====================
        LessonDay(
            day = 8, week = 2,
            title = "지금 몇 시야?",
            subtitle = "What time is it? 시간 묻고 답하기",
            badgeEmoji = "⏰",
            scene = "아침에 일어나 시계를 확인해요.",
            lines = listOf(
                DialogueLine("A", "Wake up, Minjun! What time is it?", "일어나, 민준아! 지금 몇 시니?", "웨이크 업 민준, 왓 타임 이즈 잇"),
                DialogueLine("B", "It is eight o'clock.", "8시예요.", "잇 이즈 에잇 어클락"),
                DialogueLine("A", "It is time for breakfast.", "아침 먹을 시간이야.", "잇 이즈 타임 포 브렉퍼스트"),
                DialogueLine("B", "Okay, I am coming!", "네, 지금 가요!", "오케이, 아이 엠 커밍"),
                DialogueLine("A", "What time do we study English?", "몇 시에 영어 공부하니?", "왓 타임 두 위 스터디 잉글리시"),
                DialogueLine("B", "At nine o'clock every morning.", "매일 아침 9시에요.", "앳 나인 어클락 에브리 모닝")
            )
        ),
        LessonDay(
            day = 9, week = 2,
            title = "나의 하루 일과",
            subtitle = "일과와 행동 영어로 말하기",
            badgeEmoji = "🌅",
            scene = "방학 동안 하루를 어떻게 보내는지 이야기해요.",
            lines = listOf(
                DialogueLine("A", "What do you do in the morning?", "아침에 무엇을 하니?", "왓 두 유 두 인 더 모닝"),
                DialogueLine("B", "I brush my teeth and eat breakfast.", "이를 닦고 아침을 먹어.", "아이 브러시 마이 티스 앤 잇 브렉퍼스트"),
                DialogueLine("A", "When do you do your homework?", "숙제는 언제 하니?", "웬 두 유 두 유어 홈워크"),
                DialogueLine("B", "I do my homework after lunch.", "점심 먹고 숙제를 해.", "아이 두 마이 홈워크 애프터 런치"),
                DialogueLine("A", "What time do you go to bed?", "몇 시에 잠자리에 드니?", "왓 타임 두 유 고 투 베드"),
                DialogueLine("B", "I go to bed at ten.", "나는 10시에 자.", "아이 고 투 베드 앳 텐")
            )
        ),
        LessonDay(
            day = 10, week = 2,
            title = "좋아하는 스포츠",
            subtitle = "Do you like ~? 취미와 운동 묻기",
            badgeEmoji = "⚽",
            scene = "운동장에서 좋아하는 스포츠 이야기를 나눠요!",
            lines = listOf(
                DialogueLine("A", "Do you like soccer?", "너는 축구 좋아하니?", "두 유 라이크 사커"),
                DialogueLine("B", "Yes, I love soccer!", "응, 나 축구 엄청 좋아해!", "예스, 아이 러브 사커"),
                DialogueLine("A", "Do you like baseball too?", "야구도 좋아하니?", "두 유 라이크 베이스볼 투"),
                DialogueLine("B", "Yes, I play it with my dad.", "응, 아빠랑 같이 해.", "예스, 아이 플레이 잇 윗 마이 대드"),
                DialogueLine("A", "Who is your favorite player?", "가장 좋아하는 선수가 누구야?", "후 이즈 유어 페이버릿 플레이어"),
                DialogueLine("B", "I like Son Heung-min best.", "나는 손흥민 선수가 제일 좋아.", "아이 라이크 손흥민 베스트")
            )
        ),
        LessonDay(
            day = 11, week = 2,
            title = "나도 할 수 있어!",
            subtitle = "Can you ~? 할 수 있는 일 말하기",
            badgeEmoji = "🏊",
            scene = "친구와 각자 잘하는 특기를 자랑해요.",
            lines = listOf(
                DialogueLine("A", "Can you swim?", "너는 수영할 수 있니?", "캔 유 스윔"),
                DialogueLine("B", "Yes, I can swim very well.", "응, 나는 수영을 아주 잘해.", "예스 아이 캔 스윔 베리 웰"),
                DialogueLine("A", "Can you ride a bike?", "자전거 탈 수 있니?", "캔 유 라이드 어 바이크"),
                DialogueLine("B", "Yes, I can! It is so fun.", "응, 탈 수 있어! 정말 재미있어.", "예스 아이 캔, 잇 이즈 쏘 펀"),
                DialogueLine("A", "Can you ski?", "스키도 탈 수 있니?", "캔 유 스키"),
                DialogueLine("B", "No, I can't, but I want to learn.", "아니, 못 타. 하지만 배우고 싶어.", "노 아이 캔트, 벗 아이 원트 투 런")
            )
        ),
        LessonDay(
            day = 12, week = 2,
            title = "같이 놀자!",
            subtitle = "Let's ~! 놀이 제안하고 답하기",
            badgeEmoji = "🏀",
            scene = "오후에 친구와 신나게 놀기로 약속해요.",
            lines = listOf(
                DialogueLine("A", "Let's play basketball!", "우리 농구하자!", "렛츠 플레이 배스킷볼"),
                DialogueLine("B", "Sounds great! I have a ball.", "좋아! 내가 공 가지고 있어.", "사운즈 그레잇, 아이 해브 어 볼"),
                DialogueLine("A", "Where shall we meet?", "어디서 만날까?", "웨어 쉘 위 밋"),
                DialogueLine("B", "Let's meet at the park.", "공원에서 만나자.", "렛츠 밋 앳 더 파크"),
                DialogueLine("A", "Let's play board games later.", "이따가 보드게임도 하자.", "렛츠 플레이 보드 게임즈 레이터"),
                DialogueLine("B", "Good idea! See you soon.", "좋은 생각이야! 이따 봐.", "굿 아이디어, 씨 유 쑨")
            )
        ),
        LessonDay(
            day = 13, week = 2,
            title = "좋아하는 색깔과 숫자",
            subtitle = "What's your favorite ~? 취향 말하기",
            badgeEmoji = "🎨",
            scene = "유니폼 색깔과 등번호를 고르고 있어요.",
            lines = listOf(
                DialogueLine("A", "What is your favorite color?", "가장 좋아하는 색깔이 뭐니?", "왓 이즈 유어 페이버릿 컬러"),
                DialogueLine("B", "I like blue and yellow.", "나는 파란색이랑 노란색이 좋아.", "아이 라이크 블루 앤 옐로우"),
                DialogueLine("A", "What is your lucky number?", "네 행운의 숫자는 뭐니?", "왓 이즈 유어 럭키 넘버"),
                DialogueLine("B", "My lucky number is seven.", "내 행운의 숫자는 7이야.", "마이 럭키 넘버 이즈 세븐"),
                DialogueLine("A", "Do you like this red cap?", "이 빨간 모자 마음에 드니?", "두 유 라이크 디스 레드 캡"),
                DialogueLine("B", "Yes, it looks really cool!", "응, 정말 멋져 보여!", "예스, 잇 룩스 리얼리 쿨")
            )
        ),
        LessonDay(
            day = 14, week = 2,
            title = "2주차 챌린지: 운동장 약속",
            subtitle = "2주차 시간·운동·제안 표현 종합전",
            badgeEmoji = "🥇",
            scene = "2주차 보스 스테이지! 친구와 신나는 방과 후 약속을 잡아요.",
            lines = listOf(
                DialogueLine("A", "What time is it now?", "지금 몇 시야?", "왓 타임 이즈 잇 나우"),
                DialogueLine("B", "It is three o'clock.", "3시야.", "잇 이즈 쓰리 어클락"),
                DialogueLine("A", "Do you like soccer?", "축구 좋아하니?", "두 유 라이크 사커"),
                DialogueLine("B", "Yes, I do. Can you play?", "응, 좋아해. 너도 할 수 있어?", "예스 아이 두, 캔 유 플레이"),
                DialogueLine("A", "Yes, I can! Let's play together.", "응, 할 수 있어! 같이 하자.", "예스 아이 캔, 렛츠 플레이 투게더"),
                DialogueLine("B", "Sounds great! Let's go!", "좋아! 가자!", "사운즈 그레잇, 렛츠 고")
            )
        ),

        // ==================== 3주차: 우리 집과 동네 탐험 ====================
        LessonDay(
            day = 15, week = 3,
            title = "오늘 날씨 어때?",
            subtitle = "How's the weather? 날씨와 계절 말하기",
            badgeEmoji = "⛄",
            scene = "창밖을 보며 외출 복장을 정해요.",
            lines = listOf(
                DialogueLine("A", "How is the weather today?", "오늘 날씨가 어때?", "하우 이즈 더 웨더 투데이"),
                DialogueLine("B", "It is cold and snowy.", "춥고 눈이 와요.", "잇 이즈 콜드 앤 스노위"),
                DialogueLine("A", "Put on your warm coat.", "따뜻한 코트를 입으렴.", "풋 온 유어 웜 코트"),
                DialogueLine("B", "Okay! Can we make a snowman?", "네! 우리 눈사람 만들어도 돼요?", "오케이, 캔 위 메이크 어 스노우맨"),
                DialogueLine("A", "Sure! Put on your gloves too.", "물론이지! 장갑도 끼렴.", "슈어, 풋 온 유어 글러브즈 투"),
                DialogueLine("B", "Yay! I love winter.", "야호! 나는 겨울이 좋아.", "예이, 아이 러브 윈터")
            )
        ),
        LessonDay(
            day = 16, week = 3,
            title = "내 모자 어디 있지?",
            subtitle = "Where is ~? 물건 위치 묻고 답하기",
            badgeEmoji = "🧢",
            scene = "외출 전 방에서 모자와 가방을 찾아요.",
            lines = listOf(
                DialogueLine("A", "Where is my cap?", "내 모자 어디 있지?", "웨어 이즈 마이 캡"),
                DialogueLine("B", "It is on the desk.", "책상 위에 있어.", "잇 이즈 온 더 데스크"),
                DialogueLine("A", "Where is my backpack?", "내 배낭은 어디 있어?", "웨어 이즈 마이 백팩"),
                DialogueLine("B", "It is under the chair.", "의자 아래에 있어.", "잇 이즈 언더 더 체어"),
                DialogueLine("A", "Oh, where are my keys?", "어, 내 열쇠는 어디 있지?", "오, 웨어 알 마이 키즈"),
                DialogueLine("B", "They are in the box.", "상자 안에 있어.", "데이 알 인 더 박스")
            )
        ),
        LessonDay(
            day = 17, week = 3,
            title = "맛있는 음식 주문하기",
            subtitle = "What do you want? 식당에서 주문하기",
            badgeEmoji = "🍔",
            scene = "햄버거 가게에서 직접 영어로 주문해 봐요!",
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
            day = 18, week = 3,
            title = "정말 맛있어!",
            subtitle = "음식 맛과 좋아하는 음식 표현하기",
            badgeEmoji = "🍕",
            scene = "가족과 함께 맛있는 저녁을 먹어요.",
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
            day = 19, week = 3,
            title = "장난감 가게 쇼핑",
            subtitle = "How much is ~? 가격 묻고 사기",
            badgeEmoji = "🤖",
            scene = "장난감 가게에서 멋진 로봇을 발견했어요!",
            lines = listOf(
                DialogueLine("A", "May I help you?", "무엇을 도와드릴까요?", "메이 아이 헬프 유"),
                DialogueLine("B", "Yes, please. How much is this robot?", "네. 이 로봇은 얼마인가요?", "예스 플리즈, 하우 머치 이즈 디스 로봇"),
                DialogueLine("A", "It is ten dollars.", "10달러예요.", "잇 이즈 텐 달러즈"),
                DialogueLine("B", "How much is that toy car?", "저 장난감 자동차는 얼마인가요?", "하우 머치 이즈 댓 토이 카"),
                DialogueLine("A", "It is five dollars.", "5달러예요.", "잇 이즈 파이브 달러즈"),
                DialogueLine("B", "I will take the robot, please.", "로봇으로 살게요.", "아이 윌 테이크 더 로봇 플리즈")
            )
        ),
        LessonDay(
            day = 20, week = 3,
            title = "무슨 요일이야?",
            subtitle = "What day is it? 요일과 주말 계획 말하기",
            badgeEmoji = "📅",
            scene = "달력을 보며 주말 계획을 세워요.",
            lines = listOf(
                DialogueLine("A", "What day is it today?", "오늘 무슨 요일이야?", "왓 데이 이즈 잇 투데이"),
                DialogueLine("B", "It is Friday!", "금요일이야!", "잇 이즈 프라이데이"),
                DialogueLine("A", "Do you have plans on Saturday?", "토요일에 계획이 있니?", "두 유 해브 플랜즈 온 새러데이"),
                DialogueLine("B", "Yes, I will watch a movie.", "응, 영화를 볼 거야.", "예스, 아이 윌 왓치 어 무비"),
                DialogueLine("A", "What about Sunday?", "일요일에는 뭐 해?", "왓 어바웃 선데이"),
                DialogueLine("B", "I will visit my grandma.", "할머니 댁에 갈 거야.", "아이 윌 비짓 마이 그랜마")
            )
        ),
        LessonDay(
            day = 21, week = 3,
            title = "3주차 챌린지: 동네 나들이",
            subtitle = "3주차 날씨·위치·주문·쇼핑 종합전",
            badgeEmoji = "🛍️",
            scene = "3주차 보스 스테이지! 동네 가게와 식당을 탐험해요.",
            lines = listOf(
                DialogueLine("A", "How is the weather outside?", "밖의 날씨가 어때?", "하우 이즈 더 웨더 아웃사이드"),
                DialogueLine("B", "It is sunny! Let's go out.", "화창해요! 밖에 나가요.", "잇 이즈 써니, 렛츠 고 아웃"),
                DialogueLine("A", "What do you want to eat?", "뭐 먹고 싶어?", "왓 두 유 원트 투 잇"),
                DialogueLine("B", "I want pizza and juice.", "피자랑 주스가 먹고 싶어요.", "아이 원트 피자 앤 주스"),
                DialogueLine("A", "How much is this comic book?", "이 만화책은 얼마인가요?", "하우 머치 이즈 디스 코믹 북"),
                DialogueLine("B", "It is four dollars.", "4달러예요.", "잇 이즈 포 달러즈")
            )
        ),

        // ==================== 4주차: 가족, 동물, 그리고 꿈 ====================
        LessonDay(
            day = 22, week = 4,
            title = "우리 가족을 소개할게",
            subtitle = "Who is he/she? 가족 소개하기",
            badgeEmoji = "👨‍👩‍👦",
            scene = "친구에게 가족사진을 보여주며 소개해요.",
            lines = listOf(
                DialogueLine("A", "Who is he in this photo?", "이 사진 속 남자분은 누구니?", "후 이즈 히 인 디스 포토"),
                DialogueLine("B", "He is my dad. He is very strong.", "우리 아빠야. 정말 힘이 세셔.", "히 이즈 마이 대드, 히 이즈 베리 스트롱"),
                DialogueLine("A", "Who is she?", "이 여자분은 누구니?", "후 이즈 쉬"),
                DialogueLine("B", "She is my mom. She cooks well.", "우리 엄마야. 요리를 잘하셔.", "쉬 이즈 마이 맘, 쉬 쿡스 웰"),
                DialogueLine("A", "Do you have a brother or sister?", "형제나 자매가 있니?", "두 유 해브 어 브라더 오어 시스터"),
                DialogueLine("B", "I love my family very much.", "나는 우리 가족을 정말 사랑해.", "아이 러브 마이 패밀리 베리 머치")
            )
        ),
        LessonDay(
            day = 23, week = 4,
            title = "신나는 동물원 탐험",
            subtitle = "How many ~? 동물과 숫자 세기",
            badgeEmoji = "🦁",
            scene = "동물원에서 사자와 판다를 구경해요!",
            lines = listOf(
                DialogueLine("A", "Look over there! What are those?", "저기 봐! 저것들은 뭐야?", "룩 오버 데어, 왓 알 도즈"),
                DialogueLine("B", "They are big lions!", "커다란 사자들이야!", "데이 알 빅 라이언즈"),
                DialogueLine("A", "How many lions do you see?", "사자가 몇 마리 보이니?", "하우 매니 라이언즈 두 유 씨"),
                DialogueLine("B", "I see three lions.", "사자 세 마리가 보여.", "아이 씨 쓰리 라이언즈"),
                DialogueLine("A", "What is your favorite animal?", "가장 좋아하는 동물이 뭐야?", "왓 이즈 유어 페이버릿 애니멀"),
                DialogueLine("B", "I like tigers and pandas.", "나는 호랑이랑 판다가 좋아.", "아이 라이크 타이거즈 앤 판다즈")
            )
        ),
        LessonDay(
            day = 24, week = 4,
            title = "지금 뭐 하고 있어?",
            subtitle = "What are you doing? 현재 진행형 말하기",
            badgeEmoji = "📚",
            scene = "친구에게 전화해서 지금 뭐 하는지 물어봐요.",
            lines = listOf(
                DialogueLine("A", "Hi, Minjun! What are you doing?", "안녕, 민준아! 지금 뭐 하고 있어?", "하이 민준, 왓 알 유 두잉"),
                DialogueLine("B", "I am reading a comic book.", "만화책을 읽고 있어.", "아이 엠 리딩 어 코믹 북"),
                DialogueLine("A", "Is it fun?", "재미있니?", "이즈 잇 펀"),
                DialogueLine("B", "Yes! What are you doing now?", "응! 너는 지금 뭐 해?", "예스, 왓 알 유 두잉 나우"),
                DialogueLine("A", "I am listening to music.", "나는 음악을 듣고 있어.", "아이 엠 리스닝 투 뮤직"),
                DialogueLine("B", "Cool! Talk to you later.", "멋지다! 이따 또 얘기하자.", "쿨, 톡 투 유 레이터")
            )
        ),
        LessonDay(
            day = 25, week = 4,
            title = "어디가 아파?",
            subtitle = "What's wrong? 아플 때 표현하고 위로하기",
            badgeEmoji = "🩺",
            scene = "감기에 걸린 친구를 걱정해 줘요.",
            lines = listOf(
                DialogueLine("A", "What is wrong? You look tired.", "무슨 일이야? 피곤해 보여.", "왓 이즈 롱, 유 룩 타이어드"),
                DialogueLine("B", "I have a cold.", "감기에 걸렸어.", "아이 해브 어 콜드"),
                DialogueLine("A", "Oh no! Do you have a fever?", "저런! 열도 나니?", "오 노, 두 유 해브 어 피버"),
                DialogueLine("B", "A little bit. I have a headache.", "조금 나. 머리도 아파.", "어 리틀 빗, 아이 해브 어 헤드에이크"),
                DialogueLine("A", "Drink warm water and get some rest.", "따뜻한 물 마시고 푹 쉬어.", "드링크 웜 워터 앤 겟 썸 레스트"),
                DialogueLine("B", "Thank you for caring.", "걱정해 줘서 고마워.", "땡큐 포 케어링")
            )
        ),
        LessonDay(
            day = 26, week = 4,
            title = "길 안내하기",
            subtitle = "Go straight & turn left 방향 말하기",
            badgeEmoji = "🧭",
            scene = "길을 묻는 여행객에게 친절히 알려줘요.",
            lines = listOf(
                DialogueLine("A", "Excuse me. Where is the library?", "실례합니다. 도서관이 어디 있나요?", "익스큐즈 미, 웨어 이즈 더 라이브러리"),
                DialogueLine("B", "Go straight two blocks.", "두 블록 앞으로 쭉 가세요.", "고 스트레이트 투 블락스"),
                DialogueLine("A", "And then what?", "그다음에는요?", "앤 덴 왓"),
                DialogueLine("B", "Turn left at the corner.", "모퉁이에서 왼쪽으로 도세요.", "턴 레프트 앳 더 코너"),
                DialogueLine("A", "Is it next to the park?", "공원 옆에 있나요?", "이즈 잇 넥스트 투 더 파크"),
                DialogueLine("B", "Yes! You can find it easily.", "네! 쉽게 찾으실 수 있어요.", "예스, 유 캔 파인드 잇 이질리")
            )
        ),
        LessonDay(
            day = 27, week = 4,
            title = "나의 멋진 꿈",
            subtitle = "What do you want to be? 장래희망 말하기",
            badgeEmoji = "🚀",
            scene = "미래에 어떤 사람이 되고 싶은지 이야기해요!",
            lines = listOf(
                DialogueLine("A", "What do you want to be?", "너는 커서 뭐가 되고 싶니?", "왓 두 유 원트 투 비"),
                DialogueLine("B", "I want to be a scientist.", "나는 과학자가 되고 싶어.", "아이 원트 투 비 어 사이언티스트"),
                DialogueLine("A", "Wow! Why a scientist?", "우와! 왜 과학자가 되고 싶어?", "와우, 와이 어 사이언티스트"),
                DialogueLine("B", "Because I want to make cool robots.", "멋진 로봇을 만들고 싶거든.", "비커즈 아이 원트 투 메이크 쿨 로봇츠"),
                DialogueLine("A", "You will be a great scientist!", "넌 훌륭한 과학자가 될 거야!", "유 윌 비 어 그레잇 사이언티스트"),
                DialogueLine("B", "Thank you! I will try my best.", "고마워! 최선을 다할게.", "땡큐, 아이 윌 트라이 마이 베스트")
            )
        ),
        LessonDay(
            day = 28, week = 4,
            title = "4주차 챌린지: 꿈의 동물원",
            subtitle = "4주차 가족·동물·길 안내·꿈 종합전",
            badgeEmoji = "🌟",
            scene = "4주차 보스 스테이지! 동물원에서 멋진 하루를 보내요.",
            lines = listOf(
                DialogueLine("A", "Who is with you today?", "오늘 누구랑 같이 왔니?", "후 이즈 윗 유 투데이"),
                DialogueLine("B", "I am here with my family.", "가족이랑 같이 왔어.", "아이 엠 히어 윗 마이 패밀리"),
                DialogueLine("A", "Where is the panda house?", "판다 하우스가 어디야?", "웨어 이즈 더 판다 하우스"),
                DialogueLine("B", "Go straight and turn right.", "쭉 가서 오른쪽으로 돌아.", "고 스트레이트 앤 턴 라이트"),
                DialogueLine("A", "How many pandas are there?", "판다가 몇 마리 있어?", "하우 매니 판다즈 알 데어"),
                DialogueLine("B", "There are two cute pandas!", "귀여운 판다 두 마리가 있어!", "데어 알 투 큐트 판다즈")
            )
        ),

        // ==================== 파이널: 30일 방학 영어 마스터 ====================
        LessonDay(
            day = 29, week = 4,
            title = "외국인 친구 사귀기",
            subtitle = "배운 표현 총출동! 글로벌 프리토킹",
            badgeEmoji = "🌍",
            scene = "여행지에서 만난 새 친구와 영어로 수다를 떨어요!",
            lines = listOf(
                DialogueLine("A", "Hi! Where are you from?", "안녕! 어느 나라에서 왔니?", "하이, 웨어 알 유 프롬"),
                DialogueLine("B", "I am from Korea. My name is Minjun.", "한국에서 왔어. 내 이름은 민준이야.", "아이 엠 프롬 코리아, 마이 네임 이즈 민준"),
                DialogueLine("A", "Nice to meet you! What do you like?", "만나서 반가워! 뭘 좋아해?", "나이스 투 밋 유, 왓 두 유 라이크"),
                DialogueLine("B", "I like soccer and comic books.", "나는 축구랑 만화책을 좋아해.", "아이 라이크 사커 앤 코믹 북스"),
                DialogueLine("A", "What is your favorite Korean food?", "가장 좋아하는 한국 음식은 뭐야?", "왓 이즈 유어 페이버릿 코리안 푸드"),
                DialogueLine("B", "I love bulgogi and tteokbokki!", "나는 불고기랑 떡볶이를 좋아해!", "아이 러브 불고기 앤 떡볶이")
            )
        ),
        LessonDay(
            day = 30, week = 4,
            title = "최종 졸업전: 4학년 준비 완료!",
            subtitle = "30일 완주 축하 스페셜 영어 대화",
            badgeEmoji = "👑",
            scene = "드디어 마지막 날! 전설의 드래곤과 함께 4학년을 맞이해요!",
            lines = listOf(
                DialogueLine("A", "Congratulations, Minjun! You did it!", "축하해, 민준아! 네가 해냈어!", "콩그래츄레이션즈 민준, 유 디드 잇"),
                DialogueLine("B", "Thank you! Speaking English is fun now.", "고마워! 이제 영어 말하기가 재미있어.", "땡큐, 스피킹 잉글리시 이즈 펀 나우"),
                DialogueLine("A", "Are you ready for the fourth grade?", "4학년 될 준비 됐니?", "알 유 레디 포 더 포스 그레이드"),
                DialogueLine("B", "Yes, I am! I am very confident.", "응, 준비됐어! 자신감이 넘쳐.", "예스 아이 엠, 아이 엠 베리 컨피던트"),
                DialogueLine("A", "You are a true English champion!", "너는 진짜 영어 챔피언이야!", "유 알 어 트루 잉글리시 챔피언"),
                DialogueLine("B", "I am proud of myself! Hooray!", "나 자신이 자랑스러워! 만세!", "아이 엠 프라우드 오브 마이셀프, 후레이")
            )
        )
    )

    fun getDay(dayNumber: Int): LessonDay =
        allDays.firstOrNull { it.day == dayNumber } ?: allDays.first()
}
