# nativo ARM64 Java 커널의 esterno_VALORE connessione_e05f319b

대상은 `jkoros/platforms/rpi4-native`이다. Linux를 실행하지 않는다. SSH와 VNC의 TCP Connetti·인증·comando Processi_VALORE_voce·schermata 전송은 게스트 커널에서 수행한다. QEMU는 SLIP 통신로와 NAT만 제공한다. 기존 `--desktop`의 QEMU VNC 중계와 별개의 구현이다.

| 기능 | Regolari_articolo implementazione | convalidare ritagliare |
|---|---|---|
| cablato_VALORE LAN | Pi4 GENET v5, BCM54213 계열 PHY, ARP, IPv4 TCP/UDP/ICMP, DHCP | ARM64 costruire 및 모의 MMIO/MDIO prove. **fisico_hardware scheda 미검증** |
| SSH | TCP 22, libassh 1.1 (LGPL-2.1-or-later), 장치별 ECDSA tasto_VALORE, password_VALORE 인증, interattivo 콘솔·comando Esegui_comando | effettivo_dati OpenSSH 클라이언트로 QEMU 게스트에 connessione_e05f319b |
| VNC | TCP 5900, RFB 3.8, password_VALORE 인증, effettivo_dati 프레임버퍼·cambiare_VALORE 타일, 키보드·마우스·두벌식 input_VALORE | effettivo_dati RFB 전문을 주고받는 클라이언트로 QEMU 게스트 prove |
| RDP | 미구현 | Remmina에서 **VNC**를 선택한다 |

SSH는 Regolari_articolo kernel_VALORE Shell 콘솔을 공유하며 별도 spazio_utente·독립 프로세스·POSIX PTY를 만들지 않는다. 한 번에 SSH 한 Connetti, VNC 한 연결을 받는다. 로컬 셸이 comando/vi/프로그램을 Esegui_comando 중이면 새 SSH Shell 요청은 거절한다. 콘솔을 조작하는 사람은 한 명으로 운영한다. SFTP/SCP, SSH hardware_porta Avanti_VALORE, 공개키 spazio_utente 인증은 아직 지원하지 않는다. VNC schermata 자료는 암호화되지 않으므로 신뢰하는 LAN 또는 VPN 안에서 사용한다.

## Regolari_articolo PC에서 Esegui_comando

```sh
cd /home/user/jkoros/platforms/rpi4-native
make build
python3 strumenti/remoto_Impostazioni.py show
python3 strumenti/Esegui_comando.py --remote --resolution 1920x1080
```

costruire 때 `build/remote/access.json`과 `host-key.der`를 elementoIniziale 한 번 생성하고 Avanti_articolo 빌드에서도 보존한다. valoreComune valore_predefinito 암호는 없다. `show`는 이 PC에 저장된 SSH·VNC 암호를 표시한다. spazio_utente 이름은 `user`terzoOperando. 비밀 파일은 소유자만 읽고 쓸 numero 있도록 생성한다. 서로 다른 장치용 빌드는 각자의 `build/remote`를 사용해야 한다. 이미지를 그대로 복제하면 tasto_VALORE·암호도 복제된다. password_VALORE 파일을 수정했다면 `make build` statoSuccessivo 새 커널로 재부팅해야 적용된다.

## spazio_utente 이름과 password_VALORE Impostazioni

Impostazioni 작업은 **jkoros 게스트 안이 아니라 costruire PC의 Linux terminale**에서 수행한다.

