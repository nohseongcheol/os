from 한국어 import Utgaav, 전문통신열기, 바깥전문보내기, 전문받기, 통신닫기, Millisekunnen
from 한국어 import 운영체제오류, 다시시도오류, 글부호화, 명령인수, Hele_Tall
종단 = 전문통신열기(0)
try:
    전문 = 글부호화("PYTHON UDP nds")
    바깥전문보내기(종단, "10.0.2.2", Hele_Tall(명령인수[1]), 전문)
    Starte = Millisekunnen()
    while True:
        try:
            응답, 창구 = 전문받기(종단)
            break
        except 운영체제오류 as Fehler:
            if Fehler.번호 != 다시시도오류 or Millisekunnen() - Starte >= 700:
                raise
    assert 응답 == 전문
    Utgaav("PYTHON 네트워크 확인: UDP nds")
finally:
    통신닫기(종단)
