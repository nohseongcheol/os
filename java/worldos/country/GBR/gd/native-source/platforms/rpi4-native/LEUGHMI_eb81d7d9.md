# Raspberry Pi 4 자체 Java eitean_VALUE — cleachdaiche gnìomhaich_àithne 기반

현재 자체 코드의 COSL 상업 cumha, 제3자 고지 및 LGPL 재연결 자료는 [COSL Sgaoileadh LEUGHMI_eb81d7d9](COSL배포안내.md)를 참고한다. SWITCH_MODE 전 GPL 구성의 판단은 [이전 라이선스 검토](ceadachas_lèirmheas.md)에 기록했다.

한국어 Conaltradh·예외 사용법은 [한국어 Java API](한국어자바/LEUGHMI_eb81d7d9.md), FUNCTION_VALUE·Caochladair·faidhle 이름의 변경과 어원 근거는 [명명 LEUGHMI_eb81d7d9](명명/LEUGHMI_eb81d7d9.md)를 참고한다.

Linux 없이 부팅하는 자체 AArch64 커널이다. Java AOT eitean_VALUE 위에 **loidhne_àithne slige, 게스트 Java 컴파일러·JVM, MicroPython, EL0 C++ gnìomhaich_àithne, faidhle·UDP 루프백 시스템 호출, 여러 한글 GUI tèirmineal·vi deasaiche·Swing 부분집합**을 제공한다. 커널의 faidhle dàta/정책·루프백 tar_chur_VALUE·slige 상태는 Java, sgàilean 합성·pel atharraich_VALUE·tomhaire·클리핑도 Java로 구현하며, CPU/MMU/uidheam_VALUE 경계와 tèirmineal·caractar_VALUE 그리기 연결은 C와 어셈블리다.

**전체 JDK/JRE·CPython·표준 C++ 런타임·Swing 이식은 아직 완료되지 않았다.** 기존 [ARM64 Linux 실행판](../rpi4/README.md)의 OpenJDK/Python 패키지를 이 자체 커널에 탑재했다고 표시하지 않는다.

새로운 게스트 `cc`/`jaot`, JAR 직접 gnìomhaich_àithne, lwIP TCP/UDP와 FTP는 [FTP·C·JAR·AOT 매뉴얼](파일전송과번역.md)을 참고한다. 게스트 SSH·VNC와 Pi4 GENET/PHY·DHCP 드라이버를 추가했다. **SSH·VNC는 QEMU에서 검증하며, 실물 Pi4의 유선 송수신은 아직 미검증이다.** gnìomhaich_àithne·ceangal_e05f319b·facal_faire_VALUE 확인은 [외부 ceangal_e05f319b LEUGHMI_eb81d7d9](외부접속안내.md)에 정리했다.

셸은 EL1 eitean_VALUE, `java` 등 cleachdaiche gnìomhaich_àithne 파일은 EL0에서 실행한다.
`ps`·`top`의 표시와 Crìoch, QEMU 네트워크 gnìomhaich_àithne·ceangal_e05f319b 방법 및 dearbh_dàta 검증은
[gnìomhaich_àithne 계층과 외부 Conaltradh 점검](실행계층과외부통신점검.md)을 참고한다.

ELF는 확장자가 아닌 dearbh_dàta gnìomhaich_àithne 형식으로 검사한다. `./인사`처럼 확장자 없이 실행하며, 제한된 Linux ARM64 stadaigeach_VALUE ELF는 `run --linux faidhle_ainm_SMS`으로 실행한다. [ELF·Linux ABI taic_VALUE 범위와 동일 바이너리 시험](실행파일규약.md).

GUI와 네트워크는 `python3 innealan/gnìomhaich_àithne.py --desktop --network`로 함께 사용한다. Java·C·Python의 한국어 Buill_eisimpleir 13개는 [jkoros/example](../../example/README.md)에 있으며, **게스트 부팅 시 `/example/java`, `/example/c`, `/example/python`에 자동으로 준비된다.** `example java|c|python`으로 지운 예제를 복원할 수 있다. Remmina에서 **F9/Shift+Space/한·영 Iuchair_VALUE**로 `[EN]`↔`[KO]` 두벌식을 전환한다(`help ko`). `make test-examples`는 같은 GUI VM에서 FTP·dearbh_dàta TCP/UDP·faidhle baidht_VALUE·그래픽 픽셀을 검증한다.

게스트에서 `cd /example/java` 후 `java 창예제`로 한국어 Swing 예제를 실행한다. tèirmineal 모서리에 마우스를 대고 **ceàrr 버튼으로 끌면 크기가 바뀐다**. `terminal size`는 현재 colbh_VALUE·ROW_VALUE 수를 보여 준다.

## 현재 taic_VALUE cliop

