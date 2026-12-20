# jkoros Galego biblioteca usuario_guía

확인일: 2026-09-27. 대상은 `platforms/rpi4`의 **ARM64 Linux + OpenJDK 실행판**이며, QEMU에서도 같은 Java 라이브러리를 사용한다. `os/`의 자체 x86 kernel_VALOR 및 `herdado_fonte/`의 관리 kernel_VALOR 모형과 구분한다.

## 1. ao_corrente_elemento 제공하는 biblioteca

패키지는 `Galego.Java`, sistema_operativo 안의 JAR 경로는 `/opt/jkoros/lib/한국어자바.jar`다. **도우미 Clase_VALOR 5개, 공개 estático_VALOR 메서드 22개, 별도 GUI 프로그램인 área_de_traballo 1개**가 있다. JAR는 Java 11 이상을 대상으로 빌드하며 ao_corrente_elemento ARM64 배포판에는 OpenJDK 25가 포함돼 있다.

| Clase_VALOR | 메서드 수 | 기능 | FONTE |
|---|---:|---|---|
| `Ficheiro` | 9 | UTF-8 텍스트·byte_VALOR Ficheiro, directorio_VALOR, introdución_Lista | [Ficheiro.java](FONTE/Galego/Java/Ficheiro.java) |
| `문자` | 5 | UTF-8 CONVERTER_VALOR, NFC organizar_VALOR, CÓDIGO_VALOR 포인트, cadea_VALOR fronteira | [문자.java](FONTE/Galego/Java/문자.java) |
| `comunicación` | 2 | HTTP(S) GET, TCP Conectar | [comunicación.java](FONTE/Galego/Java/comunicación.java) |
| `작업` | 4 | 스레드 executar_comando·agarda_VALOR, 고정 Tamaño 작업 apl_iniciador | [작업.java](FONTE/Galego/Java/작업.java) |
| `화면` | 2 | Swing 이벤트 Proceso_VALOR_introdución 가닥에 작업 예약, Xanela xerar | [화면.java](FONTE/Galego/Java/화면.java) |
| `área_de_traballo` | introdución_p `main` | Java FONTE editar_VALOR·Store_VALOR·compilar_fonte·executar_comando | [área_de_traballo.java](FONTE/Galego/Java/área_de_traballo.java) |

표준 JDK 전체를 한국어로 번역한 라이브러리는 아니다. Java 키워드와 `String`, `Path`, `Socket`, `JFrame`, `IOException` 같은 표준 tipo_de_datos·예외를 함께 사용한다. 이 도우미에 없는 기능은 OpenJDK의 표준 API 또는 별도 라이브러리로 구현한다. 예를 들어 HTTP POST, UDP, Swing botón·메뉴에는 각각 표준 Java API를 사용한다.

## 2. Java에서 START_tarefa

게스트 운영체제의 작업 폴더에서 `사용예.java`를 작성한다.

```java
import Galego.Java.*;
import java.nio.file.Path;

public class 사용예 {
    public static void main(String[] Argumentos) throws Exception {
        Path directorio_VALOR = Ficheiro.crear_directorio(Ficheiro.CAMIÑO("사용예자료"));
        Path documentación = directorio_VALOR.resolve("인사.txt");
        Ficheiro.Escritura(documentación, "한글 😀");
        String Contido_VALOR = Ficheiro.Lectura(documentación);
        System.out.println(Contido_VALOR);
        System.out.println(문자.código_de_carácter_CONTAR(Contido_VALOR)); // 한, Texto, 공백, 😀 → 4
        Thread traballo_VALOR = 작업.Executar_2("인사 작업", () -> System.out.println("작업 executar_comando"));
        작업.기다리기(traballo_VALOR);
    }
}
```

```sh
javac -encoding UTF-8 -cp /opt/jkoros/lib/한국어자바.jar 사용예.java
java -cp .:/opt/jkoros/lib/한국어자바.jar 사용예
```

로그인 환경에 valor_predefinido `CLASSPATH`도 설정돼 있지만, 명시적인 `-cp`는 다른 executar_comando 환경에서도 경로를 분명하게 한다. 사용자가 `-cp`를 지정하면 필요한 JAR와 Clase_VALOR 폴더를 모두 그 값에 포함해야 한다.

