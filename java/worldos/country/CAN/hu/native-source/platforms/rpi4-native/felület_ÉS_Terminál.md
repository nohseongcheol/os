# saját 커널의 GUI 터미널과 felület

이 터미널은 saját Java 커널의 셸을 프레임버퍼 창과 UART에서 사용한다. Parancs folyamat_ÉRTÉK_bejegyzés·RAM Fájl·파이프는 Java kernel_ÉRTÉK, 화면의 karakter_ÉRTÉK 그리기는 freestanding C에서 수행한다. Linux·X11·Bash 없이 동작하며, saját JVM의 Swing támogat_ÉRTÉK 부분집합도 같은 Ablak 시스템을 이용한다. 자세한 vi·다중 Ablak·코딩 사용법은 [fejlesztés 매뉴얼](개발안내.md)을 참고한다.

## aktuális_cikk 컴퓨터에서 végrehajt_parancs

```sh
cd /home/user/jkoros/platforms/rpi4-native
make desktop
```

Remmina에서 **VNC**, CÍM **127.0.0.1:5902**로 연결한다. Terminál 창은 자동으로 열린다. 연결한 VNC 창에 키를 입력하면 saját 커널의 셸로 전달된다. 종료하려면 `make desktop`을 실행한 gazda 터미널에서 Ctrl+C를 누른다. 포트를 바꾸려면 épít_Rendszer 후 `python3 Eszközök/végrehajt_parancs.py --desktop --port 5903`을 사용한다. 서버는 localhost에만 바인드하며 동시에 한 클라이언트가 제어한다.

일반 UART 셸은 `make run`으로 시작한다. QEMU 종료는 Ctrl+A Tovább_cikk X이다. 같은 VM의 UART에서 `terminal` 또는 F12로 GUI 터미널을 OSZLOP_ÉRTÉK szám 있다. `gui` végrehajt_parancs 화면에서는 다섯 번째 **OPEN TERMINAL** 버튼, számjegy_ÉRTÉK 5 또는 T로 연다. `--vnc 127.0.0.1:2`만 사용한 기존 végrehajt_parancs 방식은 képernyő 보기용이며, VNC 키보드를 연결하려면 `--desktop`을 사용한다.

FTP와 külső_ÉRTÉK 네트워크도 함께 쓰려면 `python3 Eszközök/végrehajt_parancs.py --desktop --network`로
실행한다. Remmina VNC는 `127.0.0.1:5902`, 게스트에서 `ftpd start` 후 FTP는
`127.0.0.1:2121`이다. `--port`, `--ftp-port`, `--forward`를 함께 지정할 szám 있다.
한 VM의 보조 UART로 SLIP를 전송하고 주 UART로 GUI 입력을 전달한다.

QEMU végrehajt_parancs 도구가 VNC 키보드/마우스를 UART 입력으로 변환한다. tényleges_adat Pi4의 USB 키보드·마우스 드라이버를 구현한 것은 아니다. tényleges_adat 보드에서는 aktuális_cikk UART 입력이 필요하며 실물 부팅은 아직 미검증이다.

## 창과 bevitel_ÉRTÉK

