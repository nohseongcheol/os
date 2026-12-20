# 셸에서 실행하는 kaiwhakamahi 프로그램과 UDP

게스트에서 일반적인 `main(String[] args)` 형식의 소스를 직접 작성하고 컴파일하려면 [제한형 Java whakapakaritanga 환경 PĀNUIMAI_eb81d7d9](../../mauhanga/자바개발환경.md)를 참고한다. 아래의 네이티브 ELF 개발과 별도로 `javac FILE.java`, `java CLASS`를 제공한다.

## 바로 kawe_tono

taurima Tauranga 1:

```sh
cd /home/user/jkoros
python3 os/Ngā_Utauta/자료되돌리기.py --port 9000
```

이 서버는 `127.0.0.1`에만 바인딩한다. 외부 연결을 받도록 방화벽이나 포트 전달을 변경하지 않는다. Ctrl+C로 종료한다.

taurima Tauranga 2:

```sh
cd /home/user/jkoros
make run
```

게스트의 `jkoros>` 프롬프트에 kōkuhunga:

```text
apps
run hello first second
net
run netcheck
run udp 10.0.2.2 9000 hello
run stress 9000
```

- `hello`: 독립 Java ELF 실행과 tūturu_raraunga CPU mana_uru_uara `ring 3`, 인수 huaputa.
- `netcheck`: kawe_uara 중복, 잘못된 raweke_uara/atatohu/roa_uara, 비차단 받기와 TIME_uara 초과 manatoko.
- `udp`: IPv4 ADDRESS·ūnga_uara kawe_uara·한 Word_uara 메시지를 받아 UDP로 보내고 같은 응답을 manatoko. `UDP ECHO PASS`, `Exit: 0`이면 angitu.
- `stress`: taurima `10.0.2.2`의 tautapa_uara 창구와 1,023/1,024바이트 데이터그램을 24회 왕복. 수신 Loop_uara 경계를 여러 번 지난다.

`make run`/`run-gui`는 `-netdev user,id=net0 -device rtl8139,netdev=net0`을 사용한다. 현재 주소는 게스트 `10.0.2.15/24`, waharoa_uara `10.0.2.2`로 고정돼 있다. QEMU kaiwhakamahi 네트워크의 taurima uru_tāurunga 주소를 사용한 예제다. 다른 네트워크 설정에는 맞춰 수정해야 하며 자동 DHCP는 없다. NIC 없이 실행하려면 `make -C os run NET_ARGS='-net none'`을 사용한다. 이때 kaupapa_f5044b9b 실행은 되지만 UDP 열기는 `-19`로 실패한다.

## 새 Java kaupapa_f5044b9b 추가

`예제/내프로그램.java`를 Panuku_tuemi 형식으로 만든다. 진입점은 인수 없는 `static int` 또는 `static void` 함수다. 인수는 kaiwhakamahi API로 조회한다.

```java
public final class 내프로그램 {
    public static int whakahaere() {
        kaiwhakamahi.Tuhia("My program is running in user mode.\n");
        return 0;
    }
}
```

`os/kaiwhakamahi/kaupapa_f5044b9b.mk`에 추가한다.

```make
APP_NAMES += mine
APP_SOURCE_mine := kaiwhakamahi/예제/내프로그램.java
APP_ENTRY_mine := 내프로그램.whakahaere
```

여러 Java 파일을 쓰면 `APP_SOURCE_mine`에 공백으로 모두 나열한다. `kaiwhakamahi/선언/kaiwhakamahi.java`는 자동으로 함께 컴파일한다.

```sh
cd /home/user/jkoros
make iso
make run
```

새로 부팅한 셸에서 `run mine`을 실행한다. 이미 kawe_tono 중인 VM에는 hanga_pūnaha 결과가 자동 반영되지 않는다. kaupapa_f5044b9b 이름은 현재 셸의 ASCII kōkuhunga 제한에 맞춘 1~15자의 소문자 이름이며 Java tauaha_uara·TAUMAHI_uara·변수에는 한국어를 쓴다. mōrahi 32개 kaupapa_f5044b9b, 한 kawe_tono 파일은 mōrahi 2MiB다.

독립 ELF만 컴파일할 수도 있다.

```sh
cd /home/user/jkoros
python3 compiler/컴파일러.py --target user --entry 인사.whakahaere \
    -o os/build/apps/hello.elf os/kaiwhakamahi/선언/kaiwhakamahi.java os/kaiwhakamahi/예제/인사.java
```

`--target user`는 **jkoros 전용 ABI**다. Linux 대상과 시스템 호출 번호가 다르므로 taurima 터미널에서 직접 실행하면 안 된다. `.class`는 별도 `java CLASS` 명령의 Tautoko_uara topenga 안에서 실행한다. `.jar`와 일반 Linux kawe_tono 파일은 지원하지 않는다.

## kaiwhakamahi 네트워크 API

선언은 `선언/kaiwhakamahi.java`에 있다. `tuku_raraunga`/`자료받기`의 `int[]` tuemi_huānga 한 개는 paita_uara tahi(0~255)를 나타낸다. 한 데이터그램의 mōrahi raraunga 길이는 1,024바이트다.

