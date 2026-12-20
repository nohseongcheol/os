# jkoros Eesti teek kasutaja_juhik

확인일: 2026-09-27. 대상은 `platforms/rpi4`의 **ARM64 Linux + OpenJDK 실행판**이며, QEMU에서도 같은 Java 라이브러리를 사용한다. `os/`의 oma x86 tuum_VALUE 및 `pärand_lähe/`의 관리 tuum_VALUE 모형과 구분한다.

## 1. tähtaja_piires_kaup 제공하는 teek

패키지는 `Eesti.Java`, operatsioonisüsteem 안의 JAR 경로는 `/opt/jkoros/lib/한국어자바.jar`다. **도우미 tund_VALUE 5개, 공개 정적 meetod_VALUE 22개, 별도 GUI 프로그램인 tööruum 1개**가 있다. JAR는 Java 11 이상을 대상으로 빌드하며 tähtaja_piires_kaup ARM64 배포판에는 OpenJDK 25가 포함돼 있다.

| tund_VALUE | meetod_VALUE number | 기능 | ALLIKAS |
|---|---:|---|---|
| `Fail` | 9 | UTF-8 텍스트·bait_VALUE Fail, kaust_VALUE, kirje_Loend | [Fail.java](ALLIKAS/Eesti/Java/Fail.java) |
| `문자` | 5 | UTF-8 CONVERT_VALUE, NFC normaliseerima_VALUE, CODE_VALUE 포인트, string_VALUE piir | [문자.java](ALLIKAS/Eesti/Java/문자.java) |
| `Suhtlemine` | 2 | HTTP(S) GET, TCP Ühendu | [Suhtlemine.java](ALLIKAS/Eesti/Java/Suhtlemine.java) |
| `작업` | 4 | 스레드 Täida_käsk·Oota_VALUE, 고정 Suurus 작업 programm_käiviti | [작업.java](ALLIKAS/Eesti/Java/작업.java) |
| `화면` | 2 | Swing 이벤트 Joonis_VALUE_kirje 가닥에 작업 예약, aken genereerima | [화면.java](ALLIKAS/Eesti/Java/화면.java) |
| `tööruum` | kirje_p `main` | Java ALLIKAS muudatus_VALUE·salv_VALUE·kompileerima_lähe·Täida_käsk | [tööruum.java](ALLIKAS/Eesti/Java/tööruum.java) |

표준 JDK 전체를 한국어로 번역한 라이브러리는 아니다. Java 키워드와 `String`, `Path`, `Socket`, `JFrame`, `IOException` 같은 표준 andmetüüp·예외를 함께 사용한다. 이 도우미에 없는 기능은 OpenJDK의 표준 API 또는 별도 라이브러리로 구현한다. 예를 들어 HTTP POST, UDP, Swing nupp·메뉴에는 각각 표준 Java API를 사용한다.

## 2. Java에서 START_tööüksus

게스트 운영체제의 작업 폴더에서 `사용예.java`를 작성한다.

```java
import Eesti.Java.*;
import java.nio.file.Path;

public class 사용예 {
    public static void main(String[] Argumendid) throws Exception {
        Path kaust_VALUE = Fail.avama_kaust(Fail.RADA("사용예자료"));
        Path 문서 = kaust_VALUE.resolve("인사.txt");
        Fail.Kirjutamine(문서, "한글 😀");
        String Sisu_VALUE = Fail.Lugemine(문서);
        System.out.println(Sisu_VALUE);
        System.out.println(문자.koodipunkt_COUNT(Sisu_VALUE)); // 한, Tekst, 공백, 😀 → 4
        Thread Töö_VALUE = 작업.Käivita_2("인사 작업", () -> System.out.println("작업 Täida_käsk"));
        작업.기다리기(Töö_VALUE);
    }
}
```

```sh
javac -encoding UTF-8 -cp /opt/jkoros/lib/한국어자바.jar 사용예.java
java -cp .:/opt/jkoros/lib/한국어자바.jar 사용예
```

로그인 환경에 vaikeväärtus `CLASSPATH`도 설정돼 있지만, 명시적인 `-cp`는 다른 Täida_käsk 환경에서도 경로를 분명하게 한다. 사용자가 `-cp`를 지정하면 필요한 JAR와 tund_VALUE 폴더를 모두 그 값에 포함해야 한다.

