# Java 네이티브 operációs_rendszer

이 문서는 기존 **x86 kernel_ÉRTÉK**을 설명한다. Raspberry Pi 4의 saját ARM64 kiinduló_állapot 이식은 [별도 fontos_fájl_eb81d7d9](../platforms/rpi4-native/README.md)를 참고한다. Alulra x86 felhasználó ELF·네트워크·IDE tár_ÉRTÉK 기능이 ARM64에 모두 이식된 상태는 아니다.

Java 원문을 saját AOT 후단으로 x86 기계어로 컴파일해 부팅하는 작은 운영체제다. 커널과 별도로 saját 제한형 Java fordítóprogram·JVM ELF를 felhasználó 모드에 적재할 szám 있다. Linux, engos, koros4와 külső_ÉRTÉK OpenJDK는 게스트에 적재하지 않는다. 부팅 진입과 hardver_port/물리 Memória_régió 접근은 어셈블리이며, 문자 terminál·bevitel_ÉRTÉK folyamat_ÉRTÉK_bejegyzés·Parancs elemez_ÉRTÉK·작업 szakasz_ÉRTÉK 관리는 `FORRÁS/*.java`에 있다.

## 게스트 Java fejlesztés

`javac Hello.java`, `java Hello`로 부팅된 operációs_rendszer 안에서 épít_forrás·실행한다. `edit FILE.java`와 `.save`로 소스를 작성하며 `ls`, `cat`, `rm`을 제공한다. RAM 파일은 maximum 8개, 각각 16KiB이다. 전용 IDE 매체를 연결하면 `sync`로 보존할 szám 있다. 이 기능은 saját 제한형 구현이며 전체 OpenJDK/JDK 호환은 아니다. 사용법·támogat_ÉRTÉK 문법·Fájl 적재·교차 시험은 [Java fejlesztés környezet_5d36e09c](../Dokumentáció/Java_IDE.md)에 있다. `make test-java`로 검증한다.

## 빌드와 végrehajt_parancs

`compiler/`가 요구하는 도구에 더해 ISO 생성에는 `grub-file`, `grub-mkrescue`, GRUB BIOS modul_ÉRTÉK, `xorriso`가 필요하다. 실행에는 QEMU 또는 VirtualBox가 필요하다. aktuális_cikk 설치된 도구만 사용한다. `make run-store`는 새 전용 가상 tár_ÉRTÉK 매체를 만들어 연결한다. VirtualBox 실행기는 이 프로젝트가 만든 전용 VM만 설정하고 다른 VM은 변경하지 않는다. 가상 메모리는 alapértelmezett_érték 64MiB이며 Minimum 16MiB가 필요하다.

```sh
cd /home/user/jkoros/os
make                 # build/kernel.elf
make iso             # build/kernel.iso (felhasználó ELF Csoport_ÉRTÉK 포함)
make run             # ELF 직접 부팅, 직렬 terminál
make run-gui         # GRUB ISO 부팅, VGA 창과 PS/2 자판
make vbox            # 상위 폴더의 실행기로 전용 VirtualBox VM végrehajt_parancs
make vbox-status     # 전용 VirtualBox VM Állapot_ÉRTÉK igazol
make test            # ELF와 ISO 두 경로의 tényleges_adat 부팅/bevitel_ÉRTÉK Tesztek
make apps            # felhasználó 프로그램만 épít_Rendszer
make test-network    # felhasználó végrehajt_parancs/UDP/véd_ÉRTÉK Tesztek
```

`make run`은 QEMU의 직렬 표준 입출력을 쓴다. `Ctrl+A`를 누른 BACK_ÉRTÉK `X`로 QEMU를 종료할 szám 있다. `halt`는 게스트 CPU만 정지시키므로 QEMU Ablak/프로세스는 별도로 닫는다. 폴링 방식이라 várj_ÉRTÉK 중에도 gazda CPU를 사용할 szám 있다.

VirtualBox는 `make vbox`로 실행한다. 새 전용 VM을 Memória_adat 64MiB, BIOS, 광학 드라이브 부팅으로 자동 설정하며 디스크는 필요 없다. tényleges_adat VirtualBox 5.2.42에서 부팅, Java saját Tesztek, felület bevitel_ÉRTÉK, `run hello vbox`의 ring 3 실행과 informatikai_részleg_normál 종료를 확인했다. aktuális_cikk kommunikáció 드라이버는 QEMU의 RTL8139 전용이며 VirtualBox의 PCnet/E1000에서는 네트워크를 사용할 szám 없어 네트워크 장치를 비활성화한다. tár_ÉRTÉK Állapot_ÉRTÉK 재개와 새 épít_Rendszer 반영 방법은 [VirtualBox végrehajt_parancs fontos_fájl_eb81d7d9](../Dokumentáció/IndításVirtualBoxszal.md)에 있다.

