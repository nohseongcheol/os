# Raspberry Pi 4 자체 Java kernel_VALOR — usuario executar_comando 기반

ao_corrente_elemento 자체 코드의 COSL 상업 condición, 제3자 고지 및 LGPL 재연결 자료는 [COSL Distribución Léame_eb81d7d9](COSL배포안내.md)를 참고한다. mudar_MODO 전 GPL 구성의 판단은 [이전 라이선스 검토](licenciar_opinión.md)에 기록했다.

Galego comunicación·excepción 사용법은 [Galego Java API](한국어자바/Léame_eb81d7d9.md), FUNCIÓN_VALOR·Variábeis·Ficheiro 이름의 변경과 어원 근거는 [명명 Léame_eb81d7d9](명명/Léame_eb81d7d9.md)를 참고한다.

Linux 없이 부팅하는 자체 AArch64 커널이다. Java AOT kernel_VALOR 위에 **liña_de_comandos shell, 게스트 Java Compilador·JVM, MicroPython, EL0 C++ executar_comando, Ficheiro·UDP 루프백 시스템 호출, 여러 한글 GUI Terminal·vi Editor·Swing 부분집합**을 제공한다. 커널의 Ficheiro datos/정책·루프백 Transferir_VALOR·shell 상태는 Java, 화면 합성·píxel modificar_VALOR·punteiro·클리핑도 Java로 구현하며, CPU/MMU/dispositivo_VALOR 경계와 Terminal·carácter_VALOR 그리기 연결은 C와 어셈블리다.

**전체 JDK/JRE·CPython·표준 C++ 런타임·Swing 이식은 아직 완료되지 않았다.** 기존 [ARM64 Linux 실행판](../rpi4/README.md)의 OpenJDK/Python 패키지를 이 자체 커널에 탑재했다고 표시하지 않는다.

새로운 게스트 `cc`/`jaot`, JAR 직접 executar_comando, lwIP TCP/UDP와 FTP는 [FTP·C·JAR·AOT 매뉴얼](파일전송과번역.md)을 참고한다. 게스트 SSH·VNC와 Pi4 GENET/PHY·DHCP 드라이버를 추가했다. **SSH·VNC는 QEMU에서 검증하며, 실물 Pi4의 con_fíos_VALOR 송수신은 아직 미검증이다.** executar_comando·conexión_e05f319b·contrasinal_VALOR 확인은 [externo_VALOR conexión_e05f319b Léame_eb81d7d9](externo_conexión_guía.md)에 정리했다.

셸은 EL1 kernel_VALOR, `java` 등 usuario executar_comando 파일은 EL0에서 실행한다.
`ps`·`top`의 표시와 Límite, QEMU 네트워크 executar_comando·conexión_e05f319b 방법 및 real_datos 검증은
[executar_comando 계층과 externo_VALOR comunicación 점검](실행계층과외부통신점검.md)을 참고한다.

ELF는 확장자가 아닌 real_datos executar_comando 형식으로 검사한다. `./인사`처럼 확장자 없이 실행하며, 제한된 Linux ARM64 estático_VALOR ELF는 `run --linux Ficheiro_nome_SMS`으로 실행한다. [ELF·Linux ABI soporte_VALOR 범위와 동일 바이너리 시험](실행파일규약.md).

GUI와 네트워크는 `python3 Ferramentas/executar_comando.py --desktop --network`로 함께 사용한다. Java·C·Python의 Galego exemplo 13개는 [jkoros/example](../../example/README.md)에 있으며, **게스트 부팅 시 `/example/java`, `/example/c`, `/example/python`에 자동으로 준비된다.** `example java|c|python`으로 지운 예제를 복원할 수 있다. Remmina에서 **F9/Shift+Space/한·영 Chave_VALOR**로 `[EN]`↔`[KO]` 두벌식을 전환한다(`help ko`). `make test-examples`는 같은 GUI VM에서 FTP·real_datos TCP/UDP·Ficheiro byte_VALOR·그래픽 픽셀을 검증한다.

게스트에서 `cd /example/java` 후 `java 창예제`로 Galego Swing 예제를 실행한다. Terminal 모서리에 마우스를 대고 **esquerda 버튼으로 끌면 크기가 바뀐다**. `terminal size`는 ao_corrente_elemento COLUMNA_VALOR·FILA_VALOR 수를 보여 준다.

## ao_corrente_elemento soporte_VALOR clip

