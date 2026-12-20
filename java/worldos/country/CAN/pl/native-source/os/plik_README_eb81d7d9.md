# Java 네이티브 system_operacyjny

이 문서는 기존 **x86 jądro_WARTOŚĆ**을 설명한다. Raspberry Pi 4의 własny ARM64 stan_początkowy 이식은 [별도 plik_README_eb81d7d9](../platforms/rpi4-native/README.md)를 참고한다. Do_dołu x86 przestrzeń_użytkownika ELF·네트워크·IDE Store_WARTOŚĆ 기능이 ARM64에 모두 이식된 상태는 아니다.

Java 원문을 własny AOT 후단으로 x86 기계어로 컴파일해 부팅하는 작은 운영체제다. 커널과 별도로 własny 제한형 Java kompilator·JVM ELF를 przestrzeń_użytkownika 모드에 적재할 identyfikator 있다. Linux, engos, koros4와 zewnętrzny_WARTOŚĆ OpenJDK는 게스트에 적재하지 않는다. rozruch_maszyny 진입과 sprzęt_port/물리 Pamięć_region 접근은 어셈블리이며, 문자 terminal·wejście_WARTOŚĆ Proces_WARTOŚĆ_wpis·polecenie analizować_WARTOŚĆ·작업 obszar_WARTOŚĆ_366e0bfa 관리는 `plik_źródłowy/*.java`에 있다.

## 게스트 Java materiał_pochodny

`javac Hello.java`, `java Hello`로 부팅된 system_operacyjny 안에서 kompilować_źródło·실행한다. `edit FILE.java`와 `.save`로 소스를 작성하며 `ls`, `cat`, `rm`을 제공한다. RAM 파일은 maksimum 8개, 각각 16KiB이다. 전용 IDE 매체를 연결하면 `sync`로 보존할 identyfikator 있다. 이 기능은 własny 제한형 구현이며 전체 OpenJDK/JDK 호환은 아니다. 사용법·wsparcie_WARTOŚĆ 문법·nazwa_pliku 적재·교차 시험은 [Java materiał_pochodny środowisko](../Dokumentacja/IDE_Java.md)에 있다. `make test-java`로 검증한다.

## 빌드와 Wykonaj_polecenie

`compiler/`가 요구하는 도구에 더해 ISO 생성에는 `grub-file`, `grub-mkrescue`, GRUB BIOS moduł_WARTOŚĆ, `xorriso`가 필요하다. 실행에는 QEMU 또는 VirtualBox가 필요하다. bieżący_towar 설치된 도구만 사용한다. `make run-store`는 새 전용 가상 Store_WARTOŚĆ 매체를 만들어 연결한다. VirtualBox 실행기는 이 프로젝트가 만든 전용 VM만 설정하고 다른 VM은 변경하지 않는다. 가상 메모리는 wartość_domyślna 64MiB이며 minimum 16MiB가 필요하다.

```sh
cd /home/user/jkoros/os
make                 # build/kernel.elf
make iso             # build/kernel.iso (przestrzeń_użytkownika ELF grupa_WARTOŚĆ deklaracje)
make run             # ELF 직접 rozruch_maszyny, 직렬 terminal
make run-gui         # GRUB ISO rozruch_maszyny, VGA 창과 PS/2 자판
make vbox            # 상위 폴더의 실행기로 전용 VirtualBox VM Wykonaj_polecenie
make vbox-status     # 전용 VirtualBox VM Stan_WARTOŚĆ 확인
make test            # ELF와 ISO 두 경로의 rzeczywisty_dane rozruch_maszyny/wejście_WARTOŚĆ testy
make apps            # przestrzeń_użytkownika 프로그램만 BLD_System
make test-network    # przestrzeń_użytkownika Wykonaj_polecenie/UDP/chronić_WARTOŚĆ testy
```

`make run`은 QEMU의 직렬 표준 입출력을 쓴다. `Ctrl+A`를 누른 BACK_WARTOŚĆ `X`로 QEMU를 종료할 identyfikator 있다. `halt`는 게스트 CPU만 정지시키므로 QEMU Okno/프로세스는 별도로 닫는다. 폴링 방식이라 chwileczkę_WARTOŚĆ 중에도 host CPU를 사용할 identyfikator 있다.

VirtualBox는 `make vbox`로 실행한다. 새 전용 VM을 Pamięć_dane 64MiB, BIOS, 광학 드라이브 부팅으로 자동 설정하며 디스크는 필요 없다. rzeczywisty_dane VirtualBox 5.2.42에서 rozruch_maszyny, Java własny testy, powłoka wejście_WARTOŚĆ, `run hello vbox`의 ring 3 실행과 systemy_informacyjne_zwykła 종료를 확인했다. bieżący_towar komunikacja 드라이버는 QEMU의 RTL8139 전용이며 VirtualBox의 PCnet/E1000에서는 네트워크를 사용할 identyfikator 없어 네트워크 장치를 비활성화한다. Store_WARTOŚĆ Stan_WARTOŚĆ 재개와 새 BLD_System 반영 방법은 [VirtualBox Wykonaj_polecenie plik_README_eb81d7d9](../Dokumentacja/UruchamianiePrzezVirtualBox.md)에 있다.

