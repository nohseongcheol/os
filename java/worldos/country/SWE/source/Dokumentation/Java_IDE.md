# jkoros 안에서 Java kompilera_källa·köra_kommando

이 문서의 maskinstart·Shell·Store_värde 명령은 **x86 version_värde** 기준이다. 공유 Java kompilerare/JVM은 [eget ARM64 Pi4 version_värde](../platforms/rpi4-native/README.md)에도 연결되어 있다. ARM64에서는 UTF-8 UART indata_värde·한글 filnamn_SMS, `edit`의 단독 `.` Store_värde, 16개 RAM filnamn, 약 2초 köra_kommando 제한을 사용한다.

`javac FILE.java`와 `java CLASS [ARGS]`를 네이티브 jkoros 셸에서 실행한다. 컴파일러와 JVM은 각각 독립 ELF로 적재되어 ring 3에서 동작한다. 소스를 게스트에서 읽어 verklig_data JVM `.class` 파일을 만들고, 그 파일의 바이트코드를 게스트 JVM이 해석한다. värd kompilera_källa 서버나 Linux 게스트는 사용하지 않는다.

**aktuellt_objekt 구현은 eget 제한형 kompilerare·JVM이다. OpenJDK/JDK 전체를 이식하거나 설치한 것이 아니며 Java SE 호환 환경도 아니다.** 표준 라이브러리는 아래의 일부 호출을 구현한 것이다. `java -version`과 `javac -version`에도 이 범위를 표시한다. 일반 JAR, Maven/Gradle, 임의의 Java app_f5044b9b 실행은 아직 지원하지 않는다.

## 바로 köra_kommando

호스트에서:

```sh
cd /home/user/jkoros
make iso
make run
```

게스트에서:

```text
jkoros> javac -version
jkoros> java -version
jkoros> ls
jkoros> cat Hello.java
jkoros> javac Hello.java
Compiled: Hello.class (JVM class version 49)
Exit: 0
jkoros> java Hello
Hello from jkoros JVM!
55
Exit: 0
```

ISO는 `os/build/kernel.iso`다. 기존 VirtualBox 실행기도 같은 ISO를 사용한다. köra_kommando 중이거나 저장된 VM에는 새 ISO가 자동 반영되지 않는다. 새 maskinstart 절차는 [VirtualBox köra_kommando VIKTIGT_eb81d7d9](StartMedVirtualBox.md)를 따른다. 이 변경의 Java 자동 시험은 QEMU에서 수행했다.

## 직접 작성

`edit`는 filnamn 전체를 새 내용으로 작성한다. 기존 내용의 inmatningsrad ändring_värde 기능은 아니다. `.save`로 저장하고 `.cancel`로 취소한다.

```text
jkoros> edit Demo.java
...> public class Demo {
...>  public static int square(int n) { return n * n; }
...>  public static void main(String[] args) {
...>   int n = Integer.parseInt(args[0]);
...>   System.out.println("square=" + square(n));
...>  }
...> }
...> .save
jkoros> javac Demo.java
jkoros> java Demo 12
square=144
Exit: 0
```

- `ls`: 파일과 byte_värde nummer visa_värde.
- `cat FILE`: filnamn Innehåll_värde visa_värde. 텍스트 소스에 사용한다.
- `rm FILE`: Minne_data filnamn 삭제.
- `edit FILE`: 전체 내용을 새로 indata_värde. 빈 파일도 저장할 nummer 있다.
- 구문·Typ_värde 검사 fel_värde 시 기존 `.class`는 유지된다. 소스를 고친 BACK_värde 컴파일이 실패했다면 Föregående_objekt köra_kommando 파일이 남아 있으므로 kompilera_källa framgång 여부를 확인한다.

