# 전체 Suporte_VALOR 요청의 em_dia_item Estado_VALOR

solicitação 전체는 아직 완료되지 않았다. em_dia_item ISO는 nativo Java AOT 커널과 제한형 JVM을 유지한다. 이번 확장에서는 real_dados C POSIX 일부 기능, Português API/códigoFonte Nome, IDE ficheiro 보존, 게스트 Java ficheiro 흐름을 구현하고 시험했다. [구현과 limiteDaRegião](../posix-kor/LEIAME_eb81d7d9.md)를 기준으로 판단한다.

| solicitação 분야 | em_dia_item Executar_comando 가능한 recortar | 전체 지원에 필요한 Tarefas |
|---|---|---|
| Java compilar_fonte·Executar_comando | 게스트 제한형 javac/JVM, estático_VALOR 단일 클래스와 일부 표준 objeto_VALOR | 일반 objeto_VALOR·aula_VALOR Ligar·exceção·GC·스레드, 완전한 javac와 표준 aula_VALOR biblioteca |
| ficheiro | POSIX descritor_entrada, Java 단일 byte_VALOR ficheiro fluxo_VALOR, 전용 Mídia_VALOR 보존 | 일반 java.io/nio, 디렉터리·Permissão_VALOR·bloquear_VALOR·일반 sistema_de_arquivos·extensão_VALOR 가능한 capacidade_VALOR |
| 네트워크 | AOT Java와 POSIX C의 IPv4 UDP host 왕복 | 게스트 java.net, TCP·DNS·DHCP·IPv6·HTTP·TLS, Acrescentar_entrada NIC |
| GUI·Swing | VGA Caracteres EntradaSaídaDoTerminal | 프레임버퍼·entrada_VALOR Evento·fonte_VALOR·Janela SO_VALOR, AWT 네이티브 연결과 Swing Executar_comando RotinasDeBase |
| POSIX | 문서화한 ficheiro·EntradaSaídaDoTerminal·UDP subparte | Processo_VALOR·exec/fork·스레드·시그널·valor_temporal·mmap·poll·파이프 등과 적합성 validar |
| 언어별 Nome | Português 46개 mapeamento_VALOR entrada_VALOR_962f286b, real_dados C/Java/ficheiro Nome 적용 | meta Idioma commit_VALOR, 언어별 용례·역사 근거와 해당 códigoFonte·도구의 validar |

nativo 커널을 유지하면 valorDoTopo RotinasDeBase 기능과 런타임 이식을 순차적으로 구현해야 한다. Linux RotinasDeBase Executar_comando 환경을 추가하는 방식은 별도의 kernel_VALOR·루트 sistema_de_arquivos·OpenJDK·그래픽 servidor_VALOR·영구 Store_VALOR 구성을 가진 Executar_comando 경로가 된다. 후자는 기존 nativo 커널에 OpenJDK가 이식되었다고 표시해서는 안 된다.

Executar_comando 기반과 Acrescentar_entrada meta 언어는 사용자에게 확인을 요청했으며 아직 답변을 받지 못했다. 그 결정 없이 기존 커널을 Linux로 교체하거나 여러 국가의 번역을 임의로 만들지 않았다. em_dia_item 원문과 testes 결과를 후속 구현의 출발점으로 보존한다.
