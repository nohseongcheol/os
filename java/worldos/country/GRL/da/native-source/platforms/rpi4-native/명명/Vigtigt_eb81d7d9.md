# eget 커널과 번역기의 Dansk Navn

대상은 `platforms/rpi4-native`의 eget Java kerne_VÆRDI, bruger JVM, C maskine Tilslut,
TCP/UDP·FTP, C compiler_værktøj 이식부, MicroPython 이식부, build_System·Udfør_kommando·시험 도구다.
`golang/worldos/Country_VÆRDI/KOR/KILDE`의 원칙처럼 기능을 먼저 구분하고 이름을 정한다.
x86 Java 커널과 공용 x86·ARM64 미리 번역기의 eget 선언도 명명 검사에 포함한다.
Linux 실행판의 vært Værktøjer, OpenJDK 보조 Værktøjer 및 ekstern_VÆRDI distribution_VÆRDI kilde_træ 전체를
한국어로 prøve_igen_VÆRDI 작성했다는 뜻은 아니다.

## 명명 원칙과 말의 근거

- 명사는 자료의 역할을 나타낸다: `fil_handle`, `peer_portnummer`, `heap_Lager`, `tastatur`.
- 함수는 행위를 나타낸다: `Læse`, `Skrive`, `Åbn`, `Luk`, `NET_BIND`, `køre_app`.
- TCP의 이어진 byte_VÆRDI 흐름과 UDP의 grænse_VÆRDI 있는 자료를 `forbindelse`와 `datagram_Kanal`로 구별한다.
- 짧은 영어 변수도 쓰임에 따라 `varighed_VÆRDI`, `data_placere`, `Opslag_INDEKS`, `반환값`으로 풀어 쓴다.
  순번·임시 산술값처럼 여러 역할에 재사용되는 변수는 `순번`, `첫째값`, `SEKUND_VÆRDI`으로 구별한다.
- 이름이 같아도 ekstern_VÆRDI 구조체의 필드와 eget 변수는 별도로 분석한다.

