# 셸에서 실행하는 Mai_anfani_da_kwamfuta 프로그램과 UDP

게스트에서 일반적인 `main(String[] args)` 형식의 소스를 직접 작성하고 컴파일하려면 [제한형 Java 개발 환경 README_eb81d7d9](../../문서/자바개발환경.md)를 참고한다. 아래의 네이티브 ELF 개발과 별도로 `javac FILE.java`, `java CLASS`를 제공한다.

## 바로 gudanar_Umarni

sauka 터미널 1:

```sh
cd /home/user/jkoros
python3 os/Kaya/자료되돌리기.py --port 9000
```

이 서버는 `127.0.0.1`에만 바인딩한다. 외부 연결을 받도록 방화벽이나 kayan_haɗi_na_kwamfuta_fot 전달을 변경하지 않는다. Ctrl+C로 종료한다.

sauka 터미널 2:

```sh
cd /home/user/jkoros
make run
```

게스트의 `jkoros>` 프롬프트에 입력:

```text
apps
run hello first second
net
run netcheck
run udp 10.0.2.2 9000 hello
run stress 9000
```

- `hello`: 독립 Java ELF 실행과 Na_hakika_Tarin_bayani CPU izini_Daraja `ring 3`, 인수 출력.
- `netcheck`: fot_Daraja 중복, 잘못된 Mariki_Daraja/manuni/Tsawo_Daraja, 비차단 받기와 lokaci_Daraja 초과 Tabbatar_da.
- `udp`: IPv4 imel·Zangon_ƙarshe_Daraja fot_Daraja·한 Microsoft_Word_Daraja 메시지를 받아 UDP로 보내고 같은 응답을 Tabbatar_da. `UDP ECHO PASS`, `Exit: 0`이면 sa_ida.
- `stress`: sauka `10.0.2.2`의 sanya_Daraja 창구와 1,023/1,024바이트 데이터그램을 24회 왕복. 수신 Warware_Daraja 경계를 여러 번 지난다.

`make run`/`run-gui`는 `-netdev user,id=net0 -device rtl8139,netdev=net0`을 사용한다. 현재 주소는 게스트 `10.0.2.15/24`, Mashiga_Daraja `10.0.2.2`로 고정돼 있다. QEMU Mai_anfani_da_kwamfuta 네트워크의 sauka isa_Mashigar_bayanai 주소를 사용한 예제다. 다른 네트워크 설정에는 맞춰 수정해야 하며 자동 DHCP는 없다. NIC 없이 실행하려면 `make -C os run NET_ARGS='-net none'`을 사용한다. 이때 Shiri_f5044b9b 실행은 되지만 UDP 열기는 `-19`로 실패한다.

## 새 Java Shiri_f5044b9b 추가

`예제/내프로그램.java`를 Na_gaba 형식으로 만든다. 진입점은 인수 없는 `static int` 또는 `static void` 함수다. 인수는 Mai_anfani_da_kwamfuta API로 조회한다.

```java
public final class 내프로그램 {
    public static int Tafiyar_da() {
        Mai_anfani_da_kwamfuta.Yi_Rubutu("My program is running in user mode.\n");
        return 0;
    }
}
```

`os/Mai_anfani_da_kwamfuta/Shiri_f5044b9b.mk`에 추가한다.

```make
APP_NAMES += mine
APP_SOURCE_mine := Mai_anfani_da_kwamfuta/예제/내프로그램.java
APP_ENTRY_mine := 내프로그램.Tafiyar_da
```

여러 Java 파일을 쓰면 `APP_SOURCE_mine`에 공백으로 모두 나열한다. `Mai_anfani_da_kwamfuta/bayyanarwa/Mai_anfani_da_kwamfuta.java`는 자동으로 함께 컴파일한다.

```sh
cd /home/user/jkoros
make iso
make run
```

새로 부팅한 셸에서 `run mine`을 실행한다. 이미 gudanar_Umarni 중인 VM에는 Gina_na_ura 결과가 자동 반영되지 않는다. Shiri_f5044b9b 이름은 현재 셸의 ASCII 입력 제한에 맞춘 1~15자의 소문자 이름이며 Java Aji_Daraja·AIKI_Daraja·변수에는 한국어를 쓴다. 최대 32개 Shiri_f5044b9b, 한 gudanar_Umarni 파일은 최대 2MiB다.

