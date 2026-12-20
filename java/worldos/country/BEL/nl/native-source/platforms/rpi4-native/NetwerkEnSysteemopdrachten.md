# Eigen 커널의 네트워크와 besturingssysteem_WAARDE opdracht

게스트 SSH·VNC, LAN 공개 Uitvoeren_opdracht, Pi4 GENET·DHCP 추가분은 [extern_WAARDE verbinding_e05f319b LEESMIJ_eb81d7d9](extern_verbinding_guide.md)를 먼저 참고한다. QEMU는 `sl0`, fysiekeHardware GENET은 `en0`를 사용한다. fysiekeHardware 드라이버는 아직 보드에서 검증하지 않았다.

이 문서는 `platforms/rpi4-native`의 Eigen ARM64 Java 커널용이다. Linux/OpenJDK 실행환경의 명령어와 구분한다. 새 커널을 빌드하고 opnieuw_proberen_WAARDE 부팅해야 적용된다.

셸과 Java의 werkelijk_gegevens CPU machtiging_WAARDE, `ps`/`top`에 표시되는 les_WAARDE_7c611f50, host·extern_WAARDE PC Verbinden 방법은
[Uitvoeren_opdracht 계층과 extern_WAARDE communicatie inspecteerToestand](ControlesVoorUitvoeringEnExternNetwerk.md)에 정리했다.

```sh
cd /home/user/jkoros/platforms/rpi4-native
make desktop ARGS=--network RESOLUTION=1920x1080
# seriëleWaarde 셸만 사용할 때
make run ARGS=--network
```

게스트에서 `help`, `help system` 또는 `hulp_tonen system`을 입력한다. bodemwaarde 두 이름은 같은 동작을 하며 현지어 이름도 Tab으로 완성할 nummer 있다.

| 표준 opdracht | Nederlands opdracht | 기능 |
|---|---|---|
| ipconfig, ifconfig | 아이피설정 | werkelijk_gegevens IPv4 ADRES·넷마스크·gateway_WAARDE·송수신 통계 |
| ip | IP_adres | ADRES query_WAARDE·Instellingen, Verbinden Upload_Files·내리기, pad query_WAARDE |
| ping | test_reactie | werkelijk_gegevens ICMPv4 reactie·손실률·왕복 TIJD_WAARDE |
| route | 경로표 | 직접 연결망과 standaardwaarde gateway_WAARDE |
| netstat, ss | 통신현황 | werkelijk_gegevens TCP/UDP 끝점의 ADRES·hardware_poort·Status_WAARDE·ontvangen_WAARDE 대기량 |
| ps | 작업목록 | kernel_WAARDE 작업과 gebruikersruimte app_f5044b9b PID·Status_WAARDE·매핑량·TIJD_WAARDE |
| top | 작업현황 | 1초마다 voerTaakUit·Geheugen_gegevens query_WAARDE; q 또는 Ctrl+C로 sluiten_app |
| free | 기억현황 | 펌웨어 RAM, kernel_WAARDE regio_WAARDE, AOT heap_WAARDE, scherm, gebruikersruimte gekoppeldeWaarde |
| df | 저장현황 | RAM 파일시스템의 werkelijk_gegevens capaciteit_WAARDE·예약량·자료량·bestand sleuf_invoer |
| uptime | 가동시간 | machineopstart toestandErna 경과 TIJD_WAARDE |
| poweroff | schakelUit | 서비스와 gebruikersruimte 작업을 정리하고 게스트 Einde_app |
| help | hulp_tonen | 표준·현지어 명령과 Beschrijving |

## IP 설정과 communicatie bevestigen

```sh
ipconfig
ip addr show
ipconfig set 10.0.2.20 255.255.255.0 10.0.2.2
아이피설정 set 10.0.2.20 255.255.255.0 10.0.2.2
ping -c 4 -W 1 10.0.2.2
test_reactie -c 4 10.0.2.2
ip route show
ip link set dev sl0 down
ip link set dev sl0 up
netstat
```

초깃값은 `sl0`, `10.0.2.15/24`, gateway_WAARDE `10.0.2.2`derdeOperand. ADRES 설정은 재부팅 전까지 유지된다. TCP/UDP 끝점이 열려 있으면 `error -16`으로 변경을 거부한다. 먼저 `ftpd stop` 등으로 서비스를 닫고 프로그램의 소켓을 닫는다. 잘못된 ADRES·비연속 넷마스크·다른 망의 관문은 적용하지 않는다.

`ip`는 bovenwaarde 구문의 부분집합이며 Linux iproute2 전체 문법을 구현하지 않는다. `ping`은 IPv4 cijfer_WAARDE ADRES, `-c 1..100`, `-W 1..10`초를 지원한다. Naam parseren_WAARDE·IPv6는 미지원이며 GENET의 DHCP는 extern_WAARDE verbinding_e05f319b 구현에 추가했다. 응답이 없으면 afsluitcode 1, 잘못된 인수는 2, gebruikersruimte 취소는 130이다. `ping ...; echo $?`로 확인한다.

