# Eigen ARM64 커널의 scherm resolutie_WAARDE

QEMU Uitvoeren_opdracht 위치는 `jkoros/platforms/rpi4-native`derdeOperand. 커널을 빌드한 BACK_WAARDE 다음과 같이 실행한다.

```bash
make build
python3 hulpmiddelen/Uitvoeren_opdracht.py --desktop --network --resolution 1920x1080
```

Remmina의 **VNC** Verbinden 주소는 `127.0.0.1:5902`derdeOperand. 이미 Uitvoeren_opdracht 중인 VM은 종료하고 새 옵션으로 opnieuw_proberen_WAARDE 시작한다. scherm 전체가 보이지 않으면 Remmina에서 scherm uitlijnen_grens 또는 전체 화면을 선택한다. 이 옵션은 게스트의 werkelijk_gegevens pixel 수를 바꾼다.

`--resolution`은 일반 UART Uitvoeren_opdracht, `--desktop`, `--vnc`, `--display`에서 동일하게 적용된다. `--network`와 함께 사용할 nummer 있다. breedte 640~1920, hoogte_WAARDE 480~1080을 허용하며 기본값은 640×480이다. 1280×720과 1920×1080도 선택할 nummer 있다.

```bash
make desktop RESOLUTION=1920x1080
python3 hulpmiddelen/Uitvoeren_opdracht.py --resolution 1280x720 --vnc 127.0.0.1:2
```

machineopstart 로그는 werkelijk_gegevens 할당된 크기를 표시한다.

```text
FRAMEBUFFER PASS 1920x1080 RGB32 (drawing only)
```

terminal 바탕과 bovenzijde 막대는 scherm 전체를 채운다. 터미널은 recht 아래까지 끌어서 이동하고 X로 닫을 nummer 있다. terminal Venster Grootte(568×360)와 lettertype_WAARDE 크기는 유지되므로 넓어진 화면에 여러 창을 배치할 nummer 있다. Swing 부분집합의 `setLocationRelativeTo(null)`도 werkelijk_gegevens scherm 가운데를 사용한다. machineopstart BACK_WAARDE 해상도를 바꾸는 기능은 제공하지 않는다.

## 프로그램에서 scherm Grootte Lezen

| Taal | Nederlands roepAan |
|---|---|
| Java | `Nederlands.Eigen.scherm.breedte()`, `scherm.hoogte_WAARDE()`, `scherm.wissen_invoer(kleur)` |
| C | `<SchermABI.h>`의 `schermbreedte()`, `scherm_hoogte()`, `Tekenen_rechthoek(...)` |
| C++ SDK | `roepAan.h`의 `leesSchermbreedte()`, `leesSchermhoogte()`, `scherm_rechthoek(...)` |
| Python | `from Nederlands import scherm_formaat_wijzigen, Tekenen_rechthoek`; `breedte, hoogte_WAARDE = scherm_formaat_wijzigen()` |

C 함수는 macro_WAARDE 별칭이 아닌 werkelijk_gegevens 함수다. gebruikersruimte roepAan 22로 크기를 조회하며, Paint_scherm roepAan 13과 GUI roepAan 20은 werkelijk_gegevens scherm 경계를 검사한다. 프레임버퍼 주소는 gebruikersruimte 프로그램에 노출하지 않는다. scherm 밖의 요청은 오류를 반환한다.

게스트 `javac`에서는 `Nederlands.Eigen.scherm.breedte()`처럼 전체 이름으로 호출한다. 지원하는 bron_structuur 문법에 맞춰 pixelkleur 상수는 십진수로 쓴다. bodemwaarde 호출은 machineopstart 해상도와 관계없이 laatsteElement 화소를 그린다.

```java
int breedte = Nederlands.Eigen.scherm.breedte();
int hoogte_WAARDE = Nederlands.Eigen.scherm.hoogte_WAARDE();
Nederlands.Eigen.scherm.rechthoek(breedte - 1, hoogte_WAARDE - 1, 1, 1, 255);
```

`scherm` 클래스의 프레임버퍼 호출은 Eigen JVM 전용이다. 이 API의 uitzondering Proces_WAARDE_invoer 시험은 host `javac --release 8`로 컴파일한 class를 Eigen JVM에서 실행한다. 게스트 컴파일러의 일반적인 `try/catch` 문법 지원을 추가한 것은 아니다.

## Raspberry Pi 4 SD machineopstart

```bash
make image RESOLUTION=1920x1080
```

생성되는 `dist/jkoros-native-rpi4.img`와 `dist/jkoros-native-rpi4-boot.zip`에 1080p 설정이 들어간다. SD kopie_WAARDE 생성은 640×480, 1280×720, 1920×1080을 지원한다. 이미 펼친 machineopstart 파일을 수정할 경우 `config.txt`의 `[pi4]`에 bodemwaarde 값을 사용한다.

```ini
max_framebuffer_width=1920
max_framebuffer_height=1080
framebuffer_width=1920
framebuffer_height=1080
hdmi_group=1
hdmi_mode=16
```

커널은 [Raspberry Pi postvak contractwaarde](https://github.com/raspberrypi/firmware/wiki/Mailbox-property-interface)의 actueel_item scherm Grootte 조회와 scherm toewijzen_Opslag 응답을 사용한다. 응답의 Grootte·RGB32 opmaak_WAARDE·한 줄의 byte_WAARDE nummer·toewijzen_Opslag 용량을 확인하고, 반환된 invoerregel 간격으로 그린다. begintoestand 조회에 실패하거나 steun_WAARDE 범위를 벗어나면 640×480을 요청한다. HDMI 설정은 [공식 펌웨어 scherm Instellingen Guides](https://www.raspberrypi.com/documentation/computers/legacy_config_txt.html)를 따른다. werkelijk_gegevens Pi 4와 모니터 조합에서의 HDMI 부팅은 아직 검증하지 않았다.

## valideren

```bash
make test-resolution
```

시험은 각 해상도에서 werkelijk_gegevens VNC scherm 크기와 픽셀, terminal slepen_WAARDE·Sluiten, C/Java 게스트 compileren_bron, Python Uitvoeren_opdracht, recht bodemwaarde 픽셀과 scherm grens_WAARDE fout, Swing midden koppelindeling·knop·Sluiten, GUI와 FTP 동시 사용을 확인한다. 결과와 scherm 캡처는 `build/verification/resolution/`에 저장한다.
