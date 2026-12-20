# nativo ARM64 espaço_do_utilizador Executar_comando ABI v1

이 ABI는 `platforms/rpi4-native`의 제한된 freestanding Executar_comando 환경이다. Linux AArch64 ABI나 POSIX 전체 구현이 아니다. **OpenJDK/JRE, CPython, libc, libstdc++는 아직 이식되지 않았다.**

ELF 로더는 ficheiro 확장자 대신 real_dados ELF 헤더를 검사한다. valorDoFundo nativo ABI와 별도로 `run --linux FILE`에 제한된 Linux ARM64 estático_VALOR Executar_comando ficheiro 경로를 추가했다. 두 시스템 invocarRotina 번호표를 혼합하지 않는다. [ELF·Linux ABI 매뉴얼](executável_ABI.md).

## ELF와 Executar_comando 수명

- ELF64 little endian, ET_EXEC, EM_AARCH64, 버전 1, e_flags=0.
- app_f5044b9b 헤더 valorMáximo 16개. PT_LOAD는 Leitura 가능, 4 KiB alinhar_VALOR, 페이지 간 aninhamento_VALOR 없음, filesz≤memsz, BLD_foto Endereço recortar 안이어야 한다. W+X는 거부한다.
- 진입점은 ficheiro 내용이 있는 Executar_comando 세그먼트 안의 4바이트 alinhar_VALOR 주소다.
- PT_NOTE에 Nome `JKOROS\0`(namesz=7), type=1, descsz=4, 버전 1의 little endian uint32가 필요하다. SDK의 `start.o`primeiroOperando 넣는다.
- PT_DYNAMIC/PT_INTERP/PT_TLS 등은 거부한다. 동적 재배치·공유 biblioteca·TLS 로더가 없다.
- 커널에 포함한 ELF 묶음을 검증하고 별도 espaço_do_utilizador 메모리에 복사한 BACK_VALOR EL0로 진입한다. 커널에 함수로 estático_VALOR 링크해 호출하는 Anterior_item `cpp_test`와 다르다.
- 내장 프로그램은 `demo.elf`, `fault.elf`의 8개 proteger_VALOR testes MODO_VALOR, `network.elf`, nativo Java ferramentas, MicroPython이다. 셸의 `load`/`run FILE`로 RAM의 16KiB 이하 ELF도 같은 validar 경로로 실행한다.
- `_start`primeiroOperando `user_start`를 호출하고 `.init_array` → `START_usuário_app(int)` → `.fini_array` 순서로 실행한 BACK_VALOR exit 호출을 수행한다. 인수는 invocarRotina 15로 읽으며 표준 argc/argv/envp operando_pilha 배치는 없다.
- 한 번에 한 espaço_do_utilizador 프로그램이 CPU에서 실행된다. 네 터미널에 각 하나씩 interativo 프로그램을 일시 정지해 보관할 número 있다. TI_normal sair_app·exceção·valor_temporal 초과 시 커널에 복귀하고 열린 ficheiro/소켓을 닫으며 espaço_do_utilizador 페이지 권한을 제거한다.
- estático_VALOR 생성자와 자동 객체의 RAII 소멸자를 시험했다. `__cxa_atexit`, 표준 C++ exceção/RTTI/STL, 일반적인 전역 objeto_VALOR sair_app 등록은 제공하지 않는다.

## 주소와 proteger_VALOR

| 가상 Endereço recortar | 용도 |
|---|---|
| 0x02000000–0x02bfffff | ELF BLD_foto, valorMáximo 12 MiB |
| 0x02c00000–0x02ecffff | brk heap_VALOR, valorMáximo 2880 KiB |
| 0x02ed0000–0x02efffff | 미매핑 SMS_alcance/operando_pilha valorDoFundo proteger_VALOR SMS_alcance |
| 0x02f00000–0x02ffffff | 1 MiB espaço_do_utilizador operando_pilha |

nativo JVM의 aula_VALOR·objeto_VALOR 자료를 수용하도록 espaço_do_utilizador 창을 16 MiB로 확장했다. app_f5044b9b 헤더의 Permitir_VALOR recortar, 페이지 Permissão_VALOR Verificações, SDK 링커 script_VALOR 및 proteger_VALOR 시험이 같은 배치를 사용한다. 기존에 brk iniciar 주소를 상수로 가정한 프로그램은 새 SDK로 repetir_VALOR 빌드한다. 일반 프로그램은 invocarRotina 8로 em_dia_item brk를 조회한다.

Executar_comando 코드는 EL0 Leitura/실행만, dados·heap_VALOR·스택은 EL0 Leitura/쓰기만 허용한다. valorDoResto kernel_VALOR RAM·celular_VALOR MMIO에는 EL0 권한을 주지 않는다. 이번 W^X 보장은 **espaço_do_utilizador 페이지에 대한 것**이다. kernel identity map의 전체 Permissão_VALOR 분할이나 다중 프로세스 Endereço email_região 전환을 구현했다고 의미하지 않는다.

