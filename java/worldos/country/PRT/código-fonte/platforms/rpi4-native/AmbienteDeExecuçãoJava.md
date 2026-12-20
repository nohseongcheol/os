# nativo ARM64 JVM 0.4와 Português biblioteca

Português comunicação·exceção 사용법은 [Português Java API](JavaLocalizado/LEIAME_eb81d7d9.md), FUNÇÃO_VALOR·variável_VALOR·ficheiro 이름의 변경과 어원 근거는 [Nomenclatura LEIAME_eb81d7d9](Nomenclatura/LEIAME_eb81d7d9.md)를 참고한다.

JAR Executar_comando, externo_VALOR IPv4 TCP/UDP, 별도 estático_VALOR 부분집합 `jaot`와 게스트 C 컴파일은 [FTP·C·JAR·AOT 매뉴얼](TransferênciaDeFicheirosECompilação.md)에 설명한다. valorDoFundo objeto_VALOR·Thread·Swing은 JVM 경로의 기능이며 AOT Suporte_VALOR 범위와 같지 않다.

이 구현은 **Linux 없이 부팅한 Java AOT 커널의 EL0에서 Executar_comando**한다. JDK/JRE의 거의 모든 기능을 제공하는 단계는 아직 아니다. HotSpot·OpenJDK aula_VALOR biblioteca 전체를 이식하거나 Java SE 인증/TCK를 통과한 구현도 아니다. 이번 확장은 단일 aula_VALOR·estático_VALOR método_VALOR 중심이던 실행기를 objeto_VALOR·biblioteca Executar_comando 기반으로 넓힌 것이다.

## 실행과 compilar_fonte

```sh
cd /home/user/jkoros/platforms/rpi4-native
make build
# nativo kernel_VALOR 안에서 fonte_árvore compilar_fonte → class Executar_comando, Português API invocarRotina
python3 ferramentas/Executar_Arquivo.py testes/Java/FonteEmHangul.java

# objeto_VALOR·exceção 등은 host JDK로 Java 8 class를 만든 estadoPosterior nativo 커널에서 Executar_comando
mkdir -p build/my-java
javac --release 8 -encoding UTF-8 -cp dist/jkoros-native-korean.jar \
  -d build/my-java testes/Java/testarHangul.java
python3 ferramentas/Executar_Arquivo.py build/my-java/testarHangul.class

# 의존 class 파일은 --include로 함께 Transferir_VALOR
javac --release 8 -encoding UTF-8 -d build/my-java testes/Java/testarObjetos.java
python3 ferramentas/Executar_Arquivo.py build/my-java/testarObjetos.class \
  --include build/my-java/Tela_de_fundo_VALOR.class --include build/my-java/branch_VALOR.class \
  --include build/my-java/podeCalcular.class

make test-jvm
```

`--include DIR`는 그 디렉터리의 class 파일을 재귀적으로 읽어 `패키지.aula_VALOR.class`라는 RAM ficheiro 이름으로 전송한다. 주 클래스도 패키지가 있다면 `--class-name 패키지.aula_VALOR`를 지정한다. 셸에서는 해당 이름으로 업로드하고 `java 패키지.aula_VALOR`로 실행한다. JVM 0.4는 Main-Class가 있는 16 KiB 이하 JAR도 `java -jar ficheiro.jar`로 실행한다. JAR 모드에서는 JAR 내부 클래스와 내장 Português 클래스만 찾는다. distribuição_VALOR Português biblioteca JAR는 host javac의 classpath로 사용하며, 같은 클래스가 espaço_do_utilizador JVM ELF에도 Leitura 전용 자료로 포함된다. 일반 class 모드에서는 사용자가 같은 이름으로 올린 RAM class를 먼저 읽는다.

