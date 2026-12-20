# Português Java auxiliar_VALOR biblioteca

OpenJDK 11 이상과 함께 쓰는 프로젝트 proprietário_VALOR API다. 표준 Java biblioteca 전체의 번역판을 뜻하지 않는다. 기존 Java API·키워드·exceção·자료형은 그대로 함께 쓴다.

전체 22개 auxiliar_VALOR 메서드의 argumentos·valorDevolvido·제약, SO 안의 사용법, Python·C++ invocarRotina 방법은 **[Português biblioteca usuário_guia](usuário_guia.md)**에 정리했다. [Python invocarRotina Exemplos](Exemplos/OutrasLínguas/PYTHON_Chamadas.py)와 [C++ JNI invocarRotina Exemplos](Exemplos/OutrasLínguas/ChamadasJava.cpp)도 제공한다.

`make`로 `build/JavaLocalizado.jar`를 만든다. `javac -encoding UTF-8 -cp build/JavaLocalizado.jar Exemplos/saudação_ae353e94.java`로 예제를 컴파일한다. 실행은 `java -cp build/JavaLocalizado.jar:Exemplos saudação_ae353e94`terceiroOperando.

`saudação_ae353e94` 예제는 그래픽 화면이 없으면 ficheiro·Caracteres·스레드 결과와 안내만 출력한다. Swing 창은 그래픽 세션에서 실행해야 한다. QEMU에서는 [그래픽 Executar_comando LEIAME_eb81d7d9](../platforms/rpi4/README.md)의 `make run`으로 부팅한 BACK_VALOR VNC 데스크톱의 터미널을 사용한다.

| aula_VALOR | 제공 기능 |
|---|---|
| ficheiro | UTF-8 텍스트·byte_VALOR Leitura/Escrita, 디렉터리·entrada_Lista_f07b3200 |
| Caracteres | UTF-8 CONVERTER_VALOR, NFC normalizar_VALOR, valor_do_código 포인트 número, 언어별 palavraLéxica limite_VALOR |
| comunicação | HTTP(S) solicitação, 제한시간을 가진 TCP Ligar |
| Tarefas | 스레드 iniciar·합류·aguarde_VALOR, Tarefas app_Launcher |
| tela | Swing 이벤트 처리와 Janela gerar |
| workspace | códigoFonte Editar_VALOR·compilar_fonte·Executar_comando·Executar_comando ficheiro gerar tela |

`char`는 UTF-16 valor_do_código 단위이므로 이모지 등을 한 글자로 처리할 때 valor_do_código 포인트 또는 Caracteres limite_VALOR API를 사용한다. 파일은 UTF-8로 저장한다. OpenJDK의 모든 Java2D/fonte_VALOR/입력기 조합을 각각 검증한 것은 아니다.

이름은 em_dia_item 의미가 분명한 Português 용례를 사용했다. 개별 명칭의 역사적 어원 검토를 완료했다고 주장하지 않는다. recurso_VALOR 종료와 exceção 처리는 표준 API의 계약을 따른다.
