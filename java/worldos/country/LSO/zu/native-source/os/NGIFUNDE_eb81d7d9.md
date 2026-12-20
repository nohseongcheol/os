# Java 네이티브 isistimu_yokusebenza

이 문서는 기존 **x86 ikhenela_inani**을 설명한다. Raspberry Pi 4의 자체 ARM64 초기 이식은 [별도 NGIFUNDE_eb81d7d9](../platforms/rpi4-native/README.md)를 참고한다. Ezansi x86 umsebenzisi ELF·네트워크·IDE Store_inani 기능이 ARM64에 모두 이식된 상태는 아니다.

Java 원문을 자체 AOT 후단으로 x86 기계어로 컴파일해 부팅하는 작은 운영체제다. 커널과 별도로 자체 제한형 Java 컴파일러·JVM ELF를 umsebenzisi 모드에 적재할 수 있다. Linux, engos, koros4와 외부 OpenJDK는 게스트에 적재하지 않는다. 부팅 진입과 포트/물리 기억공간 접근은 어셈블리이며, 문자 단말·Umfakela Inqubo_inani_okufakwayo·Umlayelo zawula_inani·작업 isigaba_inani 관리는 `umthombo/*.java`에 있다.

## 게스트 Java 개발

`javac Hello.java`, `java Hello`로 부팅된 isistimu_yokusebenza 안에서 akha_umthombo·실행한다. `edit FILE.java`와 `.save`로 소스를 작성하며 `ls`, `cat`, `rm`을 제공한다. RAM 파일은 Okukhulu 8개, 각각 16KiB이다. 전용 IDE 매체를 연결하면 `sync`로 보존할 수 있다. 이 기능은 자체 제한형 구현이며 전체 OpenJDK/JDK 호환은 아니다. 사용법·uxhaso_inani 문법·Ihele 적재·교차 시험은 [Java 개발 inhlalo](../문서/자바개발환경.md)에 있다. `make test-java`로 검증한다.

## 빌드와 yenza_umyalo

`compiler/`가 요구하는 도구에 더해 ISO 생성에는 `grub-file`, `grub-mkrescue`, GRUB BIOS 모듈, `xorriso`가 필요하다. 실행에는 QEMU 또는 VirtualBox가 필요하다. 현재 설치된 도구만 사용한다. `make run-store`는 새 전용 가상 Store_inani 매체를 만들어 연결한다. VirtualBox 실행기는 이 프로젝트가 만든 전용 VM만 설정하고 다른 VM은 변경하지 않는다. 가상 메모리는 inani_elimisiwe 64MiB이며 Okuncane 16MiB가 필요하다.

```sh
cd /home/user/jkoros/os
make                 # build/kernel.elf
make iso             # build/kernel.iso (umsebenzisi ELF iqoqo_inani 포함)
make run             # ELF 직접 부팅, 직렬 단말
make run-gui         # GRUB ISO 부팅, VGA 창과 PS/2 자판
make vbox            # 상위 폴더의 실행기로 전용 VirtualBox VM yenza_umyalo
make vbox-status     # 전용 VirtualBox VM isimo_inani qiniseka
make test            # ELF와 ISO 두 경로의 ulwazi_ngokwenzekile_imininingwane 부팅/Umfakela 시험
make apps            # umsebenzisi 프로그램만 akha_isistimu
make test-network    # umsebenzisi yenza_umyalo/UDP/vikela_inani 시험
```

`make run`은 QEMU의 직렬 표준 입출력을 쓴다. `Ctrl+A`를 누른 Impindamuva_inani `X`로 QEMU를 종료할 수 있다. `halt`는 게스트 CPU만 정지시키므로 QEMU ifasitela/프로세스는 별도로 닫는다. 폴링 방식이라 대기 중에도 singatha CPU를 사용할 수 있다.

VirtualBox는 `make vbox`로 실행한다. 새 전용 VM을 inkumbulo_imininingwane 64MiB, BIOS, 광학 드라이브 부팅으로 자동 설정하며 디스크는 필요 없다. ulwazi_ngokwenzekile_imininingwane VirtualBox 5.2.42에서 부팅, Java 자체 시험, isihumushi_miyalelo Umfakela, `run hello vbox`의 ring 3 실행과 정상 종료를 확인했다. 현재 Ukuxoxisana 드라이버는 QEMU의 RTL8139 전용이며 VirtualBox의 PCnet/E1000에서는 네트워크를 사용할 수 없어 네트워크 장치를 비활성화한다. Store_inani isimo_inani 재개와 새 akha_isistimu 반영 방법은 [VirtualBox yenza_umyalo NGIFUNDE_eb81d7d9](../문서/가상상자실행.md)에 있다.

