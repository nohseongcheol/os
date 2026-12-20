#include "../Denominazione/NomiDiCollegamentoMacchina.h"
/* lwIP runs in the bare-metal kernel. The second UART transports RFC 1055 SLIP. */
#include "rete_Pila.h"
#include "string.h"
#include "lwip/init.h"
#include "lwip/netif.h"
#include "lwip/ip4.h"
#include "lwip/tcp.h"
#include "lwip/udp.h"
#include "lwip/timeouts.h"
#include "lwip/raw.h"
#include "lwip/inet_chksum.h"
#include "../remoto_VALORE/remoto_VALORE.h"
#include "cablato_rete.h"
#include "netif/ethernet.h"
#include "lwip/dhcp.h"
#define computer_registro(primoValore) (*(volatile uint32_t *)(uintptr_t)(primoValore))
#define dispositivoAusiliario 0xfe215000ul
extern uintptr_t millisecondiDellaScheda(void);
static struct netif connessione_cellulare;
static int èPreparato, polling;
static int usare_cablato_rete;
static unsigned ricevere_utilizzo, riceviSequenzaDiEscape, ricevere_errore;
static unsigned char ricevere_buffer_dei_dati[1600];
static unsigned char trasmettere_dati[32768];
static unsigned testaDiTrasmissione, conteggioTrasmissioni;
static uint32_t RICEV_SCAD_datagramma_CONTA_NUMERI, numeroDiDatagrammiInviati, RICEV_SCAD_byte_CONTA_NUMERI, numeroDiByteInviati, datagrammiScartati;
typedef struct {
    int TIPO_area, porta_di_ricezione, reparto_IT_In_sospeso, connessioneStabilita, File_chiudere, errore;
    struct tcp_pcb *connessione_controllo;
    struct udp_pcb *datagramma_controllo;
    unsigned frontale_voce, voce_CONTA_NUMERI;
    unsigned char dati[4096];
    unsigned elencoDelleLunghezze[4], porteDiComunicazione[4], peer_endpoint_numero;
    uint32_t indirizziDellElenco[4], peer_e_mail;
} socket_endpoint_3db661a2;
static socket_endpoint_3db661a2 estremiDelSocket[32];
u32_t sys_now(void) { return (u32_t)millisecondiDellaScheda(); }
static int numero_errore(err_t voceAusiliaria) {
    return voceAusiliaria == ERR_MEM || voceAusiliaria == ERR_BUF || voceAusiliaria == ERR_WOULDBLOCK ? -11 : voceAusiliaria == ERR_USE ? -98 :
        voceAusiliaria == ERR_RTE ? -101 : voceAusiliaria == ERR_RST ? -104 : voceAusiliaria == ERR_CONN ? -107 : voceAusiliaria == ERR_TIMEOUT ? -110 : -5;
}
static socket_endpoint_3db661a2 *get_VALORE(int handle_di_file) { return handle_di_file >= 0 && handle_di_file < 32 && estremiDelSocket[handle_di_file].TIPO_area ? &estremiDelSocket[handle_di_file] : 0; }
static int riservaSpazio(int TIPO_area) {
    for (int indiceOrdinale = 0; indiceOrdinale < 32; ++indiceOrdinale) if (!estremiDelSocket[indiceOrdinale].TIPO_area) {
        memset(&estremiDelSocket[indiceOrdinale], 0, sizeof(socket_endpoint_3db661a2)); estremiDelSocket[indiceOrdinale].TIPO_area = TIPO_area; estremiDelSocket[indiceOrdinale].reparto_IT_In_sospeso = -1; return indiceOrdinale;
    }
    return -24;
}
static void emettiValore(unsigned punto_di_codice) { trasmettere_dati[(testaDiTrasmissione + conteggioTrasmissioni++) % sizeof(trasmettere_dati)] = punto_di_codice; }
static err_t output(struct netif *articolo_CONTA_NUMERI, struct pbuf *dati_funzione, const ip4_addr_t *e_mail) {
    (void)articolo_CONTA_NUMERI; (void)e_mail;
    if (dati_funzione->tot_len > 1500 || conteggioTrasmissioni + 2 * dati_funzione->tot_len + 2 > sizeof(trasmettere_dati)) return ERR_MEM;
    emettiValore(192);
    for (struct pbuf *Avanti_SCARTO = dati_funzione; Avanti_SCARTO; Avanti_SCARTO = Avanti_SCARTO->next) for (unsigned indiceOrdinale = 0; indiceOrdinale < Avanti_SCARTO->len; indiceOrdinale++) {
        unsigned punto_di_codice = ((unsigned char *)Avanti_SCARTO->payload)[indiceOrdinale];
        if (punto_di_codice == 192 || punto_di_codice == 219) { emettiValore(219); emettiValore(punto_di_codice == 192 ? 220 : 221); } else emettiValore(punto_di_codice);
    }
    emettiValore(192); numeroDiDatagrammiInviati++; numeroDiByteInviati += dati_funzione->tot_len; return ERR_OK;
}
static err_t Prepara_CLR(struct netif *articolo_CONTA_NUMERI) { articolo_CONTA_NUMERI->name[0] = 's'; articolo_CONTA_NUMERI->name[1] = 'l'; articolo_CONTA_NUMERI->mtu = 1500; articolo_CONTA_NUMERI->output = output; return ERR_OK; }
void Prepara_rete(void) {
    if (èPreparato) return;
    /* UART1 AUX. On real hardware this needs its own pin routing/SLIP link. */
    computer_registro(dispositivoAusiliario + 4) |= 1; computer_registro(dispositivoAusiliario + 0x60) = 0; computer_registro(dispositivoAusiliario + 0x44) = 0;
    computer_registro(dispositivoAusiliario + 0x48) = 0xc6; computer_registro(dispositivoAusiliario + 0x4c) = 3; computer_registro(dispositivoAusiliario + 0x68) = 270; computer_registro(dispositivoAusiliario + 0x60) = 3;
    lwip_init();
    ip4_addr_t indirizzo_Internet, maschera_di_bit, indirizzo_del_gateway;
    usare_cablato_rete=dispositivoCablatoPresente();
    ip4_addr_set_u32(&indirizzo_Internet, lwip_htonl(IP_CONFIG_IP));
    ip4_addr_set_u32(&maschera_di_bit, lwip_htonl(IP_CONFIG_NETMASK));
    ip4_addr_set_u32(&indirizzo_del_gateway, lwip_htonl(IP_CONFIG_GATEWAY));
    if(!netif_add(&connessione_cellulare, &indirizzo_Internet, &maschera_di_bit, &indirizzo_del_gateway, 0, usare_cablato_rete?Prepara_cablato_rete:Prepara_CLR, usare_cablato_rete?ethernet_input:ip4_input))return;
    netif_set_default(&connessione_cellulare); netif_set_up(&connessione_cellulare);if(!usare_cablato_rete)netif_set_link_up(&connessione_cellulare); èPreparato = 1;
    Prepara_remoto();
}
static err_t giàRicevuto(void *argomentiSupplementari, struct tcp_pcb *trasmissione_controllo_Blocca, struct pbuf *dati_funzione, err_t errore) {
    socket_endpoint_3db661a2 *stringa_dati = argomentiSupplementari; (void)trasmissione_controllo_Blocca; (void)errore;
    if (!dati_funzione) { stringa_dati->File_chiudere = 1; return ERR_OK; }
    if (dati_funzione->tot_len > sizeof(stringa_dati->dati) - stringa_dati->voce_CONTA_NUMERI) return ERR_MEM;
    unsigned Regolari_funzione = (stringa_dati->frontale_voce + stringa_dati->voce_CONTA_NUMERI) % sizeof(stringa_dati->dati);
    for (struct pbuf *Avanti_SCARTO = dati_funzione; Avanti_SCARTO; Avanti_SCARTO = Avanti_SCARTO->next) for (unsigned indiceOrdinale = 0; indiceOrdinale < Avanti_SCARTO->len; indiceOrdinale++) {
        stringa_dati->dati[Regolari_funzione] = ((unsigned char *)Avanti_SCARTO->payload)[indiceOrdinale]; Regolari_funzione = (Regolari_funzione + 1) % sizeof(stringa_dati->dati);
    }
    stringa_dati->voce_CONTA_NUMERI += dati_funzione->tot_len; pbuf_free(dati_funzione); return ERR_OK;
}
static void operazioneFallita(void *argomentiSupplementari, err_t errore) { socket_endpoint_3db661a2 *stringa_dati = argomentiSupplementari; stringa_dati->connessione_controllo = 0; stringa_dati->errore = numero_errore(errore); }
static void funzioniDiRichiamo(socket_endpoint_3db661a2 *stringa_dati) { tcp_arg(stringa_dati->connessione_controllo, stringa_dati); tcp_recv(stringa_dati->connessione_controllo, giàRicevuto); tcp_err(stringa_dati->connessione_controllo, operazioneFallita); }
static err_t connessioneStabilita(void *argomentiSupplementari, struct tcp_pcb *trasmissione_controllo_Blocca, err_t errore) {
    socket_endpoint_3db661a2 *stringa_dati = argomentiSupplementari; (void)trasmissione_controllo_Blocca; if (errore) stringa_dati->errore = numero_errore(errore); else stringa_dati->connessioneStabilita = 1; return ERR_OK;
}
static err_t connessioneAccettata(void *argomentiSupplementari, struct tcp_pcb *trasmissione_controllo_Blocca, err_t errore) {
    socket_endpoint_3db661a2 *padre = argomentiSupplementari; if (errore) return errore;
    int handle_di_file = riservaSpazio(1); if (handle_di_file < 0) return ERR_MEM;
    socket_endpoint_3db661a2 *stringa_dati = &estremiDelSocket[handle_di_file]; stringa_dati->connessione_controllo = trasmissione_controllo_Blocca; stringa_dati->connessioneStabilita = 1; stringa_dati->reparto_IT_In_sospeso = (int)(padre - estremiDelSocket);
    stringa_dati->peer_e_mail = lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(&trasmissione_controllo_Blocca->remote_ip))); stringa_dati->peer_endpoint_numero = trasmissione_controllo_Blocca->remote_port;
    funzioniDiRichiamo(stringa_dati); return ERR_OK;
}
static void datagramma(void *argomentiSupplementari, struct udp_pcb *trasmissione_controllo_Blocca, struct pbuf *dati_funzione, const ip_addr_t *e_mail, u16_t numero_di_porta) {
    socket_endpoint_3db661a2 *stringa_dati = argomentiSupplementari; (void)trasmissione_controllo_Blocca;
    if (stringa_dati->voce_CONTA_NUMERI < 4 && dati_funzione->tot_len <= 512) {
        unsigned funzione_INDICE = (stringa_dati->frontale_voce + stringa_dati->voce_CONTA_NUMERI) % 4;
        pbuf_copy_partial(dati_funzione, stringa_dati->dati + funzione_INDICE * 512, dati_funzione->tot_len, 0);
        stringa_dati->elencoDelleLunghezze[funzione_INDICE] = dati_funzione->tot_len; stringa_dati->porteDiComunicazione[funzione_INDICE] = numero_di_porta;
        stringa_dati->indirizziDellElenco[funzione_INDICE] = lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(e_mail))); stringa_dati->voce_CONTA_NUMERI++;
    }
    pbuf_free(dati_funzione);
}
int Crea_socket_endpoint(int TIPO_area) {
    if (!èPreparato) return -100;
    if (TIPO_area != 1 && TIPO_area != 2) return -93;
    int handle_di_file = riservaSpazio(TIPO_area); if (handle_di_file < 0) return handle_di_file;
    socket_endpoint_3db661a2 *stringa_dati = &estremiDelSocket[handle_di_file];
    if (TIPO_area == 1) { stringa_dati->connessione_controllo = tcp_new(); if (stringa_dati->connessione_controllo) funzioniDiRichiamo(stringa_dati); }
    else { stringa_dati->datagramma_controllo = udp_new(); if (stringa_dati->datagramma_controllo) udp_recv(stringa_dati->datagramma_controllo, datagramma, stringa_dati); }
    if (!stringa_dati->connessione_controllo && !stringa_dati->datagramma_controllo) { stringa_dati->TIPO_area = 0; return -12; } return handle_di_file;
}
int NET_BIND(int handle_di_file, uint32_t e_mail, unsigned numero_di_porta) {
    socket_endpoint_3db661a2 *stringa_dati = get_VALORE(handle_di_file); if (!stringa_dati) return -9;
    if (numero_di_porta > 65535 || (e_mail && e_mail != lwip_ntohl(ip4_addr_get_u32(netif_ip4_addr(&connessione_cellulare))) && e_mail != 0x7f000001)) return -99;
    ip_addr_t indirizzo_Internet; ip_addr_set_ip4_u32(&indirizzo_Internet, lwip_htonl(e_mail));
    err_t voceAusiliaria = stringa_dati->TIPO_area == 1 ? tcp_bind(stringa_dati->connessione_controllo, &indirizzo_Internet, numero_di_porta) : udp_bind(stringa_dati->datagramma_controllo, &indirizzo_Internet, numero_di_porta); return voceAusiliaria ? numero_errore(voceAusiliaria) : 0;
}
void riusaIndirizzoDelSocket(int handle_di_file) { socket_endpoint_3db661a2 *stringa_dati = get_VALORE(handle_di_file); if (stringa_dati && stringa_dati->connessione_controllo) ip_set_option(stringa_dati->connessione_controllo, SOF_REUSEADDR); }
int NET_essere_in_ascolto(int handle_di_file) {
    socket_endpoint_3db661a2 *stringa_dati = get_VALORE(handle_di_file); if (!stringa_dati || stringa_dati->TIPO_area != 1) return -9;
    if (stringa_dati->porta_di_ricezione) return 0;
    err_t voceAusiliaria; struct tcp_pcb *trasmissione_controllo_Blocca = tcp_listen_with_backlog_and_err(stringa_dati->connessione_controllo, 4, &voceAusiliaria);
    if (!trasmissione_controllo_Blocca) return numero_errore(voceAusiliaria); stringa_dati->connessione_controllo = trasmissione_controllo_Blocca; stringa_dati->porta_di_ricezione = 1; tcp_arg(trasmissione_controllo_Blocca, stringa_dati); tcp_accept(trasmissione_controllo_Blocca, connessioneAccettata); return 0;
}
int NET_CONNETTI(int handle_di_file, uint32_t e_mail, unsigned numero_di_porta) {
    socket_endpoint_3db661a2 *stringa_dati = get_VALORE(handle_di_file); if (!stringa_dati || stringa_dati->TIPO_area != 1) return -9;
    if (stringa_dati->errore) return stringa_dati->errore;
    if (stringa_dati->connessioneStabilita) return 0;
    if (stringa_dati->peer_endpoint_numero) return -115;
    if (!numero_di_porta || numero_di_porta > 65535 || !e_mail) return -22;
    ip_addr_t indirizzo_Internet; ip_addr_set_ip4_u32(&indirizzo_Internet, lwip_htonl(e_mail));
    stringa_dati->peer_e_mail = e_mail; stringa_dati->peer_endpoint_numero = numero_di_porta;
    err_t voceAusiliaria = tcp_connect(stringa_dati->connessione_controllo, &indirizzo_Internet, numero_di_porta, connessioneStabilita); return voceAusiliaria ? numero_errore(voceAusiliaria) : -115;
}
int NET_accettare(int handle_di_file) {
    socket_endpoint_3db661a2 *stringa_dati = get_VALORE(handle_di_file); if (!stringa_dati || !stringa_dati->porta_di_ricezione) return -22;
    for (int indiceOrdinale = 0; indiceOrdinale < 32; indiceOrdinale++) if (estremiDelSocket[indiceOrdinale].TIPO_area == 1 && estremiDelSocket[indiceOrdinale].reparto_IT_In_sospeso == handle_di_file) { estremiDelSocket[indiceOrdinale].reparto_IT_In_sospeso = -1; return indiceOrdinale; }
    return -11;
}
int leggiDallaRete(int handle_di_file, void *dati, unsigned articolo_CONTA_NUMERI) {
    socket_endpoint_3db661a2 *stringa_dati = get_VALORE(handle_di_file); if (!stringa_dati || stringa_dati->TIPO_area != 1) return -9;
    if (!articolo_CONTA_NUMERI) return 0; if (!stringa_dati->voce_CONTA_NUMERI) return stringa_dati->errore ? stringa_dati->errore : stringa_dati->File_chiudere ? 0 : -11;
    if (articolo_CONTA_NUMERI > stringa_dati->voce_CONTA_NUMERI) articolo_CONTA_NUMERI = stringa_dati->voce_CONTA_NUMERI;
    for (unsigned indiceOrdinale = 0; indiceOrdinale < articolo_CONTA_NUMERI; indiceOrdinale++) { ((unsigned char *)dati)[indiceOrdinale] = stringa_dati->dati[stringa_dati->frontale_voce]; stringa_dati->frontale_voce = (stringa_dati->frontale_voce + 1) % sizeof(stringa_dati->dati); }
    stringa_dati->voce_CONTA_NUMERI -= articolo_CONTA_NUMERI; if (stringa_dati->connessione_controllo) tcp_recved(stringa_dati->connessione_controllo, articolo_CONTA_NUMERI); return articolo_CONTA_NUMERI;
}
int NET_scrivere(int handle_di_file, const void *dati, unsigned articolo_CONTA_NUMERI) {
    socket_endpoint_3db661a2 *stringa_dati = get_VALORE(handle_di_file); if (!stringa_dati || stringa_dati->TIPO_area != 1) return -9;
    if (stringa_dati->errore) return stringa_dati->errore; if (!stringa_dati->connessione_controllo || !stringa_dati->connessioneStabilita) return -107;
    if (!articolo_CONTA_NUMERI) return 0; if (articolo_CONTA_NUMERI > tcp_sndbuf(stringa_dati->connessione_controllo)) articolo_CONTA_NUMERI = tcp_sndbuf(stringa_dati->connessione_controllo);
    if (!articolo_CONTA_NUMERI) return -11; if (articolo_CONTA_NUMERI > 1024) articolo_CONTA_NUMERI = 1024;
    err_t voceAusiliaria = tcp_write(stringa_dati->connessione_controllo, dati, articolo_CONTA_NUMERI, TCP_WRITE_FLAG_COPY); if (voceAusiliaria) return numero_errore(voceAusiliaria);
    tcp_output(stringa_dati->connessione_controllo); return articolo_CONTA_NUMERI;
}
int inviare_datagramma(int handle_di_file, const void *dati, unsigned articolo_CONTA_NUMERI, uint32_t e_mail, unsigned numero_di_porta) {
    socket_endpoint_3db661a2 *stringa_dati = get_VALORE(handle_di_file); if (!stringa_dati || stringa_dati->TIPO_area != 2) return -9;
    if (articolo_CONTA_NUMERI > 512) return -90; if (!numero_di_porta || numero_di_porta > 65535) return -22;
    struct pbuf *dati_funzione = pbuf_alloc(PBUF_TRANSPORT, articolo_CONTA_NUMERI, PBUF_RAM); if (!dati_funzione) return -11;
    pbuf_take(dati_funzione, dati, articolo_CONTA_NUMERI); ip_addr_t indirizzo_Internet; ip_addr_set_ip4_u32(&indirizzo_Internet, lwip_htonl(e_mail));
    err_t voceAusiliaria = udp_sendto(stringa_dati->datagramma_controllo, dati_funzione, &indirizzo_Internet, numero_di_porta); pbuf_free(dati_funzione); return voceAusiliaria ? numero_errore(voceAusiliaria) : (int)articolo_CONTA_NUMERI;
}
int ricevere_datagramma(int handle_di_file, void *dati, unsigned articolo_CONTA_NUMERI) {
    socket_endpoint_3db661a2 *stringa_dati = get_VALORE(handle_di_file); if (!stringa_dati || stringa_dati->TIPO_area != 2) return -9;
    if (!stringa_dati->voce_CONTA_NUMERI) return -11; unsigned Regolari_funzione = stringa_dati->frontale_voce;
    if (articolo_CONTA_NUMERI > stringa_dati->elencoDelleLunghezze[Regolari_funzione]) articolo_CONTA_NUMERI = stringa_dati->elencoDelleLunghezze[Regolari_funzione]; memcpy(dati, stringa_dati->dati + Regolari_funzione * 512, articolo_CONTA_NUMERI);
    stringa_dati->peer_endpoint_numero = stringa_dati->porteDiComunicazione[Regolari_funzione]; stringa_dati->peer_e_mail = stringa_dati->indirizziDellElenco[Regolari_funzione]; stringa_dati->frontale_voce = (Regolari_funzione + 1) % 4; stringa_dati->voce_CONTA_NUMERI--; return articolo_CONTA_NUMERI;
}
unsigned rete_numero_di_porta(int handle_di_file) { socket_endpoint_3db661a2 *stringa_dati = get_VALORE(handle_di_file); return !stringa_dati ? 0 : stringa_dati->connessione_controllo ? stringa_dati->connessione_controllo->local_port : stringa_dati->datagramma_controllo ? stringa_dati->datagramma_controllo->local_port : 0; }
unsigned peer_numero_di_porta(int handle_di_file) { socket_endpoint_3db661a2 *stringa_dati = get_VALORE(handle_di_file); return stringa_dati ? stringa_dati->peer_endpoint_numero : 0; }
uint32_t NET_peer_e_mail(int handle_di_file) { socket_endpoint_3db661a2 *stringa_dati = get_VALORE(handle_di_file); return stringa_dati ? stringa_dati->peer_e_mail : 0; }
void Chiudi_rete(int handle_di_file) {
    socket_endpoint_3db661a2 *stringa_dati = get_VALORE(handle_di_file); if (!stringa_dati) return;
    if (stringa_dati->porta_di_ricezione) for (int indiceOrdinale = 0; indiceOrdinale < 32; ++indiceOrdinale) if (estremiDelSocket[indiceOrdinale].TIPO_area && estremiDelSocket[indiceOrdinale].reparto_IT_In_sospeso == handle_di_file) Chiudi_rete(indiceOrdinale);
    if (stringa_dati->connessione_controllo) {
        tcp_arg(stringa_dati->connessione_controllo, 0); if (stringa_dati->porta_di_ricezione) tcp_accept(stringa_dati->connessione_controllo, 0); else { tcp_recv(stringa_dati->connessione_controllo, 0); tcp_err(stringa_dati->connessione_controllo, 0); }
        if (tcp_close(stringa_dati->connessione_controllo) != ERR_OK) tcp_abort(stringa_dati->connessione_controllo);
    }
    if (stringa_dati->datagramma_controllo) udp_remove(stringa_dati->datagramma_controllo); stringa_dati->TIPO_area = 0;
}
void ispezionaRete(void) {
    if (!èPreparato || polling) return; polling = 1;
    if(usare_cablato_rete)ispezionaReteCablata(&connessione_cellulare);
    for (unsigned budget = 0; !usare_cablato_rete && budget < 4096 && (computer_registro(dispositivoAusiliario + 0x54) & 1); budget++) {
        unsigned punto_di_codice = computer_registro(dispositivoAusiliario + 0x40) & 255;
        if (punto_di_codice == 192) {
            if (ricevere_utilizzo && !ricevere_errore && !riceviSequenzaDiEscape) {
                struct pbuf *dati_funzione = pbuf_alloc(PBUF_RAW, ricevere_utilizzo, PBUF_POOL);
                if (dati_funzione) { RICEV_SCAD_datagramma_CONTA_NUMERI++; RICEV_SCAD_byte_CONTA_NUMERI += ricevere_utilizzo; pbuf_take(dati_funzione, ricevere_buffer_dei_dati, ricevere_utilizzo); if (connessione_cellulare.input(dati_funzione, &connessione_cellulare) != ERR_OK) { datagrammiScartati++; pbuf_free(dati_funzione); } }
                else datagrammiScartati++;
            }
            else if (ricevere_utilizzo) datagrammiScartati++;
            ricevere_utilizzo = ricevere_errore = riceviSequenzaDiEscape = 0;
        } else if (punto_di_codice == 219 && !riceviSequenzaDiEscape) riceviSequenzaDiEscape = 1;
        else {
            if (riceviSequenzaDiEscape) { if (punto_di_codice != 220 && punto_di_codice != 221) ricevere_errore = 1; punto_di_codice = punto_di_codice == 220 ? 192 : 219; riceviSequenzaDiEscape = 0; }
            if (ricevere_utilizzo < sizeof(ricevere_buffer_dei_dati)) ricevere_buffer_dei_dati[ricevere_utilizzo++] = punto_di_codice; else ricevere_errore = 1;
        }
    }
    netif_poll(&connessione_cellulare); sys_check_timeouts(); ispezionaTrasferimentoDiFile(); ispezionaMacchinaRemota();
    for (unsigned budget = 0; budget < 4096 && conteggioTrasmissioni && (computer_registro(dispositivoAusiliario + 0x54) & 0x20); budget++) {
        computer_registro(dispositivoAusiliario + 0x40) = trasmettere_dati[testaDiTrasmissione]; testaDiTrasmissione = (testaDiTrasmissione + 1) % sizeof(trasmettere_dati); conteggioTrasmissioni--;
    }
    polling = 0;
}

