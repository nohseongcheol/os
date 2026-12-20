from 한국어 import Eligo, 전문통신열기, 바깥전문보내기, 전문받기, 통신닫기, milisekundo
from 한국어 import 운영체제오류, 다시시도오류, 글부호화, 명령인수, entjero
종단 = 전문통신열기(0)
try:
    전문 = 글부호화("PYTHON UDP eo")
    바깥전문보내기(종단, "10.0.2.2", entjero(명령인수[1]), 전문)
    Ruli = milisekundo()
    while True:
        try:
            응답, 창구 = 전문받기(종단)
            break
        except 운영체제오류 as eraro:
            if eraro.indekso != 다시시도오류 or milisekundo() - Ruli >= 700:
                raise
    assert 응답 == 전문
    Eligo("PYTHON komputila_reto 확인: UDP eo")
finally:
    통신닫기(종단)
