from 한국어 import Salida, 전문통신열기, 바깥전문보내기, 전문받기, 통신닫기, milisegundu
from 한국어 import 운영체제오류, 다시시도오류, 글부호화, 명령인수, númberu_enteru
종단 = 전문통신열기(0)
try:
    전문 = 글부호화("PYTHON UDP ast")
    바깥전문보내기(종단, "10.0.2.2", númberu_enteru(명령인수[1]), 전문)
    Executar_2 = milisegundu()
    while True:
        try:
            응답, 창구 = 전문받기(종단)
            break
        except 운영체제오류 as Fallu:
            if Fallu.번호 != 다시시도오류 or milisegundu() - Executar_2 >= 700:
                raise
    assert 응답 == 전문
    Salida("PYTHON 네트워크 확인: UDP ast")
finally:
    통신닫기(종단)
