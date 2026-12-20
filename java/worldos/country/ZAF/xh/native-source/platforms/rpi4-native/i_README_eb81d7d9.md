# Raspberry Pi 4 자체 Java ikheneli_ixabiso — umsebenzisi ukwenza_umyalelo 기반

현재 자체 코드의 COSL 상업 imo, 제3자 고지 및 LGPL 재연결 자료는 [COSL 배포 i_README_eb81d7d9](COSL배포안내.md)를 참고한다. tshintshela_imo 전 GPL 구성의 판단은 [이전 라이선스 검토](nikeza_ilayisensi_uhlolo.md)에 기록했다.

isiXhosa Unxibelelwano·예외 사용법은 [isiXhosa Java API](한국어자바/i_README_eb81d7d9.md), INKQUBO_ixabiso·변수·iFayili 이름의 변경과 어원 근거는 [명명 i_README_eb81d7d9](명명/i_README_eb81d7d9.md)를 참고한다.

Linux 없이 부팅하는 자체 AArch64 커널이다. Java AOT ikheneli_ixabiso 위에 **umgca_wemiyalelo isiniki_myalelo, 게스트 Java 컴파일러·JVM, MicroPython, EL0 C++ ukwenza_umyalelo, iFayili·UDP 루프백 시스템 호출, 여러 한글 GUI i_Terminal·vi Umhleli·Swing 부분집합**을 제공한다. 커널의 iFayili iingcombolo/정책·루프백 gqithisela_ixabiso·isiniki_myalelo 상태는 Java, Iskrini 합성·i_pel tshintsha_ixabiso·isalathisi·클리핑도 Java로 구현하며, CPU/MMU/isixhobo_ixabiso 경계와 i_Terminal·ikharakhtha_ixabiso 그리기 연결은 C와 어셈블리다.

**전체 JDK/JRE·CPython·표준 C++ 런타임·Swing 이식은 아직 완료되지 않았다.** 기존 [ARM64 Linux 실행판](../rpi4/README.md)의 OpenJDK/Python 패키지를 이 자체 커널에 탑재했다고 표시하지 않는다.

새로운 게스트 `cc`/`jaot`, JAR 직접 ukwenza_umyalelo, lwIP TCP/UDP와 FTP는 [FTP·C·JAR·AOT 매뉴얼](파일전송과번역.md)을 참고한다. 게스트 SSH·VNC와 Pi4 GENET/PHY·DHCP 드라이버를 추가했다. **SSH·VNC는 QEMU에서 검증하며, 실물 Pi4의 eqhagamshelweyo_ixabiso 송수신은 아직 미검증이다.** ukwenza_umyalelo·uqhagamshelo_e05f319b·iphaswedi_ixabiso 확인은 [외부 uqhagamshelo_e05f319b i_README_eb81d7d9](외부접속안내.md)에 정리했다.

셸은 EL1 ikheneli_ixabiso, `java` 등 umsebenzisi ukwenza_umyalelo 파일은 EL0에서 실행한다.
`ps`·`top`의 표시와 제한, QEMU 네트워크 ukwenza_umyalelo·uqhagamshelo_e05f319b 방법 및 eyona_yenzekileyo_iingcombolo 검증은
[ukwenza_umyalelo 계층과 외부 Unxibelelwano 점검](실행계층과외부통신점검.md)을 참고한다.

ELF는 확장자가 아닌 eyona_yenzekileyo_iingcombolo ukwenza_umyalelo 형식으로 검사한다. `./인사`처럼 확장자 없이 실행하며, 제한된 Linux ARM64 imi_ndawonye_ixabiso ELF는 `run --linux ifayile_igama_I_SMS`으로 실행한다. [ELF·Linux ABI inkxaso_ixabiso 범위와 동일 바이너리 시험](실행파일규약.md).

GUI와 네트워크는 `python3 Izixhobo/ukwenza_umyalelo.py --desktop --network`로 함께 사용한다. Java·C·Python의 isiXhosa umzekelo 13개는 [jkoros/example](../../example/README.md)에 있으며, **게스트 부팅 시 `/example/java`, `/example/c`, `/example/python`에 자동으로 준비된다.** `example java|c|python`으로 지운 예제를 복원할 inamba 있다. Remmina에서 **F9/Shift+Space/한·영 iqhosha_ixabiso**로 `[EN]`↔`[KO]` 두벌식을 전환한다(`help ko`). `make test-examples`는 같은 GUI VM에서 FTP·eyona_yenzekileyo_iingcombolo TCP/UDP·iFayili ibhayithi_ixabiso·그래픽 픽셀을 검증한다.

게스트에서 `cd /example/java` 후 `java 창예제`로 isiXhosa Swing 예제를 실행한다. i_Terminal 모서리에 마우스를 대고 **Ekhohlo 버튼으로 끌면 크기가 바뀐다**. `terminal size`는 현재 ikholam_ixabiso·umqolo_ixabiso 수를 보여 준다.

## 현재 inkxaso_ixabiso ikliphu

