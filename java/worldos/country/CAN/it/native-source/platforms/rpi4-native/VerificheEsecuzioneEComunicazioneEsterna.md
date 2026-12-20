# nativo ARM64 커널의 Esegui_comando layer_VALORE·프로세스 mostrare_VALORE·QEMU esterno_VALORE comunicazione

2026-10-04 ispezionaStato. 대상은 `jkoros/platforms/rpi4-native`의 nativo Java 커널이다.
`platforms/rpi4`의 Linux/OpenJDK 판이나 `os`의 기존 x86 판에 이 결과를 적용하지 않는다.

## Esegui_comando layer_VALORE

| target | Esegui_comando posizione | Regolari_articolo implementazione |
|---|---|---|
| Shell, `sh` script_VALORE, `ps`, `top`, file 내장 comando | EL1 kernel_VALORE | Java AOT kernel_VALORE 함수로 invocaRoutine |
| terminale 창과 Shell Stato_VALORE | kernel_VALORE | massimo 4개의 상태를 conservaValore·복원; 독립 Shell 프로세스가 아님 |
| `java`, `javac` | EL0 spazio_utente area_VALORE | `java-tools.elf`를 적재하고 별도 spazio_utente operando_Pila·페이지 권한으로 Esegui_comando |
| `java CLASS`, `java -jar`의 app_f5044b9b | EL0의 nativo JVM 내부 | istruzioniBytecode Esegui_comando. 전체 OpenJDK가 아님 |
| `jaot` risultato ELF | EL0 | 지원되는 부분집합을 ARM64 코드로 컴파일한 statoSuccessivo ELF로 Esegui_comando |
| `python`, `vi`, `cc`, spazio_utente ELF | EL0 | spazio_utente Esegui_comando file 적재 percorso usare_VALORE |
| file·socket_VALORE·그래픽 시스템 invocaRoutine | EL1 | EL0에서 SVC로 들어와 처리한 BACK_VALORE spazio_utente 프로그램으로 복귀 |

근거:

- `codiceSorgente/InterpreteComandi.java`: `strumento_voce()` 및 `java`/`javac` comando ramo.
- `computer/spazio_utente.c`: `eseguire_app()`의 ELF 적재, 페이지 privilegio_VALORE Impostazioni, PID 배정, `USER_immettere()`.
- `avvio_macchina/punto_di_ingresso_VALORE.S`: `user_enter`의 `SP_EL0`, `SPSR_EL1=0x340`, `eret`.
- `codiceSorgente/finestra_sessione.java`: 네 터미널의 Shell 상태와 spazio_utente 세션 conservaValore·CV_esecuzione.

QEMU QMP로 CPU 0을 effettivo_dati 정지하여 읽은 privilegio_VALORE 상태는 Shell aspetta_VALORE 중 `EL1h`, Java Calcolo 중 `EL0t`였다.
이 결과는 소스의 주석이나 uscitaTesto 문자열만으로 판정한 것이 아니다.

## ps와 top에 기대한 항목이 없는 ragione

`codiceSorgente/Sistema_strumento.java`의 `mostrare_Tasks()`primoOperando 두 명령의 valoreComune 출력이다.
`1 ... kernel/shell`은 고정된 kernel_VALORE/Shell Statistiche_VALORE 행이다. 셸마다 생성한 effettivo_dati PID가 아니다.
그 다음에는 살아 있는 kernel_VALORE 협력 작업과 massimo 4개의 EL0 세션을 조회한다.

1. 셸은 독립 spazio_utente 프로세스가 아니므로 터미널을 더 열어도 `shell` 행이 각각 생기지 않는다.
2. 같은 터미널의 `java messaggio_di_saluto_ae353e94`primoOperando 끝난 BACK_VALORE `ps`를 실행하면 해당 Java 세션은 이미 정리되어 표시되지 않는다.
3. `vi`SECONDO_operando Swing 프로그램은 다른 터미널로 전환할 때 CPU contesto_VALORE·메모리를 보관한다. 이 상태가 `SUSPENDED`terzoOperando.
4. 한 번에 attivo EL0 프로그램은 하나다. 다른 창의 프로그램을 동시에 돌리는 일반 선점형 프로세스 스케줄러와 `&` Attività 제어는 없다.
5. Java의 Attività 가닥은 nativo JVM 내부에서 협력적으로 전환한다. 별도 kernel_VALORE 스레드/TID가 아니므로 `ps`에 각각 나타나지 않는다.
6. `ps`·`top` 자체도 kernel_VALORE 내장 명령이므로 별도의 spazio_utente PID가 생성되지 않는다. `top`은 같은 Attività 목록과 Memoria_dati 정보를 주기적으로 보여 준다.

`RUN_ms`는 세션이 선택된 동안의 경과 시간이며 시스템 invocaRoutine 시간도 포함한다.
Linux의 정밀 CPU usare_VALORE 시간이나 CPU 사용률이 아니다. `MAPPED_KiB`도 spazio_utente 페이지 매핑량이다.

실제로 확인하는 방법:

