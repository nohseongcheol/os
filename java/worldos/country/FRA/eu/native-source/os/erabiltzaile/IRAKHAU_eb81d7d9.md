# 셸에서 실행하는 erabiltzaile 프로그램과 UDP

게스트에서 일반적인 `main(String[] args)` 형식의 소스를 직접 작성하고 컴파일하려면 [제한형 Java 개발 Ingurunea IRAKHAU_eb81d7d9](../../Dokumentazioa/자바개발환경.md)를 참고한다. 아래의 네이티브 ELF 개발과 별도로 `javac FILE.java`, `java CLASS`를 제공한다.

## 바로 exekutatu_komando

Ostalari Terminala 1:

```sh
cd /home/user/jkoros
python3 os/Tresnak/atzeko_planoko_eguneratze_datuak.py --port 9000
```

이 서버는 `127.0.0.1`에만 바인딩한다. 외부 연결을 받도록 방화벽이나 포트 전달을 변경하지 않는다. Ctrl+C로 종료한다.

Ostalari Terminala 2:

```sh
cd /home/user/jkoros
make run
```

게스트의 `jkoros>` 프롬프트에 Sarrera:

```text
apps
run hello first second
net
run netcheck
run udp 10.0.2.2 9000 hello
run stress 9000
```

- `hello`: 독립 Java ELF 실행과 benetako_datuak CPU baimen_balio `ring 3`, Argumentuak Irteera.
- `netcheck`: ataka_balio 중복, 잘못된 helduleku_balio/erakusle/luzera_balio, 비차단 받기와 ordua_balio 초과 egiaztatu.
- `udp`: IPv4 helbide·helburu_balio_a0fbc067 ataka_balio·한 Word_balio 메시지를 받아 UDP로 보내고 같은 응답을 egiaztatu. `UDP ECHO PASS`, `Exit: 0`이면 arrakasta.
- `stress`: Ostalari `10.0.2.2`의 Esleitu_balio 창구와 1,023/1,024바이트 데이터그램을 24회 왕복. 수신 Loop_balio 경계를 여러 번 지난다.

`make run`/`run-gui`는 `-netdev user,id=net0 -device rtl8139,netdev=net0`을 사용한다. 현재 주소는 게스트 `10.0.2.15/24`, atebide_balio `10.0.2.2`로 고정돼 있다. QEMU erabiltzaile 네트워크의 Ostalari atzitu_sarrera 주소를 사용한 예제다. 다른 네트워크 설정에는 맞춰 수정해야 하며 자동 DHCP는 없다. NIC 없이 실행하려면 `make -C os run NET_ARGS='-net none'`을 사용한다. 이때 aplik_f5044b9b 실행은 되지만 UDP 열기는 `-19`로 실패한다.

## 새 Java aplik_f5044b9b Erantsi_sarrera

`adibide/내프로그램.java`를 Hurrengoa_elementu 형식으로 만든다. 진입점은 Argumentuak 없는 `static int` 또는 `static void` 함수다. 인수는 erabiltzaile API로 조회한다.

```java
public final class 내프로그램 {
    public static int Exekutatu_2() {
        erabiltzaile.Idatzi("My program is running in user mode.\n");
        return 0;
    }
}
```

`os/erabiltzaile/aplik_f5044b9b.mk`에 추가한다.

```make
APP_NAMES += mine
APP_SOURCE_mine := erabiltzaile/adibide/내프로그램.java
APP_ENTRY_mine := 내프로그램.Exekutatu_2
```

여러 Java 파일을 쓰면 `APP_SOURCE_mine`에 공백으로 모두 나열한다. `erabiltzaile/deklarazio/erabiltzaile.java`는 자동으로 함께 컴파일한다.

```sh
cd /home/user/jkoros
make iso
make run
```

새로 부팅한 셸에서 `run mine`을 실행한다. 이미 exekutatu_komando 중인 VM에는 eraiki_sistema 결과가 자동 반영되지 않는다. aplik_f5044b9b 이름은 현재 셸의 ASCII Sarrera 제한에 맞춘 1~15자의 소문자 이름이며 Java Gela_balio·FUNTZIOA_balio·변수에는 한국어를 쓴다. Gehienekoa 32개 aplik_f5044b9b, 한 exekutatu_komando 파일은 Gehienekoa 2MiB다.

독립 ELF만 컴파일할 수도 있다.

```sh
cd /home/user/jkoros
python3 compiler/Konpilatzailea.py --target user --entry 인사.Exekutatu_2 \
    -o os/build/apps/hello.elf os/erabiltzaile/deklarazio/erabiltzaile.java os/erabiltzaile/adibide/인사.java
```

`--target user`는 **jkoros 전용 ABI**다. Linux 대상과 시스템 호출 번호가 다르므로 Ostalari 터미널에서 직접 실행하면 안 된다. `.class`는 별도 `java CLASS` 명령의 Laguntza_balio klip 안에서 실행한다. `.jar`와 일반 Linux exekutatu_komando 파일은 지원하지 않는다.

## erabiltzaile 네트워크 API

