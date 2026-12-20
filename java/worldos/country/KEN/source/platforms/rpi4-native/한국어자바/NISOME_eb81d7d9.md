# 한국어 Java 통신·I_T·vighairi API

패키지는 `한국어.자체`다. mwenyeji `javac --release 8`로 컴파일한 class를
자체 ARM64 커널의 JVM에서 실행한다. 통신·faili·vighairi API는 OpenJDK와 대조한다. 아래의 직접 구현한 화면·작업 mtungo_thamani API는 자체 JVM 전용이다.
기존 표준 Java maktaba 전체의 한국어 번역판은 아니다.

```java
import 한국어.자체.*;

public class Mtandao {
    public static void main(String[] 인수) throws I_T_vighairi {
        muunganisho UNGANISHA = muunganisho.unda("10.0.2.2", 9000);
        try {
            UNGANISHA.대기시간(700);
            UNGANISHA.출력().andika(문자.부호화("안녕하세요\n"));
            입력흐름 입력 = UNGANISHA.입력();
            출력.수쓰기(입력.읽기());
        } catch (대기시간초과예외 kosa) {
            출력.andika_laini(kosa.Maelezo());
        } finally {
            UNGANISHA.funga();
        }
    }
}
```

`Socket`, `getOutputStream`, `write`, `getInputStream`, `read`, `close`를
mtumiaji 예제에서 직접 호출할 필요가 없다. `try/catch/throws` 등 Java 문법은 유지한다. `String`은 예약어가 아니라 javac가 tungo_thamani 리터럴에 사용하는 표준 클래스다. 자체 실행기는 `public static void endesha()`도 진입점으로 받는다.

## 통신과 Stream_thamani

| tabaka_thamani_55654bf1 | 한국어 호출 |
|---|---|
| muunganisho | `unda(anwani, namba_ya_kituo)`, `입력()`, `출력()`, `대기시간(millisekunde)`, `namba_ya_kituo()`, `jirani_namba_ya_kituo()`, `연결됨()`, `닫힘()`, `funga()` |
| 수신창구 | `unda(namba_ya_kituo)`, `받기()`, `namba_ya_kituo()`, `대기시간(millisekunde)`, `닫힘()`, `funga()` |
| 입력흐름 | `읽기()`, `읽기(byte[])`, `읽기(byte[], endesha, urefu_thamani)`, `funga()` |
| 출력흐름 | `andika(int)`, `andika(byte[])`, `andika(byte[], endesha, urefu_thamani)`, `내보내기()`, `funga()` |
| 전문통로 | `unda(namba_ya_kituo)`, `tuma(anwani, namba_ya_kituo, SMS)`, `받기()`, `대기시간(millisekunde)`, `namba_ya_kituo()`, `닫힘()`, `funga()` |
| 연결통신 | `unda(...)`, `수신열기(...)`는 위 한국어 객체를 반환 |
| 검사 | `참인지(sharti, sababu)` |

TCP 입력은 한 번에 요청한 모든 바이트가 도착한다고 가정하지 않는다.
`읽기()`의 faili 끝은 -1, ARRAY_thamani 읽기의 반환값은 halisi_data 읽은 길이다.
네트워크 흐름을 닫으면 연결도 닫힌다. namba_ya_kituo 0은 빈 번호를 자동 배정한다.
UDP 전문은 현재 자체 커널에서 512바이트까지 받으며, 주소는 dijiti_thamani IPv4를 사용한다.
`localhost` 루프백 외의 Jina 풀이(DNS)는 자체 커널에 아직 없다.

기존 `연결통신.UNGANISHA/듣기/받기`, `통신.unda/tuma/받기`는 표준 Java 객체를
사용하던 코드와의 연결용이다. 새 코드는 `muunganisho`, `수신창구`, `전문통로`를 쓴다.

## 한국어 vighairi

모든 아래 클래스는 hali_ya_chaguo_msingi 생성자, `새예외("Maelezo")` 형태의 tungo_thamani 생성자와
`Maelezo()`을 제공한다. halisi_data 생성 문법은 `new 대기시간초과예외("subiri_hali 끝")`이다.