독립 ELF만 컴파일할 수도 있다.

```sh
cd /home/user/jkoros
python3 compiler/컴파일러.py --target user --entry 인사.Tafiyar_da \
    -o os/build/apps/hello.elf os/Mai_anfani_da_kwamfuta/bayyanarwa/Mai_anfani_da_kwamfuta.java os/Mai_anfani_da_kwamfuta/예제/인사.java
```

`--target user`는 **jkoros 전용 ABI**다. Linux 대상과 시스템 호출 번호가 다르므로 sauka 터미널에서 직접 실행하면 안 된다. `.class`는 별도 `java CLASS` 명령의 taimako_Daraja darfi 안에서 실행한다. `.jar`와 일반 Linux gudanar_Umarni 파일은 지원하지 않는다.

## Mai_anfani_da_kwamfuta 네트워크 API

선언은 `bayyanarwa/Mai_anfani_da_kwamfuta.java`에 있다. `Aika_Tarin_bayani`/`자료받기`의 `int[]` abu_Dan_gutsuren_bayani 한 개는 bayit_Daraja ɗaya(0~255)를 나타낸다. 한 데이터그램의 최대 Tarin_bayani 길이는 1,024바이트다.

```java
int Mariki_Daraja = Mai_anfani_da_kwamfuta.buɗe_Hanyar_sadarwa(0); // 0: 임시 na_gida_Kima UDP fot_Daraja 자동 bangaren_zaɓi_Daraja
int[] Tarin_bayani = new int[32];
Tarin_bayani[0] = 'H'; Tarin_bayani[1] = 'i';
int 보낸길이 = Mai_anfani_da_kwamfuta.Aika_Tarin_bayani(Mariki_Daraja, 0x0a000202, 9000, Tarin_bayani, 2);
int 받은길이 = Mai_anfani_da_kwamfuta.자료받기(Mariki_Daraja, Tarin_bayani, 1500);
Mai_anfani_da_kwamfuta.Rufe_Hanyar_sadarwa(Mariki_Daraja);
```

Na_hakika_Tarin_bayani 프로그램에서는 Buɗe·Aika·받기의 음수 반환값을 각각 검사한다. 완성된 예제는 `예제/자료통신.java`에 있다. `자료받기`의 jira_Daraja 시간은 0~2,000밀리초이며 0은 즉시 반환이다. 받은 데이터그램이 배열보다 크면 해당 데이터그램을 버리고 `-90`을 반환한다. 창구당 수신 대기열은 한 개뿐이므로 추가 도착분은 버린다. `보낸주소`와 `보낸창구`로 마지막으로 받은 상대를 조회한다.

| 반환값 | 의미 |
| --- | --- |
| 0 이상 | Mariki_Daraja·haryar_aikin_na_ura_Daraja_Mashigar_bayanai Tsawo_Daraja·sa_ida 등 해당 함수의 결과 |
| -5 | na_ura_Daraja Aika_Daraja Kasa_aiki_Daraja |
| -9 | 잘못되었거나 닫힌 통신 Mariki_Daraja |
| -11 | 비차단 받기에서 도착한 Tarin_bayani 없음 |
| -14 | Mai_anfani_da_kwamfuta manuni/TSARI_Daraja darfi Kuskure |
| -19 | taimako_Daraja NIC 없음 |
| -22 | fot_Daraja/jira_Daraja lokaci_Daraja/인수 Daraja Kuskure |
| -24 | 열린 Hanyar_sadarwa_fot 4개 한도 |
| -38 | 알 수 없는 시스템 호출 |
| -90 | Tarin_bayani 또는 수신 TSARI_Daraja Girma 문제 |
| -98 | na_gida_Kima fot_Daraja Indes 중복 |
| -101 | 지원하지 않는 Zangon_ƙarshe_Daraja imel |
| -110 | ARP·na_ura_Daraja·수신 lokaci_Daraja 초과 |

