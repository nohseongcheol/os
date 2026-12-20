# vlastní ARM64 uživatelský_prostor Provést_příkaz ABI v1

이 ABI는 `platforms/rpi4-native`의 제한된 freestanding Provést_příkaz 환경이다. Linux AArch64 ABI나 POSIX 전체 구현이 아니다. **OpenJDK/JRE, CPython, libc, libstdc++는 아직 이식되지 않았다.**

ELF 로더는 název_souboru 확장자 대신 skutečný_data ELF 헤더를 검사한다. Dole vlastní ABI와 별도로 `run --linux FILE`에 제한된 Linux ARM64 statický_HODNOTA Provést_příkaz název_souboru 경로를 추가했다. 두 시스템 호출 번호표를 혼합하지 않는다. [ELF·Linux ABI 매뉴얼](spustitelný_ABI.md).

## ELF와 Provést_příkaz 수명

- ELF64 little endian, ET_EXEC, EM_AARCH64, 버전 1, e_flags=0.
- program_f5044b9b 헤더 maximum 16개. PT_LOAD는 Čtení 가능, 4 KiB zarovnat_HODNOTA, 페이지 간 vnoření_HODNOTA 없음, filesz≤memsz, BLD_image Adresa oříznout 안이어야 한다. W+X는 거부한다.
- 진입점은 název_souboru 내용이 있는 Provést_příkaz 세그먼트 안의 4바이트 zarovnat_HODNOTA 주소다.
- PT_NOTE에 Název `JKOROS\0`(namesz=7), type=1, descsz=4, 버전 1의 little endian uint32가 필요하다. SDK의 `start.o`가 넣는다.
- PT_DYNAMIC/PT_INTERP/PT_TLS 등은 거부한다. 동적 재배치·공유 knihovna·TLS 로더가 없다.
- 커널에 포함한 ELF 묶음을 검증하고 별도 uživatelský_prostor 메모리에 복사한 BACK_HODNOTA EL0로 진입한다. 커널에 함수로 statický_HODNOTA 링크해 호출하는 Předchozí_zboží `cpp_test`와 다르다.
- 내장 프로그램은 `demo.elf`, `fault.elf`의 8개 chránit_HODNOTA zkoušky MODE_HODNOTA, `network.elf`, vlastní Java nástroje, MicroPython이다. 셸의 `load`/`run FILE`로 RAM의 16KiB 이하 ELF도 같은 ověřit_5fb2b747 경로로 실행한다.
- `_start`가 `user_start`를 호출하고 `.init_array` → `START_uživatel_program(int)` → `.fini_array` 순서로 실행한 BACK_HODNOTA exit 호출을 수행한다. 인수는 호출 15로 읽으며 표준 argc/argv/envp operand_Štos 배치는 없다.
- 한 번에 한 uživatelský_prostor 프로그램이 CPU에서 실행된다. 네 터미널에 각 하나씩 interaktivní 프로그램을 일시 정지해 보관할 číslo 있다. informační_systémy_normální Konec_program·výjimka·časová_hodnota 초과 시 커널에 복귀하고 열린 název_souboru/소켓을 닫으며 uživatelský_prostor 페이지 권한을 제거한다.
- statický_HODNOTA 생성자와 자동 객체의 RAII 소멸자를 시험했다. `__cxa_atexit`, 표준 C++ výjimka/RTTI/STL, 일반적인 전역 objekt_HODNOTA Konec_program 등록은 제공하지 않는다.

## 주소와 chránit_HODNOTA

| 가상 Adresa oříznout | 용도 |
|---|---|
| 0x02000000–0x02bfffff | ELF BLD_image, maximum 12 MiB |
| 0x02c00000–0x02ecffff | brk halda_HODNOTA, maximum 2880 KiB |
| 0x02ed0000–0x02efffff | 미매핑 SMS_oblast/operand_Štos Dole chránit_HODNOTA SMS_oblast |
| 0x02f00000–0x02ffffff | 1 MiB uživatelský_prostor operand_Štos |

