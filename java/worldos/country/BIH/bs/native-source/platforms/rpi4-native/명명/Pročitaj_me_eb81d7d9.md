# 자체 커널과 번역기의 한국어 Naziv

대상은 `platforms/rpi4-native`의 자체 Java jezgro_VALUE, korisnik JVM, C mašina Spoji_se,
TCP/UDP·FTP, C 번역기 이식부, MicroPython 이식부, verzija_sistem·Izvrši_komanda·시험 도구다.
`golang/worldos/zemlja/KOR/IZVOR`의 원칙처럼 기능을 먼저 구분하고 이름을 정한다.
x86 Java 커널과 공용 x86·ARM64 미리 번역기의 자체 선언도 명명 검사에 포함한다.
Linux 실행판의 organizator Alati, OpenJDK 보조 Alati 및 iz_eksternog_izvora_VALUE 배포 izvor_stablo 전체를
한국어로 다시 작성했다는 뜻은 아니다.

## 명명 원칙과 말의 근거

- 명사는 자료의 역할을 나타낸다: `fajl_hvatište`, `peer_broj_priključka`, `동적기억공간`, `tastatura`.
- 함수는 행위를 나타낸다: `Čitaj`, `Piši`, `Otvori`, `Zatvori`, `망주소묶기`, `niz_program`.
- TCP의 이어진 bajt_VALUE 흐름과 UDP의 경계 있는 자료를 `veza`와 `전문통로`로 구별한다.
- 짧은 영어 변수도 쓰임에 따라 `dužina_VALUE`, `podaci_položaj`, `LOOKUP_INDEX`, `반환값`으로 풀어 쓴다.
  순번·임시 산술값처럼 여러 역할에 재사용되는 변수는 `순번`, `첫째값`, `SECOND_VALUE`으로 구별한다.
- 이름이 같아도 iz_eksternog_izvora_VALUE 구조체의 필드와 자체 변수는 별도로 분석한다.

