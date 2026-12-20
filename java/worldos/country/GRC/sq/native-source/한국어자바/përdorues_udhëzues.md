# jkoros 한국어 bibliotekë përdorues_udhëzues

확인일: 2026-09-27. 대상은 `platforms/rpi4`의 **ARM64 Linux + OpenJDK 실행판**이며, QEMU에서도 같은 Java 라이브러리를 사용한다. `os/`의 자체 x86 bërthamë_VALUE 및 `trashëgim_burim/`의 관리 bërthamë_VALUE 모형과 구분한다.

## 1. 현재 제공하는 bibliotekë

패키지는 `한국어.Java`, sistem_operativ 안의 JAR 경로는 `/opt/jkoros/lib/한국어자바.jar`다. **도우미 klasë_VALUE 5개, 공개 statik_VALUE metoda_VALUE 22개, 별도 GUI 프로그램인 hapësirë_pune 1개**가 있다. JAR는 Java 11 이상을 대상으로 빌드하며 현재 ARM64 배포판에는 OpenJDK 25가 포함돼 있다.

| klasë_VALUE | metoda_VALUE 수 | 기능 | BURIMI |
|---|---:|---|---|
| `Kartelë` | 9 | UTF-8 텍스트·bajt_VALUE Kartelë, direktori_VALUE, futje_Listë | [Kartelë.java](BURIMI/한국어/Java/Kartelë.java) |
| `문자` | 5 | UTF-8 CONVERT_VALUE, NFC normalizoj_VALUE, kod_VALUE 포인트, varg_VALUE 경계 | [문자.java](BURIMI/한국어/Java/문자.java) |
| `Komunikimi` | 2 | HTTP(S) GET, TCP Lidhu | [Komunikimi.java](BURIMI/한국어/Java/Komunikimi.java) |
| `작업` | 4 | 스레드 zbatoj_komandë·Prit_VALUE, 고정 Madhësi 작업 program_hapës | [작업.java](BURIMI/한국어/Java/작업.java) |
| `ekran` | 2 | Swing 이벤트 Proces_VALUE_futje 가닥에 작업 예약, Dritare gjeneroj | [ekran.java](BURIMI/한국어/Java/ekran.java) |
| `hapësirë_pune` | futje_p `main` | Java BURIMI redaktim_VALUE·Store_VALUE·ndërtoj_burim·zbatoj_komandë | [hapësirë_pune.java](BURIMI/한국어/Java/hapësirë_pune.java) |

표준 JDK 전체를 한국어로 번역한 라이브러리는 아니다. Java 키워드와 `String`, `Path`, `Socket`, `JFrame`, `IOException` 같은 표준 tipi_i_të_dhënave·예외를 함께 사용한다. 이 도우미에 없는 기능은 OpenJDK의 표준 API 또는 별도 라이브러리로 구현한다. 예를 들어 HTTP POST, UDP, Swing Buton·메뉴에는 각각 표준 Java API를 사용한다.

## 2. Java에서 nis_detyrë

게스트 운영체제의 작업 폴더에서 `사용예.java`를 작성한다.

```java
import 한국어.Java.*;
import java.nio.file.Path;

public class 사용예 {
    public static void main(String[] Argumente) throws Exception {
        Path direktori_VALUE = Kartelë.Krijo_direktori(Kartelë.POZICIONI("사용예자료"));
        Path dokumentimi = direktori_VALUE.resolve("인사.txt");
        Kartelë.Shkrimi(dokumentimi, "한글 😀");
        String Përmbajtje_VALUE = Kartelë.Leximi(dokumentimi);
        System.out.println(Përmbajtje_VALUE);
        System.out.println(문자.kodi_i_karakterit_COUNT(Përmbajtje_VALUE)); // 한, Teksti, 공백, 😀 → 4
        Thread 일 = 작업.Ekzekuto("인사 작업", () -> System.out.println("작업 zbatoj_komandë"));
        작업.기다리기(일);
    }
}
```

```sh
javac -encoding UTF-8 -cp /opt/jkoros/lib/한국어자바.jar 사용예.java
java -cp .:/opt/jkoros/lib/한국어자바.jar 사용예
```

로그인 환경에 vlerë_e_parazgjedhur `CLASSPATH`도 설정돼 있지만, 명시적인 `-cp`는 다른 zbatoj_komandë 환경에서도 경로를 분명하게 한다. 사용자가 `-cp`를 지정하면 필요한 JAR와 klasë_VALUE 폴더를 모두 그 값에 포함해야 한다.