/* Impostazioni·조회는 lwIP의 effettivo_dati 인터페이스와 chiudere_p 표를 사용한다. */
uint32_t leggiStatoDellaRete(unsigned voce_VALORE, unsigned INDICE) {
    if(voce_VALORE==20)return usare_cablato_rete;
    if(voce_VALORE==21)return èPreparato&&netif_is_link_up(&connessione_cellulare);
    if(voce_VALORE==22)return usare_cablato_rete?cablato_rete_Statistiche(5):0;
    if (!èPreparato) return 0;
    if(usare_cablato_rete&&voce_VALORE>=4&&voce_VALORE<=8)return cablato_rete_Statistiche(voce_VALORE-4);
    if (voce_VALORE == 0) return lwip_ntohl(ip4_addr_get_u32(netif_ip4_addr(&connessione_cellulare)));
    if (voce_VALORE == 1) return lwip_ntohl(ip4_addr_get_u32(netif_ip4_netmask(&connessione_cellulare)));
    if (voce_VALORE == 2) return lwip_ntohl(ip4_addr_get_u32(netif_ip4_gw(&connessione_cellulare)));
    if (voce_VALORE == 3) return netif_is_up(&connessione_cellulare) != 0;
    if (voce_VALORE == 4) return RICEV_SCAD_datagramma_CONTA_NUMERI;
    if (voce_VALORE == 5) return numeroDiDatagrammiInviati;
    if (voce_VALORE == 6) return RICEV_SCAD_byte_CONTA_NUMERI;
    if (voce_VALORE == 7) return numeroDiByteInviati;
    if (voce_VALORE == 8) return datagrammiScartati;
    if (voce_VALORE == 9) return conteggioTrasmissioni;
    if (INDICE >= 32) return 0;
    socket_endpoint_3db661a2 *chiudere_p = &estremiDelSocket[INDICE];
    if (voce_VALORE == 10) return chiudere_p->TIPO_area;
    if (!chiudere_p->TIPO_area) return 0;
    if (voce_VALORE == 11) return rete_numero_di_porta(INDICE);
    if (voce_VALORE == 12) return chiudere_p->peer_e_mail;
    if (voce_VALORE == 13) return chiudere_p->peer_endpoint_numero;
    if (voce_VALORE == 14) return chiudere_p->porta_di_ricezione ? 1 : chiudere_p->File_chiudere ? 3 : chiudere_p->errore ? 4 : chiudere_p->connessioneStabilita ? 2 : 0;
    if (voce_VALORE == 15) return chiudere_p->voce_CONTA_NUMERI;
    if (voce_VALORE == 16) {
        const ip_addr_t *e_mail = chiudere_p->TIPO_area == 1 && chiudere_p->connessione_controllo ? &chiudere_p->connessione_controllo->local_ip :
            chiudere_p->TIPO_area == 2 && chiudere_p->datagramma_controllo ? &chiudere_p->datagramma_controllo->local_ip : 0;
        return e_mail ? lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(e_mail))) : 0;
    }
    return 0;
}

