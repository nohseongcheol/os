# eget 커널의 GUI 터미널과 Shell

이 터미널은 eget Java 커널의 셸을 프레임버퍼 창과 UART에서 사용한다. kommando Process_värde_post·RAM filnamn·파이프는 Java kärna_värde, 화면의 tecken_värde 그리기는 freestanding C에서 수행한다. Linux·X11·Bash 없이 동작하며, eget JVM의 Swing stöd_värde 부분집합도 같은 Fönster 시스템을 이용한다. 자세한 vi·다중 Fönster·코딩 사용법은 [utveckling 매뉴얼](utveckling_guide.md)을 참고한다.

## aktuellt_objekt 컴퓨터에서 köra_kommando

```sh
cd /home/user/jkoros/platforms/rpi4-native
make desktop
```

Remmina에서 **VNC**, Adress **127.0.0.1:5902**로 연결한다. kommandotolk 창은 자동으로 열린다. 연결한 VNC 창에 키를 입력하면 eget 커널의 셸로 전달된다. 종료하려면 `make desktop`을 실행한 värd 터미널에서 Ctrl+C를 누른다. 포트를 바꾸려면 version_System 후 `python3 verktyg/köra_kommando.py --desktop --port 5903`을 사용한다. 서버는 localhost에만 바인드하며 동시에 한 클라이언트가 제어한다.

일반 UART 셸은 `make run`으로 시작한다. QEMU 종료는 Ctrl+A Nästa_objekt X이다. 같은 VM의 UART에서 `terminal` 또는 F12로 GUI 터미널을 spalt_värde nummer 있다. `gui` köra_kommando 화면에서는 다섯 번째 **OPEN TERMINAL** 버튼, siffra_värde 5 또는 T로 연다. `--vnc 127.0.0.1:2`만 사용한 기존 köra_kommando 방식은 skärmbild 보기용이며, VNC 키보드를 연결하려면 `--desktop`을 사용한다.

FTP와 extern_värde 네트워크도 함께 쓰려면 `python3 verktyg/köra_kommando.py --desktop --network`로
실행한다. Remmina VNC는 `127.0.0.1:5902`, 게스트에서 `ftpd start` 후 FTP는
`127.0.0.1:2121`이다. `--port`, `--ftp-port`, `--forward`를 함께 지정할 nummer 있다.
한 VM의 보조 UART로 SLIP를 전송하고 주 UART로 GUI 입력을 전달한다.

QEMU köra_kommando 도구가 VNC 키보드/마우스를 UART 입력으로 변환한다. verklig_data Pi4의 USB 키보드·마우스 드라이버를 구현한 것은 아니다. verklig_data 보드에서는 aktuellt_objekt UART 입력이 필요하며 실물 부팅은 아직 미검증이다.

## 창과 indata_värde

- 640×480~1920×1080 화면에서 maximum 네 개 kommandotolk Fönster, standardvärde 568×360(68열 × 19행)과 senaste_värde 160행 보관, standardvärde ANSI 색상·markör_värde_04ee3e20·radera_post Process_värde_post.
- 상단 **+ New terminal** 또는 Ctrl+Shift+T로 새 창을 연다. 제목줄을 끌어 이동하고 Fönster/상단 버튼을 클릭하거나 F6으로 전환한다. 각 창의 작업 sökväg_2·variabel_värde·kommando LOG_POST·indata_värde 중인 줄은 독립적이다.
- UTF-8 한글·CJK·라틴 문자와 일부 이모지 비트맵 teckensnitt_värde. 복잡한 문자 조판·결합 문자·양방향 länkningslayout·모든 Unicode 글리프를 보장하지 않는다.
- 좌우 방향키/Home/End/Delete/Backspace로 명령을 편집하고 위아래 방향키로 senaste_värde 16개 명령을 찾는다. 긴 명령은 indata_värde 줄을 가로로 이동해 보여 주며 `<`, `>`가 숨겨진 부분을 나타낸다.
- Tab은 kommando Namn 또는 aktuellt_objekt 디렉터리의 파일명에서 후보가 하나일 때 완성한다. 디렉터리를 포함한 sökväg_2 접두사·Citat 안의 완성은 아직 없다.
- Ctrl+A/E: 처음/끝, Ctrl+U/K: markör_värde_04ee3e20 framåtvänd_värde/BACK_värde 삭제, Ctrl+C: indata_värde Avbryt_åtgärd. köra_kommando 중인 임의 프로그램에 SIGINT를 보내는 기능은 없다. vi와 Swing의 indata_värde 대기는 köra_kommando 기한을 갱신하지만 일반 계산의 약 2초 제한은 유지한다.
- PgUp/PgDn 또는 마우스 휠: Föregående_objekt utmatningsposition. 새 출력이 오면 최신 위치로 돌아온다.
- F12/namnlist HÖGER 버튼/`exit`: Fönster Stäng. 빈 입력에서 Ctrl+D도 창을 닫는다. VM을 종료하는 명령은 아니다.

