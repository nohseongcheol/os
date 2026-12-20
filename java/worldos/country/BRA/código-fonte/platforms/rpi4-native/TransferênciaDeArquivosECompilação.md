# nativo ARM64 kernel_VALOR: FTP, C, JAR와 AOT Executar_comando

대상은 **Linux를 적재하지 않는 Raspberry Pi 4용 Java AOT kernel_VALOR**이다. CPU·celular_VALOR 경계는 C/어셈블리, ficheiro 체계와 셸은 Java이며, 이번 TCP/IP 스택은 C로 작성된 lwIP 2.2.0을 이식했다. 게스트 TinyCC와 `jaot`도 EL0에서 실행한다. 호스트에 컴파일을 요청하거나 host JVM으로 대신 실행하지 않는다.

## 먼저 알아둘 Suporte_VALOR limite_VALOR

| solicitação | 이번 implementação | 남은 recortar |
|---|---|---|
| JAR를 Executar_comando 파일처럼 Executar_comando | `java -jar ficheiro.jar`, `./ficheiro.jar argumentos`; Main-Class와 Store_VALOR/DEFLATE ZIP, CRC Verificações | 전체 Java SE, 임의의 모든 JAR 호환성 |
| 게스트 AOT | `jaot ficheiro.class -o ficheiro.elf`, `jaot ficheiro.jar -o ficheiro.elf`; real_dados ARM64 기계어 gerar | objeto_VALOR·exceção·Thread·Swing·Socket의 AOT CONVERTER_VALOR, 여러 애플리케이션 aula_VALOR Ligar |
| C compilar_fonte | 게스트 `cc`/`tcc`, TinyCC C 전처리기·ARM64 생성기·링커; Português 식별자와 posix-kor | 전체 libc, 일반 Linux Executar_comando ficheiro, 게스트 C++ compilador |
| 업로드한 ELF Executar_comando | ELF64/AArch64 헤더 Verificações, 확장자 없는 `./ficheiro`; nativo ABI 및 명시적인 제한형 Linux ABI | 일반 Linux 바이너리 호환, 동적 링커, 공유 biblioteca |
| externo_VALOR TCP/UDP | 게스트 lwIP IPv4 operando_pilha, POSIX 소켓과 JVM의 dígito_VALOR IPv4 Endereço | GENET/Wi-Fi 드라이버, DHCP·DNS·TLS, hardwareFísico Quadro 네트워크 testes |
| FTP | 게스트 서비스, 패시브 Transferir_VALOR, UTF-8 Nome, STOR/RETR/SIZE/LIST/NLST/MLSD/DELE | TLS·사용자별 Permissão_VALOR·하위 디렉터리·영속 Store_VALOR |
| textoEmHangul Java | 기존 `Português.nativo` 클래스와 externo_VALOR Endereço UDP 오버로드 | 전체 JDK의 일대일 Português mapeamento_VALOR API |

JVM은 aula_VALOR 버전 45…52의 문서화한 부분집합이다. `java`는 instruçõesBytecode 실행기이고, `jaot`primeiroOperando 별도의 네이티브 Executar_comando 파일을 만든다. **JAR arquivo_VALOR 해제나 JVM을 함께 묶는 것을 AOT라고 표시하지 않는다.** 지원하지 않는 instruçõesBytecode/API는 `jaot`primeiroOperando 진단하고 출력을 만들지 않는다. 기존 saídaTexto ELF도 compilar_fonte falha_VALOR 때 보존한다.

