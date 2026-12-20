# Java 네이티브 operativni_sistem

이 문서는 기존 **x86 jezgro_VALUE**을 설명한다. Raspberry Pi 4의 자체 ARM64 초기 이식은 [별도 Pročitaj_me_eb81d7d9](../platforms/rpi4-native/README.md)를 참고한다. Dno x86 korisnik ELF·네트워크·IDE Store_VALUE 기능이 ARM64에 모두 이식된 상태는 아니다.

Java 원문을 자체 AOT 후단으로 x86 기계어로 컴파일해 부팅하는 작은 운영체제다. 커널과 별도로 자체 제한형 Java 컴파일러·JVM ELF를 korisnik 모드에 적재할 수 있다. Linux, engos, koros4와 iz_eksternog_izvora_VALUE OpenJDK는 게스트에 적재하지 않는다. 부팅 진입과 hardver_port/물리 기억공간 접근은 어셈블리이며, 문자 단말·Ulaz proces_VALUE_unos·Naredba raščlanjivati_VALUE·작업 sekcija_VALUE 관리는 `IZVOR/*.java`에 있다.

## 게스트 Java 개발

`javac Hello.java`, `java Hello`로 부팅된 operativni_sistem 안에서 napraviti_izvor·실행한다. `edit FILE.java`와 `.save`로 소스를 작성하며 `ls`, `cat`, `rm`을 제공한다. RAM 파일은 Maksimum 8개, 각각 16KiB이다. 전용 IDE 매체를 연결하면 `sync`로 보존할 수 있다. 이 기능은 자체 제한형 구현이며 전체 OpenJDK/JDK 호환은 아니다. 사용법·Podrška_VALUE 문법·Fajl 적재·교차 시험은 [Java 개발 operativno_okruženje](../Dokumentacija/자바개발환경.md)에 있다. `make test-java`로 검증한다.

## 빌드와 Izvrši_komanda

`compiler/`가 요구하는 도구에 더해 ISO 생성에는 `grub-file`, `grub-mkrescue`, GRUB BIOS modul_VALUE, `xorriso`가 필요하다. 실행에는 QEMU 또는 VirtualBox가 필요하다. trenutno_stavka 설치된 도구만 사용한다. `make run-store`는 새 전용 가상 Store_VALUE 매체를 만들어 연결한다. VirtualBox 실행기는 이 프로젝트가 만든 전용 VM만 설정하고 다른 VM은 변경하지 않는다. 가상 메모리는 zadana_vrijednost 64MiB이며 Minimum 16MiB가 필요하다.

```sh
cd /home/user/jkoros/os
make                 # build/kernel.elf
make iso             # build/kernel.iso (korisnik ELF Grupa_VALUE 포함)
make run             # ELF 직접 부팅, 직렬 단말
make run-gui         # GRUB ISO 부팅, VGA 창과 PS/2 자판
make vbox            # 상위 폴더의 실행기로 전용 VirtualBox VM Izvrši_komanda
make vbox-status     # 전용 VirtualBox VM stanje_VALUE potvrditi
make test            # ELF와 ISO 두 경로의 stvaran_podaci 부팅/Ulaz 시험
make apps            # korisnik 프로그램만 verzija_sistem
make test-network    # korisnik Izvrši_komanda/UDP/zaštititi_VALUE 시험
```

`make run`은 QEMU의 직렬 표준 입출력을 쓴다. `Ctrl+A`를 누른 ZAD_VALUE `X`로 QEMU를 종료할 수 있다. `halt`는 게스트 CPU만 정지시키므로 QEMU prozor/프로세스는 별도로 닫는다. 폴링 방식이라 čekaj_VALUE 중에도 organizator CPU를 사용할 수 있다.

VirtualBox는 `make vbox`로 실행한다. 새 전용 VM을 Memorija_podaci 64MiB, BIOS, 광학 드라이브 부팅으로 자동 설정하며 디스크는 필요 없다. stvaran_podaci VirtualBox 5.2.42에서 부팅, Java 자체 시험, ljuska Ulaz, `run hello vbox`의 ring 3 실행과 정상 종료를 확인했다. trenutno_stavka Komunikacija 드라이버는 QEMU의 RTL8139 전용이며 VirtualBox의 PCnet/E1000에서는 네트워크를 사용할 수 없어 네트워크 장치를 비활성화한다. Store_VALUE stanje_VALUE 재개와 새 verzija_sistem 반영 방법은 [VirtualBox Izvrši_komanda Pročitaj_me_eb81d7d9](../Dokumentacija/가상상자실행.md)에 있다.

