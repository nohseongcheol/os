# własny ARM64 커널의 ekran rozdzielczość_WARTOŚĆ

QEMU Wykonaj_polecenie 위치는 `jkoros/platforms/rpi4-native`다. 커널을 빌드한 BACK_WARTOŚĆ 다음과 같이 실행한다.

```bash
make build
python3 narzędzia/Wykonaj_polecenie.py --desktop --network --resolution 1920x1080
```

Remmina의 **VNC** Połącz 주소는 `127.0.0.1:5902`다. 이미 Wykonaj_polecenie 중인 VM은 종료하고 새 옵션으로 다시 시작한다. ekran 전체가 보이지 않으면 Remmina에서 ekran wyrównać_granica 또는 전체 화면을 선택한다. 이 옵션은 게스트의 rzeczywisty_dane piksel 수를 바꾼다.

`--resolution`은 일반 UART Wykonaj_polecenie, `--desktop`, `--vnc`, `--display`에서 동일하게 적용된다. `--network`와 함께 사용할 identyfikator 있다. szerokość 640~1920, wysokość_WARTOŚĆ 480~1080을 허용하며 기본값은 640×480이다. 1280×720과 1920×1080도 선택할 identyfikator 있다.

```bash
make desktop RESOLUTION=1920x1080
python3 narzędzia/Wykonaj_polecenie.py --resolution 1280x720 --vnc 127.0.0.1:2
```

rozruch_maszyny 로그는 rzeczywisty_dane 할당된 크기를 표시한다.

```text
FRAMEBUFFER PASS 1920x1080 RGB32 (drawing only)
```

interpretator_poleceń 바탕과 위쪽 막대는 ekran 전체를 채운다. 터미널은 PRAWY 아래까지 끌어서 이동하고 X로 닫을 identyfikator 있다. interpretator_poleceń Okno Rozmiar(568×360)와 czcionka_WARTOŚĆ 크기는 유지되므로 넓어진 화면에 여러 창을 배치할 identyfikator 있다. Swing 부분집합의 `setLocationRelativeTo(null)`도 rzeczywisty_dane ekran 가운데를 사용한다. rozruch_maszyny BACK_WARTOŚĆ 해상도를 바꾸는 기능은 제공하지 않는다.

## 프로그램에서 ekran Rozmiar Odczyt

| Język | polski 호출 |
|---|---|
| Java | `polski.własny.ekran.szerokość()`, `ekran.wysokość_WARTOŚĆ()`, `ekran.usunąć_wpis(barwa)` |
| C | `<화면규약.h>`의 `화면너비()`, `화면높이()`, `rysować_prostokąt(...)` |
| C++ SDK | `호출.h`의 `화면너비읽기()`, `화면높이읽기()`, `화면사각형(...)` |
| Python | `from polski import 화면크기, rysować_prostokąt`; `szerokość, wysokość_WARTOŚĆ = 화면크기()` |

C 함수는 makro_WARTOŚĆ 별칭이 아닌 rzeczywisty_dane 함수다. przestrzeń_użytkownika 호출 22로 크기를 조회하며, 그리기 호출 13과 GUI 호출 20은 rzeczywisty_dane ekran 경계를 검사한다. 프레임버퍼 주소는 przestrzeń_użytkownika 프로그램에 노출하지 않는다. ekran 밖의 요청은 오류를 반환한다.

게스트 `javac`에서는 `polski.własny.ekran.szerokość()`처럼 전체 이름으로 호출한다. 지원하는 źródło_drzewo 문법에 맞춰 색상 상수는 십진수로 쓴다. Do_dołu 호출은 rozruch_maszyny 해상도와 관계없이 마지막 화소를 그린다.

```java
int szerokość = polski.własny.ekran.szerokość();
int wysokość_WARTOŚĆ = polski.własny.ekran.wysokość_WARTOŚĆ();
polski.własny.ekran.prostokąt(szerokość - 1, wysokość_WARTOŚĆ - 1, 1, 1, 255);
```

`ekran` 클래스의 프레임버퍼 호출은 własny JVM 전용이다. 이 API의 wyjątek Proces_WARTOŚĆ_wpis 시험은 host `javac --release 8`로 컴파일한 class를 własny JVM에서 실행한다. 게스트 컴파일러의 일반적인 `try/catch` 문법 지원을 추가한 것은 아니다.

## Raspberry Pi 4 SD rozruch_maszyny

```bash
make image RESOLUTION=1920x1080
```

생성되는 `dist/jkoros-native-rpi4.img`와 `dist/jkoros-native-rpi4-boot.zip`에 1080p 설정이 들어간다. SD OBRAZ_WARTOŚĆ 생성은 640×480, 1280×720, 1920×1080을 지원한다. 이미 펼친 rozruch_maszyny 파일을 수정할 경우 `config.txt`의 `[pi4]`에 Do_dołu 값을 사용한다.

```ini
max_framebuffer_width=1920
max_framebuffer_height=1080
framebuffer_width=1920
framebuffer_height=1080
hdmi_group=1
hdmi_mode=16
```

커널은 [Raspberry Pi skrzynka_pocztowa wartość_kontraktu](https://github.com/raspberrypi/firmware/wiki/Mailbox-property-interface)의 bieżący_towar ekran Rozmiar 조회와 ekran przydzielić_Pamięć 응답을 사용한다. 응답의 Rozmiar·RGB32 format_WARTOŚĆ·한 줄의 bajt_WARTOŚĆ identyfikator·przydzielić_Pamięć 용량을 확인하고, 반환된 wiersz_wejścia 간격으로 그린다. stan_początkowy 조회에 실패하거나 wsparcie_WARTOŚĆ 범위를 벗어나면 640×480을 요청한다. HDMI 설정은 [공식 펌웨어 ekran Ustawienia Dokumentacja](https://www.raspberrypi.com/documentation/computers/legacy_config_txt.html)를 따른다. rzeczywisty_dane Pi 4와 모니터 조합에서의 HDMI 부팅은 아직 검증하지 않았다.

## walidować

```bash
make test-resolution
```

시험은 각 해상도에서 rzeczywisty_dane VNC ekran 크기와 픽셀, interpretator_poleceń przeciągnąć_WARTOŚĆ·Zamknięte, C/Java 게스트 kompilować_źródło, Python Wykonaj_polecenie, PRAWY Do_dołu 픽셀과 ekran granica_WARTOŚĆ błąd, Swing środek układ_konsolidacji·przycisk·Zamknięte, GUI와 FTP 동시 사용을 확인한다. 결과와 ekran 캡처는 `build/verification/resolution/`에 저장한다.