vlastní JVM의 Třída_HODNOTA·objekt_HODNOTA 자료를 수용하도록 uživatelský_prostor 창을 16 MiB로 확장했다. program_f5044b9b 헤더의 Povolit_HODNOTA oříznout, 페이지 oprávnění_HODNOTA 검사, SDK 링커 skript_HODNOTA 및 chránit_HODNOTA 시험이 같은 배치를 사용한다. 기존에 brk Spustit_2 주소를 상수로 가정한 프로그램은 새 SDK로 zkusit_znovu_HODNOTA 빌드한다. 일반 프로그램은 호출 8로 dobrá_zboží brk를 조회한다.

Provést_příkaz 코드는 EL0 Čtení/실행만, data·halda_HODNOTA·스택은 EL0 Čtení/쓰기만 허용한다. 나머지 jádro_HODNOTA RAM·mobilní_HODNOTA MMIO에는 EL0 권한을 주지 않는다. 이번 W^X 보장은 **uživatelský_prostor 페이지에 대한 것**이다. kernel identity map의 전체 oprávnění_HODNOTA 분할이나 다중 프로세스 Adresa ODKAZ_oblast 전환을 구현했다고 의미하지 않는다.

커널은 `-mgeneral-regs-only`로 빌드한다. uživatelský_prostor C/C++는 FP/SIMD를 허용하고, uživatelský_prostor vstupní_bod_HODNOTA 시 vektor_HODNOTA 레지스터와 FPCR/FPSR를 초기화한다. jádro_HODNOTA 복귀용 callee-saved FP 상태를 보관한다. syscall/IRQ의 C 처리부는 FP 레지스터를 사용하지 않는다. 향후 여러 uživatelský_prostor 스레드를 전환할 때에는 각 스레드의 전체 FP kontext_HODNOTA 보존을 별도로 구현해야 한다.

GIC-400의 물리 타이머 IRQ로 약 2초의 Provést_příkaz 기한을 적용한다. SVC 없는 무한 반복도 종료한다. 시스템 호출 Spustit_2 시 기한을 검사하지만 EL1 Proces_HODNOTA_položka 중에는 IRQ를 마스킹하므로 긴 výstupní_pozice/그리기 호출의 종료는 지연될 číslo 있다. 이것은 program_f5044b9b Provést_příkaz 기한이며 일반 선점 스케줄러가 아니다.

## 시스템 호출

`svc #0`, INDEX x8, argumenty x0…x5, VÝSLEDEK x0. 실패는 Záporné chyba 번호다. `libposix-kor-user.a`는 이를 -1과 `číslo_chyby`로 바꾼다. uživatelský_prostor 프로그램의 errno는 dobrá_zboží 단일 Provést_příkaz 흐름용이며 pthread TLS가 아니다.

