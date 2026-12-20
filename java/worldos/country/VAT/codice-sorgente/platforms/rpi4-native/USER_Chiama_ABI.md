# nativo ARM64 spazio_utente Esegui_comando ABI v1

이 ABI는 `platforms/rpi4-native`의 제한된 freestanding Esegui_comando 환경이다. Linux AArch64 ABI나 POSIX 전체 구현이 아니다. **OpenJDK/JRE, CPython, libc, libstdc++는 아직 이식되지 않았다.**

ELF 로더는 file 확장자 대신 effettivo_dati ELF 헤더를 검사한다. valoreDelFondo nativo ABI와 별도로 `run --linux FILE`에 제한된 Linux ARM64 statico_VALORE Esegui_comando file 경로를 추가했다. 두 시스템 invocaRoutine 번호표를 혼합하지 않는다. [ELF·Linux ABI 매뉴얼](eseguibile_ABI.md).

## ELF와 Esegui_comando 수명

- ELF64 little endian, ET_EXEC, EM_AARCH64, 버전 1, e_flags=0.
- app_f5044b9b 헤더 massimo 16개. PT_LOAD는 Lettura 가능, 4 KiB allineare_VALORE, 페이지 간 annidamento_VALORE 없음, filesz≤memsz, BLD_foto e_mail ritagliare 안이어야 한다. W+X는 거부한다.
- 진입점은 file 내용이 있는 Esegui_comando 세그먼트 안의 4바이트 allineare_VALORE 주소다.
- PT_NOTE에 Nome `JKOROS\0`(namesz=7), type=1, descsz=4, 버전 1의 little endian uint32가 필요하다. SDK의 `start.o`primoOperando 넣는다.
- PT_DYNAMIC/PT_INTERP/PT_TLS 등은 거부한다. 동적 재배치·공유 Catalogo·TLS 로더가 없다.
- 커널에 포함한 ELF 묶음을 검증하고 별도 spazio_utente 메모리에 복사한 BACK_VALORE EL0로 진입한다. 커널에 함수로 statico_VALORE 링크해 호출하는 Indietro_articolo `cpp_test`와 다르다.
- 내장 프로그램은 `demo.elf`, `fault.elf`의 8개 proteggere_VALORE prove MODA_VALORE, `network.elf`, nativo Java strumenti, MicroPython이다. 셸의 `load`/`run FILE`로 RAM의 16KiB 이하 ELF도 같은 convalidare 경로로 실행한다.
- `_start`primoOperando `user_start`를 호출하고 `.init_array` → `START_USER_app(int)` → `.fini_array` 순서로 실행한 BACK_VALORE exit 호출을 수행한다. 인수는 invocaRoutine 15로 읽으며 표준 argc/argv/envp operando_Pila 배치는 없다.
- 한 번에 한 spazio_utente 프로그램이 CPU에서 실행된다. 네 터미널에 각 하나씩 interattivo 프로그램을 일시 정지해 보관할 numero 있다. reparto_IT_normale Esci_app·eccezione·valore 초과 시 커널에 복귀하고 열린 file/소켓을 닫으며 spazio_utente 페이지 권한을 제거한다.
- statico_VALORE 생성자와 자동 객체의 RAII 소멸자를 시험했다. `__cxa_atexit`, 표준 C++ eccezione/RTTI/STL, 일반적인 전역 oggetto_VALORE Esci_app 등록은 제공하지 않는다.

## 주소와 proteggere_VALORE

| 가상 e_mail ritagliare | 용도 |
|---|---|
| 0x02000000–0x02bfffff | ELF BLD_foto, massimo 12 MiB |
| 0x02c00000–0x02ecffff | brk heap_VALORE, massimo 2880 KiB |
| 0x02ed0000–0x02efffff | 미매핑 SMS_intervallo/operando_Pila valoreDelFondo proteggere_VALORE SMS_intervallo |
| 0x02f00000–0x02ffffff | 1 MiB spazio_utente operando_Pila |

nativo JVM의 Corso_VALORE·oggetto_VALORE 자료를 수용하도록 spazio_utente 창을 16 MiB로 확장했다. app_f5044b9b 헤더의 Consenti_VALORE ritagliare, 페이지 privilegio_VALORE Verifiche, SDK 링커 script_VALORE 및 proteggere_VALORE 시험이 같은 배치를 사용한다. 기존에 brk avvia 주소를 상수로 가정한 프로그램은 새 SDK로 retry_VALORE 빌드한다. 일반 프로그램은 invocaRoutine 8로 Regolari_articolo brk를 조회한다.

