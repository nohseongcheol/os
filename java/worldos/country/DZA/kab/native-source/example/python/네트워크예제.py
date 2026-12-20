from 한국어 import tuffɣa, 전문통신열기, 바깥전문보내기, 전문받기, 통신닫기, n_tmilisint
from 한국어 import 운영체제오류, 다시시도오류, 글부호화, 명령인수, Ummid
종단 = 전문통신열기(0)
try:
    전문 = 글부호화("PYTHON UDP kab")
    바깥전문보내기(종단, "10.0.2.2", Ummid(명령인수[1]), 전문)
    시작 = n_tmilisint()
    while True:
        try:
            응답, 창구 = 전문받기(종단)
            break
        except 운영체제오류 as Agul:
            if Agul.번호 != 다시시도오류 or n_tmilisint() - 시작 >= 700:
                raise
    assert 응답 == 전문
    tuffɣa("PYTHON 네트워크 확인: UDP kab")
finally:
    통신닫기(종단)
