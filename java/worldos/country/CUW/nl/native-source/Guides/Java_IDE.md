# jkoros 안에서 Java compileren_bron·Uitvoeren_opdracht

이 문서의 machineopstart·Shell·Store_WAARDE 명령은 **x86 versie_WAARDE** 기준이다. 공유 Java compiler/JVM은 [Eigen ARM64 Pi4 versie_WAARDE](../platforms/rpi4-native/README.md)에도 연결되어 있다. ARM64에서는 UTF-8 UART invoer_WAARDE·HangulTekst bestandsnaam_sms, `edit`의 단독 `.` Store_WAARDE, 16개 RAM bestand, 약 2초 Uitvoeren_opdracht 제한을 사용한다.

`javac FILE.java`와 `java CLASS [ARGS]`를 네이티브 jkoros 셸에서 실행한다. 컴파일러와 JVM은 각각 독립 ELF로 적재되어 ring 3에서 동작한다. 소스를 게스트에서 읽어 werkelijk_gegevens JVM `.class` 파일을 만들고, 그 파일의 바이트코드를 게스트 JVM이 해석한다. host compileren_bron 서버나 Linux 게스트는 사용하지 않는다.

**actueel_item 구현은 Eigen 제한형 compiler·JVM이다. OpenJDK/JDK 전체를 이식하거나 설치한 것이 아니며 Java SE 호환 환경도 아니다.** 표준 라이브러리는 아래의 일부 호출을 구현한 것이다. `java -version`과 `javac -version`에도 이 범위를 표시한다. 일반 JAR, Maven/Gradle, 임의의 Java app_f5044b9b 실행은 아직 지원하지 않는다.

## 바로 Uitvoeren_opdracht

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

ISO는 `os/build/kernel.iso`derdeOperand. 기존 VirtualBox 실행기도 같은 ISO를 사용한다. Uitvoeren_opdracht 중이거나 저장된 VM에는 새 ISO가 자동 반영되지 않는다. 새 machineopstart 절차는 [VirtualBox Uitvoeren_opdracht LEESMIJ_eb81d7d9](StartenMetVirtualBox.md)를 따른다. 이 변경의 Java 자동 시험은 QEMU에서 수행했다.

## 직접 작성

`edit`는 bestand 전체를 새 내용으로 작성한다. 기존 내용의 invoerregel Bewerk_WAARDE 기능은 아니다. `.save`로 저장하고 `.cancel`로 취소한다.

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

- `ls`: 파일과 byte_WAARDE nummer weergeven_WAARDE.
- `cat FILE`: bestand Inhoud_WAARDE weergeven_WAARDE. 텍스트 소스에 사용한다.
- `rm FILE`: Geheugen_gegevens bestand 삭제.
- `edit FILE`: 전체 내용을 새로 invoer_WAARDE. 빈 파일도 저장할 nummer 있다.
- 구문·TYPE_WAARDE Controles fout_WAARDE 시 기존 `.class`는 유지된다. 소스를 고친 BACK_WAARDE 컴파일이 실패했다면 Vorige_item Uitvoeren_opdracht 파일이 남아 있으므로 compileren_bron succes 여부를 확인한다.

파일은 RAM에서 동작한다. 전용 Store_WAARDE 매체가 없거나 `sync`하지 않은 내용은 재부팅하면 사라진다. `make -C os run-store`로 연결한 매체에는 `sync`로 bron_structuur·les_WAARDE·gegevens 파일을 보존할 nummer 있다. maximum 8개, 파일마다 16KiB, bestand 이름은 ASCII 1~63자다. bron_structuur 이름은 `.class` 확장자 ADRES_regio 때문에 maximum 62자다. Bewerk_WAARDE 입력은 ASCII이고 한 invoerregel maximum 128자다. invoerregel 또는 bestand 한도를 넘긴 편집은 `.save`에서 거부하여 기존 파일을 보존한다. kernel_WAARDE/compiler/JVM 구현의 Java 식별자는 한국어이며, actueel_item 게스트 invoer_WAARDE limietwaarde 때문에 gebruikersruimte voorbeeld 이름은 ASCII로 작성한다.