hospedar 저장소에서는 다음처럼 compilar_sistema·실행한다. hospedar 경로와 게스트의 `/opt/...` 경로는 서로 다르다.

```sh
cd /home/user/jkoros/한국어자바
make
javac -encoding UTF-8 -cp build/한국어자바.jar exemplo/인사.java
java -cp build/한국어자바.jar:exemplo 인사
```

## 3. 전체 도우미 API

Inferior 메서드는 모두 `public static`이며, 객체를 만들지 않고 `Ficheiro.Lectura(...)`처럼 호출한다. 표의 이름은 real_datos fonte_árbore 및 JAR의 `javap -public` 결과와 대조했다. 선언된 검사 excepción 외에도 잘못된 Argumentos 등에 대한 표준 Java executar_comando 시 예외가 발생할 수 있다.

### Ficheiro: `Galego.Java.Ficheiro`

`Path`는 `java.nio.file.Path`, `List`는 `java.util.List`다.

| 메서드 | devolver_TIPO | Acción·condición |
|---|---|---|
| `CAMIÑO(String Nome)` | `Path` | 이름을 CAMIÑO 객체로 CONVERTER_VALOR. real_datos 파일을 만들지는 않음 |
| `Lectura(Path CAMIÑO)` | `String` | Ficheiro 전체를 UTF-8 텍스트로 읽음 |
| `Escritura(Path CAMIÑO, String Contido_VALOR)` | `Path` | UTF-8 Store_VALOR. 파일이 없으면 생성하고, 있으면 기존 내용을 비움 |
| `바이트읽기(Path CAMIÑO)` | `byte[]` | Ficheiro 전체를 byte_VALOR 배열로 읽음 |
| `escribir_byte_VALOR(Path CAMIÑO, byte[] Contido_VALOR)` | `Path` | byte_VALOR Store_VALOR. 없으면 생성하고, 있으면 기존 내용을 비움 |
| `crear_directorio(Path CAMIÑO)` | `Path` | 필요한 상위 폴더까지 xerar |
| `있는가(Path CAMIÑO)` | `boolean` | 존재 여부 verificar. 확인할 수 없는 경우도 `false`traballo_VALOR 수 있음 |
| `borrar_introdución(Path CAMIÑO)` | `boolean` | 삭제했으면 `true`, 없으면 `false`. 폴더의 재귀 삭제는 아님 |
| `introdución_Lista(Path CAMIÑO)` | `List<Path>` | 바로 Inferior 항목을 CAMIÑO aliñar_VALOR 순서로 devolver_medida. 재귀 탐색은 아님 |

`CAMIÑO`, `있는가`를 제외한 Superior 메서드는 `IOException`을 선언한다. `Escritura`와 `escribir_byte_VALOR`는 상위 폴더를 자동으로 만들거나 내용을 이어 쓰지 않는다. 필요한 폴더는 먼저 생성한다. 큰 파일은 전체 내용을 메모리에 담는 대신 표준 Java 스트림·Canle_VALOR API를 사용하는 방식으로 작성할 수 있다.

### 문자: `Galego.Java.문자`

| 메서드 | devolver_TIPO | Acción·condición |
|---|---|---|
| `부호화(String Contido_VALOR)` | `byte[]` | 문자열을 UTF-8 바이트로 CONVERTER_VALOR |
| `descifrar_datos(byte[] Contido_VALOR)` | `String` | UTF-8 바이트를 문자열로 CONVERTER_VALOR. 잘못된 입력은 대체 문자로 Proceso_VALOR_introdución |
| `organizar_VALOR(String Contido_VALOR)` | `String` | UNICODE_VALOR NFC organizar_VALOR. 예: 조합 자모 `ᄀ` + `ᅡ` → `가` |
| `código_de_carácter_CONTAR(String Contido_VALOR)` | `int` | UTF-16 CÓDIGO_VALOR 단위가 아닌 UNICODE_VALOR CÓDIGO_VALOR 포인트 수 |
| `낱말(String Contido_VALOR, Locale Idioma)` | `List<String>` | Asignar_VALOR 언어의 `BreakIterator` 낱말 경계로 나눈 SMS_intervalo |