pritës 저장소에서는 다음처럼 ndërtoj_sistem·실행한다. pritës 경로와 게스트의 `/opt/...` 경로는 서로 다르다.

```sh
cd /home/user/jkoros/한국어자바
make
javac -encoding UTF-8 -cp build/한국어자바.jar ibret/인사.java
java -cp build/한국어자바.jar:ibret 인사
```

## 3. 전체 도우미 API

Poshtë 메서드는 모두 `public static`이며, 객체를 만들지 않고 `Kartelë.Leximi(...)`처럼 호출한다. 표의 이름은 aktual_të_dhëna burim_degëzim 및 JAR의 `javap -public` 결과와 대조했다. 선언된 검사 përjashtim 외에도 잘못된 Argumente 등에 대한 표준 Java zbatoj_komandë 시 예외가 발생할 수 있다.

### Kartelë: `한국어.Java.Kartelë`

`Path`는 `java.nio.file.Path`, `List`는 `java.util.List`다.

| metoda_VALUE | Kthe_TYPE | Veprim·kusht |
|---|---|---|
| `POZICIONI(String Emër)` | `Path` | 이름을 POZICIONI 객체로 CONVERT_VALUE. aktual_të_dhëna 파일을 만들지는 않음 |
| `Leximi(Path POZICIONI)` | `String` | Kartelë 전체를 UTF-8 텍스트로 읽음 |
| `Shkrimi(Path POZICIONI, String Përmbajtje_VALUE)` | `Path` | UTF-8 Store_VALUE. 파일이 없으면 생성하고, 있으면 기존 내용을 비움 |
| `바이트읽기(Path POZICIONI)` | `byte[]` | Kartelë 전체를 bajt_VALUE 배열로 읽음 |
| `shkruaj_bajt_VALUE(Path POZICIONI, byte[] Përmbajtje_VALUE)` | `Path` | bajt_VALUE Store_VALUE. 없으면 생성하고, 있으면 기존 내용을 비움 |
| `Krijo_direktori(Path POZICIONI)` | `Path` | 필요한 상위 폴더까지 gjeneroj |
| `있는가(Path POZICIONI)` | `boolean` | 존재 여부 verifikoj. 확인할 수 없는 경우도 `false`일 수 있음 |
| `spastroj_futje(Path POZICIONI)` | `boolean` | 삭제했으면 `true`, 없으면 `false`. 폴더의 재귀 삭제는 아님 |
| `futje_Listë(Path POZICIONI)` | `List<Path>` | 바로 Poshtë 항목을 POZICIONI drejtvendos_VALUE 순서로 Kthe_llogaritje. 재귀 탐색은 아님 |

`POZICIONI`, `있는가`를 제외한 Lartë 메서드는 `IOException`을 선언한다. `Shkrimi`와 `shkruaj_bajt_VALUE`는 상위 폴더를 자동으로 만들거나 내용을 이어 쓰지 않는다. 필요한 폴더는 먼저 생성한다. 큰 파일은 전체 내용을 메모리에 담는 대신 표준 Java 스트림·kanal_VALUE API를 사용하는 방식으로 작성할 수 있다.

### 문자: `한국어.Java.문자`

| metoda_VALUE | Kthe_TYPE | Veprim·kusht |
|---|---|---|
| `부호화(String Përmbajtje_VALUE)` | `byte[]` | 문자열을 UTF-8 바이트로 CONVERT_VALUE |
| `dekriptoj_të_dhëna(byte[] Përmbajtje_VALUE)` | `String` | UTF-8 바이트를 문자열로 CONVERT_VALUE. 잘못된 입력은 대체 문자로 Proces_VALUE_futje |
| `normalizoj_VALUE(String Përmbajtje_VALUE)` | `String` | UNICODE_VALUE NFC normalizoj_VALUE. 예: 조합 자모 `ᄀ` + `ᅡ` → `가` |
| `kodi_i_karakterit_COUNT(String Përmbajtje_VALUE)` | `int` | UTF-16 kod_VALUE 단위가 아닌 UNICODE_VALUE kod_VALUE 포인트 수 |
| `낱말(String Përmbajtje_VALUE, Locale Gjuha)` | `List<String>` | cakto_VALUE 언어의 `BreakIterator` 낱말 경계로 나눈 구간 |