Android의 Dalvik/ART는 일반 JVM aula_VALOR/JAR가 아닌 **DEX**를 실행한다. ART의 AOT에는 GC, aula_VALOR 로딩, JNI 등 Executar_comando 기반도 필요하다. 따라서 ART처럼 기계어로 바꾸는 기능만으로 임의의 OpenJDK JAR 및 Swing이 자동 호환되지는 않는다. [Android 공식 런타임 descrição](https://source.android.com/docs/core/runtime)

## em_dia_item 컴퓨터에서 FTP conexão_e05f319b

host terminal 1:

```sh
cd /home/user/jkoros/platforms/rpi4-native
make build
python3 ferramentas/Executar_comando.py --network
```

Remmina GUI에서도 같은 네트워크를 사용하려면 Executar_comando 명령을
`python3 ferramentas/Executar_comando.py --desktop --network`로 바꾸고 VNC `127.0.0.1:5902`에
접속한다. FTP와 네트워크는 같은 게스트 안에서 동작한다.

부팅한 **jkoros shell**:

```text
ftpd start
```

host terminal 2:

제공한 예제로 작은 Executar_comando JAR를 먼저 만든다. Português 라이브러리는 게스트에 내장되어 있어 이 Exemplos JAR에 중복해서 넣지 않는다.

```sh
cd /home/user/jkoros/platforms/rpi4-native
mkdir -p build/upload
javac --release 8 -encoding UTF-8 -cp dist/jkoros-native-korean.jar \
  -d build/upload Exemplos/distribuição_VALOR/CorDoPixel.java
jar cfe build/upload/saudação_ae353e94.jar CorDoPixel -C build/upload CorDoPixel.class
```

```sh
python3 - <<'PY'
from ftplib import FTP
ftp = FTP()
ftp.encoding = 'utf-8'
ftp.connect('127.0.0.1', 2121)
ftp.login()                         # anonymous; jkoros도 같은 Tarefas email_região
with open('build/upload/saudação_ae353e94.jar', 'rb') as f:
    ftp.storbinary('STOR saudação_ae353e94.jar', f)
print(ftp.nlst())
ftp.quit()
PY
```

repetir_VALOR **jkoros shell**:

```text
java -jar /saudação_ae353e94.jar
/saudação_ae353e94.jar
ftpd status
ftpd stop
```

FTP는 루트 RAM 파일만 공개한다. 익명 로그인이며 비밀번호로 권한을 구분하지 않는다. valor_padrão host 바인딩은 `127.0.0.1`이고, visual_VALOR 포트는 2121, 데이터 포트는 50000…50007이다. `--ftp-port 2122`로 visual_VALOR 포트를 바꿀 número 있다. 동시에 한 FTP 세션을 제공하며 명령이 없는 세션은 60초 estadoPosterior 닫는다. TYPE A도 바이트를 변경하지 않으므로 프로그램은 바이너리 전송한다.

파일은 **64개, 각각 16 KiB**, 경로는 UTF-8 63바이트이다. arranque_da_máquina 시 준비되는 `/example`도 이 한도를 공유한다. 초과/끊어진 STOR는 기존 파일에 반영하지 않는다. FTP 업로드는 RAM에만 저장되며 재부팅하면 사라진다. 이 valorLimite 때문에 일반적인 대형 JAR 배포판을 그대로 올릴 número 없다.

QEMU의 raspi4b에는 GENET Ethernet 장치가 없다. 따라서 `network_bridge.py`primeiroOperando QEMU NAT의 Ethernet과 valorAuxiliar UART의 SLIP를 변환한다. **TCP Ligar Processo_VALOR_entrada·체크섬·재전송·FTP 명령과 ficheiro 저장은 게스트 안에서 수행한다.** host 브리지는 FTP 서버가 아니다. [QEMU 공식 celular_VALOR Suporte_VALOR entrada_Lista_f07b3200](https://www.qemu.org/docs/master/system/arm/raspi.html)

이 경로는 QEMU에서 검증했다. valorAuxiliar UART의 real_dados Pi 4 핀/클럭 설정과 내장 RJ45 GENET 드라이버는 implementação·검증하지 않았으므로, SD 이미지에 커널이 포함되어 있다는 사실을 real_dados 보드의 LAN/FTP Acção 보장으로 해석하면 안 된다.

## Português Java를 게스트에서 컴파일하고 AOT Executar_comando

게스트 `vi CorDoPixel.java`로 Avançar_item 소스를 작성한다.

```java
public class CorDoPixel {
    public static void main(String[] argumentos) throws Exception {
        int SUM_VALOR = 0;
        int número = 1;
        while (número <= 10) {
            SUM_VALOR = SUM_VALOR + número;
            número = número + 1;
        }
        Português.nativo.saídaTexto.gravar_número(SUM_VALOR);
        Português.nativo.ficheiro.Escrita("aot.txt", "textoEmHangul AOT ficheiro 😀");
        Português.nativo.saídaTexto.gravar_linha(Português.nativo.ficheiro.Leitura("aot.txt"));
    }
}
```

```text
javac CorDoPixel.java
java CorDoPixel
jaot CorDoPixel.class -o CorDoPixel.elf
run CorDoPixel.elf
```

`jaot`은 클래스의 바이트코드를 C로 변환하고, **게스트 TinyCC**primeiroOperando ARM64 명령어를 gerar·연결한다. Executar_comando 때 JVM 인터프리터를 호출하지 않는다. JAR의 Main-Class가 같은 Suporte_VALOR 범위이면 다음도 가능하다.

```text
jaot CorDoPixel.jar -o CorDoPixel.elf
run CorDoPixel.elf
```

AOT 지원은 한 애플리케이션 클래스의 estático_VALOR método_VALOR/valor_do_campo, int 계열, inteiro 배열과 Referência, argumentos MATRIZ_VALOR, doença·branch·sprint_VALOR, cadeia_VALOR 리터럴, `System.out.print/println`의 int/String, Português saídaTexto·ficheiro Leitura/쓰기로 제한된다. aula_VALOR/método_VALOR 수와 operando_pilha 등에도 고정 상한이 있다. Java exceção Processo_VALOR_entrada, objeto_VALOR gerar, 가상 método_VALOR 일반, switch/wide, long/float/double, invokedynamic, cadeia_VALOR 결합용 StringBuilder, 일반 JDK·Socket·Thread·Swing은 이 AOT 백엔드에서 미지원이다. 내장 NUL/고립된 서로게이트 문자열도 거부한다. 잘못된 MATRIZ_VALOR acesso_entrada/0으로 dividirOperandos 등은 네이티브 런타임 오류로 종료하며 Java exceção 객체로 전달하지 않는다.

entrada_VALOR 클래스뿐 아니라 **생성된 ELF도 16 KiB 이하**여야 한다. 기계어 확장과 ELF 페이지 alinhar_VALOR 때문에 짧은 클래스도 이 한도를 넘을 número 있으며, 이 경우 오류를 내고 기존 출력을 보존한다.

게스트 `javac`도 부분집합이다. 일반적인 objeto_VALOR·Thread·Swing 소스는 호스트에서 `javac --release 8`로 컴파일하고, **기존 JVM의 Suporte_VALOR recortar 안에서** `java`/`java -jar`로 실행한다. 정확한 API는 [JVM 매뉴얼](AmbienteDeExecuçãoJava.md)과 [textoEmHangul desenvolvimento 매뉴얼](GuiaDeDesenvolvimento.md)을 참고한다.

JAR는 하나의 애플리케이션 aula_VALOR 경로다. 내부 Nome `grupo/app_f5044b9b.class`와 점으로 구분한 Main-Class를 지원한다. 내부 클래스는 파일로 풀어 VFS 슬롯을 소비하지 않는다. 내장 Português 클래스를 추가로 찾지만 em_dia_item Tarefas 폴더의 다른 클래스는 자동 혼합하지 않는다. ZIP64·Criptografar_dados ZIP·manifest Class-Path·서명 검증은 지원하지 않는다. JAR 하나가 16 KiB 이하이어도 클래스당/적재 número/VM heap_VALOR 제한은 그대로 적용된다.

## C에서 Português POSIX invocarRotina

게스트에서 `vi saudação_ae353e94.c`로 작성하거나 FTP로 소스를 업로드한다.

```c
#include <Arquivo_ABI.h>

int main(void) {
    const char saudação[] = "nativo ARM64 C에서 textoEmHangul POSIX invocarRotina\n";
    int Documentação = abrir_Arquivo("saudação_ae353e94.txt", de_leitura_gravação | CriarSeAusente | cortar_Sumário, 0600);
    if (Documentação < 0) return 1;
    tipoDoResultadoDeEntradaSaída quantidadeRegistrada = gravar_Arquivo_dados(Documentação, saudação, sizeof(saudação) - 1);
    Close_Arquivo(Documentação);
    gravar_Arquivo_dados(1, saudação, sizeof(saudação) - 1);
    return quantidadeRegistrada == sizeof(saudação) - 1 ? 0 : 2;
}
```

```text
cc saudação_ae353e94.c -o saudação_ae353e94.elf
run saudação_ae353e94.elf
cat saudação_ae353e94.txt
```

TinyCC의 표준 C ponto_de_entrada `main`을 사용한다. 기존 host C/C++ SDK의 `START_usuário_app(int)` 진입점과 구분한다. declarações ficheiro·iniciar objeto_VALOR·`libposix-kor-user.a`는 compilador 내부의 Leitura 전용 SDK에 들어 있다. C 전처리기/구조체/FUNÇÃO_VALOR/재귀/ponteiro/부동소수점 gerar 등을 사용하되 **일반 libc/libstdc++를 제공한다는 뜻은 아니다**. 제공하지 않는 함수는 Ligar 오류가 난다. compilador 자체의 Caracteres/dígito_VALOR CONVERTER_VALOR 지원도 완전한 libc 대체품이 아니다.

`abrir_Arquivo` 등은 별도의 모의 호출이 아닌 기존 `pk_open` 등의 Português 매크로이며, ELF의 SVC를 통해 real_dados Java ficheiro 체계에 도달한다. ficheiro/soquete_VALOR invocarRotina 목록은 [espaço_do_utilizador ABI](usuário_Ligar_ABI.md)에 있다. C/C++ host SDK Executar_comando 파일도 FTP로 업로드 estadoPosterior `run` 또는 `./ficheiro`로 실행하며 확장자는 valorNecessário 없다. Linux ARM64 estático_VALOR ELF에는 별도의 제한된 호환 caminho `run --linux ficheiro`을 추가했다. [ELF·Linux ABI 매뉴얼](executável_ABI.md)에 정확한 formato_VALOR·시스템 invocarRotina·Endereço 제한을 정리했다.

## Português 네트워크·Tarefas·tela API

| aula_VALOR | invocarRotina 예 | Executar_comando caminho |
|---|---|---|
| `saídaTexto` | `gravar_linha("안녕")`, `gravar_número(42)` | JVM 및 제한형 AOT |
| `ficheiro` | `Escrita("Documentação.txt", "Conteúdo_VALOR")`, `Leitura("Documentação.txt")` | JVM 및 제한형 AOT |
| `comunicação` | `Abrir(0)`, `enviar(empresa, "10.0.2.2", 9000, "textoEmHangul")`, `receber(empresa)` | JVM의 UDP |
| `conexão_transporte` | `Ligar("10.0.2.2", 9000)`, `escutar_empresa(9000)`, `receber(servidor_VALOR)` | JVM의 Socket/ServerSocket |
| `Tarefas` | `iniciar(Runnable)`, `aguardarConclusão(Thread)`, `LUCRO_Tarefa()` | JVM의 협력식 thread_VALOR |
| `Janela`, `elemento_de_ecrã` | Janela·버튼·caractere_VALOR·campo_de_texto·Evento Ligar | JVM의 Swing 부분집합 |

명명에서는 표준 영어 API를 보존하고 Português invocarRotina 계층을 추가한다. `comunicação(通信)`, `Ligar(連結)`, `saídaTexto(出力)`은 기존 단어의 뜻을 사용한다. `Tarefas thread_VALOR`은 한 Executar_comando 흐름을 가닥에 빗댄 descritor_VALOR 표현, `porta_VALOR`는 포트의 접점을 설명하는 표현이다. 새 descritor_VALOR 결합어를 고대에 이미 존재한 용어처럼 설명하지 않는다. 전체 JDK의 번역을 완료했다고 표시하지 않는다.

externo_VALOR 주소는 dígito_VALOR IPv4이며 QEMU 호스트는 `10.0.2.2`, 게스트는 `10.0.2.15`terceiroOperando. UDP 전문은 512바이트까지다. 소켓은 비차단 nativo ABI이며 JVM이 제한된 aguarde_VALOR/재시도를 제공한다. TCP connect 대기는 valorMáximo 1초, espaço_do_utilizador app_f5044b9b 전체에는 기존 약 2초 CPU 기한이 적용된다. 일반적인 장기 Executar_comando espaço_do_utilizador 서버와 pthread는 아직 없다. FTP는 espaço_do_utilizador app_f5044b9b 기한과 별개인 kernel_VALOR 서비스다.

게스트의 espaço_do_utilizador TCP/UDP 서버로 들어오는 연결은 NAT 포트를 추가한다. 예를 들어 `python3 ferramentas/Executar_comando.py --network --forward tcp:9300:9300 --forward udp:9301:9301`로 실행하면 호스트의 localhost 9300/TCP·9301/UDP를 게스트의 같은 포트로 전달한다. FTP의 valor_padrão visual_VALOR/데이터 포트와 겹치면 Executar_comando 전에 거부한다.

## 시험과 construir 재현

```sh
cd /home/user/jkoros/platforms/rpi4-native
make test-ftp
make test
make image
```

`build/verification/ftp/report.json`은 real_dados FTP Transferir_VALOR, textoEmHangul ficheiro, Tamanho 초과 보존, arquivo_VALOR JAR Executar_comando, 게스트 C compilar_fonte/ELF 재업로드, externo_VALOR Java TCP/UDP, 게스트 javac/AOT 실행을 기록한다. `serial.log`에서 게스트 명령과 결과를 확인할 número 있다. 보고서의 kernel_VALOR SHA-256과 distribuição_VALOR 이미지의 커널을 비교한다.

빌드는 기존 JDK/Clang/AArch64 binutils와 함께 `../rpi4/build/rootfs`의 ARM64 SDK declaração 헤더와 libgcc valorAritmético valorAuxiliar 함수를 사용한다(`make rpi-prepare`). **musl libc, Linux kernel_VALOR, 동적 로더를 게스트에 링크하지 않는다.** TinyCC/lwIP/uzlib 원본과 라이선스·버전 정보는 `vendor/`, AdaptaçãoÀPlataforma 코드는 `ccompiler/`, `network/`, `espaço_do_utilizador/grupo.c`에 있다.

전체 JDK/AOT JVM으로 확장하려면 타입 validar·objeto_VALOR/exceção/GC·동적 로딩·JNI, 영속 ficheiro SO_VALOR·mmap/TLS/시그널·스레드 ABI, OpenJDK native biblioteca, GUI peer/폰트/입력기, GENET 및 hardwareFísico celular_VALOR 검증이 더 필요하다. 이 문서의 Executar_comando 시험은 그 전체 이식을 대신하지 않는다.