| 기능 | 구현·시험한 clip | 아직 미지원 |
|---|---|---|
| 부팅 | Pi4 AArch64 EL1, UART, SD용 compilar_IMAXE, QEMU raspi4b 부팅 | real_datos Pi4 보드에서의 펌웨어 부팅 시험 |
| Java kernel_VALOR | estático_VALOR Java 부분집합 → freestanding C → AArch64 AOT | 전체 Java obxecto_VALOR/excepción/GC/JVM/표준 biblioteca |
| Java desenvolvemento Ferramentas | 게스트 자체 `javac`/`java`, JVM 0.4/JAR: 다중 Clase_VALOR·obxecto_VALOR·상속·excepción·GC·일부 컬렉션·Thread·IPv4 Socket/UDP·Swing 일부 API, Galego biblioteca. 게스트 컴파일러는 estático_VALOR Java 부분집합 | 전체 JDK/JRE·HotSpot·Java SE·임의의 모든 JAR·AWT/Swing 전체 |
| Python | real_datos MicroPython 1.24.1 EL0 이식, fonte_árbore compilar_fonte/executar_comando, Clase_VALOR·excepción·GC·큰 número_enteiro·Unicode·Ficheiro·UDP/화면 Conectar | CPython, pip, C extensión_VALOR, 부동소수점, 일반 OS/스레드/Socket módulo_VALOR, interactivo REPL |
| shell | UTF-8 editar_VALOR·LOG_fila·Completadas_VALOR, 디렉터리·Ficheiro Orde, Variábeis·condición·script_VALOR, 16 KiB 순차 파이프·리다이렉션, ELF executar_comando | 전체 POSIX sh/Bash, 작업 control_VALOR·동시 프로세스·PTY |
| C/AOT compilar_fonte | 게스트 TinyCC 및 estático_VALOR Java 부분집합 `jaot` → 자체 ARM64 ELF | 전체 libc·모든 Java Clase_VALOR AOT |
| C++ | 독립 ELF64를 EL0에서 executar_comando; estático_VALOR 생성자, RAII 소멸자, FP/SIMD, Galego Ficheiro/루프백 호출 | libc/libstdc++, STL, C++ excepción·RTTI·동적 Conectar |
| usuario protexer_VALOR | 4 KiB 페이지, CÓDIGO_VALOR RX/datos RW·NX, kernel_VALOR·MMIO 차단, guard page, 잘못된 punteiro 검사 | 다중 usuario permiso_VALOR, 일반 프로세스/스레드 스케줄러 |
| executar_comando hora_VALOR Límite | GIC-400 타이머로 무한 sprint_VALOR saír_apl; interactivo Entrada 대기는 기한 actualizar, 터미널별 EL0 apl_f5044b9b 중단·재개 | 일반적인 선점형 다중작업. 긴 kernel_VALOR 호출 도중에는 종료가 지연될 수 있음 |
| Ficheiro | Java RAM Ficheiro 64개 × 16384바이트, 루트를 포함한 디렉터리 16개, punto_VALOR/절대 CAMIÑO 63바이트, 서술자 16개 | permiso_VALOR, 디스크/SD 영속 Store_VALOR |
| 네트워크 | lwIP IPv4 TCP/UDP/ARP/ICMP, SLIP, GENET/PHY·DHCP 구현, 게스트 FTP·SSH·VNC | GENET 실물 validar, Wi-Fi, DNS, 일반 TLS Socket, RDP |
| GUI | máximo 네 Terminal Xanela, selección_VALOR·mover_VALOR·X Pechar, 한글 tipo_de_letra_VALOR, Swing 부분집합; 게스트 VNC 화면·Entrada·두벌식 | 실물 USB Entrada, 전체 AWT/Swing·Java2D·Xanela 관리 정책 |
| 작업 tema_VALOR | kernel_VALOR 작업 2개와 주 작업; JVM 내부 tema_VALOR máximo 4개, start/join/yield·synchronized | pthread, SMP, Java Thread 전체 API |
| 다국어 | UTF-16 리터럴→UTF-8 UART, 한글·일본어·아랍어·이모지, UTF-8 Ficheiro_nome_SMS/전문 | GUI의 일반 다국어 조판 |

executar_comando 버튼 화면은 5×7 영문 글꼴을 쓰며, Terminal 창은 Noto CJK/DejaVu에서 생성한 한글·Unicode 비트맵 글꼴을 쓴다. UART와 real_datos 프레임버퍼의 한글 표시를 시험한다. 루프백은 동일 kernel_VALOR 내부의 전문 전달이며 IP 패킷을 Ethernet으로 내보내는 드라이버가 아니다. 바깥 IPv4는 lwIP TCP/UDP 스택으로 보조 UART SLIP 경로를 사용한다. `python3 Ferramentas/executar_comando.py --network`로 QEMU NAT를 연결하고 `ftpd start`로 서비스를 시작한다.