`--desktop`의 VNC indata_värde 연결에 **두벌식 한글 komposition_värde**을 제공한다. 접속한 PC의
입력기를 영어로 두고 **F9**, **Shift+Space**, **한/noll_operand Nyckel_värde** 중 하나를 누르면
Fönster 제목이 `[EN]`에서 `[KO]`로 바뀐다. `gksrmf` → `한글`,
`dkssudgktpdy` → `안녕하세요`. 같은 키로 영어로 돌아간다.
겹받침·복합 모음과 komposition_värde 단계별 Backspace를 지원한다. markör_värde_04ee3e20 flytta_värde·마우스 klick_värde·
단축키·klistra_in_värde·Enter 때 조합을 확정한다. PC가 Shift+Space나 한/noll_operand 키를
eget 처리하면 **F9**를 사용한다. Alt 단독은 byta_läge 키가 아니다.

이 조합기는 QEMU의 VNC→UART indata_värde 연결에서 실행된다. 일반 직렬 접속과
실물 Pi의 USB 키보드 입력기에 추가된 기능은 아니다. 이미 완성된 Unicode
한글 키도 그대로 전달한다. 클립보드 공유가 활성화되어 표준 VNC ClientCutText가
도착하면 Ctrl+Shift+V로 붙여 넣는다. 클립보드 동기화만으로 명령을 실행하지 않는다.
줄바꿈을 포함해 명시적으로 붙여 넣으면 해당 줄이 실행된다.

게스트에서 `help` 또는 `help ko`를 입력하면 한글 indata_värde 안내를 볼 nummer 있다.
`help`와 `help ko`에는 한/noll_operand Nyckel_värde·Shift+Space·F9 및 `[EN]`/`[KO]` 안내를 표시한다.
긴 도움말은 PgUp/PgDn으로 스크롤한다.

터미널에서 Java·Python·C++ köra_kommando 결과를 바로 볼 nummer 있다. 프로그램이 직접 프레임버퍼에 그림을 그린 경우 Utgång_app 후 kommandotolk 창을 복원한다. vi/Swing vänta_värde 중 다른 창으로 전환하면 해당 EL0 프로그램의 Minne_data·레지스터를 보관하고 돌아올 때 재개한다. markering_värde kopia_värde·PTY·전체 VT100/xterm 호환과 임의 프로그램의 동시 병렬 실행은 제공하지 않는다. X로 닫으면 해당 창의 프로그램도 종료되므로 vi에서 저장하지 않은 내용은 사라진다.

## kommando

