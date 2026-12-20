# JRusOS

nykyinen_kohde oma ARM64 배포판은 [LICENSE](LICENSE)의 COSL 상업 조건을 유지한다. 제3자 라이선스의 권리는 별도로 보장하며, jakelu_ARVO 시 lähde_puu·재연결 자료를 포함하는 절차는 [COSL jakelu_ARVO Lueminut_eb81d7d9](platforms/rpi4-native/COSL배포안내.md)에 있다.

oma ARM64 판의 `ipconfig`/`ip`, `ping`, `ps`/`top`, `free`/`df`, `poweroff`와 suomi 명령은 [netti·käyttöjärjestelmä_ARVO komento Lueminut_eb81d7d9](platforms/rpi4-native/네트워크와체계명령.md)를 참고한다. 새 커널을 부팅한 BACK_ARVO `help system`으로 볼 numero 있다.

Raspberry Pi 4 **oma Java ARM64 ydin_ARVO**은 [oma Pi4 Lueminut_eb81d7d9](platforms/rpi4-native/Lueminut_eb81d7d9.md)에 있다. Linux 없이 부팅하며 GUI komentotulkki·vi, oma JVM의 Swing 일부 API, TCP/UDP·FTP, 게스트 TinyCC·MicroPython, C/C++의 posix-kor 호출을 제공한다. [suomi Java kommunikaatio·poikkeus API](platforms/rpi4-native/한국어자바/Lueminut_eb81d7d9.md)와 [suomi lähde_puu 명명](platforms/rpi4-native/명명/Lueminut_eb81d7d9.md)을 지원한다. [oma SSH·VNC 및 GENET 드라이버](platforms/rpi4-native/ulkoinen_yhteys_opas.md)를 포함하며, 네트워크는 QEMU의 UART SLIP 경로로 검증했다. todellinen_data Pi 4 GENET 동작은 미검증이고, USB syöte_ARVO·영속 저장과 전체 OpenJDK·Swing은 아직 Tuki_ARVO leikata 밖이다.

Raspberry Pi 4용 Linux·OpenJDK 실행판과 käyttäjätila ympäristö siirrä_ARVO_83b651b8 기능은 [라즈베리파이 실행판](platforms/rpi4/README.md)에 있다. todellinen_data ARM64 JDK/JRE와 시스템·käyttäjätila kääntää_KUVA kääntää_Järjestelmä 경로를 제공한다. 기존 oma x86 커널과는 별도 Suorita_komento 기반이다. 일반 Java `.class`/JAR의 Suorita_komento tiedoston_nimi 생성은 [OpenJDK Suorita_komento tiedoston_nimi](compiler/OpenJDK-suoritettava_tiedosto.md), suomi API는 [suomi Java kirjasto](한국어자바/Lueminut_eb81d7d9.md)를 참고한다.

`jkoros`는 `engos`의 기능을 Java 관리 커널로 옮기는 프로젝트다. 프로젝트가 소유하는 Java funktio_ARVO, muuttuja_ARVO, muoto_ARVO 및 Java tiedoston_nimi 이름은 한국어로 작성한다. 표준 Java 실행기의 `main`, Java 표준 kirjasto muoto_ARVO, x86 부트 ABI 등 ulkoinen_ARVO 계약은 보존한다. oma ARM64 실행기는 suomi `Suorita_2()`도 진입점으로 지원하며, suomi GUI·작업 가닥을 JVM에 직접 구현했다. oma ARM64 C 연결부·Python 도구와 공용 x86·ARM64 AOT 번역기의 oma 이름도 한국어로 작성한다. Edellinen_kohde 경로의 호환 aloituskohta, OpenJDK 보조 도구와 Linux versio_ARVO 도구에는 영어 이름이 남아 있고 [명명 원칙·말의 근거·전체 lähdetiedosto 검토 leikata](platforms/rpi4-native/명명/Lueminut_eb81d7d9.md)를 별도로 기록한다.

## nykyinen_kohde toteutus