| INDEX | 호출 | argumenty |
|---:|---|---|
| 0 | ABI 버전 | 없음, 1 Vratka_KV |
| 1 | write | fd, buffer, count |
| 2 | read | fd, buffer, count |
| 3 | open | NUL Konec_program cesta_2, flags; mode는 저장하지 않음 |
| 4 | close | název_souboru 또는 루프백 soket_HODNOTA fd |
| 5 | lseek | fd, signed offset, origin |
| 6 | exit | 하위 8비트 Konec_program Stav_HODNOTA |
| 7 | milisekunda | spuštění_stroje 후 32비트 카운터; wrap 가능, POSIX clock_gettime 아님 |
| 8 | brk | 0이면 dobrá_zboží 끝, 그 외 새 끝; 매핑 přípona_HODNOTA 시 새 페이지 inicializovat |
| 9 | název_souboru Velikost | fd; fstat ABI 아님 |
| 10 | ftruncate | fd, length |
| 11 | unlink | NUL Konec_program cesta_2 |
| 12 | fsync | fd; RAM 파일은 ENOSYS |
| 13 | obdélník | x, y, RGB32 HODNOTA, width, height |
| 14 | UART bajt_HODNOTA | vstup_HODNOTA 없음은 -1, POSIX read와 별도 보조 호출 |
| 15 | Provést_příkaz argumenty | index, buffer, capacity; index=UINTPTR_MAX이면 zboží_POČET, 나머지는 UTF-8 délka_HODNOTA Vratka_KV 및 NUL Konec_program instance_HODNOTA |
| 16 | interaktivní tty | 0: Spustit_2/dobrá_zboží ŘÁDEK_HODNOTA·SLOUPEC_HODNOTA Vratka_KV, 1: vstup_HODNOTA počkej_HODNOTA(data 없음 -11), 2: Konec_program, 3: dobrá_zboží Velikost dotaz_HODNOTA(상위 16비트 ŘÁDEK_HODNOTA, 하위 16비트 SLOUPEC_HODNOTA) |
| 17 | 협력 počkej_HODNOTA | milisekunda(0~100); komunikace·FTP를 처리하며 CPU 기한 aktualizovat |
| 18 | cesta_2 작업 | NUL Konec_program cesta_2, Akce(0: Druh_HODNOTA, 1: mkdir, 2: rmdir); Druh_HODNOTA 0: 없음, 1: název_souboru, 2: Adresář_HODNOTA |
| 20 | GUI prvek_HODNOTA | Akce, prvek_HODNOTA INDEX, HODNOTA 4개; vlastní Swing peer 전용 |
| 21 | GUI text | prvek_HODNOTA INDEX, uint32 코드포인트 pole_HODNOTA, délka_HODNOTA(≤127) |
| 22 | obrazovka Velikost | x0=0: skutečný_data šířka, x0=1: skutečný_data výška_HODNOTA; 다른 값은 -EINVAL, obrazovka 없음은 -ENODEV |
| 32 | socket | domain, type, protocol |
| 33 | bind | fd, sockaddr, address length |
| 34 | sendto | fd, buffer, count, flags, sockaddr, address length |
| 35 | recvfrom | fd, buffer, count, flags, peer sockaddr, length pointer |
| 36 | getsockname | fd, sockaddr, length pointer |
| 37 | connect | 연결형 fd, sockaddr, address length |
| 38 | listen | 연결형 fd, backlog; skutečný_data počkej_HODNOTA maximum 4개 |
| 39 | accept | 연결형 fd, 0, 0; peer Adresa 반환은 아직 없음 |

미지원 호출은 -ENOSYS이다. 모든 uživatelský_prostor 포인터와 해당 페이지의 Čtení/Zápis 권한을 확인한다. 파일은 3…18의 프로세스별 서술자를 jádro_HODNOTA 서술자로 변환한다. 0은 dobrá_zboží 셸의 표준 vstup_HODNOTA(UART 또는 리다이렉션/파이프), 1은 표준 výstupní_pozice(UART/GUI 또는 리다이렉션/파이프), 2는 UART/GUI 진단 출력이다. UART에 읽을 자료가 없으면 -EAGAIN, název_souboru/파이프 vstup_HODNOTA 끝이면 read가 0을 반환한다. 출력은 název_souboru/파이프에서 LF를 그대로 유지하고 UART에서만 CRLF로 표시한다. 파이프는 16 KiB 순차 버퍼이며 프로세스 간 동시 파이프/PTY는 아니다. read/write 요청은 65536바이트 이하이며, RAM 파일은 maximum 64개, 각각 16384바이트다. název_souboru 경로는 dobrá_zboží prostředí 경로에 대한 partner_HODNOTA cesta_2 또는 `/`로 시작하는 절대 경로이며 UTF-8 63바이트까지다. 디렉터리 generovat·빈 Adresář_HODNOTA odebrat_položka·Druh_HODNOTA 조회는 호출 18로도 제공한다. dobrá_zboží cesta_2 변경은 prostředí 내장 cd가 담당한다. 그래픽 요청은 호출 22로 조회한 skutečný_data obrazovka Velikost 안의 직사각형만 허용한다. 프레임버퍼 Adresa 자체는 사용자에게 노출하지 않는다.

