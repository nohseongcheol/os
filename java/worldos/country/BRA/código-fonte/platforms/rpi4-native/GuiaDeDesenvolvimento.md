# nativo 커널에서 vi·여러 terminal·textoEmHangul 프로그래밍 사용하기

Português comunicação·exceção 사용법은 [Português Java API](JavaLocalizado/LEIAME_eb81d7d9.md), FUNÇÃO_VALOR·variável_VALOR·ficheiro 이름의 변경과 어원 근거는 [Nomenclatura LEIAME_eb81d7d9](Nomenclatura/LEIAME_eb81d7d9.md)를 참고한다.

대상은 `platforms/rpi4-native`의 nativo AArch64 Java 커널이다. vi와 Java/Python/C/C++ 프로그램은 EL0에서 실행한다. Linux 실행판과 별도이며 valorDoFundo Suporte_VALOR 목록은 전체 OpenJDK·Vim·POSIX 구현을 뜻하지 않는다.

게스트 `cc`/`jaot`, JAR 직접 Executar_comando, externo_VALOR TCP/UDP와 FTP는 [새 Executar_comando 매뉴얼](TransferênciaDeArquivosECompilação.md)을 참고한다.

## GUI와 여러 terminal

```sh
cd /home/user/jkoros/platforms/rpi4-native
make desktop
```

Remmina에서 **VNC**, Endereço **127.0.0.1:5902**로 연결한다. tela valorDoTopo **+ New terminal**, **Ctrl+Shift+T**로 터미널을 추가한다. valorMáximo 네 개다. ladoSuperior terminal 버튼 또는 창을 클릭해 선택하고 **F6**으로 순환한다. 제목줄을 끌어서 옮기고 **DIREITA valorDoTopo X**를 클릭하면 닫힌다. últimoElemento 창을 닫아도 ladoSuperior Executar_comando 버튼으로 repetir_VALOR COL_VALOR número 있다. 기존 `terminal`, `exit`, F12도 사용할 número 있다.

창마다 em_dia_item 디렉터리, shell variável_VALOR, comando LOG_linha, entrada_VALOR 중인 명령과 app_f5044b9b Executar_comando 상태를 보관한다. ficheiro 저장소는 공유한다. vi와 Swing의 이벤트 aguarde_VALOR 중에 다른 터미널로 전환하면 espaço_do_utilizador Memória_dados·레지스터·ficheiro/soquete_VALOR 연결을 보존했다가 돌아올 때 재개한다. **em_dia_item 네 프로그램이 동시에 CPU에서 실행되는 선점형 스케줄러는 아니다.** Cálculo 중인 프로그램은 Avançar_item entrada_VALOR aguarde_VALOR 또는 기존 Executar_comando 기한까지 전환이 지연될 número 있다.

X로 터미널을 닫으면 그 터미널의 Executar_comando 중인 프로그램도 종료하며 descritor_entrada·소켓을 회수한다. 저장하지 않은 Editar_VALOR 내용은 사라진다. 종료한 슬롯은 새 창에서 재사용한다. em_dia_item 모든 파일은 RAM에 있으며 VM 재시작 후에는 남지 않는다.

화면과 Janela 판단은 게스트 커널이 처리한다. QEMU Executar_comando 도구는 VNC 키와 마우스 좌표를 UART 패킷으로 전달한다. real_dados Pi4 USB 입력기와 hardwareFísico 부팅은 아직 검증하지 않았다. 일반 UART 셸은 `make run`, GUI ferramentas 종료는 host 터미널의 Ctrl+C다.

## vi uso_VALOR

```text
mkdir Tarefas
cd Tarefas
vi saudação_ae353e94.py
```

`vi`는 새로 구현한 **vi comando 부분집합** 편집기다. 내장 `build/user/vi.elf`를 보호된 espaço_do_utilizador 영역에 적재한다. ficheiro 크기는 UTF-8 byte_VALOR ação_raiz 16 KiB, 경로는 63바이트까지다. 디스크에 설치한 Vim/Neovim 바이너리를 실행하는 것이 아니다.