Java의 정확한 API·문법·executar_comando 제한과 Galego 사용법은 [자체 JVM과 Galego biblioteca](자바실행환경.md)에 정리했다. Clase_VALOR Ficheiro/JAR 배포는 [한국어자바](한국어자바) 소스에서 재현한다. 기존 Linux판 `Galego.Java`와 별도인 `Galego.자체` 패키지다.

**vi·여러 Xanela·Swing·한글 Java/Python/C/C++·posix-kor 예제는 [한글 desenvolvemento 매뉴얼](개발안내.md)에 정리했다.**

GUI Terminal executar_comando·단축키·shell Orde·제한은 [셸과 Terminal 사용법](shell_E_Terminal.md)에 정리했다.

## ao_corrente_elemento 컴퓨터에서 executar_comando

```sh
cd /home/user/jkoros/platforms/rpi4-native
make test
make run
```

saír_apl: **Ctrl+A Seguinte_elemento X**. 게스트 C/AOT Ferramentas 빌드에는 `make rpi-prepare`로 준비한 ARM64 SDK 헤더와 libgcc 산술 보조 함수도 필요하다. libc나 Linux 커널을 게스트에 넣는 것은 아니다. hospedar 도구는 JDK 11 이상, Python 3.6 이상, Clang/Clang++, AArch64 GNU binutils, Make, `libnewlib-dev` 헤더다. MicroPython은 `/usr/include/newlib` 헤더를 사용하며 다른 위치는 `NEWLIB_INCLUDE`로 지정한다. newlib 런타임을 이식·링크한 것은 아니다. Compilador 의미 비교에는 GCC/UBSan도 사용한다. 기존 `../rpi4/build/host`의 QEMU 11.0.3이 있으면 이용하며, 그렇지 않으면 PATH의 QEMU를 사용한다. `QEMU_AARCH64=/절대/CAMIÑO/qemu-system-aarch64`로 지정할 수도 있다. `raspi4b` soporte_VALOR 여부를 확인한 후 실행한다.

명령은 **Enter를 눌러 executar_comando**한다. 기존 한 carácter_VALOR 명령도 Enter가 필요하다.

```text
javac Hello.java
java Hello "한글 Argumentos 😀"
python hello.py
python -c 'print(2**100)'
ls
cat python.txt
run cpp
net test
gui
```

| Orde | Acción |
|---|---|
| `help` / `info` | Orde·real_datos 구현 Estado_VALOR |
| `ls` / `cat FILE` / `rm FILE` | RAM Ficheiro introdución_Lista·Contido_VALOR·삭제 |
| `vi FILE` | usuario 영역 vi 부분집합, 한글 editar_VALOR·Store_VALOR·검색·되돌리기 |
| `edit FILE` | Ficheiro 전체를 새로 Entrada; 단독 `.` 줄로 Store_VALOR, Ctrl-C로 Cancelar_cirurxía |
| `javac FILE.java` / `java CLASS [ARGS]` | 자체 제한형 Java compilar_fonte·executar_comando |
| `python FILE.py [ARGS]` / `python -c 'CODE'` | MicroPython compilar_fonte·executar_comando |
| `load FILE` / `hex FILE` | 16진수 바이너리 Entrada/Saída; 입력은 단독 `.` 줄로 Store_VALOR |
| `run FILE.elf [ARGS]` / `run cpp` | 업로드한 자체 ABI ELF / 내장 C++ exemplo |
| `net test` / `tasks` / `selftest` | UDP 루프백 / 협력식 작업 / EL0 protexer_VALOR 시험 |
| `gui` / `terminal` | executar_comando 화면 / 한글 GUI Terminal; F12로 Terminal Abrir·Pechar |
| `samples` | 삭제한 valor_predefinido exemplo recuperar_Estado; 기존 파일은 보존 |

예를 들어 `edit 인사.java`를 입력한 Seguinte_elemento Inferior 소스를 입력한다.

```java
public class 인사 { public static void main(String[] args) { int VALOR = 7; System.out.println("한글=" + VALOR); } }
```

그다음 단독 `.` 줄로 저장하고 `javac 인사.java`, `java 인사`를 실행한다. 편집기는 기존 파일에 커서를 이동하는 방식이 아니라 전체 교체 방식이다. Cancelar_cirurxía·잘못된 16진수·capacidade_VALOR 초과는 원본을 보존한다. 줄은 4096바이트, 파일은 16384바이트, executar_comando 인수는 máximo 8개·각각 UTF-8 255바이트다. 일반 Orde 인수는 máximo 32개다. Cita·백슬래시·shell Variábeis·파이프·리다이렉션 범위는 [shell Descrición](shell_E_Terminal.md)을 참고한다.

