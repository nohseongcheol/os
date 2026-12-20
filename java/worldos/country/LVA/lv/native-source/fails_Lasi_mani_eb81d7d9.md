# JLvaOS

pašreizējais_krājums savs ARM64 배포판은 [LICENSE](LICENSE)의 COSL 상업 조건을 유지한다. 제3자 라이선스의 권리는 별도로 보장하며, sadale_VALUE 시 avots_koks·재연결 자료를 포함하는 절차는 [COSL sadale_VALUE fails_Lasi_mani_eb81d7d9](platforms/rpi4-native/COSL배포안내.md)에 있다.

savs ARM64 판의 `ipconfig`/`ip`, `ping`, `ps`/`top`, `free`/`df`, `poweroff`와 Latviešu 명령은 [datortīkls·operētājsistēma_VALUE Komanda fails_Lasi_mani_eb81d7d9](platforms/rpi4-native/네트워크와체계명령.md)를 참고한다. 새 커널을 부팅한 ATPAKAĻ_VALUE `help system`으로 볼 numurs 있다.

Raspberry Pi 4 **savs Java ARM64 kodols_VALUE**은 [savs Pi4 fails_Lasi_mani_eb81d7d9](platforms/rpi4-native/fails_Lasi_mani_eb81d7d9.md)에 있다. Linux 없이 부팅하며 GUI Terminālis·vi, savs JVM의 Swing 일부 API, TCP/UDP·FTP, 게스트 TinyCC·MicroPython, C/C++의 posix-kor 호출을 제공한다. [Latviešu Java sakars·izņēmums API](platforms/rpi4-native/한국어자바/fails_Lasi_mani_eb81d7d9.md)와 [Latviešu avots_koks 명명](platforms/rpi4-native/명명/fails_Lasi_mani_eb81d7d9.md)을 지원한다. [savs SSH·VNC 및 GENET 드라이버](platforms/rpi4-native/ārējs_paziņa_ceļvedis.md)를 포함하며, 네트워크는 QEMU의 UART SLIP 경로로 검증했다. faktisks_dati Pi 4 GENET 동작은 미검증이고, USB Ievade·영속 저장과 전체 OpenJDK·Swing은 아직 Atbalsts_VALUE klips 밖이다.

Raspberry Pi 4용 Linux·OpenJDK 실행판과 lietotājs Vide pārvietot_VALUE 기능은 [라즈베리파이 실행판](platforms/rpi4/README.md)에 있다. faktisks_dati ARM64 JDK/JRE와 시스템·lietotājs būvējums_IMAGE būvējums_sistēma 경로를 제공한다. 기존 savs x86 커널과는 별도 Izpildīt_komanda 기반이다. 일반 Java `.class`/JAR의 Izpildīt_komanda Fails 생성은 [OpenJDK Izpildīt_komanda Fails](compiler/OpenJDK-izpildāms_fails.md), Latviešu API는 [Latviešu Java bibliotēka](한국어자바/fails_Lasi_mani_eb81d7d9.md)를 참고한다.

`jkoros`는 `engos`의 기능을 Java 관리 커널로 옮기는 프로젝트다. 프로젝트가 소유하는 Java FUNCTION_VALUE, mainīgais_VALUE, formāts_VALUE 및 Java Fails 이름은 한국어로 작성한다. 표준 Java 실행기의 `main`, Java 표준 bibliotēka formāts_VALUE, x86 부트 ABI 등 ārējs_VALUE 계약은 보존한다. savs ARM64 실행기는 Latviešu `Palaist()`도 진입점으로 지원하며, Latviešu GUI·작업 가닥을 JVM에 직접 구현했다. savs ARM64 C 연결부·Python 도구와 공용 x86·ARM64 AOT 번역기의 savs 이름도 한국어로 작성한다. 이전 경로의 호환 ieejas_punkts, OpenJDK 보조 도구와 Linux versija_VALUE 도구에는 영어 이름이 남아 있고 [명명 원칙·말의 근거·전체 AVOTS 검토 klips](platforms/rpi4-native/명명/fails_Lasi_mani_eb81d7d9.md)를 별도로 기록한다.

