# 자체 커널의 GUI 터미널과 shell

이 터미널은 자체 Java 커널의 셸을 프레임버퍼 창과 UART에서 사용한다. Orde Proceso_VALOR_introdución·RAM Ficheiro·파이프는 Java kernel_VALOR, 화면의 carácter_VALOR 그리기는 freestanding C에서 수행한다. Linux·X11·Bash 없이 동작하며, 자체 JVM의 Swing soporte_VALOR 부분집합도 같은 Xanela 시스템을 이용한다. 자세한 vi·다중 Xanela·코딩 사용법은 [desenvolvemento 매뉴얼](개발안내.md)을 참고한다.

## ao_corrente_elemento 컴퓨터에서 executar_comando

```sh
cd /home/user/jkoros/platforms/rpi4-native
make desktop
```

Remmina에서 **VNC**, ENDEREZO **127.0.0.1:5902**로 연결한다. Terminal 창은 자동으로 열린다. 연결한 VNC 창에 키를 입력하면 자체 커널의 셸로 전달된다. 종료하려면 `make desktop`을 실행한 hospedar 터미널에서 Ctrl+C를 누른다. 포트를 바꾸려면 compilar_sistema 후 `python3 Ferramentas/executar_comando.py --desktop --port 5903`을 사용한다. 서버는 localhost에만 바인드하며 동시에 한 클라이언트가 제어한다.

일반 UART 셸은 `make run`으로 시작한다. QEMU 종료는 Ctrl+A Seguinte_elemento X이다. 같은 VM의 UART에서 `terminal` 또는 F12로 GUI 터미널을 COLUMNA_VALOR 수 있다. `gui` executar_comando 화면에서는 다섯 번째 **OPEN TERMINAL** 버튼, díxito_VALOR 5 또는 T로 연다. `--vnc 127.0.0.1:2`만 사용한 기존 executar_comando 방식은 화면 보기용이며, VNC 키보드를 연결하려면 `--desktop`을 사용한다.

FTP와 externo_VALOR 네트워크도 함께 쓰려면 `python3 Ferramentas/executar_comando.py --desktop --network`로
실행한다. Remmina VNC는 `127.0.0.1:5902`, 게스트에서 `ftpd start` 후 FTP는
`127.0.0.1:2121`이다. `--port`, `--ftp-port`, `--forward`를 함께 지정할 수 있다.
한 VM의 보조 UART로 SLIP를 전송하고 주 UART로 GUI 입력을 전달한다.

QEMU executar_comando 도구가 VNC 키보드/마우스를 UART 입력으로 변환한다. real_datos Pi4의 USB 키보드·마우스 드라이버를 구현한 것은 아니다. real_datos 보드에서는 ao_corrente_elemento UART 입력이 필요하며 실물 부팅은 아직 미검증이다.

## 창과 Entrada

- 640×480~1920×1080 화면에서 máximo 네 개 Terminal Xanela, valor_predefinido 568×360(68열 × 19행)과 recente_VALOR 160행 보관, valor_predefinido ANSI 색상·cursor_VALOR·borrar_introdución Proceso_VALOR_introdución.
- 상단 **+ New terminal** 또는 Ctrl+Shift+T로 새 창을 연다. 제목줄을 끌어 이동하고 Xanela/상단 버튼을 클릭하거나 F6으로 전환한다. 각 창의 작업 CAMIÑO·Variábeis·Orde LOG_fila·Entrada 중인 줄은 독립적이다.
- UTF-8 한글·CJK·라틴 문자와 일부 이모지 비트맵 tipo_de_letra_VALOR. 복잡한 문자 조판·결합 문자·양방향 Ligar_deseño·모든 Unicode 글리프를 보장하지 않는다.
- 좌우 방향키/Home/End/Delete/Backspace로 명령을 편집하고 위아래 방향키로 recente_VALOR 16개 명령을 찾는다. 긴 명령은 Entrada 줄을 가로로 이동해 보여 주며 `<`, `>`가 숨겨진 부분을 나타낸다.
- Tab은 Orde Nome 또는 ao_corrente_elemento 디렉터리의 파일명에서 후보가 하나일 때 완성한다. 디렉터리를 포함한 CAMIÑO 접두사·Cita 안의 완성은 아직 없다.
- Ctrl+A/E: 처음/끝, Ctrl+U/K: cursor_VALOR frontal_VALOR/ATRÁS_VALOR 삭제, Ctrl+C: Entrada Cancelar_cirurxía. executar_comando 중인 임의 프로그램에 SIGINT를 보내는 기능은 없다. vi와 Swing의 Entrada 대기는 executar_comando 기한을 갱신하지만 일반 계산의 약 2초 제한은 유지한다.
- PgUp/PgDn 또는 마우스 휠: 이전 Saída. 새 출력이 오면 최신 위치로 돌아온다.
- F12/barra_de_título DEREITA 버튼/`exit`: Xanela Pechar. 빈 입력에서 Ctrl+D도 창을 닫는다. VM을 종료하는 명령은 아니다.

