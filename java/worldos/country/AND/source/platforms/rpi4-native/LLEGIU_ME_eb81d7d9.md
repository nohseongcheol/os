# Raspberry Pi 4 propi Java nucli_VALOR — usuari Executa_ordre 기반

현재 propi 코드의 COSL 상업 condició, 제3자 고지 및 LGPL 재연결 자료는 [COSL Distribució LLEGIU_ME_eb81d7d9](COSL배포안내.md)를 참고한다. canvi_MODA 전 GPL 구성의 판단은 [이전 라이선스 검토](llicència_revisió.md)에 기록했다.

Català comunicació·excepció 사용법은 [Català Java API](한국어자바/LLEGIU_ME_eb81d7d9.md), FUNCIÓ_VALOR·Variable·Fitxer 이름의 변경과 어원 근거는 [명명 LLEGIU_ME_eb81d7d9](명명/LLEGIU_ME_eb81d7d9.md)를 참고한다.

Linux 없이 부팅하는 propi AArch64 커널이다. Java AOT nucli_VALOR 위에 **línia_d_ordres shell, 게스트 Java compilador·JVM, MicroPython, EL0 C++ Executa_ordre, Fitxer·UDP 루프백 시스템 호출, 여러 한글 GUI Terminal·vi Editor·Swing 부분집합**을 제공한다. 커널의 Fitxer dades/정책·루프백 transferir_VALOR·shell 상태는 Java, 화면 합성·píxel canviar_VALOR·punter·클리핑도 Java로 구현하며, CPU/MMU/dispositiu_VALOR 경계와 Terminal·caràcter_VALOR 그리기 연결은 C와 어셈블리다.

**전체 JDK/JRE·CPython·표준 C++ 런타임·Swing 이식은 아직 완료되지 않았다.** 기존 [ARM64 Linux 실행판](../rpi4/README.md)의 OpenJDK/Python 패키지를 이 propi 커널에 탑재했다고 표시하지 않는다.

새로운 게스트 `cc`/`jaot`, JAR 직접 Executa_ordre, lwIP TCP/UDP와 FTP는 [FTP·C·JAR·AOT 매뉴얼](파일전송과번역.md)을 참고한다. 게스트 SSH·VNC와 Pi4 GENET/PHY·DHCP 드라이버를 추가했다. **SSH·VNC는 QEMU에서 검증하며, 실물 Pi4의 per_cable_VALOR 송수신은 아직 미검증이다.** Executa_ordre·connexió_e05f319b·contrasenya_VALOR 확인은 [extern_VALOR connexió_e05f319b LLEGIU_ME_eb81d7d9](extern_connexió_guia.md)에 정리했다.

셸은 EL1 nucli_VALOR, `java` 등 usuari Executa_ordre 파일은 EL0에서 실행한다.
`ps`·`top`의 표시와 Límit, QEMU 네트워크 Executa_ordre·connexió_e05f319b 방법 및 real_dades 검증은
[Executa_ordre 계층과 extern_VALOR comunicació 점검](실행계층과외부통신점검.md)을 참고한다.

ELF는 확장자가 아닌 real_dades Executa_ordre 형식으로 검사한다. `./인사`처럼 확장자 없이 실행하며, 제한된 Linux ARM64 estàtic_VALOR ELF는 `run --linux nom_d_arxiu_SMS`으로 실행한다. [ELF·Linux ABI suport_VALOR 범위와 동일 바이너리 시험](실행파일규약.md).

GUI와 네트워크는 `python3 Eines/Executa_ordre.py --desktop --network`로 함께 사용한다. Java·C·Python의 Català exemple 13개는 [jkoros/example](../../example/README.md)에 있으며, **게스트 부팅 시 `/example/java`, `/example/c`, `/example/python`에 자동으로 준비된다.** `example java|c|python`으로 지운 예제를 복원할 수 있다. Remmina에서 **F9/Shift+Space/한·영 Clau_VALOR**로 `[EN]`↔`[KO]` 두벌식을 전환한다(`help ko`). `make test-examples`는 같은 GUI VM에서 FTP·real_dades TCP/UDP·Fitxer byte_VALOR·그래픽 픽셀을 검증한다.

게스트에서 `cd /example/java` 후 `java ExempleFinestra`로 Català Swing 예제를 실행한다. Terminal 모서리에 마우스를 대고 **esquerre 버튼으로 끌면 크기가 바뀐다**. `terminal size`는 현재 COLUMNA_VALOR·FILA_VALOR 수를 보여 준다.

## 현재 suport_VALOR clip