## pašreizējais_krājums 구현

Apakšā 목록은 기존 `mantots_avots/`의 JVM 관리 커널에 대한 것이다. faktisks_dati 네이티브 커널의 범위는 `os/fails_Lasi_mani_eb81d7d9.md`에서 별도로 설명한다.

- līdzināt_VALUE 할당과 해제를 지원하는 atmiņa_reģions 관리자
- adrese adrese_reģions, lapa_VALUE Savienoties, Rakstīt 시 kopēt_VALUE(COW)
- Process_VALUE identifikators_VALUE, Sagatavot 대기열, fork/wait Statuss_VALUE
- 과정별 Fails 서술자, open/read/seek/dup/close
- ELF32 식별 및 sadaļa_VALUE 검사
- 키보드·마우스 Ievade Notikums 대기열
- 직렬 단말과 네이티브 aparatūra robeža
- 관리 kodols_VALUE 전체 자동 시험

세부 kartēšana_VALUE 범위와 아직 필요한 네이티브 연결은 [기능 대응표](dokumentācija/pazīme_kartēšana.md)에 기록한다.

## 빌드와 시험

새 네이티브 구현은 `compiler/`와 `os/`에 있다. 기존 `mantots_avots/`의 JVM 관리 커널은 그대로 보존하며, 두 구현의 시험과 기능 범위는 서로 다르다.

```sh
cd /home/user/jkoros
make                 # 네이티브 계산 piemērs + Java kodols_VALUE ELF
make iso             # os/build/kernel.iso
make run             # QEMU 직렬 단말; help Ievade (종료는 Ctrl+A, X)
make run-gui         # ISO를 QEMU ekrāns/PS2 키보드로 Izpildīt_komanda
make vbox            # 전용 VirtualBox VM 자동 ģenerēt·Izpildīt_komanda (GUI)
make vbox-status     # VirtualBox Statuss_VALUE·ISO·직렬 LOG_RECORD CEĻŠ verificēt
make test-vbox       # VirtualBox programma_palaidējs Statuss_VALUE Process_VALUE_ievade 시험 (faktisks_dati VM mainīt_VALUE 없음)
make test            # kompilators 시험 + ELF/ISO 부팅 및 Komanda Ievade 시험
make apps            # 독립 lietotājs ELF programma_f5044b9b būvējums_sistēma
make test-network    # lietotājs MODE_VALUE·UDP 왕복·atmiņa_dati aizsargāt_VALUE 시험
make test-java       # 게스트 javac/JVM + OpenJDK 양방향 교차 Izpildīt_komanda 시험
make posix-kor       # Latviešu C 헤더와 faktisks_dati kodols_VALUE 호출 bibliotēka
make test-posix      # Fails/UDP/Store_VALUE/Java Fails ievadizvade 시험
make -C os run-store # 전용 Store_VALUE 매체로 QEMU 부팅
make legacy-test     # Apakšā 기존 JVM 관리 커널의 47개 시험
```

`compiler/`는 호스트의 `javac`를 문법·TYPE_VALUE 검사 전단으로 사용하고 savs 바이트코드→x86 변환기로 ELF32 기계어를 만든다. 빌드할 때는 JDK가 필요하지만 생성된 커널과 ELF는 ārējs_VALUE JVM 없이 실행된다. 전체 Java, objekts_VALUE 모델, 표준 라이브러리와 기존 관리 kodols_VALUE 전체의 AOT 변환은 아직 지원하지 않는다. 자세한 Atbalsts_VALUE 문법과 명령은 [kompilators fails_Lasi_mani_eb81d7d9](compiler/fails_Lasi_mani_eb81d7d9.md), faktisks_dati 부팅 기능과 한계는 [네이티브 operētājsistēma fails_Lasi_mani_eb81d7d9](os/fails_Lasi_mani_eb81d7d9.md)를 참고한다.