GUI 터미널은 다음과 같이 실행하고 Remmina에서 **VNC**, ENDEREZO **127.0.0.1:5902**로 연결한다. 키보드·한글 Unicode Entrada·명시적 pegar_VALOR·executar_comando 버튼의 마우스 클릭을 QEMU 도구가 UART에 전달한다.

```sh
make desktop
# GUI + 네트워크: python3 Ferramentas/executar_comando.py --desktop --network
# 다른 포트: python3 Ferramentas/executar_comando.py --desktop --port 5903
```

종료는 실행한 hospedar 터미널에서 Ctrl+C다. 기존 `python3 Ferramentas/executar_comando.py --vnc 127.0.0.1:2`는 화면 보기와 별도 UART 입력을 유지한다. `make run`은 일반 UART 셸이다. real_datos Pi4 USB 입력기는 아직 없으며, VNC Conectar 도구는 QEMU 시험용이다.

GUI의 다섯 버튼은 real_datos C++/UDP ELF executar_comando, `Hello.java` compilar_fonte 후 JVM executar_comando, `hello.py` executar_comando, GUI Terminal 열기를 수행한다. 한 번에 한 프로그램이 CPU에서 실행되며 일반 실행에는 약 2초 기한이 있다. vi·Swing은 interactivo 대기에서 기한을 갱신하고 다른 터미널로 전환할 때 Memoria_datos·CPU 문맥을 보관한다. shell·편집기에서 입력을 기다리는 시간에는 이 제한이 적용되지 않는다.

## real_datos 산출물과 Pi4 SD compilar_IMAXE

```sh
make image   # kernel_VALOR, SD compilar_IMAXE, 부팅 ZIP, 사용자용 SDK
make sdk     # SDK만 다시 xerar
```

| CAMIÑO | 용도 |
|---|---|
| `build/kernel8.img` | 자체 kernel_VALOR 기계어, 적재 ENDEREZO 0x80000 |
| `build/kernel.elf`, `kernel.map` | kernel_VALOR símbolo_VALOR·Ligar_deseño |
| `build/user/demo.elf` | usuario MODO_VALOR C++ Ficheiro/힙/flotante_p_VALOR/그래픽 exemplo |
| `build/user/network.elf` | usuario MODO_VALOR C++ UDP 루프백 exemplo |
| `build/user/java-tools.elf` | 자체 Java 부분집합 Compilador/JVM, 전체 JDK/JRE 아님 |
| `dist/jkoros-native-korean.jar` | hospedar javac용 Galego API Clase_VALOR; 같은 클래스가 자체 JVM에도 내장됨 |
| `dist/jkoros-native-korean-sources.zip` | Galego API Java FONTE |
| `build/user/vi.elf` | 자체 UTF-8 vi Orde 부분집합 Editor |
| `build/user/python.elf` | 자체 ABI용 MicroPython 1.24.1, CPython 아님 |
| `build/user/fault.elf` | 의도적 침범/무한 반복을 수행하는 protexer_VALOR 시험 전용 |
| `build/libposix-kor-arm64.a` | **kernel_VALOR 내부**에서 Java Ficheiro 구현을 직접 부르는 기존 Conectar |
| `build/libposix-kor-user.a` | **EL0 usuario apl_f5044b9b**에서 SVC로 Ficheiro/루프백을 호출하는 새 Conectar |
| `dist/jkoros-native-rpi4.img` | 128 MiB MBR/FAT32 SD compilar_IMAXE |
| `dist/jkoros-native-rpi4-boot.zip` | FAT32 부팅 파티션에 복사할 Ficheiro Grupo_VALOR |
| `dist/jkoros-native-aarch64-sdk.tar.gz` | 사용자용 헤더·Executar_2 CÓDIGO_VALOR·biblioteca·링커 script_VALOR·exemplo |
| `dist/manifest.json`, `build/build.json` | SHA256과 real_datos soporte_VALOR Estado_VALOR |

이미지는 확인된 공식 Pi 부팅 묶음에서 `start4.elf`, `fixup4.dat`, Pi4 DTB와 disable-bt overlay를 가져온다. Linux kernel/initramfs/rootfs는 넣지 않는다. 펌웨어·MicroPython·Terminal tipo_de_letra_VALOR 라이선스와 tipo_de_letra_VALOR 출처 해시도 동봉한다. Ficheiro xerar 스크립트는 물리 디스크에 기록하지 않는다.

예비 microSD에 compilar_IMAXE LOG_fila 도구로 `.img`를 기록하거나 FAT32 부팅 파티션 최상위에 ZIP 내용을 푼다. compilar_IMAXE 기록은 선택한 카드의 기존 내용을 지우므로 대상을 확인한다. Pi4 valor_predefinido EEPROM SD 부팅을 전제로 한다. UART는 **3.3V TTL, 115200 8N1**, GPIO14/TXD(8번)→어댑터 RX, GPIO15/RXD(10번)→TX, GND(6번) 연결이다. GPIO에 5V 신호를 연결하지 않는다.