| 기능 | implementació·시험한 clip | 아직 미지원 |
|---|---|---|
| 부팅 | Pi4 AArch64 EL1, UART, SD용 generar_IMATGE, QEMU raspi4b 부팅 | real_dades Pi4 보드에서의 펌웨어 부팅 시험 |
| Java nucli_VALOR | estàtic_VALOR Java 부분집합 → freestanding C → AArch64 AOT | 전체 Java objecte_VALOR/excepció/GC/JVM/표준 biblioteca |
| Java desenvolupament Eines | 게스트 propi `javac`/`java`, JVM 0.4/JAR: 다중 Classe_VALOR·objecte_VALOR·상속·excepció·GC·일부 컬렉션·Thread·IPv4 Socket/UDP·Swing 일부 API, Català biblioteca. 게스트 컴파일러는 estàtic_VALOR Java 부분집합 | 전체 JDK/JRE·HotSpot·Java SE·임의의 모든 JAR·AWT/Swing 전체 |
| Python | real_dades MicroPython 1.24.1 EL0 이식, font_arbre generar_font/Executa_ordre, Classe_VALOR·excepció·GC·큰 nombre_enter·Unicode·Fitxer·UDP/화면 Connecta | CPython, pip, C extensió_VALOR, 부동소수점, 일반 OS/스레드/Sòcol mòdul_VALOR, interactiu REPL |
| shell | UTF-8 Editar_VALOR·LOG_fila·Completades_VALOR, 디렉터리·Fitxer Ordre, Variable·condició·script_VALOR, 16 KiB 순차 파이프·리다이렉션, ELF Executa_ordre | 전체 POSIX sh/Bash, 작업 control_VALOR·동시 프로세스·PTY |
| C/AOT generar_font | 게스트 TinyCC 및 estàtic_VALOR Java 부분집합 `jaot` → propi ARM64 ELF | 전체 libc·모든 Java Classe_VALOR AOT |
| C++ | 독립 ELF64를 EL0에서 Executa_ordre; estàtic_VALOR 생성자, RAII 소멸자, FP/SIMD, Català Fitxer/루프백 호출 | libc/libstdc++, STL, C++ excepció·RTTI·동적 Connecta |
| usuari protegir_VALOR | 4 KiB 페이지, CODI_VALOR RX/dades RW·NX, nucli_VALOR·MMIO 차단, guard page, 잘못된 punter 검사 | 다중 usuari permís_VALOR, 일반 프로세스/스레드 스케줄러 |
| Executa_ordre Hora_VALOR Límit | GIC-400 타이머로 무한 esprint_VALOR Surt_programa; interactiu Entrada 대기는 기한 actualitzar, 터미널별 EL0 programa_f5044b9b 중단·재개 | 일반적인 선점형 다중작업. 긴 nucli_VALOR 호출 도중에는 종료가 지연될 수 있음 |
| Fitxer | Java RAM Fitxer 64개 × 16384바이트, 루트를 포함한 디렉터리 16개, homòleg_VALOR/절대 Camí 63바이트, 서술자 16개 | permís_VALOR, 디스크/SD 영속 Store_VALOR |
| 네트워크 | lwIP IPv4 TCP/UDP/ARP/ICMP, SLIP, GENET/PHY·DHCP implementació, 게스트 FTP·SSH·VNC | GENET 실물 validar, Wi-Fi, DNS, 일반 TLS Sòcol, RDP |
| GUI | màxim 네 Terminal Finestra, selecció_VALOR·moure_VALOR·X Tanca, 한글 tipus_de_lletra_VALOR, Swing 부분집합; 게스트 VNC 화면·Entrada·두벌식 | 실물 USB Entrada, 전체 AWT/Swing·Java2D·Finestra 관리 정책 |
| 작업 fil_VALOR | nucli_VALOR 작업 2개와 주 작업; JVM 내부 fil_VALOR màxim 4개, start/join/yield·synchronized | pthread, SMP, Java Thread 전체 API |
| 다국어 | UTF-16 리터럴→UTF-8 UART, 한글·일본어·아랍어·이모지, UTF-8 nom_d_arxiu_SMS/전문 | GUI의 일반 다국어 조판 |

Executa_ordre 버튼 화면은 5×7 영문 글꼴을 쓰며, Terminal 창은 Noto CJK/DejaVu에서 생성한 한글·Unicode 비트맵 글꼴을 쓴다. UART와 real_dades 프레임버퍼의 한글 표시를 시험한다. 루프백은 동일 nucli_VALOR 내부의 전문 전달이며 IP 패킷을 Ethernet으로 내보내는 드라이버가 아니다. 바깥 IPv4는 lwIP TCP/UDP 스택으로 보조 UART SLIP 경로를 사용한다. `python3 Eines/Executa_ordre.py --network`로 QEMU NAT를 연결하고 `ftpd start`로 서비스를 시작한다.

