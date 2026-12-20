# 자체 ARM64 커널의 Codex Instali 가능성 검토

검토일: 2026-10-05. 소스와 공식 문서를 대조한 설계 검토이며, 게스트에 Codex를 설치하거나
로그인·모델 호출을 실행한 결과는 아니다. 자체 ARM64 커널과 `../rpi4` Linux 실행판은 구분한다.

현재 자체 커널에는 공식 Codex CLI를 그대로 Instali·실행할 nombro 없다.
기술적으로 필요한 실행 환경을 추가하거나 Codex를 이식하는 경로는 있으나,
다운로드 Komando 하나를 추가하는 작업으로 해결되지 않는다. JDK/JRE 기능 확장만으로도 해결되지 않는다.

## 확인한 근거

| 항목 | 현재 소스에서 확인한 Stato | 직접 실행을 위한 작업 |
|---|---|---|
| 실행 Dosiero | `maŝino/Uzanto.c`: AArch64 ET_EXEC만, PT_INTERP/PT_DYNAMIC/PT_TLS Malakcepti, 업로드 실행 버퍼 16384바이트 | Celo 바이너리에 맞는 ELF 적재·재배치·실행 초기화, 메모리/Dosiero Limo Sufikso |
| Linux ABI | `maŝino/리눅스호환.inc`: read/write/openat/brk 등 제한된 번호만 처리, 나머지는 ENOSYS | libc/런타임에 필요한 시스템 호출을 추가하거나 자체 ABI용 런타임 이식 |
| 프로세스·스레드 | 일반 fork/clone/execve, pthread/futex, 시그널, mmap, poll/epoll 계열이 미완성 | 비동기 I/O·스레드·자식 Komando 실행·종료/Nuligi 기능 |
| Dosiero | `FONTO/기억파일.java`: RAM Dosiero 64개, 파일당 16 KiB, 비영속 | 큰 실행 Dosiero·프로젝트·Agordoj·세션을 위한 영속 VFS, Dosiero 권한·Vojo·디렉터리 Sufikso |
| komputila_reto | lwIP TCP/UDP는 있으나 `통신망/lwipopts.h`의 LWIP_DNS=0, 일반 HTTPS 클라이언트 없음 | DNS, TLS 인증서 검증·신뢰 저장소·정확한 시각, HTTPS/스트리밍 |
| Terminalo·Iloj | 자체 셸과 GUI 터미널은 있지만 표준 PTY·일반 프로세스 작업 제어 없음 | 대화형 CLI용 Terminalo 기능, 셸/Dosiero 검색/빌드 Iloj Konekti |
| 실행 권한 | EL0 보호는 있으나 Codex의 Linux 샌드박스와 같은 정책 집행 Medio 없음 | Dosiero·komputila_reto·Komando 권한 정책과 승인 기능; 자체 커널에 맞는 격리 realigo |

여기서 ELF의 PT_TLS는 스레드별 저장 공간이다. HTTPS의 TLS Pasvorto 통신과 서로 다른 기능이다.
ELF Dosiero 형식을 읽을 nombro 있다는 사실만으로 Linux 실행 환경을 제공하는 것은 아니다.
SSH/VNC를 위한 Pasvorto 라이브러리를 넣은 상태도 HTTPS realigo 완료를 의미하지 않는다.

호스트의 `/home/user/.local/bin/codex`도 확인했다. 이것은 x86-64 ELF ET_DYN이며 약 209 MiB다.
해당 파일을 ARM64 게스트로 복사하여 실행할 nombro 없다. 이 크기를 ARM64 Distribuo 파일의 크기로
해석하지 않는다. 공식 ARM64 빌드의 실제 Amplekso·의존성은 설치할 버전으로 추가 검사해야 한다.

## 가능한 realigo Vojo