`--desktop`의 VNC Entrada 연결에 **두벌식 한글 조합**을 제공한다. 접속한 PC의
입력기를 영어로 두고 **F9**, **Shift+Space**, **한/영 Chave_VALOR** 중 하나를 누르면
Xanela 제목이 `[EN]`에서 `[KO]`로 바뀐다. `gksrmf` → `한글`,
`dkssudgktpdy` → `안녕하세요`. 같은 키로 영어로 돌아간다.
겹받침·복합 모음과 조합 단계별 Backspace를 지원한다. cursor_VALOR mover_VALOR·마우스 clic_VALOR·
단축키·pegar_VALOR·Enter 때 조합을 확정한다. PC가 Shift+Space나 한/영 키를
자체 처리하면 **F9**를 사용한다. Alt 단독은 mudar_MODO 키가 아니다.

이 조합기는 QEMU의 VNC→UART Entrada 연결에서 실행된다. 일반 직렬 접속과
실물 Pi의 USB 키보드 입력기에 추가된 기능은 아니다. 이미 완성된 Unicode
한글 키도 그대로 전달한다. 클립보드 공유가 활성화되어 표준 VNC ClientCutText가
도착하면 Ctrl+Shift+V로 붙여 넣는다. 클립보드 동기화만으로 명령을 실행하지 않는다.
줄바꿈을 포함해 명시적으로 붙여 넣으면 해당 줄이 실행된다.

게스트에서 `help` 또는 `help ko`를 입력하면 한글 Entrada 안내를 볼 수 있다.
`help`와 `help ko`에는 한/영 Chave_VALOR·Shift+Space·F9 및 `[EN]`/`[KO]` 안내를 표시한다.
긴 도움말은 PgUp/PgDn으로 스크롤한다.

터미널에서 Java·Python·C++ executar_comando 결과를 바로 볼 수 있다. 프로그램이 직접 프레임버퍼에 그림을 그린 경우 saír_apl 후 Terminal 창을 복원한다. vi/Swing agarda_VALOR 중 다른 창으로 전환하면 해당 EL0 프로그램의 Memoria_datos·레지스터를 보관하고 돌아올 때 재개한다. selección_VALOR copiar_VALOR·PTY·전체 VT100/xterm 호환과 임의 프로그램의 동시 병렬 실행은 제공하지 않는다. X로 닫으면 해당 창의 프로그램도 종료되므로 vi에서 저장하지 않은 내용은 사라진다.

## Orde

