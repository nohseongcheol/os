# Raspberry Pi 4 Öz Java çekirdek_değer — kullanıcı_alanı yürütmek_komut temel

geçerli_öğe Öz 코드의 COSL 상업 koşul, 제3자 고지 및 LGPL uçNoktayıYenidenBağla 자료는 [COSL dağıtım_değer BeniOku](COSLDağıtımKılavuzu.md)를 참고한다. geçiş_mod öncekiDeğer GPL 구성의 판단은 [Önceki_öğe 라이선스 검토](lisans_inceleme.md)에 기록했다.

Türkçe iletişim·özel_durum 사용법은 [Türkçe Java API](YerelJava/BeniOku.md), işlev_değer·değişken_değer·dosya 이름의 변경과 어원 근거는 [adlandırma BeniOku](adlandırma/BeniOku.md)를 참고한다.

Linux 없이 부팅하는 Öz AArch64 커널이다. Java AOT çekirdek_değer 위에 **komut_satırı kabuk, 게스트 Java derleyici·JVM, MicroPython, EL0 C++ yürütmek_komut, dosya·UDP 루프백 시스템 çağrıYap, 여러 hangılMetni GUI uçbirim·vi Düzenleyici·Swing 부분집합**을 제공한다. 커널의 dosya veri/정책·루프백 devir_değer·kabuk 상태는 Java, ekran 합성·piksel değiştirmek_değer·işaretçi·클리핑도 Java로 구현하며, CPU/MMU/cihaz_değer 경계와 uçbirim·karakter_değer ekranıBoya 연결은 C와 어셈블리다.

**전체 JDK/JRE·CPython·표준 C++ 런타임·Swing 이식은 아직 완료되지 않았다.** 기존 [ARM64 Linux 실행판](../rpi4/README.md)의 OpenJDK/Python 패키지를 이 Öz 커널에 탑재했다고 표시하지 않는다.

새로운 게스트 `cc`/`jaot`, JAR 직접 yürütmek_komut, lwIP TCP/UDP와 FTP는 [FTP·C·JAR·AOT 매뉴얼](DosyaAktarımıVeDerleme.md)을 참고한다. 게스트 SSH·VNC와 Pi4 GENET/PHY·DHCP 드라이버를 추가했다. **SSH·VNC는 QEMU에서 검증하며, fizikselDonanım Pi4의 kablolu_değer 송수신은 아직 미검증이다.** yürütmek_komut·cxn_e05f319b·parola_değer 확인은 [dış_değer cxn_e05f319b BeniOku](dış_cxn_kılavuz.md)에 정리했다.

셸은 EL1 çekirdek_değer, `java` 등 kullanıcı_alanı yürütmek_komut 파일은 EL0에서 실행한다.
`ps`·`top`의 표시와 sınırDeğeri, QEMU 네트워크 yürütmek_komut·cxn_e05f319b 방법 및 fiili_veri 검증은
[yürütmek_komut 계층과 dış_değer iletişim durumuİncele](ÇalışmaZamanıVeDışAğDenetimleri.md)을 참고한다.

ELF는 확장자가 아닌 fiili_veri yürütmek_komut 형식으로 검사한다. `./Selamlama`처럼 확장자 없이 실행하며, 제한된 Linux ARM64 statik_değer ELF는 `run --linux dosya_adı_SMS`으로 실행한다. [ELF·Linux ABI Destek_değer 범위와 동일 바이너리 sınamalar](yürütülebilir_ABI.md).

GUI와 네트워크는 `python3 araçlar/yürütmek_komut.py --desktop --network`로 함께 사용한다. Java·C·Python의 Türkçe örnek 13개는 [jkoros/example](../../example/README.md)에 있으며, **게스트 makine_başlatma 시 `/example/java`, `/example/c`, `/example/python`에 자동으로 준비된다.** `example java|c|python`으로 지운 예제를 복원할 sayı 있다. Remmina에서 **F9/Shift+Space/한·sıfır_işlenen tuş_değer**로 `[EN]`↔`[KO]` 두벌식을 전환한다(`help ko`). `make test-examples`는 같은 GUI VM에서 FTP·fiili_veri TCP/UDP·dosya bayt_değer·그래픽 픽셀을 검증한다.

게스트에서 `cd /example/java` sonrakiDurum `java PencereÖrneği`로 Türkçe Swing 예제를 실행한다. uçbirim 모서리에 마우스를 대고 **sol 버튼으로 끌면 크기가 바뀐다**. `terminal size`는 geçerli_öğe SÜTUN_değer·SATIR_değer 수를 보여 준다.

## geçerli_öğe Destek_değer klip

