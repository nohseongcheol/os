# Raspodjela međuverzija_IMAGE potvrditi LOG_zapis

검증일: 2026-09-27 (Asia/Seoul)

cilj: `jkoros-rpi4-aarch64-349b52891a471c8e782da597`

이번 배포는 Raspberry Pi 4용 **ARM64 Linux 실행판**이다. 기존 vlastiti x86 커널을 ARM으로 이식한 결과가 아니다. stvaran_podaci Pi 보드는 연결되어 있지 않아 hardver 부팅 성공을 확인하지 못했다.

## 배포물

| Datoteka | Veličina(bajt_VALUE) | Opis |
|---|---:|---|
| `dist/jkoros-rpi4-system.img.gz` | 1,218,093,871 | Arhiva_VALUE 시스템 međuverzija_IMAGE; izdati_Pohrana 후 1,475,747,840 bajt_VALUE |
| `dist/jkoros-user.img.gz` | 18,761,147 | 빈 korisnik podaci međuverzija_IMAGE; izdati_Pohrana 후 4 GiB |
| `dist/openjdk25-jdk-linux-aarch64-musl.tar.gz` | 177,359,476 | 미리 컴파일된 ARM64 JDK |
| `dist/openjdk25-jre-linux-aarch64-musl.tar.gz` | 48,361,058 | ARM64 JRE |
| `dist/한국어자바.jar` | 10,563 | hrvatski 보조 API와 Java radni_prostor |

해시는 [SHA256SUMS](dist/SHA256SUMS)에 기록했다. 두 Arhiva_VALUE međuverzija_IMAGE 모두 끝까지 해제하여 원본 이미지의 SHA256과 일치함을 확인했다. [Arhiva_VALUE potvrditi LOG_zapis](build/verification/compression.json)

ARM64 게스트에서 직접 확인한 버전은 OpenJDK/Javac 25.0.4, Python 3.14.7, GCC 15.2.0이다. Pi 커널은 6.18.52-0-rpi, QEMU potvrditi 커널은 6.18.53-0-virt다. 서명 검증한 Alpine 패키지 501개로 구성했으며, [패키지 unos_Popis](dist/packages.lock.json)과 [원본 출처](dist/sources.lock.json)를 제공한다.

## 통과한 검사

| 검사 | stvaran_podaci provjeriti Sadržaj_VALUE | LOG_zapis |
|---|---|---|
| domaćin kompilator Testovi 19개 | 기존 AOT 회귀 Testovi, `.class` 직접 Unos, OpenJDK ELF program_pokretač, JAR 의존성, 상속·리플렉션·람다·스레드·리소스, PUTANJA pomicati_se_VALUE, kvar_VALUE 시 기존 Izlaz 보존 | [compiler-tests.log](build/compiler-tests.log) |
| Pi međuverzija_IMAGE 구조 | MBR 경계, FAT 부팅 파티션, Pi 펌웨어, ARM64 jezgra_sustava_VALUE, Pi 4 DTB, initramfs, SquashFS 및 raspršivanje_Datoteka | [image.json](build/verification/image.json) |
| ARM64 JDK/JRE | 아카이브 해시와 ELF 아키텍처 검사, 부팅 후 두 런타임의 stvaran_podaci Izvrši_naredba | [런타임 LOG_zapis](dist/java-runtimes.json), [seed.log](build/verification/seed.log) |
| 첫 부팅 | Čitaj 전용 시스템, Java Datoteka·UNICODE_VALUE·iznimka·objekt_VALUE·스레드·HTTP/TCP·dijete_VALUE 프로세스, Swing, CJK·아랍어·데바나가리 font_VALUE, Python Datoteka·스레드·Priključak·가상환경·pip, GCC pthread | [seed.log](build/verification/seed.log) |
| ARM64 Izvrši_naredba Datoteka generirati | 게스트의 javac/GCC로 Java 프로그램을 ELF 실행기로 묶고 JRE를 동봉; 유효한 JAVA_HOME 없이 Izvrši_naredba Uspješno | [seed.log](build/verification/seed.log) |
| 재부팅 복원 | korisnik podaci, `/etc` Postavke, `/usr/local/bin` program_f5044b9b, APK로 설치한 tree, pip 패키지, Datoteka 삭제 Podaci_o_sustavu, 소유권, sudo, Java Izvrši_naredba Datoteka 유지 | [restore.log](build/verification/restore.log) |
| odjel_informacijske_tehnologije_Izvan_mreže 홈 pomicati_se_VALUE | 기존 환경을 사용하지 않는 유지보수 부팅에서 `/user` 전체를 새 ext4 이미지에 `cp -a`로 instanca_VALUE | [migrate.log](build/verification/migrate.log) |
| pomicati_se_VALUE 후 부팅 | 새 podaci 이미지로 부팅하여 재부팅 복원 항목을 pokušati_ponovno_VALUE provjeriti | [migrated-restore.log](build/verification/migrated-restore.log) |
| 정상 Izlaz_program 및 podaci 무결성 | 일반 부팅 3회 모두 OverlayFS/podaci uređaj_VALUE Čitaj 전용 SWITCH_MODE Uspješno; 원본·복사본 ext4의 `e2fsck -fn` Izlaz_program kod_VALUE 0 | [원본 검사](build/verification/fsck-original.log), [복사본 검사](build/verification/fsck-migrated.log) |

