# jkoros Svenska bibliotek användare_guide

확인일: 2026-09-27. 대상은 `platforms/rpi4`의 **ARM64 Linux + OpenJDK 실행판**이며, QEMU에서도 같은 Java 라이브러리를 사용한다. `os/`의 eget x86 kärna_värde 및 `äldre_källa/`의 관리 kärna_värde 모형과 구분한다.

## 1. aktuellt_objekt 제공하는 bibliotek

패키지는 `Svenska.Java`, operativsystem 안의 JAR 경로는 `/opt/jkoros/lib/한국어자바.jar`다. **hjälpkomponent_värde Kurs_värde 5개, 공개 statisk_värde metod_värde 22개, 별도 GUI 프로그램인 arbetsyta 1개**가 있다. JAR는 Java 11 이상을 대상으로 빌드하며 aktuellt_objekt ARM64 배포판에는 OpenJDK 25가 포함돼 있다.

| Kurs_värde | metod_värde nummer | 기능 | källfil |
|---|---:|---|---|
| `filnamn` | 9 | UTF-8 텍스트·byte_värde filnamn, Katalog_värde, post_ange | [filnamn.java](källfil/Svenska/Java/filnamn.java) |
| `문자` | 5 | UTF-8 KONVERTERA_värde, NFC normalisera_värde, KOD_värde 포인트, sträng_värde gräns_värde | [문자.java](källfil/Svenska/Java/문자.java) |
| `kommunikation` | 2 | HTTP(S) GET, TCP Anslut | [kommunikation.java](källfil/Svenska/Java/kommunikation.java) |
| `작업` | 4 | 스레드 köra_kommando·vänta_värde, 고정 Storlek 작업 app_Startbild | [작업.java](källfil/Svenska/Java/작업.java) |
| `skärmbild` | 2 | Swing 이벤트 Process_värde_post 가닥에 작업 예약, Fönster generera | [skärmbild.java](källfil/Svenska/Java/skärmbild.java) |
| `arbetsyta` | startpunkt `main` | Java källfil ändring_värde·Store_värde·kompilera_källa·köra_kommando | [arbetsyta.java](källfil/Svenska/Java/arbetsyta.java) |

표준 JDK 전체를 한국어로 번역한 라이브러리는 아니다. Java 키워드와 `String`, `Path`, `Socket`, `JFrame`, `IOException` 같은 표준 datatyp·예외를 함께 사용한다. 이 도우미에 없는 기능은 OpenJDK의 표준 API 또는 별도 라이브러리로 구현한다. 예를 들어 HTTP POST, UDP, Swing knapp·메뉴에는 각각 표준 Java API를 사용한다.

## 2. Java에서 START_uppgift

게스트 운영체제의 작업 폴더에서 `사용예.java`를 작성한다.

```java
import Svenska.Java.*;
import java.nio.file.Path;

public class 사용예 {
    public static void main(String[] argument) throws Exception {
        Path Katalog_värde = filnamn.Skapa_Katalog(filnamn.sökväg_2("사용예자료"));
        Path Dokumentation = Katalog_värde.resolve("인사.txt");
        filnamn.Skriv(Dokumentation, "한글 😀");
        String Innehåll_värde = filnamn.Läs(Dokumentation);
        System.out.println(Innehåll_värde);
        System.out.println(문자.kodpunkt_ANTAL(Innehåll_värde)); // 한, text, 공백, 😀 → 4
        Thread Arbete_värde = 작업.Kör("인사 작업", () -> System.out.println("작업 köra_kommando"));
        작업.기다리기(Arbete_värde);
    }
}
```

```sh
javac -encoding UTF-8 -cp /opt/jkoros/lib/한국어자바.jar 사용예.java
java -cp .:/opt/jkoros/lib/한국어자바.jar 사용예
```

로그인 환경에 standardvärde `CLASSPATH`도 설정돼 있지만, 명시적인 `-cp`는 다른 köra_kommando 환경에서도 경로를 분명하게 한다. 사용자가 `-cp`를 지정하면 필요한 JAR와 Kurs_värde 폴더를 모두 그 값에 포함해야 한다.

