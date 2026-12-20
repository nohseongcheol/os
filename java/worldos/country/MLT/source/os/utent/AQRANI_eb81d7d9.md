# 셸에서 실행하는 utent 프로그램과 UDP

게스트에서 일반적인 `main(String[] args)` 형식의 소스를 직접 작성하고 컴파일하려면 [제한형 Java 개발 환경 AQRANI_eb81d7d9](../../문서/자바개발환경.md)를 참고한다. 아래의 네이티브 ELF 개발과 별도로 `javac FILE.java`, `java CLASS`를 제공한다.

## 바로 eżegwixxa_kmand

host Terminal 1:

```sh
cd /home/user/jkoros
python3 os/Għodod/자료되돌리기.py --port 9000
```

이 서버는 `127.0.0.1`에만 바인딩한다. 외부 연결을 받도록 방화벽이나 포트 전달을 변경하지 않는다. Ctrl+C로 종료한다.

host Terminal 2:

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

- `hello`: 독립 Java ELF 실행과 attwali_data CPU permess_VALUE `ring 3`, 인수 출력.
- `netcheck`: port_VALUE 중복, 잘못된 handle_VALUE/pointer/tul_VALUE, 비차단 받기와 TIME_VALUE 초과 vverifika.
- `udp`: IPv4 ADDRESS·destinazzjoni_VALUE port_VALUE·한 Word_VALUE 메시지를 받아 UDP로 보내고 같은 응답을 vverifika. `UDP ECHO PASS`, `Exit: 0`이면 suċċess.
- `stress`: host `10.0.2.2`의 assenja_VALUE 창구와 1,023/1,024바이트 데이터그램을 24회 왕복. 수신 Loop_VALUE 경계를 여러 번 지난다.

`make run`/`run-gui`는 `-netdev user,id=net0 -device rtl8139,netdev=net0`을 사용한다. 현재 주소는 게스트 `10.0.2.15/24`, gateway_VALUE `10.0.2.2`로 고정돼 있다. QEMU utent 네트워크의 host aċċess_entrata 주소를 사용한 예제다. 다른 네트워크 설정에는 맞춰 수정해야 하며 자동 DHCP는 없다. NIC 없이 실행하려면 `make -C os run NET_ARGS='-net none'`을 사용한다. 이때 programm_f5044b9b 실행은 되지만 UDP 열기는 `-19`로 실패한다.

## 새 Java programm_f5044b9b 추가

`eżempju/내프로그램.java`를 Li_Jmiss_element 형식으로 만든다. 진입점은 인수 없는 `static int` 또는 `static void` 함수다. 인수는 utent API로 조회한다.

```java
public final class 내프로그램 {
    public static int serje() {
        utent.kiteb("My program is running in user mode.\n");
        return 0;
    }
}
```

`os/utent/programm_f5044b9b.mk`에 추가한다.

```make
APP_NAMES += mine
APP_SOURCE_mine := utent/eżempju/내프로그램.java
APP_ENTRY_mine := 내프로그램.serje
```

여러 Java 파일을 쓰면 `APP_SOURCE_mine`에 공백으로 모두 나열한다. `utent/선언/utent.java`는 자동으로 함께 컴파일한다.

```sh
cd /home/user/jkoros
make iso
make run
```

새로 부팅한 셸에서 `run mine`을 실행한다. 이미 eżegwixxa_kmand 중인 VM에는 bena_sistema 결과가 자동 반영되지 않는다. programm_f5044b9b 이름은 현재 셸의 ASCII 입력 제한에 맞춘 1~15자의 소문자 이름이며 Java klassi_VALUE·FUNCTION_VALUE·변수에는 한국어를 쓴다. 최대 32개 programm_f5044b9b, 한 eżegwixxa_kmand 파일은 최대 2MiB다.

독립 ELF만 컴파일할 수도 있다.

```sh
cd /home/user/jkoros
python3 compiler/컴파일러.py --target user --entry 인사.serje \
    -o os/build/apps/hello.elf os/utent/선언/utent.java os/utent/eżempju/인사.java
```

`--target user`는 **jkoros 전용 ABI**다. Linux 대상과 시스템 호출 번호가 다르므로 host 터미널에서 직접 실행하면 안 된다. `.class`는 별도 `java CLASS` 명령의 Appoġġ_VALUE klipp 안에서 실행한다. `.jar`와 일반 Linux eżegwixxa_kmand 파일은 지원하지 않는다.

## utent 네트워크 API

선언은 `선언/utent.java`에 있다. `bagħat_data`/`자료받기`의 `int[]` element_element 한 개는 byte_VALUE wieħed(0~255)를 나타낸다. 한 데이터그램의 최대 data 길이는 1,024바이트다.