| 기능 | 구현·시험한 ikliphu | 아직 미지원 |
|---|---|---|
| 부팅 | Pi4 AArch64 EL1, UART, SD용 yakha_umfanekiso, QEMU raspi4b 부팅 | eyona_yenzekileyo_iingcombolo Pi4 보드에서의 펌웨어 부팅 시험 |
| Java ikheneli_ixabiso | imi_ndawonye_ixabiso Java 부분집합 → freestanding C → AArch64 AOT | 전체 Java into_ixabiso/예외/GC/JVM/표준 ilayibhrari |
| Java 개발 Izixhobo | 게스트 자체 `javac`/`java`, JVM 0.4/JAR: 다중 iklasi_ixabiso·into_ixabiso·상속·예외·GC·일부 컬렉션·Thread·IPv4 Socket/UDP·Swing 일부 API, isiXhosa ilayibhrari. 게스트 컴파일러는 imi_ndawonye_ixabiso Java 부분집합 | 전체 JDK/JRE·HotSpot·Java SE·임의의 모든 JAR·AWT/Swing 전체 |
| Python | eyona_yenzekileyo_iingcombolo MicroPython 1.24.1 EL0 이식, umthombo_umthi yakha_umthombo/ukwenza_umyalelo, iklasi_ixabiso·예외·GC·큰 inani_elipheleleyo·Unicode·iFayili·UDP/Iskrini Nxulumanisa | CPython, pip, C isongezelelo_ixabiso, 부동소수점, 일반 OS/스레드/소켓 모듈, esebenzisana_nomsebenzi REPL |
| isiniki_myalelo | UTF-8 hlela_ixabiso·ilog_umqolo·완성, 디렉터리·iFayili Umyalelo, 변수·imo·iskripthi_ixabiso, 16 KiB 순차 파이프·리다이렉션, ELF ukwenza_umyalelo | 전체 POSIX sh/Bash, 작업 isilawuli_ixabiso·동시 프로세스·PTY |
| C/AOT yakha_umthombo | 게스트 TinyCC 및 imi_ndawonye_ixabiso Java 부분집합 `jaot` → 자체 ARM64 ELF | 전체 libc·모든 Java iklasi_ixabiso AOT |
| C++ | 독립 ELF64를 EL0에서 ukwenza_umyalelo; imi_ndawonye_ixabiso 생성자, RAII 소멸자, FP/SIMD, isiXhosa iFayili/루프백 호출 | libc/libstdc++, STL, C++ 예외·RTTI·동적 Nxulumanisa |
| umsebenzisi khusela_ixabiso | 4 KiB 페이지, 코드 RX/iingcombolo RW·NX, ikheneli_ixabiso·MMIO 차단, guard page, 잘못된 isalathisi 검사 | 다중 umsebenzisi imvume_ixabiso, 일반 프로세스/스레드 스케줄러 |
| ukwenza_umyalelo ixesha 제한 | GIC-400 타이머로 무한 uniko_lomyalelo_omnye_ixabiso phuma_inkqubo; esebenzisana_nomsebenzi Igalelo 대기는 기한 qalela_ngokutsha, 터미널별 EL0 inkqubo_f5044b9b 중단·재개 | 일반적인 선점형 다중작업. 긴 ikheneli_ixabiso 호출 도중에는 종료가 지연될 inamba 있음 |
| iFayili | Java RAM iFayili 64개 × 16384바이트, 루트를 포함한 디렉터리 16개, untanga_ixabiso/절대 INDLELA 63바이트, 서술자 16개 | imvume_ixabiso, 디스크/SD 영속 Store_ixabiso |
| 네트워크 | lwIP IPv4 TCP/UDP/ARP/ICMP, SLIP, GENET/PHY·DHCP 구현, 게스트 FTP·SSH·VNC | GENET 실물 qinisekisa, Wi-Fi, DNS, 일반 TLS 소켓, RDP |
| GUI | Okona_kuninzi 네 i_Terminal i_window, ukukhetha_ixabiso·fudusa_ixabiso·X Vala, 한글 ifonti_ixabiso, Swing 부분집합; 게스트 VNC Iskrini·Igalelo·두벌식 | 실물 USB Igalelo, 전체 AWT/Swing·Java2D·i_window 관리 정책 |
| 작업 ithredi_ixabiso | ikheneli_ixabiso 작업 2개와 주 작업; JVM 내부 ithredi_ixabiso Okona_kuninzi 4개, start/join/yield·synchronized | pthread, SMP, Java Thread 전체 API |
| 다국어 | UTF-16 리터럴→UTF-8 UART, 한글·일본어·아랍어·이모지, UTF-8 ifayile_igama_I_SMS/전문 | GUI의 일반 다국어 조판 |

ukwenza_umyalelo 버튼 화면은 5×7 영문 글꼴을 쓰며, i_Terminal 창은 Noto CJK/DejaVu에서 생성한 한글·Unicode 비트맵 글꼴을 쓴다. UART와 eyona_yenzekileyo_iingcombolo 프레임버퍼의 한글 표시를 시험한다. 루프백은 동일 ikheneli_ixabiso 내부의 전문 전달이며 IP 패킷을 Ethernet으로 내보내는 드라이버가 아니다. 바깥 IPv4는 lwIP TCP/UDP 스택으로 보조 UART SLIP 경로를 사용한다. `python3 Izixhobo/ukwenza_umyalelo.py --network`로 QEMU NAT를 연결하고 `ftpd start`로 서비스를 시작한다.