| 기능 | gerçekleme·시험한 klip | 아직 desteklenmiyor |
|---|---|---|
| makine_başlatma | Pi4 AArch64 EL1, UART, SD용 BLD_RESİM, QEMU raspi4b makine_başlatma | fiili_veri Pi4 보드에서의 펌웨어 makine_başlatma sınamalar |
| Java çekirdek_değer | statik_değer Java 부분집합 → freestanding C → AArch64 AOT | 전체 Java nesne_değer/özel_durum/GC/JVM/표준 kitaplık |
| Java ilerleme araçlar | 게스트 Öz `javac`/`java`, JVM 0.4/JAR: 다중 Sınıf_değer·nesne_değer·상속·özel_durum·GC·일부 컬렉션·Thread·IPv4 Socket/UDP·Swing 일부 API, Türkçe kitaplık. 게스트 컴파일러는 statik_değer Java 부분집합 | 전체 JDK/JRE·HotSpot·Java SE·임의의 모든 JAR·AWT/Swing 전체 |
| Python | fiili_veri MicroPython 1.24.1 EL0 Taşıma, kaynak_ağaç derlemek_kaynak/yürütmek_komut, Sınıf_değer·özel_durum·GC·큰 bilgi·Unicode·dosya·UDP/ekran Bağlan | CPython, pip, C uzantı_değer, 부동소수점, 일반 OS/스레드/yuva_değer modül_değer, devralmak REPL |
| kabuk | UTF-8 Düzenle_değer·LOG_KAYIT·Bitenler_değer, 디렉터리·dosya komut, değişken_değer·koşul·betik_değer, 16 KiB 순차 파이프·리다이렉션, ELF yürütmek_komut | 전체 POSIX sh/Bash, göreviYap denetim_değer·동시 프로세스·PTY |
| C/AOT derlemek_kaynak | 게스트 TinyCC 및 statik_değer Java 부분집합 `jaot` → Öz ARM64 ELF | 전체 libc·모든 Java Sınıf_değer AOT |
| C++ | 독립 ELF64를 EL0에서 yürütmek_komut; statik_değer 생성자, RAII 소멸자, FP/SIMD, Türkçe dosya/루프백 çağrıYap | libc/libstdc++, STL, C++ özel_durum·RTTI·동적 Bağlan |
| kullanıcı_alanı korumak_değer | 4 KiB 페이지, KOD_değer RX/veri RW·NX, çekirdek_değer·MMIO 차단, guard page, 잘못된 işaretçi Denetimler | 다중 kullanıcı_alanı izin_değer, 일반 프로세스/스레드 스케줄러 |
| yürütmek_komut zaman_değeri sınırDeğeri | GIC-400 타이머로 무한 öğe_değer_58902391 Çıkış_program; devralmak artış_değer 대기는 기한 yenilemek, 터미널별 EL0 program_f5044b9b 중단·özgeçmiş_yürütme | 일반적인 선점형 다중작업. 긴 çekirdek_değer çağrıYap 도중에는 종료가 지연될 sayı 있음 |
| dosya | Java RAM dosya 64개 × 16384바이트, 루트를 포함한 디렉터리 16개, eş_değer/절대 yol 63바이트, tanımlayıcı_girdi 16개 | izin_değer, 디스크/SD 영속 depo_değer |
| 네트워크 | lwIP IPv4 TCP/UDP/ARP/ICMP, SLIP, GENET/PHY·DHCP gerçekleme, 게스트 FTP·SSH·VNC | GENET fizikselDonanım doğrulamak_5fb2b747, Wi-Fi, DNS, 일반 TLS yuva_değer, RDP |
| GUI | enBüyükDeğer 네 uçbirim Pencere, seçim_değer·taşımak_değer_83b651b8·X Kapat, hangılMetni yazı_tipi_değer, Swing 부분집합; 게스트 VNC ekran·artış_değer·두벌식 | fizikselDonanım USB artış_değer, 전체 AWT/Swing·Java2D·Pencere 관리 정책 |
| göreviYap yazışma_değer | çekirdek_değer göreviYap 2개와 주 göreviYap; JVM 내부 yazışma_değer enBüyükDeğer 4개, start/join/yield·synchronized | pthread, SMP, Java Thread 전체 API |
| 다국어 | UTF-16 리터럴→UTF-8 UART, hangılMetni·일본어·아랍어·이모지, UTF-8 dosya_adı_SMS/veri_birimi | GUI의 일반 다국어 조판 |

yürütmek_komut 버튼 화면은 5×7 영문 글꼴을 쓰며, uçbirim 창은 Noto CJK/DejaVu에서 생성한 hangılMetni·Unicode 비트맵 글꼴을 쓴다. UART와 fiili_veri 프레임버퍼의 hangılMetni 표시를 시험한다. 루프백은 동일 çekirdek_değer 내부의 veri_birimi 전달이며 IP 패킷을 Ethernet으로 내보내는 드라이버가 아니다. 바깥 IPv4는 lwIP TCP/UDP 스택으로 yardımcıDeğer UART SLIP 경로를 사용한다. `python3 araçlar/yürütmek_komut.py --network`로 QEMU NAT를 연결하고 `ftpd start`로 서비스를 시작한다.

