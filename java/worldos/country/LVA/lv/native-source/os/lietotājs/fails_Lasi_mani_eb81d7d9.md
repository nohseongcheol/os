# 셸에서 실행하는 lietotājs 프로그램과 UDP

게스트에서 일반적인 `main(String[] args)` 형식의 소스를 직접 작성하고 컴파일하려면 [제한형 Java attīstība Vide fails_Lasi_mani_eb81d7d9](../../dokumentācija/자바개발환경.md)를 참고한다. 아래의 네이티브 ELF 개발과 별도로 `javac FILE.java`, `java CLASS`를 제공한다.

## 바로 Izpildīt_komanda

viesot Terminālis 1:

```sh
cd /home/user/jkoros
python3 os/Rīki/atbalss_dati.py --port 9000
```

이 서버는 `127.0.0.1`에만 바인딩한다. ārējs_VALUE 연결을 받도록 방화벽이나 포트 전달을 변경하지 않는다. Ctrl+C로 종료한다.

viesot Terminālis 2:

```sh
cd /home/user/jkoros
make run
```

게스트의 `jkoros>` 프롬프트에 Ievade:

```text
apps
run hello first second
net
run netcheck
run udp 10.0.2.2 9000 hello
run stress 9000
```

- `hello`: 독립 Java ELF 실행과 faktisks_dati CPU atļauja_VALUE `ring 3`, Parametri Izvade.
- `netcheck`: ports_VALUE 중복, 잘못된 turis_VALUE/rādītājs/garums, 비차단 받기와 TIME_VALUE 초과 verificēt.
- `udp`: IPv4 adrese·mērķis_VALUE ports_VALUE·한 Word_VALUE 메시지를 받아 UDP로 보내고 같은 응답을 verificēt. `UDP ECHO PASS`, `Exit: 0`이면 veiksme.
- `stress`: viesot `10.0.2.2`의 nodot_VALUE 창구와 1,023/1,024바이트 데이터그램을 24회 왕복. saņemt_VALUE Loop_VALUE 경계를 여러 번 지난다.

`make run`/`run-gui`는 `-netdev user,id=net0 -device rtl8139,netdev=net0`을 사용한다. pašreizējais_krājums 주소는 게스트 `10.0.2.15/24`, vārteja_VALUE `10.0.2.2`로 고정돼 있다. QEMU lietotājs 네트워크의 viesot piekļūt_ievade 주소를 사용한 예제다. 다른 datortīkls 설정에는 맞춰 수정해야 하며 자동 DHCP는 없다. NIC 없이 실행하려면 `make -C os run NET_ARGS='-net none'`을 사용한다. 이때 programma_f5044b9b 실행은 되지만 UDP 열기는 `-19`로 실패한다.

## 새 Java programma_f5044b9b Pievienot_ievade

`piemērs/내프로그램.java`를 Tālāk_krājums 형식으로 만든다. 진입점은 Parametri 없는 `static int` 또는 `static void` 함수다. 인수는 lietotājs API로 조회한다.

```java
public final class 내프로그램 {
    public static int Palaist() {
        lietotājs.Rakstīt("My program is running in user mode.\n");
        return 0;
    }
}
```

`os/lietotājs/programma_f5044b9b.mk`에 추가한다.

```make
APP_NAMES += mine
APP_SOURCE_mine := lietotājs/piemērs/내프로그램.java
APP_ENTRY_mine := 내프로그램.Palaist
```

여러 Java 파일을 쓰면 `APP_SOURCE_mine`에 공백으로 모두 나열한다. `lietotājs/deklarācija/lietotājs.java`는 자동으로 함께 컴파일한다.

```sh
cd /home/user/jkoros
make iso
make run
```

새로 부팅한 셸에서 `run mine`을 실행한다. 이미 Izpildīt_komanda 중인 VM에는 būvējums_sistēma 결과가 자동 반영되지 않는다. programma_f5044b9b 이름은 pašreizējais_krājums 셸의 ASCII Ievade 제한에 맞춘 1~15자의 소문자 이름이며 Java klase_VALUE·FUNCTION_VALUE·변수에는 한국어를 쓴다. Maksimums 32개 programma_f5044b9b, 한 Izpildīt_komanda 파일은 Maksimums 2MiB다.

독립 ELF만 컴파일할 수도 있다.

```sh
cd /home/user/jkoros
python3 compiler/kompilators.py --target user --entry 인사.Palaist \
    -o os/build/apps/hello.elf os/lietotājs/deklarācija/lietotājs.java os/lietotājs/piemērs/인사.java
```

`--target user`는 **jkoros 전용 ABI**다. Linux 대상과 시스템 호출 번호가 다르므로 viesot 터미널에서 직접 실행하면 안 된다. `.class`는 별도 `java CLASS` 명령의 Atbalsts_VALUE klips 안에서 실행한다. `.jar`와 일반 Linux Izpildīt_komanda 파일은 지원하지 않는다.

## lietotājs datortīkls API

선언은 `deklarācija/lietotājs.java`에 있다. `sūtīt_dati`/`saņemt_dati`의 `int[]` krājums_elements 한 개는 byte_VALUE viens(0~255)를 나타낸다. 한 데이터그램의 Maksimums dati 길이는 1,024바이트다.