`낱말`은 공백·문장부호 구간도 반환한다. 자연어 형태소 분석기나 공백을 제거한 Word_VALUE futje_Listë API는 아니다. `normalizoj_VALUE`는 입력기나 Përkthe_burim 기능이 아니다. kod_VALUE 포인트 수 역시 사람이 보는 karakter_VALUE 수와 항상 같지는 않다. 여러 kod_VALUE 포인트로 이루어진 결합 문자·가족 이모지 등을 구분해야 한다.

### Komunikimi: `한국어.Java.Komunikimi`

| metoda_VALUE | Kthe_TYPE | Veprim·kusht |
|---|---|---|
| `TAKE_VALUE(URI email, Duration kufi_kohor)` | `HttpResponse<String>` | HTTP(S) GET. Lidhu 및 요청 kufi_kohor Rregullime. replikë 본문을 UTF-8로 analizoj_VALUE |
| `연결하기(String email, int 포트, int 제한밀리초)` | `Socket` | TCP Lidhu 후 같은 값으로 Leximi 제한시간도 Rregullime |

`TAKE_VALUE`는 `IOException`, `InterruptedException`을 선언한다. 제한시간은 양수다. 404·500 같은 HTTP GABIM 상태도 응답으로 반환하므로 `statusCode()`로 판단하고 `body()`로 본문을 읽는다. 현재 구현은 호출마다 HTTP 클라이언트를 만들며 자동 리다이렉트 설정을 추가하지 않는다.

`연결하기`는 `IOException`을 선언한다. 연결된 소켓은 호출자가 `close()` 또는 try-with-resources로 닫아야 한다. 제한밀리초의 0은 Limiti 없음이며, Shkrimi 전체의 afat 시간을 보장하는 옵션은 아니다.

```java
var replikë = Komunikimi.TAKE_VALUE(
    java.net.URI.create("http://127.0.0.1:8000/"),
    java.time.Duration.ofSeconds(5));
System.out.println(replikë.statusCode());
System.out.println(replikë.body());
```

Lartë 조각은 metoda_VALUE 안에서 실행하며 별도로 해당 주소의 서버를 실행해야 한다. Java përjashtim 처리가 필요하다.

### 작업: `한국어.Java.작업`

| metoda_VALUE | Kthe_TYPE | Veprim·kusht |
|---|---|---|
| `Ekzekuto(String Emër, Runnable Veprim)` | `Thread` | 이름을 지정한 스레드를 만들고 즉시 Ekzekuto |
| `기다리기(Thread thread_VALUE)` | `void` | 해당 스레드가 종료할 때까지 `join()` |
| `쉬기(long milisekondë)` | `void` | 호출한 스레드를 cakto_VALUE Ora_VALUE_4692cef5 동안 `sleep()` |
| `작업대(int thread_COUNT)` | `ExecutorService` | 고정 Madhësi 작업 program_hapës gjeneroj. 가닥수는 양수 |

`기다리기`, `쉬기`는 `InterruptedException`을 선언한다. 작업 실행기는 사용 후 `shutdown()`으로 종료하고 필요하면 `awaitTermination(...)`으로 완료를 기다린다. Swing 이벤트 Proces_VALUE_futje 가닥에서 긴 작업이나 `기다리기`를 실행하면 화면이 멈출 수 있다.

### ekran: `한국어.Java.ekran`

| metoda_VALUE | Kthe_TYPE | Veprim·kusht |
|---|---|---|
| `나중에(Runnable Veprim)` | `void` | Swing 이벤트 Proces_VALUE_futje 가닥에 실행을 예약하고 Kthe_llogaritje |
| `Dritare(String dritare_Titulli, JComponent Përmbajtje_VALUE, int gjerësia, int lartësia)` | `JFrame` | Përmbajtje_VALUE·크기를 지정한 창을 생성해 shfaq_VALUE |

`Dritare`을 Swing 이벤트 Proces_VALUE_futje thread_VALUE 밖에서 부르면 `IllegalStateException`이 발생한다. 그래픽 세션도 필요하다. QEMU에서는 VNC 데스크톱의 터미널에서 실행한다.

```java
ekran.나중에(() -> ekran.Dritare(
    "한국어 ekran", new javax.swing.JLabel("안녕하세요"), 500, 180));
```