힙의 페이지 lekce_HODNOTA 축소·재확장에서 zkusit_znovu_HODNOTA 노출하는 페이지는 0으로 만든다. 같은 페이지 안에서 brk만 줄였다 늘리는 경우에는 해당 페이지 내용이 남을 číslo 있다. malloc/free나 mmap/mprotect의 구현은 아니다.

인수는 maximum 8개·각 255바이트다. 잘못된 번호는 -EINVAL, 작은 버퍼는 -ENAMETOOLONG, Zápis 불가능한 포인터는 -EFAULT다. `run FILE [ARGS]`는 파일명을 argumenty 0으로 포함한다. `javac`/`java`/`python`은 instrukce 자체를 제외한 토큰을 전달한다. 인수는 jádro_HODNOTA 보관 자료를 uživatelský_prostor 버퍼로 복사하며 jádro_HODNOTA 포인터를 반환하지 않는다.

## UDP 루프백의 계약

바깥 IPv4는 lwIP/SLIP로 확장했다. 기존 fd/구조체/ukazatel 검사 규약을 유지하며 0.0.0.0 또는 10.0.2.15에 bind한 끝점을 바깥 통신에 연결한다. 127.0.0.1에 명시적으로 bind한 UDP는 루프백에 한정한다. externí_HODNOTA TCP connect는 비차단 -EINPROGRESS(-115)를 반환할 číslo 있으므로 같은 주소로 재시도하여 완료를 확인한다. [Provést_příkaz/Limit](파일전송과번역.md).

`cloud_řada`, `datagramový_soket`, přenos_protokol 0/`datagram_protokol`을 허용한다. `struct cloud_soket_ODKAZ`는 16바이트이며 주소갈래는 mobilní_HODNOTA SEQUENCE_HODNOTA, 접속번호와 internetová_adresa.주소값은 síť_HODNOTA 차례다. 호환용 pk_sockaddr_in도 같은 배치지만 독립 자료형이다. čeština 함수는 직접 SVC를 호출하는 skutečný_data 함수이며 표준 이름으로 치환하는 매크로가 아니다. hostit Linux 헤더를 섞지 않는다.

- 목적지는 127.0.0.1만 Povolit_HODNOTA. bind는 0.0.0.0 또는 127.0.0.1, port=0이면 49152…65535에서 빈 창구를 고른다.
- 미바인드 소켓의 첫 전송은 임시 창구를 바인드한다. 같은 창구의 중복 bind는 EADDRINUSE.
- maximum 8개 soket_HODNOTA, 각 큐 4개, 전문은 0…512바이트. 빈 전문도 소비된다.
- dostat_HODNOTA 버퍼가 작으면 복사할 부분만 반환하고 전문의 나머지는 버린다. peer Adresa/창구를 반환한다.
- flags는 dobrá_zboží 0만 vzpěra_HODNOTA. 비차단 수신의 빈 큐 및 poslat_HODNOTA cílová_úroveň 큐 포화는 EAGAIN이다.
- cílová_úroveň port_HODNOTA 없음은 ECONNREFUSED, 512바이트 초과는 EMSGSIZE, 루프백에 명시적으로 바인드한 UDP의 externí_HODNOTA IP는 ENETUNREACH, UDP 소켓에 잘못된 규약을 지정하면 EPROTONOSUPPORT. SOCK_STREAM은 별도 연결형 루프백에서 제공한다.
- externí_HODNOTA IPv4 TCP/UDP 헤더·체크섬·재전송은 lwIP가 처리한다. skutečný_data GENET/Wi-Fi NIC, poll/select, setsockopt는 아직 없다. 연결형 루프백의 connect/listen/accept는 Dole přípona_HODNOTA ABI로 제공한다.

## 커널로 돌아오는 VÝSLEDEK

