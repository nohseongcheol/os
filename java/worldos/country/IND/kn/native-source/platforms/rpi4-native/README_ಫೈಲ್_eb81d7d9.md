# Raspberry Pi 4 자체 Java ಕರ್ನಲ್_ಮೌಲ್ಯ — ಬಳಕೆದಾರ ಪೂರೈಸು_ಆದೇಶ 기반

현재 자체 코드의 COSL 상업 ಸ್ಥಿತಿ, 제3자 고지 및 LGPL 재연결 자료는 [COSL 배포 README_ಫೈಲ್_eb81d7d9](COSL배포안내.md)를 참고한다. ಸ್ವಿಚ್_ಮಾಡಿ_ಮೋಡ್ 전 GPL 구성의 판단은 [이전 라이선스 검토](ಪರವಾನಗಿ_ಪರಿಶೀಲನೆ.md)에 기록했다.

ಕನ್ನಡ 통신·ವಿನಾಯಿತಿ 사용법은 [ಕನ್ನಡ Java API](한국어자바/README_ಫೈಲ್_eb81d7d9.md), ಕಾರ್ಯ_ಮೌಲ್ಯ·변수·ಕಡತ 이름의 변경과 어원 근거는 [명명 README_ಫೈಲ್_eb81d7d9](명명/README_ಫೈಲ್_eb81d7d9.md)를 참고한다.

Linux 없이 부팅하는 자체 AArch64 커널이다. Java AOT ಕರ್ನಲ್_ಮೌಲ್ಯ 위에 **ಆದೇಶ_ಸಾಲು ಶೆಲ್, 게스트 Java 컴파일러·JVM, MicroPython, EL0 C++ ಪೂರೈಸು_ಆದೇಶ, ಕಡತ·UDP 루프백 시스템 호출, 여러 한글 GUI ಟರ್ಮಿನಲ್·vi ಸಂಪಾದಕ·Swing 부분집합**을 제공한다. 커널의 ಕಡತ ಡೇಟಾ/정책·루프백 ವರ್ಗಾವಣೆ_ಮೌಲ್ಯ·ಶೆಲ್ 상태는 Java, 화면 합성·ಪೆಲ್ ಬದಲಿಸು_ಮೌಲ್ಯ·ಸೂಚಕ·클리핑도 Java로 구현하며, CPU/MMU/ಸಾಧನ_ಮೌಲ್ಯ 경계와 ಟರ್ಮಿನಲ್·ಅಕ್ಷರ_ಮೌಲ್ಯ 그리기 연결은 C와 어셈블리다.

**전체 JDK/JRE·CPython·표준 C++ 런타임·Swing 이식은 아직 완료되지 않았다.** 기존 [ARM64 Linux 실행판](../rpi4/README.md)의 OpenJDK/Python 패키지를 이 자체 커널에 탑재했다고 표시하지 않는다.

새로운 게스트 `cc`/`jaot`, JAR 직접 ಪೂರೈಸು_ಆದೇಶ, lwIP TCP/UDP와 FTP는 [FTP·C·JAR·AOT 매뉴얼](파일전송과번역.md)을 참고한다. 게스트 SSH·VNC와 Pi4 GENET/PHY·DHCP 드라이버를 추가했다. **SSH·VNC는 QEMU에서 검증하며, 실물 Pi4의 ವಾಯರ್ಡ್_ಮೌಲ್ಯ 송수신은 아직 미검증이다.** ಪೂರೈಸು_ಆದೇಶ·ಸಂಪರ್ಕ_e05f319b·ಪಾಸ್_ವರ್ಡ್_ಮೌಲ್ಯ 확인은 [외부 ಸಂಪರ್ಕ_e05f319b README_ಫೈಲ್_eb81d7d9](외부접속안내.md)에 정리했다.

셸은 EL1 ಕರ್ನಲ್_ಮೌಲ್ಯ, `java` 등 ಬಳಕೆದಾರ ಪೂರೈಸು_ಆದೇಶ 파일은 EL0에서 실행한다.
`ps`·`top`의 표시와 제한, QEMU 네트워크 ಪೂರೈಸು_ಆದೇಶ·ಸಂಪರ್ಕ_e05f319b 방법 및 ನಿಜವಾದ_ಡೇಟಾ 검증은
[ಪೂರೈಸು_ಆದೇಶ 계층과 외부 통신 점검](실행계층과외부통신점검.md)을 참고한다.

ELF는 확장자가 아닌 ನಿಜವಾದ_ಡೇಟಾ ಪೂರೈಸು_ಆದೇಶ 형식으로 검사한다. `./인사`처럼 확장자 없이 실행하며, 제한된 Linux ARM64 ಸ್ಥಾಯಿ_ಮೌಲ್ಯ ELF는 `run --linux ಫೈಲ್_ಹೆಸರು_ಪಠ್ಯ`으로 실행한다. [ELF·Linux ABI ಬೆಂಬಲ_ಮೌಲ್ಯ 범위와 동일 바이너리 시험](실행파일규약.md).

GUI와 네트워크는 `python3 ಪರಿಕರಗಳು/ಪೂರೈಸು_ಆದೇಶ.py --desktop --network`로 함께 사용한다. Java·C·Python의 ಕನ್ನಡ ಉದಾಹರಣೆಗಳು 13개는 [jkoros/example](../../example/README.md)에 있으며, **게스트 부팅 시 `/example/java`, `/example/c`, `/example/python`에 자동으로 준비된다.** `example java|c|python`으로 지운 예제를 복원할 ಅಂಕಿ 있다. Remmina에서 **F9/Shift+Space/한·영 ಕೀ_ಮೌಲ್ಯ**로 `[EN]`↔`[KO]` 두벌식을 전환한다(`help ko`). `make test-examples`는 같은 GUI VM에서 FTP·ನಿಜವಾದ_ಡೇಟಾ TCP/UDP·ಕಡತ ಬೈಟ್_ಮೌಲ್ಯ·그래픽 픽셀을 검증한다.

게스트에서 `cd /example/java` 후 `java 창예제`로 ಕನ್ನಡ Swing 예제를 실행한다. ಟರ್ಮಿನಲ್ 모서리에 마우스를 대고 **ಎಡ 버튼으로 끌면 크기가 바뀐다**. `terminal size`는 현재 ಲಂಬಸಾಲು_ಮೌಲ್ಯ·ಅಡ್ಡಸಾಲು_ಮೌಲ್ಯ 수를 보여 준다.

## 현재 ಬೆಂಬಲ_ಮೌಲ್ಯ ಕ್ಲಿಪ್