Java의 정확한 API·문법·yürütmek_komut 제한과 Türkçe 사용법은 [Öz JVM과 Türkçe kitaplık](JavaÇalışmaOrtamı.md)에 정리했다. Sınıf_değer dosya/JAR 배포는 [YerelJava](YerelJava) 소스에서 재현한다. 기존 Linux판 `Türkçe.Java`와 별도인 `Türkçe.Öz` 패키지다.

**vi·여러 Pencere·Swing·hangılMetni Java/Python/C/C++·posix-kor 예제는 [hangılMetni ilerleme 매뉴얼](GeliştirmeKılavuzu.md)에 정리했다.**

GUI uçbirim yürütmek_komut·단축키·kabuk komut·제한은 [셸과 uçbirim 사용법](kabuk_VE_Terminal.md)에 정리했다.

## geçerli_öğe 컴퓨터에서 yürütmek_komut

```sh
cd /home/user/jkoros/platforms/rpi4-native
make test
make run
```

Çıkış_program: **Ctrl+A Sonraki_öğe X**. 게스트 C/AOT araçlar 빌드에는 `make rpi-prepare`로 준비한 ARM64 SDK 헤더와 libgcc aritmetikDeğer yardımcıDeğer 함수도 필요하다. libc나 Linux 커널을 게스트에 넣는 것은 아니다. konak 도구는 JDK 11 이상, Python 3.6 이상, Clang/Clang++, AArch64 GNU binutils, Make, `libnewlib-dev` 헤더다. MicroPython은 `/usr/include/newlib` 헤더를 사용하며 다른 위치는 `NEWLIB_INCLUDE`로 지정한다. newlib 런타임을 Taşıma·링크한 것은 아니다. derleyici 의미 비교에는 GCC/UBSan도 사용한다. 기존 `../rpi4/build/host`의 QEMU 11.0.3이 있으면 이용하며, 그렇지 않으면 PATH의 QEMU를 사용한다. `QEMU_AARCH64=/절대/yol/qemu-system-aarch64`로 지정할 수도 있다. `raspi4b` Destek_değer 여부를 확인한 sonrakiDurum 실행한다.

명령은 **Enter를 눌러 yürütmek_komut**한다. 기존 한 karakter_değer 명령도 Enter가 필요하다.

```text
javac Hello.java
java Hello "hangılMetni bağımsız_değişkenler 😀"
python hello.py
python -c 'print(2**100)'
ls
cat python.txt
run cpp
net test
gui
```

| komut | Eylem |
|---|---|
| `help` / `info` | komut·fiili_veri gerçekleme Durum_değer |
| `ls` / `cat FILE` / `rm FILE` | RAM dosya girdi_Liste·içerik_değer·삭제 |
| `vi FILE` | kullanıcı_alanı bölge_değer vi 부분집합, hangılMetni Düzenle_değer·depo_değer·검색·되돌리기 |
| `edit FILE` | dosya 전체를 새로 artış_değer; 단독 `.` 줄로 depo_değer, Ctrl-C로 İptal_işlem |
| `javac FILE.java` / `java CLASS [ARGS]` | Öz 제한형 Java derlemek_kaynak·yürütmek_komut |
| `python FILE.py [ARGS]` / `python -c 'CODE'` | MicroPython derlemek_kaynak·yürütmek_komut |
| `load FILE` / `hex FILE` | 16진수 바이너리 artış_değer/metinÇıktısı; 입력은 단독 `.` 줄로 depo_değer |
| `run FILE.elf [ARGS]` / `run cpp` | 업로드한 Öz ABI ELF / 내장 C++ örnek |
| `net test` / `tasks` / `selftest` | UDP 루프백 / 협력식 göreviYap / EL0 korumak_değer sınamalar |
| `gui` / `terminal` | yürütmek_komut ekran / hangılMetni GUI uçbirim; F12로 uçbirim Aç·Kapat |
| `samples` | 삭제한 varsayılan_değer örnek kurtarmak_Durum; 기존 파일은 보존 |

예를 들어 `edit Selamlama.java`를 입력한 Sonraki_öğe tabanDeğeri 소스를 입력한다.

```java
public class Selamlama { public static void main(String[] args) { int değer = 7; System.out.println("hangılMetni=" + değer); } }
```

그다음 단독 `.` 줄로 저장하고 `javac Selamlama.java`, `java Selamlama`를 실행한다. 편집기는 기존 파일에 커서를 이동하는 방식이 아니라 전체 교체 방식이다. İptal_işlem·잘못된 16진수·kapasite_değer 초과는 원본을 보존한다. 줄은 4096바이트, 파일은 16384바이트, yürütmek_komut 인수는 enBüyükDeğer 8개·각각 UTF-8 255바이트다. 일반 komut 인수는 enBüyükDeğer 32개다. Alıntı·백슬래시·kabuk değişken_değer·파이프·리다이렉션 범위는 [kabuk Açıklama](kabuk_VE_Terminal.md)을 참고한다.

