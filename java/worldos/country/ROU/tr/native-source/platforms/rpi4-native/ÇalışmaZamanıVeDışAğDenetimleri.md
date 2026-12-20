# Öz ARM64 커널의 yürütmek_komut katman_değer_e65604ef·프로세스 şov_değer·QEMU dış_değer iletişim

2026-10-04 durumuİncele. 대상은 `jkoros/platforms/rpi4-native`의 Öz Java 커널이다.
`platforms/rpi4`의 Linux/OpenJDK 판이나 `os`의 기존 x86 판에 이 결과를 적용하지 않는다.

## yürütmek_komut katman_değer_e65604ef

| hedef | yürütmek_komut konum | geçerli_öğe gerçekleme |
|---|---|---|
| kabuk, `sh` betik_değer, `ps`, `top`, dosya 내장 komut | EL1 çekirdek_değer | Java AOT çekirdek_değer 함수로 çağrıYap |
| uçbirim 창과 kabuk Durum_değer | çekirdek_değer | enBüyükDeğer 4개의 상태를 değeriKoru·복원; 독립 kabuk 프로세스가 아님 |
| `java`, `javac` | EL0 kullanıcı_alanı bölge_değer | `java-tools.elf`를 적재하고 별도 kullanıcı_alanı işlenen_Yığın·페이지 권한으로 yürütmek_komut |
| `java CLASS`, `java -jar`의 program_f5044b9b | EL0의 Öz JVM 내부 | baytKodu yürütmek_komut. 전체 OpenJDK가 아님 |
| `jaot` sonuç ELF | EL0 | 지원되는 부분집합을 ARM64 코드로 컴파일한 sonrakiDurum ELF로 yürütmek_komut |
| `python`, `vi`, `cc`, kullanıcı_alanı ELF | EL0 | kullanıcı_alanı yürütmek_komut dosya 적재 yol kullanmak_değer |
| dosya·yuva_değer·그래픽 시스템 çağrıYap | EL1 | EL0에서 SVC로 들어와 처리한 BACK_değer kullanıcı_alanı 프로그램으로 복귀 |

근거:

- `kaynakKod/KomutYorumlayıcı.java`: `araç_girdi()` 및 `java`/`javac` komut dal.
- `makine/kullanıcı_alanı.c`: `çalıştırma_program()`의 ELF 적재, 페이지 izin_değer Ayarlar, PID 배정, `kullanıcı_girmek()`.
- `makine_başlatma/giriş_noktası_değer.S`: `user_enter`의 `SP_EL0`, `SPSR_EL1=0x340`, `eret`.
- `kaynakKod/pencere_oturum.java`: 네 터미널의 kabuk 상태와 kullanıcı_alanı 세션 değeriKoru·özgeçmiş_yürütme.

QEMU QMP로 CPU 0을 fiili_veri 정지하여 읽은 izin_değer 상태는 kabuk bekle_değer 중 `EL1h`, Java hesap 중 `EL0t`였다.
이 결과는 소스의 주석이나 metinÇıktısı 문자열만으로 판정한 것이 아니다.

## ps와 top에 기대한 항목이 없는 neden

`kaynakKod/Sistem_araç.java`의 `şov_Tasks()`birinciİşlenen 두 명령의 ortakDeğer 출력이다.
`1 ... kernel/shell`은 고정된 çekirdek_değer/kabuk İstatistik_değer 행이다. 셸마다 생성한 fiili_veri PID가 아니다.
그 다음에는 살아 있는 çekirdek_değer 협력 작업과 enBüyükDeğer 4개의 EL0 세션을 조회한다.

1. 셸은 독립 kullanıcı_alanı 프로세스가 아니므로 터미널을 더 열어도 `shell` 행이 각각 생기지 않는다.
2. 같은 터미널의 `java Selamlama`birinciİşlenen 끝난 BACK_değer `ps`를 실행하면 해당 Java 세션은 이미 정리되어 표시되지 않는다.
3. `vi`SANİYE_işlenen Swing 프로그램은 다른 터미널로 전환할 때 CPU Bağlam_değer·메모리를 보관한다. 이 상태가 `SUSPENDED`üçüncüİşlenen.
4. 한 번에 Aktif EL0 프로그램은 하나다. 다른 창의 프로그램을 동시에 돌리는 일반 선점형 프로세스 스케줄러와 `&` göreviYap 제어는 없다.
5. Java의 göreviYap 가닥은 Öz JVM 내부에서 협력적으로 전환한다. 별도 çekirdek_değer 스레드/TID가 아니므로 `ps`에 각각 나타나지 않는다.
6. `ps`·`top` 자체도 çekirdek_değer 내장 명령이므로 별도의 kullanıcı_alanı PID가 생성되지 않는다. `top`은 같은 göreviYap 목록과 Bellek_veri 정보를 주기적으로 보여 준다.

`RUN_ms`는 세션이 선택된 동안의 경과 시간이며 시스템 çağrıYap 시간도 포함한다.
Linux의 정밀 CPU kullanmak_değer 시간이나 CPU 사용률이 아니다. `MAPPED_KiB`도 kullanıcı_alanı 페이지 매핑량이다.

