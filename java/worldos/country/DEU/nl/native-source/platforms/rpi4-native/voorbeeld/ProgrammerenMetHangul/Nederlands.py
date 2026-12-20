"""Eigen kernel_WAARDE MicroPython에서 사용하는 한글 FUNCTIE_WAARDE Naam."""
import jkoros as besturingssysteem
tekstuitvoer = print
leesBestand = besturingssysteem.read
schrijven_Bestand = besturingssysteem.write
verwijderen_Bestand = besturingssysteem.remove
leesInvoer = besturingssysteem.stdin
Tekenen_rechthoek = besturingssysteem.rect
wachtTotTekeningKlaarIs = besturingssysteem.wait_key
milliseconde = besturingssysteem.ticks_ms
open_datagram = besturingssysteem.udp_open
e_mailen_datagram = besturingssysteem.udp_send
e_mailen_extern_datagram = besturingssysteem.udp_sendto
ontvangen_datagram = besturingssysteem.udp_recv
Sluiten_net = besturingssysteem.udp_close

def decodeerTekst(gegevens):
    return gegevens.decode("utf-8")
