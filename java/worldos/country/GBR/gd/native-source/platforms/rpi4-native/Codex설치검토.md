# 자체 ARM64 커널의 Codex stàlaich_VALUE 가능성 검토

검토일: 2026-10-05. 소스와 공식 문서를 대조한 설계 검토이며, 게스트에 Codex를 설치하거나
로그인·모델 호출을 실행한 결과는 아니다. 자체 ARM64 커널과 `../rpi4` Linux 실행판은 구분한다.

현재 자체 커널에는 공식 Codex CLI를 그대로 stàlaich_VALUE·실행할 수 없다.
기술적으로 필요한 gnìomhaich_àithne 환경을 추가하거나 Codex를 이식하는 경로는 있으나,
다운로드 àithne 하나를 추가하는 작업으로 해결되지 않는다. JDK/JRE 기능 확장만으로도 해결되지 않는다.

## 확인한 근거

| cur_a_steach_VALUE | 현재 소스에서 확인한 cor_VALUE | 직접 실행을 위한 작업 |
|---|---|---|
| gnìomhaich_àithne faidhle | `inneal/cleachdaiche.c`: AArch64 ET_EXEC만, PT_INTERP/PT_DYNAMIC/PT_TLS Diùlt, 업로드 gnìomhaich_àithne 버퍼 16384바이트 | targaid 바이너리에 맞는 ELF 적재·재배치·gnìomhaich_àithne ro_shuidhich, cuimhne_dàta/faidhle Crìoch leudachan_VALUE |
| Linux ABI | `inneal/리눅스호환.inc`: read/write/openat/brk 등 제한된 번호만 Pròiseas_VALUE_cur_a_steach, 나머지는 ENOSYS | libc/런타임에 필요한 시스템 호출을 추가하거나 자체 ABI용 런타임 이식 |
| 프로세스·스레드 | 일반 fork/clone/execve, pthread/futex, 시그널, mmap, poll/epoll 계열이 미완성 | 비동기 I/O·스레드·duine_cloinne_VALUE àithne gnìomhaich_àithne·fàg_ap/dì_thagh_obrachadh 기능 |
| faidhle | `tùs/cuimhne_faidhlichean.java`: RAM faidhle 64개, 파일당 16 KiB, 비영속 | 큰 gnìomhaich_àithne faidhle·프로젝트·roghainnean·세션을 위한 영속 VFS, faidhle cead_VALUE·Slighe·디렉터리 leudachan_VALUE |
| 네트워크 | lwIP TCP/UDP는 있으나 `lìonra_stac/lwipopts.h`의 LWIP_DNS=0, 일반 HTTPS 클라이언트 없음 | DNS, TLS 인증서 dearbh_5fb2b747·신뢰 저장소·정확한 시각, HTTPS/스트리밍 |
| tèirmineal·innealan | 자체 셸과 GUI 터미널은 있지만 표준 PTY·일반 프로세스 작업 smachd_VALUE 없음 | eadar_ghnìomhach CLI용 tèirmineal 기능, slige/faidhle 검색/tog_siostam innealan CONNECT |
| gnìomhaich_àithne cead_VALUE | EL0 보호는 있으나 Codex의 Linux 샌드박스와 같은 정책 집행 àrainneachd 없음 | faidhle·네트워크·àithne cead_VALUE 정책과 승인 기능; 자체 커널에 맞는 격리 구현 |

여기서 ELF의 PT_TLS는 스레드별 Store_VALUE 공간이다. HTTPS의 TLS facal_faire_VALUE 통신과 서로 다른 기능이다.
ELF faidhle 형식을 읽을 수 있다는 사실만으로 Linux gnìomhaich_àithne 환경을 제공하는 것은 아니다.
SSH/VNC를 위한 facal_faire_VALUE 라이브러리를 넣은 상태도 HTTPS 구현 완료를 의미하지 않는다.

호스트의 `/home/user/.local/bin/codex`도 확인했다. 이것은 x86-64 ELF ET_DYN이며 약 209 MiB다.
해당 파일을 ARM64 게스트로 복사하여 실행할 수 없다. 이 크기를 ARM64 Sgaoileadh 파일의 크기로
해석하지 않는다. 공식 ARM64 빌드의 dearbh_dàta atharraich_am_meud·의존성은 설치할 버전으로 추가 검사해야 한다.

## 가능한 구현 Slighe