Java의 정확한 API·문법·Executa_ordre 제한과 Català 사용법은 [propi JVM과 Català biblioteca](자바실행환경.md)에 정리했다. Classe_VALOR Fitxer/JAR 배포는 [한국어자바](한국어자바) 소스에서 재현한다. 기존 Linux판 `Català.Java`와 별도인 `Català.propi` 패키지다.

**vi·여러 Finestra·Swing·한글 Java/Python/C/C++·posix-kor 예제는 [한글 desenvolupament 매뉴얼](개발안내.md)에 정리했다.**

GUI Terminal Executa_ordre·단축키·shell Ordre·제한은 [셸과 Terminal 사용법](shell_I_Terminal.md)에 정리했다.

## 현재 컴퓨터에서 Executa_ordre

```sh
cd /home/user/jkoros/platforms/rpi4-native
make test
make run
```

Surt_programa: **Ctrl+A Següent_element X**. 게스트 C/AOT Eines 빌드에는 `make rpi-prepare`로 준비한 ARM64 SDK 헤더와 libgcc 산술 보조 함수도 필요하다. libc나 Linux 커널을 게스트에 넣는 것은 아니다. allotjar 도구는 JDK 11 이상, Python 3.6 이상, Clang/Clang++, AArch64 GNU binutils, Make, `libnewlib-dev` 헤더다. MicroPython은 `/usr/include/newlib` 헤더를 사용하며 다른 위치는 `NEWLIB_INCLUDE`로 지정한다. newlib 런타임을 이식·링크한 것은 아니다. compilador 의미 비교에는 GCC/UBSan도 사용한다. 기존 `../rpi4/build/host`의 QEMU 11.0.3이 있으면 이용하며, 그렇지 않으면 PATH의 QEMU를 사용한다. `QEMU_AARCH64=/절대/Camí/qemu-system-aarch64`로 지정할 수도 있다. `raspi4b` suport_VALOR 여부를 확인한 후 실행한다.

명령은 **Enter를 눌러 Executa_ordre**한다. 기존 한 caràcter_VALOR 명령도 Enter가 필요하다.

```text
javac Hello.java
java Hello "한글 argument 😀"
python hello.py
python -c 'print(2**100)'
ls
cat python.txt
run cpp
net test
gui
```

| Ordre | Acció |
|---|---|
| `help` / `info` | Ordre·real_dades implementació Estat_VALOR |
| `ls` / `cat FILE` / `rm FILE` | RAM Fitxer introducció_Llista·contingut_VALOR·삭제 |
| `vi FILE` | usuari 영역 vi 부분집합, 한글 Editar_VALOR·Store_VALOR·검색·되돌리기 |
| `edit FILE` | Fitxer 전체를 새로 Entrada; 단독 `.` 줄로 Store_VALOR, Ctrl-C로 Cancel_la_cirurgia |
| `javac FILE.java` / `java CLASS [ARGS]` | propi 제한형 Java generar_font·Executa_ordre |
| `python FILE.py [ARGS]` / `python -c 'CODE'` | MicroPython generar_font·Executa_ordre |
| `load FILE` / `hex FILE` | 16진수 바이너리 Entrada/Sortida; 입력은 단독 `.` 줄로 Store_VALOR |
| `run FILE.elf [ARGS]` / `run cpp` | 업로드한 propi ABI ELF / 내장 C++ exemple |
| `net test` / `tasks` / `selftest` | UDP 루프백 / 협력식 작업 / EL0 protegir_VALOR 시험 |
| `gui` / `terminal` | Executa_ordre 화면 / 한글 GUI Terminal; F12로 Terminal Obre·Tanca |
| `samples` | 삭제한 valor_per_defecte exemple recuperar_Estat; 기존 파일은 보존 |

예를 들어 `edit 인사.java`를 입력한 Següent_element Part_inferior 소스를 입력한다.

```java
public class 인사 { public static void main(String[] args) { int VALOR = 7; System.out.println("한글=" + VALOR); } }
```

그다음 단독 `.` 줄로 저장하고 `javac 인사.java`, `java 인사`를 실행한다. 편집기는 기존 파일에 커서를 이동하는 방식이 아니라 전체 교체 방식이다. Cancel_la_cirurgia·잘못된 16진수·capacitat_VALOR 초과는 원본을 보존한다. 줄은 4096바이트, 파일은 16384바이트, Executa_ordre 인수는 màxim 8개·각각 UTF-8 255바이트다. 일반 Ordre 인수는 màxim 32개다. oferta·백슬래시·shell Variable·파이프·리다이렉션 범위는 [shell Descripció](shell_I_Terminal.md)을 참고한다.