네 SEQUENCE_VALUE 부팅은 모두 QEMU `virt`, ARM64 Cortex-A72 TCG, RAM 2 GiB, vCPU 2개 환경에서 Izlaz_program kod_VALUE 0으로 통과했다. [전체 부팅 결과와 LOG_VALUE raspršivanje_Datoteka](build/verification/boot.json)

QEMU 가상 NIC의 DHCP adresa 취득도 확인했다. HTTP/TCP 시험은 루프백 통신이며 vanjski_VALUE 인터넷이나 Pi Wi-Fi의 potvrditi 결과로 해석하면 안 된다. Swing은 Xvfb에서 실행했고, [Zaslon 캡처](build/verification/swing.png)에서 한글·일본어·아랍어·힌디어 문자열이 표시되는 것을 확인했다.

## 구현 범위와 남은 potvrditi

### QEMU 그래픽 Izvrši_naredba 보완

Terminal 전용 실행에서 `인사.java`가 Swing 창을 만들 때 발생한 `HeadlessException`을 해결하기 위해 `make run`과 `make run-console`을 추가했다. 그래픽 실행은 bochs 가상 GPU, USB 키보드·태블릿, Xorg, 로컬 VNC를 사용한다. QEMU 전용 initramfs가 필요한 드라이버를 기존 루트 파일시스템에서 로딩한다. Raspodjela 시스템 이미지와 base-id는 변경하지 않아 기존 korisnik podaci 이미지를 Nastavi 사용할 broj 있다.

stvaran_podaci Xorg/VNC 화면에서 hrvatski Java radni_prostor, Swing Testovi Prozor, 기존 이미지의 `인사.java` 창을 표시했다. VNC를 통한 USB 마우스 클릭과 키보드 입력이 Swing 이벤트로 전달되는 것도 확인했다. Izlaz_program 시 시스템 OverlayFS와 podaci 파일시스템의 Čitaj 전용 전환을 확인했다. 이번 시험은 Xvfb를 사용하지 않는다.

- [그래픽 Testovi REZULTAT](build/verification/desktop.json)
- [그래픽 Testovi LOG_VALUE](build/verification/desktop.log)
- [키보드·마우스 Testovi Zaslon](build/verification/desktop-input.png)
- [인사 Primjeri Zaslon](build/verification/desktop-greeting.png)
- [수정한 Primjeri 원문의 Zaslon 없는 Izvrši_naredba REZULTAT](build/verification/headless-example.log)

IZVOR 예제에는 `GraphicsEnvironment.isHeadless()` 분기를 추가했다. 화면이 없는 환경에서는 Datoteka·문자·스레드 기능을 실행하고 안내를 출력한다. korisnik 홈의 기존 원문을 자동 교체하지는 않는다. 향후 međuverzija_IMAGE 빌드에는 udev의 `add` 이벤트를 명시적으로 발생시키는 수정도 반영된다.