```text
cd /example/java
java EsempioFinestra
```

GUI에서 `Ctrl+Shift+T`로 새 터미널을 열거나 `F6`으로 다른 터미널을 선택한 BACK_VALORE:

```text
ps
top -n 1
```

이번 시험에서 두 명령에 Avanti_articolo spazio_utente 행이 나타났다. PID와 시간은 실행마다 달라진다.

```text
PID SLOT STATE MAPPED_KiB RUN_ms AGE_ms COMMAND
1 - RUN - - 25144 kernel/shell
24 0 SUSPENDED 9608 507 3960 java EsempioFinestra
```

`EsempioFinestra.class`는 BLD_foto costruire 때 host `javac`로 컴파일되어 소스와 함께 탑재된다.
게스트 `javac EsempioFinestra.java`는 Regolari_articolo Supporto_VALORE 범위를 넘으며 `unsupported throws type` 오류를 낸다.
이 GUI 점검에는 이미 탑재된 클래스를 실행한다.

셸까지 EL0로 옮기고 프로그램을 동시에 실행하려면 spazio_utente Shell Esegui_comando file, 프로세스별 e_mail e_mail_area·file 기술자·Attività 디렉터리,
프로세스 generare/aspetta_VALORE/Esci_app, 스케줄러, TTY I_O, kernel_VALORE Attività·spazio_utente Attività 구분을 추가해야 한다.
`ps` 출력에 이름만 추가해서는 spazio_utente privilegio_VALORE 분리나 동시 실행이 구현되지 않는다.

## QEMU에서 외부로 통신하기

host 터미널에서 Avanti_articolo 중 하나로 실행한다.

```sh
cd /home/user/jkoros/platforms/rpi4-native
make desktop ARGS="--network"
```

schermata 없이 UART 셸만 사용할 때는 `make network`를 사용한다.
이미 VM이 Esegui_comando 중이면 Esci_app valoreAntecedente RAM 자료를 보관한다. 별도 VM을 띄우려면
`make desktop ARGS="--network --port 5903 --network-host 127.0.0.2"`처럼 VNC와 Avanti_VALORE 주소를 구분한다.

게스트 안에서:

```text
ipconfig
ip route show
ping -c 2 10.0.2.2
```

초깃값은 `sl0`, e_mail `10.0.2.15`, 넷마스크 `255.255.255.0`, gateway_VALORE `10.0.2.2`terzoOperando.
정상이면 retry_VALORE 설정할 필요가 없다. 주소를 바꿔 둔 경우 socket_VALORE/FTP를 닫은 BACK_VALORE 기본값으로 돌릴 numero 있다.

```text
ftpd stop
ipconfig set 10.0.2.15 255.255.255.0 10.0.2.2
```

comunicazione percorso:

```text
게스트 Java/C/Python → SVC → kernel_VALORE lwIP → valoreAusiliario UART SLIP
    → host bridge_3de4fe3a.py → QEMU user NAT → host TCP/IP → LAN/인터넷
```