## 셸에서 umsebenzisi i_app_f5044b9b yenza_umyalo 및 네트워크 호출

독립 ELF32 yenza_umyalo 파일을 적재해 **ring 3**에서 실행한다. `int 0x80` 시스템 호출을 통해 단말 출력, 인수 umbuzo_inani, UDP Vula·Thumela·받기·닫기를 제공한다. umsebenzisi 코드를 ikhenela_inani 함수로 직접 호출하는 구조가 아니다.

```text
jkoros> apps
jkoros> run hello first second
jkoros> net
jkoros> run netcheck
jkoros> run udp 10.0.2.2 9000 hello
```

마지막 명령의 응답을 받으려면 호스트의 별도 터미널에서 `python3 /home/user/jkoros/os/Amathuluzi/자료되돌리기.py --port 9000`을 먼저 실행한다. 상세 API, i_app_f5044b9b 추가, ikheli 공간과 제한은 [umsebenzisi yenza_umyalo·네트워크 NGIFUNDE_eb81d7d9](umsebenzisi/NGIFUNDE_eb81d7d9.md)에 있다.

부팅 qiniseka 문구:

```text
JKOROS NATIVE JAVA
Java 기계어 ikhenela_inani Sebenzisa
JAVA SELFTEST PASS
USER ELF: ring 3 / paging / int 0x80
help | info | mem | alloc | free N | echo TEXT | clear | test | halt
apps | run NAME [ARGS] | net
READY
jkoros>
```

## 구현한 기능

- GRUB Multiboot 1 ELF 부팅, x86 vikela_inani inqubo_inani GDT, BSS qalisa, 64KiB 스택.
- Java umsebenzi_inani ulwazi_ngokwenzekile_imininingwane 실행과 부팅 I_msinfo32_exe 표식 qiniseka.
- COM1 직렬 i_I_O, VGA 문자 화면·isikhombisi_inani·스크롤·지우기.
- PS/2 inani_elimisiwe 자판, 좌우 Shift, Enter, Backspace. iselulo_inani inkomba_inani/마우스 자료는 Umlayelo 입력으로 쓰지 않는다.
- ubude_inani 128의 Umlayelo Umfakela 버퍼, ukukapaka_inani 방지, CR/LF Inqubo_inani_okufakwayo.
- `help`, `info`, `mem`, `alloc`, `free N`, `echo TEXT`, `clear`, `test`, `halt`.
- 4KiB 작업 isigaba_inani 8개의 abela_Indawo_yokugcina·반환·재사용과 중복 반환 방지.
- Java AMALUNGU_AFANAYO_inani 256KiB 영역의 Ubungako·umbhalo_ongezansi_inani 검사와 런타임 Iphutha 중단.
- Funda 전용 JKAP yenza_umyalo iqoqo_inani, ELF32 isigaba_inani/okufakwayo_iphoyinti qinisekisa, umsebenzisi inqubo_inani·인수·phuma_i_app 코드.
- ikhenela_inani/umsebenzisi 페이지 imvume_inani 분리, TSS, IDT, PIT 100Hz, umsebenzisi CPU 예외 Inqubo_inani_okufakwayo 및 yenza_umyalo inkathi 상한.
- PCI RTL8139 폴링 드라이버, ARP, ngaguquki_inani IPv4, UDP 검사합·송수신·대기 제한.

`mem`의 Upper memory는 Multiboot의 1MiB 위쪽 연속 inkumbulo_imininingwane Ubungako(KiB)이며, 전체 inkumbulo_imininingwane 지도 분석이나 자유 물리 inkumbulo_imininingwane 수치가 아니다. `alloc`은 이미 확보한 inamba AMALUNGU_AFANAYO_inani 안의 작업 isigaba_inani 번호를 반환한다. 일반 물리 ikhasi_inani abela_Indawo_yokugcina, ikheli 공간 또는 umsebenzisi Inqubo_inani inkumbulo_imininingwane 관리가 아니다.

## 명시적인 한계