선언은 `deklarazio/erabiltzaile.java`에 있다. `bidali_datuak`/`자료받기`의 `int[]` elementu_elementu 한 개는 byte_balio bat(0~255)를 나타낸다. 한 데이터그램의 Gehienekoa datuak 길이는 1,024바이트다.

```java
int helduleku_balio = erabiltzaile.ireki_sare(0); // 0: 임시 lokal_esparru UDP ataka_balio 자동 hautapen_balio
int[] datuak = new int[32];
datuak[0] = 'H'; datuak[1] = 'i';
int 보낸길이 = erabiltzaile.bidali_datuak(helduleku_balio, 0x0a000202, 9000, datuak, 2);
int RECEIVED_luzera = erabiltzaile.자료받기(helduleku_balio, datuak, 1500);
erabiltzaile.itxi_sare(helduleku_balio);
```

benetako_datuak 프로그램에서는 Ireki·bidali·받기의 Negatiboa 반환값을 각각 검사한다. 완성된 예제는 `adibide/자료통신.java`에 있다. `자료받기`의 itxaron_balio 시간은 0~2,000밀리초이며 0은 즉시 반환이다. 받은 데이터그램이 배열보다 크면 해당 데이터그램을 버리고 `-90`을 반환한다. 창구당 수신 대기열은 한 개뿐이므로 Erantsi_sarrera 도착분은 버린다. `보낸주소`와 `보낸창구`로 마지막으로 받은 상대를 조회한다.

| 반환값 | 의미 |
| --- | --- |
| 0 이상 | helduleku_balio·prozesu_balio_sarrera luzera_balio·arrakasta 등 해당 함수의 EMAITZA |
| -5 | gailu_balio bidali_balio hutsegite_balio |
| -9 | 잘못되었거나 닫힌 Komunikazioa helduleku_balio |
| -11 | 비차단 받기에서 도착한 datuak 없음 |
| -14 | erabiltzaile erakusle/matrize_balio klip errorea |
| -19 | Laguntza_balio NIC 없음 |
| -22 | ataka_balio/itxaron_balio ordua_balio/Argumentuak balio errorea |
| -24 | 열린 sare_ataka 4개 한도 |
| -38 | 알 수 없는 시스템 호출 |
| -90 | datuak 또는 수신 matrize_balio Tamaina 문제 |
| -98 | lokal_esparru ataka_balio INDIZE 중복 |
| -101 | 지원하지 않는 helburu_balio_a0fbc067 helbide |
| -110 | ARP·gailu_balio·수신 ordua_balio 초과 |

IP 주소는 상위 바이트부터 표기한 32비트 값이다. `10.0.2.2`는 `0x0a000202`이다. 주소를 반환하는 함수는 kodeketa_balio 있는 Java `int`의 bit_balio 패턴을 사용하므로 상위 비트가 1인 정상 IP 주소가 음수로 보일 수 있다. 단순히 모든 API 반환값의 부호를 오류로 판단하면 안 된다.

## exekutatu_komando 경계와 시스템 호출

```text
shell run → JKAP에서 ELF baliozkotu·적재 → ring 3 erabiltzaile aplik_f5044b9b
                                 ↓ int 0x80
                      erakusle 검사 → Java nukleo_balio API → RTL8139/UDP
                                 ↓ irten_aplik·salbuespen·ordua_balio 초과
                                shell 복귀
```

시스템 호출 레지스터는 `EAX=INDIZE`, `EBX,ECX,EDX,ESI,EDI=Argumentuak`, `EAX=EMAITZA`다. Java 호출 스택 ABI는 컴파일러가 erabiltzaile 스텁에서 이 형식으로 바꾼다. C의 POSIX/JNI ABI가 아니다.

| INDIZE | 호출 |
| --- | --- |
| 0 | irten_aplik(Egoera_balio KODE_balio) — Exekutatu_2/errorea 런타임에서 사용 |
| 1 | kate_balio Idatzi |
| 2 / 3 | Argumentuak elementu_ZENBATU / Argumentuak kate_balio helbide |
| 10 | UDP Ireki |
| 11 | UDP bidali(helduleku_balio, IP, helburu_balio_a0fbc067 ataka_balio, matrize_balio helbide, luzera_balio) |
| 12 | UDP 받기(helduleku_balio, matrize_balio helbide, Muga milisegundo) |
| 13 | UDP Itxi |
| 14 | lokal_esparru IP helbide |
| 15 / 16 | 마지막 pareko_balio IP / UDP ataka_balio |
| 20 | RAM Fitxategia Irakurri(Izena int[] helbide, Irteera int[] helbide) |
| 21 | RAM Fitxategia Idatzi(Izena int[] helbide, Sarrera int[] helbide, byte_balio luzera_balio) |
| 22 | UTF-16 KODE_balio unitate_balio 문자 Irteera(0~65535) |

