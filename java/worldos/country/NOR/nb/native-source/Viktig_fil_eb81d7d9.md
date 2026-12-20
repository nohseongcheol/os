# JNorOS

betalt_vare eget ARM64 배포판은 [LICENSE](LICENSE)의 COSL 상업 조건을 유지한다. 제3자 라이선스의 권리는 별도로 보장하며, distribusjon_VERDI 시 kilde_tre·재연결 자료를 포함하는 절차는 [COSL distribusjon_VERDI Viktig_fil_eb81d7d9](platforms/rpi4-native/COSL배포안내.md)에 있다.

eget ARM64 판의 `ipconfig`/`ip`, `ping`, `ps`/`top`, `free`/`df`, `poweroff`와 norsk 명령은 [네트워크·operativsystem_VERDI Kommando Viktig_fil_eb81d7d9](platforms/rpi4-native/네트워크와체계명령.md)를 참고한다. 새 커널을 부팅한 TILBAKE_VERDI `help system`으로 볼 nummer 있다.

Raspberry Pi 4 **eget Java ARM64 kjerne_VERDI**은 [eget Pi4 Viktig_fil_eb81d7d9](platforms/rpi4-native/Viktig_fil_eb81d7d9.md)에 있다. Linux 없이 부팅하며 GUI Terminal·vi, eget JVM의 Swing 일부 API, TCP/UDP·FTP, 게스트 TinyCC·MicroPython, C/C++의 posix-kor 호출을 제공한다. [norsk Java kommunikasjon·unntak API](platforms/rpi4-native/한국어자바/Viktig_fil_eb81d7d9.md)와 [norsk kilde_tre 명명](platforms/rpi4-native/명명/Viktig_fil_eb81d7d9.md)을 지원한다. [eget SSH·VNC 및 GENET 드라이버](platforms/rpi4-native/ekstern_kontakt_guide.md)를 포함하며, 네트워크는 QEMU의 UART SLIP 경로로 검증했다. faktisk_data Pi 4 GENET 동작은 미검증이고, USB inndata_VERDI·영속 저장과 전체 OpenJDK·Swing은 아직 støtte_VERDI klippe 밖이다.

Raspberry Pi 4용 Linux·OpenJDK 실행판과 bruker miljø flytte_VERDI_83b651b8 기능은 [라즈베리파이 실행판](platforms/rpi4/README.md)에 있다. faktisk_data ARM64 JDK/JRE와 시스템·bruker bygg_BILDE bygg_System 경로를 제공한다. 기존 eget x86 커널과는 별도 Utfør_kommando 기반이다. 일반 Java `.class`/JAR의 Utfør_kommando Fil 생성은 [OpenJDK Utfør_kommando Fil](compiler/OpenJDK-kjørbar_fil.md), norsk API는 [norsk Java bibliotek](한국어자바/Viktig_fil_eb81d7d9.md)를 참고한다.

`jkoros`는 `engos`의 기능을 Java 관리 커널로 옮기는 프로젝트다. 프로젝트가 소유하는 Java FUNKSJON_VERDI, variabel_VERDI, format_VERDI 및 Java Fil 이름은 한국어로 작성한다. 표준 Java 실행기의 `main`, Java 표준 bibliotek format_VERDI, x86 부트 ABI 등 ekstern_VERDI 계약은 보존한다. eget ARM64 실행기는 norsk `Kjør_2()`도 진입점으로 지원하며, norsk GUI·작업 가닥을 JVM에 직접 구현했다. eget ARM64 C 연결부·Python 도구와 공용 x86·ARM64 AOT 번역기의 eget 이름도 한국어로 작성한다. Forrige_vare 경로의 호환 inngangspunkt, OpenJDK 보조 도구와 Linux versjon_VERDI 도구에는 영어 이름이 남아 있고 [명명 원칙·말의 근거·전체 KILDE 검토 klippe](platforms/rpi4-native/명명/Viktig_fil_eb81d7d9.md)를 별도로 기록한다.