GUI 터미널은 다음과 같이 실행하고 Remmina에서 **VNC**, Adreça **127.0.0.1:5902**로 연결한다. 키보드·한글 Unicode Entrada·명시적 enganxar_VALOR·Executa_ordre 버튼의 마우스 클릭을 QEMU 도구가 UART에 전달한다.

```sh
make desktop
# GUI + 네트워크: python3 Eines/Executa_ordre.py --desktop --network
# 다른 포트: python3 Eines/Executa_ordre.py --desktop --port 5903
```

종료는 실행한 allotjar 터미널에서 Ctrl+C다. 기존 `python3 Eines/Executa_ordre.py --vnc 127.0.0.1:2`는 화면 보기와 별도 UART 입력을 유지한다. `make run`은 일반 UART 셸이다. real_dades Pi4 USB 입력기는 아직 없으며, VNC Connecta 도구는 QEMU 시험용이다.

GUI의 다섯 버튼은 real_dades C++/UDP ELF Executa_ordre, `Hello.java` generar_font 후 JVM Executa_ordre, `hello.py` Executa_ordre, GUI Terminal 열기를 수행한다. 한 번에 한 프로그램이 CPU에서 실행되며 일반 실행에는 약 2초 기한이 있다. vi·Swing은 interactiu 대기에서 기한을 갱신하고 다른 터미널로 전환할 때 Memòria_dades·CPU 문맥을 보관한다. shell·편집기에서 입력을 기다리는 시간에는 이 제한이 적용되지 않는다.

## real_dades 산출물과 Pi4 SD generar_IMATGE

```sh
make image   # nucli_VALOR, SD generar_IMATGE, 부팅 ZIP, 사용자용 SDK
make sdk     # SDK만 tornar_ho_a_provar_VALOR generar
```

| Camí | 용도 |
|---|---|
| `build/kernel8.img` | propi nucli_VALOR 기계어, 적재 Adreça 0x80000 |
| `build/kernel.elf`, `kernel.map` | nucli_VALOR símbol_VALOR·enllaç_disseny |
| `build/user/demo.elf` | usuari MODA_VALOR C++ Fitxer/힙/flotant_p_VALOR/그래픽 exemple |
| `build/user/network.elf` | usuari MODA_VALOR C++ UDP 루프백 exemple |
| `build/user/java-tools.elf` | propi Java 부분집합 compilador/JVM, 전체 JDK/JRE 아님 |
| `dist/jkoros-native-korean.jar` | allotjar javac용 Català API Classe_VALOR; 같은 클래스가 propi JVM에도 내장됨 |
| `dist/jkoros-native-korean-sources.zip` | Català API Java FONT |
| `build/user/vi.elf` | propi UTF-8 vi Ordre 부분집합 Editor |
| `build/user/python.elf` | propi ABI용 MicroPython 1.24.1, CPython 아님 |
| `build/user/fault.elf` | 의도적 침범/무한 반복을 수행하는 protegir_VALOR 시험 전용 |
| `build/libposix-kor-arm64.a` | **nucli_VALOR 내부**에서 Java Fitxer 구현을 직접 부르는 기존 Connecta |
| `build/libposix-kor-user.a` | **EL0 usuari programa_f5044b9b**에서 SVC로 Fitxer/루프백을 호출하는 새 Connecta |
| `dist/jkoros-native-rpi4.img` | 128 MiB MBR/FAT32 SD generar_IMATGE |
| `dist/jkoros-native-rpi4-boot.zip` | FAT32 부팅 파티션에 복사할 Fitxer Grup_VALOR |
| `dist/jkoros-native-aarch64-sdk.tar.gz` | 사용자용 헤더·Executa_2 CODI_VALOR·biblioteca·링커 script_VALOR·exemple |
| `dist/manifest.json`, `build/build.json` | SHA256과 real_dades suport_VALOR Estat_VALOR |

이미지는 확인된 공식 Pi 부팅 묶음에서 `start4.elf`, `fixup4.dat`, Pi4 DTB와 disable-bt overlay를 가져온다. Linux kernel/initramfs/rootfs는 넣지 않는다. 펌웨어·MicroPython·Terminal tipus_de_lletra_VALOR 라이선스와 tipus_de_lletra_VALOR 출처 해시도 동봉한다. Fitxer generar 스크립트는 물리 디스크에 기록하지 않는다.

예비 microSD에 generar_IMATGE LOG_fila 도구로 `.img`를 기록하거나 FAT32 부팅 파티션 최상위에 ZIP 내용을 푼다. generar_IMATGE 기록은 선택한 카드의 기존 내용을 지우므로 대상을 확인한다. Pi4 valor_per_defecte EEPROM SD 부팅을 전제로 한다. UART는 **3.3V TTL, 115200 8N1**, GPIO14/TXD(8번)→어댑터 RX, GPIO15/RXD(10번)→TX, GND(6번) 연결이다. GPIO에 5V 신호를 연결하지 않는다.