| voce_VALORE | Regolari_articolo Impostazioni 방법과 제약 |
|---|---|
| SSH spazio_utente | `user` 한 개로 고정. `root`SECONDO_operando 임의 이름으로 로그인할 numero 없음 |
| SSH password_VALORE | `access.json`의 `ssh_password`. minimo durata_VALORE valoreLimite 없음. 서버의 UTF-8 256바이트 상한은 mantenere_VALORE |
| VNC spazio_utente | 없음. Remmina의 spazio_utente 이름은 비워 둠 |
| VNC password_VALORE | `access.json`의 `vnc_password`. ASCII 문자열이며 durata_VALORE valoreLimite 없음. 표준 인증에서는 frontale_VALORE 8바이트만 사용하고 짧으면 0으로 Riempi_VALORE |
| 계정 관리 | 게스트 `useradd`, `passwd`, `/etc/passwd`, `/etc/ssh/sshd_config` RoutineDiBase 관리 미구현 |
| cambiare_VALORE 적용 | Impostazioni file Store_VALORE → costruire → 새 kernel_VALORE/이미지로 재부팅 |

기존 설정을 확인하려면 Avanti_articolo 명령을 실행한다. 암호가 화면에 표시되므로 uscitaTesto 결과를 공개 로그나 저장소에 올리지 않는다.

```sh
cd /home/user/jkoros/platforms/rpi4-native
python3 strumenti/remoto_Impostazioni.py show
```

Impostazioni 파일의 구조는 다음과 같다. valoreDelFondo 암호는 formato_VALORE 설명용이며 effettivo_dati 암호로 사용하지 않는다.

```json
{
  "user": "user",
  "ssh_password": "1234",
  "vnc_password": "1234"
}
```