## extern_WAARDE bestand 적재

호스트에서 만든 소스나 steun_WAARDE clip 안의 `.class`를 machineopstart 이미지에 포함할 nummer 있다. `JAVA_FILES`는 `게스트이름=호스트경로` 목록이다. 아래의 경로는 예시이며 werkelijk_gegevens 파일의 절대 경로로 바꾼다. 공백 없는 경로를 사용한다.

```sh
# host JDK로 컴파일한 클래스도 사용할 nummer 있다.
javac --release 8 /tmp/Demo.java
make -C /home/user/jkoros iso \
  JAVA_FILES='Demo.java=/tmp/Demo.java Demo.class=/tmp/Demo.class'
make -C /home/user/jkoros run \
  JAVA_FILES='Demo.java=/tmp/Demo.java Demo.class=/tmp/Demo.class'
```

새 machineopstart toestandErna `java Demo 12`를 실행한다. 소스만 넣었으면 게스트에서 `javac Demo.java`부터 실행한다. `JAVA_FILES`를 생략한 Volgende_item 빌드에서는 toevoegen_invoer 파일을 포함하지 않는다. bestand Inhoud_WAARDE 변경과 invoer_Lijst_f07b3200 제거도 Volgende_item 빌드에 반영된다. origineel host 파일에는 쓰지 않는다. standaardwaarde `Hello.java`totAan 합해 8개이며, 같은 이름을 명시하면 standaardwaarde 예제를 대체한다. 새 `.class`를 저장할 빈 슬롯도 남겨 둔다.

`--release 8`은 les_WAARDE bestand 버전을 맞추는 옵션이다. 사용하는 문법·bytecodeInstructies·라이브러리도 bodemwaarde steun_WAARDE clip 안에 있어야 한다.

## steun_WAARDE clip

| 기능 | 게스트 javac | 게스트 JVM |
| --- | --- | --- |
| les_WAARDE | 패키지 없는 단일 les_WAARDE, statisch_WAARDE FUNCTIE_WAARDE, 재귀, argumenten/Retour_HR | 실행마다 단일 les_WAARDE 적재, public static main(String[]) |
| standaardwaarde WAARDE | int, boolean, char, String, main의 String[] argumenten | geheel_getal·verwijzen operand_stack, String, int[], String[], 내부 StringBuilder |
| overzicht_WAARDE | beginwaarde 있는 lokaal_scope aangifte, lab_WAARDE, `+=`, `-=`, `*=`, `/=`, `%=`, 후위 ++/--, 블록, if/else, while, for, return | 해당 geheel_getal·verwijzen 바이트코드와 toestand branch |
| expressie_WAARDE | 십진 geheel_getal, UTF-8 소스의 tekenreeks_WAARDE/Tekens, + - * / %, 비교, ==/!=, !/&&/\|\|, tekenreeks_WAARDE combineerWaarden | geheel_getal operatie_WAARDE·bit_WAARDE operatie_WAARDE·TYPE_WAARDE CONVERTEREN_WAARDE, 단락 평가, MATRIX_WAARDE toegang_invoer |
| bestand | FileInputStream(String), FileOutputStream(String[, boolean]), read()/write(int)/close() | werkelijk_gegevens kernel_WAARDE 파일서술자와 Verbinden, genereren·wissen_Inhoud·voegVervolgToe·EOF |
| tekstuitvoer | System.out.print/println: int/boolean/char/String, println() | 동일 |
| tekenreeks_WAARDE/argumenten | String.length(), args.length, args[index], Integer.parseInt | 추가로 String.charAt(), tekenreeks_WAARDE 상수의 modified UTF-8 해독 |

