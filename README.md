# 🐉 민준이의 방학 영어 모험 (Minjun's English Quest)

2027년 초등학교 4학년이 되는 민준이를 위한 **겨울방학 30일 영어 말하기 롤플레이 안드로이드 앱**입니다.  
**SKT ZEM 포켓몬 키즈폰(1세대~최신 파이리 에디션)** 스펙에 맞춰 가볍고 직관적으로 제작했습니다.

---

## 📲 최신 APK 바로 다운로드

GitHub Releases에 릴리스가 발행되면 아래 **고정 다운로드 주소**로 언제든 최신 APK를 받을 수 있습니다.  
*(저장소를 올린 뒤 `<GITHUB_계정명>`을 본인 계정으로 바꾸어 북마크하세요)*

- **최신 APK 직접 다운로드:**  
  `https://github.com/<GITHUB_계정명>/minjun-english-quest/releases/latest/download/minjun-english-quest.apk`
- 앱 설치 후에는 **앱 내 [알람·설정] → [최신 버전 확인하기]** 버튼으로 GitHub에서 새 APK를 자동 다운로드 및 설치할 수 있습니다.

---

## ✨ 주요 기능

1. **⏰ 아침 9시 음성 알람 (`"민준아, 영어공부하자!"`)**
   - 매일 오전 9시에 차임벨과 함께 한국어 음성으로 `"민준아, 영어공부하자!"` 알람이 울립니다.
   - 인앱 설정에서 **ON/OFF, 시간 조절, 이미 공부한 날 건너뛰기, 미리 듣기**를 지원합니다.
2. **🗣️ A ↔ B 양방향 대화 롤플레이 & 역할 바꾸기**
   - 1차전(앱 = A, 민준 = B)과 2차전(민준 = A, 앱 = B)으로 역할을 바꿔 질문과 대답을 모두 직접 말하며 익힙니다.
   - 초등학생 발음을 배려한 **어린이 친화 스피킹 채점 엔진**(축약형·숫자·동음이의어 보정 + 단어별 초록/주황 피드백 + 속도 조절 🐢/🐇 + 힌트 3단계).
3. **📅 30일 방학 출석 도장판 · 파트너 진화 · 화면 보상**
   - 2022 개정 초3~4 핵심 의사소통 표현 기반 **30일(4주 + 졸업전) 실생활 대화 커리큘럼**.
   - 미션 성공 시 풀스크린 폭죽 축하 화면, 파트너 드래곤 **'스피키' 5단계 진화**, 배지 도감 15종, 30일 완주 상장, 부모님 PIN 보호 보상 쿠폰함 제공.
4. **📱 포켓몬 키즈폰 최적화**
   - `minSdk 28` (Android 9) ~ `targetSdk 35` (Android 15), 세로 화면 & 5.3"~6.7" 한 손 대형 마이크 UI, 오프라인 우선 경량 설계.

---

## 🚀 GitHub에 올리고 자동 빌드·배포하는 방법

### 1) GitHub 저장소 생성 및 푸시
GitHub에서 **Public 저장소**(`minjun-english-quest`)를 만든 뒤 아래 명령을 실행합니다.
```bash
git remote add origin https://github.com/<본인_계정명>/minjun-english-quest.git
git push -u origin main
```

### 2) 첫 릴리스(APK) 자동 빌드 및 배포
- 방법 A (태그 푸시):
  ```bash
  git tag v1.0.0
  git push origin v1.0.0
  ```
- 방법 B (GitHub 웹에서 클릭):  
  GitHub 저장소 → **Actions** 탭 → **Build & Publish Android Release APK** → **Run workflow** 클릭!

> 💡 **자동 빌드 시 저장소 주소 자동 주입:**  
> GitHub Actions가 빌드할 때 현재 저장소의 계정명과 저장소 이름을 APK 내부(`BuildConfig`)에 자동 주입하므로, 빌드된 APK는 별도 설정 없이 바로 해당 GitHub 저장소에서 업데이트를 확인합니다!

### 3) (권장) 데이터 유지 업데이트를 위한 서명 키(Keystore) 등록
매 업데이트마다 기존 출석·진화 기록을 유지한 채 덮어쓰기 설치를 하려면, 최초 1회 키스토어를 만들어 GitHub Secrets에 등록해 두세요.

1. 키스토어 생성 (Android Studio JBR 또는 JDK):
   ```bash
   keytool -genkey -v -keystore release-keystore.jks -keyalg RSA -keysize 2048 -validity 10000 -alias minjun
   ```
2. Base64 변환 후 GitHub 저장소 **Settings → Secrets and variables → Actions**에 아래 4개 등록:
   - `KEYSTORE_BASE64` (변환된 문자열)
   - `KEYSTORE_PASSWORD`
   - `KEY_ALIAS` (`minjun`)
   - `KEY_PASSWORD`

---

## 📱 포켓몬 키즈폰(ZEM) 최초 설치 가이드

1. 키즈폰 브라우저에서 최신 APK 다운로드 URL로 접속해 `minjun-english-quest.apk`를 내려받아 설치합니다.
2. 설치 시 **"출처를 알 수 없는 앱 설치 허용"** 팝업이 뜨면 허용해 주세요.
3. 부모님 스마트폰 **ZEM 앱**에서 `민준이의 영어모험`을 **자유 앱(사용 시간 제한 예외)**으로 추가하면 방학 중 언제든 막힘없이 학습할 수 있습니다.
4. 아침 9시 알람이 정확히 울리도록 기기 설정 → 애플리케이션 → `민준이의 영어모험` → 배터리에서 **제한 없음**을 권장합니다.