```java
int raweke_uara = kaiwhakamahi.tiwhikete_whatunga(0); // 0: 임시 paetata_whānuitanga UDP kawe_uara 자동 tīpakonga_uara
int[] raraunga = new int[32];
raraunga[0] = 'H'; raraunga[1] = 'i';
int 보낸길이 = kaiwhakamahi.tuku_raraunga(raweke_uara, 0x0a000202, 9000, raraunga, 2);
int RECEIVED_roa = kaiwhakamahi.자료받기(raweke_uara, raraunga, 1500);
kaiwhakamahi.kati_whatunga(raweke_uara);
```

tūturu_raraunga 프로그램에서는 Huaki·tuku·받기의 음수 반환값을 각각 검사한다. 완성된 예제는 `예제/자료통신.java`에 있다. `자료받기`의 대기 시간은 0~2,000밀리초이며 0은 즉시 반환이다. 받은 데이터그램이 배열보다 크면 해당 데이터그램을 버리고 `-90`을 반환한다. 창구당 수신 대기열은 한 개뿐이므로 추가 도착분은 버린다. `보낸주소`와 `보낸창구`로 마지막으로 받은 상대를 조회한다.

| 반환값 | 의미 |
| --- | --- |
| 0 이상 | raweke_uara·Hātepe_uara_tāurunga roa_uara·angitu 등 해당 함수의 mēhua |
| -5 | pūkoro_uara tuku_uara rahunga_uara |
| -9 | 잘못되었거나 닫힌 통신 raweke_uara |
| -11 | 비차단 받기에서 도착한 raraunga 없음 |
| -14 | kaiwhakamahi atatohu/HUĀNGA_uara topenga Pōhēhē |
| -19 | Tautoko_uara NIC 없음 |
| -22 | kawe_uara/대기 TIME_uara/인수 uara Pōhēhē |
| -24 | 열린 whatunga_kawe 4개 한도 |
| -38 | 알 수 없는 시스템 호출 |
| -90 | raraunga 또는 수신 HUĀNGA_uara rahi 문제 |
| -98 | paetata_whānuitanga kawe_uara INDEX 중복 |
| -101 | 지원하지 않는 ūnga_uara ADDRESS |
| -110 | ARP·pūkoro_uara·수신 TIME_uara 초과 |

IP 주소는 상위 바이트부터 표기한 32비트 값이다. `10.0.2.2`는 `0x0a000202`이다. 주소를 반환하는 함수는 whakawaehere_uara 있는 Java `int`의 moka_uara 패턴을 사용하므로 상위 비트가 1인 정상 IP 주소가 음수로 보일 수 있다. 단순히 모든 API 반환값의 부호를 오류로 판단하면 안 된다.

## kawe_tono 경계와 시스템 호출

```text
anga run → JKAP에서 ELF whakamana·적재 → ring 3 kaiwhakamahi kaupapa_f5044b9b
                                 ↓ int 0x80
                      atatohu 검사 → Java kākano_uara_0611a8a8 API → RTL8139/UDP
                                 ↓ Putaatu_kaupapa·예외·TIME_uara 초과
                                anga 복귀
```

시스템 호출 레지스터는 `EAX=INDEX`, `EBX,ECX,EDX,ESI,EDI=인수`, `EAX=mēhua`다. Java 호출 스택 ABI는 컴파일러가 kaiwhakamahi 스텁에서 이 형식으로 바꾼다. C의 POSIX/JNI ABI가 아니다.

| INDEX | 호출 |
| --- | --- |
| 0 | Putaatu_kaupapa(tūnga_uara CODE_uara) — whakahaere/Pōhēhē 런타임에서 사용 |
| 1 | aho_uara Tuhia |
| 2 / 3 | 인수 tuemi_COUNT / 인수 aho_uara ADDRESS |
| 10 | UDP Huaki |
| 11 | UDP tuku(raweke_uara, IP, ūnga_uara kawe_uara, HUĀNGA_uara ADDRESS, roa_uara) |
| 12 | UDP 받기(raweke_uara, HUĀNGA_uara ADDRESS, 제한 hēkonamano) |
| 13 | UDP Kati |
| 14 | paetata_whānuitanga IP ADDRESS |
| 15 / 16 | 마지막 hoa_uara IP / UDP kawe_uara |
| 20 | RAM Kōnae Pānuitia(Ingoa int[] ADDRESS, huaputa int[] ADDRESS) |
| 21 | RAM Kōnae Tuhia(Ingoa int[] ADDRESS, kōkuhunga int[] ADDRESS, paita_uara roa_uara) |
| 22 | UTF-16 CODE_uara ngā_wae_uara 문자 huaputa(0~65535) |

