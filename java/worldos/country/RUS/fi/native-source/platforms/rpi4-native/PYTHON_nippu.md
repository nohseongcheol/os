# oma 커널의 Python nippu asentaa_ARVO

oma ARM64 커널의 `python`은 **MicroPython 1.24.1 kokonaisluku kääntää_Järjestelmä**다.
`pip`와 `python -m pip`는 이 환경을 위한 제한형 lähde_puu asentaa_ARVO 명령이다.
PyPA pip 전체나 CPython을 이식한 것은 아니다.

호스트에서 실행한다.

```sh
cd /home/user/jkoros/platforms/rpi4-native
make build
python3 työkalut/Suorita_komento.py --desktop --network --pip
```

게스트 셸에서 설치하고 사용한다.

```text
pip install micropython-bisect==3.3.3
pip list
python -c 'from bisect import insort as 순서대로넣기; ARVO=[1,5]; 순서대로넣기(ARVO,3); print(ARVO)'
python -m pip list
pip uninstall micropython-bisect
```

tietojärjestelmät_normaali Suorita_komento 결과는 `[1, 3, 5]`다. 예시 jakelu_ARVO 파일은
[PyPI의 micropython-bisect 3.3.3](https://pypi.org/project/micropython-bisect/3.3.3/)이며
SHA-256은 `b8d09d0bb4b2add706078dfa3f306e22fad1f4b5340b87d13f2c852507d720c8`이다.
`bisect`는 asentaa_ARVO 전 내장되어 있지 않다. 내려받은 `.py`를 oma 커널의 EL0
MicroPython이 import하여 실행한다.

## asentaa_ARVO 경로와 역할

호스트의 [꾸러미중계.py](työkalut/꾸러미중계.py)는 PyPI HTTPS 다운로드, 인증서 tarkistaa,
jakelu_ARVO tiedoston_nimi SHA-256 검증과 Arkisto_ARVO 해제를 맡는다. 호스트에서 `setup.py`SEKUNNIT_operandi 내려받은
Python 코드를 실행하지 않는다. isäntä pip 설치도 필요 없다.
중계는 `127.0.0.1:8027`에만 열리며 게스트는 QEMU NAT의 `10.0.2.2:8027`로 연결한다.
게스트 자체에 DNS·TLS·PyPI Arkisto_ARVO julkaista_Tallennus 기능을 추가했다는 뜻은 아니다.

게스트의 [nippu.py](PYTHON_silta/kirjasto/nippu.py)는 TCP로 받은 파일의 SHA-256과
polku_2·Koko·문법을 검사한 BACK_ARVO `/lib`에 설치하고 `/lib/.pip.json`에 목록을 기록한다.
`/lib`와 Suorita_komento komentosarja_ARVO 폴더를 moduuli_ARVO 검색 경로에 추가했으므로 작업 폴더가 달라도
설치한 모듈을 import할 numero 있다. 패키지 폴더와 vertaissolmu_ARVO import도 지원한다.

asentaa_ARVO 도중 OSOITE_alue 부족 등 오류가 발생하면 새 파일과 폴더를 지우고 기존 목록을
복원한다. 이미 있는 käyttäjätila 파일을 덮어쓰지 않는다. 동일 버전 재설치 요청은
tiedoston_nimi 지문을 확인하고 유지한다. 다른 버전은 poistaa_merkintä 후 설치한다. poistaa_merkintä 시 사용자가
수정한 파일이 발견되면 보존하고 오류를 알린다. 빈 패키지 폴더는 남을 numero 있다.

**`/lib`도 RAM 파일이다. 재부팅하면 설치한 패키지가 사라진다.**
isäntä `build/pip-cache`에는 jakelu_ARVO 파일과 origo_ARVO·지문이 남으므로 Seuraava_kohde 부팅에서 yrittää_uudelleen_ARVO
설치할 numero 있다. 버전을 지정하면 같은 jakelu_ARVO 파일을 재사용한다.

```sh
# isäntä: 인터넷이 있을 때 jakelu_ARVO 파일만 Valmistele
python3 työkalut/꾸러미중계.py --fetch micropython-bisect==3.3.3
# Seuraava_kohde Suorita_komento: PyPI Yhdistä 없이 캐시 käyttö_ARVO
python3 työkalut/Suorita_komento.py --network --pip --pip-offline
```

다른 포트는 isäntä `--pip-port 8028`, 게스트
`pip install micropython-bisect==3.3.3 --port 8028`로 맞춘다.
isäntä 중계는 `python3 työkalut/꾸러미중계.py --port 8027`로 별도 실행할 수도 있다.
QEMU를 종료하거나 중계 실행을 끝내면 이 서비스도 닫힌다.

## Tuki_ARVO leikata

- 의존성 없는 순수 Python wheel(`*-none-any.whl`, `Root-Is-Purelib: true`).
- 구형 `micropython-*` lähde_puu 배포형의 `.py`와 `PKG-INFO`.
- 꾸러미당 lähde_puu 16개, summa_ARVO 64 KiB, 파일당 16 KiB, 절대 polku_2 UTF-8 63바이트 이하.
  전체 RAM tiedoston_nimi 64개·Directory_ARVO 16개의 남은 공간과 Python keko_ARVO 256 KiB 한도도 적용된다.
- `install`, `list`, `uninstall`, `--help`, `--version`.
- SHA-256, JSON, Muisti_data `io.StringIO`/`BytesIO`를 실행기에 추가했다.
  일반 tiedoston_nimi objekti_ARVO `open()`은 미지원이며 `suomi.lukea_Tiedosto/kirjoitus_Tiedosto` 또는
  `jkoros.read/write`를 사용한다.

C tarkenne_ARVO·플랫폼 전용 wheel, 일반 sdist kääntää_Järjestelmä, 자동 의존성 해결, extras, VCS/임의 URL,
NumPy 같은 CPython 전용 패키지는 지원하지 않는다. 순수 Python 패키지도
MicroPython의 문법·표준 moduuli_ARVO·kokonaisluku 전용 환경과 맞아야 실제로 실행할 numero 있다.
asentaa_ARVO 시 문법을 검사하지만 모든 Suorita_komento 경로의 호환성을 증명하지는 않는다.
todellinen_data Raspberry Pi 4의 LAN을 통한 설치는 검증하지 않았으며 nykyinen_kohde 중계는 QEMU용이다.

MicroPython 자체의 패키지 체계와 CPython pip의 차이는
[MicroPython 패키지 Ohjeet](https://docs.micropython.org/en/v1.24.0/reference/packages.html),
wheel 형식은 [PyPA jakelu_ARVO muoto_ARVO SD](https://packaging.python.org/en/latest/specifications/binary-distribution-format/)을 참고한다.

```sh
make test-pip
```

vahvista 기록은 `build/verification/pip/report.json`과 `serial.log`에 저장한다.
todellinen_data PyPI nippu 시험과 별도로 시험용 wheel로 패키지 Directory_ARVO, 구문 VIRHE,
OSOITE_alue 부족 되돌림을 확인한다.