GUI 터미널은 다음과 같이 실행하고 Remmina에서 **VNC**, ADRES **127.0.0.1:5902**로 연결한다. 키보드·hangılMetni Unicode artış_değer·명시적 yapıştırmak_değer·yürütmek_komut 버튼의 마우스 클릭을 QEMU 도구가 UART에 전달한다.

```sh
make desktop
# GUI + 네트워크: python3 araçlar/yürütmek_komut.py --desktop --network
# 다른 donanım_taşımak: python3 araçlar/yürütmek_komut.py --desktop --port 5903
```

종료는 실행한 konak 터미널에서 Ctrl+C다. 기존 `python3 araçlar/yürütmek_komut.py --vnc 127.0.0.1:2`는 ekran 보기와 별도 UART 입력을 유지한다. `make run`은 일반 UART 셸이다. fiili_veri Pi4 USB 입력기는 아직 없으며, VNC Bağlan 도구는 QEMU 시험용이다.

GUI의 다섯 버튼은 fiili_veri C++/UDP ELF yürütmek_komut, `Hello.java` derlemek_kaynak sonrakiDurum JVM yürütmek_komut, `hello.py` yürütmek_komut, GUI uçbirim 열기를 수행한다. 한 번에 한 프로그램이 CPU에서 실행되며 일반 실행에는 약 2초 기한이 있다. vi·Swing은 devralmak 대기에서 기한을 갱신하고 다른 터미널로 전환할 때 Bellek_veri·CPU 문맥을 보관한다. kabuk·편집기에서 입력을 기다리는 시간에는 이 제한이 적용되지 않는다.

## fiili_veri 산출물과 Pi4 SD BLD_RESİM

```sh
make image   # çekirdek_değer, SD BLD_RESİM, makine_başlatma ZIP, 사용자용 SDK
make sdk     # SDK만 yeniden_denemek_değer oluşturmak
```

| yol | 용도 |
|---|---|
| `build/kernel8.img` | Öz çekirdek_değer 기계어, 적재 ADRES 0x80000 |
| `build/kernel.elf`, `kernel.map` | çekirdek_değer simge_değer·bağlama_düzeni |
| `build/user/demo.elf` | kullanıcı_alanı mod_değer C++ dosya/yığın_değer/kayan_nokta_değer/그래픽 örnek |
| `build/user/network.elf` | kullanıcı_alanı mod_değer C++ UDP 루프백 örnek |
| `build/user/java-tools.elf` | Öz Java 부분집합 derleyici/JVM, 전체 JDK/JRE 아님 |
| `dist/jkoros-native-korean.jar` | konak javac용 Türkçe API Sınıf_değer; 같은 클래스가 Öz JVM에도 내장됨 |
| `dist/jkoros-native-korean-sources.zip` | Türkçe API Java kaynakKod |
| `build/user/vi.elf` | Öz UTF-8 vi komut 부분집합 Düzenleyici |
| `build/user/python.elf` | Öz ABI용 MicroPython 1.24.1, CPython 아님 |
| `build/user/fault.elf` | 의도적 침범/무한 반복을 수행하는 korumak_değer sınamalar 전용 |
| `build/libposix-kor-arm64.a` | **çekirdek_değer 내부**에서 Java dosya 구현을 직접 부르는 기존 Bağlan |
| `build/libposix-kor-user.a` | **EL0 kullanıcı_alanı program_f5044b9b**에서 SVC로 dosya/루프백을 호출하는 새 Bağlan |
| `dist/jkoros-native-rpi4.img` | 128 MiB MBR/FAT32 SD BLD_RESİM |
| `dist/jkoros-native-rpi4-boot.zip` | FAT32 makine_başlatma 파티션에 복사할 dosya Grup_değer |
| `dist/jkoros-native-aarch64-sdk.tar.gz` | 사용자용 헤더·çalıştır KOD_değer·kitaplık·링커 betik_değer·örnek |
| `dist/manifest.json`, `build/build.json` | SHA256과 fiili_veri Destek_değer Durum_değer |

이미지는 확인된 공식 Pi makine_başlatma 묶음에서 `start4.elf`, `fixup4.dat`, Pi4 DTB와 disable-bt overlay를 가져온다. Linux kernel/initramfs/rootfs는 넣지 않는다. 펌웨어·MicroPython·uçbirim yazı_tipi_değer 라이선스와 yazı_tipi_değer origin_değer 해시도 동봉한다. dosya oluşturmak 스크립트는 물리 디스크에 기록하지 않는다.

예비 microSD에 BLD_RESİM LOG_KAYIT 도구로 `.img`를 기록하거나 FAT32 makine_başlatma 파티션 최상위에 ZIP 내용을 푼다. BLD_RESİM 기록은 선택한 카드의 기존 내용을 지우므로 대상을 확인한다. Pi4 varsayılan_değer EEPROM SD 부팅을 전제로 한다. UART는 **3.3V TTL, 115200 8N1**, GPIO14/TXD(8번)→어댑터 RX, GPIO15/RXD(10번)→TX, GND(6번) 연결이다. GPIO에 5V 신호를 연결하지 않는다.

