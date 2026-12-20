# Galego Java 도우미 biblioteca

OpenJDK 11 이상과 함께 쓰는 프로젝트 propietario_VALOR API다. 표준 Java biblioteca 전체의 번역판을 뜻하지 않는다. 기존 Java API·키워드·excepción·자료형은 그대로 함께 쓴다.

전체 22개 도우미 메서드의 Argumentos·반환값·제약, sistema_operativo 안의 사용법, Python·C++ 호출 방법은 **[Galego biblioteca usuario_guía](usuario_guía.md)**에 정리했다. [Python 호출 exemplo](exemplo/다른언어/PYTHON_Chamadas.py)와 [C++ JNI 호출 exemplo](exemplo/다른언어/자바호출.cpp)도 제공한다.

`make`로 `build/한국어자바.jar`를 만든다. `javac -encoding UTF-8 -cp build/한국어자바.jar exemplo/인사.java`로 예제를 컴파일한다. 실행은 `java -cp build/한국어자바.jar:exemplo 인사`다.

`인사` 예제는 그래픽 화면이 없으면 Ficheiro·문자·스레드 결과와 안내만 출력한다. Swing 창은 그래픽 세션에서 실행해야 한다. QEMU에서는 [그래픽 executar_comando Léame_eb81d7d9](../platforms/rpi4/README.md)의 `make run`으로 부팅한 ATRÁS_VALOR VNC 데스크톱의 터미널을 사용한다.

| Clase_VALOR | 제공 기능 |
|---|---|
| Ficheiro | UTF-8 텍스트·byte_VALOR Lectura/Escritura, 디렉터리·introdución_Lista |
| 문자 | UTF-8 CONVERTER_VALOR, NFC organizar_VALOR, CÓDIGO_VALOR 포인트 수, 언어별 낱말 fronteira |
| comunicación | HTTP(S) solicitude, 제한시간을 가진 TCP Conectar |
| 작업 | 스레드 Executar_2·합류·agarda_VALOR, 작업 apl_iniciador |
| 화면 | Swing 이벤트 처리와 Xanela xerar |
| área_de_traballo | FONTE editar_VALOR·compilar_fonte·executar_comando·executar_comando Ficheiro xerar 화면 |

`char`는 UTF-16 CÓDIGO_VALOR 단위이므로 이모지 등을 한 글자로 처리할 때 CÓDIGO_VALOR 포인트 또는 문자 fronteira API를 사용한다. 파일은 UTF-8로 저장한다. OpenJDK의 모든 Java2D/tipo_de_letra_VALOR/입력기 조합을 각각 검증한 것은 아니다.

이름은 ao_corrente_elemento 의미가 분명한 Galego 용례를 사용했다. 개별 명칭의 역사적 어원 검토를 완료했다고 주장하지 않는다. Recurso_VALOR 종료와 excepción 처리는 표준 API의 계약을 따른다.