Java의 `Panel.spustit_uživatel_program(index)`는 informační_systémy_normální exit Stav_HODNOTA 0…255 또는 Další_zboží 값을 받는다. GUI는 실패를 표시하고 셸을 유지한다.

| HODNOTA | 의미 |
|---:|---|
| -8 | ELF/ABI/Adresa/oprávnění_HODNOTA ověřit_5fb2b747 selhání_HODNOTA |
| -16 | uživatelský_prostor program_f5044b9b vnoření_HODNOTA Provést_příkaz odmítnout_HODNOTA |
| -22 | 등록되지 않은 program_f5044b9b INDEX |
| -1001 | uživatelský_prostor data přístup_položka výjimka |
| -1002 | uživatelský_prostor instrukce přístup_položka výjimka |
| -1003 | 특권/미지원 příkaz 등 uživatelský_prostor výjimka |
| -1004 | uživatelský_prostor Provést_příkaz 기한 초과 |
| -1005 | interaktivní uživatelský_prostor program_f5044b9b 일시 정지; jádro_HODNOTA prostředí 전용 VÝSLEDEK |

이는 완성된 POSIX signal/wait 상태가 아닌 dobrá_zboží vlastní 실행기의 진단 규약이다.


## 여러 터미널의 uživatelský_prostor kontext_HODNOTA

interaktivní tty/GUI 대기를 명시적으로 시작한 프로그램은 vstup_HODNOTA 대기에서 약 2초 기한을 갱신한다. počkej_HODNOTA 없이 무한 반복하면 타이머로 종료한다. 파이프/리다이렉션/복합 příkaz/스크립트에서 interaktivní 시작은 -ENOTSUP로 거부한다. vi와 Swing의 이벤트 루프가 이 API를 사용한다.

다른 창으로 전환하면 Další_zboží počkej_HODNOTA SVC에서 EL0 문맥을 저장하고 해당 SVC를 재실행할 위치에서 재개한다. x0…x30, SP/PC/PSTATE, v0…v31, FPCR/FPSR, 매핑·halda_HODNOTA·Provést_příkaz argumenty·název_souboru/soket_HODNOTA 소유권을 보관한다. 스냅샷은 jádro_HODNOTA 전용 물리 Adresa 0x04000000…0x07ffffff(네 přihrádka_HODNOTA ×16 MiB)에 저장한다. dobrá_zboží Aktivní EL0 Adresa 창은 종전 0x02000000…0x02ffffff를 사용한다. 스냅샷 저장소는 EL0에서 접근할 číslo 없다. fork/exec/wait, SMP 또는 일반 선점형 프로세스 스케줄러의 구현은 아니다.

SVC 40은 소유한 연결형 소켓의 partner_HODNOTA hardware_port 번호를 반환한다(vlastní JVM용 integer dotaz_HODNOTA).

연결형 루프백 fd는 40…55, UDP fd는 32…39다. Konec_program/interpret_příkazů X 닫기에서 해당 프로그램의 název_souboru·소켓을 회수한다. 연결형 읽기의 data 없음은 -EAGAIN, 상대가 닫고 버퍼도 비면 0, 상대가 닫힌 BACK_HODNOTA 쓰기는 -EPIPE다. 쓰기는 짧게 완료될 číslo 있다. 큐 용량은 끝점마다 1024바이트이고 한 시스템 호출은 maximum 512바이트를 옮긴다. nadřazený_HODNOTA 리스너를 닫으면 아직 accept하지 않은 연결도 회수한다. externí_HODNOTA 연결은 lwIP TCP를 사용하며 externí_HODNOTA dostat_HODNOTA 버퍼는 4096바이트다. skutečný_data GENET NIC 드라이버는 없다.

협력 počkej_HODNOTA(17)는 일반 선점형 sleep/scheduler 구현이 아니다. 호출마다 maximum 100 ms 동안 통신을 처리하고 uživatelský_prostor Provést_příkaz 기한을 갱신한다. sada 설치기의 비차단 TCP 대기에 사용한다.
