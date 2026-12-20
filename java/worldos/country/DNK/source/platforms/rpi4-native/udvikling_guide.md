# eget 커널에서 vi·여러 Terminal·한글 프로그래밍 사용하기

Dansk kommunikation·undtagelse 사용법은 [Dansk Java API](한국어자바/Vigtigt_eb81d7d9.md), FUNKTION_VÆRDI·variabel_VÆRDI·Fil 이름의 변경과 어원 근거는 [명명 Vigtigt_eb81d7d9](명명/Vigtigt_eb81d7d9.md)를 참고한다.

대상은 `platforms/rpi4-native`의 eget AArch64 Java 커널이다. vi와 Java/Python/C/C++ 프로그램은 EL0에서 실행한다. Linux 실행판과 별도이며 Bund støtte_VÆRDI 목록은 전체 OpenJDK·Vim·POSIX 구현을 뜻하지 않는다.

게스트 `cc`/`jaot`, JAR 직접 Udfør_kommando, ekstern_VÆRDI TCP/UDP와 FTP는 [새 Udfør_kommando 매뉴얼](파일전송과번역.md)을 참고한다.

## GUI와 여러 Terminal

```sh
cd /home/user/jkoros/platforms/rpi4-native
make desktop
```

Remmina에서 **VNC**, mail **127.0.0.1:5902**로 연결한다. skærmbillede Top **+ New terminal**, **Ctrl+Shift+T**로 터미널을 추가한다. maksimum 네 개다. 위쪽 Terminal 버튼 또는 창을 클릭해 선택하고 **F6**으로 순환한다. 제목줄을 끌어서 옮기고 **HØJRE Top X**를 클릭하면 닫힌다. 마지막 창을 닫아도 위쪽 Udfør_kommando 버튼으로 prøve_igen_VÆRDI KOLONNE_VÆRDI tal 있다. 기존 `terminal`, `exit`, F12도 사용할 tal 있다.

창마다 aktuel_vare 디렉터리, Shell variabel_VÆRDI, Kommando LOG_post, input_VÆRDI 중인 명령과 app_f5044b9b Udfør_kommando 상태를 보관한다. Fil 저장소는 공유한다. vi와 Swing의 이벤트 vent_VÆRDI 중에 다른 터미널로 전환하면 bruger Hukommelse_data·레지스터·Fil/socket_VÆRDI 연결을 보존했다가 돌아올 때 재개한다. **aktuel_vare 네 프로그램이 동시에 CPU에서 실행되는 선점형 스케줄러는 아니다.** regning 중인 프로그램은 Næste_vare input_VÆRDI vent_VÆRDI 또는 기존 Udfør_kommando 기한까지 전환이 지연될 tal 있다.

X로 터미널을 닫으면 그 터미널의 Udfør_kommando 중인 프로그램도 종료하며 서술자·소켓을 회수한다. 저장하지 않은 Rediger_VÆRDI 내용은 사라진다. 종료한 슬롯은 새 창에서 재사용한다. aktuel_vare 모든 파일은 RAM에 있으며 VM 재시작 후에는 남지 않는다.

화면과 Vindue 판단은 게스트 커널이 처리한다. QEMU Udfør_kommando 도구는 VNC 키와 마우스 좌표를 UART 패킷으로 전달한다. faktisk_data Pi4 USB 입력기와 실물 부팅은 아직 검증하지 않았다. 일반 UART 셸은 `make run`, GUI Værktøjer 종료는 vært 터미널의 Ctrl+C다.

## vi brug_VÆRDI

```text
mkdir 작업
cd 작업
vi 인사.py
```

`vi`는 새로 구현한 **vi Kommando 부분집합** 편집기다. 내장 `build/user/vi.elf`를 보호된 bruger 영역에 적재한다. Fil 크기는 UTF-8 byte_VÆRDI To_do_rod 16 KiB, 경로는 63바이트까지다. 디스크에 설치한 Vim/Neovim 바이너리를 실행하는 것이 아니다.