## 셸에서 przestrzeń_użytkownika program_f5044b9b Wykonaj_polecenie 및 네트워크 호출

독립 ELF32 Wykonaj_polecenie 파일을 적재해 **ring 3**에서 실행한다. `int 0x80` 시스템 호출을 통해 terminal pozycja_wyjścia, argumenty zapytanie_WARTOŚĆ, UDP Otwórz·wysłać·odbierać·닫기를 제공한다. przestrzeń_użytkownika 코드를 jądro_WARTOŚĆ 함수로 직접 호출하는 구조가 아니다.

```text
jkoros> apps
jkoros> run hello first second
jkoros> net
jkoros> run netcheck
jkoros> run udp 10.0.2.2 9000 hello
```

마지막 명령의 응답을 받으려면 호스트의 별도 터미널에서 `python3 /home/user/jkoros/os/narzędzia/echo_dane.py --port 9000`을 먼저 실행한다. 상세 API, program_f5044b9b dołączać_wpis, Adres 공간과 제한은 [przestrzeń_użytkownika Wykonaj_polecenie·네트워크 plik_README_eb81d7d9](przestrzeń_użytkownika/plik_README_eb81d7d9.md)에 있다.

rozruch_maszyny 확인 문구:

```text
JKOROS NATIVE JAVA
Java 기계어 jądro_WARTOŚĆ Uruchom_2
JAVA SELFTEST PASS
USER ELF: ring 3 / paging / int 0x80
help | info | mem | alloc | free N | echo TEXT | clear | test | halt
apps | run NAME [ARGS] | net
READY
jkoros>
```

## 구현한 기능

- GRUB Multiboot 1 ELF rozruch_maszyny, x86 chronić_WARTOŚĆ tryb_WARTOŚĆ GDT, BSS inicjuj, 64KiB operand_Stos.
- Java FUNKCJA_WARTOŚĆ rzeczywisty_dane 실행과 rozruch_maszyny msinfo32_exe pisak_WARTOŚĆ 확인.
- COM1 직렬 We_Wy, VGA 문자 ekran·kursor_WARTOŚĆ·스크롤·usunąć_wpis.
- PS/2 wartość_domyślna 자판, 좌우 Shift, Enter, Backspace. rozszerzenie_WARTOŚĆ Klucz_WARTOŚĆ/마우스 자료는 polecenie 입력으로 쓰지 않는다.
- długość_WARTOŚĆ 128의 polecenie wejście_WARTOŚĆ 버퍼, przepełnienie_WARTOŚĆ 방지, CR/LF Proces_WARTOŚĆ_wpis.
- `help`, `info`, `mem`, `alloc`, `free N`, `echo TEXT`, `clear`, `test`, `halt`.
- 4KiB 작업 obszar_WARTOŚĆ_366e0bfa 8개의 przydzielić_Pamięć·Zwrot_KR·재사용과 중복 Zwrot_KR 방지.
- Java TABLICA_WARTOŚĆ 256KiB 영역의 Rozmiar·indeks_dolny_WARTOŚĆ 검사와 런타임 błąd 중단.
- Odczyt 전용 JKAP Wykonaj_polecenie grupa_WARTOŚĆ, ELF32 obszar_WARTOŚĆ_366e0bfa/punkt_wejścia walidować, przestrzeń_użytkownika tryb_WARTOŚĆ·argumenty·wyjść_program KOD_WARTOŚĆ.
- jądro_WARTOŚĆ/przestrzeń_użytkownika 페이지 pozwolenie_WARTOŚĆ 분리, TSS, IDT, PIT 100Hz, przestrzeń_użytkownika CPU wyjątek Proces_WARTOŚĆ_wpis 및 Wykonaj_polecenie wartość_czasu 상한.
- PCI RTL8139 폴링 드라이버, ARP, statyczny_WARTOŚĆ IPv4, UDP suma_kontrolna·송수신·chwileczkę_WARTOŚĆ Ograniczenie.

`mem`의 Upper memory는 Multiboot의 1MiB 위쪽 연속 Pamięć_dane Rozmiar(KiB)이며, 전체 Pamięć_dane 지도 분석이나 자유 물리 Pamięć_dane 수치가 아니다. `alloc`은 이미 확보한 liczba_całkowita TABLICA_WARTOŚĆ 안의 작업 obszar_WARTOŚĆ_366e0bfa 번호를 반환한다. 일반 물리 strona_WARTOŚĆ przydzielić_Pamięć, Adres ADRES_region 또는 przestrzeń_użytkownika Proces_WARTOŚĆ Pamięć_dane 관리가 아니다.

