# Eigen ARM64 gebruikersruimte Uitvoeren_opdracht ABI v1

이 ABI는 `platforms/rpi4-native`의 제한된 freestanding Uitvoeren_opdracht 환경이다. Linux AArch64 ABI나 POSIX 전체 구현이 아니다. **OpenJDK/JRE, CPython, libc, libstdc++는 아직 이식되지 않았다.**

ELF 로더는 bestand 확장자 대신 werkelijk_gegevens ELF 헤더를 검사한다. bodemwaarde Eigen ABI와 별도로 `run --linux FILE`에 제한된 Linux ARM64 statisch_WAARDE Uitvoeren_opdracht bestand 경로를 추가했다. 두 시스템 roepAan 번호표를 혼합하지 않는다. [ELF·Linux ABI 매뉴얼](ABIVoorUitvoerbareBestanden.md).

## ELF와 Uitvoeren_opdracht 수명

- ELF64 little endian, ET_EXEC, EM_AARCH64, 버전 1, e_flags=0.
- app_f5044b9b 헤더 maximum 16개. PT_LOAD는 Lezen 가능, 4 KiB uitlijnen_WAARDE, 페이지 간 nesting_WAARDE 없음, filesz≤memsz, build_kopie ADRES clip 안이어야 한다. W+X는 거부한다.
- 진입점은 bestand 내용이 있는 Uitvoeren_opdracht 세그먼트 안의 4바이트 uitlijnen_WAARDE 주소다.
- PT_NOTE에 Naam `JKOROS\0`(namesz=7), type=1, descsz=4, 버전 1의 little endian uint32가 필요하다. SDK의 `start.o`eersteOperand 넣는다.
- PT_DYNAMIC/PT_INTERP/PT_TLS 등은 거부한다. 동적 재배치·공유 bibliotheek·TLS 로더가 없다.
- 커널에 포함한 ELF 묶음을 검증하고 별도 gebruikersruimte 메모리에 복사한 BACK_WAARDE EL0로 진입한다. 커널에 함수로 statisch_WAARDE 링크해 호출하는 Vorige_item `cpp_test`와 다르다.
- 내장 프로그램은 `demo.elf`, `fault.elf`의 8개 beschermen_WAARDE tests MODUS_WAARDE, `network.elf`, Eigen Java hulpmiddelen, MicroPython이다. 셸의 `load`/`run FILE`로 RAM의 16KiB 이하 ELF도 같은 valideren 경로로 실행한다.
- `_start`eersteOperand `user_start`를 호출하고 `.init_array` → `START_gebruiker_app(int)` → `.fini_array` 순서로 실행한 BACK_WAARDE exit 호출을 수행한다. 인수는 roepAan 15로 읽으며 표준 argc/argv/envp operand_stack 배치는 없다.
- 한 번에 한 gebruikersruimte 프로그램이 CPU에서 실행된다. 네 터미널에 각 하나씩 interactief 프로그램을 일시 정지해 보관할 nummer 있다. informatie_normaal Einde_app·uitzondering·TIJD_WAARDE 초과 시 커널에 복귀하고 열린 bestand/소켓을 닫으며 gebruikersruimte 페이지 권한을 제거한다.
- statisch_WAARDE 생성자와 자동 객체의 RAII 소멸자를 시험했다. `__cxa_atexit`, 표준 C++ uitzondering/RTTI/STL, 일반적인 전역 object_WAARDE Einde_app 등록은 제공하지 않는다.

## 주소와 beschermen_WAARDE

| 가상 ADRES clip | 용도 |
|---|---|
| 0x02000000–0x02bfffff | ELF build_kopie, maximum 12 MiB |
| 0x02c00000–0x02ecffff | brk heap_WAARDE, maximum 2880 KiB |
| 0x02ed0000–0x02efffff | 미매핑 sms_bereik/operand_stack bodemwaarde beschermen_WAARDE sms_bereik |
| 0x02f00000–0x02ffffff | 1 MiB gebruikersruimte operand_stack |