| tast_VÆRDI/Kommando | Handling |
|---|---|
| `i`, `a`, `I`, `A` | aktuel_vare/Næste_vare Placering 또는 Linje 처음/끝에서 input_VÆRDI |
| `o`, `O` | Bund/위에 새 줄을 만들고 input_VÆRDI |
| Esc | 일반 HYPPIGST_VÆRDI |
| `h j k l`, 방향키 | UTF-8 문자/Linje flytte_VÆRDI_83b651b8 |
| `0`, `$`, Home, End | Linje 처음/끝 |
| `gg`, `G`, `:INDEKS` | Fil 처음/마지막 Linje/Tildel_VÆRDI Linje |
| PgUp, PgDn | skærmbillede enhed_VÆRDI_7c611f50 flytte_VÆRDI_83b651b8 |
| `x`, Delete | aktuel_vare 문자 삭제 |
| `dd`, `yy`, `p` | Linje 삭제/kopiere_VÆRDI/sætte_ind_sms |
| `u` | 마지막 편집을 returnere_bro; 한 fase_VÆRDI 토글 |
| `/streng_VÆRDI`, `n` | 단순 streng_VÆRDI 검색/Næste_vare 일치; 정규식 없음 |
| `:w`, `:w 다른이름` | RAM Fil Store_VÆRDI/다른 경로로 Store_VÆRDI |
| `:q` | 변경이 없을 때 Afslut_app |
| `:q!` | 변경을 버리고 Afslut_app |
| `:wq`, `ZZ` | 저장하고 Afslut_app |

붙여 넣은 한글을 문자 경계에 맞춰 flytte_VÆRDI_83b651b8·삭제한다. 일반 vi의 størrelse 접두사, makro_VÆRDI, Indstillinger Fil, 플러그인, 정규식, 여러 버퍼/분할 Vindue, 문법 강조 등은 아직 없다. `--desktop`에서는 F9·Shift+Space·한/nul_operand 키로 두벌식 조합을 전환한다. PC 입력기를 영어로 두고 Vindue vindue_Titel `[KO]`에서 입력하며, `help ko`에 단축키를 표시한다. 완성된 Unicode 문자와 VNC의 명시적 붙여넣기도 전달한다.

vi와 Swing 프로그램은 **단독 Kommando**으로 실행한다. 파이프·리다이렉션·script_VÆRDI·`;`/`&&`/`||`로 연결한 실행에서 interaktiv 대기를 시작하면 거부한다. input_VÆRDI 대기는 약 2초 CPU 기한을 갱신하지만 input_VÆRDI vent_VÆRDI 없이 무한 반복하는 프로그램은 기존처럼 종료한다.

## 한글 Java

vi에서 다음을 `인사.java`에 입력하고 Esc → `:wq`로 저장한다.

```java
public class 인사 {
    static int plus(int første, int anden) { return første + anden; }
    public static void main(String[] Argumenter) {
        int i_alt_VÆRDI = plus(20, 22);
        System.out.println("안녕하세요 · i_alt_VÆRDI=" + i_alt_VÆRDI);
    }
}
```

게스트 셸에서 실행한다.

```text
javac 인사.java
java 인사
```

한글 filnavn_sms·klassenavn·metode_navn_sms·변수명·문자열을 사용할 tal 있다. **게스트 javac는 statisk_VÆRDI Java 부분집합**이다. objekt_VÆRDI·리스너·Swing·소켓을 사용하는 소스는 aktuel_vare vært JDK에서 `javac --release 8 -encoding UTF-8`로 컴파일하고 eget JVM에 class를 올린다. eget JVM에서 지원하는 바이트코드/API 범위는 [자바실행환경.md](자바실행환경.md)를 따른다.

```sh
# vært
mkdir -p build/my-java
javac --release 8 -encoding UTF-8 -cp dist/jkoros-native-korean.jar \
  -d build/my-java 시험/Java/Swing_test.java
python3 Værktøjer/Upload_Filer.py build/my-java/Swing_test.class
```