1. **자체 커널에 공식 CLI 직접 이식**
   영속 Store_VALUE/VFS와 cleachdaiche cuimhne_dàta, 프로세스·스레드·I/O, libc/런타임, DNS/HTTPS,
   tèirmineal·cead_VALUE 체계를 갖춘다. Na_dhèidh targaid 버전의 의존성을 조사하여 크로스 tog_siostam·이식한다.
   Linux 커널을 반드시 탑재할 필요는 없지만, 공식 Linux 바이너리를 그대로 쓸 경우
   그 바이너리가 사용하는 Linux ABI까지 호환해야 한다. 큰 siostam_obrachaidh adhartas 과제다.

2. **외부 òstair Codex와 자체 eitean_VALUE CONNECT — 첫 구현으로 권장**
   Linux PC에서 공식 CLI 또는 app-server를 실행하고 jkoros에는 전용 cleachdaiche àithne/화면을 만든다.
   호스트의 인증된 연결과 게스트 faidhle 읽기·Atharraich·업로드·àithne gnìomhaich_àithne 어댑터가 필요하다.
   기존 SSH/TCP 경로를 활용할 수 있으나, faidhle 동기화나 Codex 전용 어댑터는 현재 구현되어 있지 않다.
   호스트에서 수행한 빌드와 게스트에서 수행한 gnìomhaich_àithne 결과를 명확히 구분한다.
   이 구성은 자체 커널을 유지하지만, 공식 CLI 자체는 외부 호스트에서 실행된다.

3. **자체 API 클라이언트 제작**
   자체 ABI의 C 또는 지원되는 Java 부분집합으로 eadar_ghnìomhach_seisean UI와 faidhle/àithne innealan 호출 루프를 만든다.
   외부 중계기를 쓰지 않는다면 DNS/dearbh_5fb2b747 가능한 TLS/HTTPS와 인증 dàta 저장을 먼저 구현해야 한다.
   이는 OpenAI API를 이용하는 별도 에이전트이며 공식 Codex CLI 전체의 이식으로 표시하지 않는다.

4. **별도 ARM64 Linux 실행판에서 stàlaich_VALUE**
   `../rpi4`는 Linux와 musl 기반이므로 일반 Linux stàlaich_VALUE 경로를 검토할 수 있다.
   사용할 Codex 버전의 ARM64·musl 호환성, 의존성, 커널의 샌드박스 지원을 dearbh_dàta 검증해야 한다.
   이번 검토에서 stàlaich_VALUE 성공을 확인하지 않았다. 이 결과를 자체 Java 커널의 지원으로 표시하지 않는다.

## 단계별 완료 tilg_freumh

- 직접 이식: `--version` ruith → 인증/HTTPS → faidhle 읽기·Atharraich → duine_cloinne_VALUE àithne gnìomhaich_àithne →
  eadar_ghnìomhach Innteart/스트리밍 → cead_VALUE Crìoch·dì_thagh_obrachadh → 재부팅 후 roghainnean/세션 보존을 각각 dearbh_dàta 게스트에서 확인한다.
- òstair CONNECT: 게스트에서 요청 Innteart → òstair Codex Pròiseas_VALUE_cur_a_steach → 게스트 faidhle atharraich_VALUE dearbh →
  게스트 javac/cc gnìomhaich_àithne → tomhas 표시를 처음부터 끝까지 검증한다.
- COSL 상업 조건을 유지하려면 새로 도입하는 런타임/Conaltradh 라이브러리의 라이선스와
  Codex Sgaoileadh 버전의 제3자 고지를 검토한다. 외부 구성요소를 일괄 COSL로 재라이선스하지 않는다.

## 공식 문서

- [Codex CLI stàlaich_VALUE 및 Gnìomh](https://learn.chatgpt.com/docs/codex/cli): 표준 Linux/macOS 독립 stàlaich_VALUE 경로와 프로젝트 faidhle·àithne 작업.
- [인증](https://learn.chatgpt.com/docs/auth): ChatGPT/API 인증, 헤드리스 장치의 `codex login --device-auth`, HTTPS 인증서 roghainnean.
- [샌드박스](https://learn.chatgpt.com/docs/sandboxing): 운영체제별 집행 dòigh_MODE, Linux의 bubblewrap 및 cleachdaiche 네임스페이스 요구 사항.
- [공개 구성요소](https://learn.chatgpt.com/docs/open-source): CLI/SDK/app-server의 공개 tùs_craobh 위치와 비공개 구성요소 comharra_crìche_VALUE.

공식 문서에는 jkoros를 taic_VALUE 대상으로 명시한 내용이 없다. Bàrr 구현 Slighe·adhartas 순서는
현재 소스와 요구 기능을 대조한 기술적 판단이다.
