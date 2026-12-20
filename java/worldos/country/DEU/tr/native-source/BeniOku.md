# JDeuOS

geçerli_öğe Öz ARM64 배포판은 [LICENSE](LICENSE)의 COSL 상업 조건을 유지한다. 제3자 라이선스의 권리는 별도로 보장하며, dağıtım_değer 시 kaynak_ağaç·uçNoktayıYenidenBağla 자료를 포함하는 절차는 [COSL dağıtım_değer BeniOku](platforms/rpi4-native/COSLDağıtımKılavuzu.md)에 있다.

Öz ARM64 판의 `ipconfig`/`ip`, `ping`, `ps`/`top`, `free`/`df`, `poweroff`와 Türkçe 명령은 [네트워크·işletim_sistemi_değer komut BeniOku](platforms/rpi4-native/AğVeSistemKomutları.md)를 참고한다. 새 커널을 부팅한 BACK_değer `help system`으로 볼 sayı 있다.

Raspberry Pi 4 **Öz Java ARM64 çekirdek_değer**은 [Öz Pi4 BeniOku](platforms/rpi4-native/BeniOku.md)에 있다. Linux 없이 부팅하며 GUI uçbirim·vi, Öz JVM의 Swing 일부 API, TCP/UDP·FTP, 게스트 TinyCC·MicroPython, C/C++의 posix-kor 호출을 제공한다. [Türkçe Java iletişim·özel_durum API](platforms/rpi4-native/YerelJava/BeniOku.md)와 [Türkçe kaynak_ağaç adlandırma](platforms/rpi4-native/adlandırma/BeniOku.md)을 지원한다. [Öz SSH·VNC 및 GENET 드라이버](platforms/rpi4-native/dış_cxn_kılavuz.md)를 포함하며, 네트워크는 QEMU의 UART SLIP 경로로 검증했다. fiili_veri Pi 4 GENET 동작은 미검증이고, USB artış_değer·영속 저장과 전체 OpenJDK·Swing은 아직 Destek_değer klip 밖이다.

Raspberry Pi 4용 Linux·OpenJDK 실행판과 kullanıcı_alanı ortam taşımak_değer_83b651b8 기능은 [라즈베리파이 실행판](platforms/rpi4/README.md)에 있다. fiili_veri ARM64 JDK/JRE와 시스템·kullanıcı_alanı BLD_RESİM oluştur 경로를 제공한다. 기존 Öz x86 커널과는 별도 yürütmek_komut 기반이다. 일반 Java `.class`/JAR의 yürütmek_komut dosya 생성은 [OpenJDK yürütmek_komut dosya](compiler/OpenJDK-çalıştırılabilir.md), Türkçe API는 [Türkçe Java kitaplık](YerelJava/BeniOku.md)를 참고한다.

`jkoros`는 `engos`의 기능을 Java 관리 커널로 옮기는 프로젝트다. 프로젝트가 소유하는 Java işlev_değer, değişken_değer, biçim_değer 및 Java dosya 이름은 한국어로 작성한다. 표준 Java 실행기의 `main`, Java 표준 kitaplık biçim_değer, x86 부트 ABI 등 dış_değer 계약은 보존한다. Öz ARM64 실행기는 Türkçe `çalıştır()`도 진입점으로 지원하며, Türkçe GUI·göreviYap 가닥을 JVM에 직접 구현했다. Öz ARM64 C 연결부·Python 도구와 공용 x86·ARM64 AOT 번역기의 Öz 이름도 한국어로 작성한다. Önceki_öğe 경로의 호환 giriş_noktası, OpenJDK yardımcıDeğer 도구와 Linux sürüm_değer 도구에는 영어 이름이 남아 있고 [adlandırma 원칙·말의 근거·전체 kaynakKod 검토 klip](platforms/rpi4-native/adlandırma/BeniOku.md)를 별도로 기록한다.

## geçerli_öğe gerçekleme

tabanDeğeri 목록은 기존 `eski_kaynak/`의 JVM 관리 커널에 대한 것이다. fiili_veri 네이티브 커널의 범위는 `os/BeniOku.md`에서 별도로 설명한다.

- hizalamak_değer 할당과 해제를 지원하는 Bellek_bölge yönetici_değer
- ADRES ADRES_bölge, sayfa_değer Bağlan, Yazma 시 örnek_değer(COW)
- işlem_değer tanımlayıcı_değer, Hazırlan 대기열, fork/wait Durum_değer
- 과정별 dosya tanımlayıcı_girdi, open/read/seek/dup/close
- ELF32 değeriTanı 및 bölüm_değer_366e0bfa Denetimler
- 키보드·마우스 artış_değer Olay 대기열
- seriDeğer 단말과 네이티브 donanım_değer sınır_değer
- 관리 çekirdek_değer 전체 자동 sınamalar

세부 eşleme_değer 범위와 아직 필요한 네이티브 연결은 [기능 대응표](Belgeler/özellik_eşleme.md)에 기록한다.

## 빌드와 sınamalar

새 네이티브 구현은 `compiler/`와 `os/`에 있다. 기존 `eski_kaynak/`의 JVM 관리 커널은 그대로 보존하며, 두 구현의 시험과 기능 범위는 서로 다르다.