반환된 `JFrame`에 표준 Swing API를 추가로 사용할 수 있다. 창의 Mbyll 동작은 `DISPOSE_ON_CLOSE`다. `ekran.나중에`가 반환됐다고 Dritare 생성이 이미 끝난 것은 아니다.

### hapësirë_pune: redaktim_VALUE·ndërtoj_burim GUI

```sh
java -cp /opt/jkoros/lib/한국어자바.jar 한국어.Java.hapësirë_pune
```

`~/workspace`의 원문을 Hap·저장하고, `javac`로 컴파일해 `java`로 실행한다. zbatoj_komandë Kartelë 만들기는 `jclassc --target openjdk` 경로를 사용한다. 작업마당은 개발용 프로그램이며 별도의 Kartelë·문자 API 클래스가 아니다. 생성하는 zbatoj_komandë Kartelë 방식은 [컴파일러 Përshkrimi](../compiler/OpenJDK-실행파일.md)을 따른다.

## 4. Python과 C++에서 사용할 수 있는가?

| metoda_MODE | 현재 포함 status_VALUE | 호출 가능 fragment |
|---|---|---|
| Java → 한국어 JAR | vlerë_e_parazgjedhur 포함 | Lartë 22개 메서드와 hapësirë_pune |
| Python → `java` fëmijë_VALUE 프로세스 | Python·Java vlerë_e_parazgjedhur 포함 | 작은 Java 진입점을 통해 호출하고 표준 출력·Kartelë 등으로 llogaritje paso_VALUE |
| Python → JPype → JVM | JPype는 vlerë_e_parazgjedhur 배포에 없음 | 별도 instaloj_VALUE 후 Java klasë_VALUE·metoda_VALUE 호출 가능. 이 배포판의 ARM64/musl/Python 3.14 조합은 추가 vlerësoj 필요 |
| C++ → JNI → JVM | `g++`, JNI 헤더, `libjvm.so` 포함 | JVM을 생성하고 한국어 klasë_VALUE·메서드를 직접 호출할 수 있음 |
| Python용 독립 한국어 bibliotekë | 현재 vlerë_e_parazgjedhur 제공 없음 | 필요하면 Python 표준 라이브러리를 감싸는 한국어 모듈을 별도로 작성 |
| C/C++용 독립 한국어 bibliotekë | 자체 x86 `posix-kor`와 자체 ARM64 커널용 초기 RAM Kartelë 연결이 별도로 존재 | dy 다 이 Linux/OpenJDK 실행판의 libc 라이브러리는 아님 |

Python의 일반 `import`나 `ctypes.CDLL`로 JAR를 바로 읽을 수는 없다. C++의 `#include`나 일반 네이티브 링커만으로 Java 메서드를 연결할 수도 없다. JVM 프로세스 또는 JVM Lidhu 계층을 거쳐야 한다.

### Python: 추가 패키지 없이 호출