## 명시적인 한계

이 커널은 **przestrzeń_użytkownika 프로그램을 한 번에 jeden 실행하는 stan_początkowy jądro_WARTOŚĆ**이다. PIT IRQ0만 사용하며 키보드와 NIC는 폴링한다. przestrzeń_użytkownika CPU 예외는 해당 프로그램을 끝내고 셸로 복귀시키지만 jądro_WARTOŚĆ 예외는 중단한다. Wykonaj_polecenie 시간은 약 3초로 제한한다. 완전한 선점 다중 Proces_WARTOŚĆ 스케줄러, FAT/ext 등 일반 디스크 system_plików, TCP·DNS·DHCP·IPv6·HTTP, 전체 POSIX, 일반 obiekt_WARTOŚĆ 모델/GC는 아직 없다. 전용 IDE nazwa_pliku 보존과 POSIX nazwa_pliku/UDP 일부 기능은 구현했다. JVM은 RAM 파일의 단일 클래스를 Wykonaj_polecenie 시 적재하며 일반 ClassLoader나 JAR 로딩은 지원하지 않는다. 네이티브 Wykonaj_polecenie 파일은 BLD_System 시 Odczyt 전용 묶음에 넣으며, 일반 Linux ELF를 실행하는 환경이 아니다. 기존 `../starsze_źródło/`의 JVM 관리 jądro_WARTOŚĆ 전체를 이식한 것도 아니다.

Java 식별자는 한국어다. 직렬 출력은 이 프로젝트의 한글(BMP 문자)을 UTF-8로 표시한다. VGA는 wartość_domyślna ASCII 글꼴만 사용하므로 한글 자리에 `?`가 나온다. polecenie 입력도 bieżący_towar ASCII만 지원하며 한글 czcionka_WARTOŚĆ·입력기 및 보조 평면 문자 출력은 후속 작업이다. `test`는 작은 배열을 새로 할당하고 GC가 없으므로 무한 반복하지 않는다.

## 자동 testy

`testy/부팅시험.py`는 디스크 없는 독립 QEMU를 생성해 다음을 검증하고 종료한다.

- ELF 직접 rozruch_maszyny 및 GRUB ISO rozruch_maszyny.
- Java własny 시험과 UTF-8 직렬 문구.
- polecenie pokaż_pomoc·msinfo32_exe·Pamięć_dane·pozycja_wyjścia·błąd wejście_WARTOŚĆ·ekran usunąć_wpis.
- 작업 obszar_WARTOŚĆ_366e0bfa 8개 przydzielić_Pamięć, 부족 Proces_WARTOŚĆ_wpis, Zwrot_KR/중복 Zwrot_KR/재할당.
- 직렬 줄바꿈·백스페이스·긴 wejście_WARTOŚĆ Proces_WARTOŚĆ_wpis.
- QEMU PS/2 Klucz_WARTOŚĆ 입력으로 `info` Wykonaj_polecenie, `halt` 정지.

powodzenie 로그는 `build/부팅시험.json`에 남는다. 로컬 Unix 소켓을 금지하는 샌드박스에서는 testy 도구에 해당 권한이 필요하다. testy 도중 새로 만든 QEMU만 종료하며 기존 VM과 rzeczywisty_dane 디스크는 건드리지 않는다.

`testy/test_użytkownik_sieć.py`는 ELF/ISO 각각에서 przestrzeń_użytkownika ELF, rzeczywisty_dane ring 3, argumenty, host 루프백 UDP 왕복, 1,023/1,024바이트 24회 연속 왕복, wartość_czasu 초과, NIC 없음, Pamięć_dane/sprzęt_port dostęp_wpis 차단, CPU wyjątek, 무한 iteracja_WARTOŚĆ, 잘못된 ELF를 시험한다. `build/test_użytkownik_sieć.json`에 게스트 기록과 호스트가 받은 데이터의 długość_WARTOŚĆ·해시를 저장한다. `testy/pakiet_test.py`는 rzeczywisty_dane Java wartość_kontraktu 처리기에 손상된 패킷을 넣어 2,201개 granica_WARTOŚĆ/suma_kontrolna 조건을 검사한다. host 루프백 외 zewnętrzny_WARTOŚĆ 서버에는 testy 트래픽을 보내지 않는다.

부트 경계는 GNU의 [Multiboot 명세](https://www.gnu.org/software/grub/manual/multiboot/multiboot.html)를 따른다.

새 Plik_deskryptor·C ABI·IDE Store_WARTOŚĆ·Java nazwa_pliku 흐름의 범위와 polski 명명 대응은 [posix-kor plik_README_eb81d7d9](../posix-kor/plik_README_eb81d7d9.md)에 있다. `make test-posix`로 ELF/ISO 실행과 재부팅 보존을 검증한다.
