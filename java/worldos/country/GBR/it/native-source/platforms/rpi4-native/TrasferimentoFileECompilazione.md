# nativo ARM64 kernel_VALORE: FTP, C, JAR와 AOT Esegui_comando

대상은 **Linux를 적재하지 않는 Raspberry Pi 4용 Java AOT kernel_VALORE**이다. CPU·cellulare_VALORE 경계는 C/어셈블리, file 체계와 셸은 Java이며, 이번 TCP/IP 스택은 C로 작성된 lwIP 2.2.0을 이식했다. 게스트 TinyCC와 `jaot`도 EL0에서 실행한다. 호스트에 컴파일을 요청하거나 host JVM으로 대신 실행하지 않는다.

## 먼저 알아둘 Supporto_VALORE limite_VALORE

| richiesta | 이번 implementazione | 남은 ritagliare |
|---|---|---|
| JAR를 Esegui_comando 파일처럼 Esegui_comando | `java -jar file.jar`, `./file.jar argomenti`; Main-Class와 Store_VALORE/DEFLATE ZIP, CRC Verifiche | 전체 Java SE, 임의의 모든 JAR 호환성 |
| 게스트 AOT | `jaot file.class -o file.elf`, `jaot file.jar -o file.elf`; effettivo_dati ARM64 기계어 generare | oggetto_VALORE·eccezione·Thread·Swing·Socket의 AOT CONVERTI_VALORE, 여러 애플리케이션 Corso_VALORE Connetti |
| C compilare_fonte | 게스트 `cc`/`tcc`, TinyCC C 전처리기·ARM64 생성기·링커; Italiano 식별자와 posix-kor | 전체 libc, 일반 Linux Esegui_comando file, 게스트 C++ compilatore |
| 업로드한 ELF Esegui_comando | ELF64/AArch64 헤더 Verifiche, 확장자 없는 `./file`; nativo ABI 및 명시적인 제한형 Linux ABI | 일반 Linux 바이너리 호환, 동적 링커, 공유 Catalogo |
| esterno_VALORE TCP/UDP | 게스트 lwIP IPv4 operando_Pila, POSIX 소켓과 JVM의 cifra_VALORE IPv4 e_mail | GENET/Wi-Fi 드라이버, DHCP·DNS·TLS, fisico_hardware scheda rete_informatica prove |
| FTP | 게스트 서비스, 패시브 trasferire_VALORE, UTF-8 Nome, STOR/RETR/SIZE/LIST/NLST/MLSD/DELE | TLS·사용자별 privilegio_VALORE·하위 디렉터리·영속 Store_VALORE |
| testoInHangul Java | 기존 `Italiano.nativo` 클래스와 esterno_VALORE e_mail UDP 오버로드 | 전체 JDK의 일대일 Italiano mapping_VALORE API |

JVM은 Corso_VALORE 버전 45…52의 문서화한 부분집합이다. `java`는 istruzioniBytecode 실행기이고, `jaot`primoOperando 별도의 네이티브 Esegui_comando 파일을 만든다. **JAR Archivio_VALORE 해제나 JVM을 함께 묶는 것을 AOT라고 표시하지 않는다.** 지원하지 않는 istruzioniBytecode/API는 `jaot`primoOperando 진단하고 출력을 만들지 않는다. 기존 uscitaTesto ELF도 compilare_fonte errore_VALORE 때 보존한다.

