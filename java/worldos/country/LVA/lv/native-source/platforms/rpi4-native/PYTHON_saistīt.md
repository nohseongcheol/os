# savs 커널의 Python saistīt instalēt_VALUE

savs ARM64 커널의 `python`은 **MicroPython 1.24.1 vesels_skaitlis būvējums_sistēma**다.
`pip`와 `python -m pip`는 이 환경을 위한 제한형 avots_koks instalēt_VALUE 명령이다.
PyPA pip 전체나 CPython을 이식한 것은 아니다.

호스트에서 실행한다.

```sh
cd /home/user/jkoros/platforms/rpi4-native
make build
python3 Rīki/Izpildīt_komanda.py --desktop --network --pip
```

게스트 셸에서 설치하고 사용한다.

```text
pip install micropython-bisect==3.3.3
pip list
python -c 'from bisect import insort as 순서대로넣기; VALUE=[1,5]; 순서대로넣기(VALUE,3); print(VALUE)'
python -m pip list
pip uninstall micropython-bisect
```

정상 Izpildīt_komanda 결과는 `[1, 3, 5]`다. 예시 sadale_VALUE 파일은
[PyPI의 micropython-bisect 3.3.3](https://pypi.org/project/micropython-bisect/3.3.3/)이며
SHA-256은 `b8d09d0bb4b2add706078dfa3f306e22fad1f4b5340b87d13f2c852507d720c8`이다.
`bisect`는 instalēt_VALUE 전 내장되어 있지 않다. 내려받은 `.py`를 savs 커널의 EL0
MicroPython이 import하여 실행한다.

## instalēt_VALUE 경로와 역할

호스트의 [꾸러미중계.py](Rīki/꾸러미중계.py)는 PyPI HTTPS 다운로드, 인증서 verificēt,
sadale_VALUE Fails SHA-256 검증과 Arhīvs_VALUE 해제를 맡는다. 호스트에서 `setup.py`SECOND_operands 내려받은
Python 코드를 실행하지 않는다. viesot pip 설치도 필요 없다.
중계는 `127.0.0.1:8027`에만 열리며 게스트는 QEMU NAT의 `10.0.2.2:8027`로 연결한다.
게스트 자체에 DNS·TLS·PyPI Arhīvs_VALUE izlaist_Krātuve 기능을 추가했다는 뜻은 아니다.

게스트의 [saistīt.py](PYTHON_tilts/bibliotēka/saistīt.py)는 TCP로 받은 파일의 SHA-256과
CEĻŠ·Izmērs·문법을 검사한 ATPAKAĻ_VALUE `/lib`에 설치하고 `/lib/.pip.json`에 목록을 기록한다.
`/lib`와 Izpildīt_komanda skripts_VALUE 폴더를 modulis_VALUE 검색 경로에 추가했으므로 작업 폴더가 달라도
설치한 모듈을 import할 numurs 있다. 패키지 폴더와 vienranga_VALUE import도 지원한다.

instalēt_VALUE 도중 adrese_reģions 부족 등 오류가 발생하면 새 파일과 폴더를 지우고 기존 목록을
복원한다. 이미 있는 lietotājs 파일을 덮어쓰지 않는다. 동일 버전 재설치 요청은
Fails 지문을 확인하고 유지한다. 다른 버전은 noņemt_ievade 후 설치한다. noņemt_ievade 시 사용자가
수정한 파일이 발견되면 보존하고 오류를 알린다. 빈 패키지 폴더는 남을 numurs 있다.

**`/lib`도 RAM 파일이다. 재부팅하면 설치한 패키지가 사라진다.**
viesot `build/pip-cache`에는 sadale_VALUE 파일과 출처·지문이 남으므로 Tālāk_krājums 부팅에서 mēģināt_vēlreiz_VALUE
설치할 numurs 있다. 버전을 지정하면 같은 sadale_VALUE 파일을 재사용한다.

```sh
# viesot: 인터넷이 있을 때 sadale_VALUE 파일만 Sagatavot
python3 Rīki/꾸러미중계.py --fetch micropython-bisect==3.3.3
# Tālāk_krājums Izpildīt_komanda: PyPI Savienoties 없이 캐시 lietot_VALUE
python3 Rīki/Izpildīt_komanda.py --network --pip --pip-offline
```

다른 포트는 viesot `--pip-port 8028`, 게스트
`pip install micropython-bisect==3.3.3 --port 8028`로 맞춘다.
viesot 중계는 `python3 Rīki/꾸러미중계.py --port 8027`로 별도 실행할 수도 있다.
QEMU를 종료하거나 중계 실행을 끝내면 이 서비스도 닫힌다.

## Atbalsts_VALUE klips

- 의존성 없는 순수 Python wheel(`*-none-any.whl`, `Root-Is-Purelib: true`).
- 구형 `micropython-*` avots_koks 배포형의 `.py`와 `PKG-INFO`.
- 꾸러미당 avots_koks 16개, kopsumma_VALUE 64 KiB, 파일당 16 KiB, 절대 CEĻŠ UTF-8 63바이트 이하.
  전체 RAM Fails 64개·Direktorijs_VALUE 16개의 남은 공간과 Python kaudze_VALUE 256 KiB 한도도 적용된다.
- `install`, `list`, `uninstall`, `--help`, `--version`.
- SHA-256, JSON, atmiņa_dati `io.StringIO`/`BytesIO`를 실행기에 추가했다.
  일반 Fails objekts_VALUE `open()`은 미지원이며 `Latviešu.파일읽기/rakstīšana_Fails` 또는
  `jkoros.read/write`를 사용한다.

C paplašinājums_VALUE·플랫폼 전용 wheel, 일반 sdist būvējums_sistēma, 자동 의존성 해결, extras, VCS/임의 URL,
NumPy 같은 CPython 전용 패키지는 지원하지 않는다. 순수 Python 패키지도
MicroPython의 문법·표준 modulis_VALUE·vesels_skaitlis 전용 환경과 맞아야 실제로 실행할 numurs 있다.
instalēt_VALUE 시 문법을 검사하지만 모든 Izpildīt_komanda 경로의 호환성을 증명하지는 않는다.
faktisks_dati Raspberry Pi 4의 LAN을 통한 설치는 검증하지 않았으며 pašreizējais_krājums 중계는 QEMU용이다.

MicroPython 자체의 패키지 체계와 CPython pip의 차이는
[MicroPython 패키지 dokumentācija](https://docs.micropython.org/en/v1.24.0/reference/packages.html),
wheel 형식은 [PyPA sadale_VALUE formāts_VALUE SD](https://packaging.python.org/en/latest/specifications/binary-distribution-format/)을 참고한다.

```sh
make test-pip
```

validēt 기록은 `build/verification/pip/report.json`과 `serial.log`에 저장한다.
faktisks_dati PyPI saistīt 시험과 별도로 시험용 wheel로 패키지 Direktorijs_VALUE, 구문 Kļūda,
adrese_reģions 부족 되돌림을 확인한다.
