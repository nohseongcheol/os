# oma ARM64 커널의 kuvaruutu tarkkuus_ARVO

QEMU Suorita_komento 위치는 `jkoros/platforms/rpi4-native`다. 커널을 빌드한 BACK_ARVO 다음과 같이 실행한다.

```bash
make build
python3 työkalut/Suorita_komento.py --desktop --network --resolution 1920x1080
```

Remmina의 **VNC** Yhdistä 주소는 `127.0.0.1:5902`다. 이미 Suorita_komento 중인 VM은 종료하고 새 옵션으로 yrittää_uudelleen_ARVO 시작한다. kuvaruutu 전체가 보이지 않으면 Remmina에서 kuvaruutu tasaa_rajattu_alue 또는 전체 화면을 선택한다. 이 옵션은 게스트의 todellinen_data kuvapiste 수를 바꾼다.

`--resolution`은 일반 UART Suorita_komento, `--desktop`, `--vnc`, `--display`에서 동일하게 적용된다. `--network`와 함께 사용할 numero 있다. leveys 640~1920, korkeus 480~1080을 허용하며 기본값은 640×480이다. 1280×720과 1920×1080도 선택할 numero 있다.

```bash
make desktop RESOLUTION=1920x1080
python3 työkalut/Suorita_komento.py --resolution 1280x720 --vnc 127.0.0.1:2
```

koneen_käynnistys 로그는 todellinen_data 할당된 크기를 표시한다.

```text
FRAMEBUFFER PASS 1920x1080 RGB32 (drawing only)
```

komentotulkki 바탕과 위쪽 막대는 kuvaruutu 전체를 채운다. 터미널은 OIKEA 아래까지 끌어서 이동하고 X로 닫을 numero 있다. komentotulkki Ikkuna Koko(568×360)와 fontti_ARVO 크기는 유지되므로 넓어진 화면에 여러 창을 배치할 numero 있다. Swing 부분집합의 `setLocationRelativeTo(null)`도 todellinen_data kuvaruutu 가운데를 사용한다. koneen_käynnistys BACK_ARVO 해상도를 바꾸는 기능은 제공하지 않는다.

## 프로그램에서 kuvaruutu Koko Luku

| Kieli | suomi 호출 |
|---|---|
| Java | `suomi.oma.kuvaruutu.leveys()`, `kuvaruutu.korkeus()`, `kuvaruutu.poistaa_merkintä_c8dbc399(väri)` |
| C | `<화면규약.h>`의 `화면너비()`, `화면높이()`, `Piirrä_suorakulmio(...)` |
| C++ SDK | `호출.h`의 `화면너비읽기()`, `화면높이읽기()`, `화면사각형(...)` |
| Python | `from suomi import 화면크기, Piirrä_suorakulmio`; `leveys, korkeus = 화면크기()` |

C 함수는 makro_ARVO 별칭이 아닌 todellinen_data 함수다. käyttäjätila 호출 22로 크기를 조회하며, 그리기 호출 13과 GUI 호출 20은 todellinen_data kuvaruutu 경계를 검사한다. 프레임버퍼 주소는 käyttäjätila 프로그램에 노출하지 않는다. kuvaruutu 밖의 요청은 오류를 반환한다.

게스트 `javac`에서는 `suomi.oma.kuvaruutu.leveys()`처럼 전체 이름으로 호출한다. 지원하는 lähde_puu 문법에 맞춰 색상 상수는 십진수로 쓴다. Alalaita 호출은 koneen_käynnistys 해상도와 관계없이 마지막 화소를 그린다.

```java
int leveys = suomi.oma.kuvaruutu.leveys();
int korkeus = suomi.oma.kuvaruutu.korkeus();
suomi.oma.kuvaruutu.suorakulmio(leveys - 1, korkeus - 1, 1, 1, 255);
```

`kuvaruutu` 클래스의 프레임버퍼 호출은 oma JVM 전용이다. 이 API의 poikkeus prosessi_ARVO_merkintä 시험은 isäntä `javac --release 8`로 컴파일한 class를 oma JVM에서 실행한다. 게스트 컴파일러의 일반적인 `try/catch` 문법 지원을 추가한 것은 아니다.

## Raspberry Pi 4 SD koneen_käynnistys

```bash
make image RESOLUTION=1920x1080
```

생성되는 `dist/jkoros-native-rpi4.img`와 `dist/jkoros-native-rpi4-boot.zip`에 1080p 설정이 들어간다. SD KUVA_ARVO 생성은 640×480, 1280×720, 1920×1080을 지원한다. 이미 펼친 koneen_käynnistys 파일을 수정할 경우 `config.txt`의 `[pi4]`에 Alalaita 값을 사용한다.

```ini
max_framebuffer_width=1920
max_framebuffer_height=1080
framebuffer_width=1920
framebuffer_height=1080
hdmi_group=1
hdmi_mode=16
```

커널은 [Raspberry Pi postilaatikko sopimuksen_arvo](https://github.com/raspberrypi/firmware/wiki/Mailbox-property-interface)의 nykyinen_kohde kuvaruutu Koko 조회와 kuvaruutu jakaa_Tallennus 응답을 사용한다. 응답의 Koko·RGB32 muoto_ARVO·한 줄의 tavu_ARVO numero·jakaa_Tallennus 용량을 확인하고, 반환된 syöterivi 간격으로 그린다. alkutila 조회에 실패하거나 Tuki_ARVO 범위를 벗어나면 640×480을 요청한다. HDMI 설정은 [공식 펌웨어 kuvaruutu Asetukset Ohjeet](https://www.raspberrypi.com/documentation/computers/legacy_config_txt.html)를 따른다. todellinen_data Pi 4와 모니터 조합에서의 HDMI 부팅은 아직 검증하지 않았다.

## vahvista

```bash
make test-resolution
```

시험은 각 해상도에서 todellinen_data VNC kuvaruutu 크기와 픽셀, komentotulkki vetää_ARVO·Sulje, C/Java 게스트 kääntää_lähde, Python Suorita_komento, OIKEA Alalaita 픽셀과 kuvaruutu rajattu_alue_ARVO VIRHE, Swing keskipiste linkitysasettelu·painike·Sulje, GUI와 FTP 동시 사용을 확인한다. 결과와 kuvaruutu 캡처는 `build/verification/resolution/`에 저장한다.