- 640×480~1920×1080 화면에서 maximum 네 개 Terminál Ablak, alapértelmezett_érték 568×360(68열 × 19행)과 aktuális_ÉRTÉK 160행 보관, alapértelmezett_érték ANSI 색상·kurzor_ÉRTÉK·töröl_bejegyzés folyamat_ÉRTÉK_bejegyzés.
- 상단 **+ New terminal** 또는 Ctrl+Shift+T로 새 창을 연다. 제목줄을 끌어 이동하고 Ablak/상단 버튼을 클릭하거나 F6으로 전환한다. 각 창의 작업 ÚTVONAL·változó_ÉRTÉK·Parancs LOG_REKORD·bevitel_ÉRTÉK 중인 줄은 독립적이다.
- UTF-8 한글·CJK·라틴 문자와 일부 이모지 비트맵 betűkészlet_ÉRTÉK. 복잡한 문자 조판·결합 문자·양방향 csatol_Navigáció·모든 Unicode 글리프를 보장하지 않는다.
- 좌우 방향키/Home/End/Delete/Backspace로 명령을 편집하고 위아래 방향키로 aktuális_ÉRTÉK 16개 명령을 찾는다. 긴 명령은 bevitel_ÉRTÉK 줄을 가로로 이동해 보여 주며 `<`, `>`가 숨겨진 부분을 나타낸다.
- Tab은 Parancs Név 또는 aktuális_cikk 디렉터리의 파일명에서 후보가 하나일 때 완성한다. 디렉터리를 포함한 ÚTVONAL 접두사·Idézet 안의 완성은 아직 없다.
- Ctrl+A/E: 처음/끝, Ctrl+U/K: kurzor_ÉRTÉK elülső_kamera_ÉRTÉK/BACK_ÉRTÉK 삭제, Ctrl+C: bevitel_ÉRTÉK Mégse_műtét. végrehajt_parancs 중인 임의 프로그램에 SIGINT를 보내는 기능은 없다. vi와 Swing의 bevitel_ÉRTÉK 대기는 végrehajt_parancs 기한을 갱신하지만 일반 계산의 약 2초 제한은 유지한다.
- PgUp/PgDn 또는 마우스 휠: Előző_cikk Kimenet. 새 출력이 오면 최신 위치로 돌아온다.
- F12/címsor jog 버튼/`exit`: Ablak Bezárás. 빈 입력에서 Ctrl+D도 창을 닫는다. VM을 종료하는 명령은 아니다.

`--desktop`의 VNC bevitel_ÉRTÉK 연결에 **두벌식 한글 rész_egész_ÉRTÉK**을 제공한다. 접속한 PC의
입력기를 영어로 두고 **F9**, **Shift+Space**, **한/nulla_operandus Kulcs_ÉRTÉK** 중 하나를 누르면
Ablak 제목이 `[EN]`에서 `[KO]`로 바뀐다. `gksrmf` → `한글`,
`dkssudgktpdy` → `안녕하세요`. 같은 키로 영어로 돌아간다.
겹받침·복합 모음과 rész_egész_ÉRTÉK 단계별 Backspace를 지원한다. kurzor_ÉRTÉK áthelyez_ÉRTÉK·마우스 kattint_ÉRTÉK·
단축키·beilleszt_ÉRTÉK·Enter 때 조합을 확정한다. PC가 Shift+Space나 한/nulla_operandus 키를
saját 처리하면 **F9**를 사용한다. Alt 단독은 vált_mód 키가 아니다.

이 조합기는 QEMU의 VNC→UART bevitel_ÉRTÉK 연결에서 실행된다. 일반 직렬 접속과
실물 Pi의 USB 키보드 입력기에 추가된 기능은 아니다. 이미 완성된 Unicode
한글 키도 그대로 전달한다. 클립보드 공유가 활성화되어 표준 VNC ClientCutText가
도착하면 Ctrl+Shift+V로 붙여 넣는다. 클립보드 동기화만으로 명령을 실행하지 않는다.
줄바꿈을 포함해 명시적으로 붙여 넣으면 해당 줄이 실행된다.

게스트에서 `help` 또는 `help ko`를 입력하면 한글 bevitel_ÉRTÉK 안내를 볼 szám 있다.
`help`와 `help ko`에는 한/nulla_operandus Kulcs_ÉRTÉK·Shift+Space·F9 및 `[EN]`/`[KO]` 안내를 표시한다.
긴 도움말은 PgUp/PgDn으로 스크롤한다.

터미널에서 Java·Python·C++ végrehajt_parancs 결과를 바로 볼 szám 있다. 프로그램이 직접 프레임버퍼에 그림을 그린 경우 kilép_app 후 Terminál 창을 복원한다. vi/Swing várj_ÉRTÉK 중 다른 창으로 전환하면 해당 EL0 프로그램의 Memória_adat·레지스터를 보관하고 돌아올 때 재개한다. kijelölés_ÉRTÉK másol_ÉRTÉK·PTY·전체 VT100/xterm 호환과 임의 프로그램의 동시 병렬 실행은 제공하지 않는다. X로 닫으면 해당 창의 프로그램도 종료되므로 vi에서 저장하지 않은 내용은 사라진다.

