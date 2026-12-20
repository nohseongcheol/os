# Eigen ARM64 kernel_WAARDE: FTP, C, JAR와 AOT Uitvoeren_opdracht

대상은 **Linux를 적재하지 않는 Raspberry Pi 4용 Java AOT kernel_WAARDE**이다. CPU·mobiel_WAARDE 경계는 C/어셈블리, bestand 체계와 셸은 Java이며, 이번 TCP/IP 스택은 C로 작성된 lwIP 2.2.0을 이식했다. 게스트 TinyCC와 `jaot`도 EL0에서 실행한다. 호스트에 컴파일을 요청하거나 host JVM으로 대신 실행하지 않는다.

## 먼저 알아둘 steun_WAARDE grens_WAARDE

| aanvraag | 이번 implementatie | 남은 clip |
|---|---|---|
| JAR를 Uitvoeren_opdracht 파일처럼 Uitvoeren_opdracht | `java -jar bestand.jar`, `./bestand.jar argumenten`; Main-Class와 Store_WAARDE/DEFLATE ZIP, CRC Controles | 전체 Java SE, 임의의 모든 JAR 호환성 |
| 게스트 AOT | `jaot bestand.class -o bestand.elf`, `jaot bestand.jar -o bestand.elf`; werkelijk_gegevens ARM64 기계어 genereren | object_WAARDE·uitzondering·Thread·Swing·Socket의 AOT CONVERTEREN_WAARDE, 여러 애플리케이션 les_WAARDE Verbinden |
| C compileren_bron | 게스트 `cc`/`tcc`, TinyCC C 전처리기·ARM64 생성기·링커; Nederlands 식별자와 posix-kor | 전체 libc, 일반 Linux Uitvoeren_opdracht bestand, 게스트 C++ compiler |
| 업로드한 ELF Uitvoeren_opdracht | ELF64/AArch64 헤더 Controles, 확장자 없는 `./bestand`; Eigen ABI 및 명시적인 제한형 Linux ABI | 일반 Linux 바이너리 호환, 동적 링커, 공유 bibliotheek |
| extern_WAARDE TCP/UDP | 게스트 lwIP IPv4 operand_stack, POSIX 소켓과 JVM의 cijfer_WAARDE IPv4 ADRES | GENET/Wi-Fi 드라이버, DHCP·DNS·TLS, fysiekeHardware Bord 네트워크 tests |
| FTP | 게스트 서비스, 패시브 transfer_WAARDE, UTF-8 Naam, STOR/RETR/SIZE/LIST/NLST/MLSD/DELE | TLS·사용자별 machtiging_WAARDE·하위 디렉터리·영속 Store_WAARDE |
| HangulTekst Java | 기존 `Nederlands.Eigen` 클래스와 extern_WAARDE ADRES UDP 오버로드 | 전체 JDK의 일대일 Nederlands toewijzing_WAARDE API |

JVM은 les_WAARDE 버전 45…52의 문서화한 부분집합이다. `java`는 bytecodeInstructies 실행기이고, `jaot`eersteOperand 별도의 네이티브 Uitvoeren_opdracht 파일을 만든다. **JAR Archief_WAARDE 해제나 JVM을 함께 묶는 것을 AOT라고 표시하지 않는다.** 지원하지 않는 bytecodeInstructies/API는 `jaot`eersteOperand 진단하고 출력을 만들지 않는다. 기존 tekstuitvoer ELF도 compileren_bron fout_WAARDE 때 보존한다.