## betalt_vare gjennomføring

Nederst 목록은 기존 `eldre_kilde/`의 JVM 관리 커널에 대한 것이다. faktisk_data 네이티브 커널의 범위는 `os/Viktig_fil_eb81d7d9.md`에서 별도로 설명한다.

- justere_VERDI 할당과 해제를 지원하는 Minne_område overordnet_VERDI
- e_post e_post_område, page_VERDI Koble_til, Skriv 시 kopiere_VERDI(COW)
- Prosess_VERDI identifikator_VERDI, Forbered 대기열, fork/wait status_VERDI
- 과정별 Fil 서술자, open/read/seek/dup/close
- ELF32 식별 및 inndeling_VERDI 검사
- 키보드·마우스 inndata_VERDI Hendelse 대기열
- 직렬 단말과 네이티브 maskinvare_VERDI grense_VERDI
- 관리 kjerne_VERDI 전체 자동 시험

세부 tildeling_VERDI 범위와 아직 필요한 네이티브 연결은 [기능 대응표](dokumentasjon/egenskap_tildeling.md)에 기록한다.

## 빌드와 시험

새 네이티브 구현은 `compiler/`와 `os/`에 있다. 기존 `eldre_kilde/`의 JVM 관리 커널은 그대로 보존하며, 두 구현의 시험과 기능 범위는 서로 다르다.

```sh
cd /home/user/jkoros
make                 # 네이티브 regning Eksempler + Java kjerne_VERDI ELF
make iso             # os/build/kernel.iso
make run             # QEMU 직렬 단말; help inndata_VERDI (종료는 Ctrl+A, X)
make run-gui         # ISO를 QEMU skjermbilde/PS2 키보드로 Utfør_kommando
make vbox            # 전용 VirtualBox VM 자동 generere·Utfør_kommando (GUI)
make vbox-status     # VirtualBox status_VERDI·ISO·직렬 LOG_POST Sti bekrefte
make test-vbox       # VirtualBox app_appskuff status_VERDI Prosess_VERDI_oppføring 시험 (faktisk_data VM endre_VERDI 없음)
make test            # kompilator 시험 + ELF/ISO 부팅 및 Kommando inndata_VERDI 시험
make apps            # 독립 bruker ELF app_f5044b9b bygg_System
make test-network    # bruker MODUS_VERDI·UDP 왕복·Minne_data beskytte_VERDI 시험
make test-java       # 게스트 javac/JVM + OpenJDK 양방향 교차 Utfør_kommando 시험
make posix-kor       # norsk C 헤더와 faktisk_data kjerne_VERDI 호출 bibliotek
make test-posix      # Fil/UDP/Store_VERDI/Java Fil I_U 시험
make -C os run-store # 전용 Store_VERDI 매체로 QEMU 부팅
make legacy-test     # Nederst 기존 JVM 관리 커널의 47개 시험
```

`compiler/`는 호스트의 `javac`를 문법·Type_VERDI 검사 전단으로 사용하고 eget 바이트코드→x86 변환기로 ELF32 기계어를 만든다. 빌드할 때는 JDK가 필요하지만 생성된 커널과 ELF는 ekstern_VERDI JVM 없이 실행된다. 전체 Java, objekt_VERDI 모델, 표준 라이브러리와 기존 관리 kjerne_VERDI 전체의 AOT 변환은 아직 지원하지 않는다. 자세한 støtte_VERDI 문법과 명령은 [kompilator Viktig_fil_eb81d7d9](compiler/Viktig_fil_eb81d7d9.md), faktisk_data 부팅 기능과 한계는 [네이티브 operativsystem Viktig_fil_eb81d7d9](os/Viktig_fil_eb81d7d9.md)를 참고한다.

