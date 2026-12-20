"""Eigen 커널의 bestand·communicatie·scherm 호출과 Nederlands uitzondering. 표준 이름은 이 연결부에서만 쓴다."""
import jkoros as besturingssysteem
import sys as CLR

def tekstuitvoer(*WAARDE, scheidingsbalk=" ", einde="\n", **bestaandeArgumenten):
    # 기존 print의 sep/end 인수도 연결부에서 호환한다.
    if "sep" not in bestaandeArgumenten: bestaandeArgumenten["sep"] = scheidingsbalk
    if "end" not in bestaandeArgumenten: bestaandeArgumenten["end"] = einde
    print(*WAARDE, **bestaandeArgumenten)

geheel_getal = int
opdrachtargumenten = CLR.argv
OpnieuwProberenFout = 11

class systeemfout(OSError):
    def __init__(eigenWaarde, INDEX, Beschrijving="besturingssysteem 작업에 실패했습니다."):
        super().__init__(INDEX, Beschrijving)
        eigenWaarde.INDEX = INDEX
        eigenWaarde.Beschrijving = Beschrijving

def roepSysteemAan(FUNCTIE_WAARDE, *argumenten):
    try:
        return FUNCTIE_WAARDE(*argumenten)
    except OSError as fout:
        INDEX = fout.args[0] if fout.args else 0
        raise systeemfout(INDEX)

def coderen_sms(tekst):
    return tekst.encode("utf-8")

def decodeerTekst(gegevens):
    return gegevens.decode("utf-8")

def leesBestand(Naam):
    return roepSysteemAan(besturingssysteem.read, Naam)

def schrijven_Bestand(Naam, gegevens):
    return roepSysteemAan(besturingssysteem.write, Naam, gegevens)

def verwijderen_Bestand(Naam):
    return roepSysteemAan(besturingssysteem.remove, Naam)

def open_datagram(poortnummer):
    return roepSysteemAan(besturingssysteem.udp_open, poortnummer)

def e_mailen_datagram(eindpunt, poortnummer, gegevens):
    return roepSysteemAan(besturingssysteem.udp_send, eindpunt, poortnummer, gegevens)

def e_mailen_extern_datagram(eindpunt, ADRES, poortnummer, gegevens):
    return roepSysteemAan(besturingssysteem.udp_sendto, eindpunt, ADRES, poortnummer, gegevens)

def ontvangen_datagram(eindpunt):
    return roepSysteemAan(besturingssysteem.udp_recv, eindpunt)

def Sluiten_net(eindpunt):
    return roepSysteemAan(besturingssysteem.udp_close, eindpunt)

def Tekenen_rechthoek(*argumenten):
    return roepSysteemAan(besturingssysteem.rect, *argumenten)

def scherm_formaat_wijzigen():
    return roepSysteemAan(besturingssysteem.screen_size)

def wachtTotTekeningKlaarIs():
    return roepSysteemAan(besturingssysteem.wait_key)

milliseconde = besturingssysteem.ticks_ms