| 기능 | 구현·시험한 ಕ್ಲಿಪ್ | 아직 미지원 |
|---|---|---|
| 부팅 | Pi4 AArch64 EL1, UART, SD용 ಬಿಲ್ಡ್_ಇಮೇಜ್, QEMU raspi4b 부팅 | ನಿಜವಾದ_ಡೇಟಾ Pi4 보드에서의 펌웨어 부팅 시험 |
| Java ಕರ್ನಲ್_ಮೌಲ್ಯ | ಸ್ಥಾಯಿ_ಮೌಲ್ಯ Java 부분집합 → freestanding C → AArch64 AOT | 전체 Java ಆಬ್ಜೆಕ್ಟ್_ಮೌಲ್ಯ/ವಿನಾಯಿತಿ/GC/JVM/표준 ಲೈಬ್ರರಿ |
| Java 개발 ಪರಿಕರಗಳು | 게스트 자체 `javac`/`java`, JVM 0.4/JAR: 다중 ವರ್ಗ_ಮೌಲ್ಯ_55654bf1·ಆಬ್ಜೆಕ್ಟ್_ಮೌಲ್ಯ·상속·ವಿನಾಯಿತಿ·GC·일부 컬렉션·Thread·IPv4 Socket/UDP·Swing 일부 API, ಕನ್ನಡ ಲೈಬ್ರರಿ. 게스트 컴파일러는 ಸ್ಥಾಯಿ_ಮೌಲ್ಯ Java 부분집합 | 전체 JDK/JRE·HotSpot·Java SE·임의의 모든 JAR·AWT/Swing 전체 |
| Python | ನಿಜವಾದ_ಡೇಟಾ MicroPython 1.24.1 EL0 이식, ಮೂಲ_ವೃಕ್ಷ ಸಂಕಲಿಸು_ಮೂಲ/ಪೂರೈಸು_ಆದೇಶ, ವರ್ಗ_ಮೌಲ್ಯ_55654bf1·ವಿನಾಯಿತಿ·GC·큰 ಪೂರ್ಣಸಂಖ್ಯೆ·Unicode·ಕಡತ·UDP/화면 ಸಂಪರ್ಕ_ಕಲ್ಪಿಸು | CPython, pip, C ವಿಸ್ತರಣೆ_ಮೌಲ್ಯ, 부동소수점, 일반 OS/스레드/소켓 ಮಾಡ್ಯೂಲ್_ಮೌಲ್ಯ, ಸಂವಾದಕ REPL |
| ಶೆಲ್ | UTF-8 ಸಂಪಾದನೆ_ಮೌಲ್ಯ·ಲಾಗ್_ದಾಖಲೆ·완성, 디렉터리·ಕಡತ ಆಜ್ಞೆ, 변수·ಸ್ಥಿತಿ·ಲಿಪಿ_ಮೌಲ್ಯ, 16 KiB 순차 파이프·리다이렉션, ELF ಪೂರೈಸು_ಆದೇಶ | 전체 POSIX sh/Bash, 작업 ನಿಯಂತ್ರಣ_ಮೌಲ್ಯ·동시 프로세스·PTY |
| C/AOT ಸಂಕಲಿಸು_ಮೂಲ | 게스트 TinyCC 및 ಸ್ಥಾಯಿ_ಮೌಲ್ಯ Java 부분집합 `jaot` → 자체 ARM64 ELF | 전체 libc·모든 Java ವರ್ಗ_ಮೌಲ್ಯ_55654bf1 AOT |
| C++ | 독립 ELF64를 EL0에서 ಪೂರೈಸು_ಆದೇಶ; ಸ್ಥಾಯಿ_ಮೌಲ್ಯ 생성자, RAII 소멸자, FP/SIMD, ಕನ್ನಡ ಕಡತ/루프백 호출 | libc/libstdc++, STL, C++ ವಿನಾಯಿತಿ·RTTI·동적 ಸಂಪರ್ಕ_ಕಲ್ಪಿಸು |
| ಬಳಕೆದಾರ ರಕ್ಷಿಸಿ_ಮೌಲ್ಯ | 4 KiB 페이지, ಕೋಡ್_ಮೌಲ್ಯ RX/ಡೇಟಾ RW·NX, ಕರ್ನಲ್_ಮೌಲ್ಯ·MMIO 차단, guard page, 잘못된 ಸೂಚಕ 검사 | 다중 ಬಳಕೆದಾರ ಅನುಮತಿ_ಮೌಲ್ಯ, 일반 프로세스/스레드 스케줄러 |
| ಪೂರೈಸು_ಆದೇಶ ಸಮಯ_ಮೌಲ್ಯ 제한 | GIC-400 타이머로 무한 ಸ್ಪ್ರಿಂಟ್_ಮೌಲ್ಯ ನಿರ್ಗಮನ_ಅಪ್ಲಿ; ಸಂವಾದಕ 입력 대기는 기한 ತಾಜಾಮಾಡು, 터미널별 EL0 ಅಪ್ಲಿ_f5044b9b 중단·재개 | 일반적인 선점형 다중작업. 긴 ಕರ್ನಲ್_ಮೌಲ್ಯ 호출 도중에는 종료가 지연될 ಅಂಕಿ 있음 |
| ಕಡತ | Java RAM ಕಡತ 64개 × 16384바이트, 루트를 포함한 디렉터리 16개, ಪೀರ್_ಮೌಲ್ಯ/절대 ಮಾರ್ಗ 63바이트, 서술자 16개 | ಅನುಮತಿ_ಮೌಲ್ಯ, 디스크/SD 영속 ಸ್ಟೋರ್_ಮೌಲ್ಯ |
| 네트워크 | lwIP IPv4 TCP/UDP/ARP/ICMP, SLIP, GENET/PHY·DHCP 구현, 게스트 FTP·SSH·VNC | GENET 실물 ಸಕ್ರಮೀಕರಿಸು, Wi-Fi, DNS, 일반 TLS 소켓, RDP |
| GUI | ಗರಿಷ್ಟ 네 ಟರ್ಮಿನಲ್ ವಿಂಡೋ, ಆಯ್ಕೆ_ಮೌಲ್ಯ·ಸರಿಸು_ಮೌಲ್ಯ·X ಮುಚ್ಚು, 한글 ಫಾಂಟ್_ಮೌಲ್ಯ, Swing 부분집합; 게스트 VNC 화면·입력·두벌식 | 실물 USB 입력, 전체 AWT/Swing·Java2D·ವಿಂಡೋ 관리 정책 |
| 작업 ಎಳೆ_ಮೌಲ್ಯ | ಕರ್ನಲ್_ಮೌಲ್ಯ 작업 2개와 주 작업; JVM 내부 ಎಳೆ_ಮೌಲ್ಯ ಗರಿಷ್ಟ 4개, start/join/yield·synchronized | pthread, SMP, Java Thread 전체 API |
| 다국어 | UTF-16 리터럴→UTF-8 UART, 한글·일본어·아랍어·이모지, UTF-8 ಫೈಲ್_ಹೆಸರು_ಪಠ್ಯ/전문 | GUI의 일반 다국어 조판 |

ಪೂರೈಸು_ಆದೇಶ 버튼 화면은 5×7 영문 글꼴을 쓰며, ಟರ್ಮಿನಲ್ 창은 Noto CJK/DejaVu에서 생성한 한글·Unicode 비트맵 글꼴을 쓴다. UART와 ನಿಜವಾದ_ಡೇಟಾ 프레임버퍼의 한글 표시를 시험한다. 루프백은 동일 ಕರ್ನಲ್_ಮೌಲ್ಯ 내부의 전문 전달이며 IP 패킷을 Ethernet으로 내보내는 드라이버가 아니다. 바깥 IPv4는 lwIP TCP/UDP 스택으로 보조 UART SLIP 경로를 사용한다. `python3 ಪರಿಕರಗಳು/ಪೂರೈಸು_ಆದೇಶ.py --network`로 QEMU NAT를 연결하고 `ftpd start`로 서비스를 시작한다.