| kommando | klipp |
|---|---|
| `help`, `info` | 사용법과 implementation status_värde |
| `pwd`, `cd [DIR]`, `ls [-l] [PATH]` | aktuellt_objekt sökväg_2·디렉터리/filnamn post_ange; argument 없는 cd는 `/` |
| `mkdir DIR`, `rmdir DIR` | 디렉터리 한 개 Skapa_post/빈 디렉터리 삭제; `-p` 없음 |
| `touch FILE`, `rm FILE...` | filnamn Skapa_post/삭제; tidsstämpel_värde msinfo32_exe 없음 |
| `cp SOURCE DEST`, `mv SOURCE DEST` | filnamn kopia_värde/Namn ändra_värde; 대상은 정확한 filnamn sökväg_2, 재귀/디렉터리 flytta_värde 없음 |
| `cat [FILE...]` | filnamn 또는 표준 입력을 byte_värde 그대로 utmatningsposition |
| `echo [-n] [ARGS...]` | argument utmatningsposition; `-e` 이스케이프 tillägg_värde 없음 |
| `wc [-c\|-l\|-w] [FILE]` | byte_värde/inmatningsrad/Ord_värde nummer; Ord_värde 구분은 ASCII 공백 |
| `grep TEXT [FILE]` | 정규식 없이 문자열이 포함된 inmatningsrad utmatningsposition; 일치 없으면 status_värde 1 |
| `head [-n N] [FILE]`, `tail [-n N] [FILE]` | framåtvänd_värde/BACK_värde N줄, standardvärde 10줄 |
| `tee [-a] FILE` | 표준 입력을 파일과 표준 출력에 LOG_POST |
| `export NAME=VALUE`, `unset NAME`, `env` | Shell variabel_värde Inställningar·삭제·post_ange; HOME/PWD는 Läs 전용 |
| `sh FILE`, `source FILE` | kommando 파일을 같은 Shell 환경에서 줄별 köra_kommando; maximum kapsling_värde 3 |
| `true`, `false`, `exit [N]` | status_värde 0/1; skript_värde 안의 exit는 aktuellt_objekt skript_värde Utgång_app |
| `history`, `clear` | kommando LOG_POST·skärmbild radera_post |
| `vi FILE` | EL0 vi metod_läge Editor: indata_värde/kommando läge_värde, UTF-8 flytta_värde, 검색, 삭제·kopia_värde·klistra_in_SMS·되돌리기, `:w`/`:q`/`:wq` |
| `edit FILE`, `load FILE`, `hex FILE` | 전체 Innehåll_värde 교체 ändring_värde, 16진수 업로드/fråga_värde; 단독 `.` 줄로 Store_värde |
| `javac`, `java`, `python`, `run` | 기존 eget Java verktyg·MicroPython·EL0 C++/ELF köra_kommando |

`net test`, `tasks`, `selftest`, `samples`도 유지한다. app_f5044b9b köra_kommando 범위는 [README](VIKTIGT_eb81d7d9.md)와 [Java köra_kommando miljö](자바실행환경.md)을 참고한다.

```sh
mkdir 작업
cd 작업
echo "안녕하세요" > 인사.txt
echo "반갑습니다" >> 인사.txt
cat < 인사.txt | grep 안녕 | tee 추림.txt | wc -l
cp 인사.txt kopia_värde.txt
mv kopia_värde.txt Nytt_namn.txt
export Namn=누리
echo "$이름: ${PWD}"
false && echo 건너뜀 || echo återställa_status
python -c 'print(123)' > RESULTAT.txt
echo indata_värde | python -c 'import jkoros; print(jkoros.stdin(64))'
echo 'echo "$이름"' > köra_kommando.sh
sh köra_kommando.sh
echo $?
```

## 문법과 Gräns

작은따옴표·큰따옴표·백슬래시, `$NAME`/`${NAME}`/`$?`, Ord_värde framåtvänd_värde `~`, inmatningsrad 주석 `#`, 순차 köra_kommando `;`, villkor köra_kommando `&&`/`||`, 파이프 `|`, indata_värde `<`, 새 utmatningsposition `>`, Lägga_till_post utmatningsposition `>>`를 제공한다. variabel_värde 확장은 argument 안에서 수행하며 tillägg_värde 결과를 공백으로 försöka_igen_värde 나누지 않는다. `export`의 값은 Shell 안에서만 공유하며 användarutrymme ELF의 envp/getenv 환경은 아직 없다.

파이프는 각 단계를 순서대로 실행하고 maximum **16384바이트**를 Nästa_objekt 단계로 넘긴다. 여러 프로세스가 동시에 읽고 쓰는 POSIX 파이프가 아니다. kapacitet_värde 초과는 fel 28과 fel_värde 상태를 반환하고 해당 실행을 중단한다. `<`는 EOF를 제공하며 `>`/`>>`는 stdout만 바꾼다. EL0 fd 2는 skärmbild/UART로 출력된다. `2>` 등 번호를 붙인 리다이렉션은 거부한다. 일부 내장 명령의 진단은 stdout을 사용한다. 연결한 프로그램의 `exit N` 진단은 데이터에 섞이지 않도록 생략한다.

`vi`, `edit`, `load`, `gui`, `terminal`, `sh`, `source`에는 파이프와 리다이렉션을 적용할 nummer 없다. 리다이렉션 파일을 열지 못하거나 파이프 용량을 초과하면 aktuellt_objekt 명령줄을 중단하며, 그 줄의 뒤쪽 `||` 명령도 실행하지 않는다. skript_värde 파일을 입력할 때 멀티라인 Citat·이어 쓰기는 제공하지 않는다. `if`/`for`/`while`, FUNKTION_värde, kommando 치환, glob, 별칭, 백그라운드 `&`, jobs/fg/bg, 일반 프로세스·신호·PTY는 아직 없다. Bash/POSIX sh 전체 호환으로 표시하지 않는다.