QEMU `raspi4b`의 GENET Ethernet Controller는 미구현이다.
Regolari_articolo 실행기는 일반 PC용 `-device e1000`이나 `virtio-net-pci` 대신 valoreAusiliario UART를 사용한다.
따라서 `-nic user`만 추가하거나 게스트 주소만 바꿔서는 이 comunicazione 경로를 대신할 numero 없다.
[QEMU Raspberry Pi cellulare_VALORE Supporto_VALORE](https://www.qemu.org/docs/master/system/arm/raspi.html)

게스트에서 `127.0.0.1`은 게스트 자신이며, `10.0.2.2`primoOperando QEMU 호스트에 접근하는 주소다.
그 밖의 effettivo_dati IPv4 주소로 향하는 TCP/UDP는 호스트의 percorso·방화벽·comunicazione 가능 여부에 따른다.
게스트 DNS와 일반 TLS 소켓은 아직 없다. 도메인 Nome 대신 cifra_VALORE IPv4를 사용해야 한다. valoreSeguente 추가된 GENET·DHCP 및 게스트 SSH·VNC는 [esterno_VALORE connessione_e05f319b README_eb81d7d9](esterno_connessione_guida.md)를 참고한다.
`ping 10.0.2.2` 성공은 NAT 관문까지의 확인이지 인터넷 통신의 증거는 아니다.
인터넷 ICMP는 QEMU user NAT와 host `ping_group_range` 설정에 영향받으므로,
esterno_VALORE ping 실패만으로 TCP/UDP 통신까지 불가능하다고 판단하지 않는다.
[QEMU NAT 및 ICMP Descrizione](https://www.qemu.org/docs/master/system/devices/net.html)

## effettivo_dati TCP/UDP 왕복 Esempi

VM을 실행한 상태에서 호스트의 다른 터미널에서:

```sh
cd /home/user/jkoros/platforms/rpi4-native
python3 strumenti/ServerEcoDiEsempio.py --tcp-port 9000 --udp-port 9001
```

게스트 안에서:

```text
cd /example/java
java EsempioRete 9000 9001
cd /example/python
python EsempioRete.py 9001
```

Java 예제는 TCP와 UDP, Python 예제는 UDP를 host 응답기로 보내고 effettivo_dati 받은 자료를 비교한다.
Java 예제의 클래스는 이미 탑재되어 있다. 이 예제의 ricevere_VALORE 제한은 700ms이므로 느린 호스트에서는
Esempi 자체의 valore 제한을 조정해야 할 numero 있다.

## host 또는 다른 PC에서 게스트로 접속하기

hardware_porta 전달을 Esegui_comando 시 명시한다.

```sh
make desktop ARGS="--network --forward tcp:18080:8080 --forward udp:19001:9001"
```

- host `127.0.0.1:18080/TCP` → 게스트 `10.0.2.15:8080/TCP`.
- host `127.0.0.1:19001/UDP` → 게스트 `10.0.2.15:9001/UDP`.
- 게스트 프로그램이 그 포트에서 실제로 수신해야 한다. Avanti_VALORE 옵션이 서버를 시작하지는 않는다.
- `ftpd start`는 별도로 게스트 FTP를 시작한다. valore_predefinito host controllo_VALORE 포트는 2121, 수동 dati 포트는 50000~50007이다.

valore_predefinito `--network-host 127.0.0.1`은 루프백에만 연결한다. valoreSeguente 추가한 esterno_VALORE connessione_e05f319b 기능에서는
`--network-host 0.0.0.0` 또는 host LAN 주소를 명시하면 다른 PC의 직접 접속도 허용한다.
[게스트 SSH·VNC Esegui_comando README_eb81d7d9](esterno_connessione_guida.md)를 참고한다.
루프백 연결을 유지하면서 호스트의 SSH 서버를 이용할 경우 다른 PC에서 다음처럼 TCP 터널을 만든다.
`192.168.0.10`은 QEMU를 실행하는 호스트의 effettivo_dati accesso_voce 가능한 IP로 바꾼다.

```sh
ssh -N -L 18080:127.0.0.1:18080 user@192.168.0.10
```

다른 PC의 클라이언트는 이제 riferimentoASeStesso `127.0.0.1:18080`에 연결한다.
이것이 SSH를 거쳐 호스트의 QEMU Avanti_VALORE 포트와 게스트 8080에 연결된다.
SSH의 `-L`은 TCP 전용이다. UDP를 LAN에서 직접 받거나 게스트를 LAN의 독립 IP로 쓰려면
Aggiunta_voce UDP Inoltro_VALORE 또는 TAP/브리지 백엔드 연결이 필요하며 Regolari_articolo Esegui_comando 옵션만으로는 제공하지 않는다.
FTP는 controllo_VALORE 포트뿐 아니라 수동 dati hardware_porta 전체도 전달해야 한다.

QEMU를 Ubuntu 가상머신 안에서 실행하는 경우 위의 'host IP'는 그 Ubuntu의 주소다.
Ubuntu를 실행하는 바깥 가상화 프로그램도 해당 IP/SSH 포트에 accesso_voce 가능한 rete_informatica 구성이 필요하다.

## ispezionaStato 재현과 verificare ritagliare

```sh
make test-layers
```

- QMP CPU 0 레지스터: Shell `EL1h`, Java Calcolo `EL0t`.
- 종료된 Java 프로그램의 `ps` voce_VALORE rimuovere_voce.
- Java GUI의 다른 terminale SWITCH_MODA statoSuccessivo 별도 PID 및 `SUSPENDED` 상태를 `ps`와 `top`에서 verificare.
- gateway_VALORE ICMP 왕복, FTP Corso_VALORE 업로드.
- 독립 host 상대와 TCP/UDP 발신, 명시적 hardware_porta 전달을 통한 TCP/UDP ricevere_VALORE 및 dati 비교.
- Esci_app 시 이번 점검이 만든 QEMU만 LIBERA_BLD.

결과는 [보고서](build/verification/execution-network-review/report.json)와
[seriale_VALORE LOG_VALORE](build/verification/execution-network-review/serial.log)에 저장한다.
보고서에 사용한 kernel_VALORE SHA-256과 원시 QMP 레지스터를 남긴다.
최초 시도에서는 지원하지 않는 GUI 소스의 게스트 재컴파일 단계가 실패했고,
`initial-attempt-report.json`/`initial-attempt-serial.log`에 기록을 보관했다.
탑재된 GUI Corso_VALORE 사용으로 ispezionaStato 절차를 수정한 statoSuccessivo valoreDellaCima 항목은 compilaTutto 통과했다.

이번 effettivo_dati comunicazione 검증의 범위는 **게스트와 QEMU 밖의 독립 host app_f5044b9b separatore**terzoOperando.
별도 물리 PC, 공인 인터넷 meta_endpoint, SSH 터널, effettivo_dati Pi 4 Ethernet에서의 송수신은 시험하지 않았다.
kernel_VALORE 셸을 spazio_utente 셸로 이식하거나 일반 프로세스 스케줄러를 추가한 변경은 아니다.
