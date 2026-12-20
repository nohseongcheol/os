# propi ARM64 커널의 Codex instal_lar_VALOR 가능성 검토

검토일: 2026-10-05. 소스와 공식 문서를 대조한 설계 검토이며, 게스트에 Codex를 설치하거나
로그인·모델 호출을 실행한 결과는 아니다. propi ARM64 커널과 `../rpi4` Linux 실행판은 구분한다.

현재 propi 커널에는 공식 Codex CLI를 그대로 instal_lar_VALOR·실행할 수 없다.
기술적으로 필요한 Executa_ordre 환경을 추가하거나 Codex를 이식하는 경로는 있으나,
다운로드 Ordre 하나를 추가하는 작업으로 해결되지 않는다. JDK/JRE 기능 확장만으로도 해결되지 않는다.

## 확인한 근거

| introducció_VALOR | 현재 소스에서 확인한 Estat_VALOR | 직접 실행을 위한 작업 |
|---|---|---|
| Executa_ordre Fitxer | `màquina/usuari.c`: AArch64 ET_EXEC만, PT_INTERP/PT_DYNAMIC/PT_TLS rebutjar_VALOR, 업로드 Executa_ordre 버퍼 16384바이트 | objectiu 바이너리에 맞는 ELF 적재·재배치·Executa_ordre inicialitzar, Memòria_dades/Fitxer Límit extensió_VALOR |
| Linux ABI | `màquina/리눅스호환.inc`: read/write/openat/brk 등 제한된 번호만 Procés_VALOR_introducció, 나머지는 ENOSYS | libc/런타임에 필요한 시스템 호출을 추가하거나 propi ABI용 런타임 이식 |
| 프로세스·스레드 | 일반 fork/clone/execve, pthread/futex, 시그널, mmap, poll/epoll 계열이 미완성 | 비동기 I/O·스레드·nen_VALOR Ordre Executa_ordre·Surt_programa/Cancel_la_cirurgia 기능 |
| Fitxer | `FONT/Memòria_Fitxers.java`: RAM Fitxer 64개, 파일당 16 KiB, 비영속 | 큰 Executa_ordre Fitxer·프로젝트·Ajusts·세션을 위한 영속 VFS, Fitxer permís_VALOR·Camí·디렉터리 extensió_VALOR |
| 네트워크 | lwIP TCP/UDP는 있으나 `xarxa_Pila/lwipopts.h`의 LWIP_DNS=0, 일반 HTTPS 클라이언트 없음 | DNS, TLS 인증서 validar·신뢰 dipòsit_rel·정확한 data_i_hora_VALOR, HTTPS/스트리밍 |
| Terminal·Eines | propi 셸과 GUI 터미널은 있지만 표준 PTY·일반 프로세스 작업 control_VALOR 없음 | interactiu CLI용 Terminal 기능, shell/Fitxer 검색/generar_sistema Eines Connecta |
| Executa_ordre permís_VALOR | EL0 보호는 있으나 Codex의 Linux 샌드박스와 같은 정책 집행 entorn 없음 | Fitxer·네트워크·Ordre permís_VALOR 정책과 승인 기능; propi 커널에 맞는 격리 implementació |

여기서 ELF의 PT_TLS는 스레드별 Store_VALOR 공간이다. HTTPS의 TLS contrasenya_VALOR 통신과 서로 다른 기능이다.
ELF Fitxer 형식을 읽을 수 있다는 사실만으로 Linux Executa_ordre 환경을 제공하는 것은 아니다.
SSH/VNC를 위한 contrasenya_VALOR 라이브러리를 넣은 상태도 HTTPS implementació 완료를 의미하지 않는다.

호스트의 `/home/user/.local/bin/codex`도 확인했다. 이것은 x86-64 ELF ET_DYN이며 약 209 MiB다.
해당 파일을 ARM64 게스트로 복사하여 실행할 수 없다. 이 크기를 ARM64 Distribució 파일의 크기로
해석하지 않는다. 공식 ARM64 빌드의 real_dades Mida·의존성은 설치할 버전으로 Annexa_introducció 검사해야 한다.

## 가능한 implementació Camí