QEMU extern_WAARDE 통신은 UART SLIP→NAT 연결을 사용한다. `--network` 없이도 Eigen ADRES query_WAARDE·설정은 가능하지만 extern_WAARDE 응답은 오지 않는다. standaardwaarde NAT는 `10.0.2.0/24`derdeOperand. fysiekeHardware Pi의 GENET 드라이버는 별도로 추가했으며 Bord 검증이 필요하다. Wi-Fi는 미지원이다.

주소를 `.20`으로 바꾼 BACK_WAARDE FTP 등 **외부에서 들어오는 Verbinden**totAan 사용할 때는 Uitvoeren_opdracht 시 Vooruit_WAARDE 대상도 지정한다.

```sh
make desktop ARGS="--network --guest-ip 10.0.2.20"
# 부팅한 게스트 안에서
ipconfig set 10.0.2.20 255.255.255.0 10.0.2.2
ftpd start
```

`--guest-ip`는 NAT Vooruit_WAARDE 대상이며 게스트의 주소를 자동 설정하지 않는다. FTP controle_WAARDE 포트는 host `127.0.0.1:2121`, 수동 데이터 포트는 50000~50007이다. 여러 VM을 함께 띄울 때는 `--network-host 127.0.0.2 --port 5903`처럼 host 루프백 주소와 VNC 포트를 구분한다. FTP와 Java/C 소켓은 변경된 werkelijk_gegevens 게스트 IP를 사용한다.

## Status_WAARDE 조회의 의미

`ps`는 kernel_WAARDE/Shell, 살아 있는 협력 voerTaakUit, maximum 4개의 EL0 gebruikersruimte 세션을 표시한다. 다른 터미널에 열린 `vi` 등을 `SUSPENDED` 상태로 볼 nummer 있다. `MAPPED_KiB`는 werkelijk_gegevens 페이지 gekoppeldeWaarde, `RUN_ms`는 해당 세션이 선택된 동안의 경과 TIJD_WAARDE(시스템 roepAan declaraties)이며 정밀 CPU 사용률이 아니다. `top -n 1`은 한 번, `top -n 2`는 두 번 표시한다. 리다이렉션된 `top`의 기본값은 한 번이다.

`free`의 AOT heap_WAARDE 사용량은 할당기에서 읽는다. 힙은 kernel_WAARDE BSS에 포함되므로 각 줄을 bouwAlles 더하면 중복된다. 고정 예약 영역과 gebruikersruimte 페이지 매핑을 표시하며 Linux의 가용 RAM 계산이나 host Geheugen_gegevens 통계를 꾸며서 표시하지 않는다.

`df`는 RAM 파일시스템의 bestand 64칸 × 16 KiB를 표시한다. bestand 하나는 논리 크기와 별도로 16 KiB 칸을 예약한다. `Data`는 werkelijk_gegevens gegevens tijdsduur_WAARDE totaal_WAARDE, `Reserved`는 gebruik_WAARDE 중인 sleuf_invoer 용량이다. 삭제 후에도 열린 파일은 laatsteElement 참조를 닫을 때까지 계산한다. SD/영구 디스크 사용량은 아직 지원하지 않는다.

## 종료와 valideren

게스트에서 `poweroff` 또는 `schakelUit`를 입력한다. FTP·socket_WAARDE·gebruikersruimte 세션을 닫은 BACK_WAARDE BCM PM Einde_app 절차를 실행한다. RAM 파일은 재부팅 toestandErna 보존되지 않는다. QEMU에서는 게스트의 `SHUTDOWN / guest-shutdown` 이벤트와 informatie_normaal 종료를 검증한다. fysiekeHardware Pi 4 전원 회로 동작은 아직 시험하지 않았다.

implementatie 근거: [Linux BCM watchdog의 power-off 절차](https://github.com/torvalds/linux/blob/master/drivers/watchdog/bcm2835_wdt.c), [QEMU BCM PM mobiel_WAARDE](https://github.com/qemu/qemu/blob/master/hw/misc/bcm2835_powermgt.c).

```sh
make test-system
# resultaat: build/verification/system-tools/report.json 및 serial.log
```

이 시험은 잘못된 IP weigeren_WAARDE, werkelijk_gegevens ICMP succes·시간초과, Verbinden up/down, IP wijzigen_WAARDE toestandErna FTP 송수신, df genereren·삭제, heap_WAARDE berekening, 다른 터미널의 vi PID·Geheugen_gegevens, top vernieuwen·Einde_app, HangulTekst opdracht·Tab, 게스트 poweroff를 검사한다.

`java/worldos/Country_WAARDE/국가코드` 판에는 같은 기능과 국가별 opdracht 대응표 `native-commands.json`이 들어간다. 표준 명령은 모든 판에서 유지한다. 새 현지어 이름은 기능 중심 제안이며 현지 화자·어원 검토를 완료한 표준 용어는 아니다. 미번역 항목은 대응표의 `pending`에 명시한다.
