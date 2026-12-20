# 자체 커널의 GUI 터미널과 Shell

이 터미널은 자체 Java 커널의 셸을 프레임버퍼 창과 UART에서 사용한다. Befeel Prozess_VALUE_Agab·RAM Fichier·파이프는 Java Kernel_VALUE, 화면의 Zeechen_VALUE 그리기는 freestanding C에서 수행한다. Linux·X11·Bash 없이 동작하며, 자체 JVM의 Swing Support_VALUE 부분집합도 같은 Fënster 시스템을 이용한다. 자세한 vi·다중 Fënster·코딩 사용법은 [개발 매뉴얼](개발안내.md)을 참고한다.

## 현재 컴퓨터에서 ausféieren_Befeel

```sh
cd /home/user/jkoros/platforms/rpi4-native
make desktop
```

Remmina에서 **VNC**, Adress **127.0.0.1:5902**로 연결한다. Terminal 창은 자동으로 열린다. 연결한 VNC 창에 키를 입력하면 자체 커널의 셸로 전달된다. 종료하려면 `make desktop`을 실행한 Host 터미널에서 Ctrl+C를 누른다. 포트를 바꾸려면 Build_System 후 `python3 Tools/ausféieren_Befeel.py --desktop --port 5903`을 사용한다. 서버는 localhost에만 바인드하며 동시에 한 클라이언트가 제어한다.

일반 UART 셸은 `make run`으로 시작한다. QEMU 종료는 Ctrl+A Weider_Element X이다. 같은 VM의 UART에서 `terminal` 또는 F12로 GUI 터미널을 COLUMN_VALUE 수 있다. `gui` ausféieren_Befeel 화면에서는 다섯 번째 **OPEN TERMINAL** 버튼, Ziffer_VALUE 5 또는 T로 연다. `--vnc 127.0.0.1:2`만 사용한 기존 ausféieren_Befeel 방식은 Ecran 보기용이며, VNC 키보드를 연결하려면 `--desktop`을 사용한다.

FTP와 외부 네트워크도 함께 쓰려면 `python3 Tools/ausféieren_Befeel.py --desktop --network`로
실행한다. Remmina VNC는 `127.0.0.1:5902`, 게스트에서 `ftpd start` 후 FTP는
`127.0.0.1:2121`이다. `--port`, `--ftp-port`, `--forward`를 함께 지정할 수 있다.
한 VM의 보조 UART로 SLIP를 전송하고 주 UART로 GUI 입력을 전달한다.

QEMU ausféieren_Befeel 도구가 VNC 키보드/마우스를 UART 입력으로 변환한다. aktuell_Daten Pi4의 USB 키보드·마우스 드라이버를 구현한 것은 아니다. aktuell_Daten 보드에서는 현재 UART 입력이 필요하며 실물 부팅은 아직 미검증이다.

## 창과 입력

- 640×480~1920×1080 화면에서 Maximum 네 개 Terminal Fënster, Standardwäert 568×360(68열 × 19행)과 rezent_VALUE 160행 보관, Standardwäert ANSI 색상·Curseur_VALUE·지우기 Prozess_VALUE_Agab.
- 상단 **+ New terminal** 또는 Ctrl+Shift+T로 새 창을 연다. 제목줄을 끌어 이동하고 Fënster/상단 버튼을 클릭하거나 F6으로 전환한다. 각 창의 작업 Wee·변수·Befeel LOG_Rei·입력 중인 줄은 독립적이다.
- UTF-8 한글·CJK·라틴 문자와 일부 이모지 비트맵 Schrëftaart_VALUE. 복잡한 문자 조판·결합 문자·양방향 Link_Layout·모든 Unicode 글리프를 보장하지 않는다.
- 좌우 방향키/Home/End/Delete/Backspace로 명령을 편집하고 위아래 방향키로 rezent_VALUE 16개 명령을 찾는다. 긴 명령은 입력 줄을 가로로 이동해 보여 주며 `<`, `>`가 숨겨진 부분을 나타낸다.
- Tab은 Befeel Numm 또는 현재 디렉터리의 파일명에서 후보가 하나일 때 완성한다. 디렉터리를 포함한 Wee 접두사·Zitat 안의 완성은 아직 없다.
- Ctrl+A/E: 처음/끝, Ctrl+U/K: Curseur_VALUE 앞/Zeréck_VALUE 삭제, Ctrl+C: 입력 ofbriechen_Operatioun. ausféieren_Befeel 중인 임의 프로그램에 SIGINT를 보내는 기능은 없다. vi와 Swing의 입력 대기는 ausféieren_Befeel 기한을 갱신하지만 일반 계산의 약 2초 제한은 유지한다.
- PgUp/PgDn 또는 마우스 휠: 이전 출력. 새 출력이 오면 최신 위치로 돌아온다.
- F12/Titelläischt RIGHT 버튼/`exit`: Fënster Clôture. 빈 입력에서 Ctrl+D도 창을 닫는다. VM을 종료하는 명령은 아니다.

