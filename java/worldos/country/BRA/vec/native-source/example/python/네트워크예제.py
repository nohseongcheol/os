from 한국어 import 출력, 전문통신열기, 바깥전문보내기, 전문받기, 통신닫기, milisegondo
from 한국어 import 운영체제오류, 다시시도오류, 글부호화, 명령인수, Nùmaro_intiero
종단 = 전문통신열기(0)
try:
    전문 = 글부호화("PYTHON UDP vec")
    바깥전문보내기(종단, "10.0.2.2", Nùmaro_intiero(명령인수[1]), 전문)
    시작 = milisegondo()
    while True:
        try:
            응답, 창구 = 전문받기(종단)
            break
        except 운영체제오류 as Erore:
            if Erore.번호 != 다시시도오류 or milisegondo() - 시작 >= 700:
                raise
    assert 응답 == 전문
    출력("PYTHON 네트워크 확인: UDP vec")
finally:
    통신닫기(종단)