실제로 확인하는 방법:

```text
cd /example/java
java PencereÖrneği
```

GUI에서 `Ctrl+Shift+T`로 새 터미널을 열거나 `F6`으로 다른 터미널을 선택한 BACK_değer:

```text
ps
top -n 1
```

이번 시험에서 두 명령에 Sonraki_öğe kullanıcı_alanı 행이 나타났다. PID와 시간은 실행마다 달라진다.

```text
PID SLOT STATE MAPPED_KiB RUN_ms AGE_ms COMMAND
1 - RUN - - 25144 kernel/shell
24 0 SUSPENDED 9608 507 3960 java PencereÖrneği
```

`PencereÖrneği.class`는 BLD_RESİM oluştur 때 konak `javac`로 컴파일되어 소스와 함께 탑재된다.
게스트 `javac PencereÖrneği.java`는 geçerli_öğe Destek_değer 범위를 넘으며 `unsupported throws type` 오류를 낸다.
이 GUI 점검에는 이미 탑재된 클래스를 실행한다.

셸까지 EL0로 옮기고 프로그램을 동시에 실행하려면 kullanıcı_alanı kabuk yürütmek_komut dosya, 프로세스별 ADRES ADRES_bölge·dosya 기술자·göreviYap 디렉터리,
프로세스 oluşturmak/bekle_değer/Çıkış_program, 스케줄러, TTY G_Ç, çekirdek_değer göreviYap·kullanıcı_alanı göreviYap 구분을 추가해야 한다.
`ps` 출력에 이름만 추가해서는 kullanıcı_alanı izin_değer 분리나 동시 실행이 구현되지 않는다.

## QEMU에서 외부로 통신하기

konak 터미널에서 Sonraki_öğe 중 하나로 실행한다.

```sh
cd /home/user/jkoros/platforms/rpi4-native
make desktop ARGS="--network"
```

ekran 없이 UART 셸만 사용할 때는 `make network`를 사용한다.
이미 VM이 yürütmek_komut 중이면 Çıkış_program öncekiDeğer RAM 자료를 보관한다. 별도 VM을 띄우려면
`make desktop ARGS="--network --port 5903 --network-host 127.0.0.2"`처럼 VNC와 İleri_değer 주소를 구분한다.

게스트 안에서:

```text
ipconfig
ip route show
ping -c 2 10.0.2.2
```

초깃값은 `sl0`, ADRES `10.0.2.15`, 넷마스크 `255.255.255.0`, ağ_geçidi_değer `10.0.2.2`üçüncüİşlenen.
정상이면 yeniden_denemek_değer 설정할 필요가 없다. 주소를 바꿔 둔 경우 yuva_değer/FTP를 닫은 BACK_değer 기본값으로 돌릴 sayı 있다.

```text
ftpd stop
ipconfig set 10.0.2.15 255.255.255.0 10.0.2.2
```

iletişim yol:

```text
게스트 Java/C/Python → SVC → çekirdek_değer lwIP → yardımcıDeğer UART SLIP
    → konak köprü_3de4fe3a.py → QEMU user NAT → konak TCP/IP → LAN/인터넷
```