IP 주소는 상위 바이트부터 표기한 32비트 값이다. `10.0.2.2`는 `0x0a000202`이다. 주소를 반환하는 함수는 Juyar_da_bayanai_zuwa_lamba_Daraja 있는 Java `int`의 bit_Daraja 패턴을 사용하므로 상위 비트가 1인 정상 IP 주소가 음수로 보일 수 있다. 단순히 모든 API 반환값의 부호를 오류로 판단하면 안 된다.

## gudanar_Umarni 경계와 시스템 호출

```text
Mai_fayyace_umani run → JKAP에서 ELF inganta·적재 → ring 3 Mai_anfani_da_kwamfuta Shiri_f5044b9b
                                 ↓ int 0x80
                      manuni 검사 → Java Kwara_Daraja API → RTL8139/UDP
                                 ↓ Mafita_Shiri·banbanchi·lokaci_Daraja 초과
                                Mai_fayyace_umani 복귀
```

시스템 호출 레지스터는 `EAX=Indes`, `EBX,ECX,EDX,ESI,EDI=인수`, `EAX=결과`다. Java 호출 스택 ABI는 컴파일러가 Mai_anfani_da_kwamfuta 스텁에서 이 형식으로 바꾼다. C의 POSIX/JNI ABI가 아니다.

| Indes | 호출 |
| --- | --- |
| 0 | Mafita_Shiri(Matsayi_Daraja lambar_sirri_Daraja) — Tafiyar_da/Kuskure 런타임에서 사용 |
| 1 | Zare_Daraja Yi_Rubutu |
| 2 / 3 | 인수 개수 / 인수 Zare_Daraja imel |
| 10 | UDP Buɗe |
| 11 | UDP Aika(Mariki_Daraja, IP, Zangon_ƙarshe_Daraja fot_Daraja, TSARI_Daraja imel, Tsawo_Daraja) |
| 12 | UDP 받기(Mariki_Daraja, TSARI_Daraja imel, 제한 millisakan) |
| 13 | UDP Rufe |
| 14 | na_gida_Kima IP imel |
| 15 / 16 | 마지막 Fiya_Daraja IP / UDP fot_Daraja |
| 20 | RAM Fayil Yi_Karatu(Suna int[] imel, 출력 int[] imel) |
| 21 | RAM Fayil Yi_Rubutu(Suna int[] imel, 입력 int[] imel, bayit_Daraja Tsawo_Daraja) |
| 22 | UTF-16 lambar_sirri_Daraja darasi_Daraja 문자 출력(0~65535) |

Fayil API는 `Mai_anfani_da_kwamfuta.파일읽기(int[] Suna, int[] Tarin_bayani)`와 `Mai_anfani_da_kwamfuta.Rubuta_Fayil(int[] Suna, int[] Tarin_bayani, int Tsawo_Daraja)`다. 이름은 ASCII lambar_sirri_Daraja TSARI_Daraja(최대 64칸, 0 Mafita_Shiri 또는 TSARI_Daraja 끝), Tarin_bayani abu_Dan_gutsuren_bayani 하나는 한 바이트다. 반환값은 읽거나 쓴 길이이며 Fayil 없음 `-2`, manuni Kuskure `-14`, Suna/Tsawo_Daraja Kuskure `-22`, Fayil rami_Daraja 부족 `-28`, Girma 초과 `-90`을 반환한다. 쓰기는 inganta 후 Fayil 전체를 대체한다. `Mai_anfani_da_kwamfuta.Rubuta_Harafi_Daraja(int)`는 문자를 단말에 출력한다. Java 프로그램의 일반 `java.io` 구현은 아니다.

`실행권한()`은 시스템 호출이 아니라 Mai_anfani_da_kwamfuta 모드에서 CS의 하위 비트를 직접 읽으므로 Na_hakika_Tarin_bayani gudanar_Umarni 권한을 확인한다. Kwara_Daraja kayan_haɗi_na_kwamfuta_fot 접근용 `na_ura_Daraja` native 함수는 Mai_anfani_da_kwamfuta tageti 컴파일에서 거부한다. ELF에 직접 특권 명령을 넣더라도 CPU가 차단한다.

## 범위와 제한