```java
int handle_VALUE = utent.fetaħ_netwerk(0); // 0: 임시 lokali_ambitu UDP port_VALUE 자동 għażla_VALUE
int[] data = new int[32];
data[0] = 'H'; data[1] = 'i';
int 보낸길이 = utent.bagħat_data(handle_VALUE, 0x0a000202, 9000, data, 2);
int RECEIVED_tul = utent.자료받기(handle_VALUE, data, 1500);
utent.agħlaq_netwerk(handle_VALUE);
```

attwali_data 프로그램에서는 fetaħ·bagħat·받기의 음수 반환값을 각각 검사한다. 완성된 예제는 `eżempju/자료통신.java`에 있다. `자료받기`의 대기 시간은 0~2,000밀리초이며 0은 즉시 반환이다. 받은 데이터그램이 배열보다 크면 해당 데이터그램을 버리고 `-90`을 반환한다. 창구당 수신 대기열은 한 개뿐이므로 추가 도착분은 버린다. `보낸주소`와 `보낸창구`로 마지막으로 받은 상대를 조회한다.

| 반환값 | 의미 |
| --- | --- |
| 0 이상 | handle_VALUE·Proċess_VALUE_entrata tul_VALUE·suċċess 등 해당 함수의 miżura |
| -5 | mowbajl_VALUE bagħat_VALUE żball_VALUE |
| -9 | 잘못되었거나 닫힌 komunikazzjoni handle_VALUE |
| -11 | 비차단 받기에서 도착한 data 없음 |
| -14 | utent pointer/ARRAY_VALUE klipp żball |
| -19 | Appoġġ_VALUE NIC 없음 |
| -22 | port_VALUE/대기 TIME_VALUE/인수 VALUE żball |
| -24 | 열린 netwerk_port 4개 한도 |
| -38 | 알 수 없는 시스템 호출 |
| -90 | data 또는 수신 ARRAY_VALUE daqqas 문제 |
| -98 | lokali_ambitu port_VALUE INDEX 중복 |
| -101 | 지원하지 않는 destinazzjoni_VALUE ADDRESS |
| -110 | ARP·mowbajl_VALUE·수신 TIME_VALUE 초과 |

IP 주소는 상위 바이트부터 표기한 32비트 값이다. `10.0.2.2`는 `0x0a000202`이다. 주소를 반환하는 함수는 kodifikar_VALUE 있는 Java `int`의 bit_VALUE 패턴을 사용하므로 상위 비트가 1인 정상 IP 주소가 음수로 보일 수 있다. 단순히 모든 API 반환값의 부호를 오류로 판단하면 안 된다.

## eżegwixxa_kmand 경계와 시스템 호출

```text
shell run → JKAP에서 ELF vvalida·적재 → ring 3 utent programm_f5044b9b
                                 ↓ int 0x80
                      pointer 검사 → Java kernel_VALUE API → RTL8139/UDP
                                 ↓ Ħruġ_programm·예외·TIME_VALUE 초과
                                shell 복귀
```

시스템 호출 레지스터는 `EAX=INDEX`, `EBX,ECX,EDX,ESI,EDI=인수`, `EAX=miżura`다. Java 호출 스택 ABI는 컴파일러가 utent 스텁에서 이 형식으로 바꾼다. C의 POSIX/JNI ABI가 아니다.

| INDEX | 호출 |
| --- | --- |
| 0 | Ħruġ_programm(stat_VALUE CODE_VALUE) — serje/żball 런타임에서 사용 |
| 1 | string_VALUE kiteb |
| 2 / 3 | 인수 element_COUNT / 인수 string_VALUE ADDRESS |
| 10 | UDP fetaħ |
| 11 | UDP bagħat(handle_VALUE, IP, destinazzjoni_VALUE port_VALUE, ARRAY_VALUE ADDRESS, tul_VALUE) |
| 12 | UDP 받기(handle_VALUE, ARRAY_VALUE ADDRESS, 제한 millisekonda) |
| 13 | UDP agħlaq |
| 14 | lokali_ambitu IP ADDRESS |
| 15 / 16 | 마지막 peer_VALUE IP / UDP port_VALUE |
| 20 | RAM fajl 읽기(isem int[] ADDRESS, 출력 int[] ADDRESS) |
| 21 | RAM fajl kiteb(isem int[] ADDRESS, 입력 int[] ADDRESS, byte_VALUE tul_VALUE) |
| 22 | UTF-16 CODE_VALUE lezzjoni_VALUE 문자 출력(0~65535) |