게스트 `javac`는 여전히 estático_VALOR método_VALOR, int/boolean/char/String, doença·sprint_VALOR, cadeia_VALOR combinarValores, 일부 ficheiro 스트림 등의 **nativo 부분집합 compilador**terceiroOperando. objeto_VALOR declaração·상속·try/catch·Thread uso_VALOR 소스를 게스트 javac가 compilarTudo 컴파일하는 것은 아니다. valorDoTopo 기능은 `javac --release 8`로 만든 class를 nativo JVM에서 실행한다. Português API 중 saídaTexto·Caracteres 스칼라 FUNÇÃO_VALOR·ficheiro Leitura/쓰기는 게스트 컴파일러에도 연결했다. 다음처럼 전체 이름으로 호출한다.

```java
public class saudação_ae353e94 {
    public static void main(String[] argumentos) throws Exception {
        Português.nativo.saídaTexto.gravar_linha("안녕하세요😀");
        Português.nativo.saídaTexto.gravar_número(Português.nativo.Caracteres.ponto_de_código_CONT_NÚM("textoEmHangul😀"));
        Português.nativo.ficheiro.Escrita("saudação_ae353e94.txt", "textoEmHangul ficheiro😀");
        Português.nativo.saídaTexto.gravar_linha(Português.nativo.ficheiro.Leitura("saudação_ae353e94.txt"));
    }
}
```

## nativo JVM에서 구현한 recortar

| região_VALOR | 제공 recortar |
|---|---|
| aula_VALOR | class 버전 45…52, 여러 aula_VALOR 로딩, 인스턴스/estático_VALOR valor_do_campo, 생성자, 상속, 가상 invocarRotina, 인터페이스 invocarRotina, estático_VALOR inicializar |
| VALOR·comando | 32비트 int 계열, boolean/byte/char/short, Referência, 1차원 MATRIZ_VALOR, branch·switch·wide, instanceof/checkcast, category-1 operando_pilha comando |
| exceção | 지원하는 표준 exceção gerar·throw·catch·finally, método_VALOR 경계를 넘는 Avançar_VALOR, getMessage; valorDoFundo valorLimite Referência |
| Memória_dados | 비이동 mark/sweep GC, 빈 região_VALOR 병합, operando_pilha·estático_VALOR valor_do_campo·컬렉션·thread_VALOR·모니터·cadeia_VALOR 상수의 Referência reter_VALOR |
| cadeia_VALOR | UTF-16, length/charAt/equals/isEmpty/substring/concat/hashCode/toString, String.valueOf(int), StringBuilder의 valor_padrão gerar·append(int/boolean/char/String)·toString |
| número | Integer.parseInt/valueOf/intValue/toString, 작은 Integer 캐시, Math.abs/min/max(int) |
| 표준 saídaTexto | System.out/err, PrintStream.print/println의 int/boolean/char/String 및 빈 println |
| MATRIZ_VALOR | int/byte/boolean/char/short/Referência MATRIZ_VALOR, duração_VALOR·recortar Verificações, Referência MATRIZ_VALOR item_elemento TIPO_VALOR Verificações, System.arraycopy의 háSobreposição/recortar/item_elemento TIPO_VALOR Verificações |
| ficheiro | FileInputStream(String), FileOutputStream(String[,boolean]); read()/read(byte[][,offset,len]), write(int)/write(byte[][,offset,len]), close, saídaTexto flush. EOF는 -1 |
| 컬렉션 | ArrayList/List: add(E), get, set, remove(int), size, isEmpty, clear. HashMap/Map: put/get/remove/containsKey/size/isEmpty/clear |
| thread_VALOR | Thread(), Thread(Runnable), Thread 상속, start/join/isAlive/currentThread/yield; synchronized método_VALOR·블록의 재진입·경합·exceção 시 lançar_Armazenamento |
| UDP | DatagramSocket의 valor_padrão/hardware_porta 생성자, send/receive/close/getLocalPort/setSoTimeout; DatagramPacket의 byte[]/duração_VALOR gerar 및 Endereço·hardware_porta declarações gerar, getData/getLength/getAddress/getPort/setLength |
| Endereço | InetAddress.getByName은 localhost/dígito_VALOR IPv4 (DNS nãoSuportado), getLoopbackAddress/getHostAddress |
| desenho_VALOR | Português tela API가 EL0 SVC를 통해 프레임버퍼에 사각형을 desenho_VALOR; recortar Verificações |

