# oma 커널과 번역기의 suomi Nimi

대상은 `platforms/rpi4-native`의 oma Java ydin_ARVO, käyttäjätila JVM, C kone Yhdistä,
TCP/UDP·FTP, C kääntäjä_työkalu 이식부, MicroPython 이식부, kääntää_Järjestelmä·Suorita_komento·testit 도구다.
`golang/worldos/country_ARVO/KOR/lähdetiedosto`의 원칙처럼 기능을 먼저 구분하고 이름을 정한다.
x86 Java 커널과 공용 x86·ARM64 미리 번역기의 oma 선언도 명명 검사에 포함한다.
Linux 실행판의 isäntä työkalut, OpenJDK 보조 työkalut 및 ulkoinen_ARVO jakelu_ARVO lähde_puu 전체를
한국어로 yrittää_uudelleen_ARVO 작성했다는 뜻은 아니다.

## 명명 원칙과 말의 근거

- 명사는 자료의 역할을 나타낸다: `Tiedosto_kahva`, `vertaissolmu_portin_numero`, `dynaaminen_muisti`, `näppäimistö`.
- 함수는 행위를 나타낸다: `Luku`, `Kirjoitus`, `Avaa`, `Sulje`, `NET_BIND`, `suorittaa_ohjelma`.
- TCP의 이어진 tavu_ARVO 흐름과 UDP의 rajattu_alue_ARVO 있는 자료를 `yhteys`와 `datagrammi_Media`로 구별한다.
- 짧은 영어 변수도 쓰임에 따라 `kesto_ARVO`, `data_toimi`, `HAKU_INDEKSI`, `반환값`으로 풀어 쓴다.
  순번·임시 산술값처럼 여러 역할에 재사용되는 변수는 `순번`, `첫째값`, `SEKUNNIT_ARVO`으로 구별한다.
- 이름이 같아도 ulkoinen_ARVO 구조체의 필드와 oma 변수는 별도로 분석한다.