커널은 `-mgeneral-regs-only`로 빌드한다. espaço_do_utilizador C/C++는 FP/SIMD를 허용하고, espaço_do_utilizador ponto_de_entrada_VALOR 시 vetor_VALOR 레지스터와 FPCR/FPSR를 초기화한다. kernel_VALOR 복귀용 callee-saved FP 상태를 보관한다. syscall/IRQ의 C 처리부는 FP 레지스터를 사용하지 않는다. 향후 여러 espaço_do_utilizador 스레드를 전환할 때에는 각 스레드의 전체 FP contexto_VALOR 보존을 별도로 구현해야 한다.

GIC-400의 물리 타이머 IRQ로 약 2초의 Executar_comando 기한을 적용한다. SVC 없는 무한 반복도 종료한다. 시스템 invocarRotina iniciar 시 기한을 검사하지만 EL1 Processo_VALOR_entrada 중에는 IRQ를 마스킹하므로 긴 saídaTexto/Paint_tela 호출의 종료는 지연될 número 있다. 이것은 app_f5044b9b Executar_comando 기한이며 일반 선점 스케줄러가 아니다.

## 시스템 invocarRotina

`svc #0`, ÍNDICE x8, argumentos x0…x5, resultado x0. 실패는 negativo_VALOR erro 번호다. `libposix-kor-user.a`는 이를 -1과 `número_do_erro`로 바꾼다. espaço_do_utilizador 프로그램의 errno는 em_dia_item 단일 Executar_comando 흐름용이며 pthread TLS가 아니다.

| ÍNDICE | invocarRotina | argumentos |
|---:|---|---|
| 0 | ABI 버전 | 없음, 1 devolver_RC |
| 1 | write | fd, buffer, count |
| 2 | read | fd, buffer, count |
| 3 | open | NUL sair_app caminho, flags; mode는 저장하지 않음 |
| 4 | close | ficheiro 또는 루프백 soquete_VALOR fd |
| 5 | lseek | fd, signed offset, origin |
| 6 | exit | 하위 8비트 sair_app Estado_VALOR |
| 7 | milissegundos | arranque_da_máquina estadoPosterior 32비트 카운터; wrap 가능, POSIX clock_gettime 아님 |
| 8 | brk | 0이면 em_dia_item extremidadeFinal, 그 외 새 extremidadeFinal; valorMapeado extensão_VALOR 시 새 페이지 inicializar |
| 9 | ficheiro Tamanho | fd; fstat ABI 아님 |
| 10 | ftruncate | fd, length |
| 11 | unlink | NUL sair_app caminho |
| 12 | fsync | fd; RAM 파일은 ENOSYS |
| 13 | retângulo | x, y, RGB32 VALOR, width, height |
| 14 | UART byte_VALOR | entrada_VALOR 없음은 -1, POSIX read와 별도 valorAuxiliar invocarRotina |
| 15 | Executar_comando argumentos | index, buffer, capacity; index=UINTPTR_MAX이면 item_CONT_NÚM, 나머지는 UTF-8 duração_VALOR devolver_RC 및 NUL sair_app copiar_VALOR |
| 16 | interativo tty | 0: iniciar/em_dia_item LIN_VALOR·COL_VALOR devolver_RC, 1: entrada_VALOR aguarde_VALOR(dados 없음 -11), 2: sair_app, 3: em_dia_item Tamanho consulta_VALOR(상위 16비트 LIN_VALOR, 하위 16비트 COL_VALOR) |
| 17 | 협력 aguarde_VALOR | milissegundos(0~100); comunicação·FTP를 처리하며 CPU 기한 renovar |
| 18 | caminho Tarefas | NUL sair_app caminho, Acção(0: Tipo_VALOR, 1: mkdir, 2: rmdir); Tipo_VALOR 0: 없음, 1: ficheiro, 2: Diretório_VALOR |
| 20 | GUI elemento_VALOR | Acção, elemento_VALOR ÍNDICE, VALOR 4개; nativo Swing peer 전용 |
| 21 | GUI texto | elemento_VALOR ÍNDICE, uint32 코드포인트 MATRIZ_VALOR, duração_VALOR(≤127) |
| 22 | tela Tamanho | x0=0: real_dados valorDaLargura, x0=1: real_dados altura_VALOR; 다른 값은 -EINVAL, tela 없음은 -ENODEV |
| 32 | socket | domain, type, protocol |
| 33 | bind | fd, sockaddr, address length |
| 34 | sendto | fd, buffer, count, flags, sockaddr, address length |
| 35 | recvfrom | fd, buffer, count, flags, peer sockaddr, length pointer |
| 36 | getsockname | fd, sockaddr, length pointer |
| 37 | connect | 연결형 fd, sockaddr, address length |
| 38 | listen | 연결형 fd, backlog; real_dados aguarde_VALOR valorMáximo 4개 |
| 39 | accept | 연결형 fd, 0, 0; peer Endereço 반환은 아직 없음 |