Eigen JVM의 les_WAARDE·object_WAARDE 자료를 수용하도록 gebruikersruimte 창을 16 MiB로 확장했다. app_f5044b9b 헤더의 Toestaan_WAARDE clip, 페이지 machtiging_WAARDE Controles, SDK 링커 script_WAARDE 및 beschermen_WAARDE 시험이 같은 배치를 사용한다. 기존에 brk starten 주소를 상수로 가정한 프로그램은 새 SDK로 opnieuw_proberen_WAARDE 빌드한다. 일반 프로그램은 roepAan 8로 actueel_item brk를 조회한다.

Uitvoeren_opdracht 코드는 EL0 Lezen/실행만, gegevens·heap_WAARDE·스택은 EL0 Lezen/쓰기만 허용한다. restNaDeling kernel_WAARDE RAM·mobiel_WAARDE MMIO에는 EL0 권한을 주지 않는다. 이번 W^X 보장은 **gebruikersruimte 페이지에 대한 것**이다. kernel identity map의 전체 machtiging_WAARDE 분할이나 다중 프로세스 ADRES ADRES_regio 전환을 구현했다고 의미하지 않는다.

커널은 `-mgeneral-regs-only`로 빌드한다. gebruikersruimte C/C++는 FP/SIMD를 허용하고, gebruikersruimte beginpunt_WAARDE 시 vector_WAARDE 레지스터와 FPCR/FPSR를 초기화한다. kernel_WAARDE 복귀용 callee-saved FP 상태를 보관한다. syscall/IRQ의 C 처리부는 FP 레지스터를 사용하지 않는다. 향후 여러 gebruikersruimte 스레드를 전환할 때에는 각 스레드의 전체 FP context_WAARDE 보존을 별도로 구현해야 한다.

GIC-400의 물리 타이머 IRQ로 약 2초의 Uitvoeren_opdracht 기한을 적용한다. SVC 없는 무한 반복도 종료한다. 시스템 roepAan starten 시 기한을 검사하지만 EL1 Proces_WAARDE_invoer 중에는 IRQ를 마스킹하므로 긴 tekstuitvoer/Paint_scherm 호출의 종료는 지연될 nummer 있다. 이것은 app_f5044b9b Uitvoeren_opdracht 기한이며 일반 선점 스케줄러가 아니다.

## 시스템 roepAan

`svc #0`, INDEX x8, argumenten x0…x5, resultaat x0. 실패는 negatieveWaarde fout 번호다. `libposix-kor-user.a`는 이를 -1과 `foutnummer`로 바꾼다. gebruikersruimte 프로그램의 errno는 actueel_item 단일 Uitvoeren_opdracht 흐름용이며 pthread TLS가 아니다.

