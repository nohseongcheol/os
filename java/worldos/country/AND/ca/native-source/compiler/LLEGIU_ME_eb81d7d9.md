# Java 네이티브 compilador

OpenJDK propi 소스를 빌드하는 **`--target openjdk-build`**와 propi nucli_VALOR ABI 검사 도구를 추가했다.
이는 공식 javac/C/C++ 도구를 연결하는 별도 경로다. [generar_sistema 방법·real_dades validar·nucli_VALOR 이식 clip](OpenJDK-font_generar_I-자체커널-이식.md)를 참고한다.

x86 직접 변환과 ARM64 C generar 후단은 모두 [기계어미리번역.java](자바도구/기계어미리번역.java)로 구현한다. `sh 미리번역.sh`로 직접 실행하며, [기계어미리번역.py](기계어미리번역.py)와 `compilador.py`는 이전 Ordre·API 및 OpenJDK 도구를 위한 호환 진입점이다. propi Pi4 후단은 freestanding C를 거쳐 AArch64로 만든다. [arm64.py](arm64.py)는 이전 경로와 Python 호출을 위한 호환 진입점이다. FUNCIÓ_VALOR·Variable·generar C 이름의 뜻과 예외는 [Català 명명 LLEGIU_ME_eb81d7d9](../platforms/rpi4-native/명명/LLEGIU_ME_eb81d7d9.md)를 참고한다. [ARM64 generar_sistema·suport_VALOR clip](../platforms/rpi4-native/LLEGIU_ME_eb81d7d9.md)에 Executa_ordre 조건이 있다. 전체 OpenJDK나 일반 Classe_VALOR 실행기는 아니다.

Executa_ordre 시 JVM이 필요 없는 x86 32비트 ELF를 만든다. JDK 11 이상으로 실행하는 Java propi AOT 후단이며, Java 전체를 새로 구현한 컴파일러는 아니다. Java 문법·accés_introducció control_VALOR·TIPUS_VALOR 검사는 JDK의 `javac`에 맡기고, Java 8 Classe_VALOR 파일을 읽어 각 바이트코드를 x86 명령으로 직접 변환한다. C 코드로 우회하거나 바이트코드 해석기를 커널에 넣지 않는다.

```text
Java FONT → javac의 문법·TIPUS_VALOR 검사 → 임시 .class
          → propi x86 변환기 → GNU as/ld → 네이티브 ELF32
```

## 준비와 Executa_ordre

generar_sistema allotjar: Linux, Python 3.6 이상, JDK 11 이상(`javac --release 8`), GNU binutils(`as`, `ld`), Make. 현재 환경의 OpenJDK 11, Python 3.6, binutils 2.30으로 검증했다. extern_VALOR Python 패키지와 네트워크 다운로드는 사용하지 않는다.

```sh
cd /home/user/jkoros/compiler
make
./build/càlcul
echo $?                  # 0이면 exemple 시험 succés

python3 compilador.py --target linux --entry càlcul.Executa_2 \
    -o build/càlcul exemple/càlcul.java

make test
```

`linux` 대상은 Linux의 32비트 Executa_ordre 호환 기능이 필요하다. `int 0x80`을 차단하는 샌드박스에서는 `Bad system call`이 발생할 수 있다. 정상 Linux allotjar 또는 해당 실행을 허용한 시험 환경에서 실행한다. 시험의 비정상 종료를 통과로 처리하지 않는다.

진입점은 `static int Executa_2()` 또는 `static void Executa_2()`처럼 인수가 없어야 한다. `--entry 패키지.Classe_VALOR.FUNCIÓ_VALOR`로 선택한다. `int` 반환값은 Linux 프로세스 Surt_programa 코드가 되며 셸에는 하위 8비트가 보인다. 일반 `main(String[] args)` Executa_ordre 환경이나 표준 E_S 라이브러리는 제공하지 않는다.

`--target kernel`은 부팅 코드와 연결할 재배치 ELF 오브젝트를 생성한다.

```sh
cd /home/user/jkoros
python3 compiler/compilador.py --target kernel --entry nucli.Executa_2 \
    --export kernel_dispatch=체계호출.Procés_VALOR_introducció \
    -o os/build/java.o os/FONT/*.java
```

`--target user`는 jkoros 셸에서 실행할 독립 ELF를 생성한다. `usuari` 클래스의 제한된 native API는 `int 0x80` 시스템 호출로 연결하며 `dispositiu_VALOR` 클래스의 maquinari 직접 접근은 거부한다. usuari ELF는 Linux Executa_ordre Fitxer ABI와 다르므로 호스트에서 실행하지 않는다. generar·registrar_se_introducció 방법은 [usuari Executa_ordre LLEGIU_ME_eb81d7d9](../os/usuari/LLEGIU_ME_eb81d7d9.md)에 있다. `--export 외부기호=Classe_VALOR.FUNCIÓ_VALOR`는 오버로드되지 않은 estàtic_VALOR 함수를 propi 스택 ABI로 노출한다. 커널의 시스템 호출 진입점에 사용한다.