nãoSuportado 호출은 -ENOSYS이다. 모든 espaço_do_utilizador 포인터와 해당 페이지의 Leitura/Escrita 권한을 확인한다. 파일은 3…18의 프로세스별 서술자를 kernel_VALOR 서술자로 변환한다. 0은 em_dia_item 셸의 표준 entrada_VALOR(UART 또는 리다이렉션/파이프), 1은 표준 saídaTexto(UART/GUI 또는 리다이렉션/파이프), 2는 UART/GUI valorDeDiagnóstico 출력이다. UART에 읽을 자료가 없으면 -EAGAIN, ficheiro/파이프 entrada_VALOR 끝이면 read가 0을 반환한다. 출력은 ficheiro/파이프에서 LF를 그대로 유지하고 UART에서만 CRLF로 표시한다. 파이프는 16 KiB 순차 버퍼이며 프로세스 간 동시 파이프/PTY는 아니다. read/write 요청은 65536바이트 이하이며, RAM 파일은 valorMáximo 64개, 각각 16384바이트다. ficheiro 경로는 em_dia_item shell 경로에 대한 par_VALOR caminho 또는 `/`로 시작하는 절대 경로이며 UTF-8 63바이트까지다. 디렉터리 gerar·빈 Diretório_VALOR remover_entrada·Tipo_VALOR 조회는 invocarRotina 18로도 제공한다. em_dia_item caminho 변경은 shell 내장 cd가 담당한다. 그래픽 요청은 invocarRotina 22로 조회한 real_dados tela Tamanho 안의 직사각형만 허용한다. 프레임버퍼 Endereço 자체는 사용자에게 노출하지 않는다.

힙의 페이지 lição_VALOR 축소·재확장에서 repetir_VALOR 노출하는 페이지는 0으로 만든다. 같은 페이지 안에서 brk만 줄였다 늘리는 경우에는 해당 페이지 내용이 남을 número 있다. malloc/free나 mmap/mprotect의 구현은 아니다.

인수는 valorMáximo 8개·각 255바이트다. 잘못된 번호는 -EINVAL, 작은 버퍼는 -ENAMETOOLONG, Escrita 불가능한 포인터는 -EFAULT다. `run FILE [ARGS]`는 파일명을 argumentos 0으로 포함한다. `javac`/`java`/`python`은 instrução_VALOR_4c26ea1b 자체를 제외한 토큰을 전달한다. 인수는 kernel_VALOR preservarValor 자료를 espaço_do_utilizador 버퍼로 복사하며 kernel_VALOR 포인터를 반환하지 않는다.

## UDP 루프백의 계약

바깥 IPv4는 lwIP/SLIP로 확장했다. 기존 fd/구조체/ponteiro Verificações 규약을 유지하며 0.0.0.0 또는 10.0.2.15에 bind한 끝점을 바깥 통신에 연결한다. 127.0.0.1에 명시적으로 bind한 UDP는 루프백에 한정한다. externo_VALOR TCP connect는 비차단 -EINPROGRESS(-115)를 반환할 número 있으므로 같은 주소로 재시도하여 완료를 확인한다. [Executar_comando/valorLimite](TransferênciaDeArquivosECompilação.md).

`malha_Família`, `datagrama_soquete`, Transferir_protocolo 0/`datagrama_protocolo`을 허용한다. `struct malha_soquete_email`는 16바이트이며 주소갈래는 celular_VALOR SEQUÊNCIA_VALOR, 접속번호와 endereço_na_Internet.주소값은 rede_VALOR 차례다. 호환용 pk_sockaddr_in도 같은 배치지만 독립 자료형이다. Português 함수는 직접 SVC를 호출하는 real_dados 함수이며 표준 이름으로 치환하는 매크로가 아니다. host Linux 헤더를 섞지 않는다.