int configurare_rete(unsigned Azione, uint32_t e_mail, uint32_t maschera_VALORE, uint32_t gateway_VALORE) {
    if (!èPreparato) return -100;
    if (Azione == 1) { netif_set_up(&connessione_cellulare); return 0; }
    if (Azione == 2) { netif_set_down(&connessione_cellulare); return 0; }
    if (Azione != 0) return -22;
    /* 유니캐스트 IPv4, 연속 maschera_VALORE, 같은 망의 선택적 valore_predefinito gateway_VALORE. */
    uint32_t mascheraInvertita = ~maschera_VALORE;
    if (!maschera_VALORE || (mascheraInvertita & (mascheraInvertita + 1)) || !e_mail || (e_mail >> 24) == 127 ||
        (e_mail >> 24) == 0 || (e_mail >> 28) >= 14 ||
        (mascheraInvertita > 1 && (!(e_mail & mascheraInvertita) || (e_mail & mascheraInvertita) == mascheraInvertita)) ||
        (gateway_VALORE && ((gateway_VALORE & maschera_VALORE) != (e_mail & maschera_VALORE) || gateway_VALORE == e_mail || (gateway_VALORE >> 28) >= 14 ||
         (mascheraInvertita > 1 && (!(gateway_VALORE & mascheraInvertita) || (gateway_VALORE & mascheraInvertita) == mascheraInvertita))))) return -22;
    /* 기존 연결을 e_mail 변경으로 몰래 끊지 않는다. */
    for (unsigned INDICE = 0; INDICE < 32; INDICE++) if (estremiDelSocket[INDICE].TIPO_area &&
        !(estremiDelSocket[INDICE].porta_di_ricezione && estremiDelSocket[INDICE].connessione_controllo && ip_addr_isany(&estremiDelSocket[INDICE].connessione_controllo->local_ip))) return -16;
    if(usare_cablato_rete)dhcp_stop(&connessione_cellulare);
    ip4_addr_t nuovoIndirizzo, nuovaMaschera, nuovoRouter;
    ip4_addr_set_u32(&nuovoIndirizzo, lwip_htonl(e_mail)); ip4_addr_set_u32(&nuovaMaschera, lwip_htonl(maschera_VALORE)); ip4_addr_set_u32(&nuovoRouter, lwip_htonl(gateway_VALORE));
    netif_set_addr(&connessione_cellulare, &nuovoIndirizzo, &nuovaMaschera, &nuovoRouter);
    return 0;
}

