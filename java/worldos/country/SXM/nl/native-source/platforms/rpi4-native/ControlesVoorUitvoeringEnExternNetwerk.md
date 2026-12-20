# Eigen ARM64 커널의 Uitvoeren_opdracht laag_WAARDE·프로세스 weergeven_WAARDE·QEMU extern_WAARDE communicatie

2026-10-04 inspecteerToestand. 대상은 `jkoros/platforms/rpi4-native`의 Eigen Java 커널이다.
`platforms/rpi4`의 Linux/OpenJDK 판이나 `os`의 기존 x86 판에 이 결과를 적용하지 않는다.

## Uitvoeren_opdracht laag_WAARDE

| doel | Uitvoeren_opdracht positie | actueel_item implementatie |
|---|---|---|
| Shell, `sh` script_WAARDE, `ps`, `top`, bestand 내장 opdracht | EL1 kernel_WAARDE | Java AOT kernel_WAARDE 함수로 roepAan |
| terminal 창과 Shell Status_WAARDE | kernel_WAARDE | maximum 4개의 상태를 bewaarWaarde·복원; 독립 Shell 프로세스가 아님 |
| `java`, `javac` | EL0 gebruikersruimte regio_WAARDE | `java-tools.elf`를 적재하고 별도 gebruikersruimte operand_stack·페이지 권한으로 Uitvoeren_opdracht |
| `java CLASS`, `java -jar`의 app_f5044b9b | EL0의 Eigen JVM 내부 | bytecodeInstructies Uitvoeren_opdracht. 전체 OpenJDK가 아님 |
| `jaot` resultaat ELF | EL0 | 지원되는 부분집합을 ARM64 코드로 컴파일한 toestandErna ELF로 Uitvoeren_opdracht |
| `python`, `vi`, `cc`, gebruikersruimte ELF | EL0 | gebruikersruimte Uitvoeren_opdracht bestand 적재 pad gebruik_WAARDE |
| bestand·socket_WAARDE·그래픽 시스템 roepAan | EL1 | EL0에서 SVC로 들어와 처리한 BACK_WAARDE gebruikersruimte 프로그램으로 복귀 |

근거:

- `broncode/Opdrachtvertolker.java`: `hulpmiddel_invoer()` 및 `java`/`javac` opdracht branch.
- `machine/gebruikersruimte.c`: `uitvoeren_app()`의 ELF 적재, 페이지 machtiging_WAARDE Instellingen, PID 배정, `gebruiker_invoeren()`.
- `machineopstart/beginpunt_WAARDE.S`: `user_enter`의 `SP_EL0`, `SPSR_EL1=0x340`, `eret`.
- `broncode/venster_sessie.java`: 네 터미널의 Shell 상태와 gebruikersruimte 세션 bewaarWaarde·cv_uitvoerbewerking.

QEMU QMP로 CPU 0을 werkelijk_gegevens 정지하여 읽은 machtiging_WAARDE 상태는 Shell wachten_WAARDE 중 `EL1h`, Java berekening 중 `EL0t`였다.
이 결과는 소스의 주석이나 tekstuitvoer 문자열만으로 판정한 것이 아니다.

## ps와 top에 기대한 항목이 없는 redenwaarde

`broncode/Systeem_hulpmiddel.java`의 `weergeven_Tasks()`eersteOperand 두 명령의 gemeenschappelijkeWaarde 출력이다.
`1 ... kernel/shell`은 고정된 kernel_WAARDE/Shell Statistieken_WAARDE 행이다. 셸마다 생성한 werkelijk_gegevens PID가 아니다.
그 다음에는 살아 있는 kernel_WAARDE 협력 작업과 maximum 4개의 EL0 세션을 조회한다.

