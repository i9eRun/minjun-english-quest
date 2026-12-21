package com.minjun.englishquest.data

import com.minjun.englishquest.model.GrammarPoint
import com.minjun.englishquest.model.LessonStudyGuide
import com.minjun.englishquest.model.VocabItem

/**
 * 로블록스·브롤스타즈·폴가이즈 테마 30일 다이얼로그 전체의
 * 1단계(단어·문법 브리핑) 및 3단계(한글 뜻 → 영어 타이핑 시험)용 데이터.
 * - 모든 단어는 슬래시('/') 없는 깔끔한 단일 단어/짧은 구로 구성해 3단계 타이핑 시험에 최적화!
 */
object StudyGuideData {

    val allGuides: List<LessonStudyGuide> = listOf(
        // ==================== 1주차: 로블록스 & 폴가이즈 ====================
        LessonStudyGuide(
            day = 1,
            keyWords = listOf(
                VocabItem("great", "아주 좋은", "그레잇"),
                VocabItem("ready", "준비된", "레디"),
                VocabItem("play", "놀다, 게임하다", "플레이"),
                VocabItem("game", "게임", "게임"),
                VocabItem("fun", "재미, 즐거움", "펀")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "How are you? / I am ~.",
                    explanation = "로비에서 친구에게 안부를 물을 때 'How are you?'라고 해요. 대답은 'I am + 기분(great, fine)'으로 해요.",
                    exampleEn = "I am great, thank you.",
                    exampleKo = "나는 아주 좋아, 고마워."
                ),
                GrammarPoint(
                    pattern = "Are you ready for ~? → Yes, I am.",
                    explanation = "'~할 준비 됐니?'라고 물을 때는 'Are'를 맨 앞에 놓아요. '응, 준비됐어!'는 'Yes, I am!'으로 힘차게 답해요.",
                    exampleEn = "Are you ready for Roblox?",
                    exampleKo = "로블록스 할 준비 됐니?"
                )
            ),
            studyTip = "'Have fun!'은 게임 시작 전 친구에게 '재미있게 놀아!'라고 인사할 때 딱 좋아요!"
        ),
        LessonStudyGuide(
            day = 2,
            keyWords = listOf(
                VocabItem("name", "이름", "네임"),
                VocabItem("meet", "만나다", "밋"),
                VocabItem("old", "나이가 든", "올드"),
                VocabItem("grade", "학년", "그레이드"),
                VocabItem("fourth", "네 번째의, 4학년의", "포스")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "What is your ~? / My ~ is ...",
                    explanation = "'너의 ~은 뭐니?'라고 물을 때 'What is your ~?'를 쓰고, 대답할 때는 'My(나의) ~ is ...'로 말해요.",
                    exampleEn = "My name is Minjun.",
                    exampleKo = "내 이름은 민준이야."
                ),
                GrammarPoint(
                    pattern = "in the fourth grade",
                    explanation = "학년을 말할 때는 숫자(four)가 아니라 순서(fourth, 네 번째)를 쓰고 앞에 'the'를 붙여요.",
                    exampleEn = "I am in the fourth grade.",
                    exampleKo = "나는 4학년이야."
                )
            ),
            studyTip = "외국인 로블록스 친구를 만났을 때 'Nice to meet you!'라고 인사해 보세요!"
        ),
        LessonStudyGuide(
            day = 3,
            keyWords = listOf(
                VocabItem("happy", "행복한, 기쁜", "해피"),
                VocabItem("excited", "신난", "익사이티드"),
                VocabItem("because", "~이기 때문에", "비커즈"),
                VocabItem("crown", "왕관", "크라운"),
                VocabItem("tired", "피곤한", "타이어드")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "Why ~? → Because ...",
                    explanation = "이유를 물을 때 'Why(왜)?'를 쓰고, 이유를 말할 때는 'Because(~이기 때문에)'로 문장을 시작해요.",
                    exampleEn = "Because I won a gold crown!",
                    exampleKo = "황금 왕관을 따냈거든!"
                ),
                GrammarPoint(
                    pattern = "No, I am not.",
                    explanation = "'Are you ~?'에 아니라고 답할 때는 'am' 뒤에 'not'을 붙여 'No, I am not.'이라고 말해요.",
                    exampleEn = "No, I am not. I am ready!",
                    exampleKo = "아니, 안 피곤해. 준비됐어!"
                )
            ),
            studyTip = "win(이기다)의 과거형은 'won(이겼다, 따냈다)'이에요!"
        ),
        LessonStudyGuide(
            day = 4,
            keyWords = listOf(
                VocabItem("item", "아이템, 물건", "아이템"),
                VocabItem("sword", "검, 칼", "소드"),
                VocabItem("shield", "방패", "쉴드"),
                VocabItem("bag", "가방", "백"),
                VocabItem("fly", "날다", "플라이")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "What is this ~? → It is ~.",
                    explanation = "가까이 있는 아이템 하나를 물을 때 'this(이것)'를 쓰고, 대답할 때는 'It(그것)'으로 받아 말해요.",
                    exampleEn = "It is my new magic sword.",
                    exampleKo = "이건 내 새 마법 검이야."
                ),
                GrammarPoint(
                    pattern = "Do you have ~? → Yes, I do.",
                    explanation = "'가지고 있니?'라고 물을 때 'Do you have ~?'를 쓰고, 대답할 때도 'do'로 맞춰 답해요.",
                    exampleEn = "Do you have a jetpack?",
                    exampleKo = "제트팩도 가지고 있니?"
                )
            ),
            studyTip = "'sword'의 'w'는 소리가 나지 않아요! '스워드'가 아니라 '소드'라고 발음해요."
        ),
        LessonStudyGuide(
            day = 5,
            keyWords = listOf(
                VocabItem("use", "사용하다", "유즈"),
                VocabItem("speed", "속도, 빠른", "스피드"),
                VocabItem("sure", "물론이지", "슈어"),
                VocabItem("join", "참가하다, 합류하다", "조인"),
                VocabItem("team", "팀", "팀")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "Can I + 동사원형 ~?",
                    explanation = "'내가 ~해도 될까?'라고 정중하게 허락을 구할 때 쓰는 필수 표현! 뒤에 동사 원래 모양이 와요.",
                    exampleEn = "Can I use your speed boots?",
                    exampleKo = "네 스피드 부츠 좀 써도 될까?"
                ),
                GrammarPoint(
                    pattern = "Here you are. / You are welcome.",
                    explanation = "아이템을 건네줄 때 'Here you are.(여기 있어)', 고맙다는 인사에 'You are welcome.(천만에)'을 써요.",
                    exampleEn = "Sure, here you are.",
                    exampleKo = "물론이지, 여기 있어."
                )
            ),
            studyTip = "'Can I join your team?'을 외워두면 해외 멀티플레이에서 바로 팀을 구할 수 있어요!"
        ),
        LessonStudyGuide(
            day = 6,
            keyWords = listOf(
                VocabItem("sorry", "미안한", "쏘리"),
                VocabItem("just", "그냥, 단지", "저스트"),
                VocabItem("track", "트랙, 경주로", "트랙"),
                VocabItem("luck", "행운", "럭"),
                VocabItem("careful", "조심하는", "케어풀")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "I am sorry. → That is OK.",
                    explanation = "실수했을 때 'I am sorry.'로 사과하고, 괜찮다고 할 때는 'That is OK.' 또는 'No problem.'이라고 해요.",
                    exampleEn = "That is OK. It is just a game.",
                    exampleKo = "괜찮아. 그냥 게임이잖아."
                ),
                GrammarPoint(
                    pattern = "Be + 형용사 (명령문)",
                    explanation = "'조심해!'처럼 ~하라고 말할 때 형용사 앞에 'Be'를 붙여 'Be careful!'이라고 말해요.",
                    exampleEn = "No problem! Be careful.",
                    exampleKo = "별말씀을! 조심해."
                )
            ),
            studyTip = "'Good luck!(행운을 빌어!)'은 게임에서 상대방을 응원하는 멋진 매너 표현이에요."
        ),
        LessonStudyGuide(
            day = 7,
            keyWords = listOf(
                VocabItem("hello", "안녕", "헬로우"),
                VocabItem("jump", "점프하다", "점프"),
                VocabItem("super", "슈퍼, 엄청난", "슈퍼"),
                VocabItem("please", "제발, 부탁해", "플리즈"),
                VocabItem("here", "여기에", "히어")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "1주차 로블록스 질문 3종 복습",
                    explanation = "'What is ~?(무엇)', 'How are you?(안부)', 'Can I ~?(허락)' 3가지면 어떤 로비에서도 자신 있게 말할 수 있어요!",
                    exampleEn = "Can I use it, please?",
                    exampleKo = "내가 잠깐 써도 될까?"
                ),
                GrammarPoint(
                    pattern = "앞의 아이템을 대신하는 'it'",
                    explanation = "이미 말한 'super jump coil'을 또 말하지 않고 짧은 'it(그것)'으로 대신할 수 있어요.",
                    exampleEn = "It is my super jump coil.",
                    exampleKo = "내 슈퍼 점프 코일이야."
                )
            ),
            studyTip = "1주차 보스 스테이지! 1~4단계를 모두 깨고 첫 PERFECT 트로피에 도전해 보세요!"
        ),

        // ==================== 2주차: 브롤스타즈 배틀 아레나 ====================
        LessonStudyGuide(
            day = 8,
            keyWords = listOf(
                VocabItem("wake up", "일어나다", "웨이크 업"),
                VocabItem("time", "시간", "타임"),
                VocabItem("quest", "퀘스트, 임무", "퀘스트"),
                VocabItem("after", "~한 후에", "애프터"),
                VocabItem("homework", "숙제", "홈워크")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "What time is it? → It is ~ o'clock.",
                    explanation = "시간을 말할 때도 주어로 'It'을 써요! 정각 뒤에는 'o'clock'을 붙여 말해요.",
                    exampleEn = "It is nine o'clock.",
                    exampleKo = "9시예요."
                ),
                GrammarPoint(
                    pattern = "It is time for ~ / At + 시각",
                    explanation = "'~할 시간이야'는 'It is time for ~', '4시에'처럼 정확한 시각 앞에는 전치사 'at'을 써요.",
                    exampleEn = "At four o'clock after homework.",
                    exampleKo = "숙제 끝내고 4시에 해요."
                )
            ),
            studyTip = "아침 9시는 'nine o'clock', 오후 4시는 'four o'clock'!"
        ),
        LessonStudyGuide(
            day = 9,
            keyWords = listOf(
                VocabItem("morning", "아침", "모닝"),
                VocabItem("study", "공부하다", "스터디"),
                VocabItem("breakfast", "아침 식사", "브렉퍼스트"),
                VocabItem("when", "언제", "웬"),
                VocabItem("bed", "침대", "베드")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "What do you do ~?",
                    explanation = "앞의 'do'는 질문 도우미, 뒤의 'do'는 '하다'라는 뜻이에요. '너는 무엇을 하니?'를 물을 때 써요.",
                    exampleEn = "What do you do in the morning?",
                    exampleKo = "아침에 무엇을 하니?"
                ),
                GrammarPoint(
                    pattern = "When do you ~?",
                    explanation = "'When(언제)'을 맨 앞에 넣으면 어떤 일을 하는 시간을 물어볼 수 있어요.",
                    exampleEn = "When do you play games?",
                    exampleKo = "게임은 언제 하니?"
                )
            ),
            studyTip = "'go to bed'는 '잠자리에 들다'라는 뜻의 세트 표현이에요!"
        ),
        LessonStudyGuide(
            day = 10,
            keyWords = listOf(
                VocabItem("love", "아주 좋아하다", "러브"),
                VocabItem("funny", "웃긴, 재미있는", "퍼니"),
                VocabItem("favorite", "가장 좋아하는", "페이버릿"),
                VocabItem("best", "제일, 최고로", "베스트"),
                VocabItem("who", "누구", "후")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "Do you like ~? → Yes, I love ~!",
                    explanation = "좋아하는지 물을 때 'Do you like ~?'를 써요. 엄청 좋아할 때는 'like' 대신 'love'를 쓰면 감정이 확 살아요!",
                    exampleEn = "Yes, I love Brawl Stars!",
                    exampleKo = "응, 나 브롤스타즈 엄청 좋아해!"
                ),
                GrammarPoint(
                    pattern = "Who is your favorite ~?",
                    explanation = "사람이나 캐릭터를 물을 때는 'Who(누구)'를 써요. 'I like Leon best!'처럼 끝에 'best'를 붙이면 최고라는 뜻!",
                    exampleEn = "Who is your favorite brawler?",
                    exampleKo = "가장 좋아하는 브롤러가 누구야?"
                )
            ),
            studyTip = "'super funny'처럼 'super'를 앞에 붙이면 '완전~'이라는 신나는 게임 느낌이나요!"
        ),
        LessonStudyGuide(
            day = 11,
            keyWords = listOf(
                VocabItem("wall", "벽", "월"),
                VocabItem("high", "높이, 높은", "하이"),
                VocabItem("goal", "골, 목표", "골"),
                VocabItem("pass", "패스하다, 건네다", "패스"),
                VocabItem("win", "이기다", "윈")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "Can you + 동사? → Yes, I can.",
                    explanation = "'~할 수 있니?(능력)'를 물을 때 'Can you ~?'를 써요. 대답할 때도 'can'으로 맞춰 답해요.",
                    exampleEn = "Yes, I can jump very high.",
                    exampleKo = "응, 아주 높이 점프할 수 있어."
                ),
                GrammarPoint(
                    pattern = "명령문: Pass the ball!",
                    explanation = "경기 중 빠르게 요청할 때는 주어 없이 동사부터 말해요! ('Pass the ball!', 'Watch out!')",
                    exampleEn = "Yes, I can! Pass the ball!",
                    exampleKo = "응, 할 수 있어! 공을 패스해 줘!"
                )
            ),
            studyTip = "'beat a boss'는 '보스를 물리치다, 이기다'라는 뜻이에요!"
        ),
        LessonStudyGuide(
            day = 12,
            keyWords = listOf(
                VocabItem("defend", "수비하다, 방어하다", "디펜드"),
                VocabItem("grab", "잡다, 챙기다", "그랩"),
                VocabItem("gem", "보석", "젬"),
                VocabItem("bush", "수풀, 덤불", "부시"),
                VocabItem("awesome", "최고의, 굉장한", "어썸")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "Let's + 동사원형!",
                    explanation = "'우리 같이 ~하자!'라고 게임 모드를 제안할 때 써요. 대답은 'Sounds great!', 'Good idea!'가 딱이에요.",
                    exampleEn = "Let's play Brawl Ball!",
                    exampleKo = "우리 브롤 볼 하자!"
                ),
                GrammarPoint(
                    pattern = "I will + 동사원형 (~할게)",
                    explanation = "내 역할을 정해서 말할 때 'I will defend.(내가 수비할게)'처럼 'will + 동사'를 써요.",
                    exampleEn = "Sounds great! I will defend.",
                    exampleKo = "좋아! 내가 수비할게."
                )
            ),
            studyTip = "브롤스타즈의 'Gem Grab'이 바로 '보석(Gem) + 챙기기(Grab)'라는 뜻이에요!"
        ),
        LessonStudyGuide(
            day = 13,
            keyWords = listOf(
                VocabItem("color", "색깔", "컬러"),
                VocabItem("blue", "파란색", "블루"),
                VocabItem("gold", "황금색, 금", "골드"),
                VocabItem("lucky", "행운의", "럭키"),
                VocabItem("skin", "스킨, 겉모습", "스킨")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "What is your favorite ~?",
                    explanation = "color, skin, game, brawler 무엇이든 넣어서 '가장 좋아하는 ~이 뭐니?'라고 물어볼 수 있는 만능 패턴!",
                    exampleEn = "What is your favorite color?",
                    exampleKo = "가장 좋아하는 색깔이 뭐니?"
                ),
                GrammarPoint(
                    pattern = "It looks + 형용사",
                    explanation = "'그것은 ~해 보인다'라는 뜻이에요. 주어가 'it'이라서 'look'에 '-s'가 붙어 'looks'가 돼요!",
                    exampleEn = "Yes, it looks really cool!",
                    exampleKo = "응, 정말 멋져 보여!"
                )
            ),
            studyTip = "'dragon skin(드래곤 스킨)'처럼 꾸며주는 말이 항상 앞에 와요!"
        ),
        LessonStudyGuide(
            day = 14,
            keyWords = listOf(
                VocabItem("now", "지금", "나우"),
                VocabItem("three", "숫자 3, 셋", "쓰리"),
                VocabItem("ball", "공", "볼"),
                VocabItem("team up", "팀을 이루다", "팀 업"),
                VocabItem("great", "아주 좋은", "그레잇")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "Do you ~? vs Can you ~? 구별하기",
                    explanation = "'Do you ~?'는 'Yes, I do.', 'Can you ~?'는 'Yes, I can.'으로 첫 단어를 맞춰서 대답하는 게 핵심!",
                    exampleEn = "Yes, I do. Can you play?",
                    exampleKo = "응, 좋아해. 너도 할 수 있어?"
                ),
                GrammarPoint(
                    pattern = "Let's team up! / Let's win!",
                    explanation = "'team up'은 '함께 팀을 맺다'라는 게임 필수 표현이에요. 'Let's'와 만나면 최고의 작전 구호가 돼요!",
                    exampleEn = "Yes, I can! Let's team up!",
                    exampleKo = "응, 할 수 있어! 팀을 이루자!"
                )
            ),
            studyTip = "2주차 브롤 아레나 보스전! 4단계 문장 조립까지 성공해 왕관을 차지하세요!"
        ),

        // ==================== 3주차: 폴가이즈 & 게임 상점 ====================
        LessonStudyGuide(
            day = 15,
            keyWords = listOf(
                VocabItem("weather", "날씨", "웨더"),
                VocabItem("cold", "추운", "콜드"),
                VocabItem("snowy", "눈이 오는", "스노위"),
                VocabItem("ice", "얼음, 빙판", "아이스"),
                VocabItem("slide", "미끄러지다", "슬라이드")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "How is the weather? → It is ~.",
                    explanation = "날씨를 말할 때도 'It is'를 써요! snow(눈)에 '-y'를 붙이면 'snowy(눈이 오는)'가 돼요.",
                    exampleEn = "It is cold and snowy.",
                    exampleKo = "춥고 눈이 와요."
                ),
                GrammarPoint(
                    pattern = "Put on ~ / Watch out for ~",
                    explanation = "'Put on(입어라)'과 'Watch out for(~을 조심해라)'는 게임에서도 실생활에서도 매일 쓰는 표현이에요!",
                    exampleEn = "Okay! Watch out for the ice.",
                    exampleKo = "좋아! 빙판길을 조심해."
                )
            ),
            studyTip = "폴가이즈 얼음 맵에서 미끄러질 때 'Watch out for the ice!'를 떠올려 보세요!"
        ),
        LessonStudyGuide(
            day = 16,
            keyWords = listOf(
                VocabItem("where", "어디에", "웨어"),
                VocabItem("headset", "헤드셋", "헤드셋"),
                VocabItem("desk", "책상", "데스크"),
                VocabItem("under", "~의 아래에", "언더"),
                VocabItem("box", "상자", "박스")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "위치 전치사 3총사: on / under / in",
                    explanation = "'on(~위에)', 'under(~아래에)', 'in(~안에)' 3가지만 알면 방 안 어디 있는 물건도 영어로 설명할 수 있어요!",
                    exampleEn = "It is under the chair.",
                    exampleKo = "의자 아래에 있어."
                ),
                GrammarPoint(
                    pattern = "Where is(It is) vs Where are(They are)",
                    explanation = "1개(headset)는 'Where is ~? → It is ~', 여러 개(cards)는 'Where are ~? → They are ~'를 써요!",
                    exampleEn = "They are in the box.",
                    exampleKo = "상자 안에 있어."
                )
            ),
            studyTip = "내 책상 위 물건을 가리키며 'It is on the desk!'라고 한 번 말해 보세요."
        ),
        LessonStudyGuide(
            day = 17,
            keyWords = listOf(
                VocabItem("welcome", "어서 오세요", "웰컴"),
                VocabItem("want", "원하다", "원트"),
                VocabItem("burger", "햄버거", "버거"),
                VocabItem("drink", "마실 것", "드링크"),
                VocabItem("juice", "주스", "주스")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "What do you want? → I want ~, please.",
                    explanation = "로블록스 타이쿤 가게나 진짜 식당에서 주문할 때 'I want + 음식, please.'라고 말하면 완벽해요!",
                    exampleEn = "I want a cheese burger, please.",
                    exampleKo = "치즈버거 하나 주세요."
                ),
                GrammarPoint(
                    pattern = "For here or to go?",
                    explanation = "'여기서 드시나요(For here), 가져가시나요(to go)?'라는 해외 매장 필수 질문이에요!",
                    exampleEn = "For here, thank you.",
                    exampleKo = "여기서 먹을게요, 감사합니다."
                )
            ),
            studyTip = "'or'는 '또는, 아니면'이라는 뜻으로 둘 중 하나를 고를 때 써요!"
        ),
        LessonStudyGuide(
            day = 18,
            keyWords = listOf(
                VocabItem("pizza", "피자", "피자"),
                VocabItem("delicious", "아주 맛있는", "딜리셔스"),
                VocabItem("more", "더 많이", "모어"),
                VocabItem("slice", "한 조각", "슬라이스"),
                VocabItem("spicy", "매운", "스파이시")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "How is ~? vs How about ~?",
                    explanation = "'How is the pizza?(맛이 어때?)'는 느낌을 묻고, 'How about ~?(~은 어때?)'는 다른 메뉴를 추천할 때 써요.",
                    exampleEn = "How about this spicy chicken?",
                    exampleKo = "이 매운 치킨은 어때?"
                ),
                GrammarPoint(
                    pattern = "A, but B (~하지만 ...하다)",
                    explanation = "'but'은 앞과 뒤의 느낌이 반대일 때 이어주는 연결어예요. ('맵다, 하지만 맛있다!')",
                    exampleEn = "It is spicy, but yummy!",
                    exampleKo = "맵지만 맛있어요!"
                )
            ),
            studyTip = "피자 한 조각은 'one slice', 두 조각은 'two slices'라고 해요!"
        ),
        LessonStudyGuide(
            day = 19,
            keyWords = listOf(
                VocabItem("help", "돕다", "헬프"),
                VocabItem("coin", "코인, 동전", "코인"),
                VocabItem("cape", "망토", "케이프"),
                VocabItem("five", "숫자 5, 다섯", "파이브"),
                VocabItem("take", "고르다, 사다", "테이크")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "How much is this / that ~?",
                    explanation = "가격을 물을 때는 'How much is ~?'를 써요. 가까운 건 'this(이것)', 먼 건 'that(저것)'!",
                    exampleEn = "How much is this skin?",
                    exampleKo = "이 스킨은 얼마인가요?"
                ),
                GrammarPoint(
                    pattern = "I will take ~, please.",
                    explanation = "상점에서 '~으로 살게요'라고 결정할 때 'I will take ~'라고 말하면 진짜 원어민처럼 들려요!",
                    exampleEn = "I will take the skin, please.",
                    exampleKo = "스킨으로 살게요."
                )
            ),
            studyTip = "'May I help you?(도와드릴까요?)'는 게임 상점 NPC가 자주 하는 인사예요!"
        ),
        LessonStudyGuide(
            day = 20,
            keyWords = listOf(
                VocabItem("Friday", "금요일", "프라이데이"),
                VocabItem("Saturday", "토요일", "새러데이"),
                VocabItem("Sunday", "일요일", "선데이"),
                VocabItem("party", "파티", "파티"),
                VocabItem("visit", "방문하다", "비짓")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "What day is it today? → It is ~.",
                    explanation = "요일을 물을 때는 'What day is it?'이라고 해요. 요일 이름(Friday, Saturday, Sunday)은 첫 글자가 대문자!",
                    exampleEn = "It is Friday!",
                    exampleKo = "금요일이야!"
                ),
                GrammarPoint(
                    pattern = "on + 요일 / I will + 동사",
                    explanation = "특정 요일 앞에는 'on(on Saturday)'을 쓰고, 앞으로 할 계획은 'I will + 동사'로 말해요.",
                    exampleEn = "Yes, I will join the party cup.",
                    exampleKo = "응, 파티 컵 대회에 참가할 거야."
                )
            ),
            studyTip = "3단계 단어 시험에서 요일을 쓸 때는 소문자로 써도 정답으로 인정되니 편하게 도전해요!"
        ),
        LessonStudyGuide(
            day = 21,
            keyWords = listOf(
                VocabItem("outside", "바깥에", "아웃사이드"),
                VocabItem("sunny", "화창한", "써니"),
                VocabItem("eat", "먹다", "잇"),
                VocabItem("four", "숫자 4, 넷", "포"),
                VocabItem("crown", "왕관", "크라운")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "want to + 동사 vs want + 명사",
                    explanation = "'먹고 싶어'는 'want to eat', '피자를 원해'는 'want pizza'처럼 뒤에 동작이면 'to'를 붙여요.",
                    exampleEn = "What do you want to eat?",
                    exampleKo = "뭐 먹고 싶어?"
                ),
                GrammarPoint(
                    pattern = "3주차 상점·주문·날씨 총정리",
                    explanation = "날씨(How is the weather) → 음식(What do you want) → 가격(How much is)까지 완벽 마스터!",
                    exampleEn = "How much is this gold crown?",
                    exampleKo = "이 황금 왕관은 얼마인가요?"
                )
            ),
            studyTip = "3주차 보스전 완료하면 👑 폴가이즈 왕관 배지를 획득해요!"
        ),

        // ==================== 4주차: 가족, 펫 시뮬, 미래 개발자 ====================
        LessonStudyGuide(
            day = 22,
            keyWords = listOf(
                VocabItem("photo", "사진", "포토"),
                VocabItem("dad", "아빠", "대드"),
                VocabItem("strong", "힘이 센", "스트롱"),
                VocabItem("cook", "요리하다", "쿡"),
                VocabItem("family", "가족", "패밀리")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "He is ~ (남자) vs She is ~ (여자)",
                    explanation = "남자 한 명은 'He is', 여자 한 명은 'She is'로 소개해요.",
                    exampleEn = "He is my dad. He is very strong.",
                    exampleKo = "우리 아빠야. 정말 힘이 세셔."
                ),
                GrammarPoint(
                    pattern = "3인칭 단수 동사: She cooks",
                    explanation = "주어가 'He'나 'She'일 때는 동사 끝에 '-s'를 붙여요! ('I cook' → 'She cooks')",
                    exampleEn = "She is my mom. She cooks well.",
                    exampleKo = "우리 엄마야. 요리를 잘하셔."
                )
            ),
            studyTip = "가족을 영어로 멋지게 소개할 수 있으면 어떤 영어 시험에서도 백점!"
        ),
        LessonStudyGuide(
            day = 23,
            keyWords = listOf(
                VocabItem("huge", "거대한", "휴즈"),
                VocabItem("lion", "사자", "라이언"),
                VocabItem("pet", "반려동물, 펫", "펫"),
                VocabItem("tiger", "호랑이", "타이거"),
                VocabItem("dragon", "드래곤, 용", "드래곤")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "How many + 복수명사 ~?",
                    explanation = "펫이 몇 마리인지 셀 때 'How many' 뒤에 꼭 '-s'를 붙인 복수명사(lions)를 써요!",
                    exampleEn = "How many lions do you have?",
                    exampleKo = "사자가 몇 마리 있니?"
                ),
                GrammarPoint(
                    pattern = "What are those? → They are ~.",
                    explanation = "멀리 있는 여러 개를 가리킬 때는 'those(저것들)', 대답은 'They are ~(그것들은 ~야)'!",
                    exampleEn = "They are huge lions!",
                    exampleKo = "거대한 사자 펫들이야!"
                )
            ),
            studyTip = "로블록스 펫 시뮬레이터에서 제일 큰 펫을 'Huge Pet(휴즈 펫)'이라고 불러요!"
        ),
        LessonStudyGuide(
            day = 24,
            keyWords = listOf(
                VocabItem("building", "짓고 있는", "빌딩"),
                VocabItem("house", "집", "하우스"),
                VocabItem("watching", "보고 있는", "왓칭"),
                VocabItem("video", "영상, 비디오", "비디오"),
                VocabItem("talk", "이야기하다", "톡")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "현재진행형: be동사 + 동사-ing",
                    explanation = "지금 바로 하고 있는 일을 말할 때 'am/are/is + 동사-ing'를 써요! ('build → building', 'watch → watching')",
                    exampleEn = "I am building a Roblox house.",
                    exampleKo = "로블록스 집을 짓고 있어."
                ),
                GrammarPoint(
                    pattern = "What are you doing now?",
                    explanation = "친구에게 '지금 뭐 하고 있어?'라고 물을 때 가장 많이 쓰는 일상 영어 질문이에요!",
                    exampleEn = "What are you doing now?",
                    exampleKo = "너는 지금 뭐 해?"
                )
            ),
            studyTip = "'Talk to you later!'는 친구와 채팅을 마칠 때 쓰는 멋진 인사예요."
        ),
        LessonStudyGuide(
            day = 25,
            keyWords = listOf(
                VocabItem("wrong", "잘못된, 이상한", "롱"),
                VocabItem("cold", "감기", "콜드"),
                VocabItem("headache", "두통, 머리 아픔", "헤드에이크"),
                VocabItem("eyes", "두 눈", "아이즈"),
                VocabItem("rest", "휴식", "레스트")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "What is wrong? → I have a ~.",
                    explanation = "어디가 아픈지 물을 때 'What is wrong?', 아픈 증상을 말할 때는 'I have a + 병명'을 써요.",
                    exampleEn = "I have a cold.",
                    exampleKo = "감기에 걸렸어."
                ),
                GrammarPoint(
                    pattern = "Thank you for + -ing",
                    explanation = "'~해 줘서 고마워'라고 이유를 말할 때 'for' 뒤에 동사-ing(caring)를 붙여요.",
                    exampleEn = "Thank you for caring.",
                    exampleKo = "걱정해 줘서 고마워."
                )
            ),
            studyTip = "게임할 때 30분마다 잠깐 먼 곳을 보며 눈을 쉬게 해주면 시력이 튼튼해져요!"
        ),
        LessonStudyGuide(
            day = 26,
            keyWords = listOf(
                VocabItem("secret", "비밀의", "시크릿"),
                VocabItem("shop", "가게, 상점", "샵"),
                VocabItem("straight", "똑바로", "스트레이트"),
                VocabItem("left", "왼쪽", "레프트"),
                VocabItem("tower", "타워, 탑", "타워")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "길 안내 명령문: Go straight / Turn left",
                    explanation = "'Go straight(직진하세요)', 'Turn left(왼쪽으로 도세요)', 'Turn right(오른쪽으로 도세요)' 3가지가 핵심!",
                    exampleEn = "Turn left at the tower.",
                    exampleKo = "타워에서 왼쪽으로 도세요."
                ),
                GrammarPoint(
                    pattern = "next to + 장소 (~옆에)",
                    explanation = "'next to the park(공원 옆에)'처럼 건물이 어디에 붙어 있는지 설명할 때 써요.",
                    exampleEn = "Is it next to the park?",
                    exampleKo = "공원 옆에 있나요?"
                )
            ),
            studyTip = "'Excuse me.(실례합니다)'를 먼저 말하면 길 물을 때 아주 정중해요!"
        ),
        LessonStudyGuide(
            day = 27,
            keyWords = listOf(
                VocabItem("maker", "만드는 사람, 개발자", "메이커"),
                VocabItem("make", "만들다", "메이크"),
                VocabItem("cool", "멋진", "쿨"),
                VocabItem("map", "지도, 맵", "맵"),
                VocabItem("creator", "창작자, 크리에이터", "크리에이터")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "What do you want to be? → I want to be a ~.",
                    explanation = "장래희망을 말할 때 'I want to be a + 직업'을 써요. 직업 이름 앞에는 꼭 'a'를 붙여요!",
                    exampleEn = "I want to be a game maker.",
                    exampleKo = "나는 게임 개발자가 되고 싶어."
                ),
                GrammarPoint(
                    pattern = "You will be a great ~!",
                    explanation = "'넌 훌륭한 ~가 될 거야!'라는 미래 응원 표현이에요.",
                    exampleEn = "You will be a great creator!",
                    exampleKo = "넌 훌륭한 크리에이터가 될 거야!"
                )
            ),
            studyTip = "로블록스 스튜디오로 직접 맵을 만드는 사람들을 'Creator(크리에이터)'라고 불러요!"
        ),
        LessonStudyGuide(
            day = 28,
            keyWords = listOf(
                VocabItem("gate", "문, 게이트", "게이트"),
                VocabItem("right", "오른쪽", "라이트"),
                VocabItem("cute", "귀여운", "큐트"),
                VocabItem("two", "숫자 2, 둘", "투"),
                VocabItem("there", "거기에", "데어")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "There are + 복수명사 (~들이 있다)",
                    explanation = "1마리면 'There is a dragon.', 2마리 이상이면 'There are two dragons!'로 써요.",
                    exampleEn = "There are two cute dragons!",
                    exampleKo = "귀여운 드래곤 두 마리가 있어!"
                ),
                GrammarPoint(
                    pattern = "Who / Where / How many 의문사 총출동",
                    explanation = "누구(Who), 어디(Where), 몇 마리(How many)를 자유롭게 쓰면 4주차 보스도 문제없어요!",
                    exampleEn = "Go straight and turn right.",
                    exampleKo = "쭉 가서 오른쪽으로 돌아."
                )
            ),
            studyTip = "이제 파이널 2일만 남았어요! 그랜드 챔피언이 눈앞이에요!"
        ),

        // ==================== 파이널 ====================
        LessonStudyGuide(
            day = 29,
            keyWords = listOf(
                VocabItem("from", "~출신의", "프롬"),
                VocabItem("Korea", "한국", "코리아"),
                VocabItem("food", "음식", "푸드"),
                VocabItem("bulgogi", "불고기", "불고기"),
                VocabItem("world", "세계", "월드")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "Where are you from? → I am from ~.",
                    explanation = "글로벌 게임 서버에서 어느 나라 친구인지 물을 때 쓰는 대표 표현이에요! 나라 이름은 첫 글자 대문자!",
                    exampleEn = "I am from Korea. My name is Minjun.",
                    exampleKo = "한국에서 왔어. 내 이름은 민준이야."
                ),
                GrammarPoint(
                    pattern = "What games do you like?",
                    explanation = "'What + 명사 + do you like?'로 좋아하는 게임·음식·동물을 구체적으로 물어볼 수 있어요.",
                    exampleEn = "I like Roblox and Brawl Stars.",
                    exampleKo = "나는 로블록스랑 브롤스타즈를 좋아해."
                )
            ),
            studyTip = "글로벌 서버에서 'I am from Korea!'라고 말하면 외국 친구들이 정말 반가워해요!"
        ),
        LessonStudyGuide(
            day = 30,
            keyWords = listOf(
                VocabItem("stage", "스테이지, 단계", "스테이지"),
                VocabItem("speaking", "말하기", "스피킹"),
                VocabItem("confident", "자신감 있는", "컨피던트"),
                VocabItem("champion", "챔피언, 우승자", "챔피언"),
                VocabItem("proud", "자랑스러운", "프라우드")
            ),
            grammarPoints = listOf(
                GrammarPoint(
                    pattern = "동명사 주어: Speaking English is fun.",
                    explanation = "'speak(말하다)'에 '-ing'를 붙여 'Speaking English(영어 말하기)'를 문장의 주어로 쓸 수 있어요!",
                    exampleEn = "Speaking English is fun now.",
                    exampleKo = "이제 영어 말하기가 재미있어."
                ),
                GrammarPoint(
                    pattern = "I am proud of myself!",
                    explanation = "'나는 나 자신이 자랑스러워!'라는 멋진 표현이에요. 게임이 끝날 때 쓰는 'GG'는 'Good Game!'의 줄임말!",
                    exampleEn = "I am proud of myself! GG!",
                    exampleKo = "나 자신이 자랑스러워! 최고의 게임!"
                )
            ),
            studyTip = "30일 올 클리어! 민준이는 이제 어떤 영어 수업도 자신 있는 그랜드 영어 챔피언! 👑"
        )
    )

    fun getGuide(dayNumber: Int): LessonStudyGuide =
        allGuides.firstOrNull { it.day == dayNumber } ?: allGuides.first()
}