컬렉션은 지정한 메서드만 제공하며 iterator/stream/alinhar_VALOR·espaço_do_utilizador Definição_VALOR equals/hashCode 콜백은 없다. 사전의 열쇠는 String/Integer/null 사용을 시험했다. UTF-16 valor_do_código 단위와 Unicode valor_do_código 포인트 수는 구분한다. textoEmHangul entrada_VALOR composição_VALOR·normalizar_VALOR·아랍어 조판·GUI 다국어 글꼴은 이 cadeia_VALOR 지원과 별개다.

예외는 Throwable/Exception/RuntimeException, ArithmeticException, NullPointerException, IndexOutOfBoundsException/ArrayIndexOutOfBoundsException/StringIndexOutOfBoundsException, IllegalArgumentException/NumberFormatException/IllegalThreadStateException, IOException/FileNotFoundException, IllegalStateException, ClassCastException, NegativeArraySizeException, ArrayStoreException, UnknownHostException, SocketTimeoutException의 제한된 gerar·área_VALOR·처리를 제공한다. espaço_do_utilizador Definição_VALOR Throwable 상속, stack trace/cause/suppressed exceção, try-with-resources의 addSuppressed, 완전한 inicializar erro 포장은 아직 없다. 잡히지 않은 예외는 em_dia_item 전체 Java 실행을 실패로 끝낸다.

## Português API

독립 패키지 **`Português.nativo`**를 사용한다. Linux판 `Português.Java`primeiroOperando 요구하는 NIO/Swing/HTTP API를 nativo 커널에서 실행할 número 있다고 혼동하지 않도록 패키지를 나눴다. 이 라이브러리는 aula_VALOR Nome·método_VALOR·argumentos·valor_do_campo·ficheiro 이름에 한국어를 사용한다. 표준 Java aula_VALOR 이름은 호환성을 위해 보존한다.

| aula_VALOR | 공개 기능 | 이름의 의미 |
|---|---|---|
| saídaTexto | Escrita, gravar_linha, gravar_número | saídaTexto(出力): 내용을 바깥으로 valorExportado |
| Caracteres | duração_VALOR, textoDeIgualdade, colar_SMS, cortar_VALOR, analisar_inteiro/gravar_inteiro_VALOR, ponto_de_código_CONT_NÚM, codificar/descriptografar_dados | Caracteres(文字), Codificação_VALOR(符號): 글의 단위와 그 값을 바이트로 나타내는 regra_VALOR |
| ficheiro | Leitura/Escrita(String Nome), leitura_byte_VALOR/gravar_byte_VALOR | 널리 쓰는 espaço_do_utilizador 용어를 보존; RAM 자료의 Nome |
| entrada_Lista_f07b3200 | somarOperandos, Leitura, MUDAR_VALOR, apagar_entrada, Tamanho, TI_vazio_VALOR, limpar_Sumário | entrada_Lista_f07b3200(目錄): 순서가 있는 entrada_VALOR_962f286b 모음 |
| dicionário | inserirValor, PROCURAR_entrada, jáExiste, apagar_entrada, Tamanho, limpar_Sumário | dicionário(辭典): 찾는 말인 열쇠에 값을 mapeamento_VALOR |
| Tarefas | iniciar(TarefaExecutável), aguardarConclusão(tarefaSegundoPlano), LUCRO_Tarefa, estáVivo | Tarefas thread_VALOR: 한 app_f5044b9b 안의 Executar_comando fluxo_VALOR |
| comunicação | Abrir, enviar, receber, TEMPOLIMITE, Fechar | comunicação(通信), datagrama(電文), porta_VALOR: dados 교환·메시지·포트의 역할 |
| tela | retângulo, apagar_entrada | tela(畫面): real_dados 그림을 표시하는 면 |
| kernel_VALOR | milissegundos, retângulo | nativo JVM의 고정 native Ligar; 일반 JNI는 아님 |