| Chave_VALOR/comando | Acção |
|---|---|
| `i`, `a`, `I`, `A` | em_dia_item/Avançar_item posição 또는 linha_de_entrada elementoInicial/끝에서 entrada_VALOR |
| `o`, `O` | valorDoFundo/위에 새 줄을 만들고 entrada_VALOR |
| Esc | 일반 MODO_VALOR |
| `h j k l`, 방향키 | UTF-8 Caracteres/linha_de_entrada mover_VALOR |
| `0`, `$`, Home, End | linha_de_entrada elementoInicial/extremidadeFinal |
| `gg`, `G`, `:ÍNDICE` | ficheiro elementoInicial/últimoElemento linha_de_entrada/ceder_VALOR linha_de_entrada |
| PgUp, PgDn | tela lição_VALOR mover_VALOR |
| `x`, Delete | em_dia_item Caracteres 삭제 |
| `dd`, `yy`, `p` | linha_de_entrada 삭제/copiar_VALOR/colar_SMS |
| `u` | últimoElemento 편집을 devolver_ponte; 한 fase_VALOR 토글 |
| `/cadeia_VALOR`, `n` | 단순 cadeia_VALOR 검색/Avançar_item éIgual; 정규식 없음 |
| `:w`, `:w 다른이름` | RAM ficheiro Store_VALOR/다른 경로로 Store_VALOR |
| `:q` | 변경이 없을 때 sair_app |
| `:q!` | 변경을 버리고 sair_app |
| `:wq`, `ZZ` | 저장하고 sair_app |

붙여 넣은 한글을 Caracteres 경계에 맞춰 mover_VALOR·삭제한다. 일반 vi의 수량 접두사, macro_VALOR, Definições ficheiro, 플러그인, 정규식, 여러 버퍼/분할 Janela, 문법 강조 등은 아직 없다. `--desktop`에서는 F9·Shift+Space·한/zero_operando 키로 두벌식 조합을 전환한다. PC 입력기를 영어로 두고 Janela janela_Título `[KO]`에서 입력하며, `help ko`에 단축키를 표시한다. 완성된 Unicode 문자와 VNC의 명시적 붙여넣기도 전달한다.

vi와 Swing 프로그램은 **단독 comando**으로 실행한다. 파이프·리다이렉션·script_VALOR·`;`/`&&`/`||`로 연결한 실행에서 interativo 대기를 시작하면 거부한다. entrada_VALOR 대기는 약 2초 CPU 기한을 갱신하지만 entrada_VALOR aguarde_VALOR 없이 무한 반복하는 프로그램은 기존처럼 종료한다.

## textoEmHangul Java

vi에서 다음을 `saudação_ae353e94.java`에 입력하고 Esc → `:wq`로 저장한다.

```java
public class saudação_ae353e94 {
    static int somarOperandos(int primeiroOrdinal, int segundoOrdinal) { return primeiroOrdinal + segundoOrdinal; }
    public static void main(String[] argumentos) {
        int total_VALOR = somarOperandos(20, 22);
        System.out.println("안녕하세요 · total_VALOR=" + total_VALOR);
    }
}
```

게스트 셸에서 실행한다.

```text
javac saudação_ae353e94.java
java saudação_ae353e94
```

textoEmHangul nome_de_arquivo_SMS·nome_da_classe·método_nome_SMS·변수명·문자열을 사용할 número 있다. **게스트 javac는 estático_VALOR Java 부분집합**이다. objeto_VALOR·리스너·Swing·소켓을 사용하는 소스는 em_dia_item host JDK에서 `javac --release 8 -encoding UTF-8`로 컴파일하고 nativo JVM에 class를 올린다. nativo JVM에서 지원하는 instruçõesBytecode/API 범위는 [AmbienteDeExecuçãoJava.md](AmbienteDeExecuçãoJava.md)를 따른다.

```sh
# host
mkdir -p build/my-java
javac --release 8 -encoding UTF-8 -cp dist/jkoros-native-korean.jar \
  -d build/my-java testes/Java/Swing_teste.java
python3 ferramentas/Upload_Arquivos.py build/my-java/Swing_teste.class
```