**fizikselDonanım Pi4 부팅은 미검증이다.** QEMU `-kernel`은 SD의 VideoCore 펌웨어를 실행하지 않고 커널을 직접 적재한다. SD dosya 구성·çekirdek_değer 체크섬 검사와 물리 Pano makine_başlatma 검증은 별개다. MMU kullanmak_değer 전에는 펌웨어의 캐시/MMU가 꺼져 있고 EL1 또는 EL2로 진입하는 통상 makine_başlatma 조건을 전제로 한다. üçDeğeri yardımcıDeğer 코어는 대기시키며 한 코어만 사용한다.

## C++와 Türkçe API kullanmak_değer

SDK를 풀고 호스트에서 컴파일한다.

```sh
tar -xzf dist/jkoros-native-aarch64-sdk.tar.gz -C build
cd build/jkoros-native-sdk
python3 compile.py examples/DosyaÖrneği.cpp -o demo.elf
python3 compile.py examples/İletişimÖrneği.cpp -o network.elf
```

진입점은 `extern "C" int Start_kullanıcı_program(int)`이다. kullanıcı_alanı C++는 FP/SIMD를 사용할 sayı 있다. çekirdek_değer C/Java AOT는 일반 레지스터만 사용하므로 özel_durum işlem_değer_girdi 중 kullanıcı_alanı FP 상태를 건드리지 않는다. kullanıcı_alanı giriş_noktası_değer 시 FP 상태를 초기화하고 çekirdek_değer 복귀에 필요한 상태를 보존한다.

```cpp
#include "Dosya_ABI.h"
extern "C" int Start_kullanıcı_program(int) {
    int dosya = açık_Dosya("Selamlama.txt", R_W | YoksaOluştur | kesmek_içindekiler, 0600);
    if (dosya < 0) return 1;
    const char içerik_değer[] = "안녕하세요";
    int sonuç = yazma_Dosya_veri(dosya, içerik_değer, sizeof(içerik_değer) - 1);
    Kapat_Dosya(dosya);
    return sonuç == sizeof(içerik_değer) - 1 ? 0 : 2;
}
```

[dosya örnek](kullanıcı_alanı/DosyaÖrneği.cpp)와 [iletişim örnek](kullanıcı_alanı/İletişimÖrneği.cpp)birinciİşlenen fiili_veri makine_başlatma sınamalar 대상이다. `Dosya_ABI.h`의 이름은 커널용/사용자용 tümünüDerle 같지만 **링크하는 라이브러리가 다르다**. 사용자용은 `svc #0`으로 호출하고 dosya işlem_değer_girdi 및 루프백 전달은 Java 커널에서 실행한다. `ağ_ABI.h`의 yuva_değer 함수는 geçerli_öğe 사용자용 라이브러리에 구현돼 있다.

새 프로그램은 çekirdek_değer 재빌드 없이 `load FILE.elf`와 `run FILE.elf`로 실행한다. 호스트에서 Sonraki_öğe 도구를 사용하면 **새 QEMU를 부팅해 업로드한 fiili_veri 바이트를 재확인한 BACK_değer 게스트에서 yürütmek_komut**하고 종료한다. 이 도구의 새 VM에서 만든 RAM 자료는 종료할 때 사라진다.

```sh
cd /home/user/jkoros/platforms/rpi4-native
python3 araçlar/yürütmek_Dosya.py build/jkoros-native-sdk/demo.elf
python3 araçlar/yürütmek_Dosya.py örnek/Hello.java "hangılMetni bağımsız_değişkenler"
python3 araçlar/yürütmek_Dosya.py örnek/hello.py
```

이 경로는 16KiB 이하의 `.elf`, `.java`, `.class`, `.py`를 지원한다. 큰 내장 Java/MicroPython ELF 자체는 çekirdek_değer 묶음에 포함되어 이 dosya 한도를 적용받지 않는다. **C++ 컴파일러는 konak SDK의 Clang++**이며 게스트 내부 GCC/Clang 컴파일러는 아직 없다. SDK만으로 일반 Linux 프로그램을 실행할 수는 없다. Linux ELF, 동적 kitaplık, PT_TLS, PT_INTERP, PT_DYNAMIC, yürütmek_komut·Yazma 겸용 세그먼트는 로더가 거부한다. 구체적인 çağrıYap Dizin·ADRES klip·오류는 [kullanıcı_alanı ABI](kullanıcı_Ara_ABI.md)를 참고한다.

RAM 파일은 재부팅 시 사라진다. `commit_Dosyalar`은 -1과 ENOSYS를 반환한다. 파일의 mode 인수를 저장하지 않으며 izin_değer·dup/fcntl은 없다. 디렉터리와 eş_değer/절대 경로는 같은 RAM 저장소에서 처리한다. UDP 전문은 enBüyükDeğer 512바이트, 소켓은 8개, almak_değer 큐는 소켓당 4개다. 수신할 자료가 없거나 큐가 가득 차면 EAGAIN을 반환한다. kullanıcı_alanı Çıkış_program 시 열린 dosya 서술자와 소켓을 회수한다.