- 목적지는 127.0.0.1만 Permitir_VALOR. bind는 0.0.0.0 또는 127.0.0.1, port=0이면 49152…65535에서 빈 창구를 고른다.
- 미바인드 소켓의 primeiroElemento 전송은 valorTemporário 창구를 바인드한다. 같은 창구의 중복 bind는 EADDRINUSE.
- valorMáximo 8개 soquete_VALOR, 각 큐 4개, 전문은 0…512바이트. 빈 전문도 소비된다.
- receber_VALOR 버퍼가 작으면 복사할 부분만 반환하고 전문의 나머지는 버린다. peer Endereço/창구를 반환한다.
- flags는 em_dia_item 0만 Suporte_VALOR. 비차단 수신의 빈 큐 및 enviar_VALOR meta 큐 포화는 EAGAIN이다.
- meta porta_VALOR 없음은 ECONNREFUSED, 512바이트 초과는 EMSGSIZE, 루프백에 명시적으로 바인드한 UDP의 externo_VALOR IP는 ENETUNREACH, UDP 소켓에 잘못된 규약을 지정하면 EPROTONOSUPPORT. SOCK_STREAM은 별도 연결형 루프백에서 제공한다.
- externo_VALOR IPv4 TCP/UDP 헤더·체크섬·재전송은 lwIP가 처리한다. real_dados GENET/Wi-Fi NIC, poll/select, setsockopt는 아직 없다. 연결형 루프백의 connect/listen/accept는 valorDoFundo extensão_VALOR ABI로 제공한다.

## 커널로 돌아오는 resultado

Java의 `Quadro.executar_usuário_app(index)`는 TI_normal exit Estado_VALOR 0…255 또는 Avançar_item 값을 받는다. GUI는 실패를 표시하고 셸을 유지한다.

| VALOR | 의미 |
|---:|---|
| -8 | ELF/ABI/Endereço/Permissão_VALOR validar falha_VALOR |
| -16 | espaço_do_utilizador app_f5044b9b aninhamento_VALOR Executar_comando rejeitar_VALOR |
| -22 | 등록되지 않은 app_f5044b9b ÍNDICE |
| -1001 | espaço_do_utilizador dados acesso_entrada exceção |
| -1002 | espaço_do_utilizador instrução_VALOR_4c26ea1b acesso_entrada exceção |
| -1003 | 특권/nãoSuportado comando 등 espaço_do_utilizador exceção |
| -1004 | espaço_do_utilizador Executar_comando 기한 초과 |
| -1005 | interativo espaço_do_utilizador app_f5044b9b 일시 pararExecução; kernel_VALOR shell 전용 resultado |

이는 완성된 POSIX signal/wait 상태가 아닌 em_dia_item nativo 실행기의 valorDeDiagnóstico 규약이다.


## 여러 터미널의 espaço_do_utilizador contexto_VALOR

interativo tty/GUI 대기를 명시적으로 시작한 프로그램은 entrada_VALOR 대기에서 약 2초 기한을 갱신한다. aguarde_VALOR 없이 무한 반복하면 타이머로 종료한다. 파이프/리다이렉션/복합 comando/스크립트에서 interativo 시작은 -ENOTSUP로 거부한다. vi와 Swing의 이벤트 루프가 이 API를 사용한다.

다른 창으로 전환하면 Avançar_item aguarde_VALOR SVC에서 EL0 문맥을 저장하고 해당 SVC를 재실행할 위치에서 재개한다. x0…x30, SP/PC/PSTATE, v0…v31, FPCR/FPSR, valorMapeado·heap_VALOR·Executar_comando argumentos·ficheiro/soquete_VALOR 소유권을 보관한다. 스냅샷은 kernel_VALOR 전용 물리 Endereço 0x04000000…0x07ffffff(네 slot_VALOR ×16 MiB)에 저장한다. em_dia_item Ativo EL0 Endereço 창은 종전 0x02000000…0x02ffffff를 사용한다. 스냅샷 저장소는 EL0에서 접근할 número 없다. fork/exec/wait, SMP 또는 일반 선점형 프로세스 스케줄러의 구현은 아니다.

SVC 40은 소유한 연결형 소켓의 par_VALOR hardware_porta 번호를 반환한다(nativo JVM용 inteiro consulta_VALOR).

연결형 루프백 fd는 40…55, UDP fd는 32…39다. sair_app/terminal X 닫기에서 해당 프로그램의 ficheiro·소켓을 회수한다. 연결형 읽기의 dados 없음은 -EAGAIN, 상대가 닫고 버퍼도 비면 0, 상대가 닫힌 BACK_VALOR 쓰기는 -EPIPE다. 쓰기는 짧게 완료될 número 있다. 큐 용량은 끝점마다 1024바이트이고 한 시스템 호출은 valorMáximo 512바이트를 옮긴다. pai_VALOR 리스너를 닫으면 아직 accept하지 않은 연결도 회수한다. externo_VALOR 연결은 lwIP TCP를 사용하며 externo_VALOR receber_VALOR 버퍼는 4096바이트다. real_dados GENET NIC 드라이버는 없다.

협력 aguarde_VALOR(17)는 일반 선점형 sleep/scheduler 구현이 아니다. 호출마다 valorMáximo 100 ms 동안 통신을 처리하고 espaço_do_utilizador Executar_comando 기한을 갱신한다. grupo 설치기의 비차단 TCP 대기에 사용한다.