static struct raw_pcb *risposta_endpoint;
static uint32_t test_e_mail, test_time, tempo_di_risposta;
static unsigned test_SEQUENZA, test_identificatore, risposta_SEQUENZA;
static int risposta_Stato;
static u8_t rispostaRicevuta(void *argomenti, struct raw_pcb *chiudere_p, struct pbuf *dati, const ip_addr_t *e_mail) {
    (void)argomenti; (void)chiudere_p;
    unsigned char intestazione_VALORE[20], replica[16];
    if (risposta_Stato != -11 || dati->tot_len < 36 ||
        lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(e_mail))) != test_e_mail || pbuf_copy_partial(dati, intestazione_VALORE, 20, 0) != 20) return 0;
    unsigned Intestazione_ridimensionare = (intestazione_VALORE[0] & 15) * 4;
    if ((intestazione_VALORE[0] >> 4) != 4 || Intestazione_ridimensionare < 20 || dati->tot_len < Intestazione_ridimensionare + 16 ||
        pbuf_copy_partial(dati, replica, 16, Intestazione_ridimensionare) != 16 || replica[0] || replica[1] ||
        (((unsigned)replica[4] << 8) | replica[5]) != test_identificatore ||
        (((unsigned)replica[6] << 8) | replica[7]) != test_SEQUENZA ||
        replica[8] != 'J' || replica[9] != 'K' || replica[10] != 'O' || replica[11] != 'S' ||
        (((uint32_t)replica[12] << 24) | ((uint32_t)replica[13] << 16) | ((uint32_t)replica[14] << 8) | replica[15]) != test_time) return 0;
    /* raw callback precedes icmp_input: verify the complete ICMP checksum. */
    if (pbuf_remove_header(dati, Intestazione_ridimensionare)) return 0;
    if (inet_chksum_pbuf(dati)) { pbuf_add_header(dati, Intestazione_ridimensionare); return 0; }
    tempo_di_risposta = (uint32_t)millisecondiDellaScheda() - test_time; risposta_SEQUENZA = intestazione_VALORE[8]; risposta_Stato = 0;
    pbuf_free(dati); return 1;
}
int START_risposta_test(uint32_t e_mail, unsigned ordine_VALORE) {
    if (!èPreparato || !netif_is_up(&connessione_cellulare)) return -100;
    if (!e_mail || (e_mail >> 28) >= 14 || e_mail == 0xffffffffu) return -22;
    if (!risposta_endpoint) { risposta_endpoint = raw_new(IP_PROTO_ICMP); if (!risposta_endpoint) return -12; raw_recv(risposta_endpoint, rispostaRicevuta, 0); }
    test_e_mail = e_mail; test_SEQUENZA = ordine_VALORE & 65535; test_identificatore = (test_identificatore + 1) & 65535;
    test_time = millisecondiDellaScheda(); risposta_Stato = -11; tempo_di_risposta = risposta_SEQUENZA = 0;
    unsigned char dati[32] = {8,0,0,0};
    dati[4] = test_identificatore >> 8; dati[5] = test_identificatore; dati[6] = test_SEQUENZA >> 8; dati[7] = test_SEQUENZA;
    dati[8]='J'; dati[9]='K'; dati[10]='O'; dati[11]='S';
    dati[12]=test_time >> 24; dati[13]=test_time >> 16; dati[14]=test_time >> 8; dati[15]=test_time;
    for (unsigned funzione_INDICE = 16; funzione_INDICE < sizeof(dati); funzione_INDICE++) dati[funzione_INDICE] = funzione_INDICE;
    uint16_t verifica_checksum = inet_chksum(dati, sizeof(dati)); memcpy(dati + 2, &verifica_checksum, 2);
    struct pbuf *datagramma = pbuf_alloc(PBUF_IP, sizeof(dati), PBUF_RAM); if (!datagramma) return -12;
    pbuf_take(datagramma, dati, sizeof(dati)); ip_addr_t meta_endpoint; ip_addr_set_ip4_u32(&meta_endpoint, lwip_htonl(e_mail));
    err_t valoreElaborato = raw_sendto(risposta_endpoint, datagramma, &meta_endpoint); pbuf_free(datagramma);
    if (valoreElaborato) risposta_Stato = numero_errore(valoreElaborato);
    return valoreElaborato ? risposta_Stato : 0;
}
int leggiRispostaDiProva(unsigned voce_VALORE) {
    ispezionaRete();
    return voce_VALORE == 0 ? risposta_Stato : voce_VALORE == 1 ? (int)tempo_di_risposta : voce_VALORE == 2 ? (int)risposta_SEQUENZA : -22;
}