| INDEX | roepAan | argumenten |
|---:|---|---|
| 0 | ABI 버전 | 없음, 1 Retour_HR |
| 1 | write | fd, buffer, count |
| 2 | read | fd, buffer, count |
| 3 | open | NUL Einde_app pad, flags; mode는 저장하지 않음 |
| 4 | close | bestand 또는 루프백 socket_WAARDE fd |
| 5 | lseek | fd, signed offset, origin |
| 6 | exit | 하위 8비트 Einde_app Status_WAARDE |
| 7 | milliseconde | machineopstart toestandErna 32비트 카운터; wrap 가능, POSIX clock_gettime 아님 |
| 8 | brk | 0이면 actueel_item einde, 그 외 새 einde; gekoppeldeWaarde extensie_WAARDE 시 새 페이지 initialiseren |
| 9 | bestand Grootte | fd; fstat ABI 아님 |
| 10 | ftruncate | fd, length |
| 11 | unlink | NUL Einde_app pad |
| 12 | fsync | fd; RAM 파일은 ENOSYS |
| 13 | rechthoek | x, y, RGB32 WAARDE, width, height |
| 14 | UART byte_WAARDE | invoer_WAARDE 없음은 -1, POSIX read와 별도 hulpwaarde roepAan |
| 15 | Uitvoeren_opdracht argumenten | index, buffer, capacity; index=UINTPTR_MAX이면 item_AANTAL, 나머지는 UTF-8 tijdsduur_WAARDE Retour_HR 및 NUL Einde_app kopiëren_WAARDE |
| 16 | interactief tty | 0: starten/actueel_item RIJ_WAARDE·KOLOM_WAARDE Retour_HR, 1: invoer_WAARDE wachten_WAARDE(gegevens 없음 -11), 2: Einde_app, 3: actueel_item Grootte query_WAARDE(상위 16비트 RIJ_WAARDE, 하위 16비트 KOLOM_WAARDE) |
| 17 | 협력 wachten_WAARDE | milliseconde(0~100); communicatie·FTP를 처리하며 CPU 기한 vernieuwen |
| 18 | pad voerTaakUit | NUL Einde_app pad, Actie(0: soort_WAARDE, 1: mkdir, 2: rmdir); soort_WAARDE 0: 없음, 1: bestand, 2: map_WAARDE |
| 20 | GUI element_WAARDE | Actie, element_WAARDE INDEX, WAARDE 4개; Eigen Swing peer 전용 |
| 21 | GUI tekst | element_WAARDE INDEX, uint32 코드포인트 MATRIX_WAARDE, tijdsduur_WAARDE(≤127) |
| 22 | scherm Grootte | x0=0: werkelijk_gegevens breedte, x0=1: werkelijk_gegevens hoogte_WAARDE; 다른 값은 -EINVAL, scherm 없음은 -ENODEV |
| 32 | socket | domain, type, protocol |
| 33 | bind | fd, sockaddr, address length |
| 34 | sendto | fd, buffer, count, flags, sockaddr, address length |
| 35 | recvfrom | fd, buffer, count, flags, peer sockaddr, length pointer |
| 36 | getsockname | fd, sockaddr, length pointer |
| 37 | connect | 연결형 fd, sockaddr, address length |
| 38 | listen | 연결형 fd, backlog; werkelijk_gegevens wachten_WAARDE maximum 4개 |
| 39 | accept | 연결형 fd, 0, 0; peer ADRES 반환은 아직 없음 |

wordtNietOndersteund 호출은 -ENOSYS이다. 모든 gebruikersruimte 포인터와 해당 페이지의 Lezen/Schrijven 권한을 확인한다. 파일은 3…18의 프로세스별 서술자를 kernel_WAARDE 서술자로 변환한다. 0은 actueel_item 셸의 표준 invoer_WAARDE(UART 또는 리다이렉션/파이프), 1은 표준 tekstuitvoer(UART/GUI 또는 리다이렉션/파이프), 2는 UART/GUI diagnostischeWaarde 출력이다. UART에 읽을 자료가 없으면 -EAGAIN, bestand/파이프 invoer_WAARDE 끝이면 read가 0을 반환한다. 출력은 bestand/파이프에서 LF를 그대로 유지하고 UART에서만 CRLF로 표시한다. 파이프는 16 KiB 순차 버퍼이며 프로세스 간 동시 파이프/PTY는 아니다. read/write 요청은 65536바이트 이하이며, RAM 파일은 maximum 64개, 각각 16384바이트다. bestand 경로는 actueel_item Shell 경로에 대한 peer_WAARDE pad 또는 `/`로 시작하는 절대 경로이며 UTF-8 63바이트까지다. 디렉터리 genereren·빈 map_WAARDE verwijderen_invoer·soort_WAARDE 조회는 roepAan 18로도 제공한다. actueel_item pad 변경은 Shell 내장 cd가 담당한다. 그래픽 요청은 roepAan 22로 조회한 werkelijk_gegevens scherm Grootte 안의 직사각형만 허용한다. 프레임버퍼 ADRES 자체는 사용자에게 노출하지 않는다.