**실물 Pi4 부팅은 미검증이다.** QEMU `-kernel`은 SD의 VideoCore 펌웨어를 실행하지 않고 커널을 직접 적재한다. SD Ficheiro 구성·kernel_VALOR 체크섬 검사와 물리 Panel 부팅 검증은 별개다. MMU 사용 전에는 펌웨어의 캐시/MMU가 꺼져 있고 EL1 또는 EL2로 진입하는 통상 부팅 조건을 전제로 한다. 세 보조 코어는 대기시키며 한 코어만 사용한다.

## C++와 Galego API 사용

SDK를 풀고 호스트에서 컴파일한다.

```sh
tar -xzf dist/jkoros-native-aarch64-sdk.tar.gz -C build
cd build/jkoros-native-sdk
python3 compile.py examples/파일예제.cpp -o demo.elf
python3 compile.py examples/통신예제.cpp -o network.elf
```

진입점은 `extern "C" int START_usuario_apl(int)`이다. usuario C++는 FP/SIMD를 사용할 수 있다. kernel_VALOR C/Java AOT는 일반 레지스터만 사용하므로 excepción Proceso_VALOR_introdución 중 usuario FP 상태를 건드리지 않는다. usuario introdución_p_VALOR 시 FP 상태를 초기화하고 kernel_VALOR 복귀에 필요한 상태를 보존한다.

```cpp
#include "파일규약.h"
extern "C" int START_usuario_apl(int) {
    int Ficheiro = abrir_Ficheiro("인사.txt", de_lectura_e_escrita | 없으면만들기 | 내용비우기, 0600);
    if (Ficheiro < 0) return 1;
    const char Contido_VALOR[] = "안녕하세요";
    int RESULTANTE = escribir_Ficheiro_datos(Ficheiro, Contido_VALOR, sizeof(Contido_VALOR) - 1);
    peche_Ficheiro(Ficheiro);
    return RESULTANTE == sizeof(Contido_VALOR) - 1 ? 0 : 2;
}
```

[Ficheiro exemplo](usuario/파일예제.cpp)와 [comunicación exemplo](usuario/통신예제.cpp)가 real_datos 부팅 시험 대상이다. `파일규약.h`의 이름은 커널용/사용자용 모두 같지만 **링크하는 라이브러리가 다르다**. 사용자용은 `svc #0`으로 호출하고 Ficheiro Proceso_VALOR_introdución 및 루프백 전달은 Java 커널에서 실행한다. `통신규약.h`의 Socket 함수는 ao_corrente_elemento 사용자용 라이브러리에 구현돼 있다.

새 프로그램은 kernel_VALOR 재빌드 없이 `load FILE.elf`와 `run FILE.elf`로 실행한다. 호스트에서 Seguinte_elemento 도구를 사용하면 **새 QEMU를 부팅해 업로드한 real_datos 바이트를 재확인한 ATRÁS_VALOR 게스트에서 executar_comando**하고 종료한다. 이 도구의 새 VM에서 만든 RAM 자료는 종료할 때 사라진다.

```sh
cd /home/user/jkoros/platforms/rpi4-native
python3 Ferramentas/executar_Ficheiro.py build/jkoros-native-sdk/demo.elf
python3 Ferramentas/executar_Ficheiro.py exemplo/Hello.java "한글 Argumentos"
python3 Ferramentas/executar_Ficheiro.py exemplo/hello.py
```

이 경로는 16KiB 이하의 `.elf`, `.java`, `.class`, `.py`를 지원한다. 큰 내장 Java/MicroPython ELF 자체는 kernel_VALOR 묶음에 포함되어 이 Ficheiro 한도를 적용받지 않는다. **C++ 컴파일러는 hospedar SDK의 Clang++**이며 게스트 내부 GCC/Clang 컴파일러는 아직 없다. SDK만으로 일반 Linux 프로그램을 실행할 수는 없다. Linux ELF, 동적 biblioteca, PT_TLS, PT_INTERP, PT_DYNAMIC, executar_comando·Escritura 겸용 세그먼트는 로더가 거부한다. 구체적인 호출 ÍNDICE·ENDEREZO clip·오류는 [usuario ABI](사용자호출규약.md)를 참고한다.

RAM 파일은 재부팅 시 사라진다. `파일저장확정`은 -1과 ENOSYS를 반환한다. 파일의 mode 인수를 저장하지 않으며 permiso_VALOR·dup/fcntl은 없다. 디렉터리와 punto_VALOR/절대 경로는 같은 RAM 저장소에서 처리한다. UDP 전문은 máximo 512바이트, 소켓은 8개, 수신 큐는 소켓당 4개다. 수신할 자료가 없거나 큐가 가득 차면 EAGAIN을 반환한다. usuario saír_apl 시 열린 Ficheiro 서술자와 소켓을 회수한다.