Esegui_comando 코드는 EL0 Lettura/실행만, dati·heap_VALORE·스택은 EL0 Lettura/쓰기만 허용한다. valoreDelResto kernel_VALORE RAM·cellulare_VALORE MMIO에는 EL0 권한을 주지 않는다. 이번 W^X 보장은 **spazio_utente 페이지에 대한 것**이다. kernel identity map의 전체 privilegio_VALORE 분할이나 다중 프로세스 e_mail e_mail_area 전환을 구현했다고 의미하지 않는다.

커널은 `-mgeneral-regs-only`로 빌드한다. spazio_utente C/C++는 FP/SIMD를 허용하고, spazio_utente punto_di_ingresso_VALORE 시 vettore_VALORE 레지스터와 FPCR/FPSR를 초기화한다. kernel_VALORE 복귀용 callee-saved FP 상태를 보관한다. syscall/IRQ의 C 처리부는 FP 레지스터를 사용하지 않는다. 향후 여러 spazio_utente 스레드를 전환할 때에는 각 스레드의 전체 FP contesto_VALORE 보존을 별도로 구현해야 한다.

GIC-400의 물리 타이머 IRQ로 약 2초의 Esegui_comando 기한을 적용한다. SVC 없는 무한 반복도 종료한다. 시스템 invocaRoutine avvia 시 기한을 검사하지만 EL1 Processi_VALORE_voce 중에는 IRQ를 마스킹하므로 긴 uscitaTesto/Paint_schermata 호출의 종료는 지연될 numero 있다. 이것은 app_f5044b9b Esegui_comando 기한이며 일반 선점 스케줄러가 아니다.

## 시스템 invocaRoutine

`svc #0`, INDICE x8, argomenti x0…x5, risultato x0. 실패는 negativo_VALORE errore 번호다. `libposix-kor-user.a`는 이를 -1과 `numero_errore`로 바꾼다. spazio_utente 프로그램의 errno는 Regolari_articolo 단일 Esegui_comando 흐름용이며 pthread TLS가 아니다.

| INDICE | invocaRoutine | argomenti |
|---:|---|---|
| 0 | ABI 버전 | 없음, 1 Reso_KR |
| 1 | write | fd, buffer, count |
| 2 | read | fd, buffer, count |
| 3 | open | NUL Esci_app percorso, flags; mode는 저장하지 않음 |
| 4 | close | file 또는 루프백 socket_VALORE fd |
| 5 | lseek | fd, signed offset, origin |
| 6 | exit | 하위 8비트 Esci_app Stato_VALORE |
| 7 | millisecondo | avvio_macchina statoSuccessivo 32비트 카운터; wrap 가능, POSIX clock_gettime 아님 |
| 8 | brk | 0이면 Regolari_articolo estremoFinale, 그 외 새 estremoFinale; valoreMappato estensione_VALORE 시 새 페이지 inizializza |
| 9 | file Dimensione | fd; fstat ABI 아님 |
| 10 | ftruncate | fd, length |
| 11 | unlink | NUL Esci_app percorso |
| 12 | fsync | fd; RAM 파일은 ENOSYS |
| 13 | rettangolo | x, y, RGB32 VALORE, width, height |
| 14 | UART byte_VALORE | input_VALORE 없음은 -1, POSIX read와 별도 valoreAusiliario invocaRoutine |
| 15 | Esegui_comando argomenti | index, buffer, capacity; index=UINTPTR_MAX이면 articolo_CONTA_NUMERI, 나머지는 UTF-8 durata_VALORE Reso_KR 및 NUL Esci_app copiare_VALORE |
| 16 | interattivo tty | 0: avvia/Regolari_articolo riga_VALORE·colonna_VALORE Reso_KR, 1: input_VALORE aspetta_VALORE(dati 없음 -11), 2: Esci_app, 3: Regolari_articolo Dimensione query_VALORE(상위 16비트 riga_VALORE, 하위 16비트 colonna_VALORE) |
| 17 | 협력 aspetta_VALORE | millisecondo(0~100); comunicazione·FTP를 처리하며 CPU 기한 aggiornare |
| 18 | percorso Attività | NUL Esci_app percorso, Azione(0: Kind_VALORE, 1: mkdir, 2: rmdir); Kind_VALORE 0: 없음, 1: file, 2: elenco_VALORE |
| 20 | GUI elemento_VALORE | Azione, elemento_VALORE INDICE, VALORE 4개; nativo Swing peer 전용 |
| 21 | GUI testo | elemento_VALORE INDICE, uint32 코드포인트 array_VALORE, durata_VALORE(≤127) |
| 22 | schermata Dimensione | x0=0: effettivo_dati larghezza, x0=1: effettivo_dati altezza_VALORE; 다른 값은 -EINVAL, schermata 없음은 -ENODEV |
| 32 | socket | domain, type, protocol |
| 33 | bind | fd, sockaddr, address length |
| 34 | sendto | fd, buffer, count, flags, sockaddr, address length |
| 35 | recvfrom | fd, buffer, count, flags, peer sockaddr, length pointer |
| 36 | getsockname | fd, sockaddr, length pointer |
| 37 | connect | 연결형 fd, sockaddr, address length |
| 38 | listen | 연결형 fd, backlog; effettivo_dati aspetta_VALORE massimo 4개 |
| 39 | accept | 연결형 fd, 0, 0; peer e_mail 반환은 아직 없음 |