## Parancs

| Parancs | klip |
|---|---|
| `help`, `info` | 사용법과 végrehajtás Állapot_ÉRTÉK |
| `pwd`, `cd [DIR]`, `ls [-l] [PATH]` | aktuális_cikk ÚTVONAL·디렉터리/Fájl bejegyzés_Lista; Argumentumok 없는 cd는 `/` |
| `mkdir DIR`, `rmdir DIR` | 디렉터리 한 개 készít_bejegyzés/빈 디렉터리 삭제; `-p` 없음 |
| `touch FILE`, `rm FILE...` | Fájl készít_bejegyzés/삭제; timestamp_ÉRTÉK msinfo32_exe 없음 |
| `cp SOURCE DEST`, `mv SOURCE DEST` | Fájl másol_ÉRTÉK/Név módosítás_ÉRTÉK; 대상은 정확한 Fájl ÚTVONAL, 재귀/디렉터리 áthelyez_ÉRTÉK 없음 |
| `cat [FILE...]` | Fájl 또는 표준 입력을 bájt_ÉRTÉK 그대로 Kimenet |
| `echo [-n] [ARGS...]` | Argumentumok Kimenet; `-e` 이스케이프 bővítmény_ÉRTÉK 없음 |
| `wc [-c\|-l\|-w] [FILE]` | bájt_ÉRTÉK/Vonal/szó_ÉRTÉK szám; szó_ÉRTÉK 구분은 ASCII 공백 |
| `grep TEXT [FILE]` | 정규식 없이 문자열이 포함된 Vonal Kimenet; 일치 없으면 Állapot_ÉRTÉK 1 |
| `head [-n N] [FILE]`, `tail [-n N] [FILE]` | elülső_kamera_ÉRTÉK/BACK_ÉRTÉK N줄, alapértelmezett_érték 10줄 |
| `tee [-a] FILE` | 표준 입력을 파일과 표준 출력에 LOG_REKORD |
| `export NAME=VALUE`, `unset NAME`, `env` | felület változó_ÉRTÉK Beállítások·삭제·bejegyzés_Lista; HOME/PWD는 Olvasás 전용 |
| `sh FILE`, `source FILE` | Parancs 파일을 같은 felület 환경에서 줄별 végrehajt_parancs; maximum beágyazás_ÉRTÉK 3 |
| `true`, `false`, `exit [N]` | Állapot_ÉRTÉK 0/1; parancsfájl_ÉRTÉK 안의 exit는 aktuális_cikk parancsfájl_ÉRTÉK kilép_app |
| `history`, `clear` | Parancs LOG_REKORD·képernyő töröl_bejegyzés |
| `vi FILE` | EL0 vi metódus_mód Írássegéd: bevitel_ÉRTÉK/Parancs mód_ÉRTÉK, UTF-8 áthelyez_ÉRTÉK, 검색, 삭제·másol_ÉRTÉK·beilleszt_SMS·되돌리기, `:w`/`:q`/`:wq` |
| `edit FILE`, `load FILE`, `hex FILE` | 전체 Tartalom_ÉRTÉK 교체 szerkeszt_ÉRTÉK, 16진수 업로드/lekérdez_ÉRTÉK; 단독 `.` 줄로 tár_ÉRTÉK |
| `javac`, `java`, `python`, `run` | 기존 saját Java Eszközök·MicroPython·EL0 C++/ELF végrehajt_parancs |

`net test`, `tasks`, `selftest`, `samples`도 유지한다. app_f5044b9b végrehajt_parancs 범위는 [README](fontos_fájl_eb81d7d9.md)와 [Java végrehajt_parancs környezet_5d36e09c](자바실행환경.md)을 참고한다.