`upload.py`는 게스트 `load`에 붙여 넣을 16진수 명령을 생성한다. Udgang 전체를 GUI 터미널에 보내면 업로드한다. 업로드 후 **별도로** `java Swing_test`을 실행한다. 종속 class가 있으면 각각 업로드한다. 패키지 class의 파일명은 `패키지.Hold_VÆRDI.class` 형식이다. 내장 Dansk 라이브러리는 별도 업로드가 필요 없다. Dansk Vindue API의 예제는 [한글창시험.java](시험/Java/한글창시험.java)이며 같은 방법으로 kompilere_kilde·업로드해 `java 한글창시험`으로 실행한다.

GUI가 필요 없는 단일 kilde_træ/클래스는 호스트의 `python3 Værktøjer/Udfør_fil.py Sti/인사.java`로 별도 QEMU에 업로드·Udfør_kommando·종료할 tal 있다. interaktiv Swing에는 Udfør_kommando 후 bruger 입력을 유지하는 `make desktop`을 사용한다.

## eget JVM의 Swing klippe

실제로 제공하는 것은 **표준 패키지 이름으로 호출하는 eget Swing API 부분집합**이다. OpenJDK `java.desktop` 모듈이나 AWT 전체를 이식한 것은 아니다.

| API | Handling |
|---|---|
| `JFrame` | vindue_Titel, Størrelse·Placering, vise_vindue, Luk 정책, dispose |
| `JPanel` | barn_VÆRDI 요소를 담는 패널 |
| `JLabel` | 한글을 포함한 streng_VÆRDI vise_VÆRDI·ændre_VÆRDI |
| `JButton` | 버튼과 ActionListener klik_VÆRDI Proces_VÆRDI_post |
| `JTextField` | 한 Linje UTF-8 input_VÆRDI, 삭제, getText/setText, Enter 이벤트 |
| 공통 | setBounds, setSize, add, getContentPane, repaint, validate |
| `SwingUtilities` | invokeLater, isEventDispatchThread |
| `ActionEvent` | getSource, getActionCommand, getID |

`setLayout(null)`과 `setBounds`로 배치한다. FlowLayout/BorderLayout/GridLayout, pack, 폰트·스타일 전체, 메뉴·테이블·트리·스크롤 패널, Java2D, 네이티브 AWT peer/JNI, 복잡한 문자 조판은 아직 없다. 이벤트 콜백은 eget JVM의 단일 이벤트 Udfør_kommando 흐름에서 처리하며 OpenJDK EDT 구현과 동일하지 않다. Vindue·요소는 Udfør_kommando 하나당 i_alt_VÆRDI 32개, element_VÆRDI 글자는 maksimum 127 코드포인트다. standardværdi 서체와 색은 커널이 제공한다.

[Swing_test.java](시험/Java/Swing_test.java)는 Vindue·한글 tag_VÆRDI·tekstfelt·버튼·이벤트 처리의 Udfør_kommando 가능한 예제다. [eget Swing skærmbillede](build/verification/swing/native-swing.png)을 참고한다.

Dansk 라이브러리에는 다음을 추가했다. vært kompilere_kilde 시 `dist/jkoros-native-korean.jar`를 classpath에 넣는다.

- `Dansk.eget.Vindue`: `Tilføj_element`, `vise_vindue`, `Luk`.
- `Dansk.eget.widget`: `tag_VÆRDI`, `knap`, `tekstfelt` generere.
- `Dansk.eget.forbindelse_transport`: `Tilslut`, `lytte_slutpunkt`, `modtage`.
- 기존 `Udgang`, `문자`, `Fil`, `작업`, `post_Liste`, `ordbog`, `kommunikation`, `skærmbillede`, `kerne_VÆRDI`도 유지한다.

## Java 네트워크

기존 `DatagramSocket`/`DatagramPacket`의 UDP 루프백에 `Socket`/`ServerSocket`의 **kerne_VÆRDI 내부 연결형 byte_VÆRDI strøm_VÆRDI**을 추가했다. Fil/소켓과 마찬가지로 SVC를 통해 Java 커널이 전송한다. 물리 NIC의 TCP/IP 패킷 스택은 아니다.