Java의 정확한 API·문법·ukwenza_umyalelo 제한과 isiXhosa 사용법은 [자체 JVM과 isiXhosa ilayibhrari](자바실행환경.md)에 정리했다. iklasi_ixabiso iFayili/JAR 배포는 [한국어자바](한국어자바) 소스에서 재현한다. 기존 Linux판 `isiXhosa.Java`와 별도인 `isiXhosa.자체` 패키지다.

**vi·여러 i_window·Swing·한글 Java/Python/C/C++·posix-kor 예제는 [한글 개발 매뉴얼](개발안내.md)에 정리했다.**

GUI i_Terminal ukwenza_umyalelo·단축키·isiniki_myalelo Umyalelo·제한은 [셸과 i_Terminal 사용법](셸과터미널.md)에 정리했다.

## 현재 컴퓨터에서 ukwenza_umyalelo

```sh
cd /home/user/jkoros/platforms/rpi4-native
make test
make run
```

phuma_inkqubo: **Ctrl+A Elandelayo X**. 게스트 C/AOT Izixhobo 빌드에는 `make rpi-prepare`로 준비한 ARM64 SDK 헤더와 libgcc 산술 보조 함수도 필요하다. libc나 Linux 커널을 게스트에 넣는 것은 아니다. umsingathi 도구는 JDK 11 이상, Python 3.6 이상, Clang/Clang++, AArch64 GNU binutils, Make, `libnewlib-dev` 헤더다. MicroPython은 `/usr/include/newlib` 헤더를 사용하며 다른 위치는 `NEWLIB_INCLUDE`로 지정한다. newlib 런타임을 이식·링크한 것은 아니다. 컴파일러 의미 비교에는 GCC/UBSan도 사용한다. 기존 `../rpi4/build/host`의 QEMU 11.0.3이 있으면 이용하며, 그렇지 않으면 PATH의 QEMU를 사용한다. `QEMU_AARCH64=/절대/INDLELA/qemu-system-aarch64`로 지정할 수도 있다. `raspi4b` inkxaso_ixabiso 여부를 확인한 후 실행한다.

명령은 **Enter를 눌러 ukwenza_umyalelo**한다. 기존 한 ikharakhtha_ixabiso 명령도 Enter가 필요하다.

```text
javac Hello.java
java Hello "한글 인수 😀"
python hello.py
python -c 'print(2**100)'
ls
cat python.txt
run cpp
net test
gui
```

| Umyalelo | Intshukumo |
|---|---|
| `help` / `info` | Umyalelo·eyona_yenzekileyo_iingcombolo 구현 imo_ixabiso |
| `ls` / `cat FILE` / `rm FILE` | RAM iFayili ufako_nkcukacha_uludwe·Isiqulatho_ixabiso·삭제 |
| `vi FILE` | umsebenzisi 영역 vi 부분집합, 한글 hlela_ixabiso·Store_ixabiso·검색·되돌리기 |
| `edit FILE` | iFayili 전체를 새로 Igalelo; 단독 `.` 줄로 Store_ixabiso, Ctrl-C로 rhoxisa_isibalo |
| `javac FILE.java` / `java CLASS [ARGS]` | 자체 제한형 Java yakha_umthombo·ukwenza_umyalelo |
| `python FILE.py [ARGS]` / `python -c 'CODE'` | MicroPython yakha_umthombo·ukwenza_umyalelo |
| `load FILE` / `hex FILE` | 16진수 바이너리 Igalelo/출력; 입력은 단독 `.` 줄로 Store_ixabiso |
| `run FILE.elf [ARGS]` / `run cpp` | 업로드한 자체 ABI ELF / 내장 C++ umzekelo |
| `net test` / `tasks` / `selftest` | UDP 루프백 / 협력식 작업 / EL0 khusela_ixabiso 시험 |
| `gui` / `terminal` | ukwenza_umyalelo Iskrini / 한글 GUI i_Terminal; F12로 i_Terminal Vula·Vala |
| `samples` | 삭제한 ixabiso_elisisiseko umzekelo fumana_kwakhona_imo; 기존 파일은 보존 |

예를 들어 `edit 인사.java`를 입력한 Elandelayo Emazantsi 소스를 입력한다.

```java
public class 인사 { public static void main(String[] args) { int ixabiso = 7; System.out.println("한글=" + ixabiso); } }
```

그다음 단독 `.` 줄로 저장하고 `javac 인사.java`, `java 인사`를 실행한다. 편집기는 기존 파일에 커서를 이동하는 방식이 아니라 전체 교체 방식이다. rhoxisa_isibalo·잘못된 16진수·용량 초과는 원본을 보존한다. 줄은 4096바이트, 파일은 16384바이트, ukwenza_umyalelo 인수는 Okona_kuninzi 8개·각각 UTF-8 255바이트다. 일반 Umyalelo 인수는 Okona_kuninzi 32개다. 따옴표·백슬래시·isiniki_myalelo 변수·파이프·리다이렉션 범위는 [isiniki_myalelo Inkcazo](셸과터미널.md)을 참고한다.