Java의 정확한 API·문법·ಪೂರೈಸು_ಆದೇಶ 제한과 ಕನ್ನಡ 사용법은 [자체 JVM과 ಕನ್ನಡ ಲೈಬ್ರರಿ](자바실행환경.md)에 정리했다. ವರ್ಗ_ಮೌಲ್ಯ_55654bf1 ಕಡತ/JAR 배포는 [한국어자바](한국어자바) 소스에서 재현한다. 기존 Linux판 `ಕನ್ನಡ.ಜಾವಾ`와 별도인 `ಕನ್ನಡ.자체` 패키지다.

**vi·여러 ವಿಂಡೋ·Swing·한글 Java/Python/C/C++·posix-kor 예제는 [한글 개발 매뉴얼](개발안내.md)에 정리했다.**

GUI ಟರ್ಮಿನಲ್ ಪೂರೈಸು_ಆದೇಶ·단축키·ಶೆಲ್ ಆಜ್ಞೆ·제한은 [셸과 ಟರ್ಮಿನಲ್ 사용법](셸과터미널.md)에 정리했다.

## 현재 컴퓨터에서 ಪೂರೈಸು_ಆದೇಶ

```sh
cd /home/user/jkoros/platforms/rpi4-native
make test
make run
```

ನಿರ್ಗಮನ_ಅಪ್ಲಿ: **Ctrl+A ಮುಂದೆ_ಅಂಶ X**. 게스트 C/AOT ಪರಿಕರಗಳು 빌드에는 `make rpi-prepare`로 준비한 ARM64 SDK 헤더와 libgcc 산술 보조 함수도 필요하다. libc나 Linux 커널을 게스트에 넣는 것은 아니다. ಹೋಸ್ಟ್ 도구는 JDK 11 이상, Python 3.6 이상, Clang/Clang++, AArch64 GNU binutils, Make, `libnewlib-dev` 헤더다. MicroPython은 `/usr/include/newlib` 헤더를 사용하며 다른 위치는 `NEWLIB_INCLUDE`로 지정한다. newlib 런타임을 이식·링크한 것은 아니다. 컴파일러 의미 비교에는 GCC/UBSan도 사용한다. 기존 `../rpi4/build/host`의 QEMU 11.0.3이 있으면 이용하며, 그렇지 않으면 PATH의 QEMU를 사용한다. `QEMU_AARCH64=/절대/ಮಾರ್ಗ/qemu-system-aarch64`로 지정할 수도 있다. `raspi4b` ಬೆಂಬಲ_ಮೌಲ್ಯ 여부를 확인한 후 실행한다.

명령은 **Enter를 눌러 ಪೂರೈಸು_ಆದೇಶ**한다. 기존 한 ಅಕ್ಷರ_ಮೌಲ್ಯ 명령도 Enter가 필요하다.

```text
javac Hello.java
java Hello "한글 ಆರ್ಗ್ಯುಮೆಂಟುಗಳು 😀"
python hello.py
python -c 'print(2**100)'
ls
cat python.txt
run cpp
net test
gui
```

| ಆಜ್ಞೆ | ಹಕ್ರಿಯೆ |
|---|---|
| `help` / `info` | ಆಜ್ಞೆ·ನಿಜವಾದ_ಡೇಟಾ 구현 ಸ್ಥಿತಿ_ಮೌಲ್ಯ |
| `ls` / `cat FILE` / `rm FILE` | RAM ಕಡತ ನಮೂದು_ಪಟ್ಟಿ·ವಿಷಯ_ಮೌಲ್ಯ·삭제 |
| `vi FILE` | ಬಳಕೆದಾರ 영역 vi 부분집합, 한글 ಸಂಪಾದನೆ_ಮೌಲ್ಯ·ಸ್ಟೋರ್_ಮೌಲ್ಯ·검색·되돌리기 |
| `edit FILE` | ಕಡತ 전체를 새로 입력; 단독 `.` 줄로 ಸ್ಟೋರ್_ಮೌಲ್ಯ, Ctrl-C로 ರದ್ದು_ಆಪರೇಶನ್ |
| `javac FILE.java` / `java CLASS [ARGS]` | 자체 제한형 Java ಸಂಕಲಿಸು_ಮೂಲ·ಪೂರೈಸು_ಆದೇಶ |
| `python FILE.py [ARGS]` / `python -c 'CODE'` | MicroPython ಸಂಕಲಿಸು_ಮೂಲ·ಪೂರೈಸು_ಆದೇಶ |
| `load FILE` / `hex FILE` | 16진수 바이너리 입력/ಔಟ್_ಪುಟ್; 입력은 단독 `.` 줄로 ಸ್ಟೋರ್_ಮೌಲ್ಯ |
| `run FILE.elf [ARGS]` / `run cpp` | 업로드한 자체 ABI ELF / 내장 C++ ಉದಾಹರಣೆಗಳು |
| `net test` / `tasks` / `selftest` | UDP 루프백 / 협력식 작업 / EL0 ರಕ್ಷಿಸಿ_ಮೌಲ್ಯ 시험 |
| `gui` / `terminal` | ಪೂರೈಸು_ಆದೇಶ 화면 / 한글 GUI ಟರ್ಮಿನಲ್; F12로 ಟರ್ಮಿನಲ್ ತೆರೆ·ಮುಚ್ಚು |
| `samples` | 삭제한 ಅಕ್ಷಮ_ಬೆಲೆ ಉದಾಹರಣೆಗಳು ಮರಳಿಪಡೆ_ಸ್ಥಿತಿ; 기존 파일은 보존 |

예를 들어 `edit 인사.java`를 입력한 ಮುಂದೆ_ಅಂಶ ಕೆಳಗೆ 소스를 입력한다.

```java
public class 인사 { public static void main(String[] args) { int ಮೌಲ್ಯ = 7; System.out.println("한글=" + ಮೌಲ್ಯ); } }
```

그다음 단독 `.` 줄로 저장하고 `javac 인사.java`, `java 인사`를 실행한다. 편집기는 기존 파일에 커서를 이동하는 방식이 아니라 전체 교체 방식이다. ರದ್ದು_ಆಪರೇಶನ್·잘못된 16진수·용량 초과는 원본을 보존한다. 줄은 4096바이트, 파일은 16384바이트, ಪೂರೈಸು_ಆದೇಶ 인수는 ಗರಿಷ್ಟ 8개·각각 UTF-8 255바이트다. 일반 ಆಜ್ಞೆ 인수는 ಗರಿಷ್ಟ 32개다. ಕೋಟ್·백슬래시·ಶೆಲ್ 변수·파이프·리다이렉션 범위는 [ಶೆಲ್ ವಿವರ](셸과터미널.md)을 참고한다.