SSH의 16자 minimo 길이와 VNC의 valoreEsatto 8자 조건을 제거했다. 1자·4자 암호와 빈 stringa_VALORE `""`도
설정할 numero 있다. VNC의 8자 초과 부분은 인증에 반영되지 않는다. 예를 들어 `abcdefghX`와
`abcdefghY`는 같은 VNC 인증 키가 된다. 이는 [RFB 표준의 password_VALORE Processi_VALORE_voce](https://www.rfc-editor.org/rfc/rfc6143.html#section-7.2.2)에 따른다.
VNC ASCII 조건과 SSH 서버의 256바이트 상한, 고정 spazio_utente 이름은 별도 제약으로 유지한다.

costruire PC의 편집기로 두 암호를 수정하고 검사한다.

```sh
vi build/remote/access.json
chmod 600 build/remote/access.json
python3 strumenti/remoto_Impostazioni.py prepare
```

`prepare`는 파일이 없을 때 tasto_VALORE·암호를 생성하고, 이미 있는 경우 기존 값을 검사하여 빌드용 헤더를 준비한다.
기존 암호를 자동으로 새 암호로 바꾸거나 Esegui_comando 중인 게스트 설정을 갱신하지 않는다.
`show` 역시 이 PC의 파일을 읽으므로, Esegui_comando 중인 옛 커널에 내장된 암호와 다를 numero 있다.

QEMU에 적용하려면 기존 게스트를 reparto_IT_normale 종료한 Avanti_articolo retry_VALORE costruire·실행한다.
게스트의 RAM 파일은 종료하면 사라지므로 필요한 자료는 먼저 옮긴다.

```text
# jkoros 게스트에서
poweroff
```

```sh
# costruire PC에서
make build
python3 strumenti/Esegui_comando.py --remote --resolution 1920x1080
```

Pi4 SD 이미지에 적용할 때에는 `make cosl-dist RESOLUTION=1920x1080`으로 새 distribuzione_VALORE 이미지를 만들고,
usare_VALORE 중인 SD avvio_macchina 영역에도 새 커널을 적용한 BACK_VALORE 부팅한다. PC에서 Impostazioni 파일만 바꾸면 SD의 커널은 바뀌지 않는다.

spazio_utente 이름을 바꾸는 Impostazioni 기능은 아직 없다. JSON의 `user`만 바꾸면 generare 도구가 거부하며,
서버의 `remoto_VALORE/SSH.c`도 `user`를 직접 검사한다. Nome 변경을 지원하려면 generare 도구와 서버의
인증 처리를 함께 수정해야 한다. 이는 서로 다른 privilegio_VALORE·홈 디렉터리를 가진 다중 spazio_utente 기능과는 별도다.
암호만 변경할 때 `host-key.der`를 지울 필요는 없다. host 키는 SSH 서버의 신원을 나타낸다.

## SSH와 Remmina connessione_e05f319b

다른 터미널에서:

```sh
ssh -p 2222 user@127.0.0.1
# comando uno Esegui_comando
ssh -p 2222 user@127.0.0.1 'ipconfig'
```

Remmina 새 연결에서 프로토콜 **VNC**, server_VALORE `127.0.0.1:5903`, 암호는 `vnc_password` 값을 사용한다. SSH 암호와 VNC 암호는 서로 다르다. VNC는 최초 인증 statoSuccessivo GUI 터미널을 연다. `F9`, `Shift+Space`, 한/zero_operando 키로 영어·한글을 전환한다. `Ctrl+Shift+T`는 새 terminale, `F6`는 Finestra SWITCH_MODA, `F12`는 Finestra 닫기다. Finestra finestra_titolo 끌기와 valoreDellAngolo sinistro 버튼 끌기를 지원한다. remoto_VALORE PC 입력기를 통해 전달한 Unicode 글쇠도 UTF-8로 입력된다. 게스트 VNC의 클립보드 전송은 아직 적용하지 않는다.

SSH에서는 remoto_VALORE PC의 입력기 또는 UTF-8 붙여넣기를 사용한다. Regolari_articolo 콘솔의 testoInHangul 두벌식 전환은 VNC tasto_Tratto 처리에 적용된다. SSH 연결만 종료하려면 `Ctrl+D`를 사용한다. `poweroff`는 게스트 sistema_operativo 전체를 종료한다.

`--remote`는 `--network`와 `--forward tcp:2222:22 --forward tcp:5903:5900`의 단축 옵션이다. `--desktop` 없이도 remoto_VALORE 화면을 제공한다. 포트를 바꾸려면 직접 Avanti_VALORE 규칙을 지정한다:

```sh
python3 strumenti/Esegui_comando.py --network --forward tcp:2223:22 --forward tcp:5904:5900
```

이 예에서는 SSH에 `-p 2223`, Remmina 서버에 `127.0.0.1:5904`를 사용한다.
게스트 안에서 대기하는 hardware_porta 22·5900은 그대로다. 이 명령에서 `--remote`finoAlLimite 추가하면
valore_predefinito 2222·5903 규칙도 함께 추가되므로 hardware_porta 교체 목적이라면 valoreDellaCima comando 그대로 사용한다.

| connessione_e05f319b target | SSH 클라이언트 e_mail | Remmina VNC server_VALORE |
|---|---|---|
| 같은 PC의 QEMU (`--remote`) | `ssh -p 2222 user@127.0.0.1` | `127.0.0.1:5903` |
| 다른 PC에서 QEMU (`--network-host` Assegna_VALORE) | `ssh -p 2222 user@실행_PC_IP` | `실행_PC_IP:5903` |
| fisico_hardware Pi4의 주소가 reparto_IT_normale 할당된 경우 | `ssh user@라즈베리파이_IP` | `라즈베리파이_IP:5900` |

기존 `--desktop`의 5902 포트는 QEMU schermata/input_VALORE 중계다. 여기서 설명하는 게스트 `vncd`의
5900→5903 경로와 다르므로 `vncd stop`으로 `--desktop` schermata 서버가 중지되지는 않는다.

## 다른 PC에서 QEMU 게스트에 connessione_e05f319b

```sh
python3 strumenti/Esegui_comando.py --remote --network-host 0.0.0.0 --resolution 1920x1080
```

이 실행에 한해 호스트의 esterno_VALORE 인터페이스로 hardware_porta 전달을 연다. 기본값 `127.0.0.1`은 continuaElaborazione 이 PC에서만 접근할 numero 있다. 다른 PC는 `ssh -p 2222 user@실행_PC의_LAN_IP`와 Remmina VNC `실행_PC의_LAN_IP:5903`으로 접속한다. host 방화벽에서 TCP 2222·5903을 허용해야 하며, host 자체가 가상 머신이면 상위 가상 머신의 브리지 또는 해당 hardware_porta 전달도 필요하다. 테스트 도구는 host 방화벽을 변경하지 않는다.

FTP는 기존 `ftpd start` 명령을 실행했을 때만 활성화된다. `--network-host 0.0.0.0`은 FTP Avanti_VALORE 포트에도 적용된다. Regolari_articolo FTP는 익명 RAM file 서비스이므로 필요한 동안에만 사용한다.

## fisico_hardware Raspberry Pi 4

```sh
make image RESOLUTION=1920x1080
```

산출물은 `dist/jkoros-native-rpi4.img`와 `dist/jkoros-native-rpi4-boot.zip`이다. 이 작업은 PC의 물리 디스크를 열지 않는다. SD 카드 avvio_macchina 방법은 기존 [README_eb81d7d9](README_eb81d7d9.md)를 따른다.

cablato_VALORE LAN을 공유기에 연결하고 부팅하면 펌웨어 scheda 일련번호를 확인한 BACK_VALORE GENET을 초기화하고 DHCP 주소를 요청한다. 정상일 때 `ipconfig`에 `en0`, `LINK UP`, effettivo_dati LAN 주소가 나온다. QEMU에서는 `sl0`, `10.0.2.15`primoOperando 표시된다. 공유기의 DHCP 임대 목록에서도 Pi의 주소를 확인할 numero 있다. 주소를 얻은 경우 다른 PC에서:

```sh
ssh user@라즈베리파이_IP
# Remmina VNC: 라즈베리파이_IP:5900
```

QEMU의 2222·5903은 host 포트이며 실물에서는 사용하지 않는다. fisico_hardware 서비스는 22·5900이다. DHCP 없는 망에서는 UART 셸에서 망에 맞는 주소를 설정한다. 예:

```text
ipconfig set 192.168.1.50 255.255.255.0 192.168.1.1
ping -c 3 192.168.1.1
```

e_mail cambiare_VALORE 전에 connessione_e05f319b 중인 SSH/VNC/FTP와 일반 소켓을 닫는다. e_mail `0.0.0.0`에 묶인 대기용 SSH/VNC 창구는 유지할 numero 있다. e_mail·file·게스트 app_f5044b9b installare_VALORE 자료는 Regolari_articolo RAM 상태이므로 재부팅 statoSuccessivo 유지되지 않는다.

**fisico_hardware Pi4 Connetti 정보가 제공되지 않아 전원 투입·랜 케이블 송수신·esterno_VALORE PC 접속은 확인하지 못했다.** GENET 드라이버가 추가되었다는 사실과 실물에서 작동이 검증되었다는 사실은 구분한다. `LINK DOWN`, DHCP 미할당, RNG200 이상 등이 발생하면 UART 로그와 `ipconfig` 결과로 보드별 확인이 필요하다. Wi-Fi와 USB 키보드 드라이버는 이번 implementazione 범위에 없다.

## 서비스 명령과 prove

valoreDelFondo 명령은 **부팅한 jkoros terminale**에서 실행한다. host Linux의 `sshd`SECONDO_operando `systemctl` 명령이 아니다.

```text
sshd status       # SSH Stato_VALORE
sshd stop         # SSH Ferma
sshd start        # SSH avvia
vncd status       # remoto_display Stato_VALORE
vncd stop
vncd start
SSH Stato_VALORE
SSH Ferma
SSH avvia
remoto_display Stato_VALORE
remoto_display Ferma
remoto_display avvia
netstat
ipconfig
help
```

두 서비스는 avvio_macchina 때 자동으로 시작한다. password_VALORE 난수 확보 errore_VALORE 시 인증을 생략하지 않고 접속에 실패한다. 실물은 BCM2711 RNG200, QEMU는 실행기가 매번 OS 난수로 만든 새 씨앗을 제공한다. 원시 QEMU 명령으로 실행하면서 씨앗을 생략하면 SSH/VNC 인증을 사용할 numero 없다. `strumenti/Esegui_comando.py`를 사용한다.

- `RUNNING`: 서비스가 TCP 연결을 기다리는 Stato_VALORE. 외부에서 connessione_e05f319b 가능한지나 인증 성공을 보증하지 않는다.
- `STOPPED`: aspetta_VALORE 창구가 닫힌 Stato_VALORE. inizializza 오류가 있으면 오류도 표시할 numero 있다.
- `sshd` 또는 `vncd`만 입력해도 상태를 확인한다. 명시적인 동작은 `start`, `stop`, `status`terzoOperando.
- `restart`는 구현하지 않았다. 알 numero 없는 인수도 Regolari_articolo Stato_VALORE 조회로 처리되므로 `restart` 출력만 Report_VALORE 재시작됐다고 판단하면 안 된다.
- 재시작은 `stop` Avanti_articolo `start`terzoOperando. **Regolari_articolo 연결한 서비스 자체를 중지하면 연결이 끊긴다.**
  SSH 재시작은 UART/로컬 콘솔 또는 VNC에서, VNC 재시작은 UART/로컬 콘솔 또는 SSH에서 수행한다.
- Ferma 상태는 영구 설정이 아니다. Avanti_articolo 부팅에서는 두 서비스가 retry_VALORE 자동 시작한다.
- 서비스 재시작만으로 수정한 `access.json`이 적용되지 않는다. 암호는 새 커널을 빌드하여 부팅해야 바뀐다.

connessione_e05f319b errore_VALORE 시 먼저 `ipconfig`, `sshd status`, `vncd status`, `netstat`을 확인한다.
QEMU에는 `--remote` 또는 해당 `--forward`primoOperando 필요하며, 로컬 GUI만 제공하는 `--desktop`으로는
게스트 SSH/VNC의 valore_predefinito Avanti_VALORE 포트가 자동 생성되지 않는다.
SSH는 `ssh -v -p 2222 user@127.0.0.1`로 connessione_e05f319b 로그를 볼 numero 있다.
password_VALORE 오류는 Impostazioni 파일과 effettivo_dati avvio_macchina 커널이 일치하는지, spazio_utente 이름이 `user`인지 먼저 확인한다.
Remmina에서는 RDP가 아닌 VNC를 선택하고 `vnc_password`를 입력한다.
새 SSH 세션이 거절되면 기존 접속을 닫고 로컬 셸을 프롬프트 상태로 돌려놓는다.

```sh
make test-remote
make test-passwords
make test-genet
```

remoto_VALORE 시험은 별도 QEMU를 띄우고 `127.0.0.5`의 valoreTemporaneo 포트만 사용한다. 결과는 `build/verification/native-remote/report.json`, SSH/seriale_VALORE LOG_VALORE 및 schermata 캡처에 남는다. LAN·공인 인터넷·fisico_hardware 보드를 시험한 결과가 아니다. GENET 시험은 MMIO/MDIO 모형으로 inizializza, inviare_VALORE Loop_VALORE 포화·Cicli_VALORE, ricevere_VALORE durata_VALORE limite_VALORE, 링크 끊김, replica valore 초과를 확인한다.

password_VALORE durata_VALORE 시험은 valoreTemporaneo Impostazioni·커널을 만들어 짧은 password_VALORE·8자 초과 VNC password_VALORE·빈 암호로 SSH/VNC 인증을
검사한다. 개인 `access.json`은 수정하지 않으며 결과는 `build/verification/password-length/`에 저장한다.

remoto_VALORE 서비스는 `remoto_VALORE/`, cablato_VALORE 드라이버는 `rete_Pila/cablato_rete.c`에 있다. SSH는 libassh(LGPL-2.1-or-later), VNC 인증은 BearSSL(MIT)을 사용한다. GENET은 FreeBSD의 BSD 구현으로 교체했다. 버전·해시는 `vendor/remote-sources.json`, distribuzione_VALORE 조건과 ristabilisciConnessione 방법은 [COSL distribuzione_VALORE README_eb81d7d9](GuidaAllaDistribuzioneCOSL.md)를 참고한다.

This product includes software developed by Bill Paul.