파일은 RAM에서 동작한다. 전용 Store_värde 매체가 없거나 `sync`하지 않은 내용은 재부팅하면 사라진다. `make -C os run-store`로 연결한 매체에는 `sync`로 källa_träd·Kurs_värde·data 파일을 보존할 nummer 있다. maximum 8개, 파일마다 16KiB, filnamn 이름은 ASCII 1~63자다. källa_träd 이름은 `.class` 확장자 ADRESS_område 때문에 maximum 62자다. ändring_värde 입력은 ASCII이고 한 inmatningsrad maximum 128자다. inmatningsrad 또는 filnamn 한도를 넘긴 편집은 `.save`에서 거부하여 기존 파일을 보존한다. kärna_värde/kompilerare/JVM 구현의 Java 식별자는 한국어이며, aktuellt_objekt 게스트 indata_värde Gräns 때문에 användarutrymme exempel 이름은 ASCII로 작성한다.

## extern_värde filnamn 적재

호스트에서 만든 소스나 stöd_värde klipp 안의 `.class`를 maskinstart 이미지에 포함할 nummer 있다. `JAVA_FILES`는 `게스트이름=호스트경로` 목록이다. 아래의 경로는 예시이며 verklig_data 파일의 절대 경로로 바꾼다. 공백 없는 경로를 사용한다.

```sh
# värd JDK로 컴파일한 클래스도 사용할 nummer 있다.
javac --release 8 /tmp/Demo.java
make -C /home/user/jkoros iso \
  JAVA_FILES='Demo.java=/tmp/Demo.java Demo.class=/tmp/Demo.class'
make -C /home/user/jkoros run \
  JAVA_FILES='Demo.java=/tmp/Demo.java Demo.class=/tmp/Demo.class'
```

새 maskinstart 후 `java Demo 12`를 실행한다. 소스만 넣었으면 게스트에서 `javac Demo.java`부터 실행한다. `JAVA_FILES`를 생략한 Nästa_objekt 빌드에서는 Lägga_till_post 파일을 포함하지 않는다. filnamn Innehåll_värde 변경과 post_ange 제거도 Nästa_objekt 빌드에 반영된다. 원본 värd 파일에는 쓰지 않는다. standardvärde `Hello.java`까지 합해 8개이며, 같은 이름을 명시하면 standardvärde 예제를 대체한다. 새 `.class`를 저장할 빈 슬롯도 남겨 둔다.

`--release 8`은 Kurs_värde filnamn 버전을 맞추는 옵션이다. 사용하는 문법·바이트코드·라이브러리도 Underkant stöd_värde klipp 안에 있어야 한다.

## stöd_värde klipp

| 기능 | 게스트 javac | 게스트 JVM |
| --- | --- | --- |
| Kurs_värde | 패키지 없는 단일 Kurs_värde, statisk_värde FUNKTION_värde, 재귀, argument/Retur_KR | 실행마다 단일 Kurs_värde 적재, public static main(String[]) |
| standardvärde värde | int, boolean, char, String, main의 String[] argument | heltal·referens operand_Stack, String, int[], String[], 내부 StringBuilder |
| utdrag_värde | 초기값 있는 lokal_scope deklaration, uppgift_värde, `+=`, `-=`, `*=`, `/=`, `%=`, 후위 ++/--, 블록, if/else, while, for, return | 해당 heltal·referens 바이트코드와 villkor gren |
| uttryck_värde | 십진 heltal, UTF-8 소스의 sträng_värde/문자, + - * / %, 비교, ==/!=, !/&&/\|\|, sträng_värde 결합 | heltal åtgärd_värde·bit_värde åtgärd_värde·Typ_värde KONVERTERA_värde, 단락 평가, MATRIS_värde ansluta_post |
| filnamn | FileInputStream(String), FileOutputStream(String[, boolean]), read()/write(int)/close() | verklig_data kärna_värde 파일서술자와 Anslut, generera·rensa_Innehåll·이어쓰기·EOF |
| utmatningsposition | System.out.print/println: int/boolean/char/String, println() | 동일 |
| sträng_värde/argument | String.length(), args.length, args[index], Integer.parseInt | 추가로 String.charAt(), sträng_värde 상수의 modified UTF-8 해독 |