GUI 터미널은 다음과 같이 실행하고 Remmina에서 **VNC**, ಇಮೇಲ್ **127.0.0.1:5902**로 연결한다. 키보드·한글 Unicode 입력·명시적 ಅಂಟಿಸು_ಮೌಲ್ಯ·ಪೂರೈಸು_ಆದೇಶ 버튼의 마우스 클릭을 QEMU 도구가 UART에 전달한다.

```sh
make desktop
# GUI + 네트워크: python3 ಪರಿಕರಗಳು/ಪೂರೈಸು_ಆದೇಶ.py --desktop --network
# 다른 포트: python3 ಪರಿಕರಗಳು/ಪೂರೈಸು_ಆದೇಶ.py --desktop --port 5903
```

종료는 실행한 ಹೋಸ್ಟ್ 터미널에서 Ctrl+C다. 기존 `python3 ಪರಿಕರಗಳು/ಪೂರೈಸು_ಆದೇಶ.py --vnc 127.0.0.1:2`는 화면 보기와 별도 UART 입력을 유지한다. `make run`은 일반 UART 셸이다. ನಿಜವಾದ_ಡೇಟಾ Pi4 USB 입력기는 아직 없으며, VNC ಸಂಪರ್ಕ_ಕಲ್ಪಿಸು 도구는 QEMU 시험용이다.

GUI의 다섯 버튼은 ನಿಜವಾದ_ಡೇಟಾ C++/UDP ELF ಪೂರೈಸು_ಆದೇಶ, `Hello.java` ಸಂಕಲಿಸು_ಮೂಲ 후 JVM ಪೂರೈಸು_ಆದೇಶ, `hello.py` ಪೂರೈಸು_ಆದೇಶ, GUI ಟರ್ಮಿನಲ್ 열기를 수행한다. 한 번에 한 프로그램이 CPU에서 실행되며 일반 실행에는 약 2초 기한이 있다. vi·Swing은 ಸಂವಾದಕ 대기에서 기한을 갱신하고 다른 터미널로 전환할 때 ಮೆಮೊರಿ_ಡೇಟಾ·CPU 문맥을 보관한다. ಶೆಲ್·편집기에서 입력을 기다리는 시간에는 이 제한이 적용되지 않는다.

## ನಿಜವಾದ_ಡೇಟಾ 산출물과 Pi4 SD ಬಿಲ್ಡ್_ಇಮೇಜ್

```sh
make image   # ಕರ್ನಲ್_ಮೌಲ್ಯ, SD ಬಿಲ್ಡ್_ಇಮೇಜ್, 부팅 ZIP, 사용자용 SDK
make sdk     # SDK만 다시 ರಚಿಸಿ
```

| ಮಾರ್ಗ | 용도 |
|---|---|
| `build/kernel8.img` | 자체 ಕರ್ನಲ್_ಮೌಲ್ಯ 기계어, 적재 ಇಮೇಲ್ 0x80000 |
| `build/kernel.elf`, `kernel.map` | ಕರ್ನಲ್_ಮೌಲ್ಯ ಚಿಹ್ನೆ_ಮೌಲ್ಯ·ಜೋಡಣೆ_ಲೇಔಟ್ |
| `build/user/demo.elf` | ಬಳಕೆದಾರ ಮೋಡ್_ಮೌಲ್ಯ C++ ಕಡತ/힙/실수/그래픽 ಉದಾಹರಣೆಗಳು |
| `build/user/network.elf` | ಬಳಕೆದಾರ ಮೋಡ್_ಮೌಲ್ಯ C++ UDP 루프백 ಉದಾಹರಣೆಗಳು |
| `build/user/java-tools.elf` | 자체 Java 부분집합 컴파일러/JVM, 전체 JDK/JRE 아님 |
| `dist/jkoros-native-korean.jar` | ಹೋಸ್ಟ್ javac용 ಕನ್ನಡ API ವರ್ಗ_ಮೌಲ್ಯ_55654bf1; 같은 클래스가 자체 JVM에도 내장됨 |
| `dist/jkoros-native-korean-sources.zip` | ಕನ್ನಡ API Java ಮೂಲ |
| `build/user/vi.elf` | 자체 UTF-8 vi ಆಜ್ಞೆ 부분집합 ಸಂಪಾದಕ |
| `build/user/python.elf` | 자체 ABI용 MicroPython 1.24.1, CPython 아님 |
| `build/user/fault.elf` | 의도적 침범/무한 반복을 수행하는 ರಕ್ಷಿಸಿ_ಮೌಲ್ಯ 시험 전용 |
| `build/libposix-kor-arm64.a` | **ಕರ್ನಲ್_ಮೌಲ್ಯ 내부**에서 Java ಕಡತ 구현을 직접 부르는 기존 ಸಂಪರ್ಕ_ಕಲ್ಪಿಸು |
| `build/libposix-kor-user.a` | **EL0 ಬಳಕೆದಾರ ಅಪ್ಲಿ_f5044b9b**에서 SVC로 ಕಡತ/루프백을 호출하는 새 ಸಂಪರ್ಕ_ಕಲ್ಪಿಸು |
| `dist/jkoros-native-rpi4.img` | 128 MiB MBR/FAT32 SD ಬಿಲ್ಡ್_ಇಮೇಜ್ |
| `dist/jkoros-native-rpi4-boot.zip` | FAT32 부팅 파티션에 복사할 ಕಡತ ಸಮೂಹ_ಮೌಲ್ಯ |
| `dist/jkoros-native-aarch64-sdk.tar.gz` | 사용자용 헤더·ಚಲಾಯಿಸು_2 ಕೋಡ್_ಮೌಲ್ಯ·ಲೈಬ್ರರಿ·링커 ಲಿಪಿ_ಮೌಲ್ಯ·ಉದಾಹರಣೆಗಳು |
| `dist/manifest.json`, `build/build.json` | SHA256과 ನಿಜವಾದ_ಡೇಟಾ ಬೆಂಬಲ_ಮೌಲ್ಯ ಸ್ಥಿತಿ_ಮೌಲ್ಯ |

이미지는 확인된 공식 Pi 부팅 묶음에서 `start4.elf`, `fixup4.dat`, Pi4 DTB와 disable-bt overlay를 가져온다. Linux kernel/initramfs/rootfs는 넣지 않는다. 펌웨어·MicroPython·ಟರ್ಮಿನಲ್ ಫಾಂಟ್_ಮೌಲ್ಯ 라이선스와 ಫಾಂಟ್_ಮೌಲ್ಯ 출처 해시도 동봉한다. ಕಡತ ರಚಿಸಿ 스크립트는 물리 디스크에 기록하지 않는다.

예비 microSD에 ಬಿಲ್ಡ್_ಇಮೇಜ್ ಲಾಗ್_ದಾಖಲೆ 도구로 `.img`를 기록하거나 FAT32 부팅 파티션 최상위에 ZIP 내용을 푼다. ಬಿಲ್ಡ್_ಇಮೇಜ್ 기록은 선택한 카드의 기존 내용을 지우므로 대상을 확인한다. Pi4 ಅಕ್ಷಮ_ಬೆಲೆ EEPROM SD 부팅을 전제로 한다. UART는 **3.3V TTL, 115200 8N1**, GPIO14/TXD(8번)→어댑터 RX, GPIO15/RXD(10번)→TX, GND(6번) 연결이다. GPIO에 5V 신호를 연결하지 않는다.