filnamn 64개 × 각 16384바이트, 루트 외 디렉터리 15개, filnamn 서술자 16개, sökväg_2 maximum UTF-8 63바이트다. peer_värde/절대 경로와 `.`/`..`를 정규화하지만 behörighet_värde·심볼릭 링크·마운트·디스크 영속 저장은 없다. **filnamn·디렉터리·variabel_värde·기록의 Ändra 내용은 재부팅하면 사라진다.** användarutrymme 실행도 aktuellt_objekt Shell 경로를 사용한다. Java/Python/C++의 filnamn API는 같은 RAM 저장소를 본다. `/example`의 세 Språk 예제와 설명서는 부팅할 때 원본으로 준비된다.

한 명령줄은 4096바이트, 구문 kod_värde 128개, köra_kommando argument 32개, 변수는 16개(Namn 31바이트·värde 255바이트)까지다. användarutrymme 프로그램에 전달하는 인수는 기존 ABI대로 maximum 8개·각 255바이트다. kommando 기록은 1024바이트 이하 줄을 senaste_värde 16개까지 저장한다.

## 재현 가능한 tester

```sh
make test-shell
make test-desktop
make test-windows
make test-swing
make test
```

Shell 시험은 verklig_data raspi4b QEMU에서 sökväg_2·filnamn·variabel_värde·villkor·파이프·리다이렉션·fel återställa_status·skript_värde·편집을 검사하고, Java/Python 출력과 Python stdin의 EOF를 확인한다. VNC 시험은 verklig_data RFB 클라이언트로 한글 Nyckel_värde·Ctrl komposition_värde·명시적 klistra_in_värde·마우스와 게스트 프레임버퍼를 검사한다. Remmina 앱 자체의 자동화 시험과 실물 USB indata_värde 시험은 별개다.

결과와 skärmbild: [Shell RESULTAT](build/verification/shell/report.json), [VNC RESULTAT](build/verification/desktop/report.json), [kommandotolk skärmbild](build/verification/desktop/vnc-terminal.png). teckensnitt_värde origo_värde·hash_fil·라이선스는 [vendor](vendor/README.md)에 있다.

## 마우스로 Storlek ändra_värde

네 모서리의 안쪽 8픽셀에 마우스를 대면 방향에 맞는 대각선 양방향 포인터가
나타난다. **vänster 버튼을 누른 채 끌고 놓는다.** HÖGER 버튼으로는 크기가 바뀌지 않는다.
fönster_titel 표시줄의 나머지 부분은 flytta_värde, HÖGER Överkant X는 닫기다.
minimum 크기는 360×216이며 maximum 크기는 aktuellt_objekt skärmbild 안에 제한된다.
각 창의 tecken_värde 칸은 `(폭-24)/8`spalt_värde, `(höjd-56)/16`행이다. `terminal size`로 조회한다.

명령줄의 indata_värde·markör_värde_04ee3e20·기록과 vi의 미저장 문서를 유지하며 보이는 영역을 갱신한다.
지난 출력은 저장된 inmatningsrad 단위를 유지하고, 좁아진 창에서 가려진 열은 försöka_igen_värde 넓히면
볼 nummer 있다. 과거 utmatningsposition 전체를 새 너비에 맞춰 재배열하는 기능은 아니다.
크기를 바꾼 BACK_värde 출력되는 글은 새 spalt_värde 수로 줄바꿈한다. vi는 indata_värde vänta_värde 중에도
SVC 16의 Åtgärd 3으로 aktuellt_objekt Storlek(상위 16비트 RAD_värde, 하위 16비트 spalt_värde)를 조회한다.
interaktiv tty의 kärna_värde skärmbild utmatningsposition 시간은 användarutrymme kalkylering 기한에서 제외하며, indata_värde vänta_värde 없이
계산만 반복하는 användarutrymme 프로그램의 tid_värde 제한은 유지한다.
커널이 프레임버퍼에 포인터를 그리며, Remmina 중계는 fjärr_värde 포인터를 숨겨 중복을 피한다.
로컬 VNC 중계는 standardvärde Raw 인코딩을 사용한다.

validera: `make test-resize` — 640×480·1920×1080에서 네 모서리, vänster/HÖGER 버튼,
minimum·maximum Storlek, markör 복원, indata_värde 보존, vi Store_värde·계속 indata_värde, 창별 크기를 확인한다.