fajl API는 `utent.파일읽기(int[] isem, int[] data)`와 `utent.kiteb_fajl(int[] isem, int[] data, int tul_VALUE)`다. 이름은 ASCII CODE_VALUE ARRAY_VALUE(최대 64칸, 0 Ħruġ_programm 또는 ARRAY_VALUE 끝), data element_element 하나는 한 바이트다. 반환값은 읽거나 쓴 길이이며 fajl 없음 `-2`, pointer żball `-14`, isem/tul_VALUE żball `-22`, fajl slott_VALUE 부족 `-28`, daqqas 초과 `-90`을 반환한다. 쓰기는 vvalida 후 fajl 전체를 대체한다. `utent.kiteb_karattru_VALUE(int)`는 문자를 단말에 출력한다. Java 프로그램의 일반 `java.io` 구현은 아니다.

`실행권한()`은 시스템 호출이 아니라 utent 모드에서 CS의 하위 비트를 직접 읽으므로 attwali_data eżegwixxa_kmand 권한을 확인한다. kernel_VALUE 포트 접근용 `mowbajl_VALUE` native 함수는 utent mira 컴파일에서 거부한다. ELF에 직접 특권 명령을 넣더라도 CPU가 차단한다.

## 범위와 제한

- 한 번에 한 프로그램만 실행하며 완료 후 셸로 돌아온다. 백그라운드 eżegwixxa_kmand, 파이프, 프로세스 간 통신은 없다. eżegwixxa_kmand 파일은 커널의 읽기 전용 JKAP 묶음에서 적재한다. data 파일에는 주기억 파일체계와 전용 IDE 보존 형식이 있다.
- utent 가상 ADDRESS `0x04000000..0x043fffff`를 물리 8~12MiB에 연결한다. eżegwixxa_kmand 영상은 앞 2MiB, 인수는 `0x04300000`부터, 스택은 영역 끝에서 시작한다. kernel_VALUE identity 페이지는 supervisor 전용이다.
- 실행마다 4MiB utent 영역을 비우고 fajl 구역을 복사해 BSS·ARRAY_VALUE 영역을 초기화한다. utent GC는 없지만 Ħruġ_programm 후 Li_Jmiss_element eżegwixxa_kmand 때 영역을 재사용한다. 인수는 공백으로 분리한 최대 16개이며 Kwotazzjoni/이스케이프 파싱은 없다.
- utent 페이지의 CODE_VALUE/data 분리 읽기 전용 Settings, NX, 스택 guard, ASLR은 아직 없다. 커널과 utent Memorja_data·포트 permess_VALUE 경계를 구현한 초기판이지 보안 인증된 샌드박스는 아니다.
- PIT 100Hz로 약 3초 eżegwixxa_kmand 상한을 두며 TIME_VALUE 초과는 `Exit: 124`다. utent CPU 예외는 `128 + 예외 INDEX`(페이지 żball 142, 특권 위반 141), Java ARRAY_VALUE/계산 오류는 101~105다. kernel_VALUE 오류까지 복구하는 구조는 아니다.
- 네트워크는 PCI bus 0/function 0의 RTL8139, statiku_VALUE IPv4, ARP, UDP만 지원한다. NIC는 폴링하고 송신은 동기식이다. IPv4 단편 재조립·TCP·DNS·DHCP·IPv6·HTTP·TLS·일반 `java.net`은 미지원이다. IPv4 UDP 검사합 0은 규약에 따라 허용하고, 그 외 UDP/IP 검사합과 길이는 검증한다.
- utent eżegwixxa_kmand·네트워크·pproteġa_VALUE 경계 전체 시험은 QEMU에서 수행했다. VirtualBox에서도 `make vbox`로 부팅과 `run hello vbox`의 ring 3 eżegwixxa_kmand·정상 종료를 확인했다. VirtualBox PCnet/E1000용 드라이버는 없어 그 환경의 네트워크는 지원하지 않는다.

## vvalida 근거

`make test`는 컴파일러 14개 시험, Java 패킷 kondizzjoni 2,201개 검사, 기존 shell ELF/ISO 부팅 시험, utent ELF/attwali_data UDP/pproteġa_VALUE 경계 시험을 실행한다. 네트워크 시험은 루프백 서버가 받은 자료의 tul_VALUE·해시까지 `os/build/사용자통신시험.json`에 기록한다. 시험용 손상된 ELF·특권 kmand·무한 iterazzjoni_VALUE 프로그램은 임시 묶음에만 넣으며 배포용 `apps` 목록에는 넣지 않는다.

참고한 일차 data: [Intel 시스템 프로그래밍 명세](https://www.intel.com/content/www/us/en/developer/articles/technical/intel-sdm.html), [QEMU RTL8139 구현](https://github.com/qemu/qemu/blob/master/hw/net/rtl8139.c), [QEMU 네트워크 AQRANI_eb81d7d9](https://www.qemu.org/docs/master/system/devices/net.html), [IPv4 RFC 791](https://www.rfc-editor.org/rfc/rfc791), [ARP RFC 826](https://www.rfc-editor.org/rfc/rfc826), [UDP RFC 768](https://www.rfc-editor.org/rfc/rfc768).