힙의 페이지 les_WAARDE_7c611f50 축소·재확장에서 opnieuw_proberen_WAARDE 노출하는 페이지는 0으로 만든다. 같은 페이지 안에서 brk만 줄였다 늘리는 경우에는 해당 페이지 내용이 남을 nummer 있다. malloc/free나 mmap/mprotect의 구현은 아니다.

인수는 maximum 8개·각 255바이트다. 잘못된 번호는 -EINVAL, 작은 버퍼는 -ENAMETOOLONG, Schrijven 불가능한 포인터는 -EFAULT다. `run FILE [ARGS]`는 파일명을 argumenten 0으로 포함한다. `javac`/`java`/`python`은 instructie_WAARDE 자체를 제외한 토큰을 전달한다. 인수는 kernel_WAARDE bewaarWaarde 자료를 gebruikersruimte 버퍼로 복사하며 kernel_WAARDE 포인터를 반환하지 않는다.

## UDP 루프백의 계약

바깥 IPv4는 lwIP/SLIP로 확장했다. 기존 fd/구조체/wijzer Controles 규약을 유지하며 0.0.0.0 또는 10.0.2.15에 bind한 끝점을 바깥 통신에 연결한다. 127.0.0.1에 명시적으로 bind한 UDP는 루프백에 한정한다. extern_WAARDE TCP connect는 비차단 -EINPROGRESS(-115)를 반환할 nummer 있으므로 같은 주소로 재시도하여 완료를 확인한다. [Uitvoeren_opdracht/limietwaarde](BestandsoverdrachtEnCompilatie.md).

`mesh_Gezin`, `datagramsocket`, transfer_protocol 0/`datagram_protocol`을 허용한다. `struct mesh_socket_ADRES`는 16바이트이며 주소갈래는 mobiel_WAARDE REEKS_WAARDE, 접속번호와 internetadres.주소값은 net_WAARDE 차례다. 호환용 pk_sockaddr_in도 같은 배치지만 독립 자료형이다. Nederlands 함수는 직접 SVC를 호출하는 werkelijk_gegevens 함수이며 표준 이름으로 치환하는 매크로가 아니다. host Linux 헤더를 섞지 않는다.

- 목적지는 127.0.0.1만 Toestaan_WAARDE. bind는 0.0.0.0 또는 127.0.0.1, port=0이면 49152…65535에서 빈 창구를 고른다.
- 미바인드 소켓의 eersteElement 전송은 tijdelijkeWaarde 창구를 바인드한다. 같은 창구의 중복 bind는 EADDRINUSE.
- maximum 8개 socket_WAARDE, 각 큐 4개, 전문은 0…512바이트. 빈 전문도 소비된다.
- ontvangen_WAARDE 버퍼가 작으면 복사할 부분만 반환하고 전문의 나머지는 버린다. peer ADRES/창구를 반환한다.
- flags는 actueel_item 0만 steun_WAARDE. 비차단 수신의 빈 큐 및 e_mailen_WAARDE doel 큐 포화는 EAGAIN이다.
- doel poort_WAARDE 없음은 ECONNREFUSED, 512바이트 초과는 EMSGSIZE, 루프백에 명시적으로 바인드한 UDP의 extern_WAARDE IP는 ENETUNREACH, UDP 소켓에 잘못된 규약을 지정하면 EPROTONOSUPPORT. SOCK_STREAM은 별도 연결형 루프백에서 제공한다.
- extern_WAARDE IPv4 TCP/UDP 헤더·체크섬·재전송은 lwIP가 처리한다. werkelijk_gegevens GENET/Wi-Fi NIC, poll/select, setsockopt는 아직 없다. 연결형 루프백의 connect/listen/accept는 bodemwaarde extensie_WAARDE ABI로 제공한다.

## 커널로 돌아오는 resultaat