**실물 Pi4 부팅은 미검증이다.** QEMU `-kernel`은 SD의 VideoCore 펌웨어를 실행하지 않고 커널을 직접 적재한다. SD ಕಡತ 구성·ಕರ್ನಲ್_ಮೌಲ್ಯ 체크섬 검사와 물리 ಬೋರ್ಡ್ 부팅 검증은 별개다. MMU 사용 전에는 펌웨어의 캐시/MMU가 꺼져 있고 EL1 또는 EL2로 진입하는 통상 부팅 조건을 전제로 한다. 세 보조 코어는 대기시키며 한 코어만 사용한다.

## C++와 ಕನ್ನಡ API 사용

SDK를 풀고 호스트에서 컴파일한다.

```sh
tar -xzf dist/jkoros-native-aarch64-sdk.tar.gz -C build
cd build/jkoros-native-sdk
python3 compile.py examples/파일예제.cpp -o demo.elf
python3 compile.py examples/통신예제.cpp -o network.elf
```

진입점은 `extern "C" int ಆರಂಭಿಸು_ಬಳಕೆದಾರ_ಅಪ್ಲಿ(int)`이다. ಬಳಕೆದಾರ C++는 FP/SIMD를 사용할 ಅಂಕಿ 있다. ಕರ್ನಲ್_ಮೌಲ್ಯ C/Java AOT는 일반 레지스터만 사용하므로 ವಿನಾಯಿತಿ ಪ್ರಕ್ರಿಯೆ_ಮೌಲ್ಯ_ನಮೂದು 중 ಬಳಕೆದಾರ FP 상태를 건드리지 않는다. ಬಳಕೆದಾರ ನಮೂದು_ಬಿಂದು_ಮೌಲ್ಯ 시 FP 상태를 초기화하고 ಕರ್ನಲ್_ಮೌಲ್ಯ 복귀에 필요한 상태를 보존한다.

```cpp
#include "파일규약.h"
extern "C" int ಆರಂಭಿಸು_ಬಳಕೆದಾರ_ಅಪ್ಲಿ(int) {
    int ಕಡತ = ರಚಿಸು_ಫೈಲ್("인사.txt", ಓದು_ಬರೆ | 없으면만들기 | 내용비우기, 0600);
    if (ಕಡತ < 0) return 1;
    const char ವಿಷಯ_ಮೌಲ್ಯ[] = "안녕하세요";
    int ಮಾಪನ = ಬರೆ_ಫೈಲ್_ಡೇಟಾ(ಕಡತ, ವಿಷಯ_ಮೌಲ್ಯ, sizeof(ವಿಷಯ_ಮೌಲ್ಯ) - 1);
    ಮುಚ್ಚು_ಫೈಲ್(ಕಡತ);
    return ಮಾಪನ == sizeof(ವಿಷಯ_ಮೌಲ್ಯ) - 1 ? 0 : 2;
}
```

[ಕಡತ ಉದಾಹರಣೆಗಳು](ಬಳಕೆದಾರ/파일예제.cpp)와 [통신 ಉದಾಹರಣೆಗಳು](ಬಳಕೆದಾರ/통신예제.cpp)가 ನಿಜವಾದ_ಡೇಟಾ 부팅 시험 대상이다. `파일규약.h`의 이름은 커널용/사용자용 모두 같지만 **링크하는 라이브러리가 다르다**. 사용자용은 `svc #0`으로 호출하고 ಕಡತ ಪ್ರಕ್ರಿಯೆ_ಮೌಲ್ಯ_ನಮೂದು 및 루프백 전달은 Java 커널에서 실행한다. `통신규약.h`의 소켓 함수는 현재 사용자용 라이브러리에 구현돼 있다.

새 프로그램은 ಕರ್ನಲ್_ಮೌಲ್ಯ 재빌드 없이 `load FILE.elf`와 `run FILE.elf`로 실행한다. 호스트에서 ಮುಂದೆ_ಅಂಶ 도구를 사용하면 **새 QEMU를 부팅해 업로드한 ನಿಜವಾದ_ಡೇಟಾ 바이트를 재확인한 ಹಿಂದೆ_ಮೌಲ್ಯ 게스트에서 ಪೂರೈಸು_ಆದೇಶ**하고 종료한다. 이 도구의 새 VM에서 만든 RAM 자료는 종료할 때 사라진다.

```sh
cd /home/user/jkoros/platforms/rpi4-native
python3 ಪರಿಕರಗಳು/ಪೂರೈಸು_ಫೈಲ್.py build/jkoros-native-sdk/demo.elf
python3 ಪರಿಕರಗಳು/ಪೂರೈಸು_ಫೈಲ್.py ಉದಾಹರಣೆಗಳು/Hello.java "한글 ಆರ್ಗ್ಯುಮೆಂಟುಗಳು"
python3 ಪರಿಕರಗಳು/ಪೂರೈಸು_ಫೈಲ್.py ಉದಾಹರಣೆಗಳು/hello.py
```

이 경로는 16KiB 이하의 `.elf`, `.java`, `.class`, `.py`를 지원한다. 큰 내장 Java/MicroPython ELF 자체는 ಕರ್ನಲ್_ಮೌಲ್ಯ 묶음에 포함되어 이 ಕಡತ 한도를 적용받지 않는다. **C++ 컴파일러는 ಹೋಸ್ಟ್ SDK의 Clang++**이며 게스트 내부 GCC/Clang 컴파일러는 아직 없다. SDK만으로 일반 Linux 프로그램을 실행할 수는 없다. Linux ELF, 동적 ಲೈಬ್ರರಿ, PT_TLS, PT_INTERP, PT_DYNAMIC, ಪೂರೈಸು_ಆದೇಶ·ಬರೆ 겸용 세그먼트는 로더가 거부한다. 구체적인 호출 ಪದಸೂಚಿ·ಇಮೇಲ್ ಕ್ಲಿಪ್·오류는 [ಬಳಕೆದಾರ ABI](사용자호출규약.md)를 참고한다.

RAM 파일은 재부팅 시 사라진다. `파일저장확정`은 -1과 ENOSYS를 반환한다. 파일의 mode 인수를 저장하지 않으며 ಅನುಮತಿ_ಮೌಲ್ಯ·dup/fcntl은 없다. 디렉터리와 ಪೀರ್_ಮೌಲ್ಯ/절대 경로는 같은 RAM 저장소에서 처리한다. UDP 전문은 ಗರಿಷ್ಟ 512바이트, 소켓은 8개, 수신 큐는 소켓당 4개다. 수신할 자료가 없거나 큐가 가득 차면 EAGAIN을 반환한다. ಬಳಕೆದಾರ ನಿರ್ಗಮನ_ಅಪ್ಲಿ 시 열린 ಕಡತ 서술자와 소켓을 회수한다.