| Orde | clip |
|---|---|
| `help`, `info` | 사용법과 구현 Estado_VALOR |
| `pwd`, `cd [DIR]`, `ls [-l] [PATH]` | ao_corrente_elemento CAMIÑO·디렉터리/Ficheiro introdución_Lista; Argumentos 없는 cd는 `/` |
| `mkdir DIR`, `rmdir DIR` | 디렉터리 한 개 crear_introdución/빈 디렉터리 삭제; `-p` 없음 |
| `touch FILE`, `rm FILE...` | Ficheiro crear_introdución/삭제; marca_de_hora_VALOR msinfo32_exe 없음 |
| `cp SOURCE DEST`, `mv SOURCE DEST` | Ficheiro copiar_VALOR/Nome modificar_VALOR; 대상은 정확한 Ficheiro CAMIÑO, 재귀/디렉터리 mover_VALOR 없음 |
| `cat [FILE...]` | Ficheiro 또는 표준 입력을 byte_VALOR 그대로 Saída |
| `echo [-n] [ARGS...]` | Argumentos Saída; `-e` 이스케이프 extensión_VALOR 없음 |
| `wc [-c\|-l\|-w] [FILE]` | byte_VALOR/Liña/Word_VALOR 수; Word_VALOR 구분은 ASCII 공백 |
| `grep TEXT [FILE]` | 정규식 없이 문자열이 포함된 Liña Saída; 일치 없으면 Estado_VALOR 1 |
| `head [-n N] [FILE]`, `tail [-n N] [FILE]` | frontal_VALOR/ATRÁS_VALOR N줄, valor_predefinido 10줄 |
| `tee [-a] FILE` | 표준 입력을 파일과 표준 출력에 LOG_fila |
| `export NAME=VALUE`, `unset NAME`, `env` | shell Variábeis Configuración·삭제·introdución_Lista; HOME/PWD는 Lectura 전용 |
| `sh FILE`, `source FILE` | Orde 파일을 같은 shell 환경에서 줄별 executar_comando; máximo aniñamento_VALOR 3 |
| `true`, `false`, `exit [N]` | Estado_VALOR 0/1; script_VALOR 안의 exit는 ao_corrente_elemento script_VALOR saír_apl |
| `history`, `clear` | Orde LOG_fila·화면 borrar_introdución |
| `vi FILE` | EL0 vi 방식 Editor: Entrada/Orde MODO_VALOR, UTF-8 mover_VALOR, 검색, 삭제·copiar_VALOR·pegar_SMS·되돌리기, `:w`/`:q`/`:wq` |
| `edit FILE`, `load FILE`, `hex FILE` | 전체 Contido_VALOR 교체 editar_VALOR, 16진수 업로드/consulta_VALOR; 단독 `.` 줄로 Store_VALOR |
| `javac`, `java`, `python`, `run` | 기존 자체 Java Ferramentas·MicroPython·EL0 C++/ELF executar_comando |

`net test`, `tasks`, `selftest`, `samples`도 유지한다. apl_f5044b9b executar_comando 범위는 [README](Léame_eb81d7d9.md)와 [Java executar_comando Ambiente](자바실행환경.md)을 참고한다.

```sh
mkdir 작업
cd 작업
echo "안녕하세요" > 인사.txt
echo "반갑습니다" >> 인사.txt
cat < 인사.txt | grep 안녕 | tee 추림.txt | wc -l
cp 인사.txt copiar_VALOR.txt
mv copiar_VALOR.txt Novo_nome.txt
export Nome=누리
echo "$이름: ${PWD}"
false && echo 건너뜀 || echo recuperar_Estado
python -c 'print(123)' > RESULTANTE.txt
echo Entrada | python -c 'import jkoros; print(jkoros.stdin(64))'
echo 'echo "$이름"' > executar_comando.sh
sh executar_comando.sh
echo $?
```

## 문법과 Límite

작은따옴표·큰따옴표·백슬래시, `$NAME`/`${NAME}`/`$?`, Word_VALOR frontal_VALOR `~`, Liña 주석 `#`, 순차 executar_comando `;`, condición executar_comando `&&`/`||`, 파이프 `|`, Entrada `<`, 새 Saída `>`, Anexar_introdución Saída `>>`를 제공한다. Variábeis 확장은 Argumentos 안에서 수행하며 extensión_VALOR 결과를 공백으로 다시 나누지 않는다. `export`의 값은 shell 안에서만 공유하며 usuario ELF의 envp/getenv 환경은 아직 없다.

파이프는 각 단계를 순서대로 실행하고 máximo **16384바이트**를 Seguinte_elemento 단계로 넘긴다. 여러 프로세스가 동시에 읽고 쓰는 POSIX 파이프가 아니다. capacidade_VALOR 초과는 ERRO 28과 erro_VALOR 상태를 반환하고 해당 실행을 중단한다. `<`는 EOF를 제공하며 `>`/`>>`는 stdout만 바꾼다. EL0 fd 2는 화면/UART로 출력된다. `2>` 등 번호를 붙인 리다이렉션은 거부한다. 일부 내장 명령의 진단은 stdout을 사용한다. 연결한 프로그램의 `exit N` 진단은 데이터에 섞이지 않도록 생략한다.

`vi`, `edit`, `load`, `gui`, `terminal`, `sh`, `source`에는 파이프와 리다이렉션을 적용할 수 없다. 리다이렉션 파일을 열지 못하거나 파이프 용량을 초과하면 ao_corrente_elemento 명령줄을 중단하며, 그 줄의 뒤쪽 `||` 명령도 실행하지 않는다. script_VALOR 파일을 입력할 때 멀티라인 Cita·이어 쓰기는 제공하지 않는다. `if`/`for`/`while`, FUNCIÓN_VALOR, Orde 치환, glob, 별칭, 백그라운드 `&`, jobs/fg/bg, 일반 프로세스·신호·PTY는 아직 없다. Bash/POSIX sh 전체 호환으로 표시하지 않는다.