Fitxategia API는 `erabiltzaile.파일읽기(int[] Izena, int[] datuak)`와 `erabiltzaile.idatzi_fitxategi(int[] Izena, int[] datuak, int luzera_balio)`다. 이름은 ASCII KODE_balio matrize_balio(Gehienekoa 64칸, 0 irten_aplik 또는 matrize_balio 끝), datuak elementu_elementu 하나는 한 바이트다. 반환값은 읽거나 쓴 길이이며 Fitxategia 없음 `-2`, erakusle errorea `-14`, Izena/luzera_balio errorea `-22`, Fitxategia 슬롯 부족 `-28`, Tamaina 초과 `-90`을 반환한다. 쓰기는 baliozkotu 후 Fitxategia 전체를 대체한다. `erabiltzaile.idatzi_karaktere_balio(int)`는 문자를 단말에 출력한다. Java 프로그램의 일반 `java.io` 구현은 아니다.

`실행권한()`은 시스템 호출이 아니라 erabiltzaile 모드에서 CS의 하위 비트를 직접 읽으므로 benetako_datuak exekutatu_komando 권한을 확인한다. nukleo_balio 포트 접근용 `gailu_balio` native 함수는 erabiltzaile helburu_balio 컴파일에서 거부한다. ELF에 직접 특권 명령을 넣더라도 CPU가 차단한다.

## 범위와 Muga

- 한 번에 한 프로그램만 실행하며 완료 후 셸로 돌아온다. 백그라운드 exekutatu_komando, 파이프, 프로세스 간 통신은 없다. exekutatu_komando 파일은 커널의 Irakurri 전용 JKAP 묶음에서 적재한다. datuak 파일에는 주기억 파일체계와 전용 IDE 보존 형식이 있다.
- erabiltzaile 가상 helbide `0x04000000..0x043fffff`를 물리 8~12MiB에 연결한다. exekutatu_komando 영상은 aurrekoa_balio 2MiB, 인수는 `0x04300000`부터, 스택은 영역 끝에서 시작한다. nukleo_balio identity 페이지는 supervisor 전용이다.
- 실행마다 4MiB erabiltzaile 영역을 비우고 Fitxategia 구역을 복사해 BSS·matrize_balio 영역을 초기화한다. erabiltzaile GC는 없지만 irten_aplik 후 Hurrengoa_elementu exekutatu_komando 때 영역을 재사용한다. 인수는 공백으로 분리한 Gehienekoa 16개이며 Aipua/이스케이프 파싱은 없다.
- erabiltzaile 페이지의 KODE_balio/datuak 분리 Irakurri 전용 Ezarpenak, NX, 스택 guard, ASLR은 아직 없다. 커널과 erabiltzaile Memoria_datuak·포트 baimen_balio 경계를 구현한 초기판이지 보안 인증된 샌드박스는 아니다.
- PIT 100Hz로 약 3초 exekutatu_komando 상한을 두며 ordua_balio 초과는 `Exit: 124`다. erabiltzaile CPU 예외는 `128 + salbuespen INDIZE`(페이지 errorea 142, 특권 위반 141), Java matrize_balio/계산 오류는 101~105다. nukleo_balio 오류까지 복구하는 구조는 아니다.
- 네트워크는 PCI bus 0/function 0의 RTL8139, estatiko_balio IPv4, ARP, UDP만 지원한다. NIC는 폴링하고 송신은 동기식이다. IPv4 단편 재조립·TCP·DNS·DHCP·IPv6·HTTP·TLS·일반 `java.net`은 미지원이다. IPv4 UDP kontroleko_batura 0은 규약에 따라 허용하고, 그 외 UDP/IP 검사합과 길이는 검증한다.
- erabiltzaile exekutatu_komando·네트워크·babestu_balio 경계 전체 시험은 QEMU에서 수행했다. VirtualBox에서도 `make vbox`로 부팅과 `run hello vbox`의 ring 3 exekutatu_komando·정상 종료를 확인했다. VirtualBox PCnet/E1000용 드라이버는 없어 그 환경의 네트워크는 지원하지 않는다.

## baliozkotu 근거

`make test`는 Konpilatzailea 14개 시험, Java 패킷 baldintza 2,201개 검사, 기존 shell ELF/ISO 부팅 시험, erabiltzaile ELF/benetako_datuak UDP/babestu_balio 경계 시험을 실행한다. 네트워크 시험은 루프백 서버가 받은 자료의 luzera_balio·해시까지 `os/build/사용자통신시험.json`에 기록한다. 시험용 손상된 ELF·특권 Komandoa·무한 iterazio_balio 프로그램은 임시 묶음에만 넣으며 배포용 `apps` 목록에는 넣지 않는다.

참고한 일차 datuak: [Intel 시스템 프로그래밍 명세](https://www.intel.com/content/www/us/en/developer/articles/technical/intel-sdm.html), [QEMU RTL8139 구현](https://github.com/qemu/qemu/blob/master/hw/net/rtl8139.c), [QEMU 네트워크 IRAKHAU_eb81d7d9](https://www.qemu.org/docs/master/system/devices/net.html), [IPv4 RFC 791](https://www.rfc-editor.org/rfc/rfc791), [ARP RFC 826](https://www.rfc-editor.org/rfc/rfc826), [UDP RFC 768](https://www.rfc-editor.org/rfc/rfc768).
