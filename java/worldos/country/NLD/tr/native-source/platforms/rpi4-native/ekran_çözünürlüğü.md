# Öz ARM64 커널의 ekran çözme_değer

QEMU yürütmek_komut 위치는 `jkoros/platforms/rpi4-native`üçüncüİşlenen. 커널을 빌드한 BACK_değer 다음과 같이 실행한다.

```bash
make build
python3 araçlar/yürütmek_komut.py --desktop --network --resolution 1920x1080
```

Remmina의 **VNC** Bağlan 주소는 `127.0.0.1:5902`üçüncüİşlenen. 이미 yürütmek_komut 중인 VM은 종료하고 새 옵션으로 yeniden_denemek_değer 시작한다. ekran 전체가 보이지 않으면 Remmina에서 ekran hizalamak_sınır 또는 전체 화면을 선택한다. 이 옵션은 게스트의 fiili_veri piksel 수를 바꾼다.

`--resolution`은 일반 UART yürütmek_komut, `--desktop`, `--vnc`, `--display`에서 동일하게 적용된다. `--network`와 함께 사용할 sayı 있다. genişliği 640~1920, boyu 480~1080을 허용하며 기본값은 640×480이다. 1280×720과 1920×1080도 선택할 sayı 있다.

```bash
make desktop RESOLUTION=1920x1080
python3 araçlar/yürütmek_komut.py --resolution 1280x720 --vnc 127.0.0.1:2
```

makine_başlatma 로그는 fiili_veri 할당된 크기를 표시한다.

```text
FRAMEBUFFER PASS 1920x1080 RGB32 (drawing only)
```

uçbirim 바탕과 üstTaraf 막대는 ekran 전체를 채운다. 터미널은 hak 아래까지 끌어서 이동하고 X로 닫을 sayı 있다. uçbirim Pencere Boyut(568×360)와 yazı_tipi_değer 크기는 유지되므로 넓어진 화면에 여러 창을 배치할 sayı 있다. Swing 부분집합의 `setLocationRelativeTo(null)`도 fiili_veri ekran 가운데를 사용한다. makine_başlatma BACK_değer 해상도를 바꾸는 기능은 제공하지 않는다.

## 프로그램에서 ekran Boyut Okuma

| Dil | Türkçe çağrıYap |
|---|---|
| Java | `Türkçe.Öz.ekran.genişliği()`, `ekran.boyu()`, `ekran.silmek_girdi(renk)` |
| C | `<EkranÇağrıArayüzü.h>`의 `ekranGenişliği()`, `ekranYüksekliği()`, `Çizim_dikdörtgen(...)` |
| C++ SDK | `çağrıYap.h`의 `ekranGenişliğiniOku()`, `ekranYüksekliğiniOku()`, `ekranDikdörtgeni(...)` |
| Python | `from Türkçe import ekranBoyutu, Çizim_dikdörtgen`; `genişliği, boyu = ekranBoyutu()` |

C 함수는 makro_değer 별칭이 아닌 fiili_veri 함수다. kullanıcı_alanı çağrıYap 22로 크기를 조회하며, ekranıBoya çağrıYap 13과 GUI çağrıYap 20은 fiili_veri ekran 경계를 검사한다. 프레임버퍼 주소는 kullanıcı_alanı 프로그램에 노출하지 않는다. ekran 밖의 요청은 오류를 반환한다.

게스트 `javac`에서는 `Türkçe.Öz.ekran.genişliği()`처럼 전체 이름으로 호출한다. 지원하는 kaynak_ağaç 문법에 맞춰 pikselRengi 상수는 십진수로 쓴다. tabanDeğeri 호출은 makine_başlatma 해상도와 관계없이 sonÖge 화소를 그린다.

```java
int genişliği = Türkçe.Öz.ekran.genişliği();
int boyu = Türkçe.Öz.ekran.boyu();
Türkçe.Öz.ekran.dikdörtgen(genişliği - 1, boyu - 1, 1, 1, 255);
```

`ekran` 클래스의 프레임버퍼 호출은 Öz JVM 전용이다. 이 API의 özel_durum işlem_değer_girdi 시험은 konak `javac --release 8`로 컴파일한 class를 Öz JVM에서 실행한다. 게스트 컴파일러의 일반적인 `try/catch` 문법 지원을 추가한 것은 아니다.

## Raspberry Pi 4 SD makine_başlatma

```bash
make image RESOLUTION=1920x1080
```

생성되는 `dist/jkoros-native-rpi4.img`와 `dist/jkoros-native-rpi4-boot.zip`에 1080p 설정이 들어간다. SD RESİM_değer 생성은 640×480, 1280×720, 1920×1080을 지원한다. 이미 펼친 makine_başlatma 파일을 수정할 경우 `config.txt`의 `[pi4]`에 tabanDeğeri 값을 사용한다.

```ini
max_framebuffer_width=1920
max_framebuffer_height=1080
framebuffer_width=1920
framebuffer_height=1080
hdmi_group=1
hdmi_mode=16
```

커널은 [Raspberry Pi posta_kutusu sözleşme_değeri](https://github.com/raspberrypi/firmware/wiki/Mailbox-property-interface)의 geçerli_öğe ekran Boyut 조회와 ekran ayırmak_Depolama 응답을 사용한다. 응답의 Boyut·RGB32 biçim_değer·한 줄의 bayt_değer sayı·ayırmak_Depolama 용량을 확인하고, 반환된 girdi_satırı 간격으로 그린다. başlangıç_durumu 조회에 실패하거나 Destek_değer 범위를 벗어나면 640×480을 요청한다. HDMI 설정은 [공식 펌웨어 ekran Ayarlar Belgeler](https://www.raspberrypi.com/documentation/computers/legacy_config_txt.html)를 따른다. fiili_veri Pi 4와 모니터 조합에서의 HDMI 부팅은 아직 검증하지 않았다.

## doğrulamak_5fb2b747

```bash
make test-resolution
```

시험은 각 해상도에서 fiili_veri VNC ekran 크기와 픽셀, uçbirim sürüklemek_değer·Kapat, C/Java 게스트 derlemek_kaynak, Python yürütmek_komut, hak tabanDeğeri 픽셀과 ekran sınır_değer hata, Swing orta bağlama_düzeni·düğme·Kapat, GUI와 FTP 동시 사용을 확인한다. 결과와 ekran 캡처는 `build/verification/resolution/`에 저장한다.