Ficheiro 64개 × 각 16384바이트, 루트 외 디렉터리 15개, Ficheiro 서술자 16개, CAMIÑO máximo UTF-8 63바이트다. punto_VALOR/절대 경로와 `.`/`..`를 정규화하지만 permiso_VALOR·심볼릭 링크·마운트·디스크 영속 저장은 없다. **Ficheiro·디렉터리·Variábeis·기록의 Modificar 내용은 재부팅하면 사라진다.** usuario 실행도 ao_corrente_elemento shell 경로를 사용한다. Java/Python/C++의 Ficheiro API는 같은 RAM 저장소를 본다. `/example`의 세 Idioma 예제와 설명서는 부팅할 때 원본으로 준비된다.

한 명령줄은 4096바이트, 구문 ficha_VALOR 128개, executar_comando Argumentos 32개, 변수는 16개(Nome 31바이트·VALOR 255바이트)까지다. usuario 프로그램에 전달하는 인수는 기존 ABI대로 máximo 8개·각 255바이트다. Orde 기록은 1024바이트 이하 줄을 recente_VALOR 16개까지 저장한다.

## 재현 가능한 시험

```sh
make test-shell
make test-desktop
make test-windows
make test-swing
make test
```

shell 시험은 real_datos raspi4b QEMU에서 CAMIÑO·Ficheiro·Variábeis·condición·파이프·리다이렉션·ERRO recuperar_Estado·script_VALOR·편집을 검사하고, Java/Python 출력과 Python stdin의 EOF를 확인한다. VNC 시험은 real_datos RFB 클라이언트로 한글 Chave_VALOR·Ctrl 조합·명시적 pegar_VALOR·마우스와 게스트 프레임버퍼를 검사한다. Remmina 앱 자체의 자동화 시험과 실물 USB Entrada 시험은 별개다.

결과와 화면: [shell RESULTANTE](build/verification/shell/report.json), [VNC RESULTANTE](build/verification/desktop/report.json), [Terminal 화면](build/verification/desktop/vnc-terminal.png). tipo_de_letra_VALOR 출처·hash_Ficheiro·라이선스는 [vendor](vendor/README.md)에 있다.

## 마우스로 Tamaño modificar_VALOR

네 모서리의 안쪽 8픽셀에 마우스를 대면 방향에 맞는 대각선 양방향 포인터가
나타난다. **esquerda 버튼을 누른 채 끌고 놓는다.** DEREITA 버튼으로는 크기가 바뀌지 않는다.
ventá_Título 표시줄의 나머지 부분은 mover_VALOR, DEREITA Superior X는 닫기다.
mínimo 크기는 360×216이며 máximo 크기는 ao_corrente_elemento 화면 안에 제한된다.
각 창의 carácter_VALOR 칸은 `(폭-24)/8`COLUMNA_VALOR, `(altura-56)/16`행이다. `terminal size`로 조회한다.

명령줄의 Entrada·cursor_VALOR·기록과 vi의 미저장 문서를 유지하며 보이는 영역을 갱신한다.
지난 출력은 저장된 Liña 단위를 유지하고, 좁아진 창에서 가려진 열은 다시 넓히면
볼 수 있다. 과거 Saída 전체를 새 너비에 맞춰 재배열하는 기능은 아니다.
크기를 바꾼 ATRÁS_VALOR 출력되는 글은 새 COLUMNA_VALOR 수로 줄바꿈한다. vi는 Entrada agarda_VALOR 중에도
SVC 16의 Acción 3으로 ao_corrente_elemento Tamaño(상위 16비트 FILA_VALOR, 하위 16비트 COLUMNA_VALOR)를 조회한다.
interactivo tty의 kernel_VALOR 화면 Saída 시간은 usuario 계산 기한에서 제외하며, Entrada agarda_VALOR 없이
계산만 반복하는 usuario 프로그램의 hora_VALOR 제한은 유지한다.
커널이 프레임버퍼에 포인터를 그리며, Remmina 중계는 remoto_VALOR 포인터를 숨겨 중복을 피한다.
로컬 VNC 중계는 valor_predefinido Raw 인코딩을 사용한다.

validar: `make test-resize` — 640×480·1920×1080에서 네 모서리, esquerda/DEREITA 버튼,
mínimo·máximo Tamaño, punteiro 복원, Entrada 보존, vi Store_VALOR·Continuar Entrada, 창별 크기를 확인한다.