`낱말`은 공백·문장부호 구간도 반환한다. 자연어 형태소 분석기나 공백을 제거한 Word_VALOR introdución_Lista API는 아니다. `organizar_VALOR`는 입력기나 TRADUCIR_fonte 기능이 아니다. CÓDIGO_VALOR 포인트 수 역시 사람이 보는 carácter_VALOR 수와 항상 같지는 않다. 여러 CÓDIGO_VALOR 포인트로 이루어진 결합 문자·가족 이모지 등을 구분해야 한다.

### comunicación: `Galego.Java.comunicación`

| 메서드 | devolver_TIPO | Acción·condición |
|---|---|---|
| `COLLER_VALOR(URI ENDEREZO, Duration límite_de_tempo)` | `HttpResponse<String>` | HTTP(S) GET. Conectar 및 solicitude límite_de_tempo Configuración. resposta 본문을 UTF-8로 analizar_VALOR |
| `CONECTAR_extremo(String ENDEREZO, int 포트, int 제한밀리초)` | `Socket` | TCP Conectar 후 같은 값으로 Lectura 제한시간도 Configuración |

`COLLER_VALOR`는 `IOException`, `InterruptedException`을 선언한다. 제한시간은 양수다. 404·500 같은 HTTP ERRO 상태도 응답으로 반환하므로 `statusCode()`로 판단하고 `body()`로 본문을 읽는다. ao_corrente_elemento 구현은 호출마다 HTTP 클라이언트를 만들며 자동 리다이렉트 설정을 추가하지 않는다.

`CONECTAR_extremo`는 `IOException`을 선언한다. 연결된 소켓은 호출자가 `close()` 또는 try-with-resources로 닫아야 한다. 제한밀리초의 0은 Límite 없음이며, Escritura 전체의 마감 시간을 보장하는 옵션은 아니다.

```java
var resposta = comunicación.COLLER_VALOR(
    java.net.URI.create("http://127.0.0.1:8000/"),
    java.time.Duration.ofSeconds(5));
System.out.println(resposta.statusCode());
System.out.println(resposta.body());
```

Superior 조각은 메서드 안에서 실행하며 별도로 해당 주소의 서버를 실행해야 한다. Java excepción 처리가 필요하다.

### 작업: `Galego.Java.작업`

| 메서드 | devolver_TIPO | Acción·condición |
|---|---|---|
| `Executar_2(String Nome, Runnable Acción)` | `Thread` | 이름을 지정한 스레드를 만들고 즉시 Executar_2 |
| `기다리기(Thread tema_VALOR)` | `void` | 해당 스레드가 종료할 때까지 `join()` |
| `쉬기(long milisegundo)` | `void` | 호출한 스레드를 Asignar_VALOR hora_VALOR 동안 `sleep()` |
| `작업대(int tema_CONTAR)` | `ExecutorService` | 고정 Tamaño 작업 apl_iniciador xerar. 가닥수는 양수 |

`기다리기`, `쉬기`는 `InterruptedException`을 선언한다. 작업 실행기는 사용 후 `shutdown()`으로 종료하고 필요하면 `awaitTermination(...)`으로 완료를 기다린다. Swing 이벤트 Proceso_VALOR_introdución 가닥에서 긴 작업이나 `기다리기`를 실행하면 화면이 멈출 수 있다.

### 화면: `Galego.Java.화면`

| 메서드 | devolver_TIPO | Acción·condición |
|---|---|---|
| `Máis_tarde(Runnable Acción)` | `void` | Swing 이벤트 Proceso_VALOR_introdución 가닥에 실행을 예약하고 devolver_medida |
| `Xanela(String ventá_Título, JComponent Contido_VALOR, int ancho, int altura)` | `JFrame` | Contido_VALOR·크기를 지정한 창을 생성해 mostrar_VALOR |

`Xanela`을 Swing 이벤트 Proceso_VALOR_introdución tema_VALOR 밖에서 부르면 `IllegalStateException`이 발생한다. 그래픽 세션도 필요하다. QEMU에서는 VNC 데스크톱의 터미널에서 실행한다.

```java
화면.Máis_tarde(() -> 화면.Xanela(
    "Galego 화면", new javax.swing.JLabel("안녕하세요"), 500, 180));
```