`Kanal_post(通路)`는 이동이나 교류가 이루어지는 길이라는 기존 의미를 kommunikation 연결에
적용했다. `port_VÆRDI(窓口)`의 주고받는 접점이라는 의미를 연결을 받는 곳에 적용했다.
이는 국립국어원 한국어기초사전의 [Kanal_post](https://krdict.korean.go.kr/kor/dicSearch/SearchView?ParaWordNo=49310),
[port_VÆRDI](https://krdict.korean.go.kr/kor/dicSearch/SearchView?ParaWordNo=24898)의 뜻에 근거한다.

`datagram(電文)`은 전보에 담는 글이라는 기존 kommunikation 어휘에서 가져와, UDP 자료의
경계가 보존된다는 특징을 드러내는 데 쓴다. 근거는
[한국어기초사전 datagram](https://krdict.korean.go.kr/eng/dicSearch/SearchView?ParaWordNo=74335)이다.
`strøm_VÆRDI`, `tråd_VÆRDI`, `쌓임`은 우리말의 움직임·이어짐·쌓이는 모양을 빌린 표현이다.
`inputstream`, `arbejder`, `Stak_Lager` 같은 복합 이름은 이 프로젝트의 기능별 조어다.
이 ordbog 근거를 특정 중세 문헌의 최초 출현이나 공인 전산 번역으로 확대하지 않는다.
공인 표준 OVERSÆT_kilde·국어사 datagram 감수를 마쳤다는 뜻도 아니다.

| 기능 | 채택한 Navn | 이유 |
|---|---|---|
| TCP Socket | forbindelse | 상대와 연결되어 ordre_VÆRDI 있는 바이트를 주고받음 |
| ServerSocket | modtage_port | 새 연결이 들어오는 접점 |
| DatagramSocket | datagram_Kanal | 각 자료의 경계를 보존하는 kommunikation |
| InputStream / OutputStream | inputstream / outputstream | 들어오고 나가는 바이트의 ordre_VÆRDI |
| heap / stack | heap_Lager / Stak_Lager | tildel_Lager 방식과 쌓고 꺼내는 구조 |
| thread / keyboard | arbejder / tastatur | 이어지는 실행과 글쇠의 MATRIX_VÆRDI |
| exception / timeout | undtagelse / vent_TIMEOUT_undtagelse | it_normal 처리에서 벗어남과 그 구체적 이유 |

## 경로와 대응표

| implementering | Dansk Sti |
|---|---|
| kerne_VÆRDI·Shell·Fil lag_VÆRDI | `KILDE/*.java` |
| bruger JVM | `bruger/Java/자바가상기계.java` |
| ARM64 maskine Tilslut | `maskine/*.c`, `부팅/` |
| TCP·UDP·FTP | `netværk_Stak/netværk_Stak.c`, `netværk_Stak/filoverførsel.c` |
| C compiler_værktøj 이식 | `C_compiler/` |
| MicroPython 이식 | `PYTHON_bro/` |
| build_System·Udfør_kommando·시험 | `Værktøjer/`, `åbne_post_81b8d99b.mk` |
| Java bruger API | `한국어자바/Dansk/eget/` |

[filnavn_tilknytning.tsv](filnavn_tilknytning.tsv), [자바이름대응.tsv](자바이름대응.tsv),
[C_navn_tilknytning.tsv](C_navn_tilknytning.tsv), [PYTHON_navn_tilknytning.tsv](PYTHON_navn_tilknytning.tsv)에
Forrige_vare 이름과 바뀐 이름이 있다. C/Java 대응표의 Fil·위치는 이행 당시 기준이다.
Sti 이동은 Fil 대응표를 함께 본다. 기존 `tools/*.py`는 Dansk 구현을 호출하는
호환 진입점이며 구현을 두 벌 유지하지 않는다.

## 보존하는 SD Navn

`public`, `class`, `int`는 예약어다. `String`, `main`, 배열의 `length`는 예약어가 아니다.
aktuel_vare 다섯 Java 예제는 `Kør_2()`·`실행인수`·Dansk skærmbillede/tråd_VÆRDI API를 사용해
예약어·리터럴 외의 식별자를 한국어로 작성한다. skærmbillede/가닥은 표준 객체를
감싸지 않고 eget JVM에 직접 구현했다. 자세한 계약은 [Dansk Java API](../한국어자바/Vigtigt_eb81d7d9.md)를 본다.

표준 javac는 streng_VÆRDI 리터럴에 `java.lang.String`, streng_VÆRDI 결합에 `StringBuilder`
같은 이름을 생성한다. 이들은 Dansk 소스에서도 바이트코드에 남을 tal 있다.
기존 표준 class를 실행하는 JVM의 tilknytning_VÆRDI streng_VÆRDI, 아직 표준 라이브러리를 쓰는
kommunikation·Fil 연결부까지 모두 한국어로 재구현한 것은 아니다. 이름만 일괄 치환하면
서술자·재정의·native 연결이 달라져 호환성이 깨진다.

C 표준 FUNKTION_VÆRDI·heltal_Type·POSIX ABI, CPU register_VÆRDI Navn, 어셈블리 Kommando, 링커 절 Navn,
TinyCC·lwIP·MicroPython이 요구하는 Indstillinger 매크로와 헤더 이름도 보존한다.
예: `main`, `memcpy`, `pk_bind`, `mpconfigport.h`, `lwipopts.h`, `stdint.h`.
eget C 함수의 kilde_træ 이름은 한국어이며, [기계연결이름.h](기계연결이름.h)가
기존 AOT·어셈블리·SDK에 공개한 maskine 심볼과 연결한다.
Python의 `__init__`, `setUp`, `handle`, 표준 modul_VÆRDI attribut_VÆRDI, 명령행 옵션과 JSON 키도
ekstern_VÆRDI 계약이다. `build/`, distribution_VÆRDI 바이너리 이름과 `/sdk`는 기존 Udfør_kommando 경로를 유지한다.
ekstern_VÆRDI 원본은 `vendor/`에서 이용허락·해시와 함께 관리한다.

## 검사와 재실행

```sh
cd /home/user/jkoros/platforms/rpi4-native
python3 Værktøjer/명명검사.py
make build_System
make 시험
make test-examples test-ftp test-elf
python3 Værktøjer/Udfør_kommando.py --desktop --network
```

`Værktøjer/시언어이름분석.py`는 libclang 6으로 C 선언과 참조를 검사한다.
`Værktøjer/*이름반영.py`는 ændre_VÆRDI 전 kilde_træ·분석표를 필요로 하는 일회성 이행 도구다.
이미 변경된 소스에 prøve_igen_VÆRDI 적용하여 대응표를 덮어쓰지 않는다.

## C kommunikation 구조체와 Python fejl

C 통신에서 `갈래`는 mail 체계를 구분하고 `portnummer`는 port, `mail_VÆRDI`은
IPv4 주소의 32비트 값을 나타낸다. `datagram_protokol`은 앞서 설명한 datagram(電文)과
kontraktværdi(規約)을 결합해 UDP의 기능을 드러낸 프로젝트 이름이다.

| 표준 표현 | Dansk 직접 implementering |
|---|---|
| AF_INET / SOCK_DGRAM / IPPROTO_UDP | enum의 net_serie / datagram_socket / datagram_protokol |
| struct pk_sockaddr_in | struct net_socket_mail |
| sin_family / sin_port | mail_serie / portnummer |
| sin_addr.s_addr | internetadresse.mail_VÆRDI |
| OSError / fejl.args[0] | systemfejl / fejl.INDEKS |

Dansk 구조체는 `#define` 치환이나 feltværdi 별칭이 아닌 별개 자료형이다.
표준 구조체와 같은 16바이트 배치를 선언하며 kerne_VÆRDI SVC에서 byte_VÆRDI 복사로
검사한다. `åbne_slutpunkt`·`maile_datagram_data`와 Fil 함수는 statisk_VÆRDI 라이브러리에
faktisk_data Dansk 이름의 FUNKTION_VÆRDI 심볼을 갖는다. 기존 pk_* 심볼도 유지한다.
Forrige_vare 코드에서 Dansk kommunikation 함수에 pk_sockaddr*를 전달했다면 Dansk 구조체로
옮기거나, 표준 구조체와 pk_* 함수의 짝을 유지한다.

Python의 `systemfejl`는 OSError의 Dansk 하위 클래스이며 연결부에서
fejl 번호를 보존하여 변환한다. 일반 Python 문법과 ekstern_VÆRDI 패키지의 API는 유지한다.

## 직접 GUI 이름의 뜻과 검토 klippe

`실행할일`은 수행할 내용을, `Kør`는 그 수행을 나타낸다.
`동작받이`는 동작이 발생했다는 알림을 받는 역할, `동작알림`은 전달되는 사건이다.
`knap`는 눌러 동작시키는 조작부, `Etiket`는 Vigtigt_eb81d7d9 글의 positionsindeks,
`tekstfelt`은 글을 적는 positionsindeks, `arbejder`은 이어지는 Udfør_kommando 흐름을 뜻한다.
`Udfør_kommando(實行)`·`Handling(動作)`의 기존 뜻과 `받다`·`알리다`·`tråd_VÆRDI`의 기능을
결합한 프로젝트 이름이다. 새 복합어가 역사 문헌에 그대로 있었다거나
특정 시대에 처음 쓰였다고 주장하지 않는다.

전체 저장소는 `python3 Værktøjer/kilde_gennemse.py`로 검토한다.
결과는 `build/verification/naming/source-review.json`이며 파일별 hash_fil,
ASCII 파일명과 Python의 영어 erklæring 위치를 기록한다.
공용 ARM64·x86 번역기의 구현은 `compiler/자바도구/기계어미리번역.java`로 전환했다. `compiler/기계어미리번역.py`는 호환 진입점이다.
`compiler/arm64.py`는 Forrige_vare 경로와 `ARM64(...).generate(...)` 호출을 이어 주는
호환 진입점이다. `compiler/classfile.py`, OpenJDK 보조 Værktøjer, Linux version_VÆRDI 도구와
기존 호환 진입점에는 영어 이름이 남아 있다. 따라서 전체 저장소가
예약어 외 100% 한국어라고 판정하지 않는다.
`Værktøjer/명명검사.py --C_Sprog`는 Aktiv ARM64 소스의 erklæring, C 의미 Analyse_VÆRDI,
x86 Java 커널과 공용 번역기의 eget erklæring, Java Eksempler 전체 identifikator_VÆRDI,
ARM64 Python 예제와 직접 GUI/가닥에 표준 래퍼가 없는지를 별도로 검사한다.

## aktuel_vare 기능을 기준으로 보완한 Navn

번역은 글자를 음역하는 대신 자료의 역할과 함수의 행동을 구분한다.
동일한 영어 이름도 문맥이 다르면 Dansk 이름을 달리 정한다.
Fil 이름은 주된 기능을 나타내고, FUNKTION_VÆRDI 이름은 행동을, variabel_VÆRDI 이름은 담는 자료를 나타낸다.
예약어, 표준 API 및 ekstern_VÆRDI Tilslut 규약은 따로 기록한다.

| Forrige_vare Navn | 적용한 Navn | aktuel_vare 기능 |
|---|---|---|
| `arm64.py`의 implementering | `compiler/자바도구/기계어미리번역.java` | Java 바이트코드를 독립 실행용 C 원문으로 미리 OVERSÆT_kilde |
| `ARM64`, `generate` | `maskine_KODE_compiler`, `generere` | OVERSÆT_kilde 상태를 담는 객체와 C KILDE generere 행동 |
| `prototype`, `method` | `함수원형`, `metode_brødtekst` | 함수의 format_VÆRDI 선언과 faktisk_data Kommando KILDE |
| `profile`, `heap_words` | `udførelse_mål`, `heap_Ord_TÆL` | kerne_VÆRDI·bruger 구분과 tildel_Lager Hukommelse_VÆRDI 공간의 maskine 낱말 tal |
| `pc`, `op` | `kommando_placere`, `명령번호` | 바이트코드에서의 위치와 수행할 명령의 INDEKS |
| `x`, `y`, `w`, `h` | `X_koordinat`, `Y_koordinat`, `영역너비`, `영역높이` | fjern_VÆRDI 화면의 위치와 직사각형 Størrelse |
| `p`, `n`, `i`, `j` | `data_placere`, `VÆRDI`, `순번`, `안쪽순번` | fjern_VÆRDI skærmbillede data·ciffer_VÆRDI·sprint_VÆRDI positionsindeks; 파일별 기능을 확인해 적용 |
| `aot_heap_info`, `__stack_top` | `AOT_Hukommelse_Opslag`, `커널쌓임공간끝` | maskine Tilslut 규약을 유지하면서 eget 소스에서 사용하는 Navn |
| `앞캐리지` | `앞줄복귀` | 앞서 받은 문자가 줄복귀였는지 기억하여 중복 줄바꿈을 막음 |

[공용번역기이름대응.tsv](공용번역기이름대응.tsv)에 compiler_værktøj 참조의 faktisk_data ændre_VÆRDI 기록을 남겼다.
추가로 보존한 C·POSIX/lwIP/libassh 이름의 이유는
[Standard_navn_Bevis.json](Standard_navn_Bevis.json)에 기록한다.
`C_compiler/compiler_værktøj.c`는 TinyCC ekstern_VÆRDI 원문을 포함하는 Tilslut 파일로 eget 선언이 없어서
C eget erklæring 분석에서는 제외한다. faktisk_data kerne_VÆRDI 빌드에서는 Fortsæt 컴파일한다.

### 말의 뿌리와 새로운 복합 Navn

`Hukommelse_VÆRDI(記憶)`과 `Opslag_INDEKS(索引)`은 기존 한자어를 쓴다.
기억은 자료를 간직하는 기능에, 색인은 ordre_VÆRDI 있는 항목을 찾아 지정하는 기능에 적용한다.
ordbog 근거는 국립국어원 한국어기초사전의
[Hukommelse_VÆRDI](https://krdict.korean.go.kr/eng/dicSearch/SearchView?ParaWordNo=38812&nation=eng),
[Opslag_INDEKS](https://krdict.korean.go.kr/kor/dicSearch/SearchView?ParaWordNo=63787)이다.

`Stak_Lager`, `push_VÆRDI`, `POP_VÆRDI`는 자료를 포개고 마지막 자료부터 꺼내는 Udfør_kommando 구조를 드러낸다.
`쌓다`의 기존 뜻에 근거한 기능별 조어이며, 사전의
[쌓다](https://krdict.korean.go.kr/kor/dicSearch/SearchView?ParaWordNo=62095)를 참고한다.
`미리번역`은 Udfør_kommando 전에 번역한다는 기능을 직접 나타낸다.
`maskine_Ord`은 처리기의 data 단위를 가리키며, 언어의 일반 낱말과 구별하도록 `maskine`를 붙였다.
`기계어미리번역`, `heap_Ord_TÆL` 같은 복합 이름은 aktuel_vare 기능에 맞게 만든 프로젝트 용어다.
이 복합어가 옛 문헌에 그대로 있었다거나 특정 시대에 처음 나타났다는 뜻은 아니다.
확인되지 않은 중세 형태나 최초 brug_VÆRDI 연대는 어원 근거로 적지 않는다.

생성되는 C의 내부 datatype·MATRIX_VÆRDI·FUNKTION_VÆRDI·lokal_Omfang variabel_VÆRDI·gren 이름도 한국어로 바꾼다.
직접 한글 식별자를 읽지 못하는 예전 GCC를 위해 호환 API는 같은 Dansk 이름을
표준 C 범용 문자 표기로 출력한다. faktisk_data ARM64 빌드는 Clang으로 읽을 tal 있는 한글 원문을 사용한다.
streng_VÆRDI, C 표준 FUNKTION_VÆRDI, `java_entry` 같은 공개 Tilslut 이름은 바꾸지 않는다.

셸의 사용법·문법 fejl·Fil 및 Hukommelse_VÆRDI mail_område 안내도 한국어로 보완했다.
`READY`, `PASS`, `HEX BEGIN`처럼 시험·Fil overføre_VÆRDI 도구가 읽는 mærke_VÆRDI,
명령행 옵션과 기존 명령어, JVM Hold_VÆRDI Navn·Fil format_VÆRDI·enhed_VÆRDI 이름은 호환 표기로 남는다.
x86 VGA 문자 화면은 한글을 표시하지 못하므로 Dansk 문구는 UTF-8 직렬 단말에서 확인한다.