GUI 터미널은 다음과 같이 실행하고 Remmina에서 **VNC**, idilesi **127.0.0.1:5902**로 연결한다. 키보드·한글 Unicode Igalelo·명시적 beka_ixabiso·ukwenza_umyalelo 버튼의 마우스 클릭을 QEMU 도구가 UART에 전달한다.

```sh
make desktop
# GUI + 네트워크: python3 Izixhobo/ukwenza_umyalelo.py --desktop --network
# 다른 포트: python3 Izixhobo/ukwenza_umyalelo.py --desktop --port 5903
```

종료는 실행한 umsingathi 터미널에서 Ctrl+C다. 기존 `python3 Izixhobo/ukwenza_umyalelo.py --vnc 127.0.0.1:2`는 Iskrini 보기와 별도 UART 입력을 유지한다. `make run`은 일반 UART 셸이다. eyona_yenzekileyo_iingcombolo Pi4 USB 입력기는 아직 없으며, VNC Nxulumanisa 도구는 QEMU 시험용이다.

GUI의 다섯 버튼은 eyona_yenzekileyo_iingcombolo C++/UDP ELF ukwenza_umyalelo, `Hello.java` yakha_umthombo 후 JVM ukwenza_umyalelo, `hello.py` ukwenza_umyalelo, GUI i_Terminal 열기를 수행한다. 한 번에 한 프로그램이 CPU에서 실행되며 일반 실행에는 약 2초 기한이 있다. vi·Swing은 esebenzisana_nomsebenzi 대기에서 기한을 갱신하고 다른 터미널로 전환할 때 imemori_iingcombolo·CPU 문맥을 보관한다. isiniki_myalelo·편집기에서 입력을 기다리는 시간에는 이 제한이 적용되지 않는다.

## eyona_yenzekileyo_iingcombolo 산출물과 Pi4 SD yakha_umfanekiso

```sh
make image   # ikheneli_ixabiso, SD yakha_umfanekiso, 부팅 ZIP, 사용자용 SDK
make sdk     # SDK만 다시 생성
```

| INDLELA | 용도 |
|---|---|
| `build/kernel8.img` | 자체 ikheneli_ixabiso 기계어, 적재 idilesi 0x80000 |
| `build/kernel.elf`, `kernel.map` | ikheneli_ixabiso isimboli_ixabiso·Ilinki_ubume |
| `build/user/demo.elf` | umsebenzisi imo_ixabiso_a83655ea C++ iFayili/힙/실수/그래픽 umzekelo |
| `build/user/network.elf` | umsebenzisi imo_ixabiso_a83655ea C++ UDP 루프백 umzekelo |
| `build/user/java-tools.elf` | 자체 Java 부분집합 컴파일러/JVM, 전체 JDK/JRE 아님 |
| `dist/jkoros-native-korean.jar` | umsingathi javac용 isiXhosa API iklasi_ixabiso; 같은 클래스가 자체 JVM에도 내장됨 |
| `dist/jkoros-native-korean-sources.zip` | isiXhosa API Java UMTHOMBO |
| `build/user/vi.elf` | 자체 UTF-8 vi Umyalelo 부분집합 Umhleli |
| `build/user/python.elf` | 자체 ABI용 MicroPython 1.24.1, CPython 아님 |
| `build/user/fault.elf` | 의도적 침범/무한 반복을 수행하는 khusela_ixabiso 시험 전용 |
| `build/libposix-kor-arm64.a` | **ikheneli_ixabiso 내부**에서 Java iFayili 구현을 직접 부르는 기존 Nxulumanisa |
| `build/libposix-kor-user.a` | **EL0 umsebenzisi inkqubo_f5044b9b**에서 SVC로 iFayili/루프백을 호출하는 새 Nxulumanisa |
| `dist/jkoros-native-rpi4.img` | 128 MiB MBR/FAT32 SD yakha_umfanekiso |
| `dist/jkoros-native-rpi4-boot.zip` | FAT32 부팅 파티션에 복사할 iFayili iqela_ixabiso |
| `dist/jkoros-native-aarch64-sdk.tar.gz` | 사용자용 헤더·Phumeza 코드·ilayibhrari·링커 iskripthi_ixabiso·umzekelo |
| `dist/manifest.json`, `build/build.json` | SHA256과 eyona_yenzekileyo_iingcombolo inkxaso_ixabiso imo_ixabiso |

이미지는 확인된 공식 Pi 부팅 묶음에서 `start4.elf`, `fixup4.dat`, Pi4 DTB와 disable-bt overlay를 가져온다. Linux kernel/initramfs/rootfs는 넣지 않는다. 펌웨어·MicroPython·i_Terminal ifonti_ixabiso 라이선스와 ifonti_ixabiso 출처 해시도 동봉한다. iFayili 생성 스크립트는 물리 디스크에 기록하지 않는다.