Java의 `Bord.uitvoeren_gebruiker_app(index)`는 informatie_normaal exit Status_WAARDE 0…255 또는 Volgende_item 값을 받는다. GUI는 실패를 표시하고 셸을 유지한다.

| WAARDE | 의미 |
|---:|---|
| -8 | ELF/ABI/ADRES/machtiging_WAARDE valideren fout_WAARDE |
| -16 | gebruikersruimte app_f5044b9b nesting_WAARDE Uitvoeren_opdracht weigeren_WAARDE |
| -22 | 등록되지 않은 app_f5044b9b INDEX |
| -1001 | gebruikersruimte gegevens toegang_invoer uitzondering |
| -1002 | gebruikersruimte instructie_WAARDE toegang_invoer uitzondering |
| -1003 | 특권/wordtNietOndersteund opdracht 등 gebruikersruimte uitzondering |
| -1004 | gebruikersruimte Uitvoeren_opdracht 기한 초과 |
| -1005 | interactief gebruikersruimte app_f5044b9b 일시 stopUitvoering; kernel_WAARDE Shell 전용 resultaat |

이는 완성된 POSIX signal/wait 상태가 아닌 actueel_item Eigen 실행기의 diagnostischeWaarde 규약이다.


## 여러 터미널의 gebruikersruimte context_WAARDE

interactief tty/GUI 대기를 명시적으로 시작한 프로그램은 invoer_WAARDE 대기에서 약 2초 기한을 갱신한다. wachten_WAARDE 없이 무한 반복하면 타이머로 종료한다. 파이프/리다이렉션/복합 opdracht/스크립트에서 interactief 시작은 -ENOTSUP로 거부한다. vi와 Swing의 이벤트 루프가 이 API를 사용한다.

다른 창으로 전환하면 Volgende_item wachten_WAARDE SVC에서 EL0 문맥을 저장하고 해당 SVC를 재실행할 위치에서 재개한다. x0…x30, SP/PC/PSTATE, v0…v31, FPCR/FPSR, gekoppeldeWaarde·heap_WAARDE·Uitvoeren_opdracht argumenten·bestand/socket_WAARDE 소유권을 보관한다. 스냅샷은 kernel_WAARDE 전용 물리 ADRES 0x04000000…0x07ffffff(네 sleuf_WAARDE ×16 MiB)에 저장한다. actueel_item Actief EL0 ADRES 창은 종전 0x02000000…0x02ffffff를 사용한다. 스냅샷 저장소는 EL0에서 접근할 nummer 없다. fork/exec/wait, SMP 또는 일반 선점형 프로세스 스케줄러의 구현은 아니다.

SVC 40은 소유한 연결형 소켓의 peer_WAARDE hardware_poort 번호를 반환한다(Eigen JVM용 geheel_getal query_WAARDE).

연결형 루프백 fd는 40…55, UDP fd는 32…39다. Einde_app/terminal X 닫기에서 해당 프로그램의 bestand·소켓을 회수한다. 연결형 읽기의 gegevens 없음은 -EAGAIN, 상대가 닫고 버퍼도 비면 0, 상대가 닫힌 BACK_WAARDE 쓰기는 -EPIPE다. 쓰기는 짧게 완료될 nummer 있다. 큐 용량은 끝점마다 1024바이트이고 한 시스템 호출은 maximum 512바이트를 옮긴다. bovenliggend_WAARDE 리스너를 닫으면 아직 accept하지 않은 연결도 회수한다. extern_WAARDE 연결은 lwIP TCP를 사용하며 extern_WAARDE ontvangen_WAARDE 버퍼는 4096바이트다. werkelijk_gegevens GENET NIC 드라이버는 없다.

협력 wachten_WAARDE(17)는 일반 선점형 sleep/scheduler 구현이 아니다. 호출마다 maximum 100 ms 동안 통신을 처리하고 gebruikersruimte Uitvoeren_opdracht 기한을 갱신한다. bundel 설치기의 비차단 TCP 대기에 사용한다.
