"""nativo 커널의 file·comunicazione·schermata 호출과 Italiano eccezione. 표준 이름은 이 연결부에서만 쓴다."""
import jkoros as sistema_operativo
import sys as CLR

def uscitaTesto(*VALORE, separatore=" ", estremoFinale="\n", **argomentiPrecedenti):
    # 기존 print의 sep/end 인수도 연결부에서 호환한다.
    if "sep" not in argomentiPrecedenti: argomentiPrecedenti["sep"] = separatore
    if "end" not in argomentiPrecedenti: argomentiPrecedenti["end"] = estremoFinale
    print(*VALORE, **argomentiPrecedenti)

intero = int
argomentiDelComando = CLR.argv
ErroreRiprova = 11

class errore_di_sistema(OSError):
    def __init__(valoreProprioDellIstanza, INDICE, Descrizione="sistema_operativo 작업에 실패했습니다."):
        super().__init__(INDICE, Descrizione)
        valoreProprioDellIstanza.INDICE = INDICE
        valoreProprioDellIstanza.Descrizione = Descrizione

def invocaSistema(FUNZIONE_VALORE, *argomenti):
    try:
        return FUNZIONE_VALORE(*argomenti)
    except OSError as errore:
        INDICE = errore.args[0] if errore.args else 0
        raise errore_di_sistema(INDICE)

def codificare_SMS(testo):
    return testo.encode("utf-8")

def decodificaTesto(dati):
    return dati.decode("utf-8")

def leggiFile(Nome):
    return invocaSistema(sistema_operativo.read, Nome)

def scrivere_File(Nome, dati):
    return invocaSistema(sistema_operativo.write, Nome, dati)

def rimuovere_File(Nome):
    return invocaSistema(sistema_operativo.remove, Nome)

def aperto_datagramma(numero_di_porta):
    return invocaSistema(sistema_operativo.udp_open, numero_di_porta)

def inviare_datagramma(endpoint, numero_di_porta, dati):
    return invocaSistema(sistema_operativo.udp_send, endpoint, numero_di_porta, dati)

def inviare_esterno_datagramma(endpoint, e_mail, numero_di_porta, dati):
    return invocaSistema(sistema_operativo.udp_sendto, endpoint, e_mail, numero_di_porta, dati)

def ricevere_datagramma(endpoint):
    return invocaSistema(sistema_operativo.udp_recv, endpoint)

def Chiudi_rete(endpoint):
    return invocaSistema(sistema_operativo.udp_close, endpoint)

def Disegno_rettangolo(*argomenti):
    return invocaSistema(sistema_operativo.rect, *argomenti)

def schermata_ridimensionare():
    return invocaSistema(sistema_operativo.screen_size)

def attendiIlDisegno():
    return invocaSistema(sistema_operativo.wait_key)

millisecondo = sistema_operativo.ticks_ms