예비 microSD에 yakha_umfanekiso ilog_umqolo 도구로 `.img`를 기록하거나 FAT32 부팅 파티션 최상위에 ZIP 내용을 푼다. yakha_umfanekiso 기록은 선택한 카드의 기존 내용을 지우므로 대상을 확인한다. Pi4 ixabiso_elisisiseko EEPROM SD 부팅을 전제로 한다. UART는 **3.3V TTL, 115200 8N1**, GPIO14/TXD(8번)→어댑터 RX, GPIO15/RXD(10번)→TX, GND(6번) 연결이다. GPIO에 5V 신호를 연결하지 않는다.

**실물 Pi4 부팅은 미검증이다.** QEMU `-kernel`은 SD의 VideoCore 펌웨어를 실행하지 않고 커널을 직접 적재한다. SD iFayili 구성·ikheneli_ixabiso 체크섬 검사와 물리 보드 부팅 검증은 별개다. MMU 사용 전에는 펌웨어의 캐시/MMU가 꺼져 있고 EL1 또는 EL2로 진입하는 통상 부팅 조건을 전제로 한다. 세 보조 코어는 대기시키며 한 코어만 사용한다.

## C++와 isiXhosa API 사용

SDK를 풀고 호스트에서 컴파일한다.

```sh
tar -xzf dist/jkoros-native-aarch64-sdk.tar.gz -C build
cd build/jkoros-native-sdk
python3 compile.py examples/파일예제.cpp -o demo.elf
python3 compile.py examples/통신예제.cpp -o network.elf
```

진입점은 `extern "C" int qala_umsebenzisi_inkqubo(int)`이다. umsebenzisi C++는 FP/SIMD를 사용할 inamba 있다. ikheneli_ixabiso C/Java AOT는 일반 레지스터만 사용하므로 예외 Inkqubo_ixabiso_ufako_nkcukacha 중 umsebenzisi FP 상태를 건드리지 않는다. umsebenzisi ufako_nkcukacha_inqaku_ixabiso 시 FP 상태를 초기화하고 ikheneli_ixabiso 복귀에 필요한 상태를 보존한다.

```cpp
#include "파일규약.h"
extern "C" int qala_umsebenzisi_inkqubo(int) {
    int iFayili = vula_ifayile("인사.txt", funda_bhala | 없으면만들기 | 내용비우기, 0600);
    if (iFayili < 0) return 1;
    const char Isiqulatho_ixabiso[] = "안녕하세요";
    int 결과 = bhala_ifayile_iingcombolo(iFayili, Isiqulatho_ixabiso, sizeof(Isiqulatho_ixabiso) - 1);
    vala_ifayile(iFayili);
    return 결과 == sizeof(Isiqulatho_ixabiso) - 1 ? 0 : 2;
}
```

[iFayili umzekelo](umsebenzisi/파일예제.cpp)와 [Unxibelelwano umzekelo](umsebenzisi/통신예제.cpp)가 eyona_yenzekileyo_iingcombolo 부팅 시험 대상이다. `파일규약.h`의 이름은 커널용/사용자용 모두 같지만 **링크하는 라이브러리가 다르다**. 사용자용은 `svc #0`으로 호출하고 iFayili Inkqubo_ixabiso_ufako_nkcukacha 및 루프백 전달은 Java 커널에서 실행한다. `통신규약.h`의 소켓 함수는 현재 사용자용 라이브러리에 구현돼 있다.

새 프로그램은 ikheneli_ixabiso 재빌드 없이 `load FILE.elf`와 `run FILE.elf`로 실행한다. 호스트에서 Elandelayo 도구를 사용하면 **새 QEMU를 부팅해 업로드한 eyona_yenzekileyo_iingcombolo 바이트를 재확인한 Emva_ixabiso 게스트에서 ukwenza_umyalelo**하고 종료한다. 이 도구의 새 VM에서 만든 RAM 자료는 종료할 때 사라진다.

```sh
cd /home/user/jkoros/platforms/rpi4-native
python3 Izixhobo/ukwenza_ifayile.py build/jkoros-native-sdk/demo.elf
python3 Izixhobo/ukwenza_ifayile.py umzekelo/Hello.java "한글 인수"
python3 Izixhobo/ukwenza_ifayile.py umzekelo/hello.py
```

이 경로는 16KiB 이하의 `.elf`, `.java`, `.class`, `.py`를 지원한다. 큰 내장 Java/MicroPython ELF 자체는 ikheneli_ixabiso 묶음에 포함되어 이 iFayili 한도를 적용받지 않는다. **C++ 컴파일러는 umsingathi SDK의 Clang++**이며 게스트 내부 GCC/Clang 컴파일러는 아직 없다. SDK만으로 일반 Linux 프로그램을 실행할 수는 없다. Linux ELF, 동적 ilayibhrari, PT_TLS, PT_INTERP, PT_DYNAMIC, ukwenza_umyalelo·Bhala 겸용 세그먼트는 로더가 거부한다. 구체적인 호출 indeksa·idilesi ikliphu·오류는 [umsebenzisi ABI](사용자호출규약.md)를 참고한다.

