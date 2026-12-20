from 한국어 import izlaz, otvoren_datagram, poslati_spoljni_datagram, primiti_datagram, Zatvori_Mreža, milisekunda
from 한국어 import sistem_greška, 다시시도오류, kodirati_SMS, 명령인수, ceo_broj
učesnik = otvoren_datagram(0)
try:
    datagram = kodirati_SMS("PYTHON UDP sr_Latn")
    poslati_spoljni_datagram(učesnik, "10.0.2.2", ceo_broj(명령인수[1]), datagram)
    koristiti = milisekunda()
    while True:
        try:
            odgovor, port_VALUE = primiti_datagram(učesnik)
            break
        except sistem_greška as greška:
            if greška.INDEX != 다시시도오류 or milisekunda() - koristiti >= 700:
                raise
    assert odgovor == datagram
    izlaz("PYTHON 네트워크 verifikovati: UDP sr_Latn")
finally:
    Zatvori_Mreža(učesnik)
