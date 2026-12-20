from 한국어 import Ec_hankad, 전문통신열기, 바깥전문보내기, 전문받기, 통신닫기, milieilenn
from 한국어 import 운영체제오류, 다시시도오류, 글부호화, 명령인수, kevan_daveel
종단 = 전문통신열기(0)
try:
    전문 = 글부호화("PYTHON UDP br")
    바깥전문보내기(종단, "10.0.2.2", kevan_daveel(명령인수[1]), 전문)
    Seveniñ_2 = milieilenn()
    while True:
        try:
            응답, 창구 = 전문받기(종단)
            break
        except 운영체제오류 as Fazi:
            if Fazi.번호 != 다시시도오류 or milieilenn() - Seveniñ_2 >= 700:
                raise
    assert 응답 == 전문
    Ec_hankad("PYTHON 네트워크 확인: UDP br")
finally:
    통신닫기(종단)
