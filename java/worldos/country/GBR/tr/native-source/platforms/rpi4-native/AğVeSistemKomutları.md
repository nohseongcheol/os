# Öz 커널의 네트워크와 işletim_sistemi_değer komut

게스트 SSH·VNC, LAN 공개 yürütmek_komut, Pi4 GENET·DHCP 추가분은 [dış_değer cxn_e05f319b BeniOku](dış_cxn_kılavuz.md)를 먼저 참고한다. QEMU는 `sl0`, fizikselDonanım GENET은 `en0`를 사용한다. fizikselDonanım 드라이버는 아직 보드에서 검증하지 않았다.

이 문서는 `platforms/rpi4-native`의 Öz ARM64 Java 커널용이다. Linux/OpenJDK 실행환경의 명령어와 구분한다. 새 커널을 빌드하고 yeniden_denemek_değer 부팅해야 적용된다.

셸과 Java의 fiili_veri CPU izin_değer, `ps`/`top`에 표시되는 ders_değer, konak·dış_değer PC Bağlan 방법은
[yürütmek_komut 계층과 dış_değer iletişim durumuİncele](ÇalışmaZamanıVeDışAğDenetimleri.md)에 정리했다.

```sh
cd /home/user/jkoros/platforms/rpi4-native
make desktop ARGS=--network RESOLUTION=1920x1080
# seriDeğer 셸만 사용할 때
make run ARGS=--network
```

게스트에서 `help`, `help system` 또는 `yardım_göster system`을 입력한다. tabanDeğeri 두 이름은 같은 동작을 하며 현지어 이름도 Tab으로 완성할 sayı 있다.

| 표준 komut | Türkçe komut | 기능 |
|---|---|---|
| ipconfig, ifconfig | 아이피설정 | fiili_veri IPv4 ADRES·넷마스크·ağ_geçidi_değer·송수신 통계 |
| ip | IP_adresi | ADRES sorgu_değer·Ayarlar, Bağlan yükle_Dosyalar·내리기, yol sorgu_değer |
| ping | test_cevap | fiili_veri ICMPv4 yanıt·손실률·왕복 zaman_değeri |
| route | 경로표 | 직접 연결망과 varsayılan_değer ağ_geçidi_değer |
| netstat, ss | 통신현황 | fiili_veri TCP/UDP 끝점의 ADRES·donanım_taşımak·Durum_değer·almak_değer 대기량 |
| ps | 작업목록 | çekirdek_değer 작업과 kullanıcı_alanı program_f5044b9b PID·Durum_değer·매핑량·zaman_değeri |
| top | 작업현황 | 1초마다 göreviYap·Bellek_veri sorgu_değer; q 또는 Ctrl+C로 çıkış_program |
| free | 기억현황 | 펌웨어 RAM, çekirdek_değer bölge_değer, AOT yığın_değer, ekran, kullanıcı_alanı eşlenenDeğer |
| df | 저장현황 | RAM 파일시스템의 fiili_veri kapasite_değer·예약량·자료량·dosya yuva_girdi |
| uptime | 가동시간 | makine_başlatma sonrakiDurum 경과 zaman_değeri |
| poweroff | gücüKapat | 서비스와 kullanıcı_alanı 작업을 정리하고 게스트 Çıkış_program |
| help | yardım_göster | 표준·현지어 명령과 Açıklama |

## IP 설정과 iletişim doğrulamak

```sh
ipconfig
ip addr show
ipconfig set 10.0.2.20 255.255.255.0 10.0.2.2
아이피설정 set 10.0.2.20 255.255.255.0 10.0.2.2
ping -c 4 -W 1 10.0.2.2
test_cevap -c 4 10.0.2.2
ip route show
ip link set dev sl0 down
ip link set dev sl0 up
netstat
```

초깃값은 `sl0`, `10.0.2.15/24`, ağ_geçidi_değer `10.0.2.2`üçüncüİşlenen. ADRES 설정은 재부팅 전까지 유지된다. TCP/UDP 끝점이 열려 있으면 `error -16`으로 변경을 거부한다. 먼저 `ftpd stop` 등으로 서비스를 닫고 프로그램의 소켓을 닫는다. 잘못된 ADRES·비연속 넷마스크·다른 망의 관문은 적용하지 않는다.

`ip`는 tepeDeğeri 구문의 부분집합이며 Linux iproute2 전체 문법을 구현하지 않는다. `ping`은 IPv4 rakam_değer ADRES, `-c 1..100`, `-W 1..10`초를 지원한다. İsim ayrıştırmak_değer·IPv6는 미지원이며 GENET의 DHCP는 dış_değer cxn_e05f319b 구현에 추가했다. 응답이 없으면 çıkış_kodu 1, 잘못된 인수는 2, kullanıcı_alanı 취소는 130이다. `ping ...; echo $?`로 확인한다.