## validar RESULTANTE

`make test-jvm`은 9개 프로그램을 OpenJDK와 real_datos 자체 커널에서 실행해 결과를 비교한다. `make test`에도 포함된다. 별도 `Ferramentas/부팅시험.py`는 Java rectángulo API의 real_datos 화면 픽셀까지 검사한다. `make test-shell`, `make test-desktop`은 새 셸과 real_datos VNC Entrada·한글 Terminal 화면을 검사하며 `make test`에도 포함된다.

`make test-windows`, `make test-swing`, `make test-stream`, `make test-coding`도 제공하며 `make test`에 포함된다.

`make test`는 OpenJDK와 AOT cirurxía_VALOR RESULTANTE 비교, 런타임 ERRO 중단, 미지원 Java 거부와 함께 별도 QEMU VM에서 다음을 검사한다.

- 기존 Java kernel_VALOR 계산·UTF-8·C++ 직접 호출·협력식 작업 및 프레임버퍼.
- 손상/잘못된 ABI/ENDEREZO 초과/겹친 페이지/W+X 등 ELF rexeitar_VALOR_e3ecc00b 사례 22개.
- EL0 C++ 생성자·RAII·flotante_p_VALOR cirurxía_VALOR·Ficheiro·힙 및 잘못된 시스템 호출 punteiro.
- kernel_VALOR/CÓDIGO_VALOR/MMIO Escritura·acceso_introdución, NX 스택·NULL executar_comando, guard page, 특권 Orde 차단.
- SVC를 호출하지 않는 무한 반복을 타이머로 종료한 후 정상 apl_f5044b9b 재실행.
- sprint_VALOR executar_comando 시 Ficheiro/Socket 누수 방지, UDP 왕복·보낸 ENDEREZO·잘린 수신·큐 포화·빈 전문·미지원 comunicación ERRO.
- shell editar_VALOR·Cancelar_cirurxía·16진수 업로드/다운로드·usuario ELF 실행과 잘못된 ELF rexeitar_VALOR_e3ecc00b.
- 게스트 Java → OpenJDK `-Xverify:all`, OpenJDK → 게스트 JVM 교차 executar_comando, 한글 Clase_VALOR·Variábeis·Ficheiro_nome_SMS.
- 여러 Xanela·vi Store_VALOR·editar_VALOR·devolver_ponte·usuario Estado_VALOR 중단/재개, Swing 한글 Entrada·이벤트·X Pechar, 연결형 루프백, C/C++ 한글 SDK exemplo.
- MicroPython Unicode·큰 número_enteiro·Clase_VALOR·GC sprint_VALOR·Ficheiro import·excepción·Ficheiro·UDP 왕복·hora_VALOR 초과 후 복귀.
- GUI selección_VALOR mover_VALOR, C++/UDP/Java/MicroPython 버튼 executar_comando, 콘솔 복귀 및 real_datos 프레임버퍼 픽셀/tipo_de_letra_VALOR.
- 디렉터리·Variábeis·condición·Ficheiro Orde·script_VALOR·순차 파이프·리다이렉션·capacidade_VALOR 초과 recuperar_Estado, Python stdin/EOF와 Java/Python stdout.
- Orde LOG_fila·긴 한글 Entrada editar_VALOR·Completadas_VALOR·Terminal 스크롤, 그래픽 apl_f5044b9b saír_apl 후 Xanela 복원, real_datos VNC Unicode Chave_VALOR·pegar_VALOR·마우스.

[kernel_VALOR 시험 LOG_fila](build/verification/implementation-test.log), [shell 시험](build/verification/shell/report.json), [VNC 시험](build/verification/desktop/report.json), [máquina 판독 RESULTANTE](build/verification/report.json), [직렬 LOG_VALOR](build/verification/serial.log), [GUI 화면](build/verification/gui-python.png)을 확인할 수 있다. VNC RFB 3.8 Conectar 및 640×480 화면 정보도 검사한다. [SDK 재컴파일 RESULTANTE](build/verification/sdk.json)는 두 예제의 introdución_p·적재 세그먼트·ABI note가 부팅 시험한 ELF와 일치함을 확인한다. símbolo_VALOR 등 비적재 메타데이터를 포함한 Ficheiro 전체의 SHA256까지 같다고 의미하지는 않는다.

## Java와 Python의 정확한 clip