| 기능 | 구현·시험한 cliop | 아직 미지원 |
|---|---|---|
| 부팅 | Pi4 AArch64 EL1, UART, SD용 tog_IMAGE, QEMU raspi4b 부팅 | dearbh_dàta Pi4 보드에서의 펌웨어 부팅 시험 |
| Java eitean_VALUE | stadaigeach_VALUE Java 부분집합 → freestanding C → AArch64 AOT | 전체 Java nì_VALUE/예외/GC/JVM/표준 leabhar_lann |
| Java adhartas innealan | 게스트 자체 `javac`/`java`, JVM 0.4/JAR: 다중 clas_VALUE·nì_VALUE·상속·예외·GC·일부 컬렉션·Thread·IPv4 Socket/UDP·Swing 일부 API, 한국어 leabhar_lann. 게스트 컴파일러는 stadaigeach_VALUE Java 부분집합 | 전체 JDK/JRE·HotSpot·Java SE·임의의 모든 JAR·AWT/Swing 전체 |
| Python | dearbh_dàta MicroPython 1.24.1 EL0 이식, tùs_craobh tog_tùs/gnìomhaich_àithne, clas_VALUE·예외·GC·큰 àireamh_shlàn·Unicode·faidhle·UDP/sgàilean CONNECT | CPython, pip, C leudachan_VALUE, 부동소수점, 일반 OS/스레드/Socaid mòideal_VALUE, eadar_ghnìomhach REPL |
| slige | UTF-8 deasaich_VALUE·LOG_ràgh·완성, 디렉터리·faidhle àithne, Caochladair·cumha·sgriobt_VALUE, 16 KiB 순차 파이프·리다이렉션, ELF gnìomhaich_àithne | 전체 POSIX sh/Bash, 작업 smachd_VALUE·동시 프로세스·PTY |
| C/AOT tog_tùs | 게스트 TinyCC 및 stadaigeach_VALUE Java 부분집합 `jaot` → 자체 ARM64 ELF | 전체 libc·모든 Java clas_VALUE AOT |
| C++ | 독립 ELF64를 EL0에서 gnìomhaich_àithne; stadaigeach_VALUE 생성자, RAII 소멸자, FP/SIMD, 한국어 faidhle/루프백 호출 | libc/libstdc++, STL, C++ 예외·RTTI·동적 CONNECT |
| cleachdaiche dìon_VALUE | 4 KiB 페이지, CODE_VALUE RX/dàta RW·NX, eitean_VALUE·MMIO 차단, guard page, 잘못된 tomhaire 검사 | 다중 cleachdaiche cead_VALUE, 일반 프로세스/스레드 스케줄러 |
| gnìomhaich_àithne TIME_VALUE Crìoch | GIC-400 타이머로 무한 ath_thriall_VALUE fàg_ap; eadar_ghnìomhach Innteart 대기는 기한 ath_nuadhaich, 터미널별 EL0 ap_f5044b9b 중단·재개 | 일반적인 선점형 다중작업. 긴 eitean_VALUE 호출 도중에는 종료가 지연될 수 있음 |
| faidhle | Java RAM faidhle 64개 × 16384바이트, 루트를 포함한 디렉터리 16개, seise_VALUE/절대 Slighe 63바이트, 서술자 16개 | cead_VALUE, 디스크/SD 영속 Store_VALUE |
| 네트워크 | lwIP IPv4 TCP/UDP/ARP/ICMP, SLIP, GENET/PHY·DHCP 구현, 게스트 FTP·SSH·VNC | GENET 실물 dearbh_5fb2b747, Wi-Fi, DNS, 일반 TLS Socaid, RDP |
| GUI | Meud_as_motha 네 tèirmineal uinneag, taghadh_VALUE·gluais_VALUE·X dùin, 한글 cruth_clò_VALUE, Swing 부분집합; 게스트 VNC sgàilean·Innteart·두벌식 | 실물 USB Innteart, 전체 AWT/Swing·Java2D·uinneag 관리 정책 |
| 작업 snàithlean_VALUE | eitean_VALUE 작업 2개와 주 작업; JVM 내부 snàithlean_VALUE Meud_as_motha 4개, start/join/yield·synchronized | pthread, SMP, Java Thread 전체 API |
| 다국어 | UTF-16 리터럴→UTF-8 UART, 한글·일본어·아랍어·이모지, UTF-8 faidhle_ainm_SMS/전문 | GUI의 일반 다국어 조판 |

gnìomhaich_àithne 버튼 화면은 5×7 영문 글꼴을 쓰며, tèirmineal 창은 Noto CJK/DejaVu에서 생성한 한글·Unicode 비트맵 글꼴을 쓴다. UART와 dearbh_dàta 프레임버퍼의 한글 표시를 시험한다. 루프백은 동일 eitean_VALUE 내부의 전문 전달이며 IP 패킷을 Ethernet으로 내보내는 드라이버가 아니다. 바깥 IPv4는 lwIP TCP/UDP 스택으로 보조 UART SLIP 경로를 사용한다. `python3 innealan/gnìomhaich_àithne.py --network`로 QEMU NAT를 연결하고 `ftpd start`로 서비스를 시작한다.