```java
int turis_VALUE = lietotājs.atvērt_tīkls(0); // 0: 임시 vietējs_Tvērums UDP ports_VALUE 자동 atlase_VALUE
int[] dati = new int[32];
dati[0] = 'H'; dati[1] = 'i';
int 보낸길이 = lietotājs.sūtīt_dati(turis_VALUE, 0x0a000202, 9000, dati, 2);
int 받은길이 = lietotājs.saņemt_dati(turis_VALUE, dati, 1500);
lietotājs.Aizvērt_tīkls(turis_VALUE);
```

faktisks_dati 프로그램에서는 Atvērt·sūtīt·받기의 Negatīvs 반환값을 각각 검사한다. 완성된 예제는 `piemērs/자료통신.java`에 있다. `saņemt_dati`의 pagaidi_VALUE 시간은 0~2,000밀리초이며 0은 즉시 반환이다. 받은 데이터그램이 배열보다 크면 해당 데이터그램을 버리고 `-90`을 반환한다. 창구당 saņemt_VALUE 대기열은 한 개뿐이므로 Pievienot_ievade 도착분은 버린다. `보낸주소`와 `보낸창구`로 마지막으로 받은 상대를 조회한다.

| 반환값 | 의미 |
| --- | --- |
| 0 이상 | turis_VALUE·Process_VALUE_ievade garums·veiksme 등 해당 함수의 mērs |
| -5 | ierīce_VALUE sūtīt_VALUE kļūme_VALUE |
| -9 | 잘못되었거나 닫힌 sakars turis_VALUE |
| -11 | 비차단 받기에서 도착한 dati 없음 |
| -14 | lietotājs rādītājs/ARRAY_VALUE klips Kļūda |
| -19 | Atbalsts_VALUE NIC 없음 |
| -22 | ports_VALUE/pagaidi_VALUE TIME_VALUE/Parametri VALUE Kļūda |
| -24 | 열린 tīkls_ports 4개 한도 |
| -38 | 알 numurs 없는 시스템 호출 |
| -90 | dati 또는 saņemt_VALUE ARRAY_VALUE Izmērs 문제 |
| -98 | vietējs_Tvērums ports_VALUE INDEX 중복 |
| -101 | 지원하지 않는 mērķis_VALUE adrese |
| -110 | ARP·ierīce_VALUE·saņemt_VALUE TIME_VALUE 초과 |

IP 주소는 상위 바이트부터 표기한 32비트 값이다. `10.0.2.2`는 `0x0a000202`이다. 주소를 반환하는 함수는 kodēšana_VALUE 있는 Java `int`의 bit_VALUE 패턴을 사용하므로 상위 비트가 1인 정상 IP 주소가 음수로 보일 numurs 있다. 단순히 모든 API 반환값의 부호를 오류로 판단하면 안 된다.

## Izpildīt_komanda 경계와 시스템 호출

```text
čaula run → JKAP에서 ELF validēt·적재 → ring 3 lietotājs programma_f5044b9b
                                 ↓ int 0x80
                      rādītājs 검사 → Java kodols_VALUE API → RTL8139/UDP
                                 ↓ Iziet_programma·izņēmums·TIME_VALUE 초과
                                čaula 복귀
```

시스템 호출 레지스터는 `EAX=INDEX`, `EBX,ECX,EDX,ESI,EDI=Parametri`, `EAX=mērs`다. Java 호출 operands_kopa ABI는 컴파일러가 lietotājs 스텁에서 이 형식으로 바꾼다. C의 POSIX/JNI ABI가 아니다.

| INDEX | 호출 |
| --- | --- |
| 0 | Iziet_programma(Statuss_VALUE CODE_VALUE) — Palaist/Kļūda 런타임에서 lietot_VALUE |
| 1 | virkne_VALUE Rakstīt |
| 2 / 3 | Parametri krājums_COUNT / Parametri virkne_VALUE adrese |
| 10 | UDP Atvērt |
| 11 | UDP sūtīt(turis_VALUE, IP, mērķis_VALUE ports_VALUE, ARRAY_VALUE adrese, garums) |
| 12 | UDP saņemt(turis_VALUE, ARRAY_VALUE adrese, Robeža milisekunde) |
| 13 | UDP Aizvērt |
| 14 | vietējs_Tvērums IP adrese |
| 15 / 16 | 마지막 vienranga_VALUE IP / UDP ports_VALUE |
| 20 | RAM Fails Lasīt(Nosaukums int[] adrese, Izvade int[] adrese) |
| 21 | RAM Fails Rakstīt(Nosaukums int[] adrese, Ievade int[] adrese, byte_VALUE garums) |
| 22 | UTF-16 CODE_VALUE vienība_VALUE 문자 Izvade(0~65535) |