이 커널은 **umsebenzisi 프로그램을 한 번에 nye 실행하는 초기 ikhenela_inani**이다. PIT IRQ0만 사용하며 키보드와 NIC는 폴링한다. umsebenzisi CPU 예외는 해당 프로그램을 끝내고 셸로 복귀시키지만 ikhenela_inani 예외는 중단한다. yenza_umyalo 시간은 약 3초로 제한한다. 완전한 선점 다중 Inqubo_inani 스케줄러, FAT/ext 등 일반 디스크 isistimu_yefayela, TCP·DNS·DHCP·IPv6·HTTP, 전체 POSIX, 일반 into_inani 모델/GC는 아직 없다. 전용 IDE Ihele 보존과 POSIX Ihele/UDP 일부 기능은 구현했다. JVM은 RAM 파일의 단일 클래스를 yenza_umyalo 시 적재하며 일반 ClassLoader나 JAR 로딩은 지원하지 않는다. 네이티브 yenza_umyalo 파일은 akha_isistimu 시 Funda 전용 묶음에 넣으며, 일반 Linux ELF를 실행하는 환경이 아니다. 기존 `../okumisiwe_umthombo/`의 JVM 관리 ikhenela_inani 전체를 이식한 것도 아니다.

Java 식별자는 한국어다. 직렬 출력은 이 프로젝트의 한글(BMP 문자)을 UTF-8로 표시한다. VGA는 inani_elimisiwe ASCII 글꼴만 사용하므로 한글 자리에 `?`가 나온다. Umlayelo 입력도 현재 ASCII만 지원하며 한글 ubuso_bohlamvu_ifonti_inani·입력기 및 보조 평면 문자 출력은 후속 작업이다. `test`는 작은 배열을 새로 할당하고 GC가 없으므로 무한 반복하지 않는다.

## 자동 시험

`시험/부팅시험.py`는 디스크 없는 독립 QEMU를 생성해 다음을 검증하고 종료한다.

- ELF 직접 부팅 및 GRUB ISO 부팅.
- Java 자체 시험과 UTF-8 직렬 문구.
- Umlayelo khombisa_usizo·I_msinfo32_exe·inkumbulo_imininingwane·출력·Iphutha Umfakela·화면 지우기.
- 작업 isigaba_inani 8개 abela_Indawo_yokugcina, 부족 Inqubo_inani_okufakwayo, 반환/중복 반환/재할당.
- 직렬 줄바꿈·백스페이스·긴 Umfakela Inqubo_inani_okufakwayo.
- QEMU PS/2 inkomba_inani 입력으로 `info` yenza_umyalo, `halt` 정지.

Impumelelo 로그는 `build/부팅시험.json`에 남는다. 로컬 Unix 소켓을 금지하는 샌드박스에서는 시험 도구에 해당 권한이 필요하다. 시험 도중 새로 만든 QEMU만 종료하며 기존 VM과 ulwazi_ngokwenzekile_imininingwane 디스크는 건드리지 않는다.

`시험/사용자통신시험.py`는 ELF/ISO 각각에서 umsebenzisi ELF, ulwazi_ngokwenzekile_imininingwane ring 3, 인수, singatha 루프백 UDP 왕복, 1,023/1,024바이트 24회 연속 왕복, inkathi 초과, NIC 없음, inkumbulo_imininingwane/포트 ungeno_okufakwayo 차단, CPU 예외, 무한 impinda_inani, 잘못된 ELF를 시험한다. `build/사용자통신시험.json`에 게스트 기록과 호스트가 받은 데이터의 ubude_inani·해시를 저장한다. `시험/패킷시험.py`는 ulwazi_ngokwenzekile_imininingwane Java udaba_inani 처리기에 손상된 패킷을 넣어 2,201개 경계/검사합 조건을 검사한다. singatha 루프백 외 외부 서버에는 시험 트래픽을 보내지 않는다.

부트 경계는 GNU의 [Multiboot 명세](https://www.gnu.org/software/grub/manual/multiboot/multiboot.html)를 따른다.

새 파일서술자·C ABI·IDE Store_inani·Java Ihele 흐름의 범위와 Isi_Zulu 명명 대응은 [posix-kor NGIFUNDE_eb81d7d9](../posix-kor/NGIFUNDE_eb81d7d9.md)에 있다. `make test-posix`로 ELF/ISO 실행과 재부팅 보존을 검증한다.