이 명명은 em_dia_item 기능을 설명하는 용어 선택이다. 기존 한국어에 없던 역사적 어원을 만들어 주장하지 않는다. nome_de_arquivo_SMS·식별자는 UTF-8 소스로 보관한다. `Caracteres.descriptografar_dados`는 잘못된 UTF-8에 IllegalArgumentException을 던지며, `codificar`는 짝이 없는 서로게이트를 `?`로 바꾼다. `ficheiro.Leitura`는 엄격한 UTF-8 복호화를 적용한다. tela 색은 `빨강 | (초록 << 8) | (파랑 << 16)` 형식이다.

## Executar_comando 제한과 남은 Tarefas

- 동시에 적재하는 class valorMáximo 16개(Português aula_VALOR declarações), class당 16 KiB·constante_VALOR 풀 511항목, 전체 método_VALOR/valor_do_campo 각각 512개. método_VALOR valor_do_código 8 KiB, local_Scope variável_VALOR·피연산자 operando_pilha 각각 128슬롯, argumentos valorMáximo 16개(this declarações).
- VM 가닥은 main declarações **실행당 valorMáximo 4개**, 가닥당 invocarRotina valorDaProfundidade 32. 100개 명령마다 Executar_comando 대상을 바꾼다. 네이티브 invocarRotina 도중에는 전환하지 않는다. pthread/SMP/OS 스레드가 아니며 Thread.sleep/interrupt/daemon/우선순위, Object.wait/notify, java.util.concurrent는 없다.
- objeto_VALOR 힙은 32768개의 32비트 슬롯이다. 런타임의 AOT 배열은 real_dados 메모리에서 64비트 슬롯을 사용한다. GC가 있어도 대형 ficheiro·대형 cadeia_VALOR·객체가 이 제한을 넘을 número 있다.
- 실행은 50만 instruçõesBytecode comando 및 커널의 약 2초 EL0 기한으로 제한된다. Swing의 entrada_VALOR 대기는 기한을 갱신하고 Janela mudar_MODO 시 중단·재개한다. 일반 servidor_VALOR·계산의 무제한 실행은 아직 없다. nãoSuportado comando·recurso_VALOR 부족은 명시적인 오류로 종료한다.
- RAM ficheiro valorMáximo 64개, 파일당 16384바이트, caminho UTF-8 63바이트. RAM 디렉터리와 par_VALOR/절대 경로를 제공하며 영속 저장은 아직 없다. 내장 Português class는 RAM ficheiro 슬롯을 소비하지 않는다. 셸의 `cd`로 정한 em_dia_item 경로에서 fonte_árvore·aula_VALOR·dados 파일을 읽는다.
- UDP는 Java 루프백 및 lwIP/SLIP를 통한 externo_VALOR IPv4를 제공한다. real_dados GENET/Wi-Fi/DNS/TLS/HTTP 전체는 없다. datagrama 512바이트, soquete_VALOR 8개, 소켓당 큐 4개. receive는 VM 가닥을 양보하며 대기하고 setSoTimeout을 적용하지만 전체 Executar_comando 기한은 여전히 적용된다.
- long/float/double, invokedynamic/람다, enum/annotation, 다차원 MATRIZ_VALOR, 완전한 MATRIZ_VALOR 공변성·인터페이스 camada_VALOR Verificações, Reflection/JNI/JIT, NIO/ZIP API/Charset 전체, 보안/Criptografar_dados/국제화 전체, 전체 AWT/Swing/JavaFX는 미지원이다. Swing의 별도 Suporte_VALOR 부분집합은 valorDoFundo 및 desenvolvimento 매뉴얼을 참고한다. aula_VALOR ficheiro 전체 검증기·acesso_entrada Permissão_VALOR/보호된 멤버 검사는 아직 완전하지 않다. 손상된 입력은 EL0 proteger_VALOR limite_VALOR 내에서 종료되도록 한다.