`upload.py`는 게스트 `load`에 붙여 넣을 16진수 명령을 생성한다. saídaTexto 전체를 GUI 터미널에 보내면 업로드한다. 업로드 estadoPosterior **별도로** `java Swing_teste`을 실행한다. 종속 class가 있으면 각각 업로드한다. 패키지 class의 파일명은 `패키지.aula_VALOR.class` 형식이다. 내장 Português 라이브러리는 별도 업로드가 valorNecessário 없다. Português Janela API의 예제는 [TesteDeJanelaComHangul.java](testes/Java/TesteDeJanelaComHangul.java)이며 같은 방법으로 compilar_fonte·업로드해 `java TesteDeJanelaComHangul`으로 실행한다.

GUI가 valorNecessário 없는 단일 fonte_árvore/클래스는 호스트의 `python3 ferramentas/Executar_Arquivo.py caminho/saudação_ae353e94.java`로 별도 QEMU에 업로드·Executar_comando·종료할 número 있다. interativo Swing에는 Executar_comando estadoPosterior espaço_do_utilizador 입력을 유지하는 `make desktop`을 사용한다.

## nativo JVM의 Swing recortar

실제로 제공하는 것은 **표준 패키지 이름으로 호출하는 nativo Swing API 부분집합**이다. OpenJDK `java.desktop` 모듈이나 AWT 전체를 이식한 것은 아니다.

| API | Acção |
|---|---|
| `JFrame` | janela_Título, Tamanho·posição, mostrar_janela, Fechar 정책, dispose |
| `JPanel` | filho_VALOR 요소를 담는 패널 |
| `JLabel` | 한글을 포함한 cadeia_VALOR mostrar_VALOR·alterar_VALOR |
| `JButton` | 버튼과 ActionListener clicar_VALOR Processo_VALOR_entrada |
| `JTextField` | 한 linha_de_entrada UTF-8 entrada_VALOR, 삭제, getText/setText, Enter 이벤트 |
| valorComum | setBounds, setSize, add, getContentPane, repaint, validate |
| `SwingUtilities` | invokeLater, isEventDispatchThread |
| `ActionEvent` | getSource, getActionCommand, getID |

`setLayout(null)`과 `setBounds`로 배치한다. FlowLayout/BorderLayout/GridLayout, pack, 폰트·스타일 전체, 메뉴·테이블·트리·스크롤 패널, Java2D, 네이티브 AWT peer/JNI, 복잡한 Caracteres 조판은 아직 없다. 이벤트 콜백은 nativo JVM의 단일 이벤트 Executar_comando 흐름에서 처리하며 OpenJDK EDT 구현과 동일하지 않다. Janela·요소는 Executar_comando 하나당 total_VALOR 32개, elemento_VALOR 글자는 valorMáximo 127 코드포인트다. valor_padrão 서체와 색은 커널이 제공한다.

[Swing_teste.java](testes/Java/Swing_teste.java)는 Janela·textoEmHangul tag_VALOR·campo_de_texto·버튼·이벤트 처리의 Executar_comando 가능한 예제다. [nativo Swing tela](build/verification/swing/native-swing.png)을 참고한다.

Português 라이브러리에는 다음을 추가했다. host compilar_fonte 시 `dist/jkoros-native-korean.jar`를 classpath에 넣는다.

- `Português.nativo.Janela`: `Adicionar_elemento`, `mostrar_janela`, `Fechar`.
- `Português.nativo.elemento_de_ecrã`: `tag_VALOR`, `botão`, `campo_de_texto` gerar.
- `Português.nativo.conexão_transporte`: `Ligar`, `escutar_empresa`, `receber`.
- 기존 `saídaTexto`, `Caracteres`, `ficheiro`, `Tarefas`, `entrada_Lista_f07b3200`, `dicionário`, `comunicação`, `tela`, `kernel_VALOR`도 유지한다.

## Java 네트워크

기존 `DatagramSocket`/`DatagramPacket`의 UDP 루프백에 `Socket`/`ServerSocket`의 **kernel_VALOR 내부 연결형 byte_VALOR fluxo_VALOR**을 추가했다. ficheiro/소켓과 마찬가지로 SVC를 통해 Java 커널이 전송한다. 물리 NIC의 TCP/IP 패킷 스택은 아니다.