**실물 Pi4 부팅은 미검증이다.** QEMU `-kernel`은 SD의 VideoCore 펌웨어를 실행하지 않고 커널을 직접 적재한다. SD Fitxer 구성·nucli_VALOR 체크섬 검사와 물리 Tauler 부팅 검증은 별개다. MMU ús_VALOR 전에는 펌웨어의 캐시/MMU가 꺼져 있고 EL1 또는 EL2로 진입하는 통상 부팅 조건을 전제로 한다. 세 보조 코어는 대기시키며 한 코어만 사용한다.

## C++와 Català API ús_VALOR

SDK를 풀고 호스트에서 컴파일한다.

```sh
tar -xzf dist/jkoros-native-aarch64-sdk.tar.gz -C build
cd build/jkoros-native-sdk
python3 compile.py examples/ExempleFitxer.cpp -o demo.elf
python3 compile.py examples/통신예제.cpp -o network.elf
```

진입점은 `extern "C" int Inici_usuari_programa(int)`이다. usuari C++는 FP/SIMD를 사용할 수 있다. nucli_VALOR C/Java AOT는 일반 레지스터만 사용하므로 excepció Procés_VALOR_introducció 중 usuari FP 상태를 건드리지 않는다. usuari introducció_p_VALOR 시 FP 상태를 초기화하고 nucli_VALOR 복귀에 필요한 상태를 보존한다.

```cpp
#include "파일규약.h"
extern "C" int Inici_usuari_programa(int) {
    int Fitxer = crear_arxiu("인사.txt", lectura_escriptura | 없으면만들기 | 내용비우기, 0600);
    if (Fitxer < 0) return 1;
    const char contingut_VALOR[] = "안녕하세요";
    int RESULTAT = escriure_arxiu_dades(Fitxer, contingut_VALOR, sizeof(contingut_VALOR) - 1);
    Tanca_arxiu(Fitxer);
    return RESULTAT == sizeof(contingut_VALOR) - 1 ? 0 : 2;
}
```

[Fitxer exemple](usuari/ExempleFitxer.cpp)와 [comunicació exemple](usuari/통신예제.cpp)가 real_dades 부팅 시험 대상이다. `파일규약.h`의 이름은 커널용/사용자용 모두 같지만 **링크하는 라이브러리가 다르다**. 사용자용은 `svc #0`으로 호출하고 Fitxer Procés_VALOR_introducció 및 루프백 전달은 Java 커널에서 실행한다. `통신규약.h`의 Sòcol 함수는 현재 사용자용 라이브러리에 구현돼 있다.

새 프로그램은 nucli_VALOR 재빌드 없이 `load FILE.elf`와 `run FILE.elf`로 실행한다. 호스트에서 Següent_element 도구를 사용하면 **새 QEMU를 부팅해 업로드한 real_dades 바이트를 재확인한 ENRERE_VALOR 게스트에서 Executa_ordre**하고 종료한다. 이 도구의 새 VM에서 만든 RAM 자료는 종료할 때 사라진다.

```sh
cd /home/user/jkoros/platforms/rpi4-native
python3 Eines/Executa_arxiu.py build/jkoros-native-sdk/demo.elf
python3 Eines/Executa_arxiu.py exemple/Hello.java "한글 argument"
python3 Eines/Executa_arxiu.py exemple/hello.py
```

이 경로는 16KiB 이하의 `.elf`, `.java`, `.class`, `.py`를 지원한다. 큰 내장 Java/MicroPython ELF 자체는 nucli_VALOR 묶음에 포함되어 이 Fitxer 한도를 적용받지 않는다. **C++ 컴파일러는 allotjar SDK의 Clang++**이며 게스트 내부 GCC/Clang 컴파일러는 아직 없다. SDK만으로 일반 Linux 프로그램을 실행할 수는 없다. Linux ELF, 동적 biblioteca, PT_TLS, PT_INTERP, PT_DYNAMIC, Executa_ordre·Escriptura 겸용 세그먼트는 로더가 거부한다. 구체적인 호출 INDEX·Adreça clip·오류는 [usuari ABI](사용자호출규약.md)를 참고한다.

RAM 파일은 재부팅 시 사라진다. `파일저장확정`은 -1과 ENOSYS를 반환한다. 파일의 mode 인수를 저장하지 않으며 permís_VALOR·dup/fcntl은 없다. 디렉터리와 homòleg_VALOR/절대 경로는 같은 RAM 저장소에서 처리한다. UDP 전문은 màxim 512바이트, 소켓은 8개, rebre_VALOR 큐는 소켓당 4개다. 수신할 자료가 없거나 큐가 가득 차면 EAGAIN을 반환한다. usuari Surt_programa 시 열린 Fitxer 서술자와 소켓을 회수한다.