RAM 파일은 재부팅 시 사라진다. `파일저장확정`은 -1과 ENOSYS를 반환한다. 파일의 mode 인수를 저장하지 않으며 imvume_ixabiso·dup/fcntl은 없다. 디렉터리와 untanga_ixabiso/절대 경로는 같은 RAM 저장소에서 처리한다. UDP 전문은 Okona_kuninzi 512바이트, 소켓은 8개, 수신 큐는 소켓당 4개다. 수신할 자료가 없거나 큐가 가득 차면 EAGAIN을 반환한다. umsebenzisi phuma_inkqubo 시 열린 iFayili 서술자와 소켓을 회수한다.

## qinisekisa 결과

`make test-jvm`은 9개 프로그램을 OpenJDK와 eyona_yenzekileyo_iingcombolo 자체 커널에서 실행해 결과를 비교한다. `make test`에도 포함된다. 별도 `Izixhobo/부팅시험.py`는 Java uxande API의 eyona_yenzekileyo_iingcombolo Iskrini 픽셀까지 검사한다. `make test-shell`, `make test-desktop`은 새 셸과 eyona_yenzekileyo_iingcombolo VNC Igalelo·한글 i_Terminal 화면을 검사하며 `make test`에도 포함된다.

`make test-windows`, `make test-swing`, `make test-stream`, `make test-coding`도 제공하며 `make test`에 포함된다.

`make test`는 OpenJDK와 AOT isibalo_ixabiso 결과 비교, 런타임 Impazamo 중단, 미지원 Java 거부와 함께 별도 QEMU VM에서 다음을 검사한다.

- 기존 Java ikheneli_ixabiso 계산·UTF-8·C++ 직접 호출·협력식 작업 및 프레임버퍼.
- 손상/잘못된 ABI/idilesi 초과/겹친 페이지/W+X 등 ELF 거부 사례 22개.
- EL0 C++ 생성자·RAII·실수 isibalo_ixabiso·iFayili·힙 및 잘못된 시스템 호출 isalathisi.
- ikheneli_ixabiso/코드/MMIO Bhala·fikelela_ufako_nkcukacha, NX 스택·NULL ukwenza_umyalelo, guard page, 특권 Umyalelo 차단.
- SVC를 호출하지 않는 무한 반복을 타이머로 종료한 후 정상 inkqubo_f5044b9b 재실행.
- uniko_lomyalelo_omnye_ixabiso ukwenza_umyalelo 시 iFayili/소켓 누수 방지, UDP 왕복·보낸 idilesi·잘린 수신·큐 포화·빈 전문·미지원 Unxibelelwano Impazamo.
- isiniki_myalelo hlela_ixabiso·rhoxisa_isibalo·16진수 업로드/다운로드·umsebenzisi ELF 실행과 잘못된 ELF 거부.
- 게스트 Java → OpenJDK `-Xverify:all`, OpenJDK → 게스트 JVM 교차 ukwenza_umyalelo, 한글 iklasi_ixabiso·변수·ifayile_igama_I_SMS.
- 여러 i_window·vi Store_ixabiso·hlela_ixabiso·되돌림·umsebenzisi imo_ixabiso 중단/재개, Swing 한글 Igalelo·이벤트·X Vala, 연결형 루프백, C/C++ 한글 SDK umzekelo.
- MicroPython Unicode·큰 inani_elipheleleyo·iklasi_ixabiso·GC uniko_lomyalelo_omnye_ixabiso·iFayili import·예외·iFayili·UDP 왕복·ixesha 초과 후 복귀.
- GUI ukukhetha_ixabiso fudusa_ixabiso, C++/UDP/Java/MicroPython 버튼 ukwenza_umyalelo, 콘솔 복귀 및 eyona_yenzekileyo_iingcombolo 프레임버퍼 픽셀/ifonti_ixabiso.
- 디렉터리·변수·imo·iFayili Umyalelo·iskripthi_ixabiso·순차 파이프·리다이렉션·용량 초과 fumana_kwakhona_imo, Python stdin/EOF와 Java/Python stdout.
- Umyalelo ilog_umqolo·긴 한글 Igalelo hlela_ixabiso·완성·i_Terminal 스크롤, 그래픽 inkqubo_f5044b9b phuma_inkqubo 후 i_window 복원, eyona_yenzekileyo_iingcombolo VNC Unicode iqhosha_ixabiso·beka_ixabiso·마우스.

[ikheneli_ixabiso 시험 ilog_umqolo](build/verification/implementation-test.log), [isiniki_myalelo 시험](build/verification/shell/report.json), [VNC 시험](build/verification/desktop/report.json), [umatshini 판독 결과](build/verification/report.json), [직렬 ilog_ixabiso](build/verification/serial.log), [GUI Iskrini](build/verification/gui-python.png)을 확인할 inamba 있다. VNC RFB 3.8 Nxulumanisa 및 640×480 Iskrini 정보도 검사한다. [SDK 재컴파일 결과](build/verification/sdk.json)는 두 예제의 ufako_nkcukacha_inqaku·적재 세그먼트·ABI note가 부팅 시험한 ELF와 일치함을 확인한다. isimboli_ixabiso 등 비적재 메타데이터를 포함한 iFayili 전체의 SHA256까지 같다고 의미하지는 않는다.

## Java와 Python의 정확한 ikliphu