QEMU `raspi4b`의 GENET Ethernet Controller는 미구현이다.
geçerli_öğe 실행기는 일반 PC용 `-device e1000`이나 `virtio-net-pci` 대신 yardımcıDeğer UART를 사용한다.
따라서 `-nic user`만 추가하거나 게스트 주소만 바꿔서는 이 iletişim 경로를 대신할 sayı 없다.
[QEMU Raspberry Pi cihaz_değer Destek_değer](https://www.qemu.org/docs/master/system/arm/raspi.html)

게스트에서 `127.0.0.1`은 게스트 자신이며, `10.0.2.2`birinciİşlenen QEMU 호스트에 접근하는 주소다.
그 밖의 fiili_veri IPv4 주소로 향하는 TCP/UDP는 호스트의 yol·방화벽·iletişim 가능 여부에 따른다.
게스트 DNS와 일반 TLS 소켓은 아직 없다. 도메인 İsim 대신 rakam_değer IPv4를 사용해야 한다. sonrakiİşlemDeğeri 추가된 GENET·DHCP 및 게스트 SSH·VNC는 [dış_değer cxn_e05f319b BeniOku](dış_cxn_kılavuz.md)를 참고한다.
`ping 10.0.2.2` 성공은 NAT 관문까지의 확인이지 인터넷 통신의 증거는 아니다.
인터넷 ICMP는 QEMU user NAT와 konak `ping_group_range` 설정에 영향받으므로,
dış_değer ping 실패만으로 TCP/UDP 통신까지 불가능하다고 판단하지 않는다.
[QEMU NAT 및 ICMP Açıklama](https://www.qemu.org/docs/master/system/devices/net.html)

## fiili_veri TCP/UDP 왕복 örnek

VM을 실행한 상태에서 호스트의 다른 터미널에서:

```sh
cd /home/user/jkoros/platforms/rpi4-native
python3 araçlar/örnekYankı.py --tcp-port 9000 --udp-port 9001
```

게스트 안에서:

```text
cd /example/java
java AğÖrneği 9000 9001
cd /example/python
python AğÖrneği.py 9001
```

Java 예제는 TCP와 UDP, Python 예제는 UDP를 konak 응답기로 보내고 fiili_veri 받은 자료를 비교한다.
Java 예제의 클래스는 이미 탑재되어 있다. 이 예제의 almak_değer 제한은 700ms이므로 느린 호스트에서는
örnek 자체의 zaman_değeri 제한을 조정해야 할 sayı 있다.

## konak 또는 다른 PC에서 게스트로 접속하기

donanım_taşımak 전달을 yürütmek_komut 시 명시한다.

```sh
make desktop ARGS="--network --forward tcp:18080:8080 --forward udp:19001:9001"
```

- konak `127.0.0.1:18080/TCP` → 게스트 `10.0.2.15:8080/TCP`.
- konak `127.0.0.1:19001/UDP` → 게스트 `10.0.2.15:9001/UDP`.
- 게스트 프로그램이 그 포트에서 실제로 수신해야 한다. İleri_değer 옵션이 서버를 시작하지는 않는다.
- `ftpd start`는 별도로 게스트 FTP를 시작한다. varsayılan_değer konak denetim_değer 포트는 2121, 수동 veri 포트는 50000~50007이다.

varsayılan_değer `--network-host 127.0.0.1`은 루프백에만 연결한다. sonrakiİşlemDeğeri 추가한 dış_değer cxn_e05f319b 기능에서는
`--network-host 0.0.0.0` 또는 konak LAN 주소를 명시하면 다른 PC의 직접 접속도 허용한다.
[게스트 SSH·VNC yürütmek_komut BeniOku](dış_cxn_kılavuz.md)를 참고한다.
루프백 연결을 유지하면서 호스트의 SSH 서버를 이용할 경우 다른 PC에서 다음처럼 TCP 터널을 만든다.
`192.168.0.10`은 QEMU를 실행하는 호스트의 fiili_veri erişim_girdi 가능한 IP로 바꾼다.

```sh
ssh -N -L 18080:127.0.0.1:18080 user@192.168.0.10
```

다른 PC의 클라이언트는 이제 kendineBaşvuru `127.0.0.1:18080`에 연결한다.
이것이 SSH를 거쳐 호스트의 QEMU İleri_değer 포트와 게스트 8080에 연결된다.
SSH의 `-L`은 TCP 전용이다. UDP를 LAN에서 직접 받거나 게스트를 LAN의 독립 IP로 쓰려면
Ekleme_girdi UDP Geçiş_değer 또는 TAP/브리지 백엔드 연결이 필요하며 geçerli_öğe yürütmek_komut 옵션만으로는 제공하지 않는다.
FTP는 denetim_değer 포트뿐 아니라 수동 veri donanım_taşımak 전체도 전달해야 한다.

QEMU를 Ubuntu 가상머신 안에서 실행하는 경우 위의 'konak IP'는 그 Ubuntu의 주소다.
Ubuntu를 실행하는 바깥 가상화 프로그램도 해당 IP/SSH 포트에 erişim_girdi 가능한 네트워크 구성이 필요하다.

## durumuİncele 재현과 doğrulamak klip

```sh
make test-layers
```

- QMP CPU 0 레지스터: kabuk `EL1h`, Java hesap `EL0t`.
- 종료된 Java 프로그램의 `ps` girdi_değer kaldırmak_girdi.
- Java GUI의 다른 uçbirim geçiş_mod sonrakiDurum 별도 PID 및 `SUSPENDED` 상태를 `ps`와 `top`에서 doğrulamak.
- ağ_geçidi_değer ICMP 왕복, FTP Sınıf_değer 업로드.
- 독립 konak 상대와 TCP/UDP 발신, 명시적 donanım_taşımak 전달을 통한 TCP/UDP almak_değer 및 veri 비교.
- Çıkış_program 시 이번 점검이 만든 QEMU만 TEMİZ_BLD.

결과는 [보고서](build/verification/execution-network-review/report.json)와
[seriDeğer LOG_değer](build/verification/execution-network-review/serial.log)에 저장한다.
보고서에 사용한 çekirdek_değer SHA-256과 원시 QMP 레지스터를 남긴다.
최초 시도에서는 지원하지 않는 GUI 소스의 게스트 재컴파일 단계가 실패했고,
`initial-attempt-report.json`/`initial-attempt-serial.log`에 기록을 보관했다.
탑재된 GUI Sınıf_değer 사용으로 durumuİncele 절차를 수정한 sonrakiDurum tepeDeğeri 항목은 tümünüDerle 통과했다.

이번 fiili_veri iletişim 검증의 범위는 **게스트와 QEMU 밖의 독립 konak program_f5044b9b ayıraç**üçüncüİşlenen.
별도 물리 PC, 공인 인터넷 hedef_uç_nokta, SSH 터널, fiili_veri Pi 4 Ethernet에서의 송수신은 시험하지 않았다.
çekirdek_değer 셸을 kullanıcı_alanı 셸로 이식하거나 일반 프로세스 스케줄러를 추가한 변경은 아니다.