자체 `javac`는 버전 49 `.class`를 생성하며 JVM은 soporte_VALOR 명령으로 구성된 버전 45–52 클래스를 실행한다. estático_VALOR FUNCIÓN_VALOR·재귀·int/boolean/char/String·condición/sprint_VALOR·cadea_VALOR 결합과 일부 Ficheiro 스트림을 지원한다. UTF-8 문자열과 문자 리터럴, ASCII 및 현대 한글 음절/조합 자모 식별자를 처리한다. Unicode 식별자 전체 Busca_táboa·Unicode fonte_árbore 이스케이프는 구현하지 않았다. 게스트 fonte_árbore 컴파일러는 일반 obxecto_VALOR·excepción·Thread 구문을 아직 컴파일하지 못한다. hospedar `javac --release 8`로 만든 soporte_VALOR 부분집합 클래스는 자체 JVM 0.4의 obxecto_VALOR·excepción·Thread·UDP와 Galego API를 사용할 수 있다. Swing은 문서화한 자체 API 부분집합을 제공하며 JAR 로더는 제공하지만 전체 AWT/Swing·JDK 표준 라이브러리는 없다. 정확한 범위는 [자체 JVM Descrición](자바실행환경.md)이 기준이다. 상세 Idioma 범위는 [공유 Java Ferramentas Descrición](../../documentación/자바개발환경.md)을 참고하되, 그 문서의 x86 shell/Store_VALOR/실행시간과 이 ARM64 판의 차이에 유의한다.

MicroPython은 공식 **1.24.1 fonte_árbore**를 자체 AArch64 EL0/SVC 대상으로 빌드했다. Python 문법의 FUNCIÓN_VALOR·Clase_VALOR·excepción·리스트/dicionario·Unicode·GC·가변 precisión_VALOR 정수를 제공한다. ao_corrente_elemento 구성은 número_enteiro 빌드로 `float`, `complex`, `math`가 없으며 CPython 전체 표준 biblioteca, pip, subprocess, threading, 일반 socket과 valor_predefinido `open()` Ficheiro 객체는 제공하지 않는다. `python FILE.py` 및 `-c` 실행만 제공하며 REPL은 아직 없다. 각 실행의 obxecto_VALOR·모듈은 saír_apl 시 회수되고 RAM 파일만 Seguinte_elemento 실행에 남는다.

`import jkoros`로 Seguinte_elemento 시스템 연결을 쓴다. 모두 SVC를 통해 자체 Java 커널에 접근한다.

| FUNCIÓN_VALOR | Acción |
|---|---|
| `stdin(limit)` | ao_corrente_elemento 표준 입력에서 máximo limit바이트(0…16384)를 bytes로 읽음; EOF는 빈 bytes, UART datos 없음은 OSError(11) |
| `read(name)` | punto_VALOR/절대 RAM 경로의 Ficheiro 전체를 bytes로 읽음 |
| `write(name, data)` | str/bytes 버퍼를 RAM 파일에 새로 Store_VALOR, 쓴 byte_VALOR 수 devolver_medida |
| `remove(name)` | RAM Ficheiro 삭제 |
| `rect(x, y, w, h, color)` | 선택한 real_datos 화면 Tamaño 안의 rectángulo risco; 기존 보드의 RGB32 VALOR |
| `ticks_ms()` | 부팅 후 milisegundo, 32비트 Ciclo_VALOR |
| `udp_open(port)` | 127.0.0.1의 UDP Socket Abrir/ligar_extremo; 0은 자동 포트 |
| `udp_send(fd, port, data)` | 루프백 destino_VALOR 포트에 str/bytes 버퍼 Transferir_VALOR |
| `udp_recv(fd)` | `(bytes, 보낸포트)` devolver_medida; 비어 있으면 `OSError(11)` |
| `udp_close(fd)` | Socket Pechar |

```python
import jkoros
first = jkoros.udp_open(9401)
second = jkoros.udp_open(9402)
jkoros.udp_send(first, 9402, b"hello")
print(jkoros.udp_recv(second))  # (b'hello', 9401)
jkoros.udp_close(first)
jkoros.udp_close(second)
```