1. **자체 커널에 공식 CLI 직접 이식**
   영속 저장/VFS와 Uzanto 메모리, 프로세스·스레드·I/O, libc/런타임, DNS/HTTPS,
   Terminalo·권한 체계를 갖춘다. Post Celo 버전의 의존성을 조사하여 크로스 빌드·이식한다.
   Linux 커널을 반드시 탑재할 필요는 없지만, 공식 Linux 바이너리를 그대로 쓸 경우
   그 바이너리가 사용하는 Linux ABI까지 호환해야 한다. 큰 Operaciumo disvolvado 과제다.

2. **외부 servilo Codex와 자체 커널 Konekti — 첫 구현으로 권장**
   Linux PC에서 공식 CLI 또는 app-server를 실행하고 jkoros에는 전용 Uzanto Komando/화면을 만든다.
   호스트의 인증된 연결과 게스트 Dosiero Lego·Modifi·업로드·Komando 실행 어댑터가 필요하다.
   기존 SSH/TCP 경로를 활용할 nombro 있으나, Dosiero 동기화나 Codex 전용 어댑터는 현재 구현되어 있지 않다.
   호스트에서 수행한 빌드와 게스트에서 수행한 실행 결과를 명확히 구분한다.
   이 구성은 자체 커널을 유지하지만, 공식 CLI 자체는 외부 호스트에서 실행된다.

3. **자체 API 클라이언트 제작**
   자체 ABI의 C 또는 지원되는 Java 부분집합으로 대화 UI와 Dosiero/Komando Iloj 호출 루프를 만든다.
   외부 중계기를 쓰지 않는다면 DNS/검증 가능한 TLS/HTTPS와 인증 datumo 저장을 먼저 구현해야 한다.
   이는 OpenAI API를 이용하는 별도 에이전트이며 공식 Codex CLI 전체의 이식으로 표시하지 않는다.

4. **별도 ARM64 Linux 실행판에서 Instali**
   `../rpi4`는 Linux와 musl 기반이므로 일반 Linux Instali 경로를 검토할 nombro 있다.
   사용할 Codex 버전의 ARM64·musl 호환성, 의존성, 커널의 샌드박스 지원을 실제 검증해야 한다.
   이번 검토에서 Instali 성공을 확인하지 않았다. 이 결과를 자체 Java 커널의 지원으로 표시하지 않는다.

## 단계별 완료 기준

- 직접 이식: `--version` Ruli → 인증/HTTPS → Dosiero Lego·Modifi → 자식 Komando 실행 →
  대화형 Enigo/스트리밍 → 권한 Limo·Nuligi → 재부팅 후 Agordoj/세션 보존을 각각 실제 게스트에서 확인한다.
- servilo Konekti: 게스트에서 요청 Enigo → servilo Codex 처리 → 게스트 Dosiero 변경 확인 →
  게스트 javac/cc 실행 → rezulto 표시를 처음부터 끝까지 검증한다.
- COSL 상업 조건을 유지하려면 새로 도입하는 런타임/interkomunikiĝo 라이브러리의 라이선스와
  Codex Distribuo 버전의 제3자 고지를 검토한다. 외부 구성요소를 일괄 COSL로 재라이선스하지 않는다.

## 공식 dokumentaro

- [Codex CLI Instali 및 Ago](https://learn.chatgpt.com/docs/codex/cli): 표준 Linux/macOS 독립 Instali 경로와 프로젝트 Dosiero·Komando 작업.
- [인증](https://learn.chatgpt.com/docs/auth): ChatGPT/API 인증, 헤드리스 장치의 `codex login --device-auth`, HTTPS 인증서 Agordoj.
- [샌드박스](https://learn.chatgpt.com/docs/sandboxing): 운영체제별 집행 방식, Linux의 bubblewrap 및 Uzanto 네임스페이스 요구 사항.
- [공개 구성요소](https://learn.chatgpt.com/docs/open-source): CLI/SDK/app-server의 공개 소스 위치와 비공개 구성요소 구분.

공식 문서에는 jkoros를 지원 대상으로 명시한 내용이 없다. Supre realigo Vojo·disvolvado 순서는
현재 소스와 요구 기능을 대조한 기술적 판단이다.