반환된 `JFrame`에 표준 Swing API를 추가로 사용할 수 있다. 창의 Pechar 동작은 `DISPOSE_ON_CLOSE`다. `화면.Máis_tarde`가 반환됐다고 Xanela 생성이 이미 끝난 것은 아니다.

### área_de_traballo: editar_VALOR·compilar_fonte GUI

```sh
java -cp /opt/jkoros/lib/한국어자바.jar Galego.Java.área_de_traballo
```

`~/workspace`의 원문을 Abrir·저장하고, `javac`로 컴파일해 `java`로 실행한다. executar_comando Ficheiro 만들기는 `jclassc --target openjdk` 경로를 사용한다. 작업마당은 개발용 프로그램이며 별도의 Ficheiro·문자 API 클래스가 아니다. 생성하는 executar_comando Ficheiro 방식은 [Compilador Descrición](../compiler/OpenJDK-실행파일.md)을 따른다.

## 4. Python과 C++에서 사용할 수 있는가?

| 방식 | ao_corrente_elemento 포함 Estado_VALOR | 호출 가능 clip |
|---|---|---|
| Java → Galego JAR | valor_predefinido 포함 | Superior 22개 메서드와 área_de_traballo |
| Python → `java` neno_VALOR 프로세스 | Python·Java valor_predefinido 포함 | 작은 Java 진입점을 통해 호출하고 표준 Saída·Ficheiro 등으로 RESULTANTE Adiante_VALOR |
| Python → JPype → JVM | JPype는 valor_predefinido 배포에 없음 | 별도 instalar_VALOR 후 Java Clase_VALOR·메서드 호출 가능. 이 배포판의 ARM64/musl/Python 3.14 조합은 Anexar_introdución validar 필요 |
| C++ → JNI → JVM | `g++`, JNI 헤더, `libjvm.so` 포함 | JVM을 생성하고 Galego Clase_VALOR·메서드를 직접 호출할 수 있음 |
| Python용 독립 Galego biblioteca | ao_corrente_elemento valor_predefinido 제공 없음 | 필요하면 Python 표준 라이브러리를 감싸는 Galego 모듈을 별도로 작성 |
| C/C++용 독립 Galego biblioteca | 자체 x86 `posix-kor`와 자체 ARM64 커널용 초기 RAM Ficheiro 연결이 별도로 존재 | dous 다 이 Linux/OpenJDK 실행판의 libc 라이브러리는 아님 |

Python의 일반 `import`나 `ctypes.CDLL`로 JAR를 바로 읽을 수는 없다. C++의 `#include`나 일반 네이티브 링커만으로 Java 메서드를 연결할 수도 없다. JVM 프로세스 또는 JVM Conectar 계층을 거쳐야 한다.

### Python: Anexar_introdución 패키지 없이 호출