선언은 지원하는 문법만 허용한다. 여러 변수를 한 선언에 나열하기, 초기값 없는 lokal_scope deklaration, 오버로드, 임의 Typ_värde KONVERTERA_värde, MATRIS_värde generera källfil, 8/16진 리터럴, Unicode källa_träd 이스케이프 등은 미지원이다. `char`는 문자 리터럴로 초기화하며 일반 JDK의 모든 konstant_värde 축소 변환을 구현하지 않는다. extern_värde `.class`의 `int[]` generera/Läs/쓰기는 지원하므로 värd `javac --release 8`로 만든 MATRIS_värde 예제는 실행할 nummer 있다.

objekt_värde fältvärde·일반 objekt_värde generera·상속·인터페이스·여러 Kurs_värde Anslut, long/float/double, fel_31f743d2 Process_värde_post, 스레드·모니터, 리플렉션, JNI, JIT, GC, Överkant 표에 없는 `java.io`와 `java.nio`/`java.net` 일반 API, 컬렉션, JAR와 클래스패스는 미지원이다. 런타임 오류는 Java fel_31f743d2 객체를 던지지 않고 진단 후 aktuellt_objekt 프로그램을 종료한다. 객체와 sträng_värde Store_värde 공간은 köra_kommando Utgång_app 시 användarutrymme område_värde_0e9a97ab 전체와 함께 회수한다. 지속 köra_kommando 중 GC는 없다.

## köra_kommando 한도와 fel

| resurs_värde | 한도 |
| --- | --- |
| källa_träd/Kurs_värde filnamn | 각각 16KiB |
| kompilerare | kod_värde 2,047개, generera KOD_värde 4KiB, konstant_värde 풀 4KiB |
| FUNKTION_värde/argument | 클래스당 32함수, 함수당 16인수 |
| JVM konstant_värde | 511개 |
| JVM FUNKTION_värde KOD_värde | 함수당 8KiB |
| JVM 호출/operand_Stack/lokal_scope variabel_värde | 32프레임, 프레임당 operand_Stack 128칸·lokal_scope 128칸 |
| JVM objekt_värde Store_värde ADRESS_område | 8,192개 32비트 fack_post, 헤더 deklarationer 약 32KiB |
| köra_kommando | maximum 500,000 kommando, 기존 커널의 약 3초 CPU köra_kommando 상한도 적용 |

게스트 컴파일러는 버전 49.0 `.class`를 생성하며 JVM은 45.0~52.0 중 stöd_värde 명령으로 구성된 파일을 읽는다. 스택맵을 이용한 완전한 JVM ordlista 검증기를 구현한 것은 아니다. filnamn/attribut_värde längd_värde, konstant_värde referens, kommando·gren 경계를 검사하고, köra_kommando 중 operand_Stack format_värde·lokal_scope starta·MATRIS_värde nedsänkt_text_värde·objekt_värde 참조를 검사한다. användarutrymme 코드의 페이지·maskinvara_port 접근은 기존 ring 3 경계로 보호한다.

일반 성공은 `Exit: 0`, kompilera_källa·JVM 오류는 `Exit: 1`, kommando argument 오류는 `Exit: 2`다. CPU tid_värde 상한은 기존 `Exit: 124`이며, användarutrymme ELF 자체의 CPU/런타임 오류는 기존 Utgång_app 코드를 따른다. fel_värde 후 셸에서 다른 프로그램을 계속 실행할 nummer 있다.

## implementation 위치와 tester