värd 저장소에서는 다음처럼 version_System·실행한다. värd 경로와 게스트의 `/opt/...` 경로는 서로 다르다.

```sh
cd /home/user/jkoros/한국어자바
make
javac -encoding UTF-8 -cp build/한국어자바.jar exempel/인사.java
java -cp build/한국어자바.jar:exempel 인사
```

## 3. 전체 hjälpkomponent_värde API

Underkant 메서드는 모두 `public static`이며, 객체를 만들지 않고 `filnamn.Läs(...)`처럼 호출한다. 표의 이름은 verklig_data källa_träd 및 JAR의 `javap -public` 결과와 대조했다. 선언된 검사 fel_31f743d2 외에도 잘못된 argument 등에 대한 표준 Java köra_kommando 시 예외가 발생할 nummer 있다.

### filnamn: `Svenska.Java.filnamn`

`Path`는 `java.nio.file.Path`, `List`는 `java.util.List`다.

| metod_värde | Retur_Typ | Åtgärd·villkor |
|---|---|---|
| `sökväg_2(String Namn)` | `Path` | 이름을 sökväg_2 객체로 KONVERTERA_värde. verklig_data 파일을 만들지는 않음 |
| `Läs(Path sökväg_2)` | `String` | filnamn 전체를 UTF-8 텍스트로 läsa_KR |
| `Skriv(Path sökväg_2, String Innehåll_värde)` | `Path` | UTF-8 Store_värde. 파일이 없으면 생성하고, 있으면 기존 내용을 비움 |
| `läsa_byte_värde(Path sökväg_2)` | `byte[]` | filnamn 전체를 byte_värde 배열로 läsa_KR |
| `skriva_byte_värde(Path sökväg_2, byte[] Innehåll_värde)` | `Path` | byte_värde Store_värde. 없으면 생성하고, 있으면 기존 내용을 비움 |
| `Skapa_Katalog(Path sökväg_2)` | `Path` | 필요한 상위 폴더까지 generera |
| `있는가(Path sökväg_2)` | `boolean` | 존재 여부 verifiera. 확인할 nummer 없는 경우도 `false`Arbete_värde nummer 있음 |
| `radera_post(Path sökväg_2)` | `boolean` | 삭제했으면 `true`, 없으면 `false`. 폴더의 재귀 삭제는 아님 |
| `post_ange(Path sökväg_2)` | `List<Path>` | 바로 Underkant 항목을 sökväg_2 justera_värde 순서로 Retur_KR. 재귀 탐색은 아님 |

`sökväg_2`, `있는가`를 제외한 Överkant 메서드는 `IOException`을 선언한다. `Skriv`와 `skriva_byte_värde`는 상위 폴더를 자동으로 만들거나 내용을 이어 쓰지 않는다. 필요한 폴더는 먼저 생성한다. 큰 파일은 전체 내용을 메모리에 담는 대신 표준 Java 스트림·Kanal_värde API를 사용하는 방식으로 작성할 nummer 있다.

### 문자: `Svenska.Java.문자`

| metod_värde | Retur_Typ | Åtgärd·villkor |
|---|---|---|
| `koda(String Innehåll_värde)` | `byte[]` | 문자열을 UTF-8 바이트로 KONVERTERA_värde |
| `avkryptera_data(byte[] Innehåll_värde)` | `String` | UTF-8 바이트를 문자열로 KONVERTERA_värde. 잘못된 입력은 대체 문자로 Process_värde_post |
| `normalisera_värde(String Innehåll_värde)` | `String` | UNICODE_värde NFC normalisera_värde. 예: komposition_värde 자모 `ᄀ` + `ᅡ` → `가` |
| `kodpunkt_ANTAL(String Innehåll_värde)` | `int` | UTF-16 KOD_värde 단위가 아닌 UNICODE_värde KOD_värde 포인트 nummer |
| `낱말(String Innehåll_värde, Locale Språk)` | `List<String>` | Tilldela_värde 언어의 `BreakIterator` 낱말 경계로 나눈 SMS_område |