Java 파일은 필요한 클래스들을 한꺼번에 전달한다. Sortida 옆의 `.s`는 생성된 어셈블리, `.json`은 FONT SHA-256 및 네이티브 símbol↔Java FUNCIÓ_VALOR 대응표다. Català 함수명은 원문과 대응표에 보존하고 ELF 내부에는 충돌 방지용 màquina 기호를 쓴다. generar_font·조립·Connecta 중 실패하면 기존 RESULTAT 파일을 덮어쓰지 않는다.

## suport_VALOR clip

- `int`, `boolean`, `byte`, `short`, `char`의 32비트 càlcul 및 TIPUS_VALOR CONVERT_VALOR.
- estàtic_VALOR 필드와 estàtic_VALOR FUNCIÓ_VALOR, 매개변수·반환값, 재귀, 클래스별 지연 초기화와 inicialitzar Cicle_VALOR.
- 조건문, 반복문, 단락 평가, 삼항식, nombre_enter `switch`, 넓은 local_Àmbit Variable 인덱스.
- addició·뺄셈·곱셈·divisió·나머지·bit_VALOR 연산과 moure_VALOR. Java의 오버플로 및 `MIN_VALUE / -1` 동작을 유지한다.
- `int[]` generar·초기값 0·durada_VALOR·Lectura·Escriptura·Referència 비교. 256KiB 고정 MATRIU_VALOR 영역, 널/subíndex_VALOR/Mida/공간 검사.
- cadena_VALOR 리터럴과 `String` Referència, `length()` 및 `charAt()`. 문자열은 UTF-16 CODI_VALOR 단위로 저장하고 같은 리터럴은 공유한다. NUL 및 대리쌍도 시험한다.
- Català Classe_VALOR·FUNCIÓ_VALOR·Variable·Fitxer Nom.

`new Object`, 인스턴스 camp_VALOR/FUNCIÓ_VALOR, 상속/인터페이스, `long/float/double` Executa_ordre cirurgia_VALOR, `int[]` 이외 MATRIU_VALOR, cadena_VALOR 동적 결합, Java 표준 biblioteca, excepció Procés_VALOR_introducció, 스레드·sincronitzar·GC는 미지원이다. 실행에 필요한 미지원 바이트코드나 extern_VALOR 호출을 발견하면 실패한다. 사용되지 않는 valor_per_defecte 생성자는 Executa_ordre 코드로 만들지 않는다. Java 8 문법이어도 모든 프로그램을 컴파일할 수 있다는 뜻은 아니다.

excepció objecte_VALOR 대신 런타임 s_ha_produït_un_error 번호로 중단한다. Linux와 jkoros usuari 대상에서는 `100 + INDEX`로 종료하고 nucli_VALOR 대상에서는 `JKOROS PANIC INDEX`를 출력하고 정지한다. usuari 프로그램만 종료한 경우 셸은 Continua 실행된다.

| INDEX | 원인 |
| --- | --- |
| 1 | 0으로 divisió_mesura |
| 2 | 널 Referència |
| 3 | MATRIU_VALOR/cadena_VALOR subíndex_VALOR clip 초과 |
| 4 | Negativa MATRIU_VALOR Mida |
| 5 | MATRIU_VALOR 영역 부족 |

MATRIU_VALOR 영역은 증가식 할당이며 회수하지 않는다. 재귀 스택의 frontera 검사도 아직 없으므로 무제한 재귀를 안전하게 처리하는 런타임은 아니다. 특권 nucli_VALOR 및 신뢰할 수 있는 작은 프로그램용 초기 구현이다.

## native 경계와 ABI

nucli_VALOR 대상에서는 `os/FONT/dispositiu_VALOR.java`, usuari 대상에서는 `os/usuari/declaració/usuari.java`의 정확한 함수명·서술만 허용한다. 임의의 `native` 함수와 Linux/usuari 대상의 maquinari 접근은 거부한다. Java 인수를 왼쪽부터 32비트 한 칸씩 스택에 놓으며, 반환값은 EAX, EBP/ESP 이외 레지스터는 호출자가 보존한다고 가정하지 않는다. C의 cdecl/JNI ABI가 아니므로 C 함수와 바로 연결하면 안 된다.

Java FONT 또는 `.class` 입력을 받는다. 전체 JVM 바이트코드 검증기는 제공하지 않는다. 어노테이션 처리는 비활성화하고 비어 있는 Classe_VALOR Camí/FONT 경로에서 명시한 소스만 컴파일한다.

## 검증과 implementació 근거

`시험/test_compiler.py`의 14개 시험에는 네이티브 ELF와 OpenJDK의 cirurgia_VALOR RESULTAT 대조, Classe_VALOR inicialitzar, nombre_enter 극값, cadena_VALOR/MATRIU_VALOR, 재귀·switch·wide, 런타임 오류와 미지원 기능 rebutjar_VALOR, error_VALOR 시 Sortida 보존, usuari ELF/permís_VALOR frontera 및 내보내기 검증이 포함된다. 이것은 Java 전체 적합성 시험은 아니다.

Ordre 의미와 Classe_VALOR Fitxer 형식은 Oracle의 [JVM Ordre 명세](https://docs.oracle.com/javase/specs/jvms/se11/html/jvms-6.html), [Classe_VALOR Fitxer 명세](https://docs.oracle.com/javase/specs/jvms/se11/html/jvms-4.html)를 참고했다.
