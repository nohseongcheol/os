from Nederlands import tekstuitvoer, open_datagram, e_mailen_extern_datagram, ontvangen_datagram, Sluiten_net, milliseconde
from Nederlands import systeemfout, OpnieuwProberenFout, coderen_sms, opdrachtargumenten, geheel_getal
eindpunt = open_datagram(0)
try:
    datagram = coderen_sms("PYTHON UDP Nederlands")
    e_mailen_extern_datagram(eindpunt, "10.0.2.2", geheel_getal(opdrachtargumenten[1]), datagram)
    starten = milliseconde()
    while True:
        try:
            reactie, poort_WAARDE = ontvangen_datagram(eindpunt)
            break
        except systeemfout as fout:
            if fout.INDEX != OpnieuwProberenFout or milliseconde() - starten >= 700:
                raise
    assert reactie == datagram
    tekstuitvoer("PYTHON 네트워크 bevestigen: UDP Nederlands")
finally:
    Sluiten_net(eindpunt)