## validar RESULTAT

`make test-jvm`은 9개 프로그램을 OpenJDK와 real_dades propi 커널에서 실행해 결과를 비교한다. `make test`에도 포함된다. 별도 `Eines/부팅시험.py`는 Java rectangle API의 real_dades 화면 픽셀까지 검사한다. `make test-shell`, `make test-desktop`은 새 셸과 real_dades VNC Entrada·한글 Terminal 화면을 검사하며 `make test`에도 포함된다.

`make test-windows`, `make test-swing`, `make test-stream`, `make test-coding`도 제공하며 `make test`에 포함된다.

`make test`는 OpenJDK와 AOT cirurgia_VALOR RESULTAT 비교, 런타임 s_ha_produït_un_error 중단, 미지원 Java 거부와 함께 별도 QEMU VM에서 다음을 검사한다.

- 기존 Java nucli_VALOR càlcul·UTF-8·C++ 직접 호출·협력식 작업 및 프레임버퍼.
- 손상/잘못된 ABI/Adreça 초과/겹친 페이지/W+X 등 ELF rebutjar_VALOR 사례 22개.
- EL0 C++ 생성자·RAII·flotant_p_VALOR cirurgia_VALOR·Fitxer·힙 및 잘못된 시스템 호출 punter.
- nucli_VALOR/CODI_VALOR/MMIO Escriptura·accés_introducció, NX 스택·NULL Executa_ordre, guard page, 특권 Ordre 차단.
- SVC를 호출하지 않는 무한 반복을 타이머로 종료한 후 정상 programa_f5044b9b 재실행.
- esprint_VALOR Executa_ordre 시 Fitxer/Sòcol 누수 방지, UDP 왕복·보낸 Adreça·잘린 rebre_VALOR·큐 포화·빈 전문·미지원 comunicació s_ha_produït_un_error.
- shell Editar_VALOR·Cancel_la_cirurgia·16진수 업로드/다운로드·usuari ELF 실행과 잘못된 ELF rebutjar_VALOR.
- 게스트 Java → OpenJDK `-Xverify:all`, OpenJDK → 게스트 JVM 교차 Executa_ordre, 한글 Classe_VALOR·Variable·nom_d_arxiu_SMS.
- 여러 Finestra·vi Store_VALOR·Editar_VALOR·tornar_les_tasques_pont·usuari Estat_VALOR 중단/재개, Swing 한글 Entrada·이벤트·X Tanca, 연결형 루프백, C/C++ 한글 SDK exemple.
- MicroPython Unicode·큰 nombre_enter·Classe_VALOR·GC esprint_VALOR·Fitxer import·excepció·Fitxer·UDP 왕복·Hora_VALOR 초과 후 복귀.
- GUI selecció_VALOR moure_VALOR, C++/UDP/Java/MicroPython 버튼 Executa_ordre, 콘솔 복귀 및 real_dades 프레임버퍼 픽셀/tipus_de_lletra_VALOR.
- 디렉터리·Variable·condició·Fitxer Ordre·script_VALOR·순차 파이프·리다이렉션·capacitat_VALOR 초과 recuperar_Estat, Python stdin/EOF와 Java/Python stdout.
- Ordre LOG_fila·긴 한글 Entrada Editar_VALOR·Completades_VALOR·Terminal 스크롤, 그래픽 programa_f5044b9b Surt_programa 후 Finestra 복원, real_dades VNC Unicode Clau_VALOR·enganxar_VALOR·마우스.

[nucli_VALOR 시험 LOG_fila](build/verification/implementation-test.log), [shell 시험](build/verification/shell/report.json), [VNC 시험](build/verification/desktop/report.json), [màquina 판독 RESULTAT](build/verification/report.json), [직렬 LOG_VALOR](build/verification/serial.log), [GUI 화면](build/verification/gui-python.png)을 확인할 수 있다. VNC RFB 3.8 Connecta 및 640×480 화면 정보도 검사한다. [SDK 재컴파일 RESULTAT](build/verification/sdk.json)는 두 예제의 introducció_p·적재 세그먼트·ABI note가 부팅 시험한 ELF와 일치함을 확인한다. símbol_VALOR 등 비적재 메타데이터를 포함한 Fitxer 전체의 SHA256까지 같다고 의미하지는 않는다.

## Java와 Python의 정확한 clip

