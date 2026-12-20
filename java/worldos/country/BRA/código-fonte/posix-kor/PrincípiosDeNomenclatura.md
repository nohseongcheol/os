# Português Nomenclatura 원칙과 근거

이 문서의 새 이름은 jkoros 프로젝트의 선택이다. Português 전체나 특정 국가의 유일한 Idioma 철학을 대표한다고 주장하지 않는다. 기존에 분명한 용어는 유지하고, 모호한 음역이나 여러 의미가 섞인 이름은 em_dia_item 코드의 동작을 중심으로 고친다. 다른 언어판은 meta 언어와 용례를 별도로 검토해야 한다.

함수는 대상과 동작을 결합한다. `leitura_Arquivo_dados`, `busca_Arquivo`, `BIND_email`처럼 무엇에 무엇을 하는지 이름에서 읽히게 한다. 변수는 값의 역할과 단위를 나타내도록 `Arquivo_descritor`, `byte_CONT_NÚM`, `limiteDeRecepçãoEmMilissegundos`, `geração_número`로 쓴다. 구동기는 장치를 움직이는 implementação, 처리기는 특정 입력을 처리하는 구현으로 구분한다.

어원은 설계 개념을 이해하는 근거로 사용한다. 역사적 은유를 그대로 번역해서 em_dia_item 동작을 흐리게 만들지 않는다. 확인되지 않은 고어·최초 uso_VALOR 시점은 만들어 넣지 않는다. 아래의 Português 표현이 해당 시기의 real_dados 번역어였다는 의미도 아니다.

| 개념 | 선택한 Nome | 의미와 역사적 근거 |
|---|---|---|
| file descriptor | Arquivo_descritor | 열린 대상을 가리키는 inteiro conta_VALOR. estado_inicial UNIX 문헌도 open/create가 돌려주는 서술자로 시스템 표의 E_S 위치를 찾는 구조를 설명한다. Nome cadeia_VALOR·ficheiro 본체·열린 ficheiro 상태를 구분한다. |
| open file description | 열린 ficheiro descritor_VALOR | Abrir 설정과 em_dia_item 위치를 담는 공유 Estado_VALOR. descritor_entrada 자체와 구별하는 POSIX의 정의를 따른다. |
| unlink | remover_Arquivo_entrada_nome | ficheiro Conteúdo_VALOR 즉시 폐기가 아닌 Nome Ligar remover_entrada. 열린 참조가 남으면 내용이 살아 있는 의미를 반영한다. |
| seek / offset | busca_Arquivo / DESLOC_VALOR | 읽고 쓰는 위치를 기준점에서 이동한다. 수색·탐색이라는 일반어보다 해당 함수의 em_dia_item 역할을 표현한다. |
| socket | soquete_empresa | 통신이 드나드는 논리적 encerrar_ponto. 1971년 RFC 147도 전송의 partida·chegada 식별자로 socket을 설명했다. 당시 32비트·짝홀 구분을 현대 API에 그대로 적용하지 않는다. |
| network port | número_da_porta | 인터넷 Endereço 안에서 comunicação 상대를 구분하는 ÍNDICE. RFC 768의 partida/chegada hardware_porta 정의를 반영하며 CPU E_S 주소와 구별한다. |
| datagram | 자료전문 | 경계를 가진 하나의 메시지. RFC 768의 datagram 방식과 UDP duração_VALOR 필드가 가리키는 단위를 드러낸다. |
| driver | 구동기 | celular_VALOR 초기화와 송수신 명령을 수행하는 valor_do_código. RTL8139 implementação 이름은 망장치구동기다. |
| RAM file | Memória_sistema_de_arquivos | Executar_comando 중 자료가 주기억에 놓이는 arquitetura. dispositivo_de_armazenamento 보존 계층과 역할을 구분한다. |
| snapshot / generation | cópiaPreservada / geração_número | sincronizar 시점의 ficheiro 표와 dados 전체 및 그 ordem_VALOR. 단순한 백업 estáConcluído 표식과 real_dados 본문을 구분한다. |
| stream | ficheiro entrada_VALOR/saídaTexto fluxo_VALOR | 바이트를 순서대로 읽고 쓰는 Acção. 표준 Java 클래스의 이름은 호환성을 위해 FileInputStream/FileOutputStream으로 유지한다. |

표의 UNIX 역사 서술은 [Ritchie·Thompson의 UNIX 논문 재록본](https://cm-bell-labs.github.io/who/dmr/cacm.html)에 근거한다. 열린 Estado_VALOR·posição·삭제의 의미는 POSIX의 [open](https://pubs.opengroup.org/onlinepubs/9799919799/functions/open.html), [dup](https://pubs.opengroup.org/onlinepubs/9799919799/functions/dup.html), [lseek](https://pubs.opengroup.org/onlinepubs/9799919799/functions/lseek.html), [unlink](https://pubs.opengroup.org/onlinepubs/000095399/functions/unlink.html)를 참고했다. comunicação 용어의 역사와 em_dia_item 규약은 [RFC 147](https://www.rfc-editor.org/info/rfc147/)과 [RFC 768](https://www.rfc-editor.org/info/rfc768/)을 참고했다.

표준 이름을 번역된 심벌로 강제로 바꾸면 기존 프로그램과 도구가 연결되지 않는다. 따라서 POSIX/C의 공개 심벌, Java 표준 aula_VALOR·método_VALOR, ELF/x86 ABI, hardware_VALOR 레지스터 명칭과 `Makefile` 같은 ferramentas ponto_de_entrada_VALOR 파일은 유지한다. Português API는 같은 동작의 별칭이다. `leitura_hardware_porta` 같은 프로젝트 내부 식별자는 E_S byte_VALOR 접근으로 뜻을 좁혀 real_dados 코드와 네이티브 연결표까지 함께 바꿨다. real_dados 적용 목록은 [CorrespondênciaDeTermos.tsv](CorrespondênciaDeTermos.tsv)에 있다.