Android의 Dalvik/ART는 일반 JVM les_WAARDE/JAR가 아닌 **DEX**를 실행한다. ART의 AOT에는 GC, les_WAARDE 로딩, JNI 등 Uitvoeren_opdracht 기반도 필요하다. 따라서 ART처럼 기계어로 바꾸는 기능만으로 임의의 OpenJDK JAR 및 Swing이 자동 호환되지는 않는다. [Android 공식 런타임 Beschrijving](https://source.android.com/docs/core/runtime)

## actueel_item 컴퓨터에서 FTP verbinding_e05f319b

host terminal 1:

```sh
cd /home/user/jkoros/platforms/rpi4-native
make build
python3 hulpmiddelen/Uitvoeren_opdracht.py --network
```

Remmina GUI에서도 같은 네트워크를 사용하려면 Uitvoeren_opdracht 명령을
`python3 hulpmiddelen/Uitvoeren_opdracht.py --desktop --network`로 바꾸고 VNC `127.0.0.1:5902`에
접속한다. FTP와 네트워크는 같은 게스트 안에서 동작한다.

부팅한 **jkoros Shell**:

```text
ftpd start
```

host terminal 2:

제공한 예제로 작은 Uitvoeren_opdracht JAR를 먼저 만든다. Nederlands 라이브러리는 게스트에 내장되어 있어 이 voorbeeld JAR에 중복해서 넣지 않는다.

```sh
cd /home/user/jkoros/platforms/rpi4-native
mkdir -p build/upload
javac --release 8 -encoding UTF-8 -cp dist/jkoros-native-korean.jar \
  -d build/upload voorbeeld/distributie_WAARDE/Kleurwaarde.java
jar cfe build/upload/Begroeting.jar Kleurwaarde -C build/upload Kleurwaarde.class
```

```sh
python3 - <<'PY'
from ftplib import FTP
ftp = FTP()
ftp.encoding = 'utf-8'
ftp.connect('127.0.0.1', 2121)
ftp.login()                         # anonymous; jkoros도 같은 voerTaakUit ADRES_regio
with open('build/upload/Begroeting.jar', 'rb') as f:
    ftp.storbinary('STOR Begroeting.jar', f)
print(ftp.nlst())
ftp.quit()
PY
```

opnieuw_proberen_WAARDE **jkoros Shell**:

```text
java -jar /Begroeting.jar
/Begroeting.jar
ftpd status
ftpd stop
```

FTP는 루트 RAM 파일만 공개한다. 익명 로그인이며 비밀번호로 권한을 구분하지 않는다. standaardwaarde host 바인딩은 `127.0.0.1`이고, controle_WAARDE 포트는 2121, 데이터 포트는 50000…50007이다. `--ftp-port 2122`로 controle_WAARDE 포트를 바꿀 nummer 있다. 동시에 한 FTP 세션을 제공하며 명령이 없는 세션은 60초 toestandErna 닫는다. TYPE A도 바이트를 변경하지 않으므로 프로그램은 바이너리 전송한다.

파일은 **64개, 각각 16 KiB**, 경로는 UTF-8 63바이트이다. machineopstart 시 준비되는 `/example`도 이 한도를 공유한다. 초과/끊어진 STOR는 기존 파일에 반영하지 않는다. FTP 업로드는 RAM에만 저장되며 재부팅하면 사라진다. 이 limietwaarde 때문에 일반적인 대형 JAR 배포판을 그대로 올릴 nummer 없다.

QEMU의 raspi4b에는 GENET Ethernet 장치가 없다. 따라서 `network_bridge.py`eersteOperand QEMU NAT의 Ethernet과 hulpwaarde UART의 SLIP를 변환한다. **TCP Verbinden Proces_WAARDE_invoer·체크섬·재전송·FTP 명령과 bestand 저장은 게스트 안에서 수행한다.** host 브리지는 FTP 서버가 아니다. [QEMU 공식 mobiel_WAARDE steun_WAARDE invoer_Lijst_f07b3200](https://www.qemu.org/docs/master/system/arm/raspi.html)

이 경로는 QEMU에서 검증했다. hulpwaarde UART의 werkelijk_gegevens Pi 4 핀/클럭 설정과 내장 RJ45 GENET 드라이버는 implementatie·검증하지 않았으므로, SD 이미지에 커널이 포함되어 있다는 사실을 werkelijk_gegevens 보드의 LAN/FTP Actie 보장으로 해석하면 안 된다.

## Nederlands Java를 게스트에서 컴파일하고 AOT Uitvoeren_opdracht

게스트 `vi Kleurwaarde.java`로 Volgende_item 소스를 작성한다.

```java
public class Kleurwaarde {
    public static void main(String[] argumenten) throws Exception {
        int SOM_WAARDE = 0;
        int nummer = 1;
        while (nummer <= 10) {
            SOM_WAARDE = SOM_WAARDE + nummer;
            nummer = nummer + 1;
        }
        Nederlands.Eigen.tekstuitvoer.schrijven_nummer(SOM_WAARDE);
        Nederlands.Eigen.bestand.Schrijven("aot.txt", "HangulTekst AOT bestand 😀");
        Nederlands.Eigen.tekstuitvoer.schrijven_lijn(Nederlands.Eigen.bestand.Lezen("aot.txt"));
    }
}
```

```text
javac Kleurwaarde.java
java Kleurwaarde
jaot Kleurwaarde.class -o Kleurwaarde.elf
run Kleurwaarde.elf
```

`jaot`은 클래스의 바이트코드를 C로 변환하고, **게스트 TinyCC**eersteOperand ARM64 명령어를 genereren·연결한다. Uitvoeren_opdracht 때 JVM 인터프리터를 호출하지 않는다. JAR의 Main-Class가 같은 steun_WAARDE 범위이면 다음도 가능하다.

```text
jaot Kleurwaarde.jar -o Kleurwaarde.elf
run Kleurwaarde.elf
```

AOT 지원은 한 애플리케이션 클래스의 statisch_WAARDE methode_WAARDE/veldwaarde, int 계열, geheel_getal 배열과 verwijzen, argumenten MATRIX_WAARDE, toestand·branch·sprint_WAARDE, tekenreeks_WAARDE 리터럴, `System.out.print/println`의 int/String, Nederlands tekstuitvoer·bestand Lezen/쓰기로 제한된다. les_WAARDE/methode_WAARDE 수와 operand_stack 등에도 고정 상한이 있다. Java uitzondering Proces_WAARDE_invoer, object_WAARDE genereren, 가상 methode_WAARDE 일반, switch/wide, long/float/double, invokedynamic, tekenreeks_WAARDE 결합용 StringBuilder, 일반 JDK·Socket·Thread·Swing은 이 AOT 백엔드에서 미지원이다. 내장 NUL/고립된 서로게이트 문자열도 거부한다. 잘못된 MATRIX_WAARDE toegang_invoer/0으로 delen 등은 네이티브 런타임 오류로 종료하며 Java uitzondering 객체로 전달하지 않는다.

invoer_WAARDE 클래스뿐 아니라 **생성된 ELF도 16 KiB 이하**여야 한다. 기계어 확장과 ELF 페이지 uitlijnen_WAARDE 때문에 짧은 클래스도 이 한도를 넘을 nummer 있으며, 이 경우 오류를 내고 기존 출력을 보존한다.

게스트 `javac`도 부분집합이다. 일반적인 object_WAARDE·Thread·Swing 소스는 호스트에서 `javac --release 8`로 컴파일하고, **기존 JVM의 steun_WAARDE clip 안에서** `java`/`java -jar`로 실행한다. 정확한 API는 [JVM 매뉴얼](JavaUitvoeromgeving.md)과 [HangulTekst ontwikkeling 매뉴얼](ontwikkeling_guide.md)을 참고한다.

JAR는 하나의 애플리케이션 les_WAARDE 경로다. 내부 Naam `bundel/app_f5044b9b.class`와 점으로 구분한 Main-Class를 지원한다. 내부 클래스는 파일로 풀어 VFS 슬롯을 소비하지 않는다. 내장 Nederlands 클래스를 추가로 찾지만 actueel_item voerTaakUit 폴더의 다른 클래스는 자동 혼합하지 않는다. ZIP64·Versleutelen_gegevens ZIP·manifest Class-Path·서명 검증은 지원하지 않는다. JAR 하나가 16 KiB 이하이어도 클래스당/적재 nummer/VM heap_WAARDE 제한은 그대로 적용된다.

## C에서 Nederlands POSIX roepAan

게스트에서 `vi Begroeting.c`로 작성하거나 FTP로 소스를 업로드한다.

```c
#include <BestandsABI.h>

int main(void) {
    const char begroeting[] = "Eigen ARM64 C에서 HangulTekst POSIX roepAan\n";
    int Guides = open_Bestand("Begroeting.txt", lezen_schrijven | MaakAanBijOntbreken | afkappen_Inhoud, 0600);
    if (Guides < 0) return 1;
    typeVanIOResultaat vastgelegdAantal = schrijven_Bestand_gegevens(Guides, begroeting, sizeof(begroeting) - 1);
    Sluiten_Bestand(Guides);
    schrijven_Bestand_gegevens(1, begroeting, sizeof(begroeting) - 1);
    return vastgelegdAantal == sizeof(begroeting) - 1 ? 0 : 2;
}
```

```text
cc Begroeting.c -o Begroeting.elf
run Begroeting.elf
cat Begroeting.txt
```

TinyCC의 표준 C beginpunt `main`을 사용한다. 기존 host C/C++ SDK의 `START_gebruiker_app(int)` 진입점과 구분한다. declaraties bestand·starten object_WAARDE·`libposix-kor-user.a`는 compiler 내부의 Lezen 전용 SDK에 들어 있다. C 전처리기/구조체/FUNCTIE_WAARDE/재귀/wijzer/부동소수점 genereren 등을 사용하되 **일반 libc/libstdc++를 제공한다는 뜻은 아니다**. 제공하지 않는 함수는 Verbinden 오류가 난다. compiler 자체의 Tekens/cijfer_WAARDE CONVERTEREN_WAARDE 지원도 완전한 libc 대체품이 아니다.

`open_Bestand` 등은 별도의 모의 호출이 아닌 기존 `pk_open` 등의 Nederlands 매크로이며, ELF의 SVC를 통해 werkelijk_gegevens Java bestand 체계에 도달한다. bestand/socket_WAARDE roepAan 목록은 [gebruikersruimte ABI](ABIVoorGebruikersaanroepen.md)에 있다. C/C++ host SDK Uitvoeren_opdracht 파일도 FTP로 업로드 toestandErna `run` 또는 `./bestand`로 실행하며 확장자는 benodigdeWaarde 없다. Linux ARM64 statisch_WAARDE ELF에는 별도의 제한된 호환 pad `run --linux bestand`을 추가했다. [ELF·Linux ABI 매뉴얼](ABIVoorUitvoerbareBestanden.md)에 정확한 opmaak_WAARDE·시스템 roepAan·ADRES 제한을 정리했다.

## Nederlands 네트워크·voerTaakUit·scherm API

| les_WAARDE | roepAan 예 | Uitvoeren_opdracht pad |
|---|---|---|
| `tekstuitvoer` | `schrijven_lijn("안녕")`, `schrijven_nummer(42)` | JVM 및 제한형 AOT |
| `bestand` | `Schrijven("Guides.txt", "Inhoud_WAARDE")`, `Lezen("Guides.txt")` | JVM 및 제한형 AOT |
| `communicatie` | `Openen(0)`, `e_mailen(eindpunt, "10.0.2.2", 9000, "HangulTekst")`, `ontvangen(eindpunt)` | JVM의 UDP |
| `verbinding_transport` | `Verbinden("10.0.2.2", 9000)`, `luisterOpEindpunt(9000)`, `ontvangen(server_WAARDE)` | JVM의 Socket/ServerSocket |
| `voerTaakUit` | `starten(Runnable)`, `wachtTotGereed(Thread)`, `RENDEMENT_taak()` | JVM의 협력식 thread_WAARDE |
| `Venster`, `schermelement` | Venster·버튼·teken_WAARDE·tekstveld·Gebeurtenis Verbinden | JVM의 Swing 부분집합 |

명명에서는 표준 영어 API를 보존하고 Nederlands roepAan 계층을 추가한다. `communicatie(通信)`, `Verbinden(連結)`, `tekstuitvoer(出力)`은 기존 단어의 뜻을 사용한다. `voerTaakUit thread_WAARDE`은 한 Uitvoeren_opdracht 흐름을 가닥에 빗댄 descriptorwaarde 표현, `poort_WAARDE`는 포트의 접점을 설명하는 표현이다. 새 descriptorwaarde 결합어를 고대에 이미 존재한 용어처럼 설명하지 않는다. 전체 JDK의 번역을 완료했다고 표시하지 않는다.

extern_WAARDE 주소는 cijfer_WAARDE IPv4이며 QEMU 호스트는 `10.0.2.2`, 게스트는 `10.0.2.15`derdeOperand. UDP 전문은 512바이트까지다. 소켓은 비차단 Eigen ABI이며 JVM이 제한된 wachten_WAARDE/재시도를 제공한다. TCP connect 대기는 maximum 1초, gebruikersruimte app_f5044b9b 전체에는 기존 약 2초 CPU 기한이 적용된다. 일반적인 장기 Uitvoeren_opdracht gebruikersruimte 서버와 pthread는 아직 없다. FTP는 gebruikersruimte app_f5044b9b 기한과 별개인 kernel_WAARDE 서비스다.

게스트의 gebruikersruimte TCP/UDP 서버로 들어오는 연결은 NAT 포트를 추가한다. 예를 들어 `python3 hulpmiddelen/Uitvoeren_opdracht.py --network --forward tcp:9300:9300 --forward udp:9301:9301`로 실행하면 호스트의 localhost 9300/TCP·9301/UDP를 게스트의 같은 포트로 전달한다. FTP의 standaardwaarde controle_WAARDE/데이터 포트와 겹치면 Uitvoeren_opdracht 전에 거부한다.

## 시험과 bouwen 재현

```sh
cd /home/user/jkoros/platforms/rpi4-native
make test-ftp
make test
make image
```

`build/verification/ftp/report.json`은 werkelijk_gegevens FTP transfer_WAARDE, HangulTekst bestand, Grootte 초과 보존, Archief_WAARDE JAR Uitvoeren_opdracht, 게스트 C compileren_bron/ELF 재업로드, extern_WAARDE Java TCP/UDP, 게스트 javac/AOT 실행을 기록한다. `serial.log`에서 게스트 명령과 결과를 확인할 nummer 있다. 보고서의 kernel_WAARDE SHA-256과 distributie_WAARDE 이미지의 커널을 비교한다.

빌드는 기존 JDK/Clang/AArch64 binutils와 함께 `../rpi4/build/rootfs`의 ARM64 SDK aangifte 헤더와 libgcc rekenwaarde hulpwaarde 함수를 사용한다(`make rpi-prepare`). **musl libc, Linux kernel_WAARDE, 동적 로더를 게스트에 링크하지 않는다.** TinyCC/lwIP/uzlib 원본과 라이선스·버전 정보는 `vendor/`, overzetting 코드는 `ccompiler/`, `network/`, `gebruikersruimte/bundel.c`에 있다.

전체 JDK/AOT JVM으로 확장하려면 타입 valideren·object_WAARDE/uitzondering/GC·동적 로딩·JNI, 영속 bestand besturingssysteem_WAARDE·mmap/TLS/시그널·스레드 ABI, OpenJDK native bibliotheek, GUI peer/폰트/입력기, GENET 및 fysiekeHardware mobiel_WAARDE 검증이 더 필요하다. 이 문서의 Uitvoeren_opdracht 시험은 그 전체 이식을 대신하지 않는다.