propi `javac`는 버전 49 `.class`를 생성하며 JVM은 suport_VALOR 명령으로 구성된 버전 45–52 클래스를 실행한다. estàtic_VALOR FUNCIÓ_VALOR·재귀·int/boolean/char/String·condició/esprint_VALOR·cadena_VALOR 결합과 일부 Fitxer 스트림을 지원한다. UTF-8 문자열과 문자 리터럴, ASCII 및 현대 한글 음절/조합 자모 식별자를 처리한다. Unicode identificador_VALOR 전체 Cerca_taula·Unicode font_arbre 이스케이프는 구현하지 않았다. 게스트 font_arbre 컴파일러는 일반 objecte_VALOR·excepció·Thread 구문을 아직 컴파일하지 못한다. allotjar `javac --release 8`로 만든 suport_VALOR 부분집합 클래스는 propi JVM 0.4의 objecte_VALOR·excepció·Thread·UDP와 Català API를 사용할 수 있다. Swing은 문서화한 propi API 부분집합을 제공하며 JAR 로더는 제공하지만 전체 AWT/Swing·JDK 표준 라이브러리는 없다. 정확한 범위는 [propi JVM Descripció](자바실행환경.md)이 기준이다. 상세 Idioma 범위는 [공유 Java Eines Descripció](../../documentació/자바개발환경.md)을 참고하되, 그 문서의 x86 shell/Store_VALOR/실행시간과 이 ARM64 판의 차이에 유의한다.

MicroPython은 공식 **1.24.1 font_arbre**를 propi AArch64 EL0/SVC 대상으로 빌드했다. Python 문법의 FUNCIÓ_VALOR·Classe_VALOR·excepció·리스트/diccionari·Unicode·GC·가변 precisió_VALOR 정수를 제공한다. 현재 구성은 nombre_enter 빌드로 `float`, `complex`, `math`가 없으며 CPython 전체 표준 biblioteca, pip, subprocess, threading, 일반 socket과 valor_per_defecte `open()` Fitxer 객체는 제공하지 않는다. `python FILE.py` 및 `-c` 실행만 제공하며 REPL은 아직 없다. 각 실행의 objecte_VALOR·모듈은 Surt_programa 시 회수되고 RAM 파일만 Següent_element 실행에 남는다.

`import jkoros`로 Següent_element 시스템 연결을 쓴다. 모두 SVC를 통해 propi Java 커널에 접근한다.

| FUNCIÓ_VALOR | Acció |
|---|---|
| `stdin(limit)` | 현재 표준 입력에서 màxim limit바이트(0…16384)를 bytes로 tancar_mesura; EOF는 빈 bytes, UART dades 없음은 OSError(11) |
| `read(name)` | homòleg_VALOR/절대 RAM 경로의 Fitxer 전체를 bytes로 tancar_mesura |
| `write(name, data)` | str/bytes 버퍼를 RAM 파일에 새로 Store_VALOR, 쓴 byte_VALOR 수 tornar_les_tasques_mesura |
| `remove(name)` | RAM Fitxer 삭제 |
| `rect(x, y, w, h, color)` | 선택한 real_dades 화면 Mida 안의 rectangle dibuix_VALOR; 기존 보드의 RGB32 VALOR |
| `ticks_ms()` | 부팅 후 밀리초, 32비트 Cicle_VALOR |
| `udp_open(port)` | 127.0.0.1의 UDP Sòcol Obre/enllaçar_extrem; 0은 자동 포트 |
| `udp_send(fd, port, data)` | 루프백 destinació_VALOR 포트에 str/bytes 버퍼 transferir_VALOR |
| `udp_recv(fd)` | `(bytes, 보낸포트)` tornar_les_tasques_mesura; 비어 있으면 `OSError(11)` |
| `udp_close(fd)` | Sòcol Tanca |

```python
import jkoros
first = jkoros.udp_open(9401)
second = jkoros.udp_open(9402)
jkoros.udp_send(first, 9402, b"hello")
print(jkoros.udp_recv(second))  # (b'hello', 9401)
jkoros.udp_close(first)
jkoros.udp_close(second)
```