`kanal_unos(通路)`는 이동이나 교류가 이루어지는 길이라는 기존 의미를 Komunikacija 연결에
적용했다. `port_VALUE(窓口)`의 주고받는 접점이라는 의미를 연결을 받는 곳에 적용했다.
이는 국립국어원 한국어기초사전의 [kanal_unos](https://krdict.korean.go.kr/kor/dicSearch/SearchView?ParaWordNo=49310),
[port_VALUE](https://krdict.korean.go.kr/kor/dicSearch/SearchView?ParaWordNo=24898)의 뜻에 근거한다.

`전문(電文)`은 전보에 담는 글이라는 기존 Komunikacija 어휘에서 가져와, UDP 자료의
경계가 보존된다는 특징을 드러내는 데 쓴다. 근거는
[한국어기초사전 전문](https://krdict.korean.go.kr/eng/dicSearch/SearchView?ParaWordNo=74335)이다.
`tok_VALUE`, `nit_VALUE`, `쌓임`은 우리말의 움직임·이어짐·쌓이는 모양을 빌린 표현이다.
`입력흐름`, `작업가닥`, `snop_Pohrana` 같은 복합 이름은 이 프로젝트의 기능별 조어다.
이 rječnik 근거를 특정 중세 문헌의 최초 출현이나 공인 전산 번역으로 확대하지 않는다.
공인 표준 Prevedi_izvor·국어사 전문 감수를 마쳤다는 뜻도 아니다.

| 기능 | 채택한 Naziv | 이유 |
|---|---|---|
| TCP Socket | veza | 상대와 연결되어 redoslijed_VALUE 있는 바이트를 주고받음 |
| ServerSocket | 수신창구 | 새 연결이 들어오는 접점 |
| DatagramSocket | 전문통로 | 각 자료의 경계를 보존하는 Komunikacija |
| InputStream / OutputStream | 입력흐름 / 출력흐름 | 들어오고 나가는 바이트의 redoslijed_VALUE |
| heap / stack | 동적기억공간 / snop_Pohrana | dodijeliti_Pohrana 방식과 쌓고 꺼내는 구조 |
| thread / keyboard | 작업가닥 / tastatura | 이어지는 실행과 글쇠의 niz_VALUE |
| exception / timeout | izuzetak / čekaj_TIMEOUT_izuzetak | 정상 처리에서 벗어남과 그 구체적 이유 |

## 경로와 대응표

| 구현 | 한국어 Putanja |
|---|---|
| jezgro_VALUE·ljuska·Fajl sloj_VALUE | `IZVOR/*.java` |
| korisnik JVM | `korisnik/Java/자바가상기계.java` |
| ARM64 mašina Spoji_se | `mašina/*.c`, `부팅/` |
| TCP·UDP·FTP | `Mreža_snop/Mreža_snop.c`, `Mreža_snop/fajl_prijenos.c` |
| C 번역기 이식 | `시언어번역기/` |
| MicroPython 이식 | `PYTHON_most/` |
| verzija_sistem·Izvrši_komanda·시험 | `Alati/`, `Create_unos.mk` |
| Java korisnik API | `한국어자바/한국어/자체/` |

[파일이름대응.tsv](파일이름대응.tsv), [자바이름대응.tsv](자바이름대응.tsv),
[시언어이름대응.tsv](시언어이름대응.tsv), [파이썬이름대응.tsv](파이썬이름대응.tsv)에
이전 이름과 바뀐 이름이 있다. C/Java 대응표의 Fajl·위치는 이행 당시 기준이다.
Putanja 이동은 Fajl 대응표를 함께 본다. 기존 `tools/*.py`는 한국어 구현을 호출하는
호환 진입점이며 구현을 두 벌 유지하지 않는다.

## 보존하는 SD Naziv

`public`, `class`, `int`는 예약어다. `String`, `main`, 배열의 `length`는 예약어가 아니다.
trenutno_stavka 다섯 Java 예제는 `Pokreni()`·`실행인수`·한국어 Ekran/nit_VALUE API를 사용해
예약어·리터럴 외의 식별자를 한국어로 작성한다. Ekran/가닥은 표준 객체를
감싸지 않고 자체 JVM에 직접 구현했다. 자세한 계약은 [한국어 Java API](../한국어자바/Pročitaj_me_eb81d7d9.md)를 본다.

표준 javac는 string_VALUE 리터럴에 `java.lang.String`, string_VALUE 결합에 `StringBuilder`
같은 이름을 생성한다. 이들은 한국어 소스에서도 바이트코드에 남을 수 있다.
기존 표준 class를 실행하는 JVM의 대응 string_VALUE, 아직 표준 라이브러리를 쓰는
Komunikacija·Fajl 연결부까지 모두 한국어로 재구현한 것은 아니다. 이름만 일괄 치환하면
서술자·재정의·native 연결이 달라져 호환성이 깨진다.

C 표준 FUNCTION_VALUE·cijeli_broj_TYPE·POSIX ABI, CPU registrirati_VALUE Naziv, 어셈블리 Naredba, 링커 절 Naziv,
TinyCC·lwIP·MicroPython이 요구하는 Postavke 매크로와 헤더 이름도 보존한다.
예: `main`, `memcpy`, `pk_bind`, `mpconfigport.h`, `lwipopts.h`, `stdint.h`.
자체 C 함수의 izvor_stablo 이름은 한국어이며, [기계연결이름.h](기계연결이름.h)가
기존 AOT·어셈블리·SDK에 공개한 mašina 심볼과 연결한다.
Python의 `__init__`, `setUp`, `handle`, 표준 modul_VALUE atribut_VALUE, 명령행 옵션과 JSON 키도
iz_eksternog_izvora_VALUE 계약이다. `build/`, 배포 바이너리 이름과 `/sdk`는 기존 Izvrši_komanda 경로를 유지한다.
iz_eksternog_izvora_VALUE 원본은 `vendor/`에서 이용허락·해시와 함께 관리한다.

## 검사와 재실행

```sh
cd /home/user/jkoros/platforms/rpi4-native
python3 Alati/명명검사.py
make verzija_sistem
make 시험
make test-examples test-ftp test-elf
python3 Alati/Izvrši_komanda.py --desktop --network
```

`Alati/시언어이름분석.py`는 libclang 6으로 C 선언과 참조를 검사한다.
`Alati/*이름반영.py`는 promijeniti_VALUE 전 izvor_stablo·분석표를 필요로 하는 일회성 이행 도구다.
이미 변경된 소스에 다시 적용하여 대응표를 덮어쓰지 않는다.

## C Komunikacija 구조체와 Python GRESKA

C 통신에서 `갈래`는 adresa 체계를 구분하고 `broj_priključka`는 port, `adresa_VALUE`은
IPv4 주소의 32비트 값을 나타낸다. `전문전송규약`은 앞서 설명한 전문(電文)과
slučaj_VALUE(規約)을 결합해 UDP의 기능을 드러낸 프로젝트 이름이다.

| 표준 표현 | 한국어 직접 구현 |
|---|---|
| AF_INET / SOCK_DGRAM / IPPROTO_UDP | enum의 oblak_Porodica / 전문통신 / 전문전송규약 |
| struct pk_sockaddr_in | struct 인터넷통신주소 |
| sin_family / sin_port | adresa_Porodica / broj_priključka |
| sin_addr.s_addr | internetska_adresa.adresa_VALUE |
| OSError / GRESKA.args[0] | sistem_greška / GRESKA.INDEX |

한국어 구조체는 `#define` 치환이나 polje_VALUE 별칭이 아닌 별개 자료형이다.
표준 구조체와 같은 16바이트 배치를 선언하며 jezgro_VALUE SVC에서 bajt_VALUE 복사로
검사한다. `Create_završna_tačka`·`자료전문보내기`와 Fajl 함수는 statični_VALUE 라이브러리에
stvaran_podaci 한국어 이름의 FUNCTION_VALUE 심볼을 갖는다. 기존 pk_* 심볼도 유지한다.
이전 코드에서 한국어 Komunikacija 함수에 pk_sockaddr*를 전달했다면 한국어 구조체로
옮기거나, 표준 구조체와 pk_* 함수의 짝을 유지한다.

Python의 `sistem_greška`는 OSError의 한국어 하위 클래스이며 연결부에서
GRESKA 번호를 보존하여 변환한다. 일반 Python 문법과 iz_eksternog_izvora_VALUE 패키지의 API는 유지한다.

## 직접 GUI 이름의 뜻과 검토 isječak

`실행할일`은 수행할 내용을, `Izvrši`는 그 수행을 나타낸다.
`동작받이`는 동작이 발생했다는 알림을 받는 역할, `동작알림`은 전달되는 사건이다.
`dugme`는 눌러 동작시키는 조작부, `Oznaka`는 Pročitaj_me_eb81d7d9 글의 položaj_INDEX,
`SMS_polje`은 글을 적는 položaj_INDEX, `작업가닥`은 이어지는 Izvrši_komanda 흐름을 뜻한다.
`Izvrši_komanda(實行)`·`radnja(動作)`의 기존 뜻과 `받다`·`알리다`·`nit_VALUE`의 기능을
결합한 프로젝트 이름이다. 새 복합어가 역사 문헌에 그대로 있었다거나
특정 시대에 처음 쓰였다고 주장하지 않는다.

전체 저장소는 `python3 Alati/izvor_recenzija.py`로 검토한다.
결과는 `build/verification/naming/source-review.json`이며 파일별 raspršivanje_fajl,
ASCII 파일명과 Python의 영어 선언 위치를 기록한다.
공용 ARM64·x86 번역기의 구현은 `compiler/자바도구/기계어미리번역.java`로 전환했다. `compiler/기계어미리번역.py`는 호환 진입점이다.
`compiler/arm64.py`는 이전 경로와 `ARM64(...).generate(...)` 호출을 이어 주는
호환 진입점이다. `compiler/classfile.py`, OpenJDK 보조 Alati, Linux verzija_VALUE 도구와
기존 호환 진입점에는 영어 이름이 남아 있다. 따라서 전체 저장소가
예약어 외 100% 한국어라고 판정하지 않는다.
`Alati/명명검사.py --시언어`는 aktivno ARM64 소스의 선언, C 의미 분석,
x86 Java 커널과 공용 번역기의 자체 선언, Java Primjeri 전체 identifikator_VALUE,
ARM64 Python 예제와 직접 GUI/가닥에 표준 래퍼가 없는지를 별도로 검사한다.

## trenutno_stavka 기능을 기준으로 보완한 Naziv

번역은 글자를 음역하는 대신 자료의 역할과 함수의 행동을 구분한다.
동일한 영어 이름도 문맥이 다르면 한국어 이름을 달리 정한다.
Fajl 이름은 주된 기능을 나타내고, FUNCTION_VALUE 이름은 행동을, 변수 이름은 담는 자료를 나타낸다.
예약어, 표준 API 및 iz_eksternog_izvora_VALUE Spoji_se 규약은 따로 기록한다.

| 이전 Naziv | 적용한 Naziv | trenutno_stavka 기능 |
|---|---|---|
| `arm64.py`의 구현 | `compiler/자바도구/기계어미리번역.java` | Java 바이트코드를 독립 실행용 C 원문으로 미리 Prevedi_izvor |
| `ARM64`, `generate` | `기계어번역기`, `generirati` | Prevedi_izvor 상태를 담는 객체와 C IZVOR generirati 행동 |
| `prototype`, `method` | `함수원형`, `metoda_tijelo` | 함수의 format_VALUE 선언과 stvaran_podaci Naredba IZVOR |
| `profile`, `heap_words` | `실행대상`, `동적기억낱말수` | jezgro_VALUE·korisnik 구분과 dodijeliti_Pohrana Memorija_VALUE 공간의 mašina 낱말 수 |
| `pc`, `op` | `komanda_položaj`, `명령번호` | 바이트코드에서의 위치와 수행할 명령의 INDEX |
| `x`, `y`, `w`, `h` | `koordinata_x`, `Y_koordinata`, `영역너비`, `영역높이` | udaljeno_VALUE 화면의 위치와 직사각형 Veličina |
| `p`, `n`, `i`, `j` | `podaci_položaj`, `VALUE`, `순번`, `안쪽순번` | udaljeno_VALUE Ekran podaci·cifra_VALUE·ponavljanje_VALUE položaj_INDEX; 파일별 기능을 확인해 적용 |
| `aot_heap_info`, `__stack_top` | `미리번역기억조회`, `커널쌓임공간끝` | mašina Spoji_se 규약을 유지하면서 자체 소스에서 사용하는 Naziv |
| `앞캐리지` | `앞줄복귀` | 앞서 받은 문자가 줄복귀였는지 기억하여 중복 줄바꿈을 막음 |

[공용번역기이름대응.tsv](공용번역기이름대응.tsv)에 번역기 참조의 stvaran_podaci promijeniti_VALUE 기록을 남겼다.
추가로 보존한 C·POSIX/lwIP/libassh 이름의 이유는
[규격이름근거.json](규격이름근거.json)에 기록한다.
`시언어번역기/번역기.c`는 TinyCC iz_eksternog_izvora_VALUE 원문을 포함하는 Spoji_se 파일로 자체 선언이 없어서
C 자체 선언 분석에서는 제외한다. stvaran_podaci jezgro_VALUE 빌드에서는 계속 컴파일한다.

### 말의 뿌리와 새로운 복합 Naziv

`Memorija_VALUE(記憶)`과 `LOOKUP_INDEX(索引)`은 기존 한자어를 쓴다.
기억은 자료를 간직하는 기능에, 색인은 redoslijed_VALUE 있는 항목을 찾아 지정하는 기능에 적용한다.
rječnik 근거는 국립국어원 한국어기초사전의
[Memorija_VALUE](https://krdict.korean.go.kr/eng/dicSearch/SearchView?ParaWordNo=38812&nation=eng),
[LOOKUP_INDEX](https://krdict.korean.go.kr/kor/dicSearch/SearchView?ParaWordNo=63787)이다.

`snop_Pohrana`, `쌓기`, `POP_VALUE`는 자료를 포개고 마지막 자료부터 꺼내는 Izvrši_komanda 구조를 드러낸다.
`쌓다`의 기존 뜻에 근거한 기능별 조어이며, 사전의
[쌓다](https://krdict.korean.go.kr/kor/dicSearch/SearchView?ParaWordNo=62095)를 참고한다.
`미리번역`은 Izvrši_komanda 전에 번역한다는 기능을 직접 나타낸다.
`mašina_Word`은 처리기의 podaci 단위를 가리키며, 언어의 일반 낱말과 구별하도록 `mašina`를 붙였다.
`기계어미리번역`, `동적기억낱말수` 같은 복합 이름은 trenutno_stavka 기능에 맞게 만든 프로젝트 용어다.
이 복합어가 옛 문헌에 그대로 있었다거나 특정 시대에 처음 나타났다는 뜻은 아니다.
확인되지 않은 중세 형태나 최초 사용 연대는 어원 근거로 적지 않는다.

생성되는 C의 내부 vrsta_podataka·niz_VALUE·FUNCTION_VALUE·lokalni_opseg 변수·ogranak 이름도 한국어로 바꾼다.
직접 한글 식별자를 읽지 못하는 예전 GCC를 위해 호환 API는 같은 한국어 이름을
표준 C 범용 문자 표기로 출력한다. stvaran_podaci ARM64 빌드는 Clang으로 읽을 수 있는 한글 원문을 사용한다.
string_VALUE, C 표준 FUNCTION_VALUE, `java_entry` 같은 공개 Spoji_se 이름은 바꾸지 않는다.

셸의 사용법·문법 GRESKA·Fajl 및 Memorija_VALUE 공간 안내도 한국어로 보완했다.
`READY`, `PASS`, `HEX BEGIN`처럼 시험·Fajl prijenos_VALUE 도구가 읽는 표식,
명령행 옵션과 기존 programska_naredba_VALUE, JVM klasa_VALUE Naziv·Fajl format_VALUE·uređaj_VALUE 이름은 호환 표기로 남는다.
x86 VGA 문자 화면은 한글을 표시하지 못하므로 한국어 문구는 UTF-8 직렬 단말에서 확인한다.