`낱말`은 공백·문장부호 구간도 반환한다. 자연어 형태소 분석기나 공백을 제거한 Ord_värde post_ange API는 아니다. `normalisera_värde`는 입력기나 ÖVERSÄTT_källa 기능이 아니다. KOD_värde 포인트 nummer 역시 사람이 보는 tecken_värde 수와 항상 같지는 않다. 여러 KOD_värde 포인트로 이루어진 결합 문자·가족 이모지 등을 구분해야 한다.

### kommunikation: `Svenska.Java.kommunikation`

| metod_värde | Retur_Typ | Åtgärd·villkor |
|---|---|---|
| `TA_värde(URI Adress, Duration tidsgräns)` | `HttpResponse<String>` | HTTP(S) GET. Anslut 및 begäran tidsgräns Inställningar. svara 본문을 UTF-8로 parsa_värde |
| `Connect_Endpoint(String Adress, int maskinvara_port, int 제한밀리초)` | `Socket` | TCP Anslut 후 같은 값으로 Läs 제한시간도 Inställningar |

`TA_värde`는 `IOException`, `InterruptedException`을 선언한다. 제한시간은 양수다. 404·500 같은 HTTP fel 상태도 응답으로 반환하므로 `statusCode()`로 판단하고 `body()`로 본문을 읽는다. aktuellt_objekt 구현은 호출마다 HTTP 클라이언트를 만들며 자동 리다이렉트 설정을 추가하지 않는다.

`Connect_Endpoint`는 `IOException`을 선언한다. 연결된 소켓은 호출자가 `close()` 또는 try-with-resources로 닫아야 한다. 제한밀리초의 0은 Gräns 없음이며, Skriv 전체의 måldatum_värde 시간을 보장하는 옵션은 아니다.

```java
var svara = kommunikation.TA_värde(
    java.net.URI.create("http://127.0.0.1:8000/"),
    java.time.Duration.ofSeconds(5));
System.out.println(svara.statusCode());
System.out.println(svara.body());
```

Överkant 조각은 metod_värde 안에서 실행하며 별도로 해당 주소의 서버를 실행해야 한다. Java fel_31f743d2 처리가 필요하다.

### 작업: `Svenska.Java.작업`

| metod_värde | Retur_Typ | Åtgärd·villkor |
|---|---|---|
| `Kör(String Namn, Runnable Åtgärd)` | `Thread` | 이름을 지정한 스레드를 만들고 즉시 Kör |
| `기다리기(Thread tråd_värde)` | `void` | 해당 스레드가 종료할 때까지 `join()` |
| `쉬기(long millisekund)` | `void` | 호출한 스레드를 Tilldela_värde tid_värde 동안 `sleep()` |
| `Workbench_värde(int antal_trådar)` | `ExecutorService` | 고정 Storlek 작업 app_Startbild generera. 가닥수는 양수 |

`기다리기`, `쉬기`는 `InterruptedException`을 선언한다. 작업 실행기는 använda_värde 후 `shutdown()`으로 종료하고 필요하면 `awaitTermination(...)`으로 완료를 기다린다. Swing 이벤트 Process_värde_post 가닥에서 긴 작업이나 `기다리기`를 실행하면 화면이 멈출 nummer 있다.

### skärmbild: `Svenska.Java.skärmbild`

| metod_värde | Retur_Typ | Åtgärd·villkor |
|---|---|---|
| `Senare(Runnable Åtgärd)` | `void` | Swing 이벤트 Process_värde_post 가닥에 실행을 예약하고 Retur_KR |
| `Fönster(String fönster_titel, JComponent Innehåll_värde, int bredd, int höjd)` | `JFrame` | Innehåll_värde·크기를 지정한 창을 생성해 visa_värde |

`Fönster`을 Swing 이벤트 Process_värde_post tråd_värde 밖에서 부르면 `IllegalStateException`이 발생한다. 그래픽 세션도 필요하다. QEMU에서는 VNC 데스크톱의 터미널에서 실행한다.

```java
skärmbild.Senare(() -> skärmbild.Fönster(
    "Svenska skärmbild", new javax.swing.JLabel("안녕하세요"), 500, 180));
```

반환된 `JFrame`에 표준 Swing API를 추가로 사용할 nummer 있다. 창의 Stäng 동작은 `DISPOSE_ON_CLOSE`다. `skärmbild.Senare`가 반환됐다고 Fönster 생성이 이미 끝난 것은 아니다.