## doğrulamak_5fb2b747 sonuç

`make test-jvm`은 9개 프로그램을 OpenJDK와 fiili_veri Öz 커널에서 실행해 결과를 비교한다. `make test`에도 포함된다. 별도 `araçlar/önyüklemeyiSına.py`는 Java dikdörtgen API의 fiili_veri ekran 픽셀까지 검사한다. `make test-shell`, `make test-desktop`은 새 셸과 fiili_veri VNC artış_değer·hangılMetni uçbirim 화면을 검사하며 `make test`에도 포함된다.

`make test-windows`, `make test-swing`, `make test-stream`, `make test-coding`도 제공하며 `make test`에 포함된다.

`make test`는 OpenJDK와 AOT işlem_değer_c96707fb sonuç 비교, 런타임 hata 중단, desteklenmiyor Java 거부와 함께 별도 QEMU VM에서 다음을 검사한다.

- 기존 Java çekirdek_değer hesap·UTF-8·C++ 직접 çağrıYap·협력식 göreviYap 및 프레임버퍼.
- 손상/잘못된 ABI/ADRES 초과/겹친 페이지/W+X 등 ELF reddetmek_değer 사례 22개.
- EL0 C++ 생성자·RAII·kayan_nokta_değer işlem_değer_c96707fb·dosya·yığın_değer 및 잘못된 시스템 çağrıYap işaretçi.
- çekirdek_değer/KOD_değer/MMIO Yazma·erişim_girdi, NX işlenen_Yığın·NULL yürütmek_komut, guard page, 특권 komut 차단.
- SVC를 호출하지 않는 무한 반복을 타이머로 종료한 sonrakiDurum bilgi_teknolojisi_normal program_f5044b9b 재실행.
- öğe_değer_58902391 yürütmek_komut 시 dosya/yuva_değer 누수 방지, UDP 왕복·보낸 ADRES·잘린 almak_değer·큐 포화·빈 veri_birimi·desteklenmiyor iletişim hata.
- kabuk Düzenle_değer·İptal_işlem·16진수 업로드/다운로드·kullanıcı_alanı ELF 실행과 잘못된 ELF reddetmek_değer.
- 게스트 Java → OpenJDK `-Xverify:all`, OpenJDK → 게스트 JVM 교차 yürütmek_komut, hangılMetni Sınıf_değer·değişken_değer·dosya_adı_SMS.
- 여러 Pencere·vi depo_değer·Düzenle_değer·İade_köprü·kullanıcı_alanı Durum_değer 중단/özgeçmiş_yürütme, Swing hangılMetni artış_değer·이벤트·X Kapat, 연결형 루프백, C/C++ hangılMetni SDK örnek.
- MicroPython Unicode·큰 bilgi·Sınıf_değer·GC öğe_değer_58902391·dosya import·özel_durum·dosya·UDP 왕복·zaman_değeri 초과 sonrakiDurum 복귀.
- GUI seçim_değer taşımak_değer_83b651b8, C++/UDP/Java/MicroPython 버튼 yürütmek_komut, 콘솔 복귀 및 fiili_veri 프레임버퍼 픽셀/yazı_tipi_değer.
- 디렉터리·değişken_değer·koşul·dosya komut·betik_değer·순차 파이프·리다이렉션·kapasite_değer 초과 kurtarmak_Durum, Python stdin/EOF와 Java/Python stdout.
- komut LOG_KAYIT·긴 hangılMetni artış_değer Düzenle_değer·Bitenler_değer·uçbirim 스크롤, 그래픽 program_f5044b9b Çıkış_program sonrakiDurum Pencere 복원, fiili_veri VNC Unicode tuş_değer·yapıştırmak_değer·마우스.

[çekirdek_değer sınamalar LOG_KAYIT](build/verification/implementation-test.log), [kabuk sınamalar](build/verification/shell/report.json), [VNC sınamalar](build/verification/desktop/report.json), [makine 판독 sonuç](build/verification/report.json), [seriDeğer LOG_değer](build/verification/serial.log), [GUI ekran](build/verification/gui-python.png)을 확인할 sayı 있다. VNC RFB 3.8 Bağlan 및 640×480 ekran 정보도 검사한다. [SDK 재컴파일 sonuç](build/verification/sdk.json)는 두 예제의 giriş_noktası·적재 세그먼트·ABI note가 makine_başlatma 시험한 ELF와 일치함을 확인한다. simge_değer 등 비적재 메타데이터를 포함한 dosya 전체의 SHA256까지 같다고 의미하지는 않는다.

## Java와 Python의 정확한 klip