`--desktop`의 VNC 입력 연결에 **두벌식 한글 조합**을 제공한다. 접속한 PC의
입력기를 영어로 두고 **F9**, **Shift+Space**, **한/영 Tast_VALUE** 중 하나를 누르면
Fënster 제목이 `[EN]`에서 `[KO]`로 바뀐다. `gksrmf` → `한글`,
`dkssudgktpdy` → `안녕하세요`. 같은 키로 영어로 돌아간다.
겹받침·복합 모음과 조합 단계별 Backspace를 지원한다. Curseur_VALUE verréckelen_VALUE·마우스 klicken_VALUE·
단축키·apechen_VALUE·Enter 때 조합을 확정한다. PC가 Shift+Space나 한/영 키를
자체 처리하면 **F9**를 사용한다. Alt 단독은 SWITCH_MODE 키가 아니다.

이 조합기는 QEMU의 VNC→UART 입력 연결에서 실행된다. 일반 직렬 접속과
실물 Pi의 USB 키보드 입력기에 추가된 기능은 아니다. 이미 완성된 Unicode
한글 키도 그대로 전달한다. 클립보드 공유가 활성화되어 표준 VNC ClientCutText가
도착하면 Ctrl+Shift+V로 붙여 넣는다. 클립보드 동기화만으로 명령을 실행하지 않는다.
줄바꿈을 포함해 명시적으로 붙여 넣으면 해당 줄이 실행된다.

게스트에서 `help` 또는 `help ko`를 입력하면 한글 입력 안내를 볼 수 있다.
`help`와 `help ko`에는 한/영 Tast_VALUE·Shift+Space·F9 및 `[EN]`/`[KO]` 안내를 표시한다.
긴 도움말은 PgUp/PgDn으로 스크롤한다.

터미널에서 Java·Python·C++ ausféieren_Befeel 결과를 바로 볼 수 있다. 프로그램이 직접 프레임버퍼에 그림을 그린 경우 Schluss_App 후 Terminal 창을 복원한다. vi/Swing Waart_VALUE 중 다른 창으로 전환하면 해당 EL0 프로그램의 Späicher_Daten·레지스터를 보관하고 돌아올 때 재개한다. Auswiel_VALUE Instanz_VALUE·PTY·전체 VT100/xterm 호환과 임의 프로그램의 동시 병렬 실행은 제공하지 않는다. X로 닫으면 해당 창의 프로그램도 종료되므로 vi에서 저장하지 않은 내용은 사라진다.

## Befeel

| Befeel | Clip |
|---|---|
| `help`, `info` | 사용법과 구현 Status_VALUE |
| `pwd`, `cd [DIR]`, `ls [-l] [PATH]` | 현재 Wee·디렉터리/Fichier Agab_Lëscht; 인수 없는 cd는 `/` |
| `mkdir DIR`, `rmdir DIR` | 디렉터리 한 개 Create_Agab/빈 디렉터리 삭제; `-p` 없음 |
| `touch FILE`, `rm FILE...` | Fichier Create_Agab/삭제; 시각 msinfo32_exe 없음 |
| `cp SOURCE DEST`, `mv SOURCE DEST` | Fichier Instanz_VALUE/Numm änneren_VALUE; 대상은 정확한 Fichier Wee, 재귀/디렉터리 verréckelen_VALUE 없음 |
| `cat [FILE...]` | Fichier 또는 표준 입력을 Byte_VALUE 그대로 출력 |
| `echo [-n] [ARGS...]` | 인수 출력; `-e` 이스케이프 Extensioun_VALUE 없음 |
| `wc [-c\|-l\|-w] [FILE]` | Byte_VALUE/Zeil/Word_VALUE 수; Word_VALUE 구분은 ASCII 공백 |
| `grep TEXT [FILE]` | 정규식 없이 문자열이 포함된 Zeil 출력; 일치 없으면 Status_VALUE 1 |
| `head [-n N] [FILE]`, `tail [-n N] [FILE]` | 앞/Zeréck_VALUE N줄, Standardwäert 10줄 |
| `tee [-a] FILE` | 표준 입력을 파일과 표준 출력에 LOG_Rei |
| `export NAME=VALUE`, `unset NAME`, `env` | Shell 변수 Astellungen·삭제·Agab_Lëscht; HOME/PWD는 읽기 전용 |
| `sh FILE`, `source FILE` | Befeel 파일을 같은 Shell 환경에서 줄별 ausféieren_Befeel; Maximum 중첩 3 |
| `true`, `false`, `exit [N]` | Status_VALUE 0/1; Skript_VALUE 안의 exit는 현재 Skript_VALUE Schluss_App |
| `history`, `clear` | Befeel LOG_Rei·Ecran 지우기 |
| `vi FILE` | EL0 vi Method_MODE Editeur: 입력/Befeel MODE_VALUE, UTF-8 verréckelen_VALUE, 검색, 삭제·Instanz_VALUE·apechen_SMS·되돌리기, `:w`/`:q`/`:wq` |
| `edit FILE`, `load FILE`, `hex FILE` | 전체 Inhalt_VALUE 교체 Editéieren_VALUE, 16진수 업로드/Requête_VALUE; 단독 `.` 줄로 Store_VALUE |
| `javac`, `java`, `python`, `run` | 기존 자체 Java Tools·MicroPython·EL0 C++/ELF ausféieren_Befeel |