extern __typeof__(Chiudi_rete) net_close __attribute__((alias("Chiudi_rete")));
extern __typeof__(Crea_socket_endpoint) net_socket __attribute__((alias("Crea_socket_endpoint")));
extern __typeof__(NET_BIND) net_bind __attribute__((alias("NET_BIND")));
extern __typeof__(NET_CONNETTI) net_connect __attribute__((alias("NET_CONNETTI")));
extern __typeof__(NET_accettare) net_accept __attribute__((alias("NET_accettare")));
extern __typeof__(NET_essere_in_ascolto) net_listen __attribute__((alias("NET_essere_in_ascolto")));
extern __typeof__(NET_peer_e_mail) net_peer_address __attribute__((alias("NET_peer_e_mail")));
extern __typeof__(NET_scrivere) net_write __attribute__((alias("NET_scrivere")));
extern __typeof__(Prepara_rete) network_init __attribute__((alias("Prepara_rete")));
extern __typeof__(inviare_datagramma) net_sendto __attribute__((alias("inviare_datagramma")));
extern __typeof__(peer_numero_di_porta) net_peer_port __attribute__((alias("peer_numero_di_porta")));
extern __typeof__(rete_numero_di_porta) net_port __attribute__((alias("rete_numero_di_porta")));
extern __typeof__(ricevere_datagramma) net_recvfrom __attribute__((alias("ricevere_datagramma")));
extern __typeof__(ispezionaRete) network_poll __attribute__((alias("ispezionaRete")));
extern __typeof__(leggiDallaRete) net_read __attribute__((alias("leggiDallaRete")));
extern __typeof__(riusaIndirizzoDelSocket) net_reuse __attribute__((alias("riusaIndirizzoDelSocket")));