## 셸에서 korisnik program_f5044b9b Izvrši_komanda 및 네트워크 호출

독립 ELF32 Izvrši_komanda 파일을 적재해 **ring 3**에서 실행한다. `int 0x80` 시스템 호출을 통해 단말 Ispis, Argumenti upit_VALUE, UDP Otvori·poslati·받기·닫기를 제공한다. korisnik 코드를 jezgro_VALUE 함수로 직접 호출하는 구조가 아니다.

```text
jkoros> apps
jkoros> run hello first second
jkoros> net
jkoros> run netcheck
jkoros> run udp 10.0.2.2 9000 hello
```

마지막 명령의 응답을 받으려면 호스트의 별도 터미널에서 `python3 /home/user/jkoros/os/Alati/자료되돌리기.py --port 9000`을 먼저 실행한다. 상세 API, program_f5044b9b 추가, adresa 공간과 제한은 [korisnik Izvrši_komanda·네트워크 Pročitaj_me_eb81d7d9](korisnik/Pročitaj_me_eb81d7d9.md)에 있다.

부팅 potvrditi 문구:

```text
JKOROS NATIVE JAVA
Java 기계어 jezgro_VALUE Pokreni
JAVA SELFTEST PASS
USER ELF: ring 3 / paging / int 0x80
help | info | mem | alloc | free N | echo TEXT | clear | test | halt
apps | run NAME [ARGS] | net
READY
jkoros>
```

## 구현한 기능

- GRUB Multiboot 1 ELF 부팅, x86 zaštititi_VALUE mod_VALUE GDT, BSS inicijalizirati, 64KiB operand_snop.
- Java FUNCTION_VALUE stvaran_podaci 실행과 부팅 msinfo32_exe 표식 potvrditi.
- COM1 직렬 U_I, VGA 문자 Ekran·kursor_VALUE·스크롤·지우기.
- PS/2 zadana_vrijednost 자판, 좌우 Shift, Enter, Backspace. ekstenzija_VALUE ključ_VALUE/마우스 자료는 Naredba 입력으로 쓰지 않는다.
- dužina_VALUE 128의 Naredba Ulaz 버퍼, prelijevanje_VALUE 방지, CR/LF proces_VALUE_unos.
- `help`, `info`, `mem`, `alloc`, `free N`, `echo TEXT`, `clear`, `test`, `halt`.
- 4KiB 작업 sekcija_VALUE 8개의 dodijeliti_Pohrana·vratiti_mjera·재사용과 중복 vratiti_mjera 방지.
- Java niz_VALUE 256KiB 영역의 Veličina·indeks_VALUE 검사와 런타임 GRESKA 중단.
- Čitaj 전용 JKAP Izvrši_komanda Grupa_VALUE, ELF32 sekcija_VALUE/unos_p ovjeriti, korisnik mod_VALUE·Argumenti·izaći_program kod_VALUE.
- jezgro_VALUE/korisnik 페이지 dozvola_VALUE 분리, TSS, IDT, PIT 100Hz, korisnik CPU izuzetak proces_VALUE_unos 및 Izvrši_komanda TIME_VALUE 상한.
- PCI RTL8139 폴링 드라이버, ARP, statični_VALUE IPv4, UDP kontrolni_zbir·송수신·čekaj_VALUE 제한.

`mem`의 Upper memory는 Multiboot의 1MiB 위쪽 연속 Memorija_podaci Veličina(KiB)이며, 전체 Memorija_podaci 지도 분석이나 자유 물리 Memorija_podaci 수치가 아니다. `alloc`은 이미 확보한 cijeli_broj niz_VALUE 안의 작업 sekcija_VALUE 번호를 반환한다. 일반 물리 stranica_VALUE dodijeliti_Pohrana, adresa 공간 또는 korisnik proces_VALUE Memorija_podaci 관리가 아니다.

## 명시적인 한계