선언은 지원하는 문법만 허용한다. 여러 변수를 한 선언에 나열하기, beginwaarde 없는 lokaal_scope aangifte, 오버로드, 임의 TYPE_WAARDE CONVERTEREN_WAARDE, MATRIX_WAARDE genereren broncode, 8/16진 리터럴, Unicode bron_structuur 이스케이프 등은 미지원이다. `char`는 Tekens 리터럴로 초기화하며 일반 JDK의 모든 constante_WAARDE 축소 변환을 구현하지 않는다. extern_WAARDE `.class`의 `int[]` genereren/Lezen/쓰기는 지원하므로 host `javac --release 8`로 만든 MATRIX_WAARDE 예제는 실행할 nummer 있다.

object_WAARDE veldwaarde·일반 object_WAARDE genereren·상속·인터페이스·여러 les_WAARDE Verbinden, long/float/double, uitzondering Proces_WAARDE_invoer, 스레드·모니터, 리플렉션, JNI, JIT, GC, bovenwaarde 표에 없는 `java.io`와 `java.nio`/`java.net` 일반 API, 컬렉션, JAR와 클래스패스는 미지원이다. 런타임 오류는 Java uitzondering 객체를 던지지 않고 diagnostischeWaarde toestandErna actueel_item 프로그램을 종료한다. 객체와 tekenreeks_WAARDE Store_WAARDE 공간은 Uitvoeren_opdracht Einde_app 시 gebruikersruimte regio_WAARDE 전체와 함께 회수한다. 지속 Uitvoeren_opdracht 중 GC는 없다.

## Uitvoeren_opdracht 한도와 fout

| bron_WAARDE | capaciteitslimiet |
| --- | --- |
| bron_structuur/les_WAARDE bestand | 각각 16KiB |
| compiler | token_WAARDE 2,047개, genereren CODE_WAARDE 4KiB, constante_WAARDE 풀 4KiB |
| FUNCTIE_WAARDE/argumenten | 클래스당 32함수, 함수당 16인수 |
| JVM constante_WAARDE | 511개 |
| JVM FUNCTIE_WAARDE CODE_WAARDE | 함수당 8KiB |
| JVM roepAan/operand_stack/lokaal_scope variabele_WAARDE | 32프레임, 프레임당 operand_stack 128칸·lokaal_scope 128칸 |
| JVM object_WAARDE Store_WAARDE ADRES_regio | 8,192개 32비트 sleuf_invoer, 헤더 declaraties 약 32KiB |
| Uitvoeren_opdracht | maximum 500,000 opdracht, 기존 커널의 약 3초 CPU Uitvoeren_opdracht 상한도 적용 |

게스트 컴파일러는 버전 49.0 `.class`를 생성하며 JVM은 45.0~52.0 중 steun_WAARDE 명령으로 구성된 파일을 읽는다. 스택맵을 이용한 완전한 JVM woordenlijst 검증기를 구현한 것은 아니다. bestand/kenmerkwaarde tijdsduur_WAARDE, constante_WAARDE verwijzen, opdracht·branch 경계를 검사하고, Uitvoeren_opdracht 중 operand_stack opmaak_WAARDE·lokaal_scope initialiseren·MATRIX_WAARDE subscript_WAARDE·object_WAARDE 참조를 검사한다. gebruikersruimte 코드의 페이지·hardware_poort 접근은 기존 ring 3 경계로 보호한다.

일반 성공은 `Exit: 0`, compileren_bron·JVM 오류는 `Exit: 1`, opdracht argumenten 오류는 `Exit: 2`derdeOperand. CPU TIJD_WAARDE 상한은 기존 `Exit: 124`이며, gebruikersruimte ELF 자체의 CPU/런타임 오류는 기존 Einde_app 코드를 따른다. fout_WAARDE toestandErna 셸에서 다른 프로그램을 gaDoorMetVerwerking 실행할 nummer 있다.

## implementatie 위치와 tests