| 한국어 vighairi | 상위 tabaka_thamani_55654bf1 / 용도 |
|---|---|
| vighairi | `java.lang.Exception`, 직접 던지는 일반 검사 vighairi |
| 실행예외 | `java.lang.RuntimeException` |
| I_T_vighairi | `java.io.IOException`, 한국어 faili·통신 API의 검사 vighairi |
| 대기시간초과예외 | `I_T_vighairi`, 통신 대기시간 초과 |
| 주소확인예외 | `I_T_vighairi`, anwani thibitisha kushindwa_thamani |
| 파일없음예외 | `I_T_vighairi`, faili unda kushindwa_thamani |
| 통신예외 | `I_T_vighairi`, 표준 SocketException 변환 |
| batili_hoja_vighairi | `java.lang.IllegalArgumentException` |
| 숫자형식예외 | `batili_hoja_vighairi` |
| 범위예외 | `java.lang.IndexOutOfBoundsException` |
| 배열범위예외 / 문자열범위예외 | `범위예외` |
| batili_Marejeleo_vighairi | `java.lang.NullPointerException` |
| 산술예외 | `java.lang.ArithmeticException` |
| hali_vighairi | `java.lang.IllegalStateException` |
| aina_cheza_vighairi | `java.lang.ClassCastException` |
| 음수배열크기예외 | `java.lang.NegativeArraySizeException` |
| ARRAY_Store_kushindwa | `java.lang.ArrayStoreException` |
| mtungo_hali_vighairi | `java.lang.IllegalThreadStateException` |
| 대기중단예외 | `java.lang.InterruptedException`, `작업.기다리기`의 subiri_thamani 중단 |

`vighairi`와 `실행예외`는 모든 한국어 예외의 공통 부모가 아니다. 위 상속 관계를
사용하며, faili·통신 전체를 잡으려면 `catch (I_T_vighairi kosa)`를 쓴다.
한국어 API가 표준 I_T 오류를 한국어 예외로 변환한다.
기존 한국어 통신 호출에서 `SocketTimeoutException`을 잡던 코드는
`대기시간초과예외`를 잡도록 옮긴다. 표준 `java.net`을 직접 사용하는 코드의
vighairi 유형은 기존 Java 규약을 따른다.
일반 Java 연산이 자동으로 던지는 표준 예외까지 이름을 바꾸지는 않는다.
예를 들어 `1 / 0`의 ArithmeticException과 직접 만든 산술예외는 서로 다른 형식이다.
현재 자체 JVM에 이 20종을 추가했다. 임의의 mtumiaji Throwable 하위 tabaka_thamani_55654bf1 전체를
지원하도록 확장했다는 뜻은 아니다.

## jenga_chanzo·tekeleza_amri

```sh
cd /home/user/jkoros/platforms/rpi4-native
make jenga_mfumo
javac --release 8 -encoding UTF-8 -cp dist/jkoros-native-korean.jar \
  -d build/한국어사용 Majaribio/Java/한국어통신시험.java
python3 Zana/tekeleza_faili.py build/한국어사용/한국어통신시험.class
make test-jvm
```

내장 라이브러리는 mtumiaji JVM ELF 안에 탑재된다. `.jar`는 mwenyeji javac의
tabaka_thamani_55654bf1 경로로 사용한다. chanzo_mti 묶음은 `dist/jkoros-native-korean-sources.zip`이다.
게스트의 제한형 `javac`는 한국어 예외의 `throws` 선언과 그 import를 인식한다.
자체 JVM의 Thread.interrupt 동작을 새로 구현한 것은 아니다.
try/catch·kipengee_thamani·소켓 mifano 전체의 chanzo_mti 컴파일은 mwenyeji javac를 사용한다.
`/example/java/파일예제.java`는 게스트 javac로도 컴파일할 수 있다.

halisi_data TCP/UDP 예제는 [네트워크예제.java](../../../example/java/네트워크예제.java),
tekeleza_amri 절차는 [example NISOME_eb81d7d9](../../../example/README.md),
chanzo_mti 명명 원칙은 [명명 NISOME_eb81d7d9](../명명/NISOME_eb81d7d9.md)에 있다.

## Swing dirisha mifano

`/example/java/창예제.java`와 컴파일된 `.class`가 부팅 시 준비된다.
`cd /example/java` Mbele `java 창예제`로 연다. Jina 입력, 인사하기 버튼,
인사말과 bofya_thamani 횟수 onyesha_upya, X 닫기를 지원한다.