## 셸에서 felhasználó app_f5044b9b végrehajt_parancs 및 네트워크 호출

독립 ELF32 végrehajt_parancs 파일을 적재해 **ring 3**에서 실행한다. `int 0x80` 시스템 호출을 통해 terminál Kimenet, Argumentumok lekérdez_ÉRTÉK, UDP Megnyitás·küld·fogad·닫기를 제공한다. felhasználó 코드를 kernel_ÉRTÉK 함수로 직접 호출하는 구조가 아니다.

```text
jkoros> apps
jkoros> run hello first second
jkoros> net
jkoros> run netcheck
jkoros> run udp 10.0.2.2 9000 hello
```

마지막 명령의 응답을 받으려면 호스트의 별도 터미널에서 `python3 /home/user/jkoros/os/Eszközök/visszhang_adat.py --port 9000`을 먼저 실행한다. 상세 API, app_f5044b9b hozzáfűz_bejegyzés, CÍM 공간과 제한은 [felhasználó végrehajt_parancs·네트워크 fontos_fájl_eb81d7d9](felhasználó/fontos_fájl_eb81d7d9.md)에 있다.

부팅 igazol 문구:

```text
JKOROS NATIVE JAVA
Java 기계어 kernel_ÉRTÉK Futtatás
JAVA SELFTEST PASS
USER ELF: ring 3 / paging / int 0x80
help | info | mem | alloc | free N | echo TEXT | clear | test | halt
apps | run NAME [ARGS] | net
READY
jkoros>
```

## 구현한 기능

- GRUB Multiboot 1 ELF 부팅, x86 véd_ÉRTÉK mód_ÉRTÉK GDT, BSS inicializál, 64KiB operandus_Sor.
- Java FÜGGVÉNY_ÉRTÉK tényleges_adat 실행과 부팅 msinfo32_exe jelölő_ÉRTÉK igazol.
- COM1 직렬 I_O, VGA 문자 képernyő·kurzor_ÉRTÉK·스크롤·töröl_bejegyzés.
- PS/2 alapértelmezett_érték 자판, 좌우 Shift, Enter, Backspace. bővítmény_ÉRTÉK Kulcs_ÉRTÉK/마우스 자료는 Parancs 입력으로 쓰지 않는다.
- hossz_ÉRTÉK 128의 Parancs bevitel_ÉRTÉK 버퍼, túlfolyás_ÉRTÉK 방지, CR/LF folyamat_ÉRTÉK_bejegyzés.
- `help`, `info`, `mem`, `alloc`, `free N`, `echo TEXT`, `clear`, `test`, `halt`.
- 4KiB 작업 szakasz_ÉRTÉK 8개의 kioszt_tár·visszaküld_KR·재사용과 중복 visszaküld_KR 방지.
- Java TÖMB_ÉRTÉK 256KiB 영역의 Méret·alsó_index_ÉRTÉK 검사와 런타임 HIBA 중단.
- Olvasás 전용 JKAP végrehajt_parancs Csoport_ÉRTÉK, ELF32 szakasz_ÉRTÉK/belépési_pont ellenőriz, felhasználó mód_ÉRTÉK·Argumentumok·kilép_app KÓD_ÉRTÉK.
- kernel_ÉRTÉK/felhasználó 페이지 engedély_ÉRTÉK 분리, TSS, IDT, PIT 100Hz, felhasználó CPU kivétel folyamat_ÉRTÉK_bejegyzés 및 végrehajt_parancs IDŐ_ÉRTÉK 상한.
- PCI RTL8139 폴링 드라이버, ARP, statikus_ÉRTÉK IPv4, UDP ellenőrzőösszeg·송수신·várj_ÉRTÉK Korlát.

`mem`의 Upper memory는 Multiboot의 1MiB 위쪽 연속 Memória_adat Méret(KiB)이며, 전체 Memória_adat 지도 분석이나 자유 물리 Memória_adat 수치가 아니다. `alloc`은 이미 확보한 egész_szám TÖMB_ÉRTÉK 안의 작업 szakasz_ÉRTÉK 번호를 반환한다. 일반 물리 lap_ÉRTÉK kioszt_tár, CÍM CÍM_régió 또는 felhasználó folyamat_ÉRTÉK Memória_adat 관리가 아니다.

## 명시적인 한계