```sh
mkdir 작업
cd 작업
echo "안녕하세요" > 인사.txt
echo "반갑습니다" >> 인사.txt
cat < 인사.txt | grep 안녕 | tee 추림.txt | wc -l
cp 인사.txt másol_ÉRTÉK.txt
mv másol_ÉRTÉK.txt Új_név.txt
export Név=누리
echo "$이름: ${PWD}"
false && echo 건너뜀 || echo helyreállít_Állapot
python -c 'print(123)' > KR.txt
echo bevitel_ÉRTÉK | python -c 'import jkoros; print(jkoros.stdin(64))'
echo 'echo "$이름"' > végrehajt_parancs.sh
sh végrehajt_parancs.sh
echo $?
```

## 문법과 Korlát

작은따옴표·큰따옴표·백슬래시, `$NAME`/`${NAME}`/`$?`, szó_ÉRTÉK elülső_kamera_ÉRTÉK `~`, Vonal 주석 `#`, 순차 végrehajt_parancs `;`, állapot végrehajt_parancs `&&`/`||`, 파이프 `|`, bevitel_ÉRTÉK `<`, 새 Kimenet `>`, hozzáfűz_bejegyzés Kimenet `>>`를 제공한다. változó_ÉRTÉK 확장은 Argumentumok 안에서 수행하며 bővítmény_ÉRTÉK 결과를 공백으로 újrapróbál_ÉRTÉK 나누지 않는다. `export`의 값은 felület 안에서만 공유하며 felhasználó ELF의 envp/getenv 환경은 아직 없다.

파이프는 각 단계를 순서대로 실행하고 maximum **16384바이트**를 Tovább_cikk 단계로 넘긴다. 여러 프로세스가 동시에 읽고 쓰는 POSIX 파이프가 아니다. kapacitás_ÉRTÉK 초과는 HIBA 28과 hiba_ÉRTÉK 상태를 반환하고 해당 실행을 중단한다. `<`는 EOF를 제공하며 `>`/`>>`는 stdout만 바꾼다. EL0 fd 2는 képernyő/UART로 출력된다. `2>` 등 번호를 붙인 리다이렉션은 거부한다. 일부 내장 명령의 진단은 stdout을 사용한다. 연결한 프로그램의 `exit N` 진단은 데이터에 섞이지 않도록 생략한다.

`vi`, `edit`, `load`, `gui`, `terminal`, `sh`, `source`에는 파이프와 리다이렉션을 적용할 szám 없다. 리다이렉션 파일을 열지 못하거나 파이프 용량을 초과하면 aktuális_cikk 명령줄을 중단하며, 그 줄의 뒤쪽 `||` 명령도 실행하지 않는다. parancsfájl_ÉRTÉK 파일을 입력할 때 멀티라인 Idézet·이어 쓰기는 제공하지 않는다. `if`/`for`/`while`, FÜGGVÉNY_ÉRTÉK, Parancs 치환, glob, 별칭, 백그라운드 `&`, jobs/fg/bg, 일반 프로세스·신호·PTY는 아직 없다. Bash/POSIX sh 전체 호환으로 표시하지 않는다.

Fájl 64개 × 각 16384바이트, 루트 외 디렉터리 15개, Fájl 서술자 16개, ÚTVONAL maximum UTF-8 63바이트다. társ_ÉRTÉK/절대 경로와 `.`/`..`를 정규화하지만 engedély_ÉRTÉK·심볼릭 링크·마운트·디스크 영속 저장은 없다. **Fájl·디렉터리·változó_ÉRTÉK·기록의 Módosítás 내용은 재부팅하면 사라진다.** felhasználó 실행도 aktuális_cikk felület 경로를 사용한다. Java/Python/C++의 Fájl API는 같은 RAM 저장소를 본다. `/example`의 세 Nyelv 예제와 설명서는 부팅할 때 원본으로 준비된다.