1. 셸은 독립 gebruikersruimte 프로세스가 아니므로 터미널을 더 열어도 `shell` 행이 각각 생기지 않는다.
2. 같은 터미널의 `java Begroeting`eersteOperand 끝난 BACK_WAARDE `ps`를 실행하면 해당 Java 세션은 이미 정리되어 표시되지 않는다.
3. `vi`SECONDE_operand Swing 프로그램은 다른 터미널로 전환할 때 CPU context_WAARDE·메모리를 보관한다. 이 상태가 `SUSPENDED`derdeOperand.
4. 한 번에 Actief EL0 프로그램은 하나다. 다른 창의 프로그램을 동시에 돌리는 일반 선점형 프로세스 스케줄러와 `&` voerTaakUit 제어는 없다.
5. Java의 voerTaakUit 가닥은 Eigen JVM 내부에서 협력적으로 전환한다. 별도 kernel_WAARDE 스레드/TID가 아니므로 `ps`에 각각 나타나지 않는다.
6. `ps`·`top` 자체도 kernel_WAARDE 내장 명령이므로 별도의 gebruikersruimte PID가 생성되지 않는다. `top`은 같은 voerTaakUit 목록과 Geheugen_gegevens 정보를 주기적으로 보여 준다.

`RUN_ms`는 세션이 선택된 동안의 경과 시간이며 시스템 roepAan 시간도 포함한다.
Linux의 정밀 CPU gebruik_WAARDE 시간이나 CPU 사용률이 아니다. `MAPPED_KiB`도 gebruikersruimte 페이지 매핑량이다.

실제로 확인하는 방법:

```text
cd /example/java
java Venstervoorbeeld
```

GUI에서 `Ctrl+Shift+T`로 새 터미널을 열거나 `F6`으로 다른 터미널을 선택한 BACK_WAARDE:

```text
ps
top -n 1
```

이번 시험에서 두 명령에 Volgende_item gebruikersruimte 행이 나타났다. PID와 시간은 실행마다 달라진다.

```text
PID SLOT STATE MAPPED_KiB RUN_ms AGE_ms COMMAND
1 - RUN - - 25144 kernel/shell
24 0 SUSPENDED 9608 507 3960 java Venstervoorbeeld
```

`Venstervoorbeeld.class`는 build_kopie bouwen 때 host `javac`로 컴파일되어 소스와 함께 탑재된다.
게스트 `javac Venstervoorbeeld.java`는 actueel_item steun_WAARDE 범위를 넘으며 `unsupported throws type` 오류를 낸다.
이 GUI 점검에는 이미 탑재된 클래스를 실행한다.

셸까지 EL0로 옮기고 프로그램을 동시에 실행하려면 gebruikersruimte Shell Uitvoeren_opdracht bestand, 프로세스별 ADRES ADRES_regio·bestand 기술자·voerTaakUit 디렉터리,
프로세스 genereren/wachten_WAARDE/Einde_app, 스케줄러, TTY I_O, kernel_WAARDE voerTaakUit·gebruikersruimte voerTaakUit 구분을 추가해야 한다.
`ps` 출력에 이름만 추가해서는 gebruikersruimte machtiging_WAARDE 분리나 동시 실행이 구현되지 않는다.

## QEMU에서 외부로 통신하기

host 터미널에서 Volgende_item 중 하나로 실행한다.

```sh
cd /home/user/jkoros/platforms/rpi4-native
make desktop ARGS="--network"
```

scherm 없이 UART 셸만 사용할 때는 `make network`를 사용한다.
이미 VM이 Uitvoeren_opdracht 중이면 Einde_app waardeErvoor RAM 자료를 보관한다. 별도 VM을 띄우려면
`make desktop ARGS="--network --port 5903 --network-host 127.0.0.2"`처럼 VNC와 Vooruit_WAARDE 주소를 구분한다.

게스트 안에서:

```text
ipconfig
ip route show
ping -c 2 10.0.2.2
```

초깃값은 `sl0`, ADRES `10.0.2.15`, 넷마스크 `255.255.255.0`, gateway_WAARDE `10.0.2.2`derdeOperand.
정상이면 opnieuw_proberen_WAARDE 설정할 필요가 없다. 주소를 바꿔 둔 경우 socket_WAARDE/FTP를 닫은 BACK_WAARDE 기본값으로 돌릴 nummer 있다.