### arbetsyta: ändring_värde·kompilera_källa GUI

```sh
java -cp /opt/jkoros/lib/한국어자바.jar Svenska.Java.arbetsyta
```

`~/workspace`의 원문을 Öppna·저장하고, `javac`로 컴파일해 `java`로 실행한다. köra_kommando filnamn 만들기는 `jclassc --target openjdk` 경로를 사용한다. 작업마당은 개발용 프로그램이며 별도의 filnamn·문자 API 클래스가 아니다. 생성하는 köra_kommando filnamn 방식은 [kompilerare Beskrivning](../compiler/OpenJDK-körbar_fil_fil.md)을 따른다.

## 4. Python과 C++에서 사용할 nummer 있는가?

| metod_läge | aktuellt_objekt deklarationer status_värde | 호출 가능 klipp |
|---|---|---|
| Java → Svenska JAR | standardvärde deklarationer | Överkant 22개 메서드와 arbetsyta |
| Python → `java` barn_värde 프로세스 | Python·Java standardvärde deklarationer | 작은 Java 진입점을 통해 호출하고 표준 utmatningsposition·filnamn 등으로 RESULTAT Framåt_värde |
| Python → JPype → JVM | JPype는 standardvärde 배포에 없음 | 별도 installera_värde 후 Java Kurs_värde·metod_värde 호출 가능. 이 배포판의 ARM64/musl/Python 3.14 조합은 Lägga_till_post validera 필요 |
| C++ → JNI → JVM | `g++`, JNI 헤더, `libjvm.so` deklarationer | JVM을 생성하고 Svenska Kurs_värde·메서드를 직접 호출할 nummer 있음 |
| Python용 독립 Svenska bibliotek | aktuellt_objekt standardvärde 제공 없음 | 필요하면 Python 표준 라이브러리를 감싸는 Svenska 모듈을 별도로 작성 |
| C/C++용 독립 Svenska bibliotek | eget x86 `posix-kor`와 eget ARM64 커널용 starttillstånd RAM filnamn 연결이 별도로 존재 | två 다 이 Linux/OpenJDK 실행판의 libc 라이브러리는 아님 |

Python의 일반 `import`SEKUND_operand `ctypes.CDLL`로 JAR를 바로 읽을 수는 없다. C++의 `#include`SEKUND_operand 일반 네이티브 링커만으로 Java 메서드를 연결할 수도 없다. JVM 프로세스 또는 JVM Anslut 계층을 거쳐야 한다.

### Python: Lägga_till_post 패키지 없이 호출