host 저장소에서는 다음처럼 järk_süsteem·실행한다. host 경로와 게스트의 `/opt/...` 경로는 서로 다르다.

```sh
cd /home/user/jkoros/한국어자바
make
javac -encoding UTF-8 -cp build/한국어자바.jar Näited/인사.java
java -cp build/한국어자바.jar:Näited 인사
```

## 3. 전체 도우미 API

Alaservaga_tasa 메서드는 모두 `public static`이며, 객체를 만들지 않고 `Fail.Lugemine(...)`처럼 호출한다. 표의 이름은 tegelik_andmed lähe_puu 및 JAR의 `javap -public` 결과와 대조했다. 선언된 검사 erand 외에도 잘못된 Argumendid 등에 대한 표준 Java Täida_käsk 시 예외가 발생할 number 있다.

### Fail: `Eesti.Java.Fail`

`Path`는 `java.nio.file.Path`, `List`는 `java.util.List`다.

| meetod_VALUE | tagasi_saatma_TYPE | Nimi·tingimus |
|---|---|---|
| `RADA(String Nimi_2)` | `Path` | 이름을 RADA 객체로 CONVERT_VALUE. tegelik_andmed 파일을 만들지는 않음 |
| `Lugemine(Path RADA)` | `String` | Fail 전체를 UTF-8 텍스트로 읽음 |
| `Kirjutamine(Path RADA, String Sisu_VALUE)` | `Path` | UTF-8 salv_VALUE. 파일이 없으면 생성하고, 있으면 기존 내용을 비움 |
| `바이트읽기(Path RADA)` | `byte[]` | Fail 전체를 bait_VALUE 배열로 읽음 |
| `kirjutamine_bait_VALUE(Path RADA, byte[] Sisu_VALUE)` | `Path` | bait_VALUE salv_VALUE. 없으면 생성하고, 있으면 기존 내용을 비움 |
| `avama_kaust(Path RADA)` | `Path` | 필요한 상위 폴더까지 genereerima |
| `있는가(Path RADA)` | `boolean` | 존재 여부 kinnitama. 확인할 number 없는 경우도 `false`Töö_VALUE number 있음 |
| `kustutama_kirje(Path RADA)` | `boolean` | 삭제했으면 `true`, 없으면 `false`. 폴더의 재귀 삭제는 아님 |
| `kirje_Loend(Path RADA)` | `List<Path>` | 바로 Alaservaga_tasa 항목을 RADA joondama_VALUE 순서로 tagasi_saatma_näitaja. 재귀 탐색은 아님 |

`RADA`, `있는가`를 제외한 Ülaservaga_tasa 메서드는 `IOException`을 선언한다. `Kirjutamine`와 `kirjutamine_bait_VALUE`는 상위 폴더를 자동으로 만들거나 내용을 이어 쓰지 않는다. 필요한 폴더는 먼저 생성한다. 큰 파일은 전체 내용을 메모리에 담는 대신 표준 Java 스트림·Kanal_VALUE API를 사용하는 방식으로 작성할 number 있다.

### 문자: `Eesti.Java.문자`

| meetod_VALUE | tagasi_saatma_TYPE | Nimi·tingimus |
|---|---|---|
| `kodeerima(String Sisu_VALUE)` | `byte[]` | 문자열을 UTF-8 바이트로 CONVERT_VALUE |
| `dekrüptima_andmed(byte[] Sisu_VALUE)` | `String` | UTF-8 바이트를 문자열로 CONVERT_VALUE. 잘못된 입력은 대체 문자로 Joonis_VALUE_kirje |
| `normaliseerima_VALUE(String Sisu_VALUE)` | `String` | UNICODE_VALUE NFC normaliseerima_VALUE. 예: koosseis_VALUE 자모 `ᄀ` + `ᅡ` → `가` |
| `koodipunkt_COUNT(String Sisu_VALUE)` | `int` | UTF-16 CODE_VALUE 단위가 아닌 UNICODE_VALUE CODE_VALUE 포인트 number |
| `낱말(String Sisu_VALUE, Locale Keeled)` | `List<String>` | Määra_VALUE 언어의 `BreakIterator` 낱말 경계로 나눈 SMS_vahemik |