Java의 정확한 API·문법·gnìomhaich_àithne 제한과 한국어 사용법은 [자체 JVM과 한국어 leabhar_lann](자바실행환경.md)에 정리했다. clas_VALUE faidhle/JAR 배포는 [한국어자바](한국어자바) 소스에서 재현한다. 기존 Linux판 `한국어.Java`와 별도인 `한국어.자체` 패키지다.

**vi·여러 uinneag·Swing·한글 Java/Python/C/C++·posix-kor 예제는 [한글 adhartas 매뉴얼](개발안내.md)에 정리했다.**

GUI tèirmineal gnìomhaich_àithne·단축키·slige àithne·제한은 [셸과 tèirmineal 사용법](slige_AND_tèirmineal.md)에 정리했다.

## 현재 컴퓨터에서 gnìomhaich_àithne

```sh
cd /home/user/jkoros/platforms/rpi4-native
make test
make run
```

fàg_ap: **Ctrl+A air_adhart_nì X**. 게스트 C/AOT innealan 빌드에는 `make rpi-prepare`로 준비한 ARM64 SDK 헤더와 libgcc 산술 보조 함수도 필요하다. libc나 Linux 커널을 게스트에 넣는 것은 아니다. òstair 도구는 JDK 11 이상, Python 3.6 이상, Clang/Clang++, AArch64 GNU binutils, Make, `libnewlib-dev` 헤더다. MicroPython은 `/usr/include/newlib` 헤더를 사용하며 다른 위치는 `NEWLIB_INCLUDE`로 지정한다. newlib 런타임을 이식·링크한 것은 아니다. 컴파일러 의미 비교에는 GCC/UBSan도 사용한다. 기존 `../rpi4/build/host`의 QEMU 11.0.3이 있으면 이용하며, 그렇지 않으면 PATH의 QEMU를 사용한다. `QEMU_AARCH64=/절대/Slighe/qemu-system-aarch64`로 지정할 수도 있다. `raspi4b` taic_VALUE 여부를 확인한 후 실행한다.

명령은 **Enter를 눌러 gnìomhaich_àithne**한다. 기존 한 caractar_VALUE 명령도 Enter가 필요하다.

```text
javac Hello.java
java Hello "한글 Argamaidean 😀"
python hello.py
python -c 'print(2**100)'
ls
cat python.txt
run cpp
net test
gui
```

| àithne | Gnìomh |
|---|---|
| `help` / `info` | àithne·dearbh_dàta 구현 cor_VALUE |
| `ls` / `cat FILE` / `rm FILE` | RAM faidhle cur_a_steach_Liosta·susbaint_VALUE·삭제 |
| `vi FILE` | cleachdaiche 영역 vi 부분집합, 한글 deasaich_VALUE·Store_VALUE·검색·되돌리기 |
| `edit FILE` | faidhle 전체를 새로 Innteart; 단독 `.` 줄로 Store_VALUE, Ctrl-C로 dì_thagh_obrachadh |
| `javac FILE.java` / `java CLASS [ARGS]` | 자체 제한형 Java tog_tùs·gnìomhaich_àithne |
| `python FILE.py [ARGS]` / `python -c 'CODE'` | MicroPython tog_tùs·gnìomhaich_àithne |
| `load FILE` / `hex FILE` | 16진수 바이너리 Innteart/às_chur; 입력은 단독 `.` 줄로 Store_VALUE |
| `run FILE.elf [ARGS]` / `run cpp` | 업로드한 자체 ABI ELF / 내장 C++ Buill_eisimpleir |
| `net test` / `tasks` / `selftest` | UDP 루프백 / 협력식 작업 / EL0 dìon_VALUE 시험 |
| `gui` / `terminal` | gnìomhaich_àithne sgàilean / 한글 GUI tèirmineal; F12로 tèirmineal fosgail·dùin |
| `samples` | 삭제한 luach_bunaiteach Buill_eisimpleir aisig_cor; 기존 파일은 보존 |

예를 들어 `edit 인사.java`를 입력한 air_adhart_nì Bonn 소스를 입력한다.

```java
public class 인사 { public static void main(String[] args) { int VALUE = 7; System.out.println("한글=" + VALUE); } }
```

그다음 단독 `.` 줄로 저장하고 `javac 인사.java`, `java 인사`를 실행한다. 편집기는 기존 파일에 커서를 이동하는 방식이 아니라 전체 교체 방식이다. dì_thagh_obrachadh·잘못된 16진수·용량 초과는 원본을 보존한다. 줄은 4096바이트, 파일은 16384바이트, gnìomhaich_àithne 인수는 Meud_as_motha 8개·각각 UTF-8 255바이트다. 일반 àithne 인수는 Meud_as_motha 32개다. comharran_labhairt·백슬래시·slige Caochladair·파이프·리다이렉션 범위는 [slige Tuairisgeul](slige_AND_tèirmineal.md)을 참고한다.