## ಸಕ್ರಮೀಕರಿಸು ಮಾಪನ

`make test-jvm`은 9개 프로그램을 OpenJDK와 ನಿಜವಾದ_ಡೇಟಾ 자체 커널에서 실행해 결과를 비교한다. `make test`에도 포함된다. 별도 `ಪರಿಕರಗಳು/부팅시험.py`는 Java ಆಯತ API의 ನಿಜವಾದ_ಡೇಟಾ 화면 픽셀까지 검사한다. `make test-shell`, `make test-desktop`은 새 셸과 ನಿಜವಾದ_ಡೇಟಾ VNC 입력·한글 ಟರ್ಮಿನಲ್ 화면을 검사하며 `make test`에도 포함된다.

`make test-windows`, `make test-swing`, `make test-stream`, `make test-coding`도 제공하며 `make test`에 포함된다.

`make test`는 OpenJDK와 AOT ಆಪರೇಶನ್_ಮೌಲ್ಯ ಮಾಪನ 비교, 런타임 ದೋಷ 중단, 미지원 Java 거부와 함께 별도 QEMU VM에서 다음을 검사한다.

- 기존 Java ಕರ್ನಲ್_ಮೌಲ್ಯ 계산·UTF-8·C++ 직접 호출·협력식 작업 및 프레임버퍼.
- 손상/잘못된 ABI/ಇಮೇಲ್ 초과/겹친 페이지/W+X 등 ELF ನಿರಾಕರಿಸು_ಮೌಲ್ಯ 사례 22개.
- EL0 C++ 생성자·RAII·실수 ಆಪರೇಶನ್_ಮೌಲ್ಯ·ಕಡತ·힙 및 잘못된 시스템 호출 ಸೂಚಕ.
- ಕರ್ನಲ್_ಮೌಲ್ಯ/ಕೋಡ್_ಮೌಲ್ಯ/MMIO ಬರೆ·ಪ್ರವೇಶ_ನಮೂದು, NX 스택·NULL ಪೂರೈಸು_ಆದೇಶ, guard page, 특권 ಆಜ್ಞೆ 차단.
- SVC를 호출하지 않는 무한 반복을 타이머로 종료한 후 정상 ಅಪ್ಲಿ_f5044b9b 재실행.
- ಸ್ಪ್ರಿಂಟ್_ಮೌಲ್ಯ ಪೂರೈಸು_ಆದೇಶ 시 ಕಡತ/소켓 누수 방지, UDP 왕복·보낸 ಇಮೇಲ್·잘린 수신·큐 포화·빈 전문·미지원 통신 ದೋಷ.
- ಶೆಲ್ ಸಂಪಾದನೆ_ಮೌಲ್ಯ·ರದ್ದು_ಆಪರೇಶನ್·16진수 업로드/다운로드·ಬಳಕೆದಾರ ELF 실행과 잘못된 ELF ನಿರಾಕರಿಸು_ಮೌಲ್ಯ.
- 게스트 Java → OpenJDK `-Xverify:all`, OpenJDK → 게스트 JVM 교차 ಪೂರೈಸು_ಆದೇಶ, 한글 ವರ್ಗ_ಮೌಲ್ಯ_55654bf1·변수·ಫೈಲ್_ಹೆಸರು_ಪಠ್ಯ.
- 여러 ವಿಂಡೋ·vi ಸ್ಟೋರ್_ಮೌಲ್ಯ·ಸಂಪಾದನೆ_ಮೌಲ್ಯ·되돌림·ಬಳಕೆದಾರ ಸ್ಥಿತಿ_ಮೌಲ್ಯ 중단/재개, Swing 한글 입력·이벤트·X ಮುಚ್ಚು, 연결형 루프백, C/C++ 한글 SDK ಉದಾಹರಣೆಗಳು.
- MicroPython Unicode·큰 ಪೂರ್ಣಸಂಖ್ಯೆ·ವರ್ಗ_ಮೌಲ್ಯ_55654bf1·GC ಸ್ಪ್ರಿಂಟ್_ಮೌಲ್ಯ·ಕಡತ import·ವಿನಾಯಿತಿ·ಕಡತ·UDP 왕복·ಸಮಯ_ಮೌಲ್ಯ 초과 후 복귀.
- GUI ಆಯ್ಕೆ_ಮೌಲ್ಯ ಸರಿಸು_ಮೌಲ್ಯ, C++/UDP/Java/MicroPython 버튼 ಪೂರೈಸು_ಆದೇಶ, 콘솔 복귀 및 ನಿಜವಾದ_ಡೇಟಾ 프레임버퍼 픽셀/ಫಾಂಟ್_ಮೌಲ್ಯ.
- 디렉터리·변수·ಸ್ಥಿತಿ·ಕಡತ ಆಜ್ಞೆ·ಲಿಪಿ_ಮೌಲ್ಯ·순차 파이프·리다이렉션·용량 초과 ಮರಳಿಪಡೆ_ಸ್ಥಿತಿ, Python stdin/EOF와 Java/Python stdout.
- ಆಜ್ಞೆ ಲಾಗ್_ದಾಖಲೆ·긴 한글 입력 ಸಂಪಾದನೆ_ಮೌಲ್ಯ·완성·ಟರ್ಮಿನಲ್ 스크롤, 그래픽 ಅಪ್ಲಿ_f5044b9b ನಿರ್ಗಮನ_ಅಪ್ಲಿ 후 ವಿಂಡೋ 복원, ನಿಜವಾದ_ಡೇಟಾ VNC Unicode ಕೀ_ಮೌಲ್ಯ·ಅಂಟಿಸು_ಮೌಲ್ಯ·마우스.

[ಕರ್ನಲ್_ಮೌಲ್ಯ 시험 ಲಾಗ್_ದಾಖಲೆ](build/verification/implementation-test.log), [ಶೆಲ್ 시험](build/verification/shell/report.json), [VNC 시험](build/verification/desktop/report.json), [ಯಂತ್ರ 판독 ಮಾಪನ](build/verification/report.json), [직렬 ಲಾಗ್_ಮೌಲ್ಯ](build/verification/serial.log), [GUI 화면](build/verification/gui-python.png)을 확인할 ಅಂಕಿ 있다. VNC RFB 3.8 ಸಂಪರ್ಕ_ಕಲ್ಪಿಸು 및 640×480 화면 정보도 검사한다. [SDK 재컴파일 ಮಾಪನ](build/verification/sdk.json)는 두 예제의 ನಮೂದು_ಬಿಂದು·적재 세그먼트·ABI note가 부팅 시험한 ELF와 일치함을 확인한다. ಚಿಹ್ನೆ_ಮೌಲ್ಯ 등 비적재 메타데이터를 포함한 ಕಡತ 전체의 SHA256까지 같다고 의미하지는 않는다.

## Java와 Python의 정확한 ಕ್ಲಿಪ್