Öz `javac`는 버전 49 `.class`를 생성하며 JVM은 Destek_değer 명령으로 구성된 버전 45–52 클래스를 실행한다. statik_değer işlev_değer·재귀·int/boolean/char/String·koşul/öğe_değer_58902391·dize_değer 결합과 일부 dosya 스트림을 지원한다. UTF-8 문자열과 Karakterler 리터럴, ASCII 및 현대 hangılMetni 음절/bileşimDeğeri jamoDeğeri 식별자를 처리한다. Unicode tanımlayıcı_değer 전체 arama_tablosu·Unicode kaynak_ağaç 이스케이프는 구현하지 않았다. 게스트 kaynak_ağaç 컴파일러는 일반 nesne_değer·özel_durum·Thread 구문을 아직 컴파일하지 못한다. konak `javac --release 8`로 만든 Destek_değer 부분집합 클래스는 Öz JVM 0.4의 nesne_değer·özel_durum·Thread·UDP와 Türkçe API를 사용할 sayı 있다. Swing은 문서화한 Öz API 부분집합을 제공하며 JAR 로더는 제공하지만 전체 AWT/Swing·JDK 표준 라이브러리는 없다. 정확한 범위는 [Öz JVM Açıklama](JavaÇalışmaOrtamı.md)이 기준이다. 상세 Dil 범위는 [공유 Java araçlar Açıklama](../../Belgeler/Java_IDE.md)을 참고하되, 그 문서의 x86 kabuk/depo_değer/실행시간과 이 ARM64 판의 차이에 유의한다.

MicroPython은 공식 **1.24.1 kaynak_ağaç**를 Öz AArch64 EL0/SVC 대상으로 빌드했다. Python 문법의 işlev_değer·Sınıf_değer·özel_durum·리스트/sözlük·Unicode·GC·가변 duyarlık_değer 정수를 제공한다. geçerli_öğe 구성은 bilgi 빌드로 `float`, `complex`, `math`birinciİşlenen 없으며 CPython 전체 표준 kitaplık, pip, subprocess, threading, 일반 socket과 varsayılan_değer `open()` dosya 객체는 제공하지 않는다. `python FILE.py` 및 `-c` 실행만 제공하며 REPL은 아직 없다. 각 실행의 nesne_değer·모듈은 Çıkış_program 시 회수되고 RAM 파일만 Sonraki_öğe 실행에 남는다.

`import jkoros`로 Sonraki_öğe 시스템 연결을 쓴다. tümünüDerle SVC를 통해 Öz Java 커널에 접근한다.

| işlev_değer | Eylem |
|---|---|
| `stdin(limit)` | geçerli_öğe 표준 입력에서 enBüyükDeğer limit바이트(0…16384)를 bytes로 okumaSonucu; EOF는 빈 bytes, UART veri 없음은 OSError(11) |
| `read(name)` | eş_değer/절대 RAM 경로의 dosya 전체를 bytes로 okumaSonucu |
| `write(name, data)` | str/bytes 버퍼를 RAM 파일에 새로 depo_değer, 쓴 bayt_değer sayı İade_KR |
| `remove(name)` | RAM dosya 삭제 |
| `rect(x, y, w, h, color)` | 선택한 fiili_veri ekran Boyut 안의 dikdörtgen çizim_değer; 기존 보드의 RGB32 değer |
| `ticks_ms()` | makine_başlatma sonrakiDurum milisaniye, 32비트 Döngü_değer |
| `udp_open(port)` | 127.0.0.1의 UDP yuva_değer Aç/BIND_uç_nokta; 0은 자동 donanım_taşımak |
| `udp_send(fd, port, data)` | 루프백 hedef_değer 포트에 str/bytes 버퍼 devir_değer |
| `udp_recv(fd)` | `(bytes, 보낸포트)` İade_KR; 비어 있으면 `OSError(11)` |
| `udp_close(fd)` | yuva_değer Kapat |

```python
import jkoros
first = jkoros.udp_open(9401)
second = jkoros.udp_open(9402)
jkoros.udp_send(first, 9402, b"hello")
print(jkoros.udp_recv(second))  # (b'hello', 9401)
jkoros.udp_close(first)
jkoros.udp_close(second)
```