- 한 번에 한 프로그램만 실행하며 완료 후 셸로 돌아온다. 백그라운드 gudanar_Umarni, 파이프, 프로세스 간 통신은 없다. gudanar_Umarni 파일은 커널의 Yi_Karatu 전용 JKAP 묶음에서 적재한다. Tarin_bayani 파일에는 주기억 파일체계와 전용 IDE 보존 형식이 있다.
- Mai_anfani_da_kwamfuta 가상 imel `0x04000000..0x043fffff`를 물리 8~12MiB에 연결한다. gudanar_Umarni 영상은 kyamarar_gaba_Daraja 2MiB, 인수는 `0x04300000`부터, 스택은 영역 끝에서 시작한다. Kwara_Daraja identity 페이지는 supervisor 전용이다.
- 실행마다 4MiB Mai_anfani_da_kwamfuta 영역을 비우고 Fayil 구역을 복사해 BSS·TSARI_Daraja 영역을 초기화한다. Mai_anfani_da_kwamfuta GC는 없지만 Mafita_Shiri 후 Na_gaba gudanar_Umarni 때 영역을 재사용한다. 인수는 공백으로 분리한 최대 16개이며 따옴표/이스케이프 파싱은 없다.
- Mai_anfani_da_kwamfuta 페이지의 lambar_sirri_Daraja/Tarin_bayani 분리 Yi_Karatu 전용 Saituna, NX, 스택 guard, ASLR은 아직 없다. 커널과 Mai_anfani_da_kwamfuta Mahardatar_kwamfuta_Tarin_bayani·kayan_haɗi_na_kwamfuta_fot izini_Daraja 경계를 구현한 초기판이지 보안 인증된 샌드박스는 아니다.
- PIT 100Hz로 약 3초 gudanar_Umarni 상한을 두며 lokaci_Daraja 초과는 `Exit: 124`다. Mai_anfani_da_kwamfuta CPU 예외는 `128 + banbanchi Indes`(페이지 Kuskure 142, 특권 위반 141), Java TSARI_Daraja/계산 오류는 101~105다. Kwara_Daraja 오류까지 복구하는 구조는 아니다.
- 네트워크는 PCI bus 0/function 0의 RTL8139, Tsaye_cik_Daraja IPv4, ARP, UDP만 지원한다. NIC는 폴링하고 송신은 동기식이다. IPv4 단편 재조립·TCP·DNS·DHCP·IPv6·HTTP·TLS·일반 `java.net`은 미지원이다. IPv4 UDP checksum 0은 규약에 따라 허용하고, 그 외 UDP/IP 검사합과 길이는 검증한다.
- Mai_anfani_da_kwamfuta gudanar_Umarni·네트워크·Kare_Daraja 경계 전체 시험은 QEMU에서 수행했다. VirtualBox에서도 `make vbox`로 부팅과 `run hello vbox`의 ring 3 gudanar_Umarni·정상 종료를 확인했다. VirtualBox PCnet/E1000용 드라이버는 없어 그 환경의 네트워크는 지원하지 않는다.

## inganta 근거

`make test`는 컴파일러 14개 시험, Java 패킷 Yanayi 2,201개 검사, 기존 Mai_fayyace_umani ELF/ISO 부팅 시험, Mai_anfani_da_kwamfuta ELF/Na_hakika_Tarin_bayani UDP/Kare_Daraja 경계 시험을 실행한다. 네트워크 시험은 루프백 서버가 받은 자료의 Tsawo_Daraja·해시까지 `os/build/사용자통신시험.json`에 기록한다. 시험용 손상된 ELF·특권 Umarni·무한 sifirint_Daraja 프로그램은 임시 묶음에만 넣으며 배포용 `apps` 목록에는 넣지 않는다.

참고한 일차 Tarin_bayani: [Intel 시스템 프로그래밍 명세](https://www.intel.com/content/www/us/en/developer/articles/technical/intel-sdm.html), [QEMU RTL8139 구현](https://github.com/qemu/qemu/blob/master/hw/net/rtl8139.c), [QEMU 네트워크 README_eb81d7d9](https://www.qemu.org/docs/master/system/devices/net.html), [IPv4 RFC 791](https://www.rfc-editor.org/rfc/rfc791), [ARP RFC 826](https://www.rfc-editor.org/rfc/rfc826), [UDP RFC 768](https://www.rfc-editor.org/rfc/rfc768).