`net test`, `tasks`, `selftest`, `samples`도 유지한다. App_f5044b9b ausféieren_Befeel 범위는 [README](LIESMECH_eb81d7d9.md)와 [Java ausféieren_Befeel 환경](자바실행환경.md)을 참고한다.

```sh
mkdir 작업
cd 작업
echo "안녕하세요" > 인사.txt
echo "반갑습니다" >> 인사.txt
cat < 인사.txt | grep 안녕 | tee 추림.txt | wc -l
cp 인사.txt Instanz_VALUE.txt
mv Instanz_VALUE.txt Neien_Numm.txt
export Numm=누리
echo "$이름: ${PWD}"
false && echo 건너뜀 || echo restauréieren_Status
python -c 'print(123)' > Mooss.txt
echo 입력 | python -c 'import jkoros; print(jkoros.stdin(64))'
echo 'echo "$이름"' > ausféieren_Befeel.sh
sh ausféieren_Befeel.sh
echo $?
```

## 문법과 제한

작은따옴표·큰따옴표·백슬래시, `$NAME`/`${NAME}`/`$?`, Word_VALUE 앞 `~`, Zeil 주석 `#`, 순차 ausféieren_Befeel `;`, Bedéngung ausféieren_Befeel `&&`/`||`, 파이프 `|`, 입력 `<`, 새 출력 `>`, 추가 출력 `>>`를 제공한다. 변수 확장은 인수 안에서 수행하며 Extensioun_VALUE 결과를 공백으로 다시 나누지 않는다. `export`의 값은 Shell 안에서만 공유하며 Benotzer ELF의 envp/getenv 환경은 아직 없다.

파이프는 각 단계를 순서대로 실행하고 Maximum **16384바이트**를 Weider_Element 단계로 넘긴다. 여러 프로세스가 동시에 읽고 쓰는 POSIX 파이프가 아니다. 용량 초과는 Feeler 28과 Feeler_VALUE 상태를 반환하고 해당 실행을 중단한다. `<`는 EOF를 제공하며 `>`/`>>`는 stdout만 바꾼다. EL0 fd 2는 Ecran/UART로 출력된다. `2>` 등 번호를 붙인 리다이렉션은 거부한다. 일부 내장 명령의 진단은 stdout을 사용한다. 연결한 프로그램의 `exit N` 진단은 데이터에 섞이지 않도록 생략한다.

`vi`, `edit`, `load`, `gui`, `terminal`, `sh`, `source`에는 파이프와 리다이렉션을 적용할 수 없다. 리다이렉션 파일을 열지 못하거나 파이프 용량을 초과하면 현재 명령줄을 중단하며, 그 줄의 뒤쪽 `||` 명령도 실행하지 않는다. Skript_VALUE 파일을 입력할 때 멀티라인 Zitat·이어 쓰기는 제공하지 않는다. `if`/`for`/`while`, FUNCTION_VALUE, Befeel 치환, glob, 별칭, 백그라운드 `&`, jobs/fg/bg, 일반 프로세스·신호·PTY는 아직 없다. Bash/POSIX sh 전체 호환으로 표시하지 않는다.