- `os/användarutrymme/Java/자바컴파일러.java`: 게스트 어휘·구문·Typ_värde 검사, konstant_värde 풀 및 바이트코드 generera.
- `os/användarutrymme/Java/자바가상기계.java`: Kurs_värde 적재, operand_Stack·프레임·objekt_värde Store_värde, kommando 해석과 제한된 표준 호출.
- `os/källfil/Minne_filsystem.java`: Minne_data filsystem, ändring_värde, maskinstart filnamn 적재.
- `os/källfil/systemanrop.java`, `compiler/START_användare_app.s`: filnamn/문자 utmatningsposition API와 användarutrymme markör 검사.
- `os/verktyg/자바파일묶기.py`: värd indata_värde filnamn validera·maskinstart grupp_värde generera.

```sh
make test-java
make test
```

`os/tester/자바시험.py`는 ELF/ISO maskinstart, 게스트 kompilera_källa·köra_kommando, användarutrymme indata_värde, 재귀·반복문·heltal 극값·sträng_värde 결합·단락 평가, 재실행, källa_träd fel 후 기존 Kurs_värde 보존, MATRIS_värde/nummer 해독 fel, 무한 sprint_värde Gräns, ändring_värde 넘침과 filnamn 부족을 검사한다. 게스트 generera 클래스의 바이트를 QEMU 메모리에서 꺼내 OpenJDK `java -Xverify:all`로 실행하고 결과를 대조한다. 반대 방향으로 värd OpenJDK의 Kurs_värde, heltal 배열과 한글 상수를 게스트에 적재하며, 손상된 filnamn markör_värde·버전·konstant_värde nummer·gren·스택을 거부하는지도 검사한다. 기록은 `os/build/자바시험.json`에 남는다. 디스크 없는 별도 tester VM만 생성하고 종료한다.

implementation 형식의 참고 data: Oracle [JVM Kurs_värde filnamn 명세](https://docs.oracle.com/javase/specs/jvms/se8/html/jvms-4.html), [JVM kommando 명세](https://docs.oracle.com/javase/specs/jvms/se8/html/jvms-6.html).

## Java filnamn indata_utleverans

[FileDemo.java](../posix-kor/자바예제/FileDemo.java)는 일반 Java 표준 Kurs_värde 이름을 사용한다. 소스를 `edit FileDemo.java`로 입력하거나 `JAVA_FILES`로 maskinstart 이미지에 넣은 BACK_värde `javac FileDemo.java`, `java FileDemo`를 실행한다. 결과는 `65`, `255`, `66`, `-1`, `JAVA FILE IO PASS`다. `write(int)`는 하위 8비트를 쓰고 `read()`는 0~255 또는 EOF -1을 반환한다. standardvärde utmatningsposition 생성자는 내용을 비우고, boolean 인수가 true이면 이어쓴다.

두 스트림과 IOException의 명시적 import, main의 `throws Exception` 또는 `throws IOException` 표기를 허용한다. fel_31f743d2 objekt_värde·try/catch·try-with-resources는 지원하지 않으며 filnamn 오류를 진단하고 프로그램을 종료한다. MATRIS_värde indata_utleverans, InputStream/OutputStream으로의 다형성, Reader/Writer, getFD, 일반 filnamn 메타데이터 API는 아직 없다. close는 열린 서술자를 닫고, 재부팅 보존에는 Shell `sync`가 필요하다. 예제의 filnamn 이름은 aktuellt_objekt 셸과 파일체계에 맞춰 ASCII로 쓴다.

`os/tester/자바파일시험.py`는 verklig_data 게스트 kompilera_källa 결과를 OpenJDK `-Xverify:all`로 försöka_igen_värde 실행해 filnamn 바이트와 출력을 대조한다. 범위와 Store_värde Media_värde 사용법은 [posix-kor VIKTIGT_eb81d7d9](../posix-kor/VIKTIGT_eb81d7d9.md)를 참고한다. 참고한 표준 API는 Oracle [FileOutputStream](https://docs.oracle.com/javase/8/docs/api/java/io/FileOutputStream.html)이다.