전체 OpenJDK를 목표로 하려면 다음은 별도의 주요 implementação 단계다: 완전한 JVM VALOR/validar/aula_VALOR 로더와 exceção 모델 → 영속 VFS·mmap·Relógio·원자 cirurgia_VALOR·real_dados 스레드/sincronizar ABI → OpenJDK java.base 및 native biblioteca AdaptaçãoÀPlataforma → celular_VALOR 네트워크·TCP/IP → Janela 시스템/fonte_VALOR/입력기·java.desktop → Java SE 호환성 testes. em_dia_item nativo JVM의 일부 메서드를 더하는 것으로 이 작업이 완료되지는 않는다.

## validar

`ferramentas/teste_JVM.py`는 같은 Java 8 class 파일의 출력을 host OpenJDK `-Xverify:all`과 QEMU raspi4b nativo 커널에서 비교한다. objeto_VALOR/상속/인터페이스·switch·MATRIZ_VALOR, exceção/finally, 컬렉션/GC, Thread/bloquear_VALOR, Português UTF-8/ficheiro/컬렉션, real_dados UDP 루프백/valor_temporal 초과, 게스트 textoEmHangul fonte_árvore compilar_fonte, MATRIZ_VALOR TIPO_VALOR/copiar_VALOR/ficheiro limite_VALOR·textoEmHangul 패키지의 9개 비교 시험과 잘못된 class 버전/잘린 ficheiro rejeitar_VALOR 시험을 실행한다. UDP ação_raiz 실행에는 host 루프백 soquete_VALOR 권한이 필요하다.

`ferramentas/testarArranque.py`는 kernel_VALOR proteger_VALOR/회귀 시험과 별도로 Português Java tela API가 real_dados 픽셀을 그렸는지도 QMP tela 캡처로 검사한다. 보고서는 `build/verification/jvm/report.json`, `build/verification/report.json`이며 시험한 kernel8.img의 SHA-256을 기록한다. real_dados Pi4 hardware_VALOR arranque_da_máquina 시험과 전체 JDK 호환성 testes 결과는 아니다.


## JVM 0.3: 네트워크와 GUI extensão_VALOR

`Socket`/`ServerSocket` gerar·Ligar·accept·양방향 InputStream/OutputStream·close·EOF·valor_temporal 제한과 UTF-8 `String.getBytes`를 추가했다. JVM 0.4에서는 externo_VALOR dígito_VALOR IPv4 TCP도 lwIP/SLIP에 연결했다. 연결형 encerrar_ponto 16개, Java 루프백 버퍼 1024바이트, externo_VALOR TCP 버퍼 4096바이트다. DNS·TLS는 없다.

`JFrame`, `JPanel`, `JLabel`, `JButton`, `JTextField`, `ActionListener`, `ActionEvent`, `SwingUtilities.invokeLater`의 문서화한 부분집합을 네이티브 GUI에 연결했다. `setLayout(null)`과 명시적 좌표를 사용한다. 전체 OpenJDK Swing 또는 Java SE 호환 구현은 아니다. interativo 이벤트 대기는 Executar_comando 기한을 갱신하고 terminal mudar_MODO 시 프로세스 상태를 Store_VALOR·복원한다. 이벤트 콜백 자체는 기존 instruçõesBytecode/CPU 기한을 따른다.

Português `Janela`, `elemento_de_ecrã`, `conexão_transporte` 클래스를 distribuição_VALOR JAR와 nativo JVM 내장 자원에 추가했다. 상세 método_VALOR·valorLimite·fonte_árvore·업로드 방법: [textoEmHangul desenvolvimento 매뉴얼](GuiaDeDesenvolvimento.md).