Alalaita 목록은 기존 `vanha_lähde/`의 JVM 관리 커널에 대한 것이다. todellinen_data 네이티브 커널의 범위는 `os/Lueminut_eb81d7d9.md`에서 별도로 설명한다.

- tasaa_ARVO 할당과 해제를 지원하는 Muisti_alue Valvoja_ARVO
- OSOITE OSOITE_alue, page_ARVO Yhdistä, Kirjoitus 시 kopioida_ARVO(COW)
- prosessi_ARVO tunniste_ARVO, Valmistele 대기열, fork/wait Tila_ARVO
- 과정별 tiedoston_nimi 서술자, open/read/seek/dup/close
- ELF32 식별 및 osa_ARVO 검사
- 키보드·마우스 syöte_ARVO Tapahtuma 대기열
- 직렬 단말과 네이티브 laitteisto_ARVO rajattu_alue_ARVO
- 관리 ydin_ARVO 전체 자동 testit

세부 yhdistämismääritys_ARVO 범위와 아직 필요한 네이티브 연결은 [기능 대응표](Ohjeet/toiminto_yhdistämismääritys.md)에 기록한다.

## 빌드와 testit

새 네이티브 구현은 `compiler/`와 `os/`에 있다. 기존 `vanha_lähde/`의 JVM 관리 커널은 그대로 보존하며, 두 구현의 시험과 기능 범위는 서로 다르다.

```sh
cd /home/user/jkoros
make                 # 네이티브 계산 esimerkki + Java ydin_ARVO ELF
make iso             # os/build/kernel.iso
make run             # QEMU 직렬 pääte; help syöte_ARVO (종료는 Ctrl+A, X)
make run-gui         # ISO를 QEMU kuvaruutu/PS2 키보드로 Suorita_komento
make vbox            # 전용 VirtualBox VM 자동 generoida·Suorita_komento (GUI)
make vbox-status     # VirtualBox Tila_ARVO·ISO·직렬 LOG_TIETUE polku_2 tarkistaa
make test-vbox       # VirtualBox ohjelma_sovellusvalikko Tila_ARVO prosessi_ARVO_merkintä testit (todellinen_data VM muuttaa_ARVO 없음)
make test            # kääntäjä testit + ELF/ISO koneen_käynnistys 및 komento syöte_ARVO testit
make apps            # 독립 käyttäjätila ELF ohjelma_f5044b9b kääntää_Järjestelmä
make test-network    # käyttäjätila tila_ARVO·UDP 왕복·Muisti_data suojata_ARVO testit
make test-java       # 게스트 javac/JVM + OpenJDK 양방향 교차 Suorita_komento testit
make posix-kor       # suomi C 헤더와 todellinen_data ydin_ARVO 호출 kirjasto
make test-posix      # tiedoston_nimi/UDP/Store_ARVO/Java tiedoston_nimi I_O testit
make -C os run-store # 전용 Store_ARVO 매체로 QEMU koneen_käynnistys
make legacy-test     # Alalaita 기존 JVM 관리 커널의 47개 testit
```

`compiler/`는 호스트의 `javac`를 문법·TYYPPI_ARVO 검사 전단으로 사용하고 oma 바이트코드→x86 변환기로 ELF32 기계어를 만든다. 빌드할 때는 JDK가 필요하지만 생성된 커널과 ELF는 ulkoinen_ARVO JVM 없이 실행된다. 전체 Java, objekti_ARVO 모델, 표준 라이브러리와 기존 관리 ydin_ARVO 전체의 AOT 변환은 아직 지원하지 않는다. 자세한 Tuki_ARVO 문법과 명령은 [kääntäjä Lueminut_eb81d7d9](compiler/Lueminut_eb81d7d9.md), todellinen_data koneen_käynnistys 기능과 한계는 [네이티브 käyttöjärjestelmä Lueminut_eb81d7d9](os/Lueminut_eb81d7d9.md)를 참고한다.