자체 `javac`는 버전 49 `.class`를 생성하며 JVM은 ಬೆಂಬಲ_ಮೌಲ್ಯ 명령으로 구성된 버전 45–52 클래스를 실행한다. ಸ್ಥಾಯಿ_ಮೌಲ್ಯ ಕಾರ್ಯ_ಮೌಲ್ಯ·재귀·int/boolean/char/String·ಸ್ಥಿತಿ/ಸ್ಪ್ರಿಂಟ್_ಮೌಲ್ಯ·ಸ್ಟ್ರಿಂಗ್_ಮೌಲ್ಯ 결합과 일부 ಕಡತ 스트림을 지원한다. UTF-8 문자열과 문자 리터럴, ASCII 및 현대 한글 음절/조합 자모 식별자를 처리한다. Unicode ಗುರುತಿಸುವಿಕೆ_ಮೌಲ್ಯ 전체 ನೋಡುವ_ಕೋಷ್ಟಕ·Unicode ಮೂಲ_ವೃಕ್ಷ 이스케이프는 구현하지 않았다. 게스트 ಮೂಲ_ವೃಕ್ಷ 컴파일러는 일반 ಆಬ್ಜೆಕ್ಟ್_ಮೌಲ್ಯ·ವಿನಾಯಿತಿ·Thread 구문을 아직 컴파일하지 못한다. ಹೋಸ್ಟ್ `javac --release 8`로 만든 ಬೆಂಬಲ_ಮೌಲ್ಯ 부분집합 클래스는 자체 JVM 0.4의 ಆಬ್ಜೆಕ್ಟ್_ಮೌಲ್ಯ·ವಿನಾಯಿತಿ·Thread·UDP와 ಕನ್ನಡ API를 사용할 ಅಂಕಿ 있다. Swing은 문서화한 자체 API 부분집합을 제공하며 JAR 로더는 제공하지만 전체 AWT/Swing·JDK 표준 라이브러리는 없다. 정확한 범위는 [자체 JVM ವಿವರ](자바실행환경.md)이 기준이다. 상세 ಭಾಷೆ 범위는 [공유 Java ಪರಿಕರಗಳು ವಿವರ](../../ದಸ್ತಾವೇಜು/자바개발환경.md)을 참고하되, 그 문서의 x86 ಶೆಲ್/ಸ್ಟೋರ್_ಮೌಲ್ಯ/실행시간과 이 ARM64 판의 차이에 유의한다.

MicroPython은 공식 **1.24.1 ಮೂಲ_ವೃಕ್ಷ**를 자체 AArch64 EL0/SVC 대상으로 빌드했다. Python 문법의 ಕಾರ್ಯ_ಮೌಲ್ಯ·ವರ್ಗ_ಮೌಲ್ಯ_55654bf1·ವಿನಾಯಿತಿ·리스트/ನಿಘಂಟು·Unicode·GC·가변 정밀도 정수를 제공한다. 현재 구성은 ಪೂರ್ಣಸಂಖ್ಯೆ 빌드로 `float`, `complex`, `math`가 없으며 CPython 전체 표준 ಲೈಬ್ರರಿ, pip, subprocess, threading, 일반 socket과 ಅಕ್ಷಮ_ಬೆಲೆ `open()` ಕಡತ 객체는 제공하지 않는다. `python FILE.py` 및 `-c` 실행만 제공하며 REPL은 아직 없다. 각 실행의 ಆಬ್ಜೆಕ್ಟ್_ಮೌಲ್ಯ·모듈은 ನಿರ್ಗಮನ_ಅಪ್ಲಿ 시 회수되고 RAM 파일만 ಮುಂದೆ_ಅಂಶ 실행에 남는다.

`import jkoros`로 ಮುಂದೆ_ಅಂಶ 시스템 연결을 쓴다. 모두 SVC를 통해 자체 Java 커널에 접근한다.

| ಕಾರ್ಯ_ಮೌಲ್ಯ | ಹಕ್ರಿಯೆ |
|---|---|
| `stdin(limit)` | 현재 표준 입력에서 ಗರಿಷ್ಟ limit바이트(0…16384)를 bytes로 읽음; EOF는 빈 bytes, UART ಡೇಟಾ 없음은 OSError(11) |
| `read(name)` | ಪೀರ್_ಮೌಲ್ಯ/절대 RAM 경로의 ಕಡತ 전체를 bytes로 읽음 |
| `write(name, data)` | str/bytes 버퍼를 RAM 파일에 새로 ಸ್ಟೋರ್_ಮೌಲ್ಯ, 쓴 ಬೈಟ್_ಮೌಲ್ಯ ಅಂಕಿ 반환 |
| `remove(name)` | RAM ಕಡತ 삭제 |
| `rect(x, y, w, h, color)` | 선택한 ನಿಜವಾದ_ಡೇಟಾ 화면 ಗಾತ್ರ 안의 ಆಯತ ಚಿತ್ರರಚನೆ_ಮೌಲ್ಯ; 기존 보드의 RGB32 ಮೌಲ್ಯ |
| `ticks_ms()` | 부팅 후 ಮಿಲಿಸೆಕೆಂಡ್, 32비트 ಆವರ್ತನೆ_ಮೌಲ್ಯ |
| `udp_open(port)` | 127.0.0.1의 UDP 소켓 ತೆರೆ/묶기; 0은 자동 포트 |
| `udp_send(fd, port, data)` | 루프백 ಗಮ್ಯಸ್ಥಾನ_ಮೌಲ್ಯ 포트에 str/bytes 버퍼 ವರ್ಗಾವಣೆ_ಮೌಲ್ಯ |
| `udp_recv(fd)` | `(bytes, 보낸포트)` 반환; 비어 있으면 `OSError(11)` |
| `udp_close(fd)` | 소켓 ಮುಚ್ಚು |

```python
import jkoros
first = jkoros.udp_open(9401)
second = jkoros.udp_open(9402)
jkoros.udp_send(first, 9402, b"hello")
print(jkoros.udp_recv(second))  # (b'hello', 9401)
jkoros.udp_close(first)
jkoros.udp_close(second)
```