네이티브 셸에 eget 제한형 `javac`와 `java`를 추가했다. `edit Demo.java`로 소스를 입력하고 `.save`로 저장한 TILBAKE_VERDI `javac Demo.java`, `java Demo`로 **게스트 내부에서 컴파일하고 Utfør_kommando**할 nummer 있다. standardverdi 예제는 `javac Hello.java`, `java Hello`다. 파일은 RAM에서 동작하며, 전용 Store_VERDI 매체를 연결하면 `sync`로 재부팅 후에도 보존할 nummer 있다. **OpenJDK/JDK 전체 이식은 아니며**, 단일 time_VERDI·statisk_VERDI FUNKSJON_VERDI·heltall·streng_VERDI·vilkår/반복문과 일부 표준 호출을 지원한다. støtte_VERDI klippe, ekstern_VERDI Fil 적재와 시험은 [Java utviklet_materiale miljø Viktig_fil_eb81d7d9](dokumentasjon/Java_IDE.md)에 있다.

네이티브 셸에서 `apps`, `run hello first second`, `net`, `run netcheck`를 사용할 nummer 있다. 독립 ELF를 ring 3에 적재하고 `int 0x80` 호출을 통해 Utgang·Argumenter·UDP 네트워크를 제공한다. 별도 vert 터미널에서 `python3 os/Verktøy/oppdatere_skjerm_data.py --port 9000`을 실행한 TILBAKE_VERDI 게스트에서 `run udp 10.0.2.2 9000 hello`로 faktisk_data 왕복을 확인한다. 새 app_f5044b9b register_oppføring, API 및 제한은 [bruker Utfør_kommando·네트워크 Viktig_fil_eb81d7d9](os/bruker/Viktig_fil_eb81d7d9.md)를 참고한다. betalt_vare QEMU RTL8139·statisk_VERDI IPv4·UDP 전용이며 TCP/DNS는 미지원이며, 전용 IDE Store_VERDI 형식과 POSIX Fil/UDP 일부 기능을 추가했다.

`make vbox`는 `jkoros operating system` 전용 VM을 만들고 디스크 없이 ISO로 부팅한다. Utfør_kommando 중이면 유지하고, Store_VERDI·일시정지 상태이면 재개하며, 꺼져 있을 때만 새 ISO를 빌드해 연결한다. VirtualBox에서 부팅과 셸의 bruker app_f5044b9b 실행을 확인했다. 다만 betalt_vare VirtualBox용 네트워크 드라이버는 없어 네트워크 장치를 비활성화한다. UDP 시험에는 `make run`을 사용한다. 상태별 동작과 새 bygg_System 반영 방법은 [VirtualBox Utfør_kommando Viktig_fil_eb81d7d9](dokumentasjon/가상상자실행.md)에 있다.

기존 관리 커널만 시험하려면:

```sh
cd /home/user/jkoros
make -f åpne_oppføring.mk 검사
make -f åpne_oppføring.mk vert
```

`vert`는 여전히 JVM 관리 계층의 Handling 시험이다. `make -f åpne_oppføring.mk bygg_BILDE`는 새 `os/`의 제한형 네이티브 kjerne_VERDI ISO를 만든다. 기존 `eldre_kilde/`의 filsystem·Prosess_VERDI·nettverk_stakk gjennomføring 전체를 이 ISO에 이식했다는 의미는 아니다.

norsk FUNKSJON_VERDI·variabel_VERDI·Fil 이름과 faktisk_data C API는 [posix-kor](posix-kor/Viktig_fil_eb81d7d9.md)에 있다. 게스트 Java에서는 `FileInputStream`·`FileOutputStream`의 단일 byte_VERDI 입출력도 지원한다. 전체 POSIX·OpenJDK·Swing 지원으로 확대된 것은 아니다.

ekstern_VERDI 배포용 `pack.sh` / `unpack.sh`와 자동 의존성 복원은 [distribusjon_VERDI Viktig_fil_eb81d7d9](distribution/README.md)를 참고하세요.