자체 `javac`는 버전 49 `.class`를 생성하며 JVM은 inkxaso_ixabiso 명령으로 구성된 버전 45–52 클래스를 실행한다. imi_ndawonye_ixabiso INKQUBO_ixabiso·재귀·int/boolean/char/String·imo/uniko_lomyalelo_omnye_ixabiso·uluhlu_lweekharektha_ixabiso 결합과 일부 iFayili 스트림을 지원한다. UTF-8 문자열과 문자 리터럴, ASCII 및 현대 한글 음절/조합 자모 식별자를 처리한다. Unicode isalathisi_ixabiso 전체 Itheyibhile·Unicode umthombo_umthi 이스케이프는 구현하지 않았다. 게스트 umthombo_umthi 컴파일러는 일반 into_ixabiso·예외·Thread 구문을 아직 컴파일하지 못한다. umsingathi `javac --release 8`로 만든 inkxaso_ixabiso 부분집합 클래스는 자체 JVM 0.4의 into_ixabiso·예외·Thread·UDP와 isiXhosa API를 사용할 inamba 있다. Swing은 문서화한 자체 API 부분집합을 제공하며 JAR 로더는 제공하지만 전체 AWT/Swing·JDK 표준 라이브러리는 없다. 정확한 범위는 [자체 JVM Inkcazo](자바실행환경.md)이 기준이다. 상세 Ulwimi 범위는 [공유 Java Izixhobo Inkcazo](../../문서/자바개발환경.md)을 참고하되, 그 문서의 x86 isiniki_myalelo/Store_ixabiso/실행시간과 이 ARM64 판의 차이에 유의한다.

MicroPython은 공식 **1.24.1 umthombo_umthi**를 자체 AArch64 EL0/SVC 대상으로 빌드했다. Python 문법의 INKQUBO_ixabiso·iklasi_ixabiso·예외·리스트/isichazi_magama·Unicode·GC·가변 정밀도 정수를 제공한다. 현재 구성은 inani_elipheleleyo 빌드로 `float`, `complex`, `math`가 없으며 CPython 전체 표준 ilayibhrari, pip, subprocess, threading, 일반 socket과 ixabiso_elisisiseko `open()` iFayili 객체는 제공하지 않는다. `python FILE.py` 및 `-c` 실행만 제공하며 REPL은 아직 없다. 각 실행의 into_ixabiso·모듈은 phuma_inkqubo 시 회수되고 RAM 파일만 Elandelayo 실행에 남는다.

`import jkoros`로 Elandelayo 시스템 연결을 쓴다. 모두 SVC를 통해 자체 Java 커널에 접근한다.

| INKQUBO_ixabiso | Intshukumo |
|---|---|
| `stdin(limit)` | 현재 표준 입력에서 Okona_kuninzi limit바이트(0…16384)를 bytes로 읽음; EOF는 빈 bytes, UART iingcombolo 없음은 OSError(11) |
| `read(name)` | untanga_ixabiso/절대 RAM 경로의 iFayili 전체를 bytes로 읽음 |
| `write(name, data)` | str/bytes 버퍼를 RAM 파일에 새로 Store_ixabiso, 쓴 ibhayithi_ixabiso inamba 반환 |
| `remove(name)` | RAM iFayili 삭제 |
| `rect(x, y, w, h, color)` | 선택한 eyona_yenzekileyo_iingcombolo Iskrini Ubukhulu 안의 uxande umzobo_ixabiso; 기존 보드의 RGB32 ixabiso |
| `ticks_ms()` | 부팅 후 밀리초, 32비트 Umjikelo_ixabiso |
| `udp_open(port)` | 127.0.0.1의 UDP 소켓 Vula/묶기; 0은 자동 포트 |
| `udp_send(fd, port, data)` | 루프백 indawo_ekuyiwa_kuyo_ixabiso 포트에 str/bytes 버퍼 gqithisela_ixabiso |
| `udp_recv(fd)` | `(bytes, 보낸포트)` 반환; 비어 있으면 `OSError(11)` |
| `udp_close(fd)` | 소켓 Vala |

```python
import jkoros
first = jkoros.udp_open(9401)
second = jkoros.udp_open(9402)
jkoros.udp_send(first, 9402, b"hello")
print(jkoros.udp_recv(second))  # (b'hello', 9401)
jkoros.udp_close(first)
jkoros.udp_close(second)
```