zbatoj_komandë 가능한 ibret 원문은 [문자명령.java](ibret/다른언어/문자명령.java), [PYTHON_Thirrjet.py](ibret/다른언어/PYTHON_Thirrjet.py)다. Python이 Java 진입점을 실행하고 `문자.kodi_i_karakterit_COUNT`의 numër_i_plotë 결과를 받는다. Argumente 목록을 사용하며 pasues Komanda 문자열을 조립하지 않는다. `subprocess.run`의 프로세스 zbatoj_komandë·dal_program kod_VALUE·출력 Proces_VALUE_futje 방식은 [Python 공식 dokumentimi](https://docs.python.org/3/library/subprocess.html)를 따른다.

두 ibret 파일을 게스트의 같은 폴더에 복사한 PAS_VALUE 그 폴더에서 실행한다. ibret Kartelë 자체는 vlerë_e_parazgjedhur 시스템 이미지에 자동 설치돼 있지 않다.

```sh
mkdir -p classes
javac -encoding UTF-8 -cp /opt/jkoros/lib/한국어자바.jar -d classes 문자명령.java
python3 PYTHON_Thirrjet.py --text '한글 😀'
```

출력: `Python → 한국어.Java.문자.kodi_i_karakterit_COUNT: 4`

이 예제의 Python FUNCTION_VALUE `kodi_i_karakterit_COUNT`는 이번 문서의 Lidhu 예제이며 기존에 설치된 Python 라이브러리는 아니다. 현재 예제는 호출할 때마다 JVM 프로세스를 시작한다. Java objekt_VALUE 자체를 Python으로 가져오는 방식은 아니며, 다른 메서드를 사용하려면 진입점의 Argumente·llogaritje 형식을 확장한다.

### Python: JPype로 같은 프로세스에서 호출

JPype를 별도 설치한 환경에서는 Tjetër_njësi 형태로 연결할 수 있다. **아래는 përzgjedhje_VALUE 가능한 Lidhu 방법이며, 현재 배포판에 JPype가 설치돼 있거나 zbatoj_komandë 검증됐다는 뜻은 아니다.** JVM 시작과 `JClass`를 통한 klasë_VALUE 접근은 [JPype 공식 Përshkrimi](https://jpype.readthedocs.io/en/latest/userguide.html)을 참고한다.

```python
import jpype

jpype.startJVM(
    "/usr/lib/jvm/java-25-openjdk/lib/server/libjvm.so",
    classpath=["/opt/jkoros/lib/한국어자바.jar"])
try:
    문자 = jpype.JClass("한국어.Java.문자")
    print(문자.kodi_i_karakterit_COUNT(jpype.JString("한글 😀")))
finally:
    jpype.shutdownJVM()
```

Python·JVM·Lidhu 모듈의 CPU 아키텍처가 맞아야 한다. 이 실행판은 ARM64 + musl이므로 일반 x86_64/glibc용 바이너리를 그대로 설치하는 방식은 맞지 않는다. JPype instaloj_VALUE·패키지 빌드는 이번 dokumentimi 작업에서 수행하지 않았다.

### C++: JNI로 직접 호출

[자바호출.cpp](ibret/다른언어/자바호출.cpp)는 aktual_të_dhëna zbatoj_komandë 가능한 예제다. JVM을 작업 스레드에서 생성하고 Tjetër_njësi 메서드를 찾는다.

```cpp
jclass type = env->FindClass("한국어/Java/문자");
jmethodID method = env->GetStaticMethodID(
    type, "kodi_i_karakterit_COUNT", "(Ljava/lang/String;)I");
```

JVM gjeneroj·종료와 스레드 연결은 [JNI Invocation API](https://docs.oracle.com/en/java/javase/25/docs/specs/jni/invocation.html)의 방식이다. `JNIEnv*`는 gjeneroj·연결된 스레드에서 사용해야 한다. 예제는 Java 예외를 확인하고 JVM 종료까지 처리한다.

게스트에 `자바호출.cpp`를 복사한 PAS_VALUE 컴파일한다. 로그인 환경의 `JAVA_HOME`은 `/usr/lib/jvm/java-25-openjdk`다.

```sh
g++ -std=c++11 -Wall -Wextra -pthread \
  -I"$JAVA_HOME/include" -I"$JAVA_HOME/include/linux" \
  자바호출.cpp -L"$JAVA_HOME/lib/server" \
  -Wl,-rpath,"$JAVA_HOME/lib/server" -ljvm -o 자바호출
./자바호출 /opt/jkoros/lib/한국어자바.jar
```

출력: `C++ → 한국어.Java.문자.kodi_i_karakterit_COUNT: 4`

예제는 `한글 😀`을 UTF-16으로 만들어 `NewString`에 전달한다. `NewStringUTF`가 받는 modified UTF-8은 일반 UTF-8과 차이가 있으므로, 일반 UTF-8 이모지 바이트를 그대로 넘기는 예제로 작성하지 않았다. [JNI varg_VALUE format_VALUE](https://docs.oracle.com/en/java/javase/25/docs/specs/jni/types.html#modified-utf-8-strings)

다른 한국어 메서드도 JNI 서명과 Argumente 자료형을 맞춰 호출할 수 있다. 예를 들어 `Path`를 받는 Kartelë API는 먼저 `Kartelë.POZICIONI`로 Java POZICIONI 객체를 얻어 전달한다. Swing 호출에는 그래픽 세션과 이벤트 Proces_VALUE_futje thread_VALUE 규칙도 그대로 적용된다. JNI는 Java 실행을 기계어로 대체하는 기능이 아니며 JVM이 Vazhdoni 필요하다.

### 기존 posix-kor와의 관계

추가된 [자체 ARM64 Lidhu](../posix-kor/arm64-native/LEXOMË_eb81d7d9.md)은 C++에서 AOT Java 커널의 RAM Kartelë API를 직접 호출하며, 별도 EL0 përdorues 라이브러리로 Kartelë/UDP 루프백 SVC 호출도 제공한다. JNI를 사용하지 않는다. 이 문서의 ARM64 **Linux** 및 한국어 Java JAR와는 다른 zbatoj_komandë 기반이며 자체 커널은 별도 제한형 Java 컴파일러/JVM과 MicroPython 1.24.1을 실행한다. MicroPython의 `import jkoros`로 Java bërthamë_VALUE Kartelë·UDP 루프백·drejtkëndësh 호출이 가능하지만 이 문서의 JAR를 가져오는 기능은 아니다. 자체 커널의 전체 OpenJDK/JRE/CPython 이식은 아직 미완성이다.

[posix-kor](../posix-kor/LEXOMË_eb81d7d9.md)에는 `hap_skedar`, `파일자료읽기`, `shkruaj_skedar_të_dhëna`, `mbyll_skedar`, `통신종단점만들기`, `자료전문보내기` 등의 한국어 C 별칭이 있다. 그러나 구현은 **자체 jkoros i386 커널의 `int 0x80` 호출 규약용**이다.

이 `libposix-kor.a`와 자체 `sys/stat.h` 등의 헤더는 현재 ARM64 Linux 실행판의 libc/C++용 라이브러리가 아니다. 해당 헤더·바이너리를 ARM64 Linux 프로그램에 그대로 연결해서는 ABI가 맞지 않는다. C++용 한국어 klasë_VALUE 라이브러리나 Python용 바인딩을 vlerë_e_parazgjedhur 제공하는 상태도 아니다. 현재 Linux 실행판에서 그와 같은 독립 API를 제공하려면 Linux 표준 라이브러리를 대상으로 별도로 구현·빌드해야 한다.

## 5. verifikoj 범위와 재현

패키지 포함 여부는 [배포 패키지 futje_Listë](../platforms/rpi4/dist/packages.lock.json) 및 ndërtoj_sistem 루트의 aktual_të_dhëna 파일로 확인했다. JNI 헤더는 JDK의 `include/jni.h`, `include/linux/jni_md.h`, JVM 라이브러리는 `lib/server/libjvm.so`에 있다. 사용자가 Pas 별도로 설치한 패키지는 이 vlerë_e_parazgjedhur 배포 목록과 다를 수 있다.

이번에 **pritës x86_64/OpenJDK 11에서** Python fëmijë_VALUE 프로세스 호출과 C++ JNI 직접 호출을 ndërtoj_burim·실행해 각각 llogaritje 4를 확인했다. JAR 공개 메서드도 소스와 대조했다. Python Lidhu 예제는 추가 패키지를 설치하지 않는다.

문서의 Java 사용 예제도 ndërtoj_burim·실행했고, 22개 메서드의 dokumentimi 포함 여부와 로컬 dokumentimi 링크를 확인했다. [ibret vlerësoj LOG_RECORD](build/다른언어/miratim_raport.json)

기존 ARM64 QEMU에서는 Java의 Kartelë·UNICODE_VALUE·스레드·HTTP 및 Swing 시험 결과가 있다. 이번 Python/C++ Lidhu 예제의 **ARM64 게스트 실행과 JPype 설치는 별도 검증하지 않았다.** 이미지와 zbatoj_komandë 중인 përdorues 환경은 이 dokumentimi 작업에서 변경하지 않았다. [기존 sistem_operativ vlerësoj LOG_RECORD](../platforms/rpi4/VERIFICATION.md)

호스트에서 Python 예제를 재현하려면:

```sh
cd /home/user/jkoros/한국어자바
make
mkdir -p build/다른언어
javac -encoding UTF-8 --release 11 -cp build/한국어자바.jar \
  -d build/다른언어 ibret/다른언어/문자명령.java
python3 ibret/다른언어/PYTHON_Thirrjet.py \
  --jar build/한국어자바.jar --classes build/다른언어
```

pritës C++ 예제는 Lartë JNI ndërtoj_burim 명령의 JDK 경로를 **pritës JDK POZICIONI**로 바꾸고, BURIMI `ibret/다른언어/자바호출.cpp`와 JAR `build/한국어자바.jar`를 지정한다. ARM64 게스트 JDK의 헤더·bibliotekë 경로를 pritës x86_64 링크 명령에 섞지 않는다.