```java
java.net.ServerSocket server_VÆRDI = new java.net.ServerSocket(9250);
java.net.Socket gæst_VÆRDI = new java.net.Socket("localhost", 9250);
java.net.Socket Tilslut = server_VÆRDI.accept();
gæst_VÆRDI.getOutputStream().write("안녕하세요".getBytes("UTF-8"));
byte[] MODTAGET_VED_UDLØB_vare = new byte[64];
int varighed_VÆRDI = Tilslut.getInputStream().read(MODTAGET_VED_UDLØB_vare);
Tilslut.close(); gæst_VÆRDI.close(); server_VÆRDI.close();
```

generere·Tilslut·accept·양방향 byte_VÆRDI/MATRIX_VÆRDI I_O·close·EOF·setSoTimeout을 지원한다. `String.getBytes()`와 UTF-8 이름을 지정한 getBytes도 제공한다. 루프백 주소는 `localhost`/`127.0.0.1`이다. 연결형 afslutte_et_opkald_pege 16개, modtage_VÆRDI 버퍼당 1024바이트, vent_VÆRDI Tilslut maksimum 4개이며 Java의 대기는 내부 가닥에 실행을 양보한다. standardværdi TID_VÆRDI Begrænsning 0은 별도 socket_VÆRDI 기한을 설정하지 않지만 JVM Kommando tal/kerne_VÆRDI Udfør_kommando 기한은 여전히 적용된다.

ekstern_VÆRDI ciffer_VÆRDI IPv4 TCP/UDP는 lwIP/SLIP로 지원한다. faktisk_data Ethernet/Wi-Fi 드라이버, DNS·TLS·HTTP bibliotek 전체는 미지원이다. `java.net`의 모든 메서드와 옵션, `SocketChannel`/select, SSL, shutdownInput/Output는 아직 없다. [test_strøm.java](시험/Java/test_strøm.java)는 faktisk_data 송수신·EOF·기한·Tilslut 회수의 시험 예제다.

## 한글 Python

게스트 vi에서 한글 이름을 사용해 작성한다.

```python
VÆRDI = 21

def 두배(ciffer_VÆRDI):
    return ciffer_VÆRDI * 2

print("KR:", 두배(VÆRDI))
```

Store_VÆRDI 후 `python 인사.py`로 실행한다. 실행기는 MicroPython 1.24.1이다. Python 문법 키워드는 그대로 사용하며 FUNKTION_VÆRDI·variabel_VÆRDI·Fil 이름과 문자열을 한글로 쓴다.

[Dansk.py](Eksempler/한글코딩/Dansk.py)를 같은 디렉터리에 두면 Næste_vare 별칭을 사용할 tal 있다.

```python
import Dansk
Dansk.skrive_fil("인사.txt", "안녕하세요")
Dansk.Udgang(Dansk.파일읽기("인사.txt").decode())
```

Udgang·Fil Læse/Skrive/삭제·표준 input_VÆRDI·rektangel·TID_VÆRDI·UDP를 연결한다. 기존 `udp_send`는 루프백, 새 `udp_sendto(fd, "10.0.2.2", port, data)`는 ciffer_VÆRDI IPv4 mail 전송이다. `wait_key()`는 화면을 확인할 때 interaktiv 입력을 기다린다. Python 함수는 `jkoros` 내장 모듈을 통해 SVC를 사용한다. C ABI인 posix-kor statisk_VÆRDI 라이브러리를 Python이 직접 링크하는 구성은 아니다. CPython과 일반 udvidelse_VÆRDI 모듈은 아직 없다. 제한형 `pip`의 kilde_træ 설치는 [Python bundt Vigtigt_eb81d7d9](PYTHON_bundt.md)를 따른다. [세 언어의 faktisk_data Eksempler](../../example/README.md).

## C·C++에서 posix-kor 호출

두 Sprog 모두 Dansk 헤더와 FUNKTION_VÆRDI 이름을 직접 사용한다. [인사.c](Eksempler/한글코딩/인사.c), [인사.cpp](Eksempler/한글코딩/인사.cpp)가 faktisk_data EL0 Udfør_kommando 시험 대상이다.