GUI 터미널은 다음과 같이 실행하고 Remmina에서 **VNC**, ADDRESS **127.0.0.1:5902**로 연결한다. 키보드·한글 Unicode Innteart·명시적 cuir_ann_VALUE·gnìomhaich_àithne 버튼의 마우스 클릭을 QEMU 도구가 UART에 전달한다.

```sh
make desktop
# GUI + 네트워크: python3 innealan/gnìomhaich_àithne.py --desktop --network
# 다른 포트: python3 innealan/gnìomhaich_àithne.py --desktop --port 5903
```

종료는 실행한 òstair 터미널에서 Ctrl+C다. 기존 `python3 innealan/gnìomhaich_àithne.py --vnc 127.0.0.1:2`는 sgàilean 보기와 별도 UART 입력을 유지한다. `make run`은 일반 UART 셸이다. dearbh_dàta Pi4 USB 입력기는 아직 없으며, VNC CONNECT 도구는 QEMU 시험용이다.

GUI의 다섯 버튼은 dearbh_dàta C++/UDP ELF gnìomhaich_àithne, `Hello.java` tog_tùs 후 JVM gnìomhaich_àithne, `hello.py` gnìomhaich_àithne, GUI tèirmineal 열기를 수행한다. 한 번에 한 프로그램이 CPU에서 실행되며 일반 실행에는 약 2초 기한이 있다. vi·Swing은 eadar_ghnìomhach 대기에서 기한을 갱신하고 다른 터미널로 전환할 때 cuimhne_dàta·CPU 문맥을 보관한다. slige·편집기에서 입력을 기다리는 시간에는 이 제한이 적용되지 않는다.

## dearbh_dàta 산출물과 Pi4 SD tog_IMAGE

```sh
make image   # eitean_VALUE, SD tog_IMAGE, 부팅 ZIP, 사용자용 SDK
make sdk     # SDK만 다시 gin
```

| Slighe | 용도 |
|---|---|
| `build/kernel8.img` | 자체 eitean_VALUE 기계어, 적재 ADDRESS 0x80000 |
| `build/kernel.elf`, `kernel.map` | eitean_VALUE samhla_VALUE·ceangal_co_dhealbhachd |
| `build/user/demo.elf` | cleachdaiche MODE_VALUE C++ faidhle/힙/실수/그래픽 Buill_eisimpleir |
| `build/user/network.elf` | cleachdaiche MODE_VALUE C++ UDP 루프백 Buill_eisimpleir |
| `build/user/java-tools.elf` | 자체 Java 부분집합 컴파일러/JVM, 전체 JDK/JRE 아님 |
| `dist/jkoros-native-korean.jar` | òstair javac용 한국어 API clas_VALUE; 같은 클래스가 자체 JVM에도 내장됨 |
| `dist/jkoros-native-korean-sources.zip` | 한국어 API Java tùs |
| `build/user/vi.elf` | 자체 UTF-8 vi àithne 부분집합 deasaiche |
| `build/user/python.elf` | 자체 ABI용 MicroPython 1.24.1, CPython 아님 |
| `build/user/fault.elf` | 의도적 침범/무한 반복을 수행하는 dìon_VALUE 시험 전용 |
| `build/libposix-kor-arm64.a` | **eitean_VALUE 내부**에서 Java faidhle 구현을 직접 부르는 기존 CONNECT |
| `build/libposix-kor-user.a` | **EL0 cleachdaiche ap_f5044b9b**에서 SVC로 faidhle/루프백을 호출하는 새 CONNECT |
| `dist/jkoros-native-rpi4.img` | 128 MiB MBR/FAT32 SD tog_IMAGE |
| `dist/jkoros-native-rpi4-boot.zip` | FAT32 부팅 파티션에 복사할 faidhle buidheann_VALUE |
| `dist/jkoros-native-aarch64-sdk.tar.gz` | 사용자용 헤더·ruith CODE_VALUE·leabhar_lann·링커 sgriobt_VALUE·Buill_eisimpleir |
| `dist/manifest.json`, `build/build.json` | SHA256과 dearbh_dàta taic_VALUE cor_VALUE |

이미지는 확인된 공식 Pi 부팅 묶음에서 `start4.elf`, `fixup4.dat`, Pi4 DTB와 disable-bt overlay를 가져온다. Linux kernel/initramfs/rootfs는 넣지 않는다. 펌웨어·MicroPython·tèirmineal cruth_clò_VALUE 라이선스와 cruth_clò_VALUE 출처 해시도 동봉한다. faidhle gin 스크립트는 물리 디스크에 기록하지 않는다.

예비 microSD에 tog_IMAGE LOG_ràgh 도구로 `.img`를 기록하거나 FAT32 부팅 파티션 최상위에 ZIP 내용을 푼다. tog_IMAGE 기록은 선택한 카드의 기존 내용을 지우므로 대상을 확인한다. Pi4 luach_bunaiteach EEPROM SD 부팅을 전제로 한다. UART는 **3.3V TTL, 115200 8N1**, GPIO14/TXD(8번)→어댑터 RX, GPIO15/RXD(10번)→TX, GND(6번) 연결이다. GPIO에 5V 신호를 연결하지 않는다.