한 명령줄은 4096바이트, 구문 kód_ÉRTÉK 128개, végrehajt_parancs Argumentumok 32개, 변수는 16개(Név 31바이트·ÉRTÉK 255바이트)까지다. felhasználó 프로그램에 전달하는 인수는 기존 ABI대로 maximum 8개·각 255바이트다. Parancs 기록은 1024바이트 이하 줄을 aktuális_ÉRTÉK 16개까지 저장한다.

## 재현 가능한 Tesztek

```sh
make test-shell
make test-desktop
make test-windows
make test-swing
make test
```

felület 시험은 tényleges_adat raspi4b QEMU에서 ÚTVONAL·Fájl·változó_ÉRTÉK·állapot·파이프·리다이렉션·HIBA helyreállít_Állapot·parancsfájl_ÉRTÉK·편집을 검사하고, Java/Python 출력과 Python stdin의 EOF를 확인한다. VNC 시험은 tényleges_adat RFB 클라이언트로 한글 Kulcs_ÉRTÉK·Ctrl rész_egész_ÉRTÉK·명시적 beilleszt_ÉRTÉK·마우스와 게스트 프레임버퍼를 검사한다. Remmina 앱 자체의 자동화 시험과 실물 USB bevitel_ÉRTÉK 시험은 별개다.

결과와 képernyő: [felület KR](build/verification/shell/report.json), [VNC KR](build/verification/desktop/report.json), [Terminál képernyő](build/verification/desktop/vnc-terminal.png). betűkészlet_ÉRTÉK eredet_ÉRTÉK·kivonat_Fájl·라이선스는 [vendor](vendor/README.md)에 있다.

## 마우스로 Méret módosítás_ÉRTÉK

네 모서리의 안쪽 8픽셀에 마우스를 대면 방향에 맞는 대각선 양방향 포인터가
나타난다. **bal 버튼을 누른 채 끌고 놓는다.** jog 버튼으로는 크기가 바뀌지 않는다.
ablak_Cím 표시줄의 나머지 부분은 áthelyez_ÉRTÉK, jog Felülre X는 닫기다.
Minimum 크기는 360×216이며 maximum 크기는 aktuális_cikk képernyő 안에 제한된다.
각 창의 karakter_ÉRTÉK 칸은 `(폭-24)/8`OSZLOP_ÉRTÉK, `(magasság-56)/16`행이다. `terminal size`로 조회한다.

명령줄의 bevitel_ÉRTÉK·kurzor_ÉRTÉK·기록과 vi의 미저장 문서를 유지하며 보이는 영역을 갱신한다.
지난 출력은 저장된 Vonal 단위를 유지하고, 좁아진 창에서 가려진 열은 újrapróbál_ÉRTÉK 넓히면
볼 szám 있다. 과거 Kimenet 전체를 새 너비에 맞춰 재배열하는 기능은 아니다.
크기를 바꾼 BACK_ÉRTÉK 출력되는 글은 새 OSZLOP_ÉRTÉK 수로 줄바꿈한다. vi는 bevitel_ÉRTÉK várj_ÉRTÉK 중에도
SVC 16의 Művelet 3으로 aktuális_cikk Méret(상위 16비트 SOR_ÉRTÉK, 하위 16비트 OSZLOP_ÉRTÉK)를 조회한다.
interaktív tty의 kernel_ÉRTÉK képernyő Kimenet 시간은 felhasználó kalkuláció 기한에서 제외하며, bevitel_ÉRTÉK várj_ÉRTÉK 없이
계산만 반복하는 felhasználó 프로그램의 IDŐ_ÉRTÉK 제한은 유지한다.
커널이 프레임버퍼에 포인터를 그리며, Remmina 중계는 távoli_ÉRTÉK 포인터를 숨겨 중복을 피한다.
로컬 VNC 중계는 alapértelmezett_érték Raw 인코딩을 사용한다.

ellenőriz: `make test-resize` — 640×480·1920×1080에서 네 모서리, bal/jog 버튼,
Minimum·maximum Méret, mutató 복원, bevitel_ÉRTÉK 보존, vi tár_ÉRTÉK·Folytatás bevitel_ÉRTÉK, 창별 크기를 확인한다.