이식 CODI_VALOR: [python/](PYTHON_pont/), [usuari Java Connecta](usuari/자바연결.c). 공식 [MicroPython 이식 LLEGIU_ME_eb81d7d9](https://docs.micropython.org/en/latest/develop/porting.html)를 참고했다. font_arbre URL·hash_arxiu·라이선스는 [vendor LLEGIU_ME_eb81d7d9](vendor/README.md)에 기록했다.

## 남은 작업

| Següent_element fase_VALOR | 완료 Project_rel |
|---|---|
| 영속 Store_VALOR·Executa_ordre Fitxer Entrada | SD/MMC 및 디스크 Fitxer 시스템, 시스템/usuari 볼륨; 현재 ELF Fitxer 실행은 RAM에 한정 |
| 일반 프로세스·스레드 | 프로세스별 Adreça 공간, 선점 스케줄러, TLS, sincronitzar/Espera_VALOR, 신호, mmap/mprotect |
| libc와 C++ 런타임 | propi ABI용 libc, malloc/free, 표준 E_S·Rellotge·entorn·locale, libstdc++/excepció Procés_VALOR_introducció validar |
| CPython | 해당 libc와 OS API 대상으로 이식·교차 빌드하고 Fitxer/Unicode/스레드/Sòcol 시험 |
| OpenJDK/JRE | HotSpot OS capa_VALOR, GC/JIT/스레드/신호/동적 연결과 Java 네이티브 biblioteca 이식; javac/java real_dades Executa_ordre |
| extern_VALOR 네트워크 | 추가한 GENET/PHY·DHCP 드라이버의 real_dades Tauler 송수신 validar, DNS·Wi-Fi |
| GUI extensió_VALOR | USB HID, 게스트 입력기·문자 조판, Swing Finestra Mida 조절·클리핑 extensió_VALOR, 전체 AWT/Swing 이식 |

이 표는 남은 작업이며 implementació 완료 목록이 아니다. QEMU Pi4 모델에는 GENET Ethernet과 PCIe root port가 없어 extern_VALOR 네트워크 드라이버는 실물 검증도 필요하다. [QEMU dispositiu_VALOR 지원표](https://www.qemu.org/docs/master/system/arm/raspi.html)

maquinari 및 ABI 참고: [BCM2711 accessori](https://datasheets.raspberrypi.com/bcm2711/bcm2711-peripherals.pdf), [Pi4 GIC Adreça](https://github.com/raspberrypi/linux/blob/rpi-6.12.y/arch/arm/boot/dts/broadcom/bcm2711.dtsi), [mailbox cas_VALOR](https://github.com/raspberrypi/firmware/wiki/Mailbox-property-interface), [Arm ELF64](https://github.com/ARM-software/abi-aa/blob/main/aaelf64/aaelf64.rst), [Arm FP control_VALOR 레지스터 Definició_VALOR](https://github.com/ARM-software/arm-trusted-firmware/blob/master/include/arch/aarch64/arch.h).


## Català C tipus_de_dades·Python s_ha_produït_un_error·paquet instal_lar_VALOR

C 네트워크 API는 `struct 인터넷통신주소`, enum 상수와 real_dades Català 함수로
구현한다. macro_VALOR 별칭을 사용하지 않으며 이전 pk_* ABI도 유지한다.
Python 예제는 `sistema_error`, `s_ha_produït_un_error.INDEX`, `s_ha_produït_un_error.Descripció`을 사용한다.

`python3 Eines/Executa_ordre.py --desktop --network --pip`로 시작하면 게스트에서
`pip install micropython-bisect==3.3.3`을 사용할 수 있다. 현재는 allotjar 중계를
이용하는 제한형 MicroPython font_arbre 설치기이며 CPython pip·자동 의존성 해결·C 확장은
미지원이다. 설치한 `/lib` 자료는 RAM이다. [사용법과 Límit](PYTHON_paquet.md).

## 화면 Mida selecció_VALOR

`python3 Eines/Executa_ordre.py --desktop --network --resolution 1920x1080`으로 Full HD 화면을 사용한다. 기본값은 640×480이며 1280×720도 가능하다. Terminal moure_VALOR, Swing mig enllaç_disseny, Java·C·Python 그리기도 real_dades 크기를 따른다. SD 영상은 `make image RESOLUTION=1920x1080`으로 만든다. [Ajusts·Català API·validar LLEGIU_ME_eb81d7d9](화면해상도.md).

## Català 직접 API와 화면 actualitzar

`example/java`는 `실행할일`, `동작받이`, `동작알림`, `Botó`, `incidència_cua`,
`작업가닥`, `Executa_2()`을 사용할 수 있다. Català GUI/가닥을 propi JVM에 직접
연결했으며, 표준 Swing/Thread를 감싸지 않는다. cadena_VALOR 등 javac의 표준
계약과 전체 font_arbre 검토 범위는 [명명 LLEGIU_ME_eb81d7d9](명명/LLEGIU_ME_eb81d7d9.md), 사용법과 호환성 변경은
[Català Java API](한국어자바/LLEGIU_ME_eb81d7d9.md)를 본다.

Terminal moure_VALOR·Mida 변경은 바뀐 영역만 합성하고 달라진 화소만 표시한다.
[화면 actualitzar Descripció](자바실행환경.md#Terminal-부분-actualitzar),
[부분 actualitzar 검사](build/verification/redraw/report.json)를 참고한다.