- `os/gebruikersruimte/Javataal/JavaCompiler.java`: 게스트 어휘·구문·TYPE_WAARDE Controles, constante_WAARDE 풀 및 bytecodeInstructies genereren.
- `os/gebruikersruimte/Javataal/JavaMachine.java`: les_WAARDE 적재, operand_stack·프레임·object_WAARDE Store_WAARDE, opdracht 해석과 제한된 표준 roepAan.
- `os/broncode/Geheugen_bestandssysteem.java`: Geheugen_gegevens bestandssysteem, Bewerk_WAARDE, machineopstart bestand 적재.
- `os/broncode/systeemaanroep.java`, `compiler/START_gebruiker_app.s`: bestand/Tekens tekstuitvoer API와 gebruikersruimte wijzer Controles.
- `os/hulpmiddelen/bundelJavaBestanden.py`: host invoer_WAARDE bestand valideren·machineopstart Groep_WAARDE genereren.

```sh
make test-java
make test
```

`os/tests/testJava.py`는 ELF/ISO machineopstart, 게스트 compileren_bron·Uitvoeren_opdracht, gebruikersruimte invoer_WAARDE, 재귀·반복문·geheel_getal 극값·tekenreeks_WAARDE combineerWaarden·단락 평가, 재실행, bron_structuur fout toestandErna 기존 les_WAARDE 보존, MATRIX_WAARDE/nummer 해독 fout, 무한 sprint_WAARDE limietwaarde, Bewerk_WAARDE 넘침과 bestand 부족을 검사한다. 게스트 genereren 클래스의 바이트를 QEMU 메모리에서 꺼내 OpenJDK `java -Xverify:all`로 실행하고 결과를 대조한다. 반대 방향으로 host OpenJDK의 les_WAARDE, geheel_getal 배열과 HangulTekst 상수를 게스트에 적재하며, 손상된 bestand markering_WAARDE·버전·constante_WAARDE nummer·branch·스택을 거부하는지도 검사한다. 기록은 `os/build/testJava.json`에 남는다. 디스크 없는 별도 tests VM만 생성하고 종료한다.

implementatie 형식의 참고 gegevens: Oracle [JVM les_WAARDE bestand specificatie](https://docs.oracle.com/javase/specs/jvms/se8/html/jvms-4.html), [JVM opdracht specificatie](https://docs.oracle.com/javase/specs/jvms/se8/html/jvms-6.html).

## Java bestand I_O

[FileDemo.java](../posix-kor/JavaVoorbeeld/FileDemo.java)는 일반 Java 표준 les_WAARDE 이름을 사용한다. 소스를 `edit FileDemo.java`로 입력하거나 `JAVA_FILES`로 machineopstart 이미지에 넣은 BACK_WAARDE `javac FileDemo.java`, `java FileDemo`를 실행한다. 결과는 `65`, `255`, `66`, `-1`, `JAVA FILE IO PASS`derdeOperand. `write(int)`는 하위 8비트를 쓰고 `read()`는 0~255 또는 EOF -1을 반환한다. standaardwaarde tekstuitvoer 생성자는 내용을 비우고, boolean 인수가 true이면 이어쓴다.

두 스트림과 IOException의 명시적 import, main의 `throws Exception` 또는 `throws IOException` 표기를 허용한다. uitzondering object_WAARDE·try/catch·try-with-resources는 지원하지 않으며 bestand 오류를 진단하고 프로그램을 종료한다. MATRIX_WAARDE I_O, InputStream/OutputStream으로의 다형성, Reader/Writer, getFD, 일반 bestand 메타데이터 API는 아직 없다. close는 열린 서술자를 닫고, 재부팅 보존에는 Shell `sync`eersteOperand 필요하다. 예제의 bestand 이름은 actueel_item 셸과 파일체계에 맞춰 ASCII로 쓴다.

`os/tests/JavaBestandstest.py`는 werkelijk_gegevens 게스트 compileren_bron 결과를 OpenJDK `-Xverify:all`로 opnieuw_proberen_WAARDE 실행해 bestand 바이트와 출력을 대조한다. 범위와 Store_WAARDE Media_WAARDE 사용법은 [posix-kor LEESMIJ_eb81d7d9](../posix-kor/LEESMIJ_eb81d7d9.md)를 참고한다. 참고한 표준 API는 Oracle [FileOutputStream](https://docs.oracle.com/javase/8/docs/api/java/io/FileOutputStream.html)이다.