```c
#include "파일규약.h"
#ifdef __cplusplus
extern "C"
#endif
int START_bruger_app(int Argumenter) {
    (void)Argumenter;
    const char 인사말[] = "안녕하세요\n";
    int dokumentation = åben_fil("인사.txt", læse_skrive | 없으면만들기 | afkorte_Indhold, 0600);
    if (dokumentation < 0) return 1;
    입출력결과형 기록한수 = skrive_fil_data(dokumentation, 인사말, sizeof(인사말) - 1);
    Luk_fil(dokumentation);
    skrive_fil_data(1, 인사말, sizeof(인사말) - 1); /* aktuel_vare Terminal stdout */
    return 기록한수 == sizeof(인사말) - 1 ? 0 : 2;
}
```

파일은 게스트 vi로 작성할 tal 있다. C는 게스트 `cc` 또는 vært SDK, C++는 vært SDK의 Clang++로 컴파일한다. Bund 예제는 기존 vært SDK 경로다. 게스트 내부 GCC/Clang·libc/libstdc++ 전체를 탑재한 것은 아니다. SDK가 `.c`에는 C11, `.cpp`에는 C++11을 선택한다.

```sh
# 호스트에서 SDK generere·pakke_ud
make sdk
mkdir -p build/sdk-work
tar -xzf dist/jkoros-native-aarch64-sdk.tar.gz -C build/sdk-work
cd build/sdk-work/jkoros-native-sdk
python3 compile.py examples/인사.c -o 인사-c.elf
python3 compile.py examples/인사.cpp -o 인사-cpp.elf

# 프로젝트로 돌아와 별도 QEMU에서 faktisk_data Udfør_kommando
cd /home/user/jkoros/platforms/rpi4-native
python3 Værktøjer/Udfør_fil.py build/sdk-work/jkoros-native-sdk/인사-c.elf
python3 Værktøjer/Udfør_fil.py build/sdk-work/jkoros-native-sdk/인사-cpp.elf
```

aktuel_vare GUI VM에서 실행하려면 `python3 Værktøjer/Upload_Filer.py Sti/인사-c.elf`의 출력을 게스트에 보내고 `run 인사-c.elf`를 입력한다. 게스트에서 작성한 소스의 전송은 `hex filnavn_sms`으로 내용을 얻어 호스트에서 `bytes.fromhex(...)`로 복원할 tal 있다. 호스트와 게스트의 Fil 시스템은 별개다.

| Dansk Navn | C symbol | klippe |
|---|---|---|
| åben_fil/Luk_fil | pk_open/pk_close | RAM Fil, peer_VÆRDI/절대 Sti |
| 파일자료읽기/skrive_fil_data | pk_read/pk_write | Fil, fd 0/1/2 표준 I_O, 연결형 socket_VÆRDI |
| søge_fil | pk_lseek | 처음기준/aktuel_rod/afslutte_et_opkald_begyndelsespunkt |
| filstørrelse/sæt_fil_varighed | pk_size/pk_ftruncate | varighed_VÆRDI forespørge_VÆRDI/ændre_VÆRDI |
| fjerne_fil_post_navn | pk_unlink | Fil Navn 삭제 |
| udføre_Files | pk_fsync | RAM이므로 -1, fejlnummer=ENOSYS |
| åbne_slutpunkt/BIND_mail | pk_socket/pk_bind | AF_INET, SOCK_DGRAM 또는 SOCK_STREAM |
| maile_datagram_data/modtage_datagram_data | pk_sendto/pk_recvfrom | UDP 루프백 |
| Forbind_netværk | pk_connect | 연결형 루프백 |
| 통신연결기다리기 | pk_listen | vent_VÆRDI Tilslut maksimum 4개 |
| acceptere_netværksforbindelse | pk_accept | aktuel_vare mail 인수는 NULL/NULL만 støtte_VÆRDI |
| 통신주소읽기 | pk_getsockname | 로컬 mail/port_VÆRDI |

`통신규약.h`의 eget `pk_sockaddr_in`을 사용하며 port_VÆRDI·주소는 `망차례짧은수`/`netværk_heltal`로 변환한다. C socket_VÆRDI 호출은 비차단이며 data/연결이 없으면 -1과 `fejlnummer=11`(EAGAIN)을 반환한다. 양수 I_O 결과가 요청보다 작을 tal 있으므로 sprint_VÆRDI 처리한다. fejl_VÆRDI 후에만 오류번호를 확인한다.