| 기능 | 한국어 직접 API |
|---|---|
| Runnable / run | `실행할일.tekeleza_kazi()` |
| ActionListener / actionPerformed | `동작받이.동작받기(동작알림 알림)` |
| ActionEvent | `동작알림.amri_SMS()`, `tukio_chanzo()`, `kielezo()` |
| JFrame | `dirisha(dirisha_Kichwa, 폭, Urefu)`, `jumlisha_elementi(화면구성요소)`, `onyesha_dirisha()`, `funga()`, `보이는가()` |
| JButton | `kitufe(SMS, 가로, 세로, 폭, Urefu, 받이)`, `동작맡기기(받이)` |
| JLabel / JTextField | `lebo(...)`, `SMS_uga(...)` |
| 공통 화면 elementi_thamani | `화면구성요소.글읽기()`, `andika_SMS(SMS)`, `자리정하기(가로, 세로, 폭, Urefu)` |
| SwingUtilities.invokeLater | `tukio_foleni.나중에실행(실행할일)`, `사건처리중인가()` |
| Thread | `작업가닥(실행할일)`, `Anza_kazi()`, `기다리기()`, `살아있는가()`, `ahirisha_kazi()` |
| 명령행 | `endesha()`, `실행인수.개수()`, `실행인수.SMS(순번)` |

위 클래스들은 `JButton`·`Thread` 등의 객체를 만들거나 보관하지 않는다.
자체 JVM의 `한국어화면호출`, `Mchakato_mtungo`가 한국어 tabaka_thamani_55654bf1·mbinu_thamani·서술자를
해석해 화면 요소와 tekeleza_amri 가닥을 직접 만든다. Kitendo 알림도 자체 객체이며
콜백으로 `tekeleza_kazi`와 `동작받기`를 직접 찾는다. 표준 Swing/Thread를
사용하는 기존 프로그램의 tekeleza_amri 경로는 별도로 남아 있다.

Java 소스의 `native` 선언은 자체 JVM에 구현한 계약이다. 생성자의 예외는
이 계약이 없는 mwenyeji JVM에서 무동작 객체가 생기지 않도록 하는 kataa_thamani 경로다.
자체 JVM은 생성자를 직접 처리한다. 일반 OpenJDK에서는 이 직접 구현 API를
실행할 수 없다. mwenyeji javac로 컴파일한 Nyuma_thamani 자체 JVM에서 실행한다.
`StringUtilities`라는 표준 Swing 클래스는 없으며, 화면 큐 기능은 `SwingUtilities`에 해당한다.

```java
import 한국어.자체.*;
public class 가닥예제 implements 실행할일 {
    public void tekeleza_kazi() { 출력.andika_laini("한국어 작업 tekeleza_amri"); }
    public static void endesha() throws 대기중단예외 {
        작업가닥 mtungo_thamani = 작업.endesha(new 가닥예제());
        작업.기다리기(mtungo_thamani);
    }
}
```

`example/java`의 다섯 소스는 예약어·리터럴 외 식별자를 한국어로 작성한다.
ARRAY_thamani 인수 대신 `실행인수`, 길이는 `문자.바이트수`를 사용한다.
표준 Java의 `main(String[])`도 Endelea 지원한다. wili 다 정의되어 있으면
자체 실행기는 인수 없는 `endesha()`을 우선한다.
기존 한국어 화면 래퍼의 표준 `Component`/`Runnable`/`ActionListener` 인수와
`작업.endesha(Runnable)`을 사용하던 코드는 새 한국어 계약으로 수정하고 재컴파일한다.
이는 전체 AWT/Swing·Thread API Auni_thamani 또는 모든 JDK 소스의 번역을 뜻하지 않는다.

바이트코드에도 tabaka_thamani_55654bf1·mbinu_thamani 이름과 서술자가 남는다.
한국어 Jina 자체는 합법이지만, 다른 클래스에서 그 이름을 참조하는 부분,
상속·mbinu_thamani 재정의, native UNGANISHA, 런처의 진입점도 함께 맞춰야 한다.
근거는 [JLS kitambulishi_thamani](https://docs.oracle.com/javase/specs/jls/se25/html/jls-3.html#jls-3.8)와
[JVMS mbinu_thamani Marejeleo](https://docs.oracle.com/javase/specs/jvms/se25/html/jvms-4.html#jvms-4.4.2)다.