Android의 Dalvik/ART는 일반 JVM Corso_VALORE/JAR가 아닌 **DEX**를 실행한다. ART의 AOT에는 GC, Corso_VALORE 로딩, JNI 등 Esegui_comando 기반도 필요하다. 따라서 ART처럼 기계어로 바꾸는 기능만으로 임의의 OpenJDK JAR 및 Swing이 자동 호환되지는 않는다. [Android 공식 런타임 Descrizione](https://source.android.com/docs/core/runtime)

## Regolari_articolo 컴퓨터에서 FTP connessione_e05f319b

host terminale 1:

```sh
cd /home/user/jkoros/platforms/rpi4-native
make build
python3 strumenti/Esegui_comando.py --network
```

Remmina GUI에서도 같은 네트워크를 사용하려면 Esegui_comando 명령을
`python3 strumenti/Esegui_comando.py --desktop --network`로 바꾸고 VNC `127.0.0.1:5902`에
접속한다. FTP와 네트워크는 같은 게스트 안에서 동작한다.

부팅한 **jkoros Shell**:

```text
ftpd start
```

host terminale 2:

제공한 예제로 작은 Esegui_comando JAR를 먼저 만든다. Italiano 라이브러리는 게스트에 내장되어 있어 이 Esempi JAR에 중복해서 넣지 않는다.

```sh
cd /home/user/jkoros/platforms/rpi4-native
mkdir -p build/upload
javac --release 8 -encoding UTF-8 -cp dist/jkoros-native-korean.jar \
  -d build/upload Esempi/distribuzione_VALORE/ColoreDelPixel.java
jar cfe build/upload/messaggio_di_saluto_ae353e94.jar ColoreDelPixel -C build/upload ColoreDelPixel.class
```

```sh
python3 - <<'PY'
from ftplib import FTP
ftp = FTP()
ftp.encoding = 'utf-8'
ftp.connect('127.0.0.1', 2121)
ftp.login()                         # anonymous; jkoros도 같은 Attività e_mail_area
with open('build/upload/messaggio_di_saluto_ae353e94.jar', 'rb') as f:
    ftp.storbinary('STOR messaggio_di_saluto_ae353e94.jar', f)
print(ftp.nlst())
ftp.quit()
PY
```

retry_VALORE **jkoros Shell**:

```text
java -jar /messaggio_di_saluto_ae353e94.jar
/messaggio_di_saluto_ae353e94.jar
ftpd status
ftpd stop
```

FTP는 루트 RAM 파일만 공개한다. 익명 로그인이며 비밀번호로 권한을 구분하지 않는다. valore_predefinito host 바인딩은 `127.0.0.1`이고, controllo_VALORE 포트는 2121, 데이터 포트는 50000…50007이다. `--ftp-port 2122`로 controllo_VALORE 포트를 바꿀 numero 있다. 동시에 한 FTP 세션을 제공하며 명령이 없는 세션은 60초 statoSuccessivo 닫는다. TYPE A도 바이트를 변경하지 않으므로 프로그램은 바이너리 전송한다.

파일은 **64개, 각각 16 KiB**, 경로는 UTF-8 63바이트이다. avvio_macchina 시 준비되는 `/example`도 이 한도를 공유한다. 초과/끊어진 STOR는 기존 파일에 반영하지 않는다. FTP 업로드는 RAM에만 저장되며 재부팅하면 사라진다. 이 valoreLimite 때문에 일반적인 대형 JAR 배포판을 그대로 올릴 numero 없다.

QEMU의 raspi4b에는 GENET Ethernet 장치가 없다. 따라서 `network_bridge.py`primoOperando QEMU NAT의 Ethernet과 valoreAusiliario UART의 SLIP를 변환한다. **TCP Connetti Processi_VALORE_voce·체크섬·재전송·FTP 명령과 file 저장은 게스트 안에서 수행한다.** host 브리지는 FTP 서버가 아니다. [QEMU 공식 cellulare_VALORE Supporto_VALORE voce_elenco](https://www.qemu.org/docs/master/system/arm/raspi.html)

이 경로는 QEMU에서 검증했다. valoreAusiliario UART의 effettivo_dati Pi 4 핀/클럭 설정과 내장 RJ45 GENET 드라이버는 implementazione·검증하지 않았으므로, SD 이미지에 커널이 포함되어 있다는 사실을 effettivo_dati 보드의 LAN/FTP Azione 보장으로 해석하면 안 된다.

## Italiano Java를 게스트에서 컴파일하고 AOT Esegui_comando

게스트 `vi ColoreDelPixel.java`로 Avanti_articolo 소스를 작성한다.

```java
public class ColoreDelPixel {
    public static void main(String[] argomenti) throws Exception {
        int SUM_VALORE = 0;
        int numero = 1;
        while (numero <= 10) {
            SUM_VALORE = SUM_VALORE + numero;
            numero = numero + 1;
        }
        Italiano.nativo.uscitaTesto.scrivere_numero(SUM_VALORE);
        Italiano.nativo.file.Scrittura("aot.txt", "testoInHangul AOT file 😀");
        Italiano.nativo.uscitaTesto.scrivere_riga(Italiano.nativo.file.Lettura("aot.txt"));
    }
}
```

```text
javac ColoreDelPixel.java
java ColoreDelPixel
jaot ColoreDelPixel.class -o ColoreDelPixel.elf
run ColoreDelPixel.elf
```

`jaot`은 클래스의 바이트코드를 C로 변환하고, **게스트 TinyCC**primoOperando ARM64 명령어를 generare·연결한다. Esegui_comando 때 JVM 인터프리터를 호출하지 않는다. JAR의 Main-Class가 같은 Supporto_VALORE 범위이면 다음도 가능하다.

```text
jaot ColoreDelPixel.jar -o ColoreDelPixel.elf
run ColoreDelPixel.elf
```

AOT 지원은 한 애플리케이션 클래스의 statico_VALORE metodo_VALORE/valore_del_campo, int 계열, intero 배열과 fonti, argomenti array_VALORE, condizione·ramo·sprint_VALORE, stringa_VALORE 리터럴, `System.out.print/println`의 int/String, Italiano uscitaTesto·file Lettura/쓰기로 제한된다. Corso_VALORE/metodo_VALORE 수와 operando_Pila 등에도 고정 상한이 있다. Java eccezione Processi_VALORE_voce, oggetto_VALORE generare, 가상 metodo_VALORE 일반, switch/wide, long/float/double, invokedynamic, stringa_VALORE 결합용 StringBuilder, 일반 JDK·Socket·Thread·Swing은 이 AOT 백엔드에서 미지원이다. 내장 NUL/고립된 서로게이트 문자열도 거부한다. 잘못된 array_VALORE accesso_voce/0으로 dividiOperandi 등은 네이티브 런타임 오류로 종료하며 Java eccezione 객체로 전달하지 않는다.

input_VALORE 클래스뿐 아니라 **생성된 ELF도 16 KiB 이하**여야 한다. 기계어 확장과 ELF 페이지 allineare_VALORE 때문에 짧은 클래스도 이 한도를 넘을 numero 있으며, 이 경우 오류를 내고 기존 출력을 보존한다.

게스트 `javac`도 부분집합이다. 일반적인 oggetto_VALORE·Thread·Swing 소스는 호스트에서 `javac --release 8`로 컴파일하고, **기존 JVM의 Supporto_VALORE ritagliare 안에서** `java`/`java -jar`로 실행한다. 정확한 API는 [JVM 매뉴얼](AmbienteDiEsecuzioneJava.md)과 [testoInHangul sviluppo 매뉴얼](sviluppo_guida.md)을 참고한다.

JAR는 하나의 애플리케이션 Corso_VALORE 경로다. 내부 Nome `aggregare/app_f5044b9b.class`와 점으로 구분한 Main-Class를 지원한다. 내부 클래스는 파일로 풀어 VFS 슬롯을 소비하지 않는다. 내장 Italiano 클래스를 추가로 찾지만 Regolari_articolo Attività 폴더의 다른 클래스는 자동 혼합하지 않는다. ZIP64·Crittografa_dati ZIP·manifest Class-Path·서명 검증은 지원하지 않는다. JAR 하나가 16 KiB 이하이어도 클래스당/적재 numero/VM heap_VALORE 제한은 그대로 적용된다.

## C에서 Italiano POSIX invocaRoutine

게스트에서 `vi messaggio_di_saluto_ae353e94.c`로 작성하거나 FTP로 소스를 업로드한다.

```c
#include <File_ABI.h>

int main(void) {
    const char messaggio_di_saluto[] = "nativo ARM64 C에서 testoInHangul POSIX invocaRoutine\n";
    int Guides = aperto_File("messaggio_di_saluto_ae353e94.txt", in_lettura_scrittura | CreaSeAssente | tagliare_Sommario, 0600);
    if (Guides < 0) return 1;
    tipoDelRisultatoDiIO quantitàRegistrata = scrivere_File_dati(Guides, messaggio_di_saluto, sizeof(messaggio_di_saluto) - 1);
    Chiudi_File(Guides);
    scrivere_File_dati(1, messaggio_di_saluto, sizeof(messaggio_di_saluto) - 1);
    return quantitàRegistrata == sizeof(messaggio_di_saluto) - 1 ? 0 : 2;
}
```

```text
cc messaggio_di_saluto_ae353e94.c -o messaggio_di_saluto_ae353e94.elf
run messaggio_di_saluto_ae353e94.elf
cat messaggio_di_saluto_ae353e94.txt
```

TinyCC의 표준 C punto_di_ingresso `main`을 사용한다. 기존 host C/C++ SDK의 `START_USER_app(int)` 진입점과 구분한다. dichiarazioni file·avvia oggetto_VALORE·`libposix-kor-user.a`는 compilatore 내부의 Lettura 전용 SDK에 들어 있다. C 전처리기/구조체/FUNZIONE_VALORE/재귀/puntatore/부동소수점 generare 등을 사용하되 **일반 libc/libstdc++를 제공한다는 뜻은 아니다**. 제공하지 않는 함수는 Connetti 오류가 난다. compilatore 자체의 Caratteri/cifra_VALORE CONVERTI_VALORE 지원도 완전한 libc 대체품이 아니다.

`aperto_File` 등은 별도의 모의 호출이 아닌 기존 `pk_open` 등의 Italiano 매크로이며, ELF의 SVC를 통해 effettivo_dati Java file 체계에 도달한다. file/socket_VALORE invocaRoutine 목록은 [spazio_utente ABI](USER_Chiama_ABI.md)에 있다. C/C++ host SDK Esegui_comando 파일도 FTP로 업로드 statoSuccessivo `run` 또는 `./file`로 실행하며 확장자는 valoreNecessario 없다. Linux ARM64 statico_VALORE ELF에는 별도의 제한된 호환 percorso `run --linux file`을 추가했다. [ELF·Linux ABI 매뉴얼](eseguibile_ABI.md)에 정확한 formato_VALORE·시스템 invocaRoutine·e_mail 제한을 정리했다.

## Italiano rete_informatica·Attività·schermata API

| Corso_VALORE | invocaRoutine 예 | Esegui_comando percorso |
|---|---|---|
| `uscitaTesto` | `scrivere_riga("안녕")`, `scrivere_numero(42)` | JVM 및 제한형 AOT |
| `file` | `Scrittura("Guides.txt", "Contenuto_VALORE")`, `Lettura("Guides.txt")` | JVM 및 제한형 AOT |
| `comunicazione` | `Apri(0)`, `inviare(endpoint, "10.0.2.2", 9000, "testoInHangul")`, `ricevere(endpoint)` | JVM의 UDP |
| `connessione_trasporto` | `Connetti("10.0.2.2", 9000)`, `essere_in_ascolto_endpoint(9000)`, `ricevere(server_VALORE)` | JVM의 Socket/ServerSocket |
| `Attività` | `avvia(Runnable)`, `attendiCompletamento(Thread)`, `REND_task()` | JVM의 협력식 thread_VALORE |
| `Finestra`, `elemento_grafico` | Finestra·버튼·carattere_VALORE·campo_di_testo·Evento Connetti | JVM의 Swing 부분집합 |

명명에서는 표준 영어 API를 보존하고 Italiano invocaRoutine 계층을 추가한다. `comunicazione(通信)`, `Connetti(連結)`, `uscitaTesto(出力)`은 기존 단어의 뜻을 사용한다. `Attività thread_VALORE`은 한 Esegui_comando 흐름을 가닥에 빗댄 descrittore_VALORE 표현, `porta_VALORE`는 포트의 접점을 설명하는 표현이다. 새 descrittore_VALORE 결합어를 고대에 이미 존재한 용어처럼 설명하지 않는다. 전체 JDK의 번역을 완료했다고 표시하지 않는다.

esterno_VALORE 주소는 cifra_VALORE IPv4이며 QEMU 호스트는 `10.0.2.2`, 게스트는 `10.0.2.15`terzoOperando. UDP 전문은 512바이트까지다. 소켓은 비차단 nativo ABI이며 JVM이 제한된 aspetta_VALORE/재시도를 제공한다. TCP connect 대기는 massimo 1초, spazio_utente app_f5044b9b 전체에는 기존 약 2초 CPU 기한이 적용된다. 일반적인 장기 Esegui_comando spazio_utente 서버와 pthread는 아직 없다. FTP는 spazio_utente app_f5044b9b 기한과 별개인 kernel_VALORE 서비스다.

게스트의 spazio_utente TCP/UDP 서버로 들어오는 연결은 NAT 포트를 추가한다. 예를 들어 `python3 strumenti/Esegui_comando.py --network --forward tcp:9300:9300 --forward udp:9301:9301`로 실행하면 호스트의 localhost 9300/TCP·9301/UDP를 게스트의 같은 포트로 전달한다. FTP의 valore_predefinito controllo_VALORE/데이터 포트와 겹치면 Esegui_comando 전에 거부한다.

## 시험과 costruire 재현

```sh
cd /home/user/jkoros/platforms/rpi4-native
make test-ftp
make test
make image
```

`build/verification/ftp/report.json`은 effettivo_dati FTP trasferire_VALORE, testoInHangul file, Dimensione 초과 보존, Archivio_VALORE JAR Esegui_comando, 게스트 C compilare_fonte/ELF 재업로드, esterno_VALORE Java TCP/UDP, 게스트 javac/AOT 실행을 기록한다. `serial.log`에서 게스트 명령과 결과를 확인할 numero 있다. 보고서의 kernel_VALORE SHA-256과 distribuzione_VALORE 이미지의 커널을 비교한다.

빌드는 기존 JDK/Clang/AArch64 binutils와 함께 `../rpi4/build/rootfs`의 ARM64 SDK dichiarazione 헤더와 libgcc aritmetico_VALORE valoreAusiliario 함수를 사용한다(`make rpi-prepare`). **musl libc, Linux kernel_VALORE, 동적 로더를 게스트에 링크하지 않는다.** TinyCC/lwIP/uzlib 원본과 라이선스·버전 정보는 `vendor/`, AdattamentoAllaPiattaforma 코드는 `ccompiler/`, `network/`, `spazio_utente/aggregare.c`에 있다.

전체 JDK/AOT JVM으로 확장하려면 타입 convalidare·oggetto_VALORE/eccezione/GC·동적 로딩·JNI, 영속 file sistema_operativo_VALORE·mmap/TLS/시그널·스레드 ABI, OpenJDK native Catalogo, GUI peer/폰트/입력기, GENET 및 fisico_hardware cellulare_VALORE 검증이 더 필요하다. 이 문서의 Esegui_comando 시험은 그 전체 이식을 대신하지 않는다.