## Português 객체의 직접 Executar_comando

`Janela`, `Etiqueta`, `campo_de_texto`, `botão`, `Evento_Fila`, `Ação_aviso`, `tarefaSegundoPlano`은
표준 GUI/Thread 객체를 보관하는 래퍼가 아니다. nativo JVM의 objeto_VALOR gerar,
formato_VALOR Verificações, tela invocarRotina, Evento 큐, thread_VALOR 스케줄러에 Português 계약을 직접 구현했다.
표준 `javax.swing`·`Thread` 코드의 Executar_comando 경로도 유지한다.
Português 단추와 표준 JButton은 서로 다른 형식이며, 해당 instanceof 검사도 검증한다.

nativo 실행기의 Português 진입점은 `public static void iniciar()`이다.
표준 `main(String[])`도 지원하며 valorDois terceiroOperando 있으면 Português 진입점을 우선한다.
명령행 인수는 `ArgumentosDeExecução.item_CONT_NÚM()`와 `ArgumentosDeExecução.texto(índiceOrdinal)`으로 읽는다.
`example/java`의 다섯 예제는 이 규약을 사용한다. estático_VALOR ficheiro 예제는 게스트
javac로도 컴파일하며, GUI/thread_VALOR 소스는 host `javac --release 8`을 사용한다.
직접 GUI/thread_VALOR API는 nativo JVM 전용이다. 기존 OpenJDK 비교 시험과 별도로
Português 가닥의 Executar_comando·aguarde_VALOR·중복 iniciar rejeitar_VALOR, GUI Evento origem_VALOR·ÍNDICE·콜백을 검사한다.
전체 JDK 번역이나 모든 API의 jaot 지원을 뜻하지 않는다.

método_VALOR 이름은 바이트코드에서도 유지된다. 이름과 참조를 같이 수정하면
Português 클래스도 실행되지만, cadeia_VALOR 리터럴·표준 biblioteca 재정의·native
Ligar·진입점은 각각 컴파일러와 실행기의 계약을 맞춰야 한다.
[상세 계약과 Exemplos](JavaLocalizado/LEIAME_eb81d7d9.md)를 참고한다.

## terminal subparte renovar

mover_VALOR·Tamanho 변경은 새 Janela 영역과 Anterior_item 자리에서 드러난 띠만 합성한다.
1920×32 pixel(240 KiB)의 valorTemporário 그림에서 배경·겹친 Janela·caractere_VALOR·GUI를 먼저
완성하고, em_dia_item mostrar_VALOR 메모리와 비교하여 달라진 화소만 기록한다.
32줄보다 큰 영역은 여러 띠로 처리하므로 전체 프레임을 원자적으로
교체하거나 수직 동기에 맞추는 방식은 아니다. 전체 배경을 먼저 지우는
중간 화면은 표시하지 않는다. 좌표가 같으면 repetir_VALOR 그리지 않는다.

`make test-redraw`는 real_dados C Paint_tela 코드를 호스트의 Memória_dados 화면에 연결해
mover_VALOR 80회·Tamanho alterar_VALOR 40회·겹친 Janela 4개를 전체 합성 결과와 pixel 단위로 대조한다.
região_VALOR 밖 espaço_do_utilizador desenho_VALOR, 동일 pixel 무기록, ponteiro 밑그림, real_dados tela linha_de_entrada 간격을
검사한다. 이 시험의 시간은 host CPU 측정이며 Pi 4/QEMU 속도로 해석하지 않는다.
`make test-resize`는 QEMU/VNC의 640×480 및 1920×1080에서 ladoEsquerdo valorDoCanto arrastar_VALOR,
textoEmHangul entrada_VALOR·vi 미저장 Conteúdo_VALOR·독립 Janela 크기를 검사한다.