이 커널은 **korisnik 프로그램을 한 번에 jedan 실행하는 초기 jezgro_VALUE**이다. PIT IRQ0만 사용하며 키보드와 NIC는 폴링한다. korisnik CPU 예외는 해당 프로그램을 끝내고 셸로 복귀시키지만 jezgro_VALUE 예외는 중단한다. Izvrši_komanda 시간은 약 3초로 제한한다. 완전한 선점 다중 proces_VALUE 스케줄러, FAT/ext 등 일반 디스크 fajl_sistem, TCP·DNS·DHCP·IPv6·HTTP, 전체 POSIX, 일반 objekt_VALUE 모델/GC는 아직 없다. 전용 IDE Fajl 보존과 POSIX Fajl/UDP 일부 기능은 구현했다. JVM은 RAM 파일의 단일 클래스를 Izvrši_komanda 시 적재하며 일반 ClassLoader나 JAR 로딩은 지원하지 않는다. 네이티브 Izvrši_komanda 파일은 verzija_sistem 시 Čitaj 전용 묶음에 넣으며, 일반 Linux ELF를 실행하는 환경이 아니다. 기존 `../naslijeđe_izvor/`의 JVM 관리 jezgro_VALUE 전체를 이식한 것도 아니다.

Java 식별자는 한국어다. 직렬 출력은 이 프로젝트의 한글(BMP 문자)을 UTF-8로 표시한다. VGA는 zadana_vrijednost ASCII 글꼴만 사용하므로 한글 자리에 `?`가 나온다. Naredba 입력도 trenutno_stavka ASCII만 지원하며 한글 font_VALUE·입력기 및 보조 평면 문자 출력은 후속 작업이다. `test`는 작은 배열을 새로 할당하고 GC가 없으므로 무한 반복하지 않는다.

## 자동 시험

`시험/부팅시험.py`는 디스크 없는 독립 QEMU를 생성해 다음을 검증하고 종료한다.

- ELF 직접 부팅 및 GRUB ISO 부팅.
- Java 자체 시험과 UTF-8 직렬 문구.
- Naredba program_pomoć·msinfo32_exe·Memorija_podaci·Ispis·GRESKA Ulaz·Ekran 지우기.
- 작업 sekcija_VALUE 8개 dodijeliti_Pohrana, 부족 proces_VALUE_unos, vratiti_mjera/중복 vratiti_mjera/재할당.
- 직렬 줄바꿈·백스페이스·긴 Ulaz proces_VALUE_unos.
- QEMU PS/2 ključ_VALUE 입력으로 `info` Izvrši_komanda, `halt` 정지.

성공 로그는 `build/부팅시험.json`에 남는다. 로컬 Unix 소켓을 금지하는 샌드박스에서는 시험 도구에 해당 권한이 필요하다. 시험 도중 새로 만든 QEMU만 종료하며 기존 VM과 stvaran_podaci 디스크는 건드리지 않는다.

`시험/사용자통신시험.py`는 ELF/ISO 각각에서 korisnik ELF, stvaran_podaci ring 3, Argumenti, organizator 루프백 UDP 왕복, 1,023/1,024바이트 24회 연속 왕복, TIME_VALUE 초과, NIC 없음, Memorija_podaci/hardver_port pristup_unos 차단, CPU izuzetak, 무한 ponavljanje_VALUE, 잘못된 ELF를 시험한다. `build/사용자통신시험.json`에 게스트 기록과 호스트가 받은 데이터의 dužina_VALUE·해시를 저장한다. `시험/패킷시험.py`는 stvaran_podaci Java slučaj_VALUE 처리기에 손상된 패킷을 넣어 2,201개 경계/kontrolni_zbir 조건을 검사한다. organizator 루프백 외 iz_eksternog_izvora_VALUE 서버에는 시험 트래픽을 보내지 않는다.

부트 경계는 GNU의 [Multiboot 명세](https://www.gnu.org/software/grub/manual/multiboot/multiboot.html)를 따른다.

새 파일서술자·C ABI·IDE Store_VALUE·Java Fajl 흐름의 범위와 한국어 명명 대응은 [posix-kor Pročitaj_me_eb81d7d9](../posix-kor/Pročitaj_me_eb81d7d9.md)에 있다. `make test-posix`로 ELF/ISO 실행과 재부팅 보존을 검증한다.