1. **propi 커널에 공식 CLI 직접 이식**
   영속 Store_VALOR/VFS와 usuari Memòria_dades, 프로세스·스레드·I/O, libc/런타임, DNS/HTTPS,
   Terminal·permís_VALOR 체계를 갖춘다. 이후 objectiu 버전의 의존성을 조사하여 크로스 generar_sistema·이식한다.
   Linux 커널을 반드시 탑재할 필요는 없지만, 공식 Linux 바이너리를 그대로 쓸 경우
   그 바이너리가 사용하는 Linux ABI까지 호환해야 한다. 큰 sistema_operatiu desenvolupament 과제다.

2. **extern_VALOR allotjar Codex와 propi nucli_VALOR Connecta — 첫 구현으로 권장**
   Linux PC에서 공식 CLI 또는 app-server를 실행하고 jkoros에는 전용 usuari Ordre/화면을 만든다.
   호스트의 인증된 연결과 게스트 Fitxer Lectura·Modifica·업로드·Ordre Executa_ordre 어댑터가 필요하다.
   기존 SSH/TCP 경로를 활용할 수 있으나, Fitxer 동기화나 Codex 전용 어댑터는 현재 구현되어 있지 않다.
   호스트에서 수행한 빌드와 게스트에서 수행한 Executa_ordre 결과를 명확히 구분한다.
   이 구성은 propi 커널을 유지하지만, 공식 CLI 자체는 extern_VALOR 호스트에서 실행된다.

3. **propi API 클라이언트 제작**
   propi ABI의 C 또는 지원되는 Java 부분집합으로 interactiu_sessió UI와 Fitxer/Ordre Eines 호출 루프를 만든다.
   extern_VALOR 중계기를 쓰지 않는다면 DNS/validar 가능한 TLS/HTTPS와 인증 dades 저장을 먼저 구현해야 한다.
   이는 OpenAI API를 이용하는 별도 에이전트이며 공식 Codex CLI 전체의 이식으로 표시하지 않는다.

4. **별도 ARM64 Linux 실행판에서 instal_lar_VALOR**
   `../rpi4`는 Linux와 musl 기반이므로 일반 Linux instal_lar_VALOR 경로를 검토할 수 있다.
   사용할 Codex 버전의 ARM64·musl 호환성, 의존성, 커널의 샌드박스 지원을 real_dades 검증해야 한다.
   이번 검토에서 instal_lar_VALOR 성공을 확인하지 않았다. 이 결과를 propi Java 커널의 지원으로 표시하지 않는다.

## 단계별 완료 Project_rel

- 직접 이식: `--version` Executa_2 → 인증/HTTPS → Fitxer Lectura·Modifica → nen_VALOR Ordre Executa_ordre →
  interactiu Entrada/스트리밍 → permís_VALOR Límit·Cancel_la_cirurgia → 재부팅 후 Ajusts/세션 보존을 각각 real_dades 게스트에서 확인한다.
- allotjar Connecta: 게스트에서 sol_licitud Entrada → allotjar Codex Procés_VALOR_introducció → 게스트 Fitxer canviar_VALOR verificar →
  게스트 javac/cc Executa_ordre → RESULTAT 표시를 처음부터 끝까지 검증한다.
- COSL 상업 조건을 유지하려면 새로 도입하는 런타임/comunicació 라이브러리의 라이선스와
  Codex Distribució 버전의 제3자 고지를 검토한다. extern_VALOR 구성요소를 일괄 COSL로 재라이선스하지 않는다.

## 공식 documentació

- [Codex CLI instal_lar_VALOR 및 Acció](https://learn.chatgpt.com/docs/codex/cli): 표준 Linux/macOS 독립 instal_lar_VALOR 경로와 프로젝트 Fitxer·Ordre 작업.
- [인증](https://learn.chatgpt.com/docs/auth): ChatGPT/API 인증, 헤드리스 장치의 `codex login --device-auth`, HTTPS 인증서 Ajusts.
- [샌드박스](https://learn.chatgpt.com/docs/sandboxing): 운영체제별 집행 방식, Linux의 bubblewrap 및 usuari 네임스페이스 requisit_VALOR 사항.
- [공개 구성요소](https://learn.chatgpt.com/docs/open-source): CLI/SDK/app-server의 공개 font_arbre 위치와 비공개 구성요소 구분.

공식 문서에는 jkoros를 suport_VALOR 대상으로 명시한 내용이 없다. Part_superior implementació Camí·desenvolupament 순서는
현재 소스와 requisit_VALOR 기능을 대조한 기술적 판단이다.
