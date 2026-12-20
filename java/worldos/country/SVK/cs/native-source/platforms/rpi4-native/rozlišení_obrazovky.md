# vlastní ARM64 커널의 obrazovka řešení_HODNOTA

QEMU Provést_příkaz 위치는 `jkoros/platforms/rpi4-native`다. 커널을 빌드한 BACK_HODNOTA 다음과 같이 실행한다.

```bash
make build
python3 nástroje/Provést_příkaz.py --desktop --network --resolution 1920x1080
```

Remmina의 **VNC** Připojit 주소는 `127.0.0.1:5902`다. 이미 Provést_příkaz 중인 VM은 종료하고 새 옵션으로 zkusit_znovu_HODNOTA 시작한다. obrazovka 전체가 보이지 않으면 Remmina에서 obrazovka zarovnat_mez 또는 전체 화면을 선택한다. 이 옵션은 게스트의 skutečný_data pixel 수를 바꾼다.

`--resolution`은 일반 UART Provést_příkaz, `--desktop`, `--vnc`, `--display`에서 동일하게 적용된다. `--network`와 함께 사용할 číslo 있다. šířka 640~1920, výška_HODNOTA 480~1080을 허용하며 기본값은 640×480이다. 1280×720과 1920×1080도 선택할 číslo 있다.

```bash
make desktop RESOLUTION=1920x1080
python3 nástroje/Provést_příkaz.py --resolution 1280x720 --vnc 127.0.0.1:2
```

spuštění_stroje 로그는 skutečný_data 할당된 크기를 표시한다.

```text
FRAMEBUFFER PASS 1920x1080 RGB32 (drawing only)
```

interpret_příkazů 바탕과 위쪽 막대는 obrazovka 전체를 채운다. 터미널은 právo 아래까지 끌어서 이동하고 X로 닫을 číslo 있다. interpret_příkazů Okno Velikost(568×360)와 písmo_HODNOTA 크기는 유지되므로 넓어진 화면에 여러 창을 배치할 číslo 있다. Swing 부분집합의 `setLocationRelativeTo(null)`도 skutečný_data obrazovka 가운데를 사용한다. spuštění_stroje BACK_HODNOTA 해상도를 바꾸는 기능은 제공하지 않는다.

## 프로그램에서 obrazovka Velikost Čtení

| Jazyk | čeština 호출 |
|---|---|
| Java | `čeština.vlastní.obrazovka.šířka()`, `obrazovka.výška_HODNOTA()`, `obrazovka.vymazat_položka(barva)` |
| C | `<화면규약.h>`의 `화면너비()`, `화면높이()`, `kreslit_obdélník(...)` |
| C++ SDK | `호출.h`의 `화면너비읽기()`, `화면높이읽기()`, `화면사각형(...)` |
| Python | `from čeština import 화면크기, kreslit_obdélník`; `šířka, výška_HODNOTA = 화면크기()` |

C 함수는 makro_HODNOTA 별칭이 아닌 skutečný_data 함수다. uživatelský_prostor 호출 22로 크기를 조회하며, 그리기 호출 13과 GUI 호출 20은 skutečný_data obrazovka 경계를 검사한다. 프레임버퍼 주소는 uživatelský_prostor 프로그램에 노출하지 않는다. obrazovka 밖의 요청은 오류를 반환한다.

게스트 `javac`에서는 `čeština.vlastní.obrazovka.šířka()`처럼 전체 이름으로 호출한다. 지원하는 zdroj_strom 문법에 맞춰 색상 상수는 십진수로 쓴다. Dole 호출은 spuštění_stroje 해상도와 관계없이 마지막 화소를 그린다.

```java
int šířka = čeština.vlastní.obrazovka.šířka();
int výška_HODNOTA = čeština.vlastní.obrazovka.výška_HODNOTA();
čeština.vlastní.obrazovka.obdélník(šířka - 1, výška_HODNOTA - 1, 1, 1, 255);
```

`obrazovka` 클래스의 프레임버퍼 호출은 vlastní JVM 전용이다. 이 API의 výjimka Proces_HODNOTA_položka 시험은 hostit `javac --release 8`로 컴파일한 class를 vlastní JVM에서 실행한다. 게스트 컴파일러의 일반적인 `try/catch` 문법 지원을 추가한 것은 아니다.

## Raspberry Pi 4 SD spuštění_stroje

```bash
make image RESOLUTION=1920x1080
```

생성되는 `dist/jkoros-native-rpi4.img`와 `dist/jkoros-native-rpi4-boot.zip`에 1080p 설정이 들어간다. SD image_HODNOTA 생성은 640×480, 1280×720, 1920×1080을 지원한다. 이미 펼친 spuštění_stroje 파일을 수정할 경우 `config.txt`의 `[pi4]`에 Dole 값을 사용한다.

```ini
max_framebuffer_width=1920
max_framebuffer_height=1080
framebuffer_width=1920
framebuffer_height=1080
hdmi_group=1
hdmi_mode=16
```

커널은 [Raspberry Pi poštovní_schránka hodnota_smlouvy](https://github.com/raspberrypi/firmware/wiki/Mailbox-property-interface)의 dobrá_zboží obrazovka Velikost 조회와 obrazovka přidělit_Storage 응답을 사용한다. 응답의 Velikost·RGB32 formát_HODNOTA·한 줄의 bajt_HODNOTA číslo·přidělit_Storage 용량을 확인하고, 반환된 vstupní_řádek 간격으로 그린다. počáteční_stav 조회에 실패하거나 vzpěra_HODNOTA 범위를 벗어나면 640×480을 요청한다. HDMI 설정은 [공식 펌웨어 obrazovka Nastavení Dokumentace](https://www.raspberrypi.com/documentation/computers/legacy_config_txt.html)를 따른다. skutečný_data Pi 4와 모니터 조합에서의 HDMI 부팅은 아직 검증하지 않았다.

## ověřit_5fb2b747

```bash
make test-resolution
```

시험은 각 해상도에서 skutečný_data VNC obrazovka 크기와 픽셀, interpret_příkazů přetáhnout_HODNOTA·Zavřené, C/Java 게스트 kompilovat_zdroj, Python Provést_příkaz, právo Dole 픽셀과 obrazovka mez_HODNOTA chyba, Swing střed rozvržení_spojování·tlačítko·Zavřené, GUI와 FTP 동시 사용을 확인한다. 결과와 obrazovka 캡처는 `build/verification/resolution/`에 저장한다.