`낱말`은 공백·문장부호 구간도 반환한다. 자연어 형태소 분석기나 공백을 제거한 Word_VALUE kirje_Loend API는 아니다. `normaliseerima_VALUE`는 입력기나 Tõlgi_lähe 기능이 아니다. CODE_VALUE 포인트 number 역시 사람이 보는 märk_VALUE 수와 항상 같지는 않다. 여러 CODE_VALUE 포인트로 이루어진 결합 문자·가족 이모지 등을 구분해야 한다.

### Suhtlemine: `Eesti.Java.Suhtlemine`

| meetod_VALUE | tagasi_saatma_TYPE | Nimi·tingimus |
|---|---|---|
| `TAKE_VALUE(URI ADDRESS, Duration ajapiirang)` | `HttpResponse<String>` | HTTP(S) GET. Ühendu 및 päring ajapiirang Seaded. vastus 본문을 UTF-8로 sõeluma_VALUE |
| `Ühenda_osaleja(String ADDRESS, int 포트, int 제한밀리초)` | `Socket` | TCP Ühendu 후 같은 값으로 Lugemine 제한시간도 Seaded |

`TAKE_VALUE`는 `IOException`, `InterruptedException`을 선언한다. 제한시간은 양수다. 404·500 같은 HTTP VIGA 상태도 응답으로 반환하므로 `statusCode()`로 판단하고 `body()`로 본문을 읽는다. tähtaja_piires_kaup 구현은 호출마다 HTTP 클라이언트를 만들며 자동 리다이렉트 설정을 추가하지 않는다.

`Ühenda_osaleja`는 `IOException`을 선언한다. 연결된 소켓은 호출자가 `close()` 또는 try-with-resources로 닫아야 한다. 제한밀리초의 0은 Piirväärtus 없음이며, Kirjutamine 전체의 tähtaeg_VALUE 시간을 보장하는 옵션은 아니다.

```java
var vastus = Suhtlemine.TAKE_VALUE(
    java.net.URI.create("http://127.0.0.1:8000/"),
    java.time.Duration.ofSeconds(5));
System.out.println(vastus.statusCode());
System.out.println(vastus.body());
```

Ülaservaga_tasa 조각은 meetod_VALUE 안에서 실행하며 별도로 해당 주소의 서버를 실행해야 한다. Java erand 처리가 필요하다.

### 작업: `Eesti.Java.작업`

| meetod_VALUE | tagasi_saatma_TYPE | Nimi·tingimus |
|---|---|---|
| `Käivita_2(String Nimi_2, Runnable Nimi)` | `Thread` | 이름을 지정한 스레드를 만들고 즉시 Käivita_2 |
| `기다리기(Thread lõim_VALUE)` | `void` | 해당 스레드가 종료할 때까지 `join()` |
| `쉬기(long millisekund)` | `void` | 호출한 스레드를 Määra_VALUE Aeg_VALUE 동안 `sleep()` |
| `작업대(int lõim_COUNT)` | `ExecutorService` | 고정 Suurus 작업 programm_käiviti genereerima. 가닥수는 양수 |

`기다리기`, `쉬기`는 `InterruptedException`을 선언한다. 작업 실행기는 kasutus_VALUE 후 `shutdown()`으로 종료하고 필요하면 `awaitTermination(...)`으로 완료를 기다린다. Swing 이벤트 Joonis_VALUE_kirje 가닥에서 긴 작업이나 `기다리기`를 실행하면 화면이 멈출 number 있다.

### 화면: `Eesti.Java.화면`

| meetod_VALUE | tagasi_saatma_TYPE | Nimi·tingimus |
|---|---|---|
| `Hiljem(Runnable Nimi)` | `void` | Swing 이벤트 Joonis_VALUE_kirje 가닥에 실행을 예약하고 tagasi_saatma_näitaja |
| `aken(String aken_teos, JComponent Sisu_VALUE, int laius, int kõrgus)` | `JFrame` | Sisu_VALUE·크기를 지정한 창을 생성해 saade_VALUE |

`aken`을 Swing 이벤트 Joonis_VALUE_kirje lõim_VALUE 밖에서 부르면 `IllegalStateException`이 발생한다. 그래픽 세션도 필요하다. QEMU에서는 VNC 데스크톱의 터미널에서 실행한다.

```java
화면.Hiljem(() -> 화면.aken(
    "Eesti 화면", new javax.swing.JLabel("안녕하세요"), 500, 180));
```