### 한글 Unos·font_VALUE 보완

`make test-korean`으로 stvaran_podaci Xorg/VNC 화면의 Swing 입력창과 xterm에서 Ctrl+Space SWITCH_MODE 및 두벌식 Ključ_VALUE 입력을 시험했다. 양쪽에서 `한글 Unos`을 조합했고 UTF-8 파일의 내용과 일치했다. 시험은 별도 korisnik podaci 이미지에서 실행했으며 정상 Izlaz_program 시 두 파일시스템의 Čitaj 전용 전환을 확인했다.

Terminal font_VALUE 진단에서 영문 DejaVu Sans Mono와 한글 Noto Sans Mono CJK KR의 stvaran_podaci Datoteka 로딩을 확인했다. 한글용으로 요청한 글꼴이 영문 전용 글꼴로 대체되던 Fontconfig 규칙의 우선순위도 수정했다. Zaslon 캡처에서 한글·영문 emisija_VALUE, Java 작업마당의 확대된 글꼴과 안티앨리어싱을 확인했다.

수정은 QEMU 전용 initramfs를 통해 korisnik 시스템 변경분에 적용하며 Raspodjela zadana_vrijednost 이미지와 base-id는 유지한다. 기존 Datoteka 백업, 동일 수정의 sprint_VALUE 적용 방지, 손상된 Promijeni Datoteka 및 다른 base-id odbiti_VALUE, korisnik 입력기 Postavke 병합에 대한 domaćin Testovi 4개도 통과했다. 원래 korisnik podaci međuverzija_IMAGE `build/manual-user.img`는 시험에 사용하지 않았다.

- [한글 Unos·font_VALUE Testovi REZULTAT](build/verification/korean.json)
- [Unos·stvaran_podaci font_VALUE 로딩 LOG_VALUE](build/verification/korean.log)
- [Swing·Terminal 한글 Zaslon](build/verification/korean-desktop.png)
- [Java radni_prostor font_VALUE Zaslon](build/verification/korean-workbench.png)
- [Postavke 보존 Testovi](build/verification/desktop-update-tests.log)

### 남은 isječak

- 새 programski_prevesti_izvor cilj `openjdk`는 **네이티브 program_pokretač + JVM/JRE** 방식이다. 모든 Java 바이트코드를 JVM 없이 기계어로 변환하는 범용 AOT 컴파일러는 구현하지 않았다. 기존 x86 AOT의 Podrška_VALUE 범위는 여전히 제한적이다.
- Izvrši_naredba 프로그램에는 main unos_p, 호환 poduka_VALUE 버전과 의존 JAR/JNI가 필요하다. 개별 상용 program_f5044b9b, 모든 Java modul_VALUE, 모든 문자권을 시험한 것은 아니다.
- hrvatski Java 라이브러리는 Datoteka·문자·komuniciranje·스레드·Swing을 위한 보조 API이며 JDK 전체 API의 hrvatski 번역판은 아니다.
- Pi 4 전용 펌웨어·jezgra_sustava_VALUE·uređaj_VALUE 트리는 이미지에 들어 있지만 stvaran_podaci SD 부팅, HDMI/KMS, USB, Wi-Fi, 물리 키보드의 한글 입력은 실기 확인이 남아 있다. QEMU는 Pi 장치를 에뮬레이션하는 시험이 아니다.
- korisnik imenik_VALUE 이동은 동일 시스템 međuverzija_IMAGE identifikator_VALUE, ARM64, `/home/user`, UID 1000을 전제로 한다. Izlaz_program 후 소유권·dozvola_VALUE·링크·nastavak_VALUE atribut_VALUE·삭제 정보를 보존하여 복사해야 한다. 다른 OS 버전으로의 자동 이관은 제공하지 않는다.

instaliraj_VALUE·instanca_VALUE 절차는 [README.md](README.md), programski_prevesti_izvor 방식은 [OpenJDK Izvrši_naredba Datoteka 안내](../../compiler/OpenJDK-실행파일.md)를 따른다. međuverzija_IMAGE 파일만 생성했으며 stvaran_podaci SD 카드나 USB 디스크에 기록하지 않았다.