Kōnae API는 `kaiwhakamahi.파일읽기(int[] Ingoa, int[] raraunga)`와 `kaiwhakamahi.tuhi_kōnae(int[] Ingoa, int[] raraunga, int roa_uara)`다. 이름은 ASCII CODE_uara HUĀNGA_uara(mōrahi 64칸, 0 Putaatu_kaupapa 또는 HUĀNGA_uara 끝), raraunga tuemi_huānga 하나는 한 바이트다. 반환값은 읽거나 쓴 길이이며 Kōnae 없음 `-2`, atatohu Pōhēhē `-14`, Ingoa/roa_uara Pōhēhē `-22`, Kōnae kāniwha_uara 부족 `-28`, rahi 초과 `-90`을 반환한다. 쓰기는 whakamana 후 Kōnae 전체를 대체한다. `kaiwhakamahi.tuhi_pūāhua_uara(int)`는 문자를 단말에 출력한다. Java 프로그램의 일반 `java.io` 구현은 아니다.

`실행권한()`은 시스템 호출이 아니라 kaiwhakamahi 모드에서 CS의 하위 비트를 직접 읽으므로 tūturu_raraunga kawe_tono 권한을 확인한다. kākano_uara_0611a8a8 포트 접근용 `pūkoro_uara` native 함수는 kaiwhakamahi ūnga 컴파일에서 거부한다. ELF에 직접 특권 명령을 넣더라도 CPU가 차단한다.

## 범위와 제한

- 한 번에 한 프로그램만 실행하며 완료 후 셸로 돌아온다. 백그라운드 kawe_tono, 파이프, 프로세스 간 통신은 없다. kawe_tono 파일은 커널의 Pānuitia 전용 JKAP 묶음에서 적재한다. raraunga 파일에는 주기억 파일체계와 전용 IDE 보존 형식이 있다.
- kaiwhakamahi 가상 ADDRESS `0x04000000..0x043fffff`를 물리 8~12MiB에 연결한다. kawe_tono 영상은 앞 2MiB, 인수는 `0x04300000`부터, 스택은 영역 끝에서 시작한다. kākano_uara_0611a8a8 identity 페이지는 supervisor 전용이다.
- 실행마다 4MiB kaiwhakamahi 영역을 비우고 Kōnae 구역을 복사해 BSS·HUĀNGA_uara 영역을 초기화한다. kaiwhakamahi GC는 없지만 Putaatu_kaupapa 후 Panuku_tuemi kawe_tono 때 영역을 재사용한다. 인수는 공백으로 분리한 mōrahi 16개이며 Kī_horipū/이스케이프 파싱은 없다.
- kaiwhakamahi 페이지의 CODE_uara/raraunga 분리 Pānuitia 전용 Ngā_Tautuhinga, NX, 스택 guard, ASLR은 아직 없다. 커널과 kaiwhakamahi Pūmahara_raraunga·포트 mana_uru_uara 경계를 구현한 초기판이지 보안 인증된 샌드박스는 아니다.
- PIT 100Hz로 약 3초 kawe_tono 상한을 두며 TIME_uara 초과는 `Exit: 124`다. kaiwhakamahi CPU 예외는 `128 + 예외 INDEX`(페이지 Pōhēhē 142, 특권 위반 141), Java HUĀNGA_uara/계산 오류는 101~105다. kākano_uara_0611a8a8 오류까지 복구하는 구조는 아니다.
- 네트워크는 PCI bus 0/function 0의 RTL8139, pateko_uara IPv4, ARP, UDP만 지원한다. NIC는 폴링하고 송신은 동기식이다. IPv4 단편 재조립·TCP·DNS·DHCP·IPv6·HTTP·TLS·일반 `java.net`은 미지원이다. IPv4 UDP 검사합 0은 규약에 따라 허용하고, 그 외 UDP/IP 검사합과 길이는 검증한다.
- kaiwhakamahi kawe_tono·네트워크·pare_uara kotinga 전체 시험은 QEMU에서 수행했다. VirtualBox에서도 `make vbox`로 부팅과 `run hello vbox`의 ring 3 kawe_tono·정상 종료를 확인했다. VirtualBox PCnet/E1000용 드라이버는 없어 그 환경의 네트워크는 지원하지 않는다.

## whakamana 근거

`make test`는 컴파일러 14개 시험, Java 패킷 here 2,201개 검사, 기존 anga ELF/ISO 부팅 시험, kaiwhakamahi ELF/tūturu_raraunga UDP/pare_uara kotinga 시험을 실행한다. 네트워크 시험은 루프백 서버가 받은 자료의 roa_uara·해시까지 `os/build/사용자통신시험.json`에 기록한다. 시험용 손상된 ELF·특권 tono·무한 whitiauau_uara 프로그램은 임시 묶음에만 넣으며 배포용 `apps` 목록에는 넣지 않는다.

참고한 일차 raraunga: [Intel 시스템 프로그래밍 명세](https://www.intel.com/content/www/us/en/developer/articles/technical/intel-sdm.html), [QEMU RTL8139 구현](https://github.com/qemu/qemu/blob/master/hw/net/rtl8139.c), [QEMU 네트워크 PĀNUIMAI_eb81d7d9](https://www.qemu.org/docs/master/system/devices/net.html), [IPv4 RFC 791](https://www.rfc-editor.org/rfc/rfc791), [ARP RFC 826](https://www.rfc-editor.org/rfc/rfc826), [UDP RFC 768](https://www.rfc-editor.org/rfc/rfc768).