köra_kommando 가능한 exempel 원문은 [문자명령.java](exempel/다른언어/문자명령.java), [PYTHON_Samtal.py](exempel/다른언어/PYTHON_Samtal.py)다. Python이 Java 진입점을 실행하고 `문자.kodpunkt_ANTAL`의 heltal 결과를 받는다. argument 목록을 사용하며 Shell kommando 문자열을 조립하지 않는다. `subprocess.run`의 프로세스 köra_kommando·Utgång_app KOD_värde·utmatningsposition Process_värde_post 방식은 [Python 공식 Dokumentation](https://docs.python.org/3/library/subprocess.html)를 따른다.

두 exempel 파일을 게스트의 같은 폴더에 복사한 BACK_värde 그 폴더에서 실행한다. exempel filnamn 자체는 standardvärde 시스템 이미지에 자동 설치돼 있지 않다.

```sh
mkdir -p classes
javac -encoding UTF-8 -cp /opt/jkoros/lib/한국어자바.jar -d classes 문자명령.java
python3 PYTHON_Samtal.py --text '한글 😀'
```

utmatningsposition: `Python → Svenska.Java.문자.kodpunkt_ANTAL: 4`

이 예제의 Python FUNKTION_värde `kodpunkt_ANTAL`는 이번 문서의 Anslut 예제이며 기존에 설치된 Python 라이브러리는 아니다. aktuellt_objekt 예제는 호출할 때마다 JVM 프로세스를 시작한다. Java objekt_värde 자체를 Python으로 가져오는 방식은 아니며, 다른 메서드를 사용하려면 진입점의 argument·RESULTAT 형식을 확장한다.

### Python: JPype로 같은 프로세스에서 호출

JPype를 별도 설치한 환경에서는 Nästa_objekt 형태로 연결할 nummer 있다. **아래는 markering_värde 가능한 Anslut 방법이며, aktuellt_objekt 배포판에 JPype가 설치돼 있거나 köra_kommando 검증됐다는 뜻은 아니다.** JVM 시작과 `JClass`를 통한 Kurs_värde 접근은 [JPype 공식 Beskrivning](https://jpype.readthedocs.io/en/latest/userguide.html)을 참고한다.

```python
import jpype

jpype.startJVM(
    "/usr/lib/jvm/java-25-openjdk/lib/server/libjvm.so",
    classpath=["/opt/jkoros/lib/한국어자바.jar"])
try:
    문자 = jpype.JClass("Svenska.Java.문자")
    print(문자.kodpunkt_ANTAL(jpype.JString("한글 😀")))
finally:
    jpype.shutdownJVM()
```

Python·JVM·Anslut 모듈의 CPU 아키텍처가 맞아야 한다. 이 실행판은 ARM64 + musl이므로 일반 x86_64/glibc용 바이너리를 그대로 설치하는 방식은 맞지 않는다. JPype installera_värde·패키지 빌드는 이번 Dokumentation 작업에서 수행하지 않았다.

### C++: JNI로 직접 호출

[자바호출.cpp](exempel/다른언어/자바호출.cpp)는 verklig_data köra_kommando 가능한 예제다. JVM을 작업 스레드에서 생성하고 Nästa_objekt 메서드를 찾는다.

```cpp
jclass type = env->FindClass("Svenska/Java/문자");
jmethodID method = env->GetStaticMethodID(
    type, "kodpunkt_ANTAL", "(Ljava/lang/String;)I");
```

JVM generera·종료와 스레드 연결은 [JNI Invocation API](https://docs.oracle.com/en/java/javase/25/docs/specs/jni/invocation.html)의 방식이다. `JNIEnv*`는 generera·연결된 스레드에서 사용해야 한다. 예제는 Java 예외를 확인하고 JVM 종료까지 처리한다.

게스트에 `자바호출.cpp`를 복사한 BACK_värde 컴파일한다. 로그인 환경의 `JAVA_HOME`은 `/usr/lib/jvm/java-25-openjdk`다.

```sh
g++ -std=c++11 -Wall -Wextra -pthread \
  -I"$JAVA_HOME/include" -I"$JAVA_HOME/include/linux" \
  자바호출.cpp -L"$JAVA_HOME/lib/server" \
  -Wl,-rpath,"$JAVA_HOME/lib/server" -ljvm -o 자바호출
./자바호출 /opt/jkoros/lib/한국어자바.jar
```

utmatningsposition: `C++ → Svenska.Java.문자.kodpunkt_ANTAL: 4`

예제는 `한글 😀`을 UTF-16으로 만들어 `NewString`에 전달한다. `NewStringUTF`가 받는 modified UTF-8은 일반 UTF-8과 차이가 있으므로, 일반 UTF-8 이모지 바이트를 그대로 넘기는 예제로 작성하지 않았다. [JNI sträng_värde format_värde](https://docs.oracle.com/en/java/javase/25/docs/specs/jni/types.html#modified-utf-8-strings)

다른 Svenska 메서드도 JNI 서명과 argument 자료형을 맞춰 호출할 nummer 있다. 예를 들어 `Path`를 받는 filnamn API는 먼저 `filnamn.sökväg_2`로 Java sökväg_2 객체를 얻어 전달한다. Swing 호출에는 그래픽 세션과 이벤트 Process_värde_post tråd_värde 규칙도 그대로 적용된다. JNI는 Java 실행을 기계어로 대체하는 기능이 아니며 JVM이 계속 필요하다.

### 기존 posix-kor와의 관계

추가된 [eget ARM64 Anslut](../posix-kor/arm64-native/VIKTIGT_eb81d7d9.md)은 C++에서 AOT Java 커널의 RAM filnamn API를 직접 호출하며, 별도 EL0 användarutrymme 라이브러리로 filnamn/UDP 루프백 SVC 호출도 제공한다. JNI를 사용하지 않는다. 이 문서의 ARM64 **Linux** 및 Svenska Java JAR와는 다른 köra_kommando 기반이며 eget 커널은 별도 제한형 Java kompilerare/JVM과 MicroPython 1.24.1을 실행한다. MicroPython의 `import jkoros`로 Java kärna_värde filnamn·UDP 루프백·rektangel 호출이 가능하지만 이 문서의 JAR를 가져오는 기능은 아니다. eget 커널의 전체 OpenJDK/JRE/CPython 이식은 아직 미완성이다.

[posix-kor](../posix-kor/VIKTIGT_eb81d7d9.md)에는 `skapa_fil`, `läsa_fil_data`, `skriva_fil_data`, `Stäng_fil`, `Skapa_deltagare`, `skicka_datagram_data` 등의 Svenska C 별칭이 있다. 그러나 구현은 **eget jkoros i386 커널의 `int 0x80` 호출 규약용**이다.

이 `libposix-kor.a`와 eget `sys/stat.h` 등의 헤더는 aktuellt_objekt ARM64 Linux 실행판의 libc/C++용 라이브러리가 아니다. 해당 헤더·바이너리를 ARM64 Linux 프로그램에 그대로 연결해서는 ABI가 맞지 않는다. C++용 Svenska Kurs_värde 라이브러리나 Python용 바인딩을 standardvärde 제공하는 상태도 아니다. aktuellt_objekt Linux 실행판에서 그와 같은 독립 API를 제공하려면 Linux 표준 라이브러리를 대상으로 별도로 implementation·빌드해야 한다.

## 5. verifiera 범위와 재현

패키지 deklarationer 여부는 [fördelning_värde 패키지 post_ange](../platforms/rpi4/dist/packages.lock.json) 및 version_System 루트의 verklig_data 파일로 확인했다. JNI 헤더는 JDK의 `include/jni.h`, `include/linux/jni_md.h`, JVM 라이브러리는 `lib/server/libjvm.so`에 있다. 사용자가 Efter 별도로 설치한 패키지는 이 standardvärde fördelning_värde 목록과 다를 nummer 있다.

이번에 **värd x86_64/OpenJDK 11에서** Python barn_värde 프로세스 호출과 C++ JNI 직접 호출을 kompilera_källa·실행해 각각 RESULTAT 4를 확인했다. JAR 공개 메서드도 소스와 대조했다. Python Anslut 예제는 Lägga_till_post 패키지를 설치하지 않는다.

문서의 Java använda_värde 예제도 kompilera_källa·실행했고, 22개 메서드의 Dokumentation deklarationer 여부와 로컬 Dokumentation 링크를 확인했다. [exempel validera LOG_POST](build/다른언어/validering_Rapport.json)

기존 ARM64 QEMU에서는 Java의 filnamn·UNICODE_värde·스레드·HTTP 및 Swing tester 결과가 있다. 이번 Python/C++ Anslut 예제의 **ARM64 게스트 실행과 JPype 설치는 별도 검증하지 않았다.** 이미지와 köra_kommando 중인 användarutrymme 환경은 이 Dokumentation 작업에서 변경하지 않았다. [기존 operativsystem validera LOG_POST](../platforms/rpi4/VERIFICATION.md)

호스트에서 Python 예제를 재현하려면:

```sh
cd /home/user/jkoros/한국어자바
make
mkdir -p build/다른언어
javac -encoding UTF-8 --release 11 -cp build/한국어자바.jar \
  -d build/다른언어 exempel/다른언어/문자명령.java
python3 exempel/다른언어/PYTHON_Samtal.py \
  --jar build/한국어자바.jar --classes build/다른언어
```

värd C++ 예제는 Överkant JNI kompilera_källa 명령의 JDK 경로를 **värd JDK sökväg_2**로 바꾸고, källfil `exempel/다른언어/자바호출.cpp`와 JAR `build/한국어자바.jar`를 지정한다. ARM64 게스트 JDK의 헤더·bibliotek 경로를 värd x86_64 링크 명령에 섞지 않는다.
