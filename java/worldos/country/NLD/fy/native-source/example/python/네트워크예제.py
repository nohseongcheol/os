from 한국어 import Utkomst, 전문통신열기, 바깥전문보내기, 전문받기, 통신닫기, millisekonde
from 한국어 import 운영체제오류, 다시시도오류, 글부호화, 명령인수, Hiel_getal
종단 = 전문통신열기(0)
try:
    전문 = 글부호화("PYTHON UDP fy")
    바깥전문보내기(종단, "10.0.2.2", Hiel_getal(명령인수[1]), 전문)
    Start = millisekonde()
    while True:
        try:
            응답, 창구 = 전문받기(종단)
            break
        except 운영체제오류 as Flater:
            if Flater.번호 != 다시시도오류 or millisekonde() - Start >= 700:
                raise
    assert 응답 == 전문
    Utkomst("PYTHON 네트워크 확인: UDP fy")
finally:
    통신닫기(종단)