네이티브 셸에 savs 제한형 `javac`와 `java`를 추가했다. `edit Demo.java`로 소스를 입력하고 `.save`로 저장한 ATPAKAĻ_VALUE `javac Demo.java`, `java Demo`로 **게스트 내부에서 컴파일하고 Izpildīt_komanda**할 numurs 있다. noklusējuma_vērtība 예제는 `javac Hello.java`, `java Hello`다. 파일은 RAM에서 동작하며, 전용 Store_VALUE 매체를 연결하면 `sync`로 재부팅 후에도 보존할 numurs 있다. **OpenJDK/JDK 전체 이식은 아니며**, 단일 klase_VALUE·Statisks FUNCTION_VALUE·vesels_skaitlis·virkne_VALUE·nosacījums/반복문과 일부 표준 호출을 지원한다. Atbalsts_VALUE klips, ārējs_VALUE Fails 적재와 시험은 [Java attīstība Vide fails_Lasi_mani_eb81d7d9](dokumentācija/자바개발환경.md)에 있다.

네이티브 셸에서 `apps`, `run hello first second`, `net`, `run netcheck`를 사용할 numurs 있다. 독립 ELF를 ring 3에 적재하고 `int 0x80` 호출을 통해 Izvade·Parametri·UDP 네트워크를 제공한다. 별도 viesot 터미널에서 `python3 os/Rīki/atbalss_dati.py --port 9000`을 실행한 ATPAKAĻ_VALUE 게스트에서 `run udp 10.0.2.2 9000 hello`로 faktisks_dati 왕복을 확인한다. 새 programma_f5044b9b reģistrs_ievade, API 및 제한은 [lietotājs Izpildīt_komanda·datortīkls fails_Lasi_mani_eb81d7d9](os/lietotājs/fails_Lasi_mani_eb81d7d9.md)를 참고한다. pašreizējais_krājums QEMU RTL8139·Statisks IPv4·UDP 전용이며 TCP/DNS는 미지원이며, 전용 IDE Store_VALUE 형식과 POSIX Fails/UDP 일부 기능을 추가했다.

`make vbox`는 `jkoros operating system` 전용 VM을 만들고 디스크 없이 ISO로 부팅한다. Izpildīt_komanda 중이면 유지하고, Store_VALUE·일시정지 상태이면 재개하며, 꺼져 있을 때만 새 ISO를 빌드해 연결한다. VirtualBox에서 부팅과 셸의 lietotājs programma_f5044b9b 실행을 확인했다. 다만 pašreizējais_krājums VirtualBox용 datortīkls 드라이버는 없어 datortīkls 장치를 비활성화한다. UDP 시험에는 `make run`을 사용한다. 상태별 동작과 새 būvējums_sistēma 반영 방법은 [VirtualBox Izpildīt_komanda fails_Lasi_mani_eb81d7d9](dokumentācija/가상상자실행.md)에 있다.

기존 관리 커널만 시험하려면:

```sh
cd /home/user/jkoros
make -f atvērt_ievade.mk 검사
make -f atvērt_ievade.mk viesot
```

`viesot`는 여전히 JVM 관리 계층의 Darbība 시험이다. `make -f atvērt_ievade.mk būvējums_IMAGE`는 새 `os/`의 제한형 네이티브 kodols_VALUE ISO를 만든다. 기존 `mantots_avots/`의 failu_sistēma·Process_VALUE·tīkls_kopa 구현 전체를 이 ISO에 이식했다는 의미는 아니다.

Latviešu FUNCTION_VALUE·mainīgais_VALUE·Fails 이름과 faktisks_dati C API는 [posix-kor](posix-kor/fails_Lasi_mani_eb81d7d9.md)에 있다. 게스트 Java에서는 `FileInputStream`·`FileOutputStream`의 단일 byte_VALUE 입출력도 지원한다. 전체 POSIX·OpenJDK·Swing 지원으로 확대된 것은 아니다.

ārējs_VALUE 배포용 `pack.sh` / `unpack.sh`와 자동 의존성 복원은 [sadale_VALUE fails_Lasi_mani_eb81d7d9](distribution/README.md)를 참고하세요.
