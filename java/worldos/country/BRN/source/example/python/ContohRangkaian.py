from Melayu import output, 전문통신열기, 바깥전문보내기, 전문받기, Tutup_rangkaian, milisaat
from Melayu import sistem_ralat, 다시시도오류, 글부호화, 명령인수, integer
peserta = 전문통신열기(0)
try:
    전문 = 글부호화("PYTHON UDP Malay (macrolanguage)")
    바깥전문보내기(peserta, "10.0.2.2", integer(명령인수[1]), 전문)
    Jalan = milisaat()
    while True:
        try:
            balas, port_VALUE = 전문받기(peserta)
            break
        except sistem_ralat as RALAT:
            if RALAT.INDEX != 다시시도오류 or milisaat() - Jalan >= 700:
                raise
    assert balas == 전문
    output("PYTHON 네트워크 tentu_sahkan: UDP Malay (macrolanguage)")
finally:
    Tutup_rangkaian(peserta)
