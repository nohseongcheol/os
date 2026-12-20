from Italiano import uscitaTesto, aperto_datagramma, inviare_esterno_datagramma, ricevere_datagramma, Chiudi_rete, millisecondo
from Italiano import errore_di_sistema, ErroreRiprova, codificare_SMS, argomentiDelComando, intero
endpoint = aperto_datagramma(0)
try:
    datagramma = codificare_SMS("PYTHON UDP Italiano")
    inviare_esterno_datagramma(endpoint, "10.0.2.2", intero(argomentiDelComando[1]), datagramma)
    avvia = millisecondo()
    while True:
        try:
            replica, porta_VALORE = ricevere_datagramma(endpoint)
            break
        except errore_di_sistema as errore:
            if errore.INDICE != ErroreRiprova or millisecondo() - avvia >= 700:
                raise
    assert replica == datagramma
    uscitaTesto("PYTHON rete_informatica verificare: UDP Italiano")
finally:
    Chiudi_rete(endpoint)
