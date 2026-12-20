# Öz 커널의 Python paket_iş yükle_değer

Öz ARM64 커널의 `python`은 **MicroPython 1.24.1 bilgi oluştur**üçüncüİşlenen.
`pip`와 `python -m pip`는 이 환경을 위한 제한형 kaynak_ağaç yükle_değer 명령이다.
PyPA pip 전체나 CPython을 이식한 것은 아니다.

호스트에서 실행한다.

```sh
cd /home/user/jkoros/platforms/rpi4-native
make build
python3 araçlar/yürütmek_komut.py --desktop --network --pip
```

게스트 셸에서 설치하고 사용한다.

```text
pip install micropython-bisect==3.3.3
pip list
python -c 'from bisect import insort as 순서대로넣기; değer=[1,5]; 순서대로넣기(değer,3); print(değer)'
python -m pip list
pip uninstall micropython-bisect
```

bilgi_teknolojisi_normal yürütmek_komut 결과는 `[1, 3, 5]`üçüncüİşlenen. 예시 dağıtım_değer 파일은
[PyPI의 micropython-bisect 3.3.3](https://pypi.org/project/micropython-bisect/3.3.3/)이며
SHA-256은 `b8d09d0bb4b2add706078dfa3f306e22fad1f4b5340b87d13f2c852507d720c8`이다.
`bisect`는 yükle_değer öncekiDeğer 내장되어 있지 않다. 내려받은 `.py`를 Öz 커널의 EL0
MicroPython이 import하여 실행한다.

## yükle_değer 경로와 역할

호스트의 [paket_iş_Geçiş.py](araçlar/paket_iş_Geçiş.py)는 PyPI HTTPS 다운로드, 인증서 doğrulamak,
dağıtım_değer dosya SHA-256 검증과 Arşiv_değer 해제를 맡는다. 호스트에서 `setup.py`SANİYE_işlenen 내려받은
Python 코드를 실행하지 않는다. konak pip 설치도 gerekenDeğer 없다.
중계는 `127.0.0.1:8027`에만 열리며 게스트는 QEMU NAT의 `10.0.2.2:8027`로 연결한다.
게스트 자체에 DNS·TLS·PyPI Arşiv_değer sürüm_Depolama 기능을 추가했다는 뜻은 아니다.

게스트의 [paket_iş.py](PYTHON_köprü/kitaplık/paket_iş.py)는 TCP로 받은 파일의 SHA-256과
yol·Boyut·문법을 검사한 BACK_değer `/lib`에 설치하고 `/lib/.pip.json`에 목록을 기록한다.
`/lib`와 yürütmek_komut betik_değer 폴더를 modül_değer 검색 경로에 추가했으므로 göreviYap 폴더가 달라도
설치한 모듈을 import할 sayı 있다. 패키지 폴더와 eş_değer import도 지원한다.

yükle_değer 도중 ADRES_bölge 부족 등 오류가 발생하면 새 파일과 폴더를 지우고 기존 목록을
복원한다. 이미 있는 kullanıcı_alanı 파일을 덮어쓰지 않는다. 동일 버전 재설치 요청은
dosya 지문을 확인하고 유지한다. 다른 버전은 kaldırmak_girdi sonrakiDurum 설치한다. kaldırmak_girdi 시 사용자가
수정한 파일이 발견되면 보존하고 오류를 알린다. 빈 패키지 폴더는 남을 sayı 있다.

**`/lib`도 RAM 파일이다. 재부팅하면 설치한 패키지가 사라진다.**
konak `build/pip-cache`에는 dağıtım_değer 파일과 origin_değer·지문이 남으므로 Sonraki_öğe 부팅에서 yeniden_denemek_değer
설치할 sayı 있다. 버전을 지정하면 같은 dağıtım_değer 파일을 재사용한다.

```sh
# konak: 인터넷이 있을 때 dağıtım_değer 파일만 Hazırlan
python3 araçlar/paket_iş_Geçiş.py --fetch micropython-bisect==3.3.3
# Sonraki_öğe yürütmek_komut: PyPI Bağlan 없이 캐시 kullanmak_değer
python3 araçlar/yürütmek_komut.py --network --pip --pip-offline
```

다른 포트는 konak `--pip-port 8028`, 게스트
`pip install micropython-bisect==3.3.3 --port 8028`로 맞춘다.
konak 중계는 `python3 araçlar/paket_iş_Geçiş.py --port 8027`로 별도 실행할 수도 있다.
QEMU를 종료하거나 Geçiş_değer 실행을 끝내면 이 서비스도 닫힌다.

## Destek_değer klip

- bağımlılıklar 없는 순수 Python wheel(`*-none-any.whl`, `Root-Is-Purelib: true`).
- 구형 `micropython-*` kaynak_ağaç 배포형의 `.py`와 `PKG-INFO`.
- 꾸러미당 kaynak_ağaç 16개, toplam_değer 64 KiB, 파일당 16 KiB, 절대 yol UTF-8 63바이트 이하.
  전체 RAM dosya 64개·dizin_değer 16개의 남은 공간과 Python yığın_değer 256 KiB 한도도 적용된다.
- `install`, `list`, `uninstall`, `--help`, `--version`.
- SHA-256, JSON, Bellek_veri `io.StringIO`/`BytesIO`를 실행기에 추가했다.
  일반 dosya nesne_değer `open()`은 미지원이며 `Türkçe.dosyayıOku/yazma_Dosya` 또는
  `jkoros.read/write`를 사용한다.

C uzantı_değer·플랫폼 전용 wheel, 일반 sdist oluştur, 자동 bağımlılıklar 해결, extras, VCS/임의 URL,
NumPy 같은 CPython 전용 패키지는 지원하지 않는다. 순수 Python 패키지도
MicroPython의 문법·표준 modül_değer·bilgi 전용 환경과 맞아야 실제로 실행할 sayı 있다.
yükle_değer 시 문법을 검사하지만 모든 yürütmek_komut 경로의 호환성을 증명하지는 않는다.
fiili_veri Raspberry Pi 4의 LAN을 통한 설치는 검증하지 않았으며 geçerli_öğe 중계는 QEMU용이다.

MicroPython 자체의 패키지 체계와 CPython pip의 차이는
[MicroPython 패키지 Belgeler](https://docs.micropython.org/en/v1.24.0/reference/packages.html),
wheel 형식은 [PyPA dağıtım_değer biçim_değer SD](https://packaging.python.org/en/latest/specifications/binary-distribution-format/)을 참고한다.

```sh
make test-pip
```

doğrulamak_5fb2b747 기록은 `build/verification/pip/report.json`과 `serial.log`에 저장한다.
fiili_veri PyPI paket_iş 시험과 별도로 시험용 wheel로 패키지 dizin_değer, 구문 hata,
ADRES_bölge 부족 되돌림을 확인한다.