이 커널은 **felhasználó 프로그램을 한 번에 egy 실행하는 kiinduló_állapot kernel_ÉRTÉK**이다. PIT IRQ0만 사용하며 키보드와 NIC는 폴링한다. felhasználó CPU 예외는 해당 프로그램을 끝내고 셸로 복귀시키지만 kernel_ÉRTÉK 예외는 중단한다. végrehajt_parancs 시간은 약 3초로 제한한다. 완전한 선점 다중 folyamat_ÉRTÉK 스케줄러, FAT/ext 등 일반 디스크 fájlrendszer, TCP·DNS·DHCP·IPv6·HTTP, 전체 POSIX, 일반 objektum_ÉRTÉK 모델/GC는 아직 없다. 전용 IDE Fájl 보존과 POSIX Fájl/UDP 일부 기능은 구현했다. JVM은 RAM 파일의 단일 클래스를 végrehajt_parancs 시 적재하며 일반 ClassLoader나 JAR 로딩은 지원하지 않는다. 네이티브 végrehajt_parancs 파일은 épít_Rendszer 시 Olvasás 전용 묶음에 넣으며, 일반 Linux ELF를 실행하는 환경이 아니다. 기존 `../örökség_forrás/`의 JVM 관리 kernel_ÉRTÉK 전체를 이식한 것도 아니다.

Java 식별자는 한국어다. 직렬 출력은 이 프로젝트의 한글(BMP 문자)을 UTF-8로 표시한다. VGA는 alapértelmezett_érték ASCII 글꼴만 사용하므로 한글 자리에 `?`가 나온다. Parancs 입력도 aktuális_cikk ASCII만 지원하며 한글 betűkészlet_ÉRTÉK·입력기 및 보조 평면 문자 출력은 후속 작업이다. `test`는 작은 배열을 새로 할당하고 GC가 없으므로 무한 반복하지 않는다.

## 자동 Tesztek

`Tesztek/부팅시험.py`는 디스크 없는 독립 QEMU를 생성해 다음을 검증하고 종료한다.

- ELF 직접 부팅 및 GRUB ISO 부팅.
- Java saját 시험과 UTF-8 직렬 문구.
- Parancs bemutató_súgó·msinfo32_exe·Memória_adat·Kimenet·HIBA bevitel_ÉRTÉK·képernyő töröl_bejegyzés.
- 작업 szakasz_ÉRTÉK 8개 kioszt_tár, 부족 folyamat_ÉRTÉK_bejegyzés, visszaküld_KR/중복 visszaküld_KR/재할당.
- 직렬 줄바꿈·백스페이스·긴 bevitel_ÉRTÉK folyamat_ÉRTÉK_bejegyzés.
- QEMU PS/2 Kulcs_ÉRTÉK 입력으로 `info` végrehajt_parancs, `halt` 정지.

eredmény 로그는 `build/부팅시험.json`에 남는다. 로컬 Unix 소켓을 금지하는 샌드박스에서는 Tesztek 도구에 해당 권한이 필요하다. Tesztek 도중 새로 만든 QEMU만 종료하며 기존 VM과 tényleges_adat 디스크는 건드리지 않는다.

`Tesztek/teszt_felhasználó_hálózat.py`는 ELF/ISO 각각에서 felhasználó ELF, tényleges_adat ring 3, Argumentumok, gazda 루프백 UDP 왕복, 1,023/1,024바이트 24회 연속 왕복, IDŐ_ÉRTÉK 초과, NIC 없음, Memória_adat/hardver_port hozzáfér_bejegyzés 차단, CPU kivétel, 무한 futam_ÉRTÉK, 잘못된 ELF를 시험한다. `build/teszt_felhasználó_hálózat.json`에 게스트 기록과 호스트가 받은 데이터의 hossz_ÉRTÉK·해시를 저장한다. `Tesztek/csomag_teszt.py`는 tényleges_adat Java szerződés_értéke 처리기에 손상된 패킷을 넣어 2,201개 határ_ÉRTÉK/ellenőrzőösszeg 조건을 검사한다. gazda 루프백 외 külső_ÉRTÉK 서버에는 Tesztek 트래픽을 보내지 않는다.

부트 경계는 GNU의 [Multiboot 명세](https://www.gnu.org/software/grub/manual/multiboot/multiboot.html)를 따른다.

새 파일서술자·C ABI·IDE tár_ÉRTÉK·Java Fájl 흐름의 범위와 magyar 명명 대응은 [posix-kor fontos_fájl_eb81d7d9](../posix-kor/fontos_fájl_eb81d7d9.md)에 있다. `make test-posix`로 ELF/ISO 실행과 재부팅 보존을 검증한다.