QEMU dış_değer 통신은 UART SLIP→NAT 연결을 사용한다. `--network` 없이도 Öz ADRES sorgu_değer·설정은 가능하지만 dış_değer 응답은 오지 않는다. varsayılan_değer NAT는 `10.0.2.0/24`üçüncüİşlenen. fizikselDonanım Pi의 GENET 드라이버는 별도로 추가했으며 Pano 검증이 필요하다. Wi-Fi는 미지원이다.

주소를 `.20`으로 바꾼 BACK_değer FTP 등 **외부에서 들어오는 Bağlan**bitişSınırı 사용할 때는 yürütmek_komut 시 İleri_değer 대상도 지정한다.

```sh
make desktop ARGS="--network --guest-ip 10.0.2.20"
# 부팅한 게스트 안에서
ipconfig set 10.0.2.20 255.255.255.0 10.0.2.2
ftpd start
```

`--guest-ip`는 NAT İleri_değer 대상이며 게스트의 주소를 자동 설정하지 않는다. FTP denetim_değer 포트는 konak `127.0.0.1:2121`, 수동 데이터 포트는 50000~50007이다. 여러 VM을 함께 띄울 때는 `--network-host 127.0.0.2 --port 5903`처럼 konak 루프백 주소와 VNC 포트를 구분한다. FTP와 Java/C 소켓은 변경된 fiili_veri 게스트 IP를 사용한다.

## Durum_değer 조회의 의미

`ps`는 çekirdek_değer/kabuk, 살아 있는 협력 göreviYap, enBüyükDeğer 4개의 EL0 kullanıcı_alanı 세션을 표시한다. 다른 터미널에 열린 `vi` 등을 `SUSPENDED` 상태로 볼 sayı 있다. `MAPPED_KiB`는 fiili_veri 페이지 eşlenenDeğer, `RUN_ms`는 해당 세션이 선택된 동안의 경과 zaman_değeri(시스템 çağrıYap bildirimler)이며 정밀 CPU 사용률이 아니다. `top -n 1`은 한 번, `top -n 2`는 두 번 표시한다. 리다이렉션된 `top`의 기본값은 한 번이다.

`free`의 AOT yığın_değer 사용량은 할당기에서 읽는다. 힙은 çekirdek_değer BSS에 포함되므로 각 줄을 tümünüDerle 더하면 중복된다. 고정 예약 영역과 kullanıcı_alanı 페이지 매핑을 표시하며 Linux의 가용 RAM 계산이나 konak Bellek_veri 통계를 꾸며서 표시하지 않는다.

`df`는 RAM 파일시스템의 dosya 64칸 × 16 KiB를 표시한다. dosya 하나는 논리 크기와 별도로 16 KiB 칸을 예약한다. `Data`는 fiili_veri veri süre_değer toplam_değer, `Reserved`는 kullanmak_değer 중인 yuva_girdi 용량이다. 삭제 후에도 열린 파일은 sonÖge 참조를 닫을 때까지 계산한다. SD/영구 디스크 사용량은 아직 지원하지 않는다.

## 종료와 doğrulamak_5fb2b747

게스트에서 `poweroff` 또는 `gücüKapat`를 입력한다. FTP·yuva_değer·kullanıcı_alanı 세션을 닫은 BACK_değer BCM PM Çıkış_program 절차를 실행한다. RAM 파일은 재부팅 sonrakiDurum 보존되지 않는다. QEMU에서는 게스트의 `SHUTDOWN / guest-shutdown` 이벤트와 bilgi_teknolojisi_normal 종료를 검증한다. fizikselDonanım Pi 4 전원 회로 동작은 아직 시험하지 않았다.

gerçekleme 근거: [Linux BCM watchdog의 power-off 절차](https://github.com/torvalds/linux/blob/master/drivers/watchdog/bcm2835_wdt.c), [QEMU BCM PM cihaz_değer](https://github.com/qemu/qemu/blob/master/hw/misc/bcm2835_powermgt.c).

```sh
make test-system
# sonuç: build/verification/system-tools/report.json 및 serial.log
```

이 시험은 잘못된 IP reddetmek_değer, fiili_veri ICMP başarı·시간초과, Bağlan up/down, IP değiştirmek_değer sonrakiDurum FTP 송수신, df oluşturmak·삭제, yığın_değer hesap, 다른 터미널의 vi PID·Bellek_veri, top yenilemek·Çıkış_program, hangılMetni komut·Tab, 게스트 poweroff를 검사한다.

`java/worldos/Country_değer/국가코드` 판에는 같은 기능과 국가별 komut 대응표 `native-commands.json`이 들어간다. 표준 명령은 모든 판에서 유지한다. 새 현지어 이름은 기능 중심 제안이며 현지 화자·어원 검토를 완료한 표준 용어는 아니다. 미번역 항목은 대응표의 `pending`에 명시한다.