네이티브 셸에 oma 제한형 `javac`와 `java`를 추가했다. `edit Demo.java`로 소스를 입력하고 `.save`로 저장한 BACK_ARVO `javac Demo.java`, `java Demo`로 **게스트 내부에서 컴파일하고 Suorita_komento**할 numero 있다. oletusarvo 예제는 `javac Hello.java`, `java Hello`다. 파일은 RAM에서 동작하며, 전용 Store_ARVO 매체를 연결하면 `sync`로 재부팅 후에도 보존할 numero 있다. **OpenJDK/JDK 전체 이식은 아니며**, 단일 Luokka_ARVO·staattinen_ARVO funktio_ARVO·kokonaisluku·merkkijono_ARVO·ehto/반복문과 일부 표준 호출을 지원한다. Tuki_ARVO leikata, ulkoinen_ARVO tiedoston_nimi 적재와 시험은 [Java kehitystuote ympäristö Lueminut_eb81d7d9](Ohjeet/Java_kehitysympäristö.md)에 있다.

네이티브 셸에서 `apps`, `run hello first second`, `net`, `run netcheck`를 사용할 numero 있다. 독립 ELF를 ring 3에 적재하고 `int 0x80` 호출을 통해 tulostuspaikka·argumentit·UDP 네트워크를 제공한다. 별도 isäntä 터미널에서 `python3 os/työkalut/päivitys_data.py --port 9000`을 실행한 BACK_ARVO 게스트에서 `run udp 10.0.2.2 9000 hello`로 todellinen_data 왕복을 확인한다. 새 ohjelma_f5044b9b rekisteri_merkintä, API 및 제한은 [käyttäjätila Suorita_komento·netti Lueminut_eb81d7d9](os/käyttäjätila/Lueminut_eb81d7d9.md)를 참고한다. nykyinen_kohde QEMU RTL8139·staattinen_ARVO IPv4·UDP 전용이며 TCP/DNS는 미지원이며, 전용 IDE Store_ARVO 형식과 POSIX tiedoston_nimi/UDP 일부 기능을 추가했다.

`make vbox`는 `jkoros operating system` 전용 VM을 만들고 디스크 없이 ISO로 부팅한다. Suorita_komento 중이면 유지하고, Store_ARVO·일시정지 상태이면 재개하며, 꺼져 있을 때만 새 ISO를 빌드해 연결한다. VirtualBox에서 부팅과 셸의 käyttäjätila ohjelma_f5044b9b 실행을 확인했다. 다만 nykyinen_kohde VirtualBox용 netti 드라이버는 없어 netti 장치를 비활성화한다. UDP 시험에는 `make run`을 사용한다. 상태별 동작과 새 kääntää_Järjestelmä 반영 방법은 [VirtualBox Suorita_komento Lueminut_eb81d7d9](Ohjeet/KäynnistysVirtualBoxilla.md)에 있다.

기존 관리 커널만 시험하려면:

```sh
cd /home/user/jkoros
make -f Luo_merkintä.mk 검사
make -f Luo_merkintä.mk isäntä
```

`isäntä`는 여전히 JVM 관리 계층의 Toiminto 시험이다. `make -f Luo_merkintä.mk kääntää_KUVA`는 새 `os/`의 제한형 네이티브 ydin_ARVO ISO를 만든다. 기존 `vanha_lähde/`의 tiedostojärjestelmä·prosessi_ARVO·verkko_Pino toteutus 전체를 이 ISO에 이식했다는 의미는 아니다.

suomi funktio_ARVO·muuttuja_ARVO·tiedoston_nimi 이름과 todellinen_data C API는 [posix-kor](posix-kor/Lueminut_eb81d7d9.md)에 있다. 게스트 Java에서는 `FileInputStream`·`FileOutputStream`의 단일 tavu_ARVO 입출력도 지원한다. 전체 POSIX·OpenJDK·Swing 지원으로 확대된 것은 아니다.

ulkoinen_ARVO 배포용 `pack.sh` / `unpack.sh`와 자동 의존성 복원은 [jakelu_ARVO Lueminut_eb81d7d9](distribution/README.md)를 참고하세요.