nonSupportato 호출은 -ENOSYS이다. 모든 spazio_utente 포인터와 해당 페이지의 Lettura/Scrittura 권한을 확인한다. 파일은 3…18의 프로세스별 서술자를 kernel_VALORE 서술자로 변환한다. 0은 Regolari_articolo 셸의 표준 input_VALORE(UART 또는 리다이렉션/파이프), 1은 표준 uscitaTesto(UART/GUI 또는 리다이렉션/파이프), 2는 UART/GUI valoreDiagnostico 출력이다. UART에 읽을 자료가 없으면 -EAGAIN, file/파이프 input_VALORE 끝이면 read가 0을 반환한다. 출력은 file/파이프에서 LF를 그대로 유지하고 UART에서만 CRLF로 표시한다. 파이프는 16 KiB 순차 버퍼이며 프로세스 간 동시 파이프/PTY는 아니다. read/write 요청은 65536바이트 이하이며, RAM 파일은 massimo 64개, 각각 16384바이트다. file 경로는 Regolari_articolo Shell 경로에 대한 peer_VALORE percorso 또는 `/`로 시작하는 절대 경로이며 UTF-8 63바이트까지다. 디렉터리 generare·빈 elenco_VALORE rimuovere_voce·Kind_VALORE 조회는 invocaRoutine 18로도 제공한다. Regolari_articolo percorso 변경은 Shell 내장 cd가 담당한다. 그래픽 요청은 invocaRoutine 22로 조회한 effettivo_dati schermata Dimensione 안의 직사각형만 허용한다. 프레임버퍼 e_mail 자체는 사용자에게 노출하지 않는다.

힙의 페이지 unità_VALORE 축소·재확장에서 retry_VALORE 노출하는 페이지는 0으로 만든다. 같은 페이지 안에서 brk만 줄였다 늘리는 경우에는 해당 페이지 내용이 남을 numero 있다. malloc/free나 mmap/mprotect의 구현은 아니다.

인수는 massimo 8개·각 255바이트다. 잘못된 번호는 -EINVAL, 작은 버퍼는 -ENAMETOOLONG, Scrittura 불가능한 포인터는 -EFAULT다. `run FILE [ARGS]`는 파일명을 argomenti 0으로 포함한다. `javac`/`java`/`python`은 istruzione_VALORE_4c26ea1b 자체를 제외한 토큰을 전달한다. 인수는 kernel_VALORE conservaValore 자료를 spazio_utente 버퍼로 복사하며 kernel_VALORE 포인터를 반환하지 않는다.

## UDP 루프백의 계약

바깥 IPv4는 lwIP/SLIP로 확장했다. 기존 fd/구조체/puntatore Verifiche 규약을 유지하며 0.0.0.0 또는 10.0.2.15에 bind한 끝점을 바깥 통신에 연결한다. 127.0.0.1에 명시적으로 bind한 UDP는 루프백에 한정한다. esterno_VALORE TCP connect는 비차단 -EINPROGRESS(-115)를 반환할 numero 있으므로 같은 주소로 재시도하여 완료를 확인한다. [Esegui_comando/valoreLimite](TrasferimentoFileECompilazione.md).

`cloud_serie`, `socket_di_datagramma`, trasferire_protocollo 0/`datagramma_protocollo`을 허용한다. `struct cloud_socket_e_mail`는 16바이트이며 주소갈래는 cellulare_VALORE SEQUENZA_VALORE, 접속번호와 indirizzo_Internet.주소값은 rete_VALORE 차례다. 호환용 pk_sockaddr_in도 같은 배치지만 독립 자료형이다. Italiano 함수는 직접 SVC를 호출하는 effettivo_dati 함수이며 표준 이름으로 치환하는 매크로가 아니다. host Linux 헤더를 섞지 않는다.