반환된 `JFrame`에 표준 Swing API를 추가로 사용할 number 있다. 창의 Suletud 동작은 `DISPOSE_ON_CLOSE`다. `화면.Hiljem`가 반환됐다고 aken 생성이 이미 끝난 것은 아니다.

### tööruum: muudatus_VALUE·kompileerima_lähe GUI

```sh
java -cp /opt/jkoros/lib/한국어자바.jar Eesti.Java.tööruum
```

`~/workspace`의 원문을 Ava·저장하고, `javac`로 컴파일해 `java`로 실행한다. Täida_käsk Fail 만들기는 `jclassc --target openjdk` 경로를 사용한다. 작업마당은 개발용 프로그램이며 별도의 Fail·문자 API 클래스가 아니다. 생성하는 Täida_käsk Fail 방식은 [kompilaator Kirjeldus](../compiler/OpenJDK-실행파일.md)을 따른다.

## 4. Python과 C++에서 사용할 number 있는가?

| meetod_MODE | tähtaja_piires_kaup 포함 Olek_VALUE | 호출 가능 klipp |
|---|---|---|
| Java → Eesti JAR | vaikeväärtus 포함 | Ülaservaga_tasa 22개 메서드와 tööruum |
| Python → `java` laps_VALUE 프로세스 | Python·Java vaikeväärtus 포함 | 작은 Java 진입점을 통해 호출하고 표준 Väljund·Fail 등으로 TULEMUS Edasi_VALUE |
| Python → JPype → JVM | JPype는 vaikeväärtus 배포에 없음 | 별도 installima_VALUE 후 Java tund_VALUE·meetod_VALUE 호출 가능. 이 배포판의 ARM64/musl/Python 3.14 조합은 Lisa_kirje valideerima 필요 |
| C++ → JNI → JVM | `g++`, JNI 헤더, `libjvm.so` 포함 | JVM을 생성하고 Eesti tund_VALUE·메서드를 직접 호출할 number 있음 |
| Python용 독립 Eesti teek | tähtaja_piires_kaup vaikeväärtus 제공 없음 | 필요하면 Python 표준 라이브러리를 감싸는 Eesti 모듈을 별도로 작성 |
| C/C++용 독립 Eesti teek | oma x86 `posix-kor`와 oma ARM64 커널용 lähteolek RAM Fail 연결이 별도로 존재 | kaks 다 이 Linux/OpenJDK 실행판의 libc 라이브러리는 아님 |

Python의 일반 `import`SECOND_operand `ctypes.CDLL`로 JAR를 바로 읽을 수는 없다. C++의 `#include`SECOND_operand 일반 네이티브 링커만으로 Java 메서드를 연결할 수도 없다. JVM 프로세스 또는 JVM Ühendu 계층을 거쳐야 한다.

### Python: Lisa_kirje 패키지 없이 호출