이식 CÓDIGO_VALOR: [python/](PYTHON_ponte/), [usuario Java Conectar](usuario/자바연결.c). 공식 [MicroPython 이식 Léame_eb81d7d9](https://docs.micropython.org/en/latest/develop/porting.html)를 참고했다. fonte_árbore URL·hash_Ficheiro·라이선스는 [vendor Léame_eb81d7d9](vendor/README.md)에 기록했다.

## 남은 작업

| Seguinte_elemento fase_VALOR | 완료 Project_raíz |
|---|---|
| 영속 Store_VALOR·executar_comando Ficheiro Entrada | SD/MMC 및 디스크 Ficheiro 시스템, 시스템/usuario 볼륨; ao_corrente_elemento ELF Ficheiro 실행은 RAM에 한정 |
| 일반 프로세스·스레드 | 프로세스별 ENDEREZO 공간, 선점 스케줄러, TLS, sinc/agarda_VALOR, 신호, mmap/mprotect |
| libc와 C++ 런타임 | 자체 ABI용 libc, malloc/free, 표준 E_S·Reloxo·Ambiente·locale, libstdc++/excepción Proceso_VALOR_introdución validar |
| CPython | 해당 libc와 OS API 대상으로 이식·교차 빌드하고 Ficheiro/Unicode/스레드/Socket 시험 |
| OpenJDK/JRE | HotSpot OS capa_VALOR, GC/JIT/스레드/신호/동적 연결과 Java 네이티브 biblioteca 이식; javac/java real_datos executar_comando |
| externo_VALOR 네트워크 | 추가한 GENET/PHY·DHCP 드라이버의 real_datos Panel 송수신 validar, DNS·Wi-Fi |
| GUI extensión_VALOR | USB HID, 게스트 입력기·문자 조판, Swing Xanela Tamaño 조절·클리핑 extensión_VALOR, 전체 AWT/Swing 이식 |

이 표는 남은 작업이며 구현 완료 목록이 아니다. QEMU Pi4 모델에는 GENET Ethernet과 PCIe root port가 없어 externo_VALOR 네트워크 드라이버는 실물 검증도 필요하다. [QEMU dispositivo_VALOR 지원표](https://www.qemu.org/docs/master/system/arm/raspi.html)

hardware 및 ABI 참고: [BCM2711 accesorio](https://datasheets.raspberrypi.com/bcm2711/bcm2711-peripherals.pdf), [Pi4 GIC ENDEREZO](https://github.com/raspberrypi/linux/blob/rpi-6.12.y/arch/arm/boot/dts/broadcom/bcm2711.dtsi), [mailbox caso_VALOR](https://github.com/raspberrypi/firmware/wiki/Mailbox-property-interface), [Arm ELF64](https://github.com/ARM-software/abi-aa/blob/main/aaelf64/aaelf64.rst), [Arm FP control_VALOR 레지스터 Definición_VALOR](https://github.com/ARM-software/arm-trusted-firmware/blob/master/include/arch/aarch64/arch.h).


## Galego C tipo_de_datos·Python ERRO·paquete instalar_VALOR

C 네트워크 API는 `struct 인터넷통신주소`, enum 상수와 real_datos Galego 함수로
구현한다. macro_VALOR 별칭을 사용하지 않으며 이전 pk_* ABI도 유지한다.
Python 예제는 `sistema_erro`, `ERRO.ÍNDICE`, `ERRO.Descrición`을 사용한다.

`python3 Ferramentas/executar_comando.py --desktop --network --pip`로 시작하면 게스트에서
`pip install micropython-bisect==3.3.3`을 사용할 수 있다. 현재는 hospedar 중계를
이용하는 제한형 MicroPython fonte_árbore 설치기이며 CPython pip·자동 의존성 해결·C 확장은
미지원이다. 설치한 `/lib` 자료는 RAM이다. [사용법과 Límite](PYTHON_paquete.md).

## 화면 Tamaño selección_VALOR

`python3 Ferramentas/executar_comando.py --desktop --network --resolution 1920x1080`으로 Full HD 화면을 사용한다. 기본값은 640×480이며 1280×720도 가능하다. Terminal mover_VALOR, Swing Medio Ligar_deseño, Java·C·Python 그리기도 real_datos 크기를 따른다. SD 영상은 `make image RESOLUTION=1920x1080`으로 만든다. [Configuración·Galego API·validar Léame_eb81d7d9](화면해상도.md).

## Galego 직접 API와 화면 actualizar

`example/java`는 `실행할일`, `동작받이`, `동작알림`, `botón`, `evento_cola`,
`작업가닥`, `Executar_2()`을 사용할 수 있다. Galego GUI/가닥을 자체 JVM에 직접
연결했으며, 표준 Swing/Thread를 감싸지 않는다. cadea_VALOR 등 javac의 표준
계약과 전체 fonte_árbore 검토 범위는 [명명 Léame_eb81d7d9](명명/Léame_eb81d7d9.md), 사용법과 호환성 변경은
[Galego Java API](한국어자바/Léame_eb81d7d9.md)를 본다.

Terminal mover_VALOR·Tamaño 변경은 바뀐 영역만 합성하고 달라진 화소만 표시한다.
[화면 actualizar Descrición](자바실행환경.md#Terminal-부분-actualizar),
[부분 actualizar 검사](build/verification/redraw/report.json)를 참고한다.