**실물 Pi4 부팅은 미검증이다.** QEMU `-kernel`은 SD의 VideoCore 펌웨어를 실행하지 않고 커널을 직접 적재한다. SD faidhle 구성·eitean_VALUE 체크섬 검사와 물리 bòrd 부팅 검증은 별개다. MMU 사용 전에는 펌웨어의 캐시/MMU가 꺼져 있고 EL1 또는 EL2로 진입하는 통상 부팅 조건을 전제로 한다. 세 보조 코어는 대기시키며 한 코어만 사용한다.

## C++와 한국어 API 사용

SDK를 풀고 호스트에서 컴파일한다.

```sh
tar -xzf dist/jkoros-native-aarch64-sdk.tar.gz -C build
cd build/jkoros-native-sdk
python3 compile.py examples/파일예제.cpp -o demo.elf
python3 compile.py examples/통신예제.cpp -o network.elf
```

진입점은 `extern "C" int Start_cleachdaiche_ap(int)`이다. cleachdaiche C++는 FP/SIMD를 사용할 수 있다. eitean_VALUE C/Java AOT는 일반 레지스터만 사용하므로 예외 Pròiseas_VALUE_cur_a_steach 중 cleachdaiche FP 상태를 건드리지 않는다. cleachdaiche cur_a_steach_puing_VALUE 시 FP 상태를 초기화하고 eitean_VALUE 복귀에 필요한 상태를 보존한다.

```cpp
#include "파일규약.h"
extern "C" int Start_cleachdaiche_ap(int) {
    int faidhle = fosgail_faidhle("인사.txt", so_leughte_so_sgrìobhte | 없으면만들기 | 내용비우기, 0600);
    if (faidhle < 0) return 1;
    const char susbaint_VALUE[] = "안녕하세요";
    int tomhas = sgrìobh_faidhle_dàta(faidhle, susbaint_VALUE, sizeof(susbaint_VALUE) - 1);
    dùin_faidhle(faidhle);
    return tomhas == sizeof(susbaint_VALUE) - 1 ? 0 : 2;
}
```

[faidhle Buill_eisimpleir](cleachdaiche/파일예제.cpp)와 [Conaltradh Buill_eisimpleir](cleachdaiche/통신예제.cpp)가 dearbh_dàta 부팅 시험 대상이다. `파일규약.h`의 이름은 커널용/사용자용 모두 같지만 **링크하는 라이브러리가 다르다**. 사용자용은 `svc #0`으로 호출하고 faidhle Pròiseas_VALUE_cur_a_steach 및 루프백 전달은 Java 커널에서 실행한다. `통신규약.h`의 Socaid 함수는 현재 사용자용 라이브러리에 구현돼 있다.

새 프로그램은 eitean_VALUE 재빌드 없이 `load FILE.elf`와 `run FILE.elf`로 실행한다. 호스트에서 air_adhart_nì 도구를 사용하면 **새 QEMU를 부팅해 업로드한 dearbh_dàta 바이트를 재확인한 Air_ais_VALUE 게스트에서 gnìomhaich_àithne**하고 종료한다. 이 도구의 새 VM에서 만든 RAM 자료는 종료할 때 사라진다.

```sh
cd /home/user/jkoros/platforms/rpi4-native
python3 innealan/gnìomhaich_faidhle.py build/jkoros-native-sdk/demo.elf
python3 innealan/gnìomhaich_faidhle.py Buill_eisimpleir/Hello.java "한글 Argamaidean"
python3 innealan/gnìomhaich_faidhle.py Buill_eisimpleir/hello.py
```

이 경로는 16KiB 이하의 `.elf`, `.java`, `.class`, `.py`를 지원한다. 큰 내장 Java/MicroPython ELF 자체는 eitean_VALUE 묶음에 포함되어 이 faidhle 한도를 적용받지 않는다. **C++ 컴파일러는 òstair SDK의 Clang++**이며 게스트 내부 GCC/Clang 컴파일러는 아직 없다. SDK만으로 일반 Linux 프로그램을 실행할 수는 없다. Linux ELF, 동적 leabhar_lann, PT_TLS, PT_INTERP, PT_DYNAMIC, gnìomhaich_àithne·sgrìobh 겸용 세그먼트는 로더가 거부한다. 구체적인 호출 INDEX·ADDRESS cliop·오류는 [cleachdaiche ABI](사용자호출규약.md)를 참고한다.