이식 ಕೋಡ್_ಮೌಲ್ಯ: [python/](파이썬연결/), [ಬಳಕೆದಾರ Java ಸಂಪರ್ಕ_ಕಲ್ಪಿಸು](ಬಳಕೆದಾರ/자바연결.c). 공식 [MicroPython 이식 README_ಫೈಲ್_eb81d7d9](https://docs.micropython.org/en/latest/develop/porting.html)를 참고했다. ಮೂಲ_ವೃಕ್ಷ URL·ಹ್ಯಾಶ್_ಫೈಲ್·라이선스는 [vendor README_ಫೈಲ್_eb81d7d9](vendor/README.md)에 기록했다.

## 남은 작업

| ಮುಂದೆ_ಅಂಶ ಹಂತ_ಮೌಲ್ಯ | 완료 ಬಿಂಬಿಸು_ಮೂಲ |
|---|---|
| 영속 ಸ್ಟೋರ್_ಮೌಲ್ಯ·ಪೂರೈಸು_ಆದೇಶ ಕಡತ 입력 | SD/MMC 및 디스크 ಕಡತ 시스템, 시스템/ಬಳಕೆದಾರ 볼륨; 현재 ELF ಕಡತ 실행은 RAM에 한정 |
| 일반 프로세스·스레드 | 프로세스별 ಇಮೇಲ್ 공간, 선점 스케줄러, TLS, ಸಿಂಕ್_ಮಾಡು/ನಿರೀಕ್ಷಣೆ_ಮೌಲ್ಯ, 신호, mmap/mprotect |
| libc와 C++ 런타임 | 자체 ABI용 libc, malloc/free, 표준 ಇನ್_ಪುಟ್_ಔಟ್_ಪುಟ್·ಗಡಿಯಾರ·ಪರಿಸರ·locale, libstdc++/ವಿನಾಯಿತಿ ಪ್ರಕ್ರಿಯೆ_ಮೌಲ್ಯ_ನಮೂದು ಸಕ್ರಮೀಕರಿಸು |
| CPython | 해당 libc와 OS API 대상으로 이식·교차 빌드하고 ಕಡತ/Unicode/스레드/소켓 시험 |
| OpenJDK/JRE | HotSpot OS ಪದರ_ಮೌಲ್ಯ, GC/JIT/스레드/신호/동적 연결과 Java 네이티브 ಲೈಬ್ರರಿ 이식; javac/java ನಿಜವಾದ_ಡೇಟಾ ಪೂರೈಸು_ಆದೇಶ |
| 외부 네트워크 | 추가한 GENET/PHY·DHCP 드라이버의 ನಿಜವಾದ_ಡೇಟಾ ಬೋರ್ಡ್ 송수신 ಸಕ್ರಮೀಕರಿಸು, DNS·Wi-Fi |
| GUI ವಿಸ್ತರಣೆ_ಮೌಲ್ಯ | USB HID, 게스트 입력기·문자 조판, Swing ವಿಂಡೋ ಗಾತ್ರ 조절·클리핑 ವಿಸ್ತರಣೆ_ಮೌಲ್ಯ, 전체 AWT/Swing 이식 |

이 표는 남은 작업이며 구현 완료 목록이 아니다. QEMU Pi4 모델에는 GENET Ethernet과 PCIe root port가 없어 외부 네트워크 드라이버는 실물 검증도 필요하다. [QEMU ಸಾಧನ_ಮೌಲ್ಯ 지원표](https://www.qemu.org/docs/master/system/arm/raspi.html)

하드웨어 및 ABI 참고: [BCM2711 ಉಪಕರಣ](https://datasheets.raspberrypi.com/bcm2711/bcm2711-peripherals.pdf), [Pi4 GIC ಇಮೇಲ್](https://github.com/raspberrypi/linux/blob/rpi-6.12.y/arch/arm/boot/dts/broadcom/bcm2711.dtsi), [mailbox ಕೆಲಸ_ಮೌಲ್ಯ](https://github.com/raspberrypi/firmware/wiki/Mailbox-property-interface), [Arm ELF64](https://github.com/ARM-software/abi-aa/blob/main/aaelf64/aaelf64.rst), [Arm FP ನಿಯಂತ್ರಣ_ಮೌಲ್ಯ 레지스터 ವಿವರಣೆ_ಮೌಲ್ಯ](https://github.com/ARM-software/arm-trusted-firmware/blob/master/include/arch/aarch64/arch.h).


## ಕನ್ನಡ C ಡೇಟಾ_ಪ್ರಕಾರ·Python ದೋಷ·ಬಂಡಲ್ ಸ್ಥಾಪಿಸು_ಮೌಲ್ಯ

C 네트워크 API는 `struct 인터넷통신주소`, enum 상수와 ನಿಜವಾದ_ಡೇಟಾ ಕನ್ನಡ 함수로
구현한다. ಮ್ಯಾಕ್ರೊ_ಮೌಲ್ಯ 별칭을 사용하지 않으며 이전 pk_* ABI도 유지한다.
Python 예제는 `ಸಿಸ್ಟಂ_ದೋಷ`, `ದೋಷ.ಪದಸೂಚಿ`, `ದೋಷ.ವಿವರ`을 사용한다.

`python3 ಪರಿಕರಗಳು/ಪೂರೈಸು_ಆದೇಶ.py --desktop --network --pip`로 시작하면 게스트에서
`pip install micropython-bisect==3.3.3`을 사용할 ಅಂಕಿ 있다. 현재는 ಹೋಸ್ಟ್ 중계를
이용하는 제한형 MicroPython ಮೂಲ_ವೃಕ್ಷ 설치기이며 CPython pip·자동 의존성 해결·C 확장은
미지원이다. 설치한 `/lib` 자료는 RAM이다. [사용법과 제한](파이썬꾸러미.md).

## 화면 ಗಾತ್ರ ಆಯ್ಕೆ_ಮೌಲ್ಯ

`python3 ಪರಿಕರಗಳು/ಪೂರೈಸು_ಆದೇಶ.py --desktop --network --resolution 1920x1080`으로 Full HD 화면을 사용한다. 기본값은 640×480이며 1280×720도 가능하다. ಟರ್ಮಿನಲ್ ಸರಿಸು_ಮೌಲ್ಯ, Swing ಮಧ್ಯ ಜೋಡಣೆ_ಲೇಔಟ್, Java·C·Python 그리기도 ನಿಜವಾದ_ಡೇಟಾ 크기를 따른다. SD 영상은 `make image RESOLUTION=1920x1080`으로 만든다. [ಸಿದ್ಧತೆಗಳು·ಕನ್ನಡ API·ಸಕ್ರಮೀಕರಿಸು README_ಫೈಲ್_eb81d7d9](화면해상도.md).

## ಕನ್ನಡ 직접 API와 화면 ತಾಜಾಮಾಡು

`example/java`는 `실행할일`, `동작받이`, `동작알림`, `ಬಟನ್`, `ಸಂಗತಿ_ಸರದಿ`,
`작업가닥`, `ಚಲಾಯಿಸು_2()`을 사용할 ಅಂಕಿ 있다. ಕನ್ನಡ GUI/가닥을 자체 JVM에 직접
연결했으며, 표준 Swing/Thread를 감싸지 않는다. ಸ್ಟ್ರಿಂಗ್_ಮೌಲ್ಯ 등 javac의 표준
계약과 전체 ಮೂಲ_ವೃಕ್ಷ 검토 범위는 [명명 README_ಫೈಲ್_eb81d7d9](명명/README_ಫೈಲ್_eb81d7d9.md), 사용법과 호환성 변경은
[ಕನ್ನಡ Java API](한국어자바/README_ಫೈಲ್_eb81d7d9.md)를 본다.

ಟರ್ಮಿನಲ್ ಸರಿಸು_ಮೌಲ್ಯ·ಗಾತ್ರ 변경은 바뀐 영역만 합성하고 달라진 화소만 표시한다.
[화면 ತಾಜಾಮಾಡು ವಿವರ](자바실행환경.md#ಟರ್ಮಿನಲ್-부분-ತಾಜಾಮಾಡು),
[부분 ತಾಜಾಮಾಡು 검사](build/verification/redraw/report.json)를 참고한다.