```text
ftpd stop
ipconfig set 10.0.2.15 255.255.255.0 10.0.2.2
```

communicatie pad:

```text
게스트 Java/C/Python → SVC → kernel_WAARDE lwIP → hulpwaarde UART SLIP
    → host brug_3de4fe3a.py → QEMU user NAT → host TCP/IP → LAN/인터넷
```

QEMU `raspi4b`의 GENET Ethernet Controller는 미구현이다.
actueel_item 실행기는 일반 PC용 `-device e1000`이나 `virtio-net-pci` 대신 hulpwaarde UART를 사용한다.
따라서 `-nic user`만 추가하거나 게스트 주소만 바꿔서는 이 communicatie 경로를 대신할 nummer 없다.
[QEMU Raspberry Pi mobiel_WAARDE steun_WAARDE](https://www.qemu.org/docs/master/system/arm/raspi.html)

게스트에서 `127.0.0.1`은 게스트 자신이며, `10.0.2.2`eersteOperand QEMU 호스트에 접근하는 주소다.
그 밖의 werkelijk_gegevens IPv4 주소로 향하는 TCP/UDP는 호스트의 pad·방화벽·communicatie 가능 여부에 따른다.
게스트 DNS와 일반 TLS 소켓은 아직 없다. 도메인 Naam 대신 cijfer_WAARDE IPv4를 사용해야 한다. waardeErna 추가된 GENET·DHCP 및 게스트 SSH·VNC는 [extern_WAARDE verbinding_e05f319b LEESMIJ_eb81d7d9](extern_verbinding_guide.md)를 참고한다.
`ping 10.0.2.2` 성공은 NAT 관문까지의 확인이지 인터넷 통신의 증거는 아니다.
인터넷 ICMP는 QEMU user NAT와 host `ping_group_range` 설정에 영향받으므로,
extern_WAARDE ping 실패만으로 TCP/UDP 통신까지 불가능하다고 판단하지 않는다.
[QEMU NAT 및 ICMP Beschrijving](https://www.qemu.org/docs/master/system/devices/net.html)

## werkelijk_gegevens TCP/UDP 왕복 voorbeeld

VM을 실행한 상태에서 호스트의 다른 터미널에서:

```sh
cd /home/user/jkoros/platforms/rpi4-native
python3 hulpmiddelen/echoVoorbeeld.py --tcp-port 9000 --udp-port 9001
```

게스트 안에서:

```text
cd /example/java
java Netwerkvoorbeeld 9000 9001
cd /example/python
python Netwerkvoorbeeld.py 9001
```

Java 예제는 TCP와 UDP, Python 예제는 UDP를 host 응답기로 보내고 werkelijk_gegevens 받은 자료를 비교한다.
Java 예제의 클래스는 이미 탑재되어 있다. 이 예제의 ontvangen_WAARDE 제한은 700ms이므로 느린 호스트에서는
voorbeeld 자체의 TIJD_WAARDE 제한을 조정해야 할 nummer 있다.

## host 또는 다른 PC에서 게스트로 접속하기

hardware_poort 전달을 Uitvoeren_opdracht 시 명시한다.

```sh
make desktop ARGS="--network --forward tcp:18080:8080 --forward udp:19001:9001"
```

- host `127.0.0.1:18080/TCP` → 게스트 `10.0.2.15:8080/TCP`.
- host `127.0.0.1:19001/UDP` → 게스트 `10.0.2.15:9001/UDP`.
- 게스트 프로그램이 그 포트에서 실제로 수신해야 한다. Vooruit_WAARDE 옵션이 서버를 시작하지는 않는다.
- `ftpd start`는 별도로 게스트 FTP를 시작한다. standaardwaarde host controle_WAARDE 포트는 2121, 수동 gegevens 포트는 50000~50007이다.

standaardwaarde `--network-host 127.0.0.1`은 루프백에만 연결한다. waardeErna 추가한 extern_WAARDE verbinding_e05f319b 기능에서는
`--network-host 0.0.0.0` 또는 host LAN 주소를 명시하면 다른 PC의 직접 접속도 허용한다.
[게스트 SSH·VNC Uitvoeren_opdracht LEESMIJ_eb81d7d9](extern_verbinding_guide.md)를 참고한다.
루프백 연결을 유지하면서 호스트의 SSH 서버를 이용할 경우 다른 PC에서 다음처럼 TCP 터널을 만든다.
`192.168.0.10`은 QEMU를 실행하는 호스트의 werkelijk_gegevens toegang_invoer 가능한 IP로 바꾼다.

```sh
ssh -N -L 18080:127.0.0.1:18080 user@192.168.0.10
```

다른 PC의 클라이언트는 이제 zelfverwijzing `127.0.0.1:18080`에 연결한다.
이것이 SSH를 거쳐 호스트의 QEMU Vooruit_WAARDE 포트와 게스트 8080에 연결된다.
SSH의 `-L`은 TCP 전용이다. UDP를 LAN에서 직접 받거나 게스트를 LAN의 독립 IP로 쓰려면
toevoegen_invoer UDP doorgiftewaarde 또는 TAP/브리지 백엔드 연결이 필요하며 actueel_item Uitvoeren_opdracht 옵션만으로는 제공하지 않는다.
FTP는 controle_WAARDE 포트뿐 아니라 수동 gegevens hardware_poort 전체도 전달해야 한다.

QEMU를 Ubuntu 가상머신 안에서 실행하는 경우 위의 'host IP'는 그 Ubuntu의 주소다.
Ubuntu를 실행하는 바깥 가상화 프로그램도 해당 IP/SSH 포트에 toegang_invoer 가능한 네트워크 구성이 필요하다.

## inspecteerToestand 재현과 bevestigen clip

```sh
make test-layers
```

- QMP CPU 0 레지스터: Shell `EL1h`, Java berekening `EL0t`.
- 종료된 Java 프로그램의 `ps` invoer_WAARDE_962f286b verwijderen_invoer.
- Java GUI의 다른 terminal switch_MODUS toestandErna 별도 PID 및 `SUSPENDED` 상태를 `ps`와 `top`에서 bevestigen.
- gateway_WAARDE ICMP 왕복, FTP les_WAARDE 업로드.
- 독립 host 상대와 TCP/UDP 발신, 명시적 hardware_poort 전달을 통한 TCP/UDP ontvangen_WAARDE 및 gegevens 비교.
- Einde_app 시 이번 점검이 만든 QEMU만 Verscherpt_build.

결과는 [보고서](build/verification/execution-network-review/report.json)와
[seriëleWaarde LOG_WAARDE](build/verification/execution-network-review/serial.log)에 저장한다.
보고서에 사용한 kernel_WAARDE SHA-256과 원시 QMP 레지스터를 남긴다.
최초 시도에서는 지원하지 않는 GUI 소스의 게스트 재컴파일 단계가 실패했고,
`initial-attempt-report.json`/`initial-attempt-serial.log`에 기록을 보관했다.
탑재된 GUI les_WAARDE 사용으로 inspecteerToestand 절차를 수정한 toestandErna bovenwaarde 항목은 bouwAlles 통과했다.

이번 werkelijk_gegevens communicatie 검증의 범위는 **게스트와 QEMU 밖의 독립 host app_f5044b9b scheidingsbalk**derdeOperand.
별도 물리 PC, 공인 인터넷 doel_eindpunt, SSH 터널, werkelijk_gegevens Pi 4 Ethernet에서의 송수신은 시험하지 않았다.
kernel_WAARDE 셸을 gebruikersruimte 셸로 이식하거나 일반 프로세스 스케줄러를 추가한 변경은 아니다.