Taşıma KOD_değer: [python/](PYTHON_köprü/), [kullanıcı_alanı Java Bağlan](kullanıcı_alanı/javaKöprüsü.c). 공식 [MicroPython Taşıma BeniOku](https://docs.micropython.org/en/latest/develop/porting.html)를 참고했다. kaynak_ağaç URL·özet_Dosya·라이선스는 [vendor BeniOku](vendor/README.md)에 기록했다.

## 남은 göreviYap

| Sonraki_öğe aşama_değer | tamamMı işlem_kök |
|---|---|
| 영속 depo_değer·yürütmek_komut dosya artış_değer | SD/MMC 및 디스크 dosya 시스템, 시스템/kullanıcı_alanı 볼륨; geçerli_öğe ELF dosya 실행은 RAM에 한정 |
| 일반 프로세스·스레드 | 프로세스별 ADRES ADRES_bölge, 선점 스케줄러, TLS, eşitlemek/bekle_değer, 신호, mmap/mprotect |
| libc와 C++ 런타임 | Öz ABI용 libc, malloc/free, 표준 G_Ç·Saat·ortam·locale, libstdc++/özel_durum işlem_değer_girdi doğrulamak_5fb2b747 |
| CPython | 해당 libc와 OS API 대상으로 Taşıma·교차 빌드하고 dosya/Unicode/스레드/yuva_değer sınamalar |
| OpenJDK/JRE | HotSpot OS katman_değer_e65604ef, GC/JIT/스레드/신호/동적 연결과 Java 네이티브 kitaplık Taşıma; javac/java fiili_veri yürütmek_komut |
| dış_değer 네트워크 | 추가한 GENET/PHY·DHCP 드라이버의 fiili_veri Pano 송수신 doğrulamak_5fb2b747, DNS·Wi-Fi |
| GUI uzantı_değer | USB HID, 게스트 입력기·Karakterler 조판, Swing Pencere Boyut 조절·클리핑 uzantı_değer, 전체 AWT/Swing Taşıma |

이 표는 남은 작업이며 gerçekleme tamamMı 목록이 아니다. QEMU Pi4 모델에는 GENET Ethernet과 PCIe root port가 없어 dış_değer 네트워크 드라이버는 fizikselDonanım 검증도 필요하다. [QEMU cihaz_değer 지원표](https://www.qemu.org/docs/master/system/arm/raspi.html)

donanım_değer 및 ABI 참고: [BCM2711 donatı](https://datasheets.raspberrypi.com/bcm2711/bcm2711-peripherals.pdf), [Pi4 GIC ADRES](https://github.com/raspberrypi/linux/blob/rpi-6.12.y/arch/arm/boot/dts/broadcom/bcm2711.dtsi), [mailbox sözleşme_değeri](https://github.com/raspberrypi/firmware/wiki/Mailbox-property-interface), [Arm ELF64](https://github.com/ARM-software/abi-aa/blob/main/aaelf64/aaelf64.rst), [Arm FP denetim_değer 레지스터 Tanım_değer](https://github.com/ARM-software/arm-trusted-firmware/blob/master/include/arch/aarch64/arch.h).


## Türkçe C veri_türü·Python hata·paket_iş yükle_değer

C 네트워크 API는 `struct bulut_yuva_ADRES`, enum 상수와 fiili_veri Türkçe 함수로
구현한다. makro_değer 별칭을 사용하지 않으며 Önceki_öğe pk_* ABI도 유지한다.
Python 예제는 `sistem_hatası`, `hata.Dizin`, `hata.Açıklama`을 사용한다.

`python3 araçlar/yürütmek_komut.py --desktop --network --pip`로 시작하면 게스트에서
`pip install micropython-bisect==3.3.3`을 사용할 sayı 있다. 현재는 konak 중계를
이용하는 제한형 MicroPython kaynak_ağaç 설치기이며 CPython pip·자동 bağımlılıklar 해결·C 확장은
미지원이다. 설치한 `/lib` 자료는 RAM이다. [사용법과 sınırDeğeri](PYTHON_paket_iş.md).

## ekran Boyut seçim_değer

`python3 araçlar/yürütmek_komut.py --desktop --network --resolution 1920x1080`으로 Full HD 화면을 사용한다. 기본값은 640×480이며 1280×720도 가능하다. uçbirim taşımak_değer_83b651b8, Swing orta bağlama_düzeni, Java·C·Python 그리기도 fiili_veri 크기를 따른다. SD 영상은 `make image RESOLUTION=1920x1080`으로 만든다. [Ayarlar·Türkçe API·doğrulamak_5fb2b747 BeniOku](ekran_çözünürlüğü.md).

## Türkçe 직접 API와 ekran yenilemek

`example/java`는 `ÇalıştırılabilirGörev`, `EylemAlıcısı`, `Eylem_uyarı`, `düğme`, `olay_sıra`,
`arkaPlanGörevi`, `çalıştır()`을 사용할 sayı 있다. Türkçe GUI/가닥을 Öz JVM에 직접
연결했으며, 표준 Swing/Thread를 감싸지 않는다. dize_değer 등 javac의 표준
계약과 전체 kaynak_ağaç 검토 범위는 [adlandırma BeniOku](adlandırma/BeniOku.md), 사용법과 호환성 변경은
[Türkçe Java API](YerelJava/BeniOku.md)를 본다.

uçbirim taşımak_değer_83b651b8·Boyut 변경은 바뀐 영역만 합성하고 달라진 화소만 표시한다.
[ekran yenilemek Açıklama](JavaÇalışmaOrtamı.md#uçbirim-altParçaDeğeri-yenilemek),
[altParçaDeğeri yenilemek Denetimler](build/verification/redraw/report.json)를 참고한다.