```sh
cd /home/user/jkoros
make                 # 네이티브 hesap örnek + Java çekirdek_değer ELF
make iso             # os/build/kernel.iso
make run             # QEMU seriDeğer UçbirimGirdiÇıktısı; help artış_değer (종료는 Ctrl+A, X)
make run-gui         # ISO를 QEMU ekran/PS2 키보드로 yürütmek_komut
make vbox            # 전용 VirtualBox VM 자동 oluşturmak·yürütmek_komut (GUI)
make vbox-status     # VirtualBox Durum_değer·ISO·seriDeğer LOG_KAYIT yol doğrulamak
make test-vbox       # VirtualBox program_Launcher Durum_değer işlem_değer_girdi sınamalar (fiili_veri VM değiştirmek_değer 없음)
make test            # derleyici sınamalar + ELF/ISO makine_başlatma 및 komut artış_değer sınamalar
make apps            # 독립 kullanıcı_alanı ELF program_f5044b9b oluştur
make test-network    # kullanıcı_alanı mod_değer·UDP 왕복·Bellek_veri korumak_değer sınamalar
make test-java       # 게스트 javac/JVM + OpenJDK 양방향 교차 yürütmek_komut sınamalar
make posix-kor       # Türkçe C 헤더와 fiili_veri çekirdek_değer çağrıYap kitaplık
make test-posix      # dosya/UDP/depo_değer/Java dosya G_Ç sınamalar
make -C os run-store # 전용 depo_değer 매체로 QEMU makine_başlatma
make legacy-test     # tabanDeğeri 기존 JVM 관리 커널의 47개 sınamalar
```

`compiler/`는 호스트의 `javac`를 문법·TÜR_değer Denetimler 전단으로 사용하고 Öz baytKodu→x86 변환기로 ELF32 기계어를 만든다. 빌드할 때는 JDK가 필요하지만 생성된 커널과 ELF는 dış_değer JVM 없이 실행된다. 전체 Java, nesne_değer 모델, 표준 라이브러리와 기존 관리 çekirdek_değer 전체의 AOT 변환은 아직 지원하지 않는다. 자세한 Destek_değer 문법과 명령은 [derleyici BeniOku](compiler/BeniOku.md), fiili_veri makine_başlatma 기능과 한계는 [네이티브 işletim_sistemi BeniOku](os/BeniOku.md)를 참고한다.

네이티브 셸에 Öz 제한형 `javac`와 `java`를 추가했다. `edit Demo.java`로 소스를 입력하고 `.save`로 저장한 BACK_değer `javac Demo.java`, `java Demo`로 **게스트 내부에서 컴파일하고 yürütmek_komut**할 sayı 있다. varsayılan_değer 예제는 `javac Hello.java`, `java Hello`üçüncüİşlenen. 파일은 RAM에서 동작하며, 전용 depo_değer 매체를 연결하면 `sync`로 재부팅 후에도 보존할 sayı 있다. **OpenJDK/JDK 전체 이식은 아니며**, 단일 Sınıf_değer·statik_değer işlev_değer·bilgi·dize_değer·koşul/반복문과 일부 표준 호출을 지원한다. Destek_değer klip, dış_değer dosya 적재와 시험은 [Java ilerleme ortam BeniOku](Belgeler/Java_IDE.md)에 있다.

네이티브 셸에서 `apps`, `run hello first second`, `net`, `run netcheck`를 사용할 sayı 있다. 독립 ELF를 ring 3에 적재하고 `int 0x80` 호출을 통해 metinÇıktısı·bağımsız_değişkenler·UDP 네트워크를 제공한다. 별도 konak 터미널에서 `python3 os/araçlar/yankı_veri.py --port 9000`을 실행한 BACK_değer 게스트에서 `run udp 10.0.2.2 9000 hello`로 fiili_veri 왕복을 확인한다. 새 program_f5044b9b yazmaç_girdi, API 및 제한은 [kullanıcı_alanı yürütmek_komut·네트워크 BeniOku](os/kullanıcı_alanı/BeniOku.md)를 참고한다. geçerli_öğe QEMU RTL8139·statik_değer IPv4·UDP 전용이며 TCP/DNS는 미지원이며, 전용 IDE depo_değer 형식과 POSIX dosya/UDP 일부 기능을 추가했다.

`make vbox`는 `jkoros operating system` 전용 VM을 만들고 디스크 없이 ISO로 부팅한다. yürütmek_komut 중이면 유지하고, depo_değer·일시정지 상태이면 재개하며, 꺼져 있을 때만 새 ISO를 빌드해 연결한다. VirtualBox에서 부팅과 셸의 kullanıcı_alanı program_f5044b9b 실행을 확인했다. 다만 geçerli_öğe VirtualBox용 네트워크 드라이버는 없어 네트워크 장치를 비활성화한다. UDP 시험에는 `make run`을 사용한다. 상태별 동작과 새 oluştur 반영 방법은 [VirtualBox yürütmek_komut BeniOku](Belgeler/VirtualBoxİleBaşlatma.md)에 있다.

기존 관리 커널만 시험하려면:

```sh
cd /home/user/jkoros
make -f açmak_girdi.mk Denetimler
make -f açmak_girdi.mk konak
```

`konak`는 여전히 JVM 관리 계층의 Eylem 시험이다. `make -f açmak_girdi.mk BLD_RESİM`는 새 `os/`의 제한형 네이티브 çekirdek_değer ISO를 만든다. 기존 `eski_kaynak/`의 dosya_sistemi·işlem_değer·ağ_Yığın gerçekleme 전체를 이 ISO에 이식했다는 의미는 아니다.

Türkçe işlev_değer·değişken_değer·dosya 이름과 fiili_veri C API는 [posix-kor](posix-kor/BeniOku.md)에 있다. 게스트 Java에서는 `FileInputStream`·`FileOutputStream`의 단일 bayt_değer 입출력도 지원한다. 전체 POSIX·OpenJDK·Swing 지원으로 확대된 것은 아니다.

dış_değer 배포용 `pack.sh` / `unpack.sh`와 자동 bağımlılıklar 복원은 [dağıtım_değer BeniOku](distribution/README.md)를 참고하세요.