```java
java.net.ServerSocket servidor_VALOR = new java.net.ServerSocket(9250);
java.net.Socket convidado_VALOR = new java.net.Socket("localhost", 9250);
java.net.Socket Ligar = servidor_VALOR.accept();
convidado_VALOR.getOutputStream().write("안녕하세요".getBytes("UTF-8"));
byte[] RECEBER_item = new byte[64];
int duração_VALOR = Ligar.getInputStream().read(RECEBER_item);
Ligar.close(); convidado_VALOR.close(); servidor_VALOR.close();
```

gerar·Ligar·accept·양방향 byte_VALOR/MATRIZ_VALOR E_S·close·EOF·setSoTimeout을 지원한다. `String.getBytes()`와 UTF-8 이름을 지정한 getBytes도 제공한다. 루프백 주소는 `localhost`/`127.0.0.1`이다. 연결형 encerrar_ponto 16개, receber_VALOR 버퍼당 1024바이트, aguarde_VALOR Ligar valorMáximo 4개이며 Java의 대기는 내부 가닥에 실행을 양보한다. valor_padrão valor_temporal valorLimite 0은 별도 soquete_VALOR 기한을 설정하지 않지만 JVM comando número/kernel_VALOR Executar_comando 기한은 여전히 적용된다.

externo_VALOR dígito_VALOR IPv4 TCP/UDP는 lwIP/SLIP로 지원한다. real_dados Ethernet/Wi-Fi 드라이버, DNS·TLS·HTTP biblioteca 전체는 미지원이다. `java.net`의 모든 메서드와 옵션, `SocketChannel`/select, SSL, shutdownInput/Output는 아직 없다. [teste_fluxo.java](testes/Java/teste_fluxo.java)는 real_dados 송수신·EOF·기한·Ligar 회수의 testes 예제다.

## textoEmHangul Python

게스트 vi에서 textoEmHangul 이름을 사용해 작성한다.

```python
VALOR = 21

def 두배(dígito_VALOR):
    return dígito_VALOR * 2

print("resultado:", 두배(VALOR))
```

Store_VALOR estadoPosterior `python saudação_ae353e94.py`로 실행한다. 실행기는 MicroPython 1.24.1이다. Python 문법 키워드는 그대로 사용하며 FUNÇÃO_VALOR·variável_VALOR·ficheiro 이름과 문자열을 한글로 쓴다.

[Português.py](Exemplos/ProgramaçãoEmHangul/Português.py)를 같은 디렉터리에 두면 Avançar_item 별칭을 사용할 número 있다.

```python
import Português
Português.gravar_Arquivo("saudação_ae353e94.txt", "안녕하세요")
Português.saídaTexto(Português.leitura_Arquivo("saudação_ae353e94.txt").decode())
```

saídaTexto·ficheiro Leitura/Escrita/삭제·표준 entrada_VALOR·retângulo·valor_temporal·UDP를 연결한다. 기존 `udp_send`는 루프백, 새 `udp_sendto(fd, "10.0.2.2", port, data)`는 dígito_VALOR IPv4 Endereço 전송이다. `wait_key()`는 화면을 확인할 때 interativo 입력을 기다린다. Python 함수는 `jkoros` 내장 모듈을 통해 SVC를 사용한다. C ABI인 posix-kor estático_VALOR 라이브러리를 Python이 직접 링크하는 구성은 아니다. CPython과 일반 extensão_VALOR 모듈은 아직 없다. 제한형 `pip`의 fonte_árvore 설치는 [Python grupo LEIAME_eb81d7d9](PYTHON_grupo.md)를 따른다. [valorTrês 언어의 real_dados Exemplos](../../example/README.md).

## C·C++에서 posix-kor invocarRotina

두 Idioma compilarTudo Português 헤더와 FUNÇÃO_VALOR 이름을 직접 사용한다. [saudação_ae353e94.c](Exemplos/ProgramaçãoEmHangul/saudação_ae353e94.c), [saudação_ae353e94.cpp](Exemplos/ProgramaçãoEmHangul/saudação_ae353e94.cpp)primeiroOperando real_dados EL0 Executar_comando testes 대상이다.