Fichier 64개 × 각 16384바이트, 루트 외 디렉터리 15개, Fichier 서술자 16개, Wee Maximum UTF-8 63바이트다. Peer_VALUE/절대 경로와 `.`/`..`를 정규화하지만 Geneemegung_VALUE·심볼릭 링크·마운트·디스크 영속 저장은 없다. **Fichier·디렉터리·변수·기록의 Veränneren 내용은 재부팅하면 사라진다.** Benotzer 실행도 현재 Shell 경로를 사용한다. Java/Python/C++의 Fichier API는 같은 RAM 저장소를 본다. `/example`의 세 Sprooch 예제와 설명서는 부팅할 때 원본으로 준비된다.

한 명령줄은 4096바이트, 구문 Token_VALUE 128개, ausféieren_Befeel 인수 32개, 변수는 16개(Numm 31바이트·VALUE 255바이트)까지다. Benotzer 프로그램에 전달하는 인수는 기존 ABI대로 Maximum 8개·각 255바이트다. Befeel 기록은 1024바이트 이하 줄을 rezent_VALUE 16개까지 저장한다.

## 재현 가능한 시험

```sh
make test-shell
make test-desktop
make test-windows
make test-swing
make test
```

Shell 시험은 aktuell_Daten raspi4b QEMU에서 Wee·Fichier·변수·Bedéngung·파이프·리다이렉션·Feeler restauréieren_Status·Skript_VALUE·편집을 검사하고, Java/Python 출력과 Python stdin의 EOF를 확인한다. VNC 시험은 aktuell_Daten RFB 클라이언트로 한글 Tast_VALUE·Ctrl 조합·명시적 apechen_VALUE·마우스와 게스트 프레임버퍼를 검사한다. Remmina 앱 자체의 자동화 시험과 실물 USB 입력 시험은 별개다.

결과와 Ecran: [Shell Mooss](build/verification/shell/report.json), [VNC Mooss](build/verification/desktop/report.json), [Terminal Ecran](build/verification/desktop/vnc-terminal.png). Schrëftaart_VALUE 출처·Hash_Fichier·라이선스는 [vendor](vendor/README.md)에 있다.

## 마우스로 d_Gréisst_veränneren änneren_VALUE

네 모서리의 안쪽 8픽셀에 마우스를 대면 방향에 맞는 대각선 양방향 포인터가
나타난다. **lénks 버튼을 누른 채 끌고 놓는다.** RIGHT 버튼으로는 크기가 바뀌지 않는다.
Fënster_Titel 표시줄의 나머지 부분은 verréckelen_VALUE, RIGHT Uewen X는 닫기다.
Minimum 크기는 360×216이며 Maximum 크기는 현재 Ecran 안에 제한된다.
각 창의 Zeechen_VALUE 칸은 `(폭-24)/8`COLUMN_VALUE, `(Héicht-56)/16`행이다. `terminal size`로 조회한다.

명령줄의 입력·Curseur_VALUE·기록과 vi의 미저장 문서를 유지하며 보이는 영역을 갱신한다.
지난 출력은 저장된 Zeil 단위를 유지하고, 좁아진 창에서 가려진 열은 다시 넓히면
볼 수 있다. 과거 출력 전체를 새 너비에 맞춰 재배열하는 기능은 아니다.
크기를 바꾼 Zeréck_VALUE 출력되는 글은 새 COLUMN_VALUE 수로 줄바꿈한다. vi는 입력 Waart_VALUE 중에도
SVC 16의 Aktioun 3으로 현재 d_Gréisst_veränneren(상위 16비트 ROW_VALUE, 하위 16비트 COLUMN_VALUE)를 조회한다.
interaktiv tty의 Kernel_VALUE Ecran 출력 시간은 Benotzer 계산 기한에서 제외하며, 입력 Waart_VALUE 없이
계산만 반복하는 Benotzer 프로그램의 TIME_VALUE 제한은 유지한다.
커널이 프레임버퍼에 포인터를 그리며, Remmina 중계는 extern_VALUE 포인터를 숨겨 중복을 피한다.
로컬 VNC 중계는 Standardwäert Raw 인코딩을 사용한다.

validéieren: `make test-resize` — 640×480·1920×1080에서 네 모서리, lénks/RIGHT 버튼,
Minimum·Maximum d_Gréisst_veränneren, Uweiser 복원, 입력 보존, vi Store_VALUE·계속 입력, 창별 크기를 확인한다.