이식 코드: [python/](파이썬연결/), [umsebenzisi Java Nxulumanisa](umsebenzisi/자바연결.c). 공식 [MicroPython 이식 i_README_eb81d7d9](https://docs.micropython.org/en/latest/develop/porting.html)를 참고했다. umthombo_umthi URL·i_hash_ifayile·라이선스는 [vendor i_README_eb81d7d9](vendor/README.md)에 기록했다.

## 남은 작업

| Elandelayo umgangatho_ixabiso | 완료 기준 |
|---|---|
| 영속 Store_ixabiso·ukwenza_umyalelo iFayili Igalelo | SD/MMC 및 디스크 iFayili 시스템, 시스템/umsebenzisi 볼륨; 현재 ELF iFayili 실행은 RAM에 한정 |
| 일반 프로세스·스레드 | 프로세스별 idilesi 공간, 선점 스케줄러, TLS, ngqamanisa/대기, 신호, mmap/mprotect |
| libc와 C++ 런타임 | 자체 ABI용 libc, malloc/free, 표준 i_I_O·iwotshi·환경·locale, libstdc++/예외 Inkqubo_ixabiso_ufako_nkcukacha qinisekisa |
| CPython | 해당 libc와 OS API 대상으로 이식·교차 빌드하고 iFayili/Unicode/스레드/소켓 시험 |
| OpenJDK/JRE | HotSpot OS ileya_ixabiso, GC/JIT/스레드/신호/동적 연결과 Java 네이티브 ilayibhrari 이식; javac/java eyona_yenzekileyo_iingcombolo ukwenza_umyalelo |
| 외부 네트워크 | 추가한 GENET/PHY·DHCP 드라이버의 eyona_yenzekileyo_iingcombolo 보드 송수신 qinisekisa, DNS·Wi-Fi |
| GUI isongezelelo_ixabiso | USB HID, 게스트 입력기·문자 조판, Swing i_window Ubukhulu 조절·클리핑 isongezelelo_ixabiso, 전체 AWT/Swing 이식 |

이 표는 남은 작업이며 구현 완료 목록이 아니다. QEMU Pi4 모델에는 GENET Ethernet과 PCIe root port가 없어 외부 네트워크 드라이버는 실물 검증도 필요하다. [QEMU isixhobo_ixabiso 지원표](https://www.qemu.org/docs/master/system/arm/raspi.html)

하드웨어 및 ABI 참고: [BCM2711 isixhobo](https://datasheets.raspberrypi.com/bcm2711/bcm2711-peripherals.pdf), [Pi4 GIC idilesi](https://github.com/raspberrypi/linux/blob/rpi-6.12.y/arch/arm/boot/dts/broadcom/bcm2711.dtsi), [mailbox isiganeko_ixabiso](https://github.com/raspberrypi/firmware/wiki/Mailbox-property-interface), [Arm ELF64](https://github.com/ARM-software/abi-aa/blob/main/aaelf64/aaelf64.rst), [Arm FP isilawuli_ixabiso 레지스터 Ingcaciso_ixabiso](https://github.com/ARM-software/arm-trusted-firmware/blob/master/include/arch/aarch64/arch.h).


## isiXhosa C ugcino_lweengcombolo·Python Impazamo·umqulu fakela_ixabiso

C 네트워크 API는 `struct 인터넷통신주소`, enum 상수와 eyona_yenzekileyo_iingcombolo isiXhosa 함수로
구현한다. imakhro_ixabiso 별칭을 사용하지 않으며 이전 pk_* ABI도 유지한다.
Python 예제는 `inkqubo_impazamo`, `Impazamo.indeksa`, `Impazamo.Inkcazo`을 사용한다.

`python3 Izixhobo/ukwenza_umyalelo.py --desktop --network --pip`로 시작하면 게스트에서
`pip install micropython-bisect==3.3.3`을 사용할 inamba 있다. 현재는 umsingathi 중계를
이용하는 제한형 MicroPython umthombo_umthi 설치기이며 CPython pip·자동 의존성 해결·C 확장은
미지원이다. 설치한 `/lib` 자료는 RAM이다. [사용법과 제한](파이썬꾸러미.md).

## Iskrini Ubukhulu ukukhetha_ixabiso

`python3 Izixhobo/ukwenza_umyalelo.py --desktop --network --resolution 1920x1080`으로 Full HD 화면을 사용한다. 기본값은 640×480이며 1280×720도 가능하다. i_Terminal fudusa_ixabiso, Swing 가운데 Ilinki_ubume, Java·C·Python 그리기도 eyona_yenzekileyo_iingcombolo 크기를 따른다. SD 영상은 `make image RESOLUTION=1920x1080`으로 만든다. [Imimiselo·isiXhosa API·qinisekisa i_README_eb81d7d9](화면해상도.md).

## isiXhosa 직접 API와 Iskrini qalela_ngokutsha

`example/java`는 `실행할일`, `동작받이`, `동작알림`, `iqhosha`, `umcimbi_ityhu`,
`작업가닥`, `Phumeza()`을 사용할 inamba 있다. isiXhosa GUI/가닥을 자체 JVM에 직접
연결했으며, 표준 Swing/Thread를 감싸지 않는다. uluhlu_lweekharektha_ixabiso 등 javac의 표준
계약과 전체 umthombo_umthi 검토 범위는 [명명 i_README_eb81d7d9](명명/i_README_eb81d7d9.md), 사용법과 호환성 변경은
[isiXhosa Java API](한국어자바/i_README_eb81d7d9.md)를 본다.

i_Terminal fudusa_ixabiso·Ubukhulu 변경은 바뀐 영역만 합성하고 달라진 화소만 표시한다.
[Iskrini qalela_ngokutsha Inkcazo](자바실행환경.md#i_Terminal-부분-qalela_ngokutsha),
[부분 qalela_ngokutsha 검사](build/verification/redraw/report.json)를 참고한다.