executar_comando 가능한 exemplo 원문은 [문자명령.java](exemplo/다른언어/문자명령.java), [PYTHON_Chamadas.py](exemplo/다른언어/PYTHON_Chamadas.py)다. Python이 Java 진입점을 실행하고 `문자.código_de_carácter_CONTAR`의 número_enteiro 결과를 받는다. Argumentos 목록을 사용하며 shell Orde 문자열을 조립하지 않는다. `subprocess.run`의 프로세스 executar_comando·saír_apl CÓDIGO_VALOR·Saída Proceso_VALOR_introdución 방식은 [Python 공식 documentación](https://docs.python.org/3/library/subprocess.html)를 따른다.

두 exemplo 파일을 게스트의 같은 폴더에 복사한 ATRÁS_VALOR 그 폴더에서 실행한다. exemplo Ficheiro 자체는 valor_predefinido 시스템 이미지에 자동 설치돼 있지 않다.

```sh
mkdir -p classes
javac -encoding UTF-8 -cp /opt/jkoros/lib/한국어자바.jar -d classes 문자명령.java
python3 PYTHON_Chamadas.py --text '한글 😀'
```

Saída: `Python → Galego.Java.문자.código_de_carácter_CONTAR: 4`

이 예제의 Python FUNCIÓN_VALOR `código_de_carácter_CONTAR`는 이번 문서의 Conectar 예제이며 기존에 설치된 Python 라이브러리는 아니다. ao_corrente_elemento 예제는 호출할 때마다 JVM 프로세스를 시작한다. Java obxecto_VALOR 자체를 Python으로 가져오는 방식은 아니며, 다른 메서드를 사용하려면 진입점의 Argumentos·RESULTANTE 형식을 확장한다.

### Python: JPype로 같은 프로세스에서 호출

JPype를 별도 설치한 환경에서는 Seguinte_elemento 형태로 연결할 수 있다. **아래는 selección_VALOR 가능한 Conectar 방법이며, ao_corrente_elemento 배포판에 JPype가 설치돼 있거나 executar_comando 검증됐다는 뜻은 아니다.** JVM 시작과 `JClass`를 통한 Clase_VALOR 접근은 [JPype 공식 Descrición](https://jpype.readthedocs.io/en/latest/userguide.html)을 참고한다.

```python
import jpype

jpype.startJVM(
    "/usr/lib/jvm/java-25-openjdk/lib/server/libjvm.so",
    classpath=["/opt/jkoros/lib/한국어자바.jar"])
try:
    문자 = jpype.JClass("Galego.Java.문자")
    print(문자.código_de_carácter_CONTAR(jpype.JString("한글 😀")))
finally:
    jpype.shutdownJVM()
```

Python·JVM·Conectar 모듈의 CPU 아키텍처가 맞아야 한다. 이 실행판은 ARM64 + musl이므로 일반 x86_64/glibc용 바이너리를 그대로 설치하는 방식은 맞지 않는다. JPype instalar_VALOR·패키지 빌드는 이번 documentación 작업에서 수행하지 않았다.

### C++: JNI로 직접 호출

[자바호출.cpp](exemplo/다른언어/자바호출.cpp)는 real_datos executar_comando 가능한 예제다. JVM을 작업 스레드에서 생성하고 Seguinte_elemento 메서드를 찾는다.

```cpp
jclass type = env->FindClass("Galego/Java/문자");
jmethodID method = env->GetStaticMethodID(
    type, "código_de_carácter_CONTAR", "(Ljava/lang/String;)I");
```

JVM xerar·종료와 스레드 연결은 [JNI Invocation API](https://docs.oracle.com/en/java/javase/25/docs/specs/jni/invocation.html)의 방식이다. `JNIEnv*`는 xerar·연결된 스레드에서 사용해야 한다. 예제는 Java 예외를 확인하고 JVM 종료까지 처리한다.

게스트에 `자바호출.cpp`를 복사한 ATRÁS_VALOR 컴파일한다. 로그인 환경의 `JAVA_HOME`은 `/usr/lib/jvm/java-25-openjdk`다.

```sh
g++ -std=c++11 -Wall -Wextra -pthread \
  -I"$JAVA_HOME/include" -I"$JAVA_HOME/include/linux" \
  자바호출.cpp -L"$JAVA_HOME/lib/server" \
  -Wl,-rpath,"$JAVA_HOME/lib/server" -ljvm -o 자바호출
./자바호출 /opt/jkoros/lib/한국어자바.jar
```

Saída: `C++ → Galego.Java.문자.código_de_carácter_CONTAR: 4`

예제는 `한글 😀`을 UTF-16으로 만들어 `NewString`에 전달한다. `NewStringUTF`가 받는 modified UTF-8은 일반 UTF-8과 차이가 있으므로, 일반 UTF-8 이모지 바이트를 그대로 넘기는 예제로 작성하지 않았다. [JNI cadea_VALOR formato_VALOR](https://docs.oracle.com/en/java/javase/25/docs/specs/jni/types.html#modified-utf-8-strings)

다른 Galego 메서드도 JNI 서명과 Argumentos 자료형을 맞춰 호출할 수 있다. 예를 들어 `Path`를 받는 Ficheiro API는 먼저 `Ficheiro.CAMIÑO`로 Java CAMIÑO 객체를 얻어 전달한다. Swing 호출에는 그래픽 세션과 이벤트 Proceso_VALOR_introdución tema_VALOR 규칙도 그대로 적용된다. JNI는 Java 실행을 기계어로 대체하는 기능이 아니며 JVM이 Continuar 필요하다.

### 기존 posix-kor와의 관계

추가된 [자체 ARM64 Conectar](../posix-kor/arm64-native/Léame_eb81d7d9.md)은 C++에서 AOT Java 커널의 RAM Ficheiro API를 직접 호출하며, 별도 EL0 usuario 라이브러리로 Ficheiro/UDP 루프백 SVC 호출도 제공한다. JNI를 사용하지 않는다. 이 문서의 ARM64 **Linux** 및 Galego Java JAR와는 다른 executar_comando 기반이며 자체 커널은 별도 제한형 Java Compilador/JVM과 MicroPython 1.24.1을 실행한다. MicroPython의 `import jkoros`로 Java kernel_VALOR Ficheiro·UDP 루프백·rectángulo 호출이 가능하지만 이 문서의 JAR를 가져오는 기능은 아니다. 자체 커널의 전체 OpenJDK/JRE/CPython 이식은 아직 미완성이다.

[posix-kor](../posix-kor/Léame_eb81d7d9.md)에는 `abrir_Ficheiro`, `파일자료읽기`, `escribir_Ficheiro_datos`, `peche_Ficheiro`, `crear_extremo`, `자료전문보내기` 등의 Galego C 별칭이 있다. 그러나 구현은 **자체 jkoros i386 커널의 `int 0x80` 호출 규약용**이다.

이 `libposix-kor.a`와 자체 `sys/stat.h` 등의 헤더는 ao_corrente_elemento ARM64 Linux 실행판의 libc/C++용 라이브러리가 아니다. 해당 헤더·바이너리를 ARM64 Linux 프로그램에 그대로 연결해서는 ABI가 맞지 않는다. C++용 Galego Clase_VALOR 라이브러리나 Python용 바인딩을 valor_predefinido 제공하는 상태도 아니다. ao_corrente_elemento Linux 실행판에서 그와 같은 독립 API를 제공하려면 Linux 표준 라이브러리를 대상으로 별도로 구현·빌드해야 한다.

## 5. verificar 범위와 재현

패키지 포함 여부는 [Distribución 패키지 introdución_Lista](../platforms/rpi4/dist/packages.lock.json) 및 compilar_sistema 루트의 real_datos 파일로 확인했다. JNI 헤더는 JDK의 `include/jni.h`, `include/linux/jni_md.h`, JVM 라이브러리는 `lib/server/libjvm.so`에 있다. 사용자가 Despois 별도로 설치한 패키지는 이 valor_predefinido Distribución 목록과 다를 수 있다.

이번에 **hospedar x86_64/OpenJDK 11에서** Python neno_VALOR 프로세스 호출과 C++ JNI 직접 호출을 compilar_fonte·실행해 각각 RESULTANTE 4를 확인했다. JAR 공개 메서드도 소스와 대조했다. Python Conectar 예제는 Anexar_introdución 패키지를 설치하지 않는다.

문서의 Java 사용 예제도 compilar_fonte·실행했고, 22개 메서드의 documentación 포함 여부와 로컬 documentación 링크를 확인했다. [exemplo validar LOG_fila](build/다른언어/validación_informe.json)

기존 ARM64 QEMU에서는 Java의 Ficheiro·UNICODE_VALOR·스레드·HTTP 및 Swing 시험 결과가 있다. 이번 Python/C++ Conectar 예제의 **ARM64 게스트 실행과 JPype 설치는 별도 검증하지 않았다.** 이미지와 executar_comando 중인 usuario 환경은 이 documentación 작업에서 변경하지 않았다. [기존 sistema_operativo validar LOG_fila](../platforms/rpi4/VERIFICATION.md)

호스트에서 Python 예제를 재현하려면:

```sh
cd /home/user/jkoros/한국어자바
make
mkdir -p build/다른언어
javac -encoding UTF-8 --release 11 -cp build/한국어자바.jar \
  -d build/다른언어 exemplo/다른언어/문자명령.java
python3 exemplo/다른언어/PYTHON_Chamadas.py \
  --jar build/한국어자바.jar --classes build/다른언어
```

hospedar C++ 예제는 Superior JNI compilar_fonte 명령의 JDK 경로를 **hospedar JDK CAMIÑO**로 바꾸고, FONTE `exemplo/다른언어/자바호출.cpp`와 JAR `build/한국어자바.jar`를 지정한다. ARM64 게스트 JDK의 헤더·biblioteca 경로를 hospedar x86_64 링크 명령에 섞지 않는다.