RAM 파일은 재부팅 시 사라진다. `파일저장확정`은 -1과 ENOSYS를 반환한다. 파일의 mode 인수를 저장하지 않으며 cead_VALUE·dup/fcntl은 없다. 디렉터리와 seise_VALUE/절대 경로는 같은 RAM 저장소에서 처리한다. UDP 전문은 Meud_as_motha 512바이트, 소켓은 8개, 수신 큐는 소켓당 4개다. 수신할 자료가 없거나 큐가 가득 차면 EAGAIN을 반환한다. cleachdaiche fàg_ap 시 열린 faidhle 서술자와 소켓을 회수한다.

## dearbh_5fb2b747 tomhas

`make test-jvm`은 9개 프로그램을 OpenJDK와 dearbh_dàta 자체 커널에서 실행해 결과를 비교한다. `make test`에도 포함된다. 별도 `innealan/부팅시험.py`는 Java dronn_uileannag API의 dearbh_dàta sgàilean 픽셀까지 검사한다. `make test-shell`, `make test-desktop`은 새 셸과 dearbh_dàta VNC Innteart·한글 tèirmineal 화면을 검사하며 `make test`에도 포함된다.

`make test-windows`, `make test-swing`, `make test-stream`, `make test-coding`도 제공하며 `make test`에 포함된다.

`make test`는 OpenJDK와 AOT obrachadh_VALUE tomhas 비교, 런타임 Mearachd 중단, 미지원 Java 거부와 함께 별도 QEMU VM에서 다음을 검사한다.

- 기존 Java eitean_VALUE 계산·UTF-8·C++ 직접 호출·협력식 작업 및 프레임버퍼.
- 손상/잘못된 ABI/ADDRESS 초과/겹친 페이지/W+X 등 ELF Diùlt 사례 22개.
- EL0 C++ 생성자·RAII·실수 obrachadh_VALUE·faidhle·힙 및 잘못된 시스템 호출 tomhaire.
- eitean_VALUE/CODE_VALUE/MMIO sgrìobh·inntrigeadh_cur_a_steach, NX 스택·NULL gnìomhaich_àithne, guard page, 특권 àithne 차단.
- SVC를 호출하지 않는 무한 반복을 타이머로 종료한 후 정상 ap_f5044b9b 재실행.
- ath_thriall_VALUE gnìomhaich_àithne 시 faidhle/Socaid 누수 방지, UDP 왕복·보낸 ADDRESS·잘린 수신·큐 포화·빈 전문·미지원 Conaltradh Mearachd.
- slige deasaich_VALUE·dì_thagh_obrachadh·16진수 업로드/다운로드·cleachdaiche ELF 실행과 잘못된 ELF Diùlt.
- 게스트 Java → OpenJDK `-Xverify:all`, OpenJDK → 게스트 JVM 교차 gnìomhaich_àithne, 한글 clas_VALUE·Caochladair·faidhle_ainm_SMS.
- 여러 uinneag·vi Store_VALUE·deasaich_VALUE·return_drochaid·cleachdaiche cor_VALUE 중단/재개, Swing 한글 Innteart·이벤트·X dùin, 연결형 루프백, C/C++ 한글 SDK Buill_eisimpleir.
- MicroPython Unicode·큰 àireamh_shlàn·clas_VALUE·GC ath_thriall_VALUE·faidhle import·예외·faidhle·UDP 왕복·TIME_VALUE 초과 후 복귀.
- GUI taghadh_VALUE gluais_VALUE, C++/UDP/Java/MicroPython 버튼 gnìomhaich_àithne, 콘솔 복귀 및 dearbh_dàta 프레임버퍼 픽셀/cruth_clò_VALUE.
- 디렉터리·Caochladair·cumha·faidhle àithne·sgriobt_VALUE·순차 파이프·리다이렉션·용량 초과 aisig_cor, Python stdin/EOF와 Java/Python stdout.
- àithne LOG_ràgh·긴 한글 Innteart deasaich_VALUE·완성·tèirmineal 스크롤, 그래픽 ap_f5044b9b fàg_ap 후 uinneag 복원, dearbh_dàta VNC Unicode Iuchair_VALUE·cuir_ann_VALUE·마우스.

[eitean_VALUE 시험 LOG_ràgh](build/verification/implementation-test.log), [slige 시험](build/verification/shell/report.json), [VNC 시험](build/verification/desktop/report.json), [inneal 판독 tomhas](build/verification/report.json), [직렬 LOG_VALUE](build/verification/serial.log), [GUI sgàilean](build/verification/gui-python.png)을 확인할 수 있다. VNC RFB 3.8 CONNECT 및 640×480 sgàilean 정보도 검사한다. [SDK 재컴파일 tomhas](build/verification/sdk.json)는 두 예제의 cur_a_steach_puing·적재 세그먼트·ABI note가 부팅 시험한 ELF와 일치함을 확인한다. samhla_VALUE 등 비적재 메타데이터를 포함한 faidhle 전체의 SHA256까지 같다고 의미하지는 않는다.

## Java와 Python의 정확한 cliop