```c
#include "Arquivo_ABI.h"
#ifdef __cplusplus
extern "C"
#endif
int START_usuário_app(int argumentos) {
    (void)argumentos;
    const char saudação[] = "안녕하세요\n";
    int Documentação = abrir_Arquivo("saudação_ae353e94.txt", de_leitura_gravação | CriarSeAusente | cortar_Sumário, 0600);
    if (Documentação < 0) return 1;
    tipoDoResultadoDeEntradaSaída quantidadeRegistrada = gravar_Arquivo_dados(Documentação, saudação, sizeof(saudação) - 1);
    Close_Arquivo(Documentação);
    gravar_Arquivo_dados(1, saudação, sizeof(saudação) - 1); /* em_dia_item terminal stdout */
    return quantidadeRegistrada == sizeof(saudação) - 1 ? 0 : 2;
}
```

파일은 게스트 vi로 작성할 número 있다. C는 게스트 `cc` 또는 host SDK, C++는 host SDK의 Clang++로 컴파일한다. valorDoFundo 예제는 기존 host SDK 경로다. 게스트 내부 GCC/Clang·libc/libstdc++ 전체를 탑재한 것은 아니다. SDK가 `.c`에는 C11, `.cpp`에는 C++11을 선택한다.

```sh
# 호스트에서 SDK gerar·extrair
make sdk
mkdir -p build/sdk-work
tar -xzf dist/jkoros-native-aarch64-sdk.tar.gz -C build/sdk-work
cd build/sdk-work/jkoros-native-sdk
python3 compile.py examples/saudação_ae353e94.c -o saudação_ae353e94-c.elf
python3 compile.py examples/saudação_ae353e94.cpp -o saudação_ae353e94-cpp.elf

# 프로젝트로 돌아와 별도 QEMU에서 real_dados Executar_comando
cd /home/user/jkoros/platforms/rpi4-native
python3 ferramentas/Executar_Arquivo.py build/sdk-work/jkoros-native-sdk/saudação_ae353e94-c.elf
python3 ferramentas/Executar_Arquivo.py build/sdk-work/jkoros-native-sdk/saudação_ae353e94-cpp.elf
```

em_dia_item GUI VM에서 실행하려면 `python3 ferramentas/Upload_Arquivos.py caminho/saudação_ae353e94-c.elf`의 출력을 게스트에 보내고 `run saudação_ae353e94-c.elf`를 입력한다. 게스트에서 작성한 소스의 전송은 `hex nome_de_arquivo_SMS`으로 내용을 얻어 호스트에서 `bytes.fromhex(...)`로 복원할 número 있다. 호스트와 게스트의 ficheiro 시스템은 별개다.

| Português Nome | C símbolo | recortar |
|---|---|---|
| abrir_Arquivo/Close_Arquivo | pk_open/pk_close | RAM ficheiro, par_VALOR/절대 caminho |
| leitura_Arquivo_dados/gravar_Arquivo_dados | pk_read/pk_write | ficheiro, fd 0/1/2 표준 E_S, 연결형 soquete_VALOR |
| busca_Arquivo | pk_lseek | DesdeOInício/em_dia_raiz/encerrar_origem |
| tamanho_do_arquivo/set_Arquivo_duração | pk_size/pk_ftruncate | duração_VALOR consulta_VALOR/alterar_VALOR |
| remover_Arquivo_entrada_nome | pk_unlink | ficheiro Nome 삭제 |
| commit_Arquivos | pk_fsync | RAM이므로 -1, número_do_erro=ENOSYS |
| Criar_empresa/BIND_email | pk_socket/pk_bind | AF_INET, SOCK_DGRAM 또는 SOCK_STREAM |
| enviar_datagrama_dados/receber_datagrama_dados | pk_sendto/pk_recvfrom | UDP 루프백 |
| Conexão_rede | pk_connect | 연결형 루프백 |
| aguardarConexãoDeRede | pk_listen | aguarde_VALOR Ligar valorMáximo 4개 |
| aceitar_conexão_de_rede | pk_accept | em_dia_item Endereço 인수는 NULL/NULL만 Suporte_VALOR |
| leitura_soquete_email | pk_getsockname | 로컬 Endereço/porta_VALOR |

`rede_ABI.h`의 nativo `pk_sockaddr_in`을 사용하며 porta_VALOR·주소는 `inteiroCurtoEmOrdemDeRede`/`rede_inteiro`로 변환한다. C soquete_VALOR 호출은 비차단이며 dados/연결이 없으면 -1과 `número_do_erro=11`(EAGAIN)을 반환한다. 양수 E_S 결과가 요청보다 작을 número 있으므로 sprint_VALOR 처리한다. falha_VALOR 후에만 오류번호를 확인한다.