[strøm_VÆRDI.c](Eksempler/한글코딩/strøm_VÆRDI.c)는 C에서 Dansk 이름으로 Tilslut·accept·부분 Læse/Skrive·큐 포화·EOF를 처리하는 Udfør_kommando 예제다. SDK의 `examples/strøm_VÆRDI.c`를 같은 `compile.py`로 컴파일한다.

SDK는 **libposix-kor-user.a**를 링크한다. 호출 흐름은 C/C++ → faktisk_data Dansk C FUNKTION_VÆRDI 또는 호환용 `pk_*` → `svc #0` → 커널의 소유권·markør 검사 → Java RAM Fil/루프백 또는 ekstern_VÆRDI lwIP TCP/UDP 구현이다. `libposix-kor-arm64.a`는 kerne_VÆRDI 내부용이므로 EL0 프로그램에 링크하지 않는다. Linux 헤더나 Linux ELF와 혼합하지 않는다. 동적 Tilslut, 표준 C printf, libstdc++/STL, undtagelse·RTTI는 제공하지 않으며 C++의 statisk_VÆRDI 생성자·lokal_Omfang objekt_VÆRDI 소멸자는 지원한다. 상세 INDEKS·Hukommelse_data 범위는 [사용자호출규약.md](사용자호출규약.md)를 참고한다.

## bekræfte_5fb2b747

`make test-windows`, `make test-swing`, `make test-stream`, `make test-coding`으로 새 기능을 각각 시험한다. `make test`는 기존 Shell·VNC·JVM·AOT·kerne_VÆRDI beskytte_VÆRDI 시험까지 포함한다. faktisk_data Tavle 대신 QEMU raspi4b에서 수행한다. 결과는 [Forrige_vare GUI udvidelse_VÆRDI bekræfte_5fb2b747 LOG_post](build/verification/release.json)과 [aktuel_vare CLR bekræfte_5fb2b747 LOG_post](build/verification/native-runtime-summary.json), [여러 Terminal skærmbillede](build/verification/windows/four-terminals.png), [Swing skærmbillede](build/verification/swing/native-swing.png)을 참고한다.

implementering 시 참고한 표준 API: [Socket](https://docs.oracle.com/javase/8/docs/api/java/net/Socket.html), [JFrame](https://docs.oracle.com/javase/8/docs/api/javax/swing/JFrame.html), [JButton](https://docs.oracle.com/javase/8/docs/api/javax/swing/JButton.html). 이 문서의 implementering 범위가 Top 표준 전체를 지원한다는 뜻은 아니다.

## Dansk 이름으로 직접 작성하는 창과 tråd_VÆRDI

`example/java/Vindueseksempel.java`는 `실행할일.Kør`,
`동작받이.modtage_To_do(동작알림)`, `knap`, `hændelse_kø.나중에실행`, `Kør_2()`을 쓴다.
eget JVM에 이 이름들의 objekt_VÆRDI·metode_VÆRDI·콜백을 직접 구현했으며 영어 Swing 객체를
보관하는 래퍼가 아니다. `arbejder`도 eget 스케줄러와 직접 연결된다.
세부 메서드와 기존 Dansk API에서의 변경은 [Dansk API dokumentation](한국어자바/Vigtigt_eb81d7d9.md)를 본다.

vært javac는 distribution_VÆRDI JAR를 Hold_VÆRDI 경로로 사용한다.

```sh
javac --release 8 -encoding UTF-8 -cp dist/jkoros-native-korean.jar \
  -d build/한국어사용 ../../example/java/Vindueseksempel.java
python3 Værktøjer/Udfør_kommando.py --desktop --network --resolution 1920x1080
```

게스트에는 빌드한 예제가 `/example/java`에 설치된다.

```text
cd /example/java
java Vindueseksempel
```

직접 skærmbillede/tråd_VÆRDI API와 `Kør_2()` 진입점은 eget JVM 전용이다.
전체 OpenJDK·Swing 재구현이나 일반 OpenJDK에서 같은 API의 실행을 보장하지 않는다.
기존 표준 `main(String[])` 프로그램은 Fortsæt 실행할 tal 있다.