자체 `javac`는 버전 49 `.class`를 생성하며 JVM은 taic_VALUE 명령으로 구성된 버전 45–52 클래스를 실행한다. stadaigeach_VALUE FUNCTION_VALUE·재귀·int/boolean/char/String·cumha/ath_thriall_VALUE·sreang_VALUE 결합과 일부 faidhle 스트림을 지원한다. UTF-8 문자열과 문자 리터럴, ASCII 및 현대 한글 음절/조합 자모 식별자를 처리한다. Unicode aithnichear_VALUE 전체 LOOKUP_clàr·Unicode tùs_craobh 이스케이프는 구현하지 않았다. 게스트 tùs_craobh 컴파일러는 일반 nì_VALUE·예외·Thread 구문을 아직 컴파일하지 못한다. òstair `javac --release 8`로 만든 taic_VALUE 부분집합 클래스는 자체 JVM 0.4의 nì_VALUE·예외·Thread·UDP와 한국어 API를 사용할 수 있다. Swing은 문서화한 자체 API 부분집합을 제공하며 JAR 로더는 제공하지만 전체 AWT/Swing·JDK 표준 라이브러리는 없다. 정확한 범위는 [자체 JVM Tuairisgeul](자바실행환경.md)이 기준이다. 상세 cànan 범위는 [공유 Java innealan Tuairisgeul](../../문서/자바개발환경.md)을 참고하되, 그 문서의 x86 slige/Store_VALUE/실행시간과 이 ARM64 판의 차이에 유의한다.

MicroPython은 공식 **1.24.1 tùs_craobh**를 자체 AArch64 EL0/SVC 대상으로 빌드했다. Python 문법의 FUNCTION_VALUE·clas_VALUE·예외·리스트/faclair·Unicode·GC·가변 정밀도 정수를 제공한다. 현재 구성은 àireamh_shlàn 빌드로 `float`, `complex`, `math`가 없으며 CPython 전체 표준 leabhar_lann, pip, subprocess, threading, 일반 socket과 luach_bunaiteach `open()` faidhle 객체는 제공하지 않는다. `python FILE.py` 및 `-c` 실행만 제공하며 REPL은 아직 없다. 각 실행의 nì_VALUE·모듈은 fàg_ap 시 회수되고 RAM 파일만 air_adhart_nì 실행에 남는다.

`import jkoros`로 air_adhart_nì 시스템 연결을 쓴다. 모두 SVC를 통해 자체 Java 커널에 접근한다.

| FUNCTION_VALUE | Gnìomh |
|---|---|
| `stdin(limit)` | 현재 표준 입력에서 Meud_as_motha limit바이트(0…16384)를 bytes로 읽음; EOF는 빈 bytes, UART dàta 없음은 OSError(11) |
| `read(name)` | seise_VALUE/절대 RAM 경로의 faidhle 전체를 bytes로 읽음 |
| `write(name, data)` | str/bytes 버퍼를 RAM 파일에 새로 Store_VALUE, 쓴 baidht_VALUE 수 return_tomhas |
| `remove(name)` | RAM faidhle 삭제 |
| `rect(x, y, w, h, color)` | 선택한 dearbh_dàta sgàilean atharraich_am_meud 안의 dronn_uileannag tarraing_VALUE; 기존 보드의 RGB32 VALUE |
| `ticks_ms()` | 부팅 후 mhili_diog, 32비트 cuairt_VALUE |
| `udp_open(port)` | 127.0.0.1의 UDP Socaid fosgail/묶기; 0은 자동 포트 |
| `udp_send(fd, port, data)` | 루프백 ceann_uidhe_VALUE 포트에 str/bytes 버퍼 tar_chur_VALUE |
| `udp_recv(fd)` | `(bytes, 보낸포트)` return_tomhas; 비어 있으면 `OSError(11)` |
| `udp_close(fd)` | Socaid dùin |

```python
import jkoros
first = jkoros.udp_open(9401)
second = jkoros.udp_open(9402)
jkoros.udp_send(first, 9402, b"hello")
print(jkoros.udp_recv(second))  # (b'hello', 9401)
jkoros.udp_close(first)
jkoros.udp_close(second)
```