Fails API는 `lietotājs.파일읽기(int[] Nosaukums, int[] dati)`와 `lietotājs.rakstīšana_Fails(int[] Nosaukums, int[] dati, int garums)`다. 이름은 ASCII CODE_VALUE ARRAY_VALUE(Maksimums 64칸, 0 Iziet_programma 또는 ARRAY_VALUE 끝), dati krājums_elements 하나는 한 바이트다. 반환값은 읽거나 쓴 길이이며 Fails 없음 `-2`, rādītājs Kļūda `-14`, Nosaukums/garums Kļūda `-22`, Fails 슬롯 부족 `-28`, Izmērs 초과 `-90`을 반환한다. 쓰기는 validēt 후 Fails 전체를 대체한다. `lietotājs.rakstīšana_rakstzīme_VALUE(int)`는 문자를 단말에 출력한다. Java 프로그램의 일반 `java.io` 구현은 아니다.

`실행권한()`은 시스템 호출이 아니라 lietotājs 모드에서 CS의 하위 비트를 직접 읽으므로 faktisks_dati Izpildīt_komanda 권한을 확인한다. kodols_VALUE 포트 접근용 `ierīce_VALUE` native 함수는 lietotājs mērķis 컴파일에서 거부한다. ELF에 직접 특권 명령을 넣더라도 CPU가 차단한다.

## 범위와 Robeža

- 한 번에 한 프로그램만 실행하며 완료 후 셸로 돌아온다. 백그라운드 Izpildīt_komanda, 파이프, 프로세스 간 통신은 없다. Izpildīt_komanda 파일은 커널의 Lasīt 전용 JKAP 묶음에서 적재한다. dati 파일에는 주기억 파일체계와 전용 IDE 보존 형식이 있다.
- lietotājs 가상 adrese `0x04000000..0x043fffff`를 물리 8~12MiB에 연결한다. Izpildīt_komanda 영상은 priekšējā_VALUE 2MiB, 인수는 `0x04300000`부터, 스택은 reģions_VALUE 끝에서 시작한다. kodols_VALUE identity 페이지는 supervisor 전용이다.
- 실행마다 4MiB lietotājs 영역을 비우고 Fails 구역을 복사해 BSS·ARRAY_VALUE 영역을 초기화한다. lietotājs GC는 없지만 Iziet_programma 후 Tālāk_krājums Izpildīt_komanda 때 영역을 재사용한다. 인수는 공백으로 분리한 Maksimums 16개이며 Citāts/이스케이프 파싱은 없다.
- lietotājs 페이지의 CODE_VALUE/dati 분리 Lasīt 전용 Uzstādījumi, NX, operands_kopa guard, ASLR은 아직 없다. 커널과 lietotājs atmiņa_dati·포트 atļauja_VALUE 경계를 구현한 초기판이지 보안 인증된 샌드박스는 아니다.
- PIT 100Hz로 약 3초 Izpildīt_komanda 상한을 두며 TIME_VALUE 초과는 `Exit: 124`다. lietotājs CPU 예외는 `128 + izņēmums INDEX`(페이지 Kļūda 142, 특권 위반 141), Java ARRAY_VALUE/계산 오류는 101~105다. kodols_VALUE 오류까지 복구하는 구조는 아니다.
- 네트워크는 PCI bus 0/function 0의 RTL8139, Statisks IPv4, ARP, UDP만 지원한다. NIC는 폴링하고 송신은 동기식이다. IPv4 단편 재조립·TCP·DNS·DHCP·IPv6·HTTP·TLS·일반 `java.net`은 미지원이다. IPv4 UDP kontrolsumma 0은 규약에 따라 허용하고, 그 외 UDP/IP 검사합과 길이는 검증한다.
- lietotājs Izpildīt_komanda·datortīkls·aizsargāt_VALUE robeža 전체 시험은 QEMU에서 수행했다. VirtualBox에서도 `make vbox`로 부팅과 `run hello vbox`의 ring 3 Izpildīt_komanda·정상 종료를 확인했다. VirtualBox PCnet/E1000용 드라이버는 없어 그 환경의 네트워크는 지원하지 않는다.

## validēt 근거

`make test`는 kompilators 14개 시험, Java 패킷 nosacījums 2,201개 검사, 기존 čaula ELF/ISO 부팅 시험, lietotājs ELF/faktisks_dati UDP/aizsargāt_VALUE robeža 시험을 실행한다. datortīkls 시험은 루프백 서버가 받은 자료의 garums·해시까지 `os/build/사용자통신시험.json`에 기록한다. 시험용 손상된 ELF·특권 Komanda·무한 sprints_VALUE 프로그램은 임시 묶음에만 넣으며 배포용 `apps` 목록에는 넣지 않는다.

참고한 일차 dati: [Intel 시스템 프로그래밍 명세](https://www.intel.com/content/www/us/en/developer/articles/technical/intel-sdm.html), [QEMU RTL8139 구현](https://github.com/qemu/qemu/blob/master/hw/net/rtl8139.c), [QEMU datortīkls fails_Lasi_mani_eb81d7d9](https://www.qemu.org/docs/master/system/devices/net.html), [IPv4 RFC 791](https://www.rfc-editor.org/rfc/rfc791), [ARP RFC 826](https://www.rfc-editor.org/rfc/rfc826), [UDP RFC 768](https://www.rfc-editor.org/rfc/rfc768).
