from 한국어 import Exito, 전문통신열기, 바깥전문보내기, 전문받기, 통신닫기, millisecunda
from 한국어 import 운영체제오류, 다시시도오류, 글부호화, 명령인수, numero_integre
종단 = 전문통신열기(0)
try:
    전문 = 글부호화("PYTHON UDP ia")
    바깥전문보내기(종단, "10.0.2.2", numero_integre(명령인수[1]), 전문)
    Exeque = millisecunda()
    while True:
        try:
            응답, 창구 = 전문받기(종단)
            break
        except 운영체제오류 as 오류:
            if 오류.번호 != 다시시도오류 or millisecunda() - Exeque >= 700:
                raise
    assert 응답 == 전문
    Exito("PYTHON 네트워크 확인: UDP ia")
finally:
    통신닫기(종단)
