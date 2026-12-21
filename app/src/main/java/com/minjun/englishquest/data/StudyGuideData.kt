package com.minjun.englishquest.data

import com.minjun.englishquest.model.GrammarPoint
import com.minjun.englishquest.model.LessonStudyGuide
import com.minjun.englishquest.model.VocabItem

/**
 * 30일 전체 다이얼로그(Day 1 ~ Day 30)에 대한 초등 4학년 눈높이 핵심 단어 및 문법·표현 설명 데이터.
 */
object StudyGuideData {

    val allGuides: List<LessonStudyGuide> = listOf(
        // ==================== 1주차 ====================
        LessonStudyGuide(
            day = 1,
            keyWords = listOf(
                VocabItem("great", "아주 좋은, 멋진", "그레잇"),
                VocabItem("ready", "준비된", "레디"),
                VocabItem("school", "학교", "스쿨"),
                VocabItem("later", "나중에", "레이터"),
                VocabItem("nice", "좋은, 멋진", "나이스")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "How are you? / I am ~.",
                    explanation = "상대방의 안부를 물을 때 'How are you?'라고 해요. 대답할 때는 'I am + 기분/상태'를 쓰고, 줄여서 'I'm ~'라고도 해요.",
                    exampleEn = "I am great, thank you.",
                    exampleKo = "나는 아주 좋아, 고마워."
                ),
                GrammarPoint(
                    pattern = "Are you ~? → Yes, I am.",
                    explanation = "'너는 ~하니?'라고 물을 때는 be동사 'Are'를 문장 맨 앞에 놓아요. '응, 그래'는 'Yes, I am.'으로 답해요.",
                    exampleEn = "Are you ready for school?",
                    exampleKo = "학교 갈 준비 됐니?"
                )
            ),
            studyTip = "인사할 때는 끝을 살짝 올려 말하면 훨씬 자연스러워요!"
        ),
        LessonStudyGuide(
            day = 2,
            keyWords = listOf(
                VocabItem("name", "이름", "네임"),
                VocabItem("meet", "만나다", "밋"),
                VocabItem("old", "나이가 든, ~살의", "올드"),
                VocabItem("grade", "학년", "그레이드"),
                VocabItem("fourth", "네 번째의, 4학년의", "포스")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "What's your ~? / My ~ is ...",
                    explanation = "'What's'는 'What is'의 줄임말이에요. '너의 ~은 뭐니?'라고 물을 때 쓰고, 'My(나의) ~ is ...'로 대답해요.",
                    exampleEn = "My name is Minjun.",
                    exampleKo = "내 이름은 민준이야."
                ),
                GrammarPoint(
                    pattern = "in the fourth grade",
                    explanation = "학년을 말할 때는 숫자(four) 대신 순서를 나타내는 서수(fourth, 네 번째)를 쓰고 앞에 'the'를 붙여요.",
                    exampleEn = "I am in the fourth grade.",
                    exampleKo = "나는 4학년이야."
                )
            ),
            studyTip = "'fourth' 끝의 'th'는 혀끝을 윗니와 아랫니 사이에 살짝 대고 '쓰'처럼 발음해요!"
        ),
        LessonStudyGuide(
            day = 3,
            keyWords = listOf(
                VocabItem("happy", "행복한, 기분 좋은", "해피"),
                VocabItem("excited", "신난, 흥분된", "익사이티드"),
                VocabItem("because", "~이기 때문에", "비커즈"),
                VocabItem("gym class", "체육 수업", "짐 클래스"),
                VocabItem("hungry / full", "배고픈 / 배부른", "헝그리 / 풀")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "Why ~? → Because ...",
                    explanation = "이유를 물을 때 'Why(왜)?'를 쓰고, 이유를 설명할 때는 'Because(~이기 때문에)'로 문장을 시작해요.",
                    exampleEn = "Because we have gym class today.",
                    exampleKo = "오늘 체육 시간이 있거든."
                ),
                GrammarPoint(
                    pattern = "No, I am not.",
                    explanation = "'Are you ~?'에 아니라고 답할 때는 'am' 뒤에 'not'을 붙여 'No, I am not.'이라고 말해요.",
                    exampleEn = "No, I am not. I am full.",
                    exampleKo = "아니, 안 배고파. 배불러."
                )
            ),
            studyTip = "happy, excited, hungry, full 같은 기분 형용사는 모두 'I am + 형용사'로 바로 쓸 수 있어요!"
        ),
        LessonStudyGuide(
            day = 4,
            keyWords = listOf(
                VocabItem("pencil case", "필통", "펜슬 케이스"),
                VocabItem("ruler", "자", "룰러"),
                VocabItem("glue stick", "딱풀", "글루 스틱"),
                VocabItem("cool", "멋진, 시원한", "쿨"),
                VocabItem("look", "보다", "룩")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "What is this? → It is ~.",
                    explanation = "가까이 있는 물건 하나를 가리켜 물을 때 'this(이것)'를 써요. 대답할 때는 'this'를 'It(그것)'으로 바꿔 말해요.",
                    exampleEn = "It is my new pencil case.",
                    exampleKo = "이건 내 새 필통이야."
                ),
                GrammarPoint(
                    pattern = "Do you have ~? → Yes, I do.",
                    explanation = "'have(가지고 있다)' 같은 일반동사로 질문할 때는 문장 앞에 'Do'를 붙이고, 대답도 'do'로 맞장구쳐요.",
                    exampleEn = "Do you have a glue stick?",
                    exampleKo = "딱풀 가지고 있니?"
                )
            ),
            studyTip = "물건이 1개면 'a ruler', 2개 이상이면 끝에 '-s'를 붙여 'two pencils'라고 해요!"
        ),
        LessonStudyGuide(
            day = 5,
            keyWords = listOf(
                VocabItem("use", "사용하다", "유즈"),
                VocabItem("eraser", "지우개", "이레이저"),
                VocabItem("sure", "물론이지", "슈어"),
                VocabItem("window", "창문", "윈도우"),
                VocabItem("welcome", "환영하는 (천만에)", "웰컴")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "Can I + 동사원형 ~?",
                    explanation = "'내가 ~해도 될까요?'라고 정중하게 허락을 구할 때 쓰는 아주 중요한 표현이에요. 'Can I' 뒤에는 원래 모양의 동사가 와요.",
                    exampleEn = "Can I use your eraser?",
                    exampleKo = "네 지우개 좀 써도 될까?"
                ),
                GrammarPoint(
                    pattern = "Here you are. / You are welcome.",
                    explanation = "물건을 건네줄 때 'Here you are.(여기 있어)', 고맙다는 인사에 답할 때 'You are welcome.(천만에)'을 짝꿍처럼 써요.",
                    exampleEn = "Sure, here you are.",
                    exampleKo = "물론이지, 여기 있어."
                )
            ),
            studyTip = "'please'를 문장 앞이나 뒤에 붙이면 훨씬 예의 바른 영어 표현이 돼요!"
        ),
        LessonStudyGuide(
            day = 6,
            keyWords = listOf(
                VocabItem("sorry", "미안한", "쏘리"),
                VocabItem("hurt", "다친, 아픈", "허트"),
                VocabItem("notebook", "공책", "노트북"),
                VocabItem("problem", "문제", "프라블럼"),
                VocabItem("careful", "조심하는", "케어풀")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "I am sorry. → That is OK.",
                    explanation = "사과할 때는 'I am sorry.'라고 하고, 괜찮다고 받아줄 때는 'That is OK.' 또는 'No problem.'이라고 답해요.",
                    exampleEn = "That is OK. Are you hurt?",
                    exampleKo = "괜찮아. 다치지 않았니?"
                ),
                GrammarPoint(
                    pattern = "Be + 형용사 (명령문)",
                    explanation = "'조심해!'처럼 ~하라고 말할 때 형용사 앞에 'Be'를 붙여요. ('Be careful!', 'Be quiet!')",
                    exampleEn = "No problem! Be careful.",
                    exampleKo = "별말씀을! 조심해."
                )
            ),
            studyTip = "'Thanks a lot!'은 'Thank you very much!'와 같은 뜻으로 친구 사이에 자주 써요."
        ),
        LessonStudyGuide(
            day = 7,
            keyWords = listOf(
                VocabItem("robot", "로봇", "로봇"),
                VocabItem("please", "제발, ~해 주세요", "플리즈"),
                VocabItem("hello", "안녕", "헬로우"),
                VocabItem("great", "아주 좋은", "그레잇"),
                VocabItem("here", "여기에", "히어")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "1주차 핵심 질문 3종 복습",
                    explanation = "1주차에 배운 'What is ~?(무엇)', 'How are you?(안부)', 'Can I ~?(허락)' 3가지를 조합하면 교실 대화가 술술 풀려요!",
                    exampleEn = "Can I use it, please?",
                    exampleKo = "내가 잠깐 써도 될까?"
                ),
                GrammarPoint(
                    pattern = "명사를 대신하는 'it'",
                    explanation = "앞에서 이미 말한 'my robot eraser'를 또 길게 말하지 않고 'it(그것)'으로 짧게 받아서 말할 수 있어요.",
                    exampleEn = "It is my robot eraser.",
                    exampleKo = "내 로봇 지우개야."
                )
            ),
            studyTip = "1주차 보스 스테이지! A 역할과 B 역할을 모두 끝내면 1주차 배지를 받을 수 있어요."
        ),

        // ==================== 2주차 ====================
        LessonStudyGuide(
            day = 8,
            keyWords = listOf(
                VocabItem("wake up", "잠에서 깨다", "웨이크 업"),
                VocabItem("o'clock", "~시 정각", "어클락"),
                VocabItem("breakfast", "아침 식사", "브렉퍼스트"),
                VocabItem("study", "공부하다", "스터디"),
                VocabItem("every morning", "매일 아침", "에브리 모닝")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "What time is it? → It is ~ o'clock.",
                    explanation = "시간을 말할 때도 주어로 'It'을 써요! 정각(딱 떨어지는 시간) 뒤에는 'o'clock'을 붙여요.",
                    exampleEn = "It is eight o'clock.",
                    exampleKo = "8시예요."
                ),
                GrammarPoint(
                    pattern = "It is time for + 명사 / At + 시각",
                    explanation = "'~할 시간이야'는 'It is time for ~', '9시에'처럼 정확한 시각 앞에는 전치사 'at'을 써요.",
                    exampleEn = "At nine o'clock every morning.",
                    exampleKo = "매일 아침 9시에요."
                )
            ),
            studyTip = "민준이가 매일 아침 9시에 듣는 알람을 떠올리며 'At nine o'clock!'을 외쳐 보세요."
        ),
        LessonStudyGuide(
            day = 9,
            keyWords = listOf(
                VocabItem("brush", "닦다, 빗다", "브러시"),
                VocabItem("teeth", "치아들 (tooth의 복수)", "티스"),
                VocabItem("homework", "숙제", "홈워크"),
                VocabItem("after lunch", "점심 식사 후에", "애프터 런치"),
                VocabItem("go to bed", "잠자리에 들다", "고 투 베드")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "What do you do ~?",
                    explanation = "앞의 'do'는 질문을 만드는 도우미, 뒤의 'do'는 '하다'라는 뜻이에요. '너는 무엇을 하니?'라는 뜻이 돼요.",
                    exampleEn = "What do you do in the morning?",
                    exampleKo = "아침에 무엇을 하니?"
                ),
                GrammarPoint(
                    pattern = "When do you ~?",
                    explanation = "'When'은 '언제'라는 뜻이에요. 'When do you + 동사?'로 어떤 일을 하는 때를 물어볼 수 있어요.",
                    exampleEn = "When do you do your homework?",
                    exampleKo = "숙제는 언제 하니?"
                )
            ),
            studyTip = "이(치아) 1개는 tooth, 여러 개는 teeth라고 모양이 바뀌어요!"
        ),
        LessonStudyGuide(
            day = 10,
            keyWords = listOf(
                VocabItem("soccer", "축구", "사커"),
                VocabItem("baseball", "야구", "베이스볼"),
                VocabItem("with", "~와 함께", "윗"),
                VocabItem("favorite", "가장 좋아하는", "페이버릿"),
                VocabItem("player", "선수", "플레이어")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "Do you like ~? → Yes, I love ~!",
                    explanation = "좋아하는지 물을 때 'Do you like ~?'를 써요. 아주 많이 좋아할 때는 'like' 대신 'love'를 쓰면 느낌이 확 살아요!",
                    exampleEn = "Yes, I love soccer!",
                    exampleKo = "응, 나 축구 엄청 좋아해!"
                ),
                GrammarPoint(
                    pattern = "Who is ~? / ~ best",
                    explanation = "사람을 물을 때는 'Who(누구)'를 써요. 문장 끝에 'best'를 붙이면 '제일, 가장'이라는 뜻이 더해져요.",
                    exampleEn = "Who is your favorite player?",
                    exampleKo = "가장 좋아하는 선수가 누구야?"
                )
            ),
            studyTip = "축구, 야구 같은 운동 이름 앞에는 'the'를 붙이지 않고 'play soccer'처럼 바로 써요!"
        ),
        LessonStudyGuide(
            day = 11,
            keyWords = listOf(
                VocabItem("swim", "수영하다", "스윔"),
                VocabItem("ride a bike", "자전거를 타다", "라이드 어 바이크"),
                VocabItem("fun", "재미있는", "펀"),
                VocabItem("ski", "스키를 타다", "스키"),
                VocabItem("learn", "배우다", "런")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "Can you + 동사? → Yes, I can. / No, I can't.",
                    explanation = "5일차의 'Can I(허락)'와 달리 'Can you ~?'는 '~할 수 있니?(능력)'를 물어요. 못 할 때는 'cannot'의 줄임말 'can't'를 써요.",
                    exampleEn = "Yes, I can swim very well.",
                    exampleKo = "응, 나는 수영을 아주 잘해."
                ),
                GrammarPoint(
                    pattern = "want to + 동사원형",
                    explanation = "'~하고 싶다'를 말할 때 'want to' 뒤에 하고 싶은 행동을 붙여요. ('want to learn' = 배우고 싶다)",
                    exampleEn = "No, I can't, but I want to learn.",
                    exampleKo = "아니, 못 타. 하지만 배우고 싶어."
                )
            ),
            studyTip = "'very well'은 '아주 잘'이라는 뜻으로 동작을 칭찬할 때 자주 써요!"
        ),
        LessonStudyGuide(
            day = 12,
            keyWords = listOf(
                VocabItem("basketball", "농구", "배스킷볼"),
                VocabItem("sounds great", "좋아, 멋지게 들려", "사운즈 그레잇"),
                VocabItem("park", "공원", "파크"),
                VocabItem("board games", "보드게임", "보드 게임즈"),
                VocabItem("idea", "생각, 아이디어", "아이디어")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "Let's + 동사원형!",
                    explanation = "'우리 같이 ~하자!'라고 제안할 때 'Let's' 뒤에 동사 원래 모양을 써요. 대답은 'Sounds great!', 'Good idea!'가 딱 좋아요.",
                    exampleEn = "Let's play basketball!",
                    exampleKo = "우리 농구하자!"
                ),
                GrammarPoint(
                    pattern = "Where shall we ~?",
                    explanation = "'우리 어디서 ~할까?'처럼 함께 정할 때 'Where(어디) shall we ~?'를 써요. 장소 앞에는 'at the park'처럼 'at'을 붙여요.",
                    exampleEn = "Let's meet at the park.",
                    exampleKo = "공원에서 만나자."
                )
            ),
            studyTip = "'See you soon!'은 '곧 보자, 이따 봐!'라는 뜻의 친근한 작별 인사예요."
        ),
        LessonStudyGuide(
            day = 13,
            keyWords = listOf(
                VocabItem("color", "색깔", "컬러"),
                VocabItem("blue / yellow", "파란색 / 노란색", "블루 / 옐로우"),
                VocabItem("lucky", "행운의", "럭키"),
                VocabItem("number", "숫자, 번호", "넘버"),
                VocabItem("cap", "야구 모자", "캡")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "What is your favorite ~?",
                    explanation = "'네가 가장 좋아하는 ~은 뭐니?'라는 만능 질문! color, food, animal, sport 무엇이든 넣어서 물어볼 수 있어요.",
                    exampleEn = "What is your favorite color?",
                    exampleKo = "가장 좋아하는 색깔이 뭐니?"
                ),
                GrammarPoint(
                    pattern = "It looks + 형용사",
                    explanation = "'그것은 ~해 보인다'는 뜻이에요. 주어가 'it(3인칭 단수)'이라서 'look' 끝에 '-s'가 붙어 'looks'가 돼요!",
                    exampleEn = "Yes, it looks really cool!",
                    exampleKo = "응, 정말 멋져 보여!"
                )
            ),
            studyTip = "'red cap(빨간 모자)'처럼 꾸며주는 색깔(형용사)은 항상 물건 이름(명사) 앞에 와요!"
        ),
        LessonStudyGuide(
            day = 14,
            keyWords = listOf(
                VocabItem("now", "지금", "나우"),
                VocabItem("three", "3, 셋", "쓰리"),
                VocabItem("play", "놀다, 경기하다", "플레이"),
                VocabItem("together", "함께, 같이", "투게더"),
                VocabItem("go", "가다", "고")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "2주차 핵심 표현 연결하기",
                    explanation = "시간 묻기(What time) → 좋아하는지 묻기(Do you like) → 할 수 있는지 묻기(Can you) → 제안하기(Let's) 순서로 완벽한 대화가 돼요!",
                    exampleEn = "Yes, I can! Let's play together.",
                    exampleKo = "응, 할 수 있어! 같이 하자."
                ),
                GrammarPoint(
                    pattern = "Do you ~? vs Can you ~? 대답 구별",
                    explanation = "'Do you ~?'에는 'Yes, I do.', 'Can you ~?'에는 'Yes, I can.'처럼 물어본 첫 단어로 대답을 맞춰줘요!",
                    exampleEn = "Yes, I do. Can you play?",
                    exampleKo = "응, 좋아해. 너도 할 수 있어?"
                )
            ),
            studyTip = "물어볼 때 처음 나온 단어(Do / Can / Are)를 잘 들으면 대답이 바로 떠올라요!"
        ),

        // ==================== 3주차 ====================
        LessonStudyGuide(
            day = 15,
            keyWords = listOf(
                VocabItem("weather", "날씨", "웨더"),
                VocabItem("cold / snowy", "추운 / 눈이 오는", "콜드 / 스노위"),
                VocabItem("put on", "(옷·장갑을) 입다, 끼다", "풋 온"),
                VocabItem("snowman", "눈사람", "스노우맨"),
                VocabItem("gloves", "장갑 (양쪽이라 -s)", "글러브즈")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "How is the weather? → It is ~.",
                    explanation = "날씨를 말할 때도 'It is'를 써요! snow(눈)에 '-y'를 붙이면 'snowy(눈이 오는)', sun(해)에 '-ny'를 붙이면 'sunny(화창한)'가 돼요.",
                    exampleEn = "It is cold and snowy.",
                    exampleKo = "춥고 눈이 와요."
                ),
                GrammarPoint(
                    pattern = "Put on your ~.",
                    explanation = "주어 없이 동사로 시작하면 '~해라/하세요(명령문)'가 돼요. 'Put on'은 옷, 모자, 장갑 등을 몸에 걸칠 때 모두 써요.",
                    exampleEn = "Put on your warm coat.",
                    exampleKo = "따뜻한 코트를 입으렴."
                )
            ),
            studyTip = "장갑(gloves), 신발(shoes), 양말(socks)처럼 짝을 이루는 물건은 끝에 '-s'를 붙여요!"
        ),
        LessonStudyGuide(
            day = 16,
            keyWords = listOf(
                VocabItem("where", "어디에", "웨어"),
                VocabItem("desk", "책상", "데스크"),
                VocabItem("backpack", "배낭, 책가방", "백팩"),
                VocabItem("under", "~의 아래에", "언더"),
                VocabItem("keys", "열쇠들", "키즈")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "위치 전치사: on / under / in",
                    explanation = "물건의 위치를 말할 때 'on(~위에)', 'under(~아래에)', 'in(~안에)' 3가지만 알아도 어디 있는지 다 설명할 수 있어요!",
                    exampleEn = "It is under the chair.",
                    exampleKo = "의자 아래에 있어."
                ),
                GrammarPoint(
                    pattern = "Where is ~ (It is) vs Where are ~ (They are)",
                    explanation = "물건이 1개(cap)면 'Where is ~? → It is ~', 여러 개(keys)면 'Where are ~? → They are ~'를 써요!",
                    exampleEn = "They are in the box.",
                    exampleKo = "상자 안에 있어."
                )
            ),
            studyTip = "집 안 물건을 보면서 'on the desk', 'under the chair'를 직접 영어로 말해 보면 바로 외워져요!"
        ),
        LessonStudyGuide(
            day = 17,
            keyWords = listOf(
                VocabItem("welcome", "어서 오세요", "웰컴"),
                VocabItem("want", "원하다", "원트"),
                VocabItem("drink", "마실 것, 마시다", "드링크"),
                VocabItem("orange juice", "오렌지 주스", "오렌지 주스"),
                VocabItem("for here / to go", "매장 식사 / 포장", "포 히어 / 투 고")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "What do you want? → I want ~, please.",
                    explanation = "가게나 식당에서 원하는 것을 주문할 때 'I want + 음식, please.'라고 말하면 아주 자연스럽고 공손해요.",
                    exampleEn = "I want a cheese burger, please.",
                    exampleKo = "치즈버거 하나 주세요."
                ),
                GrammarPoint(
                    pattern = "A or B? (선택 질문)",
                    explanation = "'or'는 '또는, 아니면'이라는 뜻이에요. 'For here or to go?'는 해외 패스트푸드점에서 꼭 듣게 되는 실전 표현이에요!",
                    exampleEn = "For here or to go?",
                    exampleKo = "매장에서 드시나요, 포장인가요?"
                )
            ),
            studyTip = "해외여행 갔을 때 햄버거 가게에서 오늘 배운 표현을 그대로 써먹을 수 있어요!"
        ),
        LessonStudyGuide(
            day = 18,
            keyWords = listOf(
                VocabItem("delicious", "아주 맛있는", "딜리셔스"),
                VocabItem("some more", "좀 더", "썸 모어"),
                VocabItem("slice", "(피자·빵의) 한 조각", "슬라이스"),
                VocabItem("spicy", "매운", "스파이시"),
                VocabItem("yummy", "맛있는 (친근한 표현)", "야미")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "How is ~? / How about ~?",
                    explanation = "'How is the pizza?(피자 어때?)'는 이미 먹어본 맛을 묻고, 'How about ~?(~은 어때?)'는 새 메뉴를 권할 때 써요.",
                    exampleEn = "How about this spicy chicken?",
                    exampleKo = "이 매운 치킨은 어때?"
                ),
                GrammarPoint(
                    pattern = "A, but B (하지만)",
                    explanation = "'but'은 앞뒤 내용이 반대일 때 이어주는 접속사예요. '맵다(spicy) + 하지만(but) + 맛있다(yummy)'처럼 써요.",
                    exampleEn = "It is spicy, but yummy!",
                    exampleKo = "맵지만 맛있어요!"
                )
            ),
            studyTip = "'delicious'는 세 음절(디-리-셔스)로 끊어서 또렷하게 말해 보세요!"
        ),
        LessonStudyGuide(
            day = 19,
            keyWords = listOf(
                VocabItem("help", "돕다", "헬프"),
                VocabItem("how much", "얼마", "하우 머치"),
                VocabItem("dollars", "달러 (미국 화폐)", "달러즈"),
                VocabItem("toy car", "장난감 자동차", "토이 카"),
                VocabItem("take", "(물건을) 고르다, 사다", "테이크")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "How much is this / that ~?",
                    explanation = "가격을 물을 때는 'How much is ~?'를 써요. 가까이 있는 건 'this(이것)', 멀리 있는 건 'that(저것)'으로 구별해요.",
                    exampleEn = "How much is this robot?",
                    exampleKo = "이 로봇은 얼마인가요?"
                ),
                GrammarPoint(
                    pattern = "I will take ~, please.",
                    explanation = "가게에서 '~으로 살게요'라고 말할 때 'buy'보다 'I will take ~(이걸로 가져갈게요)'를 훨씬 많이 써요!",
                    exampleEn = "I will take the robot, please.",
                    exampleKo = "로봇으로 살게요."
                )
            ),
            studyTip = "점원이 'May I help you?(도와드릴까요?)'라고 물으면 웃으며 'Yes, please.'라고 답해요!"
        ),
        LessonStudyGuide(
            day = 20,
            keyWords = listOf(
                VocabItem("Friday", "금요일", "프라이데이"),
                VocabItem("Saturday", "토요일", "새러데이"),
                VocabItem("Sunday", "일요일", "선데이"),
                VocabItem("watch a movie", "영화를 보다", "왓치 어 무비"),
                VocabItem("visit", "방문하다", "비짓")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "What day is it today? → It is ~.",
                    explanation = "요일을 물을 때는 'What day is it?'이라고 해요. 요일 이름(Monday~Sunday)은 항상 첫 글자를 대문자로 써요!",
                    exampleEn = "It is Friday!",
                    exampleKo = "금요일이야!"
                ),
                GrammarPoint(
                    pattern = "I will + 동사원형 / on + 요일",
                    explanation = "'~할 거야(미래 계획)'는 'will + 동사원형'으로 말해요. 특정 요일 앞에는 전치사 'on(on Saturday)'을 써요.",
                    exampleEn = "Yes, I will watch a movie.",
                    exampleKo = "응, 영화를 볼 거야."
                )
            ),
            studyTip = "7일 요일을 리듬 타며 말해 보세요: Mon-Tue-Wed-Thu-Fri-Sat-Sun!"
        ),
        LessonStudyGuide(
            day = 21,
            keyWords = listOf(
                VocabItem("outside", "바깥에", "아웃사이드"),
                VocabItem("sunny", "화창한", "써니"),
                VocabItem("go out", "밖에 나가다", "고 아웃"),
                VocabItem("comic book", "만화책", "코믹 북"),
                VocabItem("four", "4, 넷", "포")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "want to + 동사 vs want + 명사",
                    explanation = "'먹고 싶어'는 'want to eat', '피자를 원해'는 'want pizza'처럼 뒤에 동작이 오면 'to'를 붙이고, 물건이 오면 바로 써요.",
                    exampleEn = "What do you want to eat?",
                    exampleKo = "뭐 먹고 싶어?"
                ),
                GrammarPoint(
                    pattern = "3주차 동네 탐험 총정리",
                    explanation = "날씨(How is the weather) → 음식(What do you want) → 쇼핑(How much is)까지 외출 영어 3종 세트를 완성했어요!",
                    exampleEn = "How much is this comic book?",
                    exampleKo = "이 만화책은 얼마인가요?"
                )
            ),
            studyTip = "3주차 보스 클리어! 이제 영어로 음식 주문과 쇼핑도 거뜬해요."
        ),

        // ==================== 4주차 ====================
        LessonStudyGuide(
            day = 22,
            keyWords = listOf(
                VocabItem("photo", "사진", "포토"),
                VocabItem("strong", "힘이 센, 튼튼한", "스트롱"),
                VocabItem("cook", "요리하다", "쿡"),
                VocabItem("brother / sister", "형·오빠·남동생 / 누나·언니·여동생", "브라더 / 시스터"),
                VocabItem("family", "가족", "패밀리")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "He is ~ (남자) vs She is ~ (여자)",
                    explanation = "남자 한 명을 가리킬 때는 'He', 여자 한 명을 가리킬 때는 'She'를 써요. 둘 다 be동사는 'is'와 짝꿍이에요.",
                    exampleEn = "He is my dad. He is very strong.",
                    exampleKo = "우리 아빠야. 정말 힘이 세셔."
                ),
                GrammarPoint(
                    pattern = "3인칭 단수 현재형: She cooks",
                    explanation = "주어가 'He'나 'She'일 때는 일반동사 끝에 '-s'를 붙여요! ('I cook' → 'She cooks')",
                    exampleEn = "She is my mom. She cooks well.",
                    exampleKo = "우리 엄마야. 요리를 잘하셔."
                )
            ),
            studyTip = "우리 가족사진을 보면서 'He is my dad.', 'She is my mom.'을 연습해 보세요!"
        ),
        LessonStudyGuide(
            day = 23,
            keyWords = listOf(
                VocabItem("over there", "저쪽에", "오버 데어"),
                VocabItem("those", "저것들 (that의 복수)", "도즈"),
                VocabItem("lion", "사자", "라이언"),
                VocabItem("how many", "몇 개, 몇 마리", "하우 매니"),
                VocabItem("tiger / panda", "호랑이 / 판다", "타이거 / 판다")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "How many + 복수명사 ~?",
                    explanation = "셀 수 있는 동물이나 물건의 개수를 물을 때 'How many' 뒤에 꼭 '-s'가 붙은 복수명사(lions)를 써요!",
                    exampleEn = "How many lions do you see?",
                    exampleKo = "사자가 몇 마리 보이니?"
                ),
                GrammarPoint(
                    pattern = "What are those? → They are ~.",
                    explanation = "멀리 있는 것이 여러 개일 때는 'those(저것들)'로 묻고, 대답할 때는 'They are ~(그것들은 ~야)'로 답해요.",
                    exampleEn = "They are big lions!",
                    exampleKo = "커다란 사자들이야!"
                )
            ),
            studyTip = "가격은 'How much', 개수(마리 수)는 'How many'! 둘의 차이를 기억해 두면 4학년 영어 만점!"
        ),
        LessonStudyGuide(
            day = 24,
            keyWords = listOf(
                VocabItem("reading", "읽고 있는", "리딩"),
                VocabItem("listening to", "~을 듣고 있는", "리스닝 투"),
                VocabItem("music", "음악", "뮤직"),
                VocabItem("talk", "이야기하다", "톡"),
                VocabItem("comic book", "만화책", "코믹 북")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "현재진행형: be동사 + 동사-ing",
                    explanation = "지금 바로 하고 있는 동작을 말할 때 'am/are/is + 동사-ing'를 써요. ('read → reading', 'listen → listening')",
                    exampleEn = "I am reading a comic book.",
                    exampleKo = "만화책을 읽고 있어."
                ),
                GrammarPoint(
                    pattern = "listen to + 소리/음악",
                    explanation = "'~을 듣다'라고 할 때 'listen' 뒤에는 꼭 'to'를 함께 써요. ('listening to music')",
                    exampleEn = "I am listening to music.",
                    exampleKo = "나는 음악을 듣고 있어."
                )
            ),
            studyTip = "'Talk to you later!'는 전화나 채팅을 끊을 때 '이따 또 얘기하자!'로 자주 쓰는 표현이에요."
        ),
        LessonStudyGuide(
            day = 25,
            keyWords = listOf(
                VocabItem("wrong", "잘못된, 이상이 있는", "롱"),
                VocabItem("tired", "피곤한", "타이어드"),
                VocabItem("cold", "감기 (명사), 추운 (형용사)", "콜드"),
                VocabItem("fever / headache", "열 / 두통(머리 아픔)", "피버 / 헤드에이크"),
                VocabItem("get some rest", "좀 쉬다", "겟 썸 레스트")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "What is wrong? → I have a ~.",
                    explanation = "어디가 아프거나 무슨 일이 있는지 물을 때 'What is wrong?'이라고 해요. 아픈 증상은 'I have a + 병명'으로 말해요.",
                    exampleEn = "I have a cold.",
                    exampleKo = "감기에 걸렸어."
                ),
                GrammarPoint(
                    pattern = "Thank you for + -ing",
                    explanation = "'~해 줘서 고마워'라고 구체적인 이유를 말할 때 'for' 뒤에 동사-ing(caring = 걱정해 주기)를 써요.",
                    exampleEn = "Thank you for caring.",
                    exampleKo = "걱정해 줘서 고마워."
                )
            ),
            studyTip = "head(머리) + ache(통증) = headache(두통)! 영어 단어를 합쳐서 외우면 쉬워요."
        ),
        LessonStudyGuide(
            day = 26,
            keyWords = listOf(
                VocabItem("excuse me", "실례합니다", "익스큐즈 미"),
                VocabItem("library", "도서관", "라이브러리"),
                VocabItem("go straight", "똑바로 가다", "고 스트레이트"),
                VocabItem("turn left", "왼쪽으로 돌다", "턴 레프트"),
                VocabItem("next to", "~의 바로 옆에", "넥스트 투")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "길 안내 핵심 명령문 3가지",
                    explanation = "'Go straight(직진)', 'Turn left(좌회전)', 'Turn right(우회전)' 3가지만 기억하면 어떤 길도 영어로 안내할 수 있어요!",
                    exampleEn = "Turn left at the corner.",
                    exampleKo = "모퉁이에서 왼쪽으로 도세요."
                ),
                GrammarPoint(
                    pattern = "next to + 장소",
                    explanation = "16일차의 on/under/in에 이어 'next to(~옆에)'를 익히면 건물 위치를 아주 정확하게 알려줄 수 있어요.",
                    exampleEn = "Is it next to the park?",
                    exampleKo = "공원 옆에 있나요?"
                )
            ),
            studyTip = "모르는 사람에게 말을 걸 때는 먼저 'Excuse me.(실례합니다)'라고 하면 매너 만점!"
        ),
        LessonStudyGuide(
            day = 27,
            keyWords = listOf(
                VocabItem("scientist", "과학자", "사이언티스트"),
                VocabItem("make", "만들다", "메이크"),
                VocabItem("will be", "~가 될 것이다", "윌 비"),
                VocabItem("try my best", "최선을 다하다", "트라이 마이 베스트"),
                VocabItem("because", "~이기 때문에", "비커즈")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "What do you want to be? → I want to be a ~.",
                    explanation = "'무엇이 되고 싶니?'라는 장래희망 질문이에요. 직업 이름 앞에는 꼭 'a(an)'를 붙여요! ('a scientist', 'a soccer player')",
                    exampleEn = "I want to be a scientist.",
                    exampleKo = "나는 과학자가 되고 싶어."
                ),
                GrammarPoint(
                    pattern = "You will be a great ~!",
                    explanation = "'will be'는 '~가 될 거야'라는 응원 표현이에요. 친구의 꿈을 응원할 때 써 보세요!",
                    exampleEn = "You will be a great scientist!",
                    exampleKo = "넌 훌륭한 과학자가 될 거야!"
                )
            ),
            studyTip = "'I will try my best!(최선을 다할게!)'는 어디서나 쓸 수 있는 멋진 다짐 표현이에요."
        ),
        LessonStudyGuide(
            day = 28,
            keyWords = listOf(
                VocabItem("with", "~와 함께", "윗"),
                VocabItem("panda house", "판다 하우스", "판다 하우스"),
                VocabItem("turn right", "오른쪽으로 돌다", "턴 라이트"),
                VocabItem("there are", "~들이 있다", "데어 알"),
                VocabItem("cute", "귀여운", "큐트")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "There are + 복수명사",
                    explanation = "'~들이 있어'라고 존재를 알릴 때 'There are'를 써요. 1마리면 'There is a panda.', 2마리 이상이면 'There are two pandas.'!",
                    exampleEn = "There are two cute pandas!",
                    exampleKo = "귀여운 판다 두 마리가 있어!"
                ),
                GrammarPoint(
                    pattern = "4주차 가족·길 안내·동물 총정리",
                    explanation = "Who(누구) · Where(어디) · How many(몇 마리) 의문사 3총사를 자유자재로 쓰는 4주차 보스 스테이지예요!",
                    exampleEn = "Go straight and turn right.",
                    exampleKo = "쭉 가서 오른쪽으로 돌아."
                )
            ),
            studyTip = "이제 파이널 2일만 남았어요! 4주차까지 완주한 민준이 정말 대단해요!"
        ),

        // ==================== 파이널 ====================
        LessonStudyGuide(
            day = 29,
            keyWords = listOf(
                VocabItem("from", "~출신의, ~로부터", "프롬"),
                VocabItem("Korea", "한국", "코리아"),
                VocabItem("Korean food", "한국 음식", "코리안 푸드"),
                VocabItem("bulgogi", "불고기", "불고기"),
                VocabItem("tteokbokki", "떡볶이", "떡볶이")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "Where are you from? → I am from ~.",
                    explanation = "어느 나라에서 왔는지 묻고 답하는 글로벌 필수 표현이에요. 나라 이름(Korea)은 첫 글자를 대문자로 써요.",
                    exampleEn = "I am from Korea. My name is Minjun.",
                    exampleKo = "한국에서 왔어. 내 이름은 민준이야."
                ),
                GrammarPoint(
                    pattern = "What do you like? / favorite ~",
                    explanation = "취미와 좋아하는 음식을 함께 말하면 외국인 친구와 금방 친해질 수 있어요!",
                    exampleEn = "I like soccer and comic books.",
                    exampleKo = "나는 축구랑 만화책을 좋아해."
                )
            ),
            studyTip = "우리나라 음식 이름(bulgogi, tteokbokki, kimchi)은 영어에서도 그대로 당당하게 말해요!"
        ),
        LessonStudyGuide(
            day = 30,
            keyWords = listOf(
                VocabItem("congratulations", "축하해요!", "콩그래츄레이션즈"),
                VocabItem("speaking", "말하기", "스피킹"),
                VocabItem("confident", "자신감 있는", "컨피던트"),
                VocabItem("champion", "챔피언, 우승자", "챔피언"),
                VocabItem("proud of myself", "나 자신이 자랑스러운", "프라우드 오브 마이셀프")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "동명사 주어: Speaking English is fun.",
                    explanation = "'speak(말하다)'에 '-ing'를 붙여 'Speaking English(영어 말하기)'처럼 문장의 주어로 쓸 수 있어요!",
                    exampleEn = "Speaking English is fun now.",
                    exampleKo = "이제 영어 말하기가 재미있어."
                ),
                GrammarPoint(
                    pattern = "I am proud of myself!",
                    explanation = "'be proud of ~'는 '~을 자랑스러워하다'라는 뜻이고, 'myself'는 '나 자신'이에요. 30일 완주를 스스로 칭찬해 주세요!",
                    exampleEn = "I am proud of myself! Hooray!",
                    exampleKo = "나 자신이 자랑스러워! 만세!"
                )
            ),
            studyTip = "30일 동안 180개 영어 문장을 직접 소리 내어 말했어요! 4학년 영어 자신감 100% 완성! 👑"
        )
    )

    fun getGuide(dayNumber: Int): LessonStudyGuide =
        allGuides.firstOrNull { it.day == dayNumber } ?: allGuides.first()
}