- 목적지는 127.0.0.1만 Consenti_VALORE. bind는 0.0.0.0 또는 127.0.0.1, port=0이면 49152…65535에서 빈 창구를 고른다.
- 미바인드 소켓의 primoElemento 전송은 valoreTemporaneo 창구를 바인드한다. 같은 창구의 중복 bind는 EADDRINUSE.
- massimo 8개 socket_VALORE, 각 큐 4개, 전문은 0…512바이트. 빈 전문도 소비된다.
- ricevere_VALORE 버퍼가 작으면 복사할 부분만 반환하고 전문의 나머지는 버린다. peer e_mail/창구를 반환한다.
- flags는 Regolari_articolo 0만 Supporto_VALORE. 비차단 수신의 빈 큐 및 inviare_VALORE target 큐 포화는 EAGAIN이다.
- target porta_VALORE 없음은 ECONNREFUSED, 512바이트 초과는 EMSGSIZE, 루프백에 명시적으로 바인드한 UDP의 esterno_VALORE IP는 ENETUNREACH, UDP 소켓에 잘못된 규약을 지정하면 EPROTONOSUPPORT. SOCK_STREAM은 별도 연결형 루프백에서 제공한다.
- esterno_VALORE IPv4 TCP/UDP 헤더·체크섬·재전송은 lwIP가 처리한다. effettivo_dati GENET/Wi-Fi NIC, poll/select, setsockopt는 아직 없다. 연결형 루프백의 connect/listen/accept는 valoreDelFondo estensione_VALORE ABI로 제공한다.

## 커널로 돌아오는 risultato

Java의 `scheda.eseguire_USER_app(index)`는 reparto_IT_normale exit Stato_VALORE 0…255 또는 Avanti_articolo 값을 받는다. GUI는 실패를 표시하고 셸을 유지한다.

| VALORE | 의미 |
|---:|---|
| -8 | ELF/ABI/e_mail/privilegio_VALORE convalidare errore_VALORE |
| -16 | spazio_utente app_f5044b9b annidamento_VALORE Esegui_comando rifiutare_VALORE |
| -22 | 등록되지 않은 app_f5044b9b INDICE |
| -1001 | spazio_utente dati accesso_voce eccezione |
| -1002 | spazio_utente istruzione_VALORE_4c26ea1b accesso_voce eccezione |
| -1003 | 특권/nonSupportato comando 등 spazio_utente eccezione |
| -1004 | spazio_utente Esegui_comando 기한 초과 |
| -1005 | interattivo spazio_utente app_f5044b9b 일시 arrestaEsecuzione; kernel_VALORE Shell 전용 risultato |

이는 완성된 POSIX signal/wait 상태가 아닌 Regolari_articolo nativo 실행기의 valoreDiagnostico 규약이다.


## 여러 터미널의 spazio_utente contesto_VALORE

interattivo tty/GUI 대기를 명시적으로 시작한 프로그램은 input_VALORE 대기에서 약 2초 기한을 갱신한다. aspetta_VALORE 없이 무한 반복하면 타이머로 종료한다. 파이프/리다이렉션/복합 comando/스크립트에서 interattivo 시작은 -ENOTSUP로 거부한다. vi와 Swing의 이벤트 루프가 이 API를 사용한다.

다른 창으로 전환하면 Avanti_articolo aspetta_VALORE SVC에서 EL0 문맥을 저장하고 해당 SVC를 재실행할 위치에서 재개한다. x0…x30, SP/PC/PSTATE, v0…v31, FPCR/FPSR, valoreMappato·heap_VALORE·Esegui_comando argomenti·file/socket_VALORE 소유권을 보관한다. 스냅샷은 kernel_VALORE 전용 물리 e_mail 0x04000000…0x07ffffff(네 slot_VALORE ×16 MiB)에 저장한다. Regolari_articolo attivo EL0 e_mail 창은 종전 0x02000000…0x02ffffff를 사용한다. 스냅샷 저장소는 EL0에서 접근할 numero 없다. fork/exec/wait, SMP 또는 일반 선점형 프로세스 스케줄러의 구현은 아니다.

SVC 40은 소유한 연결형 소켓의 peer_VALORE hardware_porta 번호를 반환한다(nativo JVM용 intero query_VALORE).

연결형 루프백 fd는 40…55, UDP fd는 32…39다. Esci_app/terminale X 닫기에서 해당 프로그램의 file·소켓을 회수한다. 연결형 읽기의 dati 없음은 -EAGAIN, 상대가 닫고 버퍼도 비면 0, 상대가 닫힌 BACK_VALORE 쓰기는 -EPIPE다. 쓰기는 짧게 완료될 numero 있다. 큐 용량은 끝점마다 1024바이트이고 한 시스템 호출은 massimo 512바이트를 옮긴다. padre_VALORE 리스너를 닫으면 아직 accept하지 않은 연결도 회수한다. esterno_VALORE 연결은 lwIP TCP를 사용하며 esterno_VALORE ricevere_VALORE 버퍼는 4096바이트다. effettivo_dati GENET NIC 드라이버는 없다.

협력 aspetta_VALORE(17)는 일반 선점형 sleep/scheduler 구현이 아니다. 호출마다 massimo 100 ms 동안 통신을 처리하고 spazio_utente Esegui_comando 기한을 갱신한다. aggregare 설치기의 비차단 TCP 대기에 사용한다.