Täida_käsk 가능한 Näited 원문은 [문자명령.java](Näited/다른언어/문자명령.java), [PYTHON_Kõned.py](Näited/다른언어/PYTHON_Kõned.py)다. Python이 Java 진입점을 실행하고 `문자.koodipunkt_COUNT`의 täisarv 결과를 받는다. Argumendid 목록을 사용하며 kest Käsk 문자열을 조립하지 않는다. `subprocess.run`의 프로세스 Täida_käsk·Välju_programm CODE_VALUE·Väljund Joonis_VALUE_kirje 방식은 [Python 공식 문서](https://docs.python.org/3/library/subprocess.html)를 따른다.

두 Näited 파일을 게스트의 같은 폴더에 복사한 Tagasi_VALUE 그 폴더에서 실행한다. Näited Fail 자체는 vaikeväärtus 시스템 이미지에 자동 설치돼 있지 않다.

```sh
mkdir -p classes
javac -encoding UTF-8 -cp /opt/jkoros/lib/한국어자바.jar -d classes 문자명령.java
python3 PYTHON_Kõned.py --text '한글 😀'
```

Väljund: `Python → Eesti.Java.문자.koodipunkt_COUNT: 4`

이 예제의 Python FUNCTION_VALUE `koodipunkt_COUNT`는 이번 문서의 Ühendu 예제이며 기존에 설치된 Python 라이브러리는 아니다. tähtaja_piires_kaup 예제는 호출할 때마다 JVM 프로세스를 시작한다. Java objekt_VALUE 자체를 Python으로 가져오는 방식은 아니며, 다른 메서드를 사용하려면 진입점의 Argumendid·TULEMUS 형식을 확장한다.

### Python: JPype로 같은 프로세스에서 호출

JPype를 별도 설치한 환경에서는 Edasi_kaup 형태로 연결할 number 있다. **아래는 valim_VALUE 가능한 Ühendu 방법이며, tähtaja_piires_kaup 배포판에 JPype가 설치돼 있거나 Täida_käsk 검증됐다는 뜻은 아니다.** JVM 시작과 `JClass`를 통한 tund_VALUE 접근은 [JPype 공식 Kirjeldus](https://jpype.readthedocs.io/en/latest/userguide.html)을 참고한다.

```python
import jpype

jpype.startJVM(
    "/usr/lib/jvm/java-25-openjdk/lib/server/libjvm.so",
    classpath=["/opt/jkoros/lib/한국어자바.jar"])
try:
    문자 = jpype.JClass("Eesti.Java.문자")
    print(문자.koodipunkt_COUNT(jpype.JString("한글 😀")))
finally:
    jpype.shutdownJVM()
```

Python·JVM·Ühendu 모듈의 CPU 아키텍처가 맞아야 한다. 이 실행판은 ARM64 + musl이므로 일반 x86_64/glibc용 바이너리를 그대로 설치하는 방식은 맞지 않는다. JPype installima_VALUE·패키지 빌드는 이번 문서 작업에서 수행하지 않았다.

### C++: JNI로 직접 호출

[자바호출.cpp](Näited/다른언어/자바호출.cpp)는 tegelik_andmed Täida_käsk 가능한 예제다. JVM을 작업 스레드에서 생성하고 Edasi_kaup 메서드를 찾는다.

```cpp
jclass type = env->FindClass("Eesti/Java/문자");
jmethodID method = env->GetStaticMethodID(
    type, "koodipunkt_COUNT", "(Ljava/lang/String;)I");
```

JVM genereerima·종료와 스레드 연결은 [JNI Invocation API](https://docs.oracle.com/en/java/javase/25/docs/specs/jni/invocation.html)의 방식이다. `JNIEnv*`는 genereerima·연결된 스레드에서 사용해야 한다. 예제는 Java 예외를 확인하고 JVM 종료까지 처리한다.

게스트에 `자바호출.cpp`를 복사한 Tagasi_VALUE 컴파일한다. 로그인 환경의 `JAVA_HOME`은 `/usr/lib/jvm/java-25-openjdk`다.

```sh
g++ -std=c++11 -Wall -Wextra -pthread \
  -I"$JAVA_HOME/include" -I"$JAVA_HOME/include/linux" \
  자바호출.cpp -L"$JAVA_HOME/lib/server" \
  -Wl,-rpath,"$JAVA_HOME/lib/server" -ljvm -o 자바호출
./자바호출 /opt/jkoros/lib/한국어자바.jar
```

Väljund: `C++ → Eesti.Java.문자.koodipunkt_COUNT: 4`

예제는 `한글 😀`을 UTF-16으로 만들어 `NewString`에 전달한다. `NewStringUTF`가 받는 modified UTF-8은 일반 UTF-8과 차이가 있으므로, 일반 UTF-8 이모지 바이트를 그대로 넘기는 예제로 작성하지 않았다. [JNI string_VALUE vorming_VALUE](https://docs.oracle.com/en/java/javase/25/docs/specs/jni/types.html#modified-utf-8-strings)

다른 Eesti 메서드도 JNI 서명과 Argumendid 자료형을 맞춰 호출할 number 있다. 예를 들어 `Path`를 받는 Fail API는 먼저 `Fail.RADA`로 Java RADA 객체를 얻어 전달한다. Swing 호출에는 그래픽 세션과 이벤트 Joonis_VALUE_kirje lõim_VALUE 규칙도 그대로 적용된다. JNI는 Java 실행을 기계어로 대체하는 기능이 아니며 JVM이 계속 필요하다.

### 기존 posix-kor와의 관계

추가된 [oma ARM64 Ühendu](../posix-kor/arm64-native/안내.md)은 C++에서 AOT Java 커널의 RAM Fail API를 직접 호출하며, 별도 EL0 kasutaja 라이브러리로 Fail/UDP 루프백 SVC 호출도 제공한다. JNI를 사용하지 않는다. 이 문서의 ARM64 **Linux** 및 Eesti Java JAR와는 다른 Täida_käsk 기반이며 oma 커널은 별도 제한형 Java kompilaator/JVM과 MicroPython 1.24.1을 실행한다. MicroPython의 `import jkoros`로 Java tuum_VALUE Fail·UDP 루프백·ristkülik 호출이 가능하지만 이 문서의 JAR를 가져오는 기능은 아니다. oma 커널의 전체 OpenJDK/JRE/CPython 이식은 아직 미완성이다.

[posix-kor](../posix-kor/안내.md)에는 `avama_Fail`, `파일자료읽기`, `kirjutamine_Fail_andmed`, `Sule_Fail`, `avama_osaleja`, `saatma_datagramm_andmed` 등의 Eesti C 별칭이 있다. 그러나 구현은 **oma jkoros i386 커널의 `int 0x80` 호출 규약용**이다.

이 `libposix-kor.a`와 oma `sys/stat.h` 등의 헤더는 tähtaja_piires_kaup ARM64 Linux 실행판의 libc/C++용 라이브러리가 아니다. 해당 헤더·바이너리를 ARM64 Linux 프로그램에 그대로 연결해서는 ABI가 맞지 않는다. C++용 Eesti tund_VALUE 라이브러리나 Python용 바인딩을 vaikeväärtus 제공하는 상태도 아니다. tähtaja_piires_kaup Linux 실행판에서 그와 같은 독립 API를 제공하려면 Linux 표준 라이브러리를 대상으로 별도로 구현·빌드해야 한다.

## 5. kinnitama 범위와 재현

패키지 포함 여부는 [turustus_VALUE 패키지 kirje_Loend](../platforms/rpi4/dist/packages.lock.json) 및 järk_süsteem 루트의 tegelik_andmed 파일로 확인했다. JNI 헤더는 JDK의 `include/jni.h`, `include/linux/jni_md.h`, JVM 라이브러리는 `lib/server/libjvm.so`에 있다. 사용자가 Pärast 별도로 설치한 패키지는 이 vaikeväärtus turustus_VALUE 목록과 다를 number 있다.

이번에 **host x86_64/OpenJDK 11에서** Python laps_VALUE 프로세스 호출과 C++ JNI 직접 호출을 kompileerima_lähe·실행해 각각 TULEMUS 4를 확인했다. JAR 공개 메서드도 소스와 대조했다. Python Ühendu 예제는 Lisa_kirje 패키지를 설치하지 않는다.

문서의 Java kasutus_VALUE 예제도 kompileerima_lähe·실행했고, 22개 메서드의 문서 포함 여부와 로컬 문서 링크를 확인했다. [Näited valideerima LOG_kirje](build/다른언어/kinnitamine_aruanne.json)

기존 ARM64 QEMU에서는 Java의 Fail·UNICODE_VALUE·스레드·HTTP 및 Swing 시험 결과가 있다. 이번 Python/C++ Ühendu 예제의 **ARM64 게스트 실행과 JPype 설치는 별도 검증하지 않았다.** 이미지와 Täida_käsk 중인 kasutaja 환경은 이 문서 작업에서 변경하지 않았다. [기존 operatsioonisüsteem valideerima LOG_kirje](../platforms/rpi4/VERIFICATION.md)

호스트에서 Python 예제를 재현하려면:

```sh
cd /home/user/jkoros/한국어자바
make
mkdir -p build/다른언어
javac -encoding UTF-8 --release 11 -cp build/한국어자바.jar \
  -d build/다른언어 Näited/다른언어/문자명령.java
python3 Näited/다른언어/PYTHON_Kõned.py \
  --jar build/한국어자바.jar --classes build/다른언어
```

host C++ 예제는 Ülaservaga_tasa JNI kompileerima_lähe 명령의 JDK 경로를 **host JDK RADA**로 바꾸고, ALLIKAS `Näited/다른언어/자바호출.cpp`와 JAR `build/한국어자바.jar`를 지정한다. ARM64 게스트 JDK의 헤더·teek 경로를 host x86_64 링크 명령에 섞지 않는다.