`Media_merkintä(通路)`는 이동이나 교류가 이루어지는 길이라는 기존 의미를 kommunikaatio 연결에
적용했다. `portti_ARVO(窓口)`의 주고받는 접점이라는 의미를 연결을 받는 곳에 적용했다.
이는 국립국어원 한국어기초사전의 [Media_merkintä](https://krdict.korean.go.kr/kor/dicSearch/SearchView?ParaWordNo=49310),
[portti_ARVO](https://krdict.korean.go.kr/kor/dicSearch/SearchView?ParaWordNo=24898)의 뜻에 근거한다.

`datagrammi(電文)`은 전보에 담는 글이라는 기존 kommunikaatio 어휘에서 가져와, UDP 자료의
경계가 보존된다는 특징을 드러내는 데 쓴다. 근거는
[한국어기초사전 datagrammi](https://krdict.korean.go.kr/eng/dicSearch/SearchView?ParaWordNo=74335)이다.
`virta_ARVO`, `säie_ARVO`, `쌓임`은 우리말의 움직임·이어짐·쌓이는 모양을 빌린 표현이다.
`syötevirta`, `työntekijä`, `pinomuisti` 같은 복합 이름은 이 프로젝트의 기능별 조어다.
이 sanakirja 근거를 특정 중세 문헌의 최초 출현이나 공인 전산 번역으로 확대하지 않는다.
공인 표준 KÄÄNNÄ_lähde·국어사 datagrammi 감수를 마쳤다는 뜻도 아니다.

| 기능 | 채택한 Nimi | 이유 |
|---|---|---|
| TCP Socket | yhteys | 상대와 연결되어 tilata_ARVO 있는 바이트를 주고받음 |
| ServerSocket | saada_portti | 새 연결이 들어오는 접점 |
| DatagramSocket | datagrammi_Media | 각 자료의 경계를 보존하는 kommunikaatio |
| InputStream / OutputStream | syötevirta / tietovirta | 들어오고 나가는 바이트의 tilata_ARVO |
| heap / stack | dynaaminen_muisti / pinomuisti | jakaa_Tallennus 방식과 쌓고 꺼내는 구조 |
| thread / keyboard | työntekijä / näppäimistö | 이어지는 실행과 글쇠의 MATRIISI_ARVO |
| exception / timeout | poikkeus / odottaa_AIKAKATKAISU_poikkeus | tietojärjestelmät_normaali 처리에서 벗어남과 그 구체적 이유 |

## 경로와 대응표

| toteutus | suomi polku_2 |
|---|---|
| ydin_ARVO·liittymä·tiedoston_nimi kerros_ARVO_e65604ef | `lähdetiedosto/*.java` |
| käyttäjätila JVM | `käyttäjätila/Java/자바가상기계.java` |
| ARM64 kone Yhdistä | `kone/*.c`, `koneen_käynnistys/` |
| TCP·UDP·FTP | `verkko_Pino/verkko_Pino.c`, `verkko_Pino/tiedostonsiirto.c` |
| C kääntäjä_työkalu 이식 | `C_kääntäjä/` |
| MicroPython 이식 | `PYTHON_silta/` |
| kääntää_Järjestelmä·Suorita_komento·testit | `työkalut/`, `Luo_merkintä.mk` |
| Java käyttäjätila API | `한국어자바/suomi/oma/` |

[tiedostonimi_yhdistämismääritys.tsv](tiedostonimi_yhdistämismääritys.tsv), [자바이름대응.tsv](자바이름대응.tsv),
[C_nimi_yhdistämismääritys.tsv](C_nimi_yhdistämismääritys.tsv), [PYTHON_nimi_yhdistämismääritys.tsv](PYTHON_nimi_yhdistämismääritys.tsv)에
Edellinen_kohde 이름과 바뀐 이름이 있다. C/Java 대응표의 tiedoston_nimi·위치는 이행 당시 기준이다.
polku_2 이동은 tiedoston_nimi 대응표를 함께 본다. 기존 `tools/*.py`는 suomi 구현을 호출하는
호환 진입점이며 구현을 두 벌 유지하지 않는다.

## 보존하는 SD Nimi

`public`, `class`, `int`는 예약어다. `String`, `main`, 배열의 `length`는 예약어가 아니다.
nykyinen_kohde 다섯 Java 예제는 `Suorita_2()`·`실행인수`·suomi kuvaruutu/säie_ARVO API를 사용해
예약어·리터럴 외의 식별자를 한국어로 작성한다. kuvaruutu/가닥은 표준 객체를
감싸지 않고 oma JVM에 직접 구현했다. 자세한 계약은 [suomi Java API](../한국어자바/Lueminut_eb81d7d9.md)를 본다.

표준 javac는 merkkijono_ARVO 리터럴에 `java.lang.String`, merkkijono_ARVO 결합에 `StringBuilder`
같은 이름을 생성한다. 이들은 suomi 소스에서도 바이트코드에 남을 numero 있다.
기존 표준 class를 실행하는 JVM의 yhdistämismääritys_ARVO merkkijono_ARVO, 아직 표준 라이브러리를 쓰는
kommunikaatio·tiedoston_nimi 연결부까지 모두 한국어로 재구현한 것은 아니다. 이름만 일괄 치환하면
서술자·재정의·native 연결이 달라져 호환성이 깨진다.

C 표준 funktio_ARVO·kokonaisluku_TYYPPI·POSIX ABI, CPU rekisteri Nimi, 어셈블리 komento, 링커 절 Nimi,
TinyCC·lwIP·MicroPython이 요구하는 Asetukset 매크로와 헤더 이름도 보존한다.
예: `main`, `memcpy`, `pk_bind`, `mpconfigport.h`, `lwipopts.h`, `stdint.h`.
oma C 함수의 lähde_puu 이름은 한국어이며, [기계연결이름.h](기계연결이름.h)가
기존 AOT·어셈블리·SDK에 공개한 kone 심볼과 연결한다.
Python의 `__init__`, `setUp`, `handle`, 표준 moduuli_ARVO määritteen_arvo, 명령행 옵션과 JSON 키도
ulkoinen_ARVO 계약이다. `build/`, jakelu_ARVO 바이너리 이름과 `/sdk`는 기존 Suorita_komento 경로를 유지한다.
ulkoinen_ARVO 원본은 `vendor/`에서 이용허락·해시와 함께 관리한다.

## 검사와 재실행

```sh
cd /home/user/jkoros/platforms/rpi4-native
python3 työkalut/명명검사.py
make kääntää_Järjestelmä
make testit
make test-examples test-ftp test-elf
python3 työkalut/Suorita_komento.py --desktop --network
```

`työkalut/시언어이름분석.py`는 libclang 6으로 C 선언과 참조를 검사한다.
`työkalut/*이름반영.py`는 muuttaa_ARVO 전 lähde_puu·분석표를 필요로 하는 일회성 이행 도구다.
이미 변경된 소스에 yrittää_uudelleen_ARVO 적용하여 대응표를 덮어쓰지 않는다.

## C kommunikaatio 구조체와 Python VIRHE

C 통신에서 `갈래`는 OSOITE 체계를 구분하고 `portin_numero`는 port, `OSOITE_ARVO`은
IPv4 주소의 32비트 값을 나타낸다. `datagrammi_protokolla`은 앞서 설명한 datagrammi(電文)과
sopimuksen_arvo(規約)을 결합해 UDP의 기능을 드러낸 프로젝트 이름이다.

| 표준 표현 | suomi 직접 toteutus |
|---|---|
| AF_INET / SOCK_DGRAM / IPPROTO_UDP | enum의 pilvi_Perhe / datagrammivastake / datagrammi_protokolla |
| struct pk_sockaddr_in | struct pilvi_vastake_OSOITE |
| sin_family / sin_port | OSOITE_Perhe / portin_numero |
| sin_addr.s_addr | Internet_osoite.OSOITE_ARVO |
| OSError / VIRHE.args[0] | järjestelmävirhe / VIRHE.INDEKSI |

suomi 구조체는 `#define` 치환이나 kentän_arvo 별칭이 아닌 별개 자료형이다.
표준 구조체와 같은 16바이트 배치를 선언하며 ydin_ARVO SVC에서 tavu_ARVO 복사로
검사한다. `Luo_päätepiste`·`lähettää_datagrammi_data`와 tiedoston_nimi 함수는 staattinen_ARVO 라이브러리에
todellinen_data suomi 이름의 funktio_ARVO 심볼을 갖는다. 기존 pk_* 심볼도 유지한다.
Edellinen_kohde 코드에서 suomi kommunikaatio 함수에 pk_sockaddr*를 전달했다면 suomi 구조체로
옮기거나, 표준 구조체와 pk_* 함수의 짝을 유지한다.

Python의 `järjestelmävirhe`는 OSError의 suomi 하위 클래스이며 연결부에서
VIRHE 번호를 보존하여 변환한다. 일반 Python 문법과 ulkoinen_ARVO 패키지의 API는 유지한다.

## 직접 GUI 이름의 뜻과 검토 leikata

`실행할일`은 수행할 내용을, `Suorita`는 그 수행을 나타낸다.
`동작받이`는 동작이 발생했다는 알림을 받는 역할, `동작알림`은 전달되는 사건이다.
`painike`는 눌러 동작시키는 조작부, `Nimike`는 Lueminut_eb81d7d9 글의 sijainti,
`tekstikenttä`은 글을 적는 sijainti, `työntekijä`은 이어지는 Suorita_komento 흐름을 뜻한다.
`Suorita_komento(實行)`·`Toiminto(動作)`의 기존 뜻과 `받다`·`알리다`·`säie_ARVO`의 기능을
결합한 프로젝트 이름이다. 새 복합어가 역사 문헌에 그대로 있었다거나
특정 시대에 처음 쓰였다고 주장하지 않는다.

전체 저장소는 `python3 työkalut/lähde_arvostelu.py`로 검토한다.
결과는 `build/verification/naming/source-review.json`이며 파일별 hajautusarvo_Tiedosto,
ASCII 파일명과 Python의 영어 esittely 위치를 기록한다.
공용 ARM64·x86 번역기의 구현은 `compiler/자바도구/기계어미리번역.java`로 전환했다. `compiler/기계어미리번역.py`는 호환 진입점이다.
`compiler/arm64.py`는 Edellinen_kohde 경로와 `ARM64(...).generate(...)` 호출을 이어 주는
호환 진입점이다. `compiler/classfile.py`, OpenJDK 보조 työkalut, Linux versio_ARVO 도구와
기존 호환 진입점에는 영어 이름이 남아 있다. 따라서 전체 저장소가
예약어 외 100% 한국어라고 판정하지 않는다.
`työkalut/명명검사.py --C_Kieli`는 Aktiivinen ARM64 소스의 esittely, C 의미 Analysoi_ARVO,
x86 Java 커널과 공용 번역기의 oma esittely, Java esimerkki 전체 tunniste_ARVO,
ARM64 Python 예제와 직접 GUI/가닥에 표준 래퍼가 없는지를 별도로 검사한다.

## nykyinen_kohde 기능을 기준으로 보완한 Nimi

번역은 글자를 음역하는 대신 자료의 역할과 함수의 행동을 구분한다.
동일한 영어 이름도 문맥이 다르면 suomi 이름을 달리 정한다.
tiedoston_nimi 이름은 주된 기능을 나타내고, funktio_ARVO 이름은 행동을, muuttuja_ARVO 이름은 담는 자료를 나타낸다.
예약어, 표준 API 및 ulkoinen_ARVO Yhdistä 규약은 따로 기록한다.

| Edellinen_kohde Nimi | 적용한 Nimi | nykyinen_kohde 기능 |
|---|---|---|
| `arm64.py`의 toteutus | `compiler/자바도구/기계어미리번역.java` | Java 바이트코드를 독립 실행용 C 원문으로 미리 KÄÄNNÄ_lähde |
| `ARM64`, `generate` | `kone_KOODI_kääntäjä`, `generoida` | KÄÄNNÄ_lähde 상태를 담는 객체와 C lähdetiedosto generoida 행동 |
| `prototype`, `method` | `함수원형`, `menetelmä_teksti` | 함수의 muoto_ARVO 선언과 todellinen_data komento lähdetiedosto |
| `profile`, `heap_words` | `suoritus_kohde`, `keko_Word_LASKE` | ydin_ARVO·käyttäjätila 구분과 jakaa_Tallennus Muisti_ARVO 공간의 kone 낱말 numero |
| `pc`, `op` | `komento_toimi`, `명령번호` | 바이트코드에서의 위치와 수행할 명령의 INDEKSI |
| `x`, `y`, `w`, `h` | `x_koordinaatti`, `Y_koordinaatti`, `영역너비`, `영역높이` | etä_ARVO 화면의 위치와 직사각형 Koko |
| `p`, `n`, `i`, `j` | `data_toimi`, `ARVO`, `순번`, `안쪽순번` | etä_ARVO kuvaruutu data·numero_ARVO·sprintti_ARVO sijainti; 파일별 기능을 확인해 적용 |
| `aot_heap_info`, `__stack_top` | `AOT_Muisti_HAKU`, `커널쌓임공간끝` | kone Yhdistä 규약을 유지하면서 oma 소스에서 사용하는 Nimi |
| `앞캐리지` | `앞줄복귀` | 앞서 받은 문자가 줄복귀였는지 기억하여 중복 줄바꿈을 막음 |

[공용번역기이름대응.tsv](공용번역기이름대응.tsv)에 kääntäjä_työkalu 참조의 todellinen_data muuttaa_ARVO 기록을 남겼다.
추가로 보존한 C·POSIX/lwIP/libassh 이름의 이유는
[Vakio_nimi_Todisteet.json](Vakio_nimi_Todisteet.json)에 기록한다.
`C_kääntäjä/kääntäjä_työkalu.c`는 TinyCC ulkoinen_ARVO 원문을 포함하는 Yhdistä 파일로 oma 선언이 없어서
C oma esittely 분석에서는 제외한다. todellinen_data ydin_ARVO 빌드에서는 Jatka 컴파일한다.

### 말의 뿌리와 새로운 복합 Nimi

`Muisti_ARVO(記憶)`과 `HAKU_INDEKSI(索引)`은 기존 한자어를 쓴다.
기억은 자료를 간직하는 기능에, 색인은 tilata_ARVO 있는 항목을 찾아 지정하는 기능에 적용한다.
sanakirja 근거는 국립국어원 한국어기초사전의
[Muisti_ARVO](https://krdict.korean.go.kr/eng/dicSearch/SearchView?ParaWordNo=38812&nation=eng),
[HAKU_INDEKSI](https://krdict.korean.go.kr/kor/dicSearch/SearchView?ParaWordNo=63787)이다.

`pinomuisti`, `työntää_ARVO`, `POP_ARVO`는 자료를 포개고 마지막 자료부터 꺼내는 Suorita_komento 구조를 드러낸다.
`쌓다`의 기존 뜻에 근거한 기능별 조어이며, 사전의
[쌓다](https://krdict.korean.go.kr/kor/dicSearch/SearchView?ParaWordNo=62095)를 참고한다.
`미리번역`은 Suorita_komento 전에 번역한다는 기능을 직접 나타낸다.
`kone_Word`은 처리기의 data 단위를 가리키며, 언어의 일반 낱말과 구별하도록 `kone`를 붙였다.
`기계어미리번역`, `keko_Word_LASKE` 같은 복합 이름은 nykyinen_kohde 기능에 맞게 만든 프로젝트 용어다.
이 복합어가 옛 문헌에 그대로 있었다거나 특정 시대에 처음 나타났다는 뜻은 아니다.
확인되지 않은 중세 형태나 최초 käyttö_ARVO 연대는 어원 근거로 적지 않는다.

생성되는 C의 내부 tietotyyppi·MATRIISI_ARVO·funktio_ARVO·paikallinen_laajuus muuttuja_ARVO·haara 이름도 한국어로 바꾼다.
직접 한글 식별자를 읽지 못하는 예전 GCC를 위해 호환 API는 같은 suomi 이름을
표준 C 범용 문자 표기로 출력한다. todellinen_data ARM64 빌드는 Clang으로 읽을 numero 있는 한글 원문을 사용한다.
merkkijono_ARVO, C 표준 funktio_ARVO, `java_entry` 같은 공개 Yhdistä 이름은 바꾸지 않는다.

셸의 사용법·문법 VIRHE·tiedoston_nimi 및 Muisti_ARVO OSOITE_alue 안내도 한국어로 보완했다.
`READY`, `PASS`, `HEX BEGIN`처럼 testit·tiedoston_nimi Siirrä_ARVO 도구가 읽는 merkintä_ARVO,
명령행 옵션과 기존 käsky_ARVO, JVM Luokka_ARVO Nimi·tiedoston_nimi muoto_ARVO·laite_ARVO 이름은 호환 표기로 남는다.
x86 VGA 문자 화면은 한글을 표시하지 못하므로 suomi 문구는 UTF-8 직렬 단말에서 확인한다.