이식 CODE_VALUE: [python/](PYTHON_drochaid/), [cleachdaiche Java CONNECT](cleachdaiche/자바연결.c). 공식 [MicroPython 이식 LEUGHMI_eb81d7d9](https://docs.micropython.org/en/latest/develop/porting.html)를 참고했다. tùs_craobh URL·hais_faidhle·라이선스는 [vendor LEUGHMI_eb81d7d9](vendor/README.md)에 기록했다.

## 남은 작업

| air_adhart_nì stèidse_VALUE | 완료 tilg_freumh |
|---|---|
| 영속 Store_VALUE·gnìomhaich_àithne faidhle Innteart | SD/MMC 및 디스크 faidhle 시스템, 시스템/cleachdaiche 볼륨; 현재 ELF faidhle 실행은 RAM에 한정 |
| 일반 프로세스·스레드 | 프로세스별 ADDRESS 공간, 선점 스케줄러, TLS, sioncronaich/fuirich_VALUE, 신호, mmap/mprotect |
| libc와 C++ 런타임 | 자체 ABI용 libc, malloc/free, 표준 I_O·cleoc·àrainneachd·locale, libstdc++/예외 Pròiseas_VALUE_cur_a_steach dearbh_5fb2b747 |
| CPython | 해당 libc와 OS API 대상으로 이식·교차 빌드하고 faidhle/Unicode/스레드/Socaid 시험 |
| OpenJDK/JRE | HotSpot OS breath_VALUE, GC/JIT/스레드/신호/동적 연결과 Java 네이티브 leabhar_lann 이식; javac/java dearbh_dàta gnìomhaich_àithne |
| 외부 네트워크 | 추가한 GENET/PHY·DHCP 드라이버의 dearbh_dàta bòrd 송수신 dearbh_5fb2b747, DNS·Wi-Fi |
| GUI leudachan_VALUE | USB HID, 게스트 입력기·문자 조판, Swing uinneag atharraich_am_meud 조절·클리핑 leudachan_VALUE, 전체 AWT/Swing 이식 |

이 표는 남은 작업이며 구현 완료 목록이 아니다. QEMU Pi4 모델에는 GENET Ethernet과 PCIe root port가 없어 외부 네트워크 드라이버는 실물 검증도 필요하다. [QEMU uidheam_VALUE 지원표](https://www.qemu.org/docs/master/system/arm/raspi.html)

bathar_cruaidh 및 ABI 참고: [BCM2711 co_inneal](https://datasheets.raspberrypi.com/bcm2711/bcm2711-peripherals.pdf), [Pi4 GIC ADDRESS](https://github.com/raspberrypi/linux/blob/rpi-6.12.y/arch/arm/boot/dts/broadcom/bcm2711.dtsi), [mailbox cùis_VALUE](https://github.com/raspberrypi/firmware/wiki/Mailbox-property-interface), [Arm ELF64](https://github.com/ARM-software/abi-aa/blob/main/aaelf64/aaelf64.rst), [Arm FP smachd_VALUE 레지스터 deifinisean_VALUE](https://github.com/ARM-software/arm-trusted-firmware/blob/master/include/arch/aarch64/arch.h).


## 한국어 C seòrsa_an_dàta·Python Mearachd·trusgan stàlaich_VALUE

C 네트워크 API는 `struct 인터넷통신주소`, enum 상수와 dearbh_dàta 한국어 함수로
구현한다. macro_VALUE 별칭을 사용하지 않으며 이전 pk_* ABI도 유지한다.
Python 예제는 `siostam_mearachd`, `Mearachd.INDEX`, `Mearachd.Tuairisgeul`을 사용한다.

`python3 innealan/gnìomhaich_àithne.py --desktop --network --pip`로 시작하면 게스트에서
`pip install micropython-bisect==3.3.3`을 사용할 수 있다. 현재는 òstair 중계를
이용하는 제한형 MicroPython tùs_craobh 설치기이며 CPython pip·자동 의존성 해결·C 확장은
미지원이다. 설치한 `/lib` 자료는 RAM이다. [사용법과 Crìoch](PYTHON_trusgan.md).

## sgàilean atharraich_am_meud taghadh_VALUE

`python3 innealan/gnìomhaich_àithne.py --desktop --network --resolution 1920x1080`으로 Full HD 화면을 사용한다. 기본값은 640×480이며 1280×720도 가능하다. tèirmineal gluais_VALUE, Swing meadhan ceangal_co_dhealbhachd, Java·C·Python 그리기도 dearbh_dàta 크기를 따른다. SD 영상은 `make image RESOLUTION=1920x1080`으로 만든다. [roghainnean·한국어 API·dearbh_5fb2b747 LEUGHMI_eb81d7d9](화면해상도.md).

## 한국어 직접 API와 sgàilean ath_nuadhaich

`example/java`는 `실행할일`, `동작받이`, `동작알림`, `putan`, `tachartas_ciutha`,
`작업가닥`, `ruith()`을 사용할 수 있다. 한국어 GUI/가닥을 자체 JVM에 직접
연결했으며, 표준 Swing/Thread를 감싸지 않는다. sreang_VALUE 등 javac의 표준
계약과 전체 tùs_craobh 검토 범위는 [명명 LEUGHMI_eb81d7d9](명명/LEUGHMI_eb81d7d9.md), 사용법과 호환성 변경은
[한국어 Java API](한국어자바/LEUGHMI_eb81d7d9.md)를 본다.

tèirmineal gluais_VALUE·atharraich_am_meud 변경은 바뀐 영역만 합성하고 달라진 화소만 표시한다.
[sgàilean ath_nuadhaich Tuairisgeul](자바실행환경.md#tèirmineal-부분-ath_nuadhaich),
[부분 ath_nuadhaich 검사](build/verification/redraw/report.json)를 참고한다.