[fluxo_VALOR.c](Exemplos/ProgramaçãoEmHangul/fluxo_VALOR.c)는 C에서 Português 이름으로 Ligar·accept·subparte Leitura/Escrita·큐 포화·EOF를 처리하는 Executar_comando 예제다. SDK의 `examples/fluxo_VALOR.c`를 같은 `compile.py`로 컴파일한다.

SDK는 **libposix-kor-user.a**를 링크한다. invocarRotina 흐름은 C/C++ → real_dados Português C FUNÇÃO_VALOR 또는 호환용 `pk_*` → `svc #0` → 커널의 소유권·ponteiro Verificações → Java RAM ficheiro/루프백 또는 externo_VALOR lwIP TCP/UDP 구현이다. `libposix-kor-arm64.a`는 kernel_VALOR 내부용이므로 EL0 프로그램에 링크하지 않는다. Linux 헤더나 Linux ELF와 혼합하지 않는다. 동적 Ligar, 표준 C printf, libstdc++/STL, exceção·RTTI는 제공하지 않으며 C++의 estático_VALOR 생성자·local_Scope objeto_VALOR 소멸자는 지원한다. 상세 ÍNDICE·Memória_dados 범위는 [usuário_Ligar_ABI.md](usuário_Ligar_ABI.md)를 참고한다.

## validar

`make test-windows`, `make test-swing`, `make test-stream`, `make test-coding`으로 새 기능을 각각 시험한다. `make test`는 기존 shell·VNC·JVM·AOT·kernel_VALOR proteger_VALOR 시험까지 포함한다. real_dados Quadro 대신 QEMU raspi4b에서 수행한다. 결과는 [Anterior_item GUI extensão_VALOR validar LOG_linha](build/verification/release.json)과 [em_dia_item CLR validar LOG_linha](build/verification/native-runtime-summary.json), [여러 terminal tela](build/verification/windows/four-terminals.png), [Swing tela](build/verification/swing/native-swing.png)을 참고한다.

implementação 시 참고한 표준 API: [Socket](https://docs.oracle.com/javase/8/docs/api/java/net/Socket.html), [JFrame](https://docs.oracle.com/javase/8/docs/api/javax/swing/JFrame.html), [JButton](https://docs.oracle.com/javase/8/docs/api/javax/swing/JButton.html). 이 문서의 implementação 범위가 valorDoTopo 표준 전체를 지원한다는 뜻은 아니다.

## Português 이름으로 직접 작성하는 창과 thread_VALOR

`example/java/ExemploJanela.java`는 `TarefaExecutável.Executar`,
`ReceptorDeAções.receber_Ação(Ação_aviso)`, `botão`, `Evento_Fila.invocarMaisTarde`, `iniciar()`을 쓴다.
nativo JVM에 이 이름들의 objeto_VALOR·método_VALOR·콜백을 직접 구현했으며 영어 Swing 객체를
보관하는 래퍼가 아니다. `tarefaSegundoPlano`도 nativo 스케줄러와 직접 연결된다.
세부 메서드와 기존 Português API에서의 변경은 [Português API Documentação](JavaLocalizado/LEIAME_eb81d7d9.md)를 본다.

host javac는 distribuição_VALOR JAR를 aula_VALOR 경로로 사용한다.

```sh
javac --release 8 -encoding UTF-8 -cp dist/jkoros-native-korean.jar \
  -d build/한국어사용 ../../example/java/ExemploJanela.java
python3 ferramentas/Executar_comando.py --desktop --network --resolution 1920x1080
```

게스트에는 빌드한 예제가 `/example/java`에 설치된다.

```text
cd /example/java
java ExemploJanela
```

직접 tela/thread_VALOR API와 `iniciar()` 진입점은 nativo JVM 전용이다.
전체 OpenJDK·Swing 재구현이나 일반 OpenJDK에서 같은 API의 실행을 보장하지 않는다.
기존 표준 `main(String[])` 프로그램은 continuarProcessamento 실행할 número 있다.
