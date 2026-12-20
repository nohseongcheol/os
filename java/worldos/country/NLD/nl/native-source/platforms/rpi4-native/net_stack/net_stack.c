#include "../naamgeving/koppelnamenVanMachinecode.h"
/* lwIP runs in the bare-metal kernel. The second UART transports RFC 1055 SLIP. */
#include "net_stack.h"
#include "string.h"
#include "lwip/init.h"
#include "lwip/netif.h"
#include "lwip/ip4.h"
#include "lwip/tcp.h"
#include "lwip/udp.h"
#include "lwip/timeouts.h"
#include "lwip/raw.h"
#include "lwip/inet_chksum.h"
#include "../extern_WAARDE_28edcfa1/extern_WAARDE_28edcfa1.h"
#include "bekabeld_net.h"
#include "netif/ethernet.h"
#include "lwip/dhcp.h"
#define machine_register(eersteWaarde) (*(volatile uint32_t *)(uintptr_t)(eersteWaarde))
#define hulpapparaat 0xfe215000ul
extern uintptr_t leesBordmilliseconden(void);
static struct netif verbinding_mobiel;
static int isVoorbereid, navragen;
static int gebruik_bekabeld_net;
static unsigned ontvangen_gebruik, ontvangEscape, ontvangen_fout;
static unsigned char ontvangen_gegevensbuffer[1600];
static unsigned char verzendgegevens[32768];
static unsigned kopVanZendwachtrij, aantalVerzendingen;
static uint32_t OPBRENGST_datagram_AANTAL, aantalVerzondenDatagrammen, OPBRENGST_byte_AANTAL, aantalVerzondenBytes, aantalVerlorenDatagrammen;
typedef struct {
    int TYPE_gebied, ontvangen_poort, informatie_In_behandeling, Verbonden, Bestand_beëindigen, fout;
    struct tcp_pcb *verbinding_controle;
    struct udp_pcb *datagram_controle;
    unsigned voorkant_invoer, invoer_AANTAL_8f7753a1;
    unsigned char gegevens[4096];
    unsigned lengtelijst[4], poorten[4], peer_eindpunt_nummer;
    uint32_t adressen[4], peer_ADRES;
} socket_eindpunt_3db661a2;
static socket_eindpunt_3db661a2 socketeindpunten[32];
u32_t sys_now(void) { return (u32_t)leesBordmilliseconden(); }
static int foutnummer(err_t hulpvermelding) {
    return hulpvermelding == ERR_MEM || hulpvermelding == ERR_BUF || hulpvermelding == ERR_WOULDBLOCK ? -11 : hulpvermelding == ERR_USE ? -98 :
        hulpvermelding == ERR_RTE ? -101 : hulpvermelding == ERR_RST ? -104 : hulpvermelding == ERR_CONN ? -107 : hulpvermelding == ERR_TIMEOUT ? -110 : -5;
}
static socket_eindpunt_3db661a2 *ophalen_WAARDE(int bestandsingang) { return bestandsingang >= 0 && bestandsingang < 32 && socketeindpunten[bestandsingang].TYPE_gebied ? &socketeindpunten[bestandsingang] : 0; }
static int reserveerRuimte(int TYPE_gebied) {
    for (int rangindex = 0; rangindex < 32; ++rangindex) if (!socketeindpunten[rangindex].TYPE_gebied) {
        memset(&socketeindpunten[rangindex], 0, sizeof(socket_eindpunt_3db661a2)); socketeindpunten[rangindex].TYPE_gebied = TYPE_gebied; socketeindpunten[rangindex].informatie_In_behandeling = -1; return rangindex;
    }
    return -24;
}
static void geefWaardeUit(unsigned codepoint) { verzendgegevens[(kopVanZendwachtrij + aantalVerzendingen++) % sizeof(verzendgegevens)] = codepoint; }
static err_t uitvoer(struct netif *item_AANTAL, struct pbuf *gegevens_functie, const ip4_addr_t *ADRES) {
    (void)item_AANTAL; (void)ADRES;
    if (gegevens_functie->tot_len > 1500 || aantalVerzendingen + 2 * gegevens_functie->tot_len + 2 > sizeof(verzendgegevens)) return ERR_MEM;
    geefWaardeUit(192);
    for (struct pbuf *Volgende_VERSCHUIVING = gegevens_functie; Volgende_VERSCHUIVING; Volgende_VERSCHUIVING = Volgende_VERSCHUIVING->next) for (unsigned rangindex = 0; rangindex < Volgende_VERSCHUIVING->len; rangindex++) {
        unsigned codepoint = ((unsigned char *)Volgende_VERSCHUIVING->payload)[rangindex];
        if (codepoint == 192 || codepoint == 219) { geefWaardeUit(219); geefWaardeUit(codepoint == 192 ? 220 : 221); } else geefWaardeUit(codepoint);
    }
    geefWaardeUit(192); aantalVerzondenDatagrammen++; aantalVerzondenBytes += gegevens_functie->tot_len; return ERR_OK;
}
static err_t Bereid_voor_CLR(struct netif *item_AANTAL) { item_AANTAL->name[0] = 's'; item_AANTAL->name[1] = 'l'; item_AANTAL->mtu = 1500; item_AANTAL->output = uitvoer; return ERR_OK; }
void Bereid_voor_net(void) {
    if (isVoorbereid) return;
    /* UART1 AUX. On real hardware this needs its own pin routing/SLIP link. */
    machine_register(hulpapparaat + 4) |= 1; machine_register(hulpapparaat + 0x60) = 0; machine_register(hulpapparaat + 0x44) = 0;
    machine_register(hulpapparaat + 0x48) = 0xc6; machine_register(hulpapparaat + 0x4c) = 3; machine_register(hulpapparaat + 0x68) = 270; machine_register(hulpapparaat + 0x60) = 3;
    lwip_init();
    ip4_addr_t internetadres, bitmasker, gatewayadres;
    gebruik_bekabeld_net=heeftBekabeldApparaat();
    ip4_addr_set_u32(&internetadres, lwip_htonl(IP_CONFIG_IP));
    ip4_addr_set_u32(&bitmasker, lwip_htonl(IP_CONFIG_NETMASK));
    ip4_addr_set_u32(&gatewayadres, lwip_htonl(IP_CONFIG_GATEWAY));
    if(!netif_add(&verbinding_mobiel, &internetadres, &bitmasker, &gatewayadres, 0, gebruik_bekabeld_net?Bereid_voor_bekabeld_net:Bereid_voor_CLR, gebruik_bekabeld_net?ethernet_input:ip4_input))return;
    netif_set_default(&verbinding_mobiel); netif_set_up(&verbinding_mobiel);if(!gebruik_bekabeld_net)netif_set_link_up(&verbinding_mobiel); isVoorbereid = 1;
    Bereid_voor_extern();
}
static err_t heeftOntvangen(void *extraArgumenten, struct tcp_pcb *TCPBesturingsblok, struct pbuf *gegevens_functie, err_t fout) {
    socket_eindpunt_3db661a2 *tekenreeks_gegevens = extraArgumenten; (void)TCPBesturingsblok; (void)fout;
    if (!gegevens_functie) { tekenreeks_gegevens->Bestand_beëindigen = 1; return ERR_OK; }
    if (gegevens_functie->tot_len > sizeof(tekenreeks_gegevens->gegevens) - tekenreeks_gegevens->invoer_AANTAL_8f7753a1) return ERR_MEM;
    unsigned actueel_functie = (tekenreeks_gegevens->voorkant_invoer + tekenreeks_gegevens->invoer_AANTAL_8f7753a1) % sizeof(tekenreeks_gegevens->gegevens);
    for (struct pbuf *Volgende_VERSCHUIVING = gegevens_functie; Volgende_VERSCHUIVING; Volgende_VERSCHUIVING = Volgende_VERSCHUIVING->next) for (unsigned rangindex = 0; rangindex < Volgende_VERSCHUIVING->len; rangindex++) {
        tekenreeks_gegevens->gegevens[actueel_functie] = ((unsigned char *)Volgende_VERSCHUIVING->payload)[rangindex]; actueel_functie = (actueel_functie + 1) % sizeof(tekenreeks_gegevens->gegevens);
    }
    tekenreeks_gegevens->invoer_AANTAL_8f7753a1 += gegevens_functie->tot_len; pbuf_free(gegevens_functie); return ERR_OK;
}
static void isMislukt(void *extraArgumenten, err_t fout) { socket_eindpunt_3db661a2 *tekenreeks_gegevens = extraArgumenten; tekenreeks_gegevens->verbinding_controle = 0; tekenreeks_gegevens->fout = foutnummer(fout); }
static void terugroepfuncties(socket_eindpunt_3db661a2 *tekenreeks_gegevens) { tcp_arg(tekenreeks_gegevens->verbinding_controle, tekenreeks_gegevens); tcp_recv(tekenreeks_gegevens->verbinding_controle, heeftOntvangen); tcp_err(tekenreeks_gegevens->verbinding_controle, isMislukt); }
static err_t Verbonden(void *extraArgumenten, struct tcp_pcb *TCPBesturingsblok, err_t fout) {
    socket_eindpunt_3db661a2 *tekenreeks_gegevens = extraArgumenten; (void)TCPBesturingsblok; if (fout) tekenreeks_gegevens->fout = foutnummer(fout); else tekenreeks_gegevens->Verbonden = 1; return ERR_OK;
}
static err_t aanvaard(void *extraArgumenten, struct tcp_pcb *TCPBesturingsblok, err_t fout) {
    socket_eindpunt_3db661a2 *bovenliggend = extraArgumenten; if (fout) return fout;
    int bestandsingang = reserveerRuimte(1); if (bestandsingang < 0) return ERR_MEM;
    socket_eindpunt_3db661a2 *tekenreeks_gegevens = &socketeindpunten[bestandsingang]; tekenreeks_gegevens->verbinding_controle = TCPBesturingsblok; tekenreeks_gegevens->Verbonden = 1; tekenreeks_gegevens->informatie_In_behandeling = (int)(bovenliggend - socketeindpunten);
    tekenreeks_gegevens->peer_ADRES = lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(&TCPBesturingsblok->remote_ip))); tekenreeks_gegevens->peer_eindpunt_nummer = TCPBesturingsblok->remote_port;
    terugroepfuncties(tekenreeks_gegevens); return ERR_OK;
}
static void datagram(void *extraArgumenten, struct udp_pcb *TCPBesturingsblok, struct pbuf *gegevens_functie, const ip_addr_t *ADRES, u16_t poortnummer) {
    socket_eindpunt_3db661a2 *tekenreeks_gegevens = extraArgumenten; (void)TCPBesturingsblok;
    if (tekenreeks_gegevens->invoer_AANTAL_8f7753a1 < 4 && gegevens_functie->tot_len <= 512) {
        unsigned plaatsingsindex = (tekenreeks_gegevens->voorkant_invoer + tekenreeks_gegevens->invoer_AANTAL_8f7753a1) % 4;
        pbuf_copy_partial(gegevens_functie, tekenreeks_gegevens->gegevens + plaatsingsindex * 512, gegevens_functie->tot_len, 0);
        tekenreeks_gegevens->lengtelijst[plaatsingsindex] = gegevens_functie->tot_len; tekenreeks_gegevens->poorten[plaatsingsindex] = poortnummer;
        tekenreeks_gegevens->adressen[plaatsingsindex] = lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(ADRES))); tekenreeks_gegevens->invoer_AANTAL_8f7753a1++;
    }
    pbuf_free(gegevens_functie);
}
int maken_socket_eindpunt(int TYPE_gebied) {
    if (!isVoorbereid) return -100;
    if (TYPE_gebied != 1 && TYPE_gebied != 2) return -93;
    int bestandsingang = reserveerRuimte(TYPE_gebied); if (bestandsingang < 0) return bestandsingang;
    socket_eindpunt_3db661a2 *tekenreeks_gegevens = &socketeindpunten[bestandsingang];
    if (TYPE_gebied == 1) { tekenreeks_gegevens->verbinding_controle = tcp_new(); if (tekenreeks_gegevens->verbinding_controle) terugroepfuncties(tekenreeks_gegevens); }
    else { tekenreeks_gegevens->datagram_controle = udp_new(); if (tekenreeks_gegevens->datagram_controle) udp_recv(tekenreeks_gegevens->datagram_controle, datagram, tekenreeks_gegevens); }
    if (!tekenreeks_gegevens->verbinding_controle && !tekenreeks_gegevens->datagram_controle) { tekenreeks_gegevens->TYPE_gebied = 0; return -12; } return bestandsingang;
}
int NET_BIND(int bestandsingang, uint32_t ADRES, unsigned poortnummer) {
    socket_eindpunt_3db661a2 *tekenreeks_gegevens = ophalen_WAARDE(bestandsingang); if (!tekenreeks_gegevens) return -9;
    if (poortnummer > 65535 || (ADRES && ADRES != lwip_ntohl(ip4_addr_get_u32(netif_ip4_addr(&verbinding_mobiel))) && ADRES != 0x7f000001)) return -99;
    ip_addr_t internetadres; ip_addr_set_ip4_u32(&internetadres, lwip_htonl(ADRES));
    err_t hulpvermelding = tekenreeks_gegevens->TYPE_gebied == 1 ? tcp_bind(tekenreeks_gegevens->verbinding_controle, &internetadres, poortnummer) : udp_bind(tekenreeks_gegevens->datagram_controle, &internetadres, poortnummer); return hulpvermelding ? foutnummer(hulpvermelding) : 0;
}
void hergebruikSocketadres(int bestandsingang) { socket_eindpunt_3db661a2 *tekenreeks_gegevens = ophalen_WAARDE(bestandsingang); if (tekenreeks_gegevens && tekenreeks_gegevens->verbinding_controle) ip_set_option(tekenreeks_gegevens->verbinding_controle, SOF_REUSEADDR); }
int luisterOpNetwerk(int bestandsingang) {
    socket_eindpunt_3db661a2 *tekenreeks_gegevens = ophalen_WAARDE(bestandsingang); if (!tekenreeks_gegevens || tekenreeks_gegevens->TYPE_gebied != 1) return -9;
    if (tekenreeks_gegevens->ontvangen_poort) return 0;
    err_t hulpvermelding; struct tcp_pcb *TCPBesturingsblok = tcp_listen_with_backlog_and_err(tekenreeks_gegevens->verbinding_controle, 4, &hulpvermelding);
    if (!TCPBesturingsblok) return foutnummer(hulpvermelding); tekenreeks_gegevens->verbinding_controle = TCPBesturingsblok; tekenreeks_gegevens->ontvangen_poort = 1; tcp_arg(TCPBesturingsblok, tekenreeks_gegevens); tcp_accept(TCPBesturingsblok, aanvaard); return 0;
}
int NET_VERBINDEN(int bestandsingang, uint32_t ADRES, unsigned poortnummer) {
    socket_eindpunt_3db661a2 *tekenreeks_gegevens = ophalen_WAARDE(bestandsingang); if (!tekenreeks_gegevens || tekenreeks_gegevens->TYPE_gebied != 1) return -9;
    if (tekenreeks_gegevens->fout) return tekenreeks_gegevens->fout;
    if (tekenreeks_gegevens->Verbonden) return 0;
    if (tekenreeks_gegevens->peer_eindpunt_nummer) return -115;
    if (!poortnummer || poortnummer > 65535 || !ADRES) return -22;
    ip_addr_t internetadres; ip_addr_set_ip4_u32(&internetadres, lwip_htonl(ADRES));
    tekenreeks_gegevens->peer_ADRES = ADRES; tekenreeks_gegevens->peer_eindpunt_nummer = poortnummer;
    err_t hulpvermelding = tcp_connect(tekenreeks_gegevens->verbinding_controle, &internetadres, poortnummer, Verbonden); return hulpvermelding ? foutnummer(hulpvermelding) : -115;
}
int NET_accepteren(int bestandsingang) {
    socket_eindpunt_3db661a2 *tekenreeks_gegevens = ophalen_WAARDE(bestandsingang); if (!tekenreeks_gegevens || !tekenreeks_gegevens->ontvangen_poort) return -22;
    for (int rangindex = 0; rangindex < 32; rangindex++) if (socketeindpunten[rangindex].TYPE_gebied == 1 && socketeindpunten[rangindex].informatie_In_behandeling == bestandsingang) { socketeindpunten[rangindex].informatie_In_behandeling = -1; return rangindex; }
    return -11;
}
int leesNetwerk(int bestandsingang, void *gegevens, unsigned item_AANTAL) {
    socket_eindpunt_3db661a2 *tekenreeks_gegevens = ophalen_WAARDE(bestandsingang); if (!tekenreeks_gegevens || tekenreeks_gegevens->TYPE_gebied != 1) return -9;
    if (!item_AANTAL) return 0; if (!tekenreeks_gegevens->invoer_AANTAL_8f7753a1) return tekenreeks_gegevens->fout ? tekenreeks_gegevens->fout : tekenreeks_gegevens->Bestand_beëindigen ? 0 : -11;
    if (item_AANTAL > tekenreeks_gegevens->invoer_AANTAL_8f7753a1) item_AANTAL = tekenreeks_gegevens->invoer_AANTAL_8f7753a1;
    for (unsigned rangindex = 0; rangindex < item_AANTAL; rangindex++) { ((unsigned char *)gegevens)[rangindex] = tekenreeks_gegevens->gegevens[tekenreeks_gegevens->voorkant_invoer]; tekenreeks_gegevens->voorkant_invoer = (tekenreeks_gegevens->voorkant_invoer + 1) % sizeof(tekenreeks_gegevens->gegevens); }
    tekenreeks_gegevens->invoer_AANTAL_8f7753a1 -= item_AANTAL; if (tekenreeks_gegevens->verbinding_controle) tcp_recved(tekenreeks_gegevens->verbinding_controle, item_AANTAL); return item_AANTAL;
}
int NET_schrijven(int bestandsingang, const void *gegevens, unsigned item_AANTAL) {
    socket_eindpunt_3db661a2 *tekenreeks_gegevens = ophalen_WAARDE(bestandsingang); if (!tekenreeks_gegevens || tekenreeks_gegevens->TYPE_gebied != 1) return -9;
    if (tekenreeks_gegevens->fout) return tekenreeks_gegevens->fout; if (!tekenreeks_gegevens->verbinding_controle || !tekenreeks_gegevens->Verbonden) return -107;
    if (!item_AANTAL) return 0; if (item_AANTAL > tcp_sndbuf(tekenreeks_gegevens->verbinding_controle)) item_AANTAL = tcp_sndbuf(tekenreeks_gegevens->verbinding_controle);
    if (!item_AANTAL) return -11; if (item_AANTAL > 1024) item_AANTAL = 1024;
    err_t hulpvermelding = tcp_write(tekenreeks_gegevens->verbinding_controle, gegevens, item_AANTAL, TCP_WRITE_FLAG_COPY); if (hulpvermelding) return foutnummer(hulpvermelding);
    tcp_output(tekenreeks_gegevens->verbinding_controle); return item_AANTAL;
}
int e_mailen_datagram(int bestandsingang, const void *gegevens, unsigned item_AANTAL, uint32_t ADRES, unsigned poortnummer) {
    socket_eindpunt_3db661a2 *tekenreeks_gegevens = ophalen_WAARDE(bestandsingang); if (!tekenreeks_gegevens || tekenreeks_gegevens->TYPE_gebied != 2) return -9;
    if (item_AANTAL > 512) return -90; if (!poortnummer || poortnummer > 65535) return -22;
    struct pbuf *gegevens_functie = pbuf_alloc(PBUF_TRANSPORT, item_AANTAL, PBUF_RAM); if (!gegevens_functie) return -11;
    pbuf_take(gegevens_functie, gegevens, item_AANTAL); ip_addr_t internetadres; ip_addr_set_ip4_u32(&internetadres, lwip_htonl(ADRES));
    err_t hulpvermelding = udp_sendto(tekenreeks_gegevens->datagram_controle, gegevens_functie, &internetadres, poortnummer); pbuf_free(gegevens_functie); return hulpvermelding ? foutnummer(hulpvermelding) : (int)item_AANTAL;
}
int ontvangen_datagram(int bestandsingang, void *gegevens, unsigned item_AANTAL) {
    socket_eindpunt_3db661a2 *tekenreeks_gegevens = ophalen_WAARDE(bestandsingang); if (!tekenreeks_gegevens || tekenreeks_gegevens->TYPE_gebied != 2) return -9;
    if (!tekenreeks_gegevens->invoer_AANTAL_8f7753a1) return -11; unsigned actueel_functie = tekenreeks_gegevens->voorkant_invoer;
    if (item_AANTAL > tekenreeks_gegevens->lengtelijst[actueel_functie]) item_AANTAL = tekenreeks_gegevens->lengtelijst[actueel_functie]; memcpy(gegevens, tekenreeks_gegevens->gegevens + actueel_functie * 512, item_AANTAL);
    tekenreeks_gegevens->peer_eindpunt_nummer = tekenreeks_gegevens->poorten[actueel_functie]; tekenreeks_gegevens->peer_ADRES = tekenreeks_gegevens->adressen[actueel_functie]; tekenreeks_gegevens->voorkant_invoer = (actueel_functie + 1) % 4; tekenreeks_gegevens->invoer_AANTAL_8f7753a1--; return item_AANTAL;
}
unsigned net_poortnummer(int bestandsingang) { socket_eindpunt_3db661a2 *tekenreeks_gegevens = ophalen_WAARDE(bestandsingang); return !tekenreeks_gegevens ? 0 : tekenreeks_gegevens->verbinding_controle ? tekenreeks_gegevens->verbinding_controle->local_port : tekenreeks_gegevens->datagram_controle ? tekenreeks_gegevens->datagram_controle->local_port : 0; }
unsigned peer_poortnummer(int bestandsingang) { socket_eindpunt_3db661a2 *tekenreeks_gegevens = ophalen_WAARDE(bestandsingang); return tekenreeks_gegevens ? tekenreeks_gegevens->peer_eindpunt_nummer : 0; }
uint32_t NET_peer_ADRES(int bestandsingang) { socket_eindpunt_3db661a2 *tekenreeks_gegevens = ophalen_WAARDE(bestandsingang); return tekenreeks_gegevens ? tekenreeks_gegevens->peer_ADRES : 0; }
void Sluiten_net(int bestandsingang) {
    socket_eindpunt_3db661a2 *tekenreeks_gegevens = ophalen_WAARDE(bestandsingang); if (!tekenreeks_gegevens) return;
    if (tekenreeks_gegevens->ontvangen_poort) for (int rangindex = 0; rangindex < 32; ++rangindex) if (socketeindpunten[rangindex].TYPE_gebied && socketeindpunten[rangindex].informatie_In_behandeling == bestandsingang) Sluiten_net(rangindex);
    if (tekenreeks_gegevens->verbinding_controle) {
        tcp_arg(tekenreeks_gegevens->verbinding_controle, 0); if (tekenreeks_gegevens->ontvangen_poort) tcp_accept(tekenreeks_gegevens->verbinding_controle, 0); else { tcp_recv(tekenreeks_gegevens->verbinding_controle, 0); tcp_err(tekenreeks_gegevens->verbinding_controle, 0); }
        if (tcp_close(tekenreeks_gegevens->verbinding_controle) != ERR_OK) tcp_abort(tekenreeks_gegevens->verbinding_controle);
    }
    if (tekenreeks_gegevens->datagram_controle) udp_remove(tekenreeks_gegevens->datagram_controle); tekenreeks_gegevens->TYPE_gebied = 0;
}
void inspecteerNetwerk(void) {
    if (!isVoorbereid || navragen) return; navragen = 1;
    if(gebruik_bekabeld_net)inspecteerBekabeldNetwerk(&verbinding_mobiel);
    for (unsigned budget = 0; !gebruik_bekabeld_net && budget < 4096 && (machine_register(hulpapparaat + 0x54) & 1); budget++) {
        unsigned codepoint = machine_register(hulpapparaat + 0x40) & 255;
        if (codepoint == 192) {
            if (ontvangen_gebruik && !ontvangen_fout && !ontvangEscape) {
                struct pbuf *gegevens_functie = pbuf_alloc(PBUF_RAW, ontvangen_gebruik, PBUF_POOL);
                if (gegevens_functie) { OPBRENGST_datagram_AANTAL++; OPBRENGST_byte_AANTAL += ontvangen_gebruik; pbuf_take(gegevens_functie, ontvangen_gegevensbuffer, ontvangen_gebruik); if (verbinding_mobiel.input(gegevens_functie, &verbinding_mobiel) != ERR_OK) { aantalVerlorenDatagrammen++; pbuf_free(gegevens_functie); } }
                else aantalVerlorenDatagrammen++;
            }
            else if (ontvangen_gebruik) aantalVerlorenDatagrammen++;
            ontvangen_gebruik = ontvangen_fout = ontvangEscape = 0;
        } else if (codepoint == 219 && !ontvangEscape) ontvangEscape = 1;
        else {
            if (ontvangEscape) { if (codepoint != 220 && codepoint != 221) ontvangen_fout = 1; codepoint = codepoint == 220 ? 192 : 219; ontvangEscape = 0; }
            if (ontvangen_gebruik < sizeof(ontvangen_gegevensbuffer)) ontvangen_gegevensbuffer[ontvangen_gebruik++] = codepoint; else ontvangen_fout = 1;
        }
    }
    netif_poll(&verbinding_mobiel); sys_check_timeouts(); inspecteerBestandsoverdracht(); inspecteerOpAfstand();
    for (unsigned budget = 0; budget < 4096 && aantalVerzendingen && (machine_register(hulpapparaat + 0x54) & 0x20); budget++) {
        machine_register(hulpapparaat + 0x40) = verzendgegevens[kopVanZendwachtrij]; kopVanZendwachtrij = (kopVanZendwachtrij + 1) % sizeof(verzendgegevens); aantalVerzendingen--;
    }
    navragen = 0;
}

/* Instellingen·조회는 lwIP의 werkelijk_gegevens 인터페이스와 beëindigen_punt 표를 사용한다. */
uint32_t leesNetwerkstatus(unsigned invoer_WAARDE_962f286b, unsigned INDEX) {
    if(invoer_WAARDE_962f286b==20)return gebruik_bekabeld_net;
    if(invoer_WAARDE_962f286b==21)return isVoorbereid&&netif_is_link_up(&verbinding_mobiel);
    if(invoer_WAARDE_962f286b==22)return gebruik_bekabeld_net?bekabeld_net_Statistieken(5):0;
    if (!isVoorbereid) return 0;
    if(gebruik_bekabeld_net&&invoer_WAARDE_962f286b>=4&&invoer_WAARDE_962f286b<=8)return bekabeld_net_Statistieken(invoer_WAARDE_962f286b-4);
    if (invoer_WAARDE_962f286b == 0) return lwip_ntohl(ip4_addr_get_u32(netif_ip4_addr(&verbinding_mobiel)));
    if (invoer_WAARDE_962f286b == 1) return lwip_ntohl(ip4_addr_get_u32(netif_ip4_netmask(&verbinding_mobiel)));
    if (invoer_WAARDE_962f286b == 2) return lwip_ntohl(ip4_addr_get_u32(netif_ip4_gw(&verbinding_mobiel)));
    if (invoer_WAARDE_962f286b == 3) return netif_is_up(&verbinding_mobiel) != 0;
    if (invoer_WAARDE_962f286b == 4) return OPBRENGST_datagram_AANTAL;
    if (invoer_WAARDE_962f286b == 5) return aantalVerzondenDatagrammen;
    if (invoer_WAARDE_962f286b == 6) return OPBRENGST_byte_AANTAL;
    if (invoer_WAARDE_962f286b == 7) return aantalVerzondenBytes;
    if (invoer_WAARDE_962f286b == 8) return aantalVerlorenDatagrammen;
    if (invoer_WAARDE_962f286b == 9) return aantalVerzendingen;
    if (INDEX >= 32) return 0;
    socket_eindpunt_3db661a2 *beëindigen_punt = &socketeindpunten[INDEX];
    if (invoer_WAARDE_962f286b == 10) return beëindigen_punt->TYPE_gebied;
    if (!beëindigen_punt->TYPE_gebied) return 0;
    if (invoer_WAARDE_962f286b == 11) return net_poortnummer(INDEX);
    if (invoer_WAARDE_962f286b == 12) return beëindigen_punt->peer_ADRES;
    if (invoer_WAARDE_962f286b == 13) return beëindigen_punt->peer_eindpunt_nummer;
    if (invoer_WAARDE_962f286b == 14) return beëindigen_punt->ontvangen_poort ? 1 : beëindigen_punt->Bestand_beëindigen ? 3 : beëindigen_punt->fout ? 4 : beëindigen_punt->Verbonden ? 2 : 0;
    if (invoer_WAARDE_962f286b == 15) return beëindigen_punt->invoer_AANTAL_8f7753a1;
    if (invoer_WAARDE_962f286b == 16) {
        const ip_addr_t *ADRES = beëindigen_punt->TYPE_gebied == 1 && beëindigen_punt->verbinding_controle ? &beëindigen_punt->verbinding_controle->local_ip :
            beëindigen_punt->TYPE_gebied == 2 && beëindigen_punt->datagram_controle ? &beëindigen_punt->datagram_controle->local_ip : 0;
        return ADRES ? lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(ADRES))) : 0;
    }
    return 0;
}

int configureren_net(unsigned Actie, uint32_t ADRES, uint32_t masker_WAARDE, uint32_t gateway_WAARDE) {
    if (!isVoorbereid) return -100;
    if (Actie == 1) { netif_set_up(&verbinding_mobiel); return 0; }
    if (Actie == 2) { netif_set_down(&verbinding_mobiel); return 0; }
    if (Actie != 0) return -22;
    /* 유니캐스트 IPv4, 연속 masker_WAARDE, 같은 망의 선택적 standaardwaarde gateway_WAARDE. */
    uint32_t omgekeerdMasker = ~masker_WAARDE;
    if (!masker_WAARDE || (omgekeerdMasker & (omgekeerdMasker + 1)) || !ADRES || (ADRES >> 24) == 127 ||
        (ADRES >> 24) == 0 || (ADRES >> 28) >= 14 ||
        (omgekeerdMasker > 1 && (!(ADRES & omgekeerdMasker) || (ADRES & omgekeerdMasker) == omgekeerdMasker)) ||
        (gateway_WAARDE && ((gateway_WAARDE & masker_WAARDE) != (ADRES & masker_WAARDE) || gateway_WAARDE == ADRES || (gateway_WAARDE >> 28) >= 14 ||
         (omgekeerdMasker > 1 && (!(gateway_WAARDE & omgekeerdMasker) || (gateway_WAARDE & omgekeerdMasker) == omgekeerdMasker))))) return -22;
    /* 기존 연결을 ADRES 변경으로 몰래 끊지 않는다. */
    for (unsigned INDEX = 0; INDEX < 32; INDEX++) if (socketeindpunten[INDEX].TYPE_gebied &&
        !(socketeindpunten[INDEX].ontvangen_poort && socketeindpunten[INDEX].verbinding_controle && ip_addr_isany(&socketeindpunten[INDEX].verbinding_controle->local_ip))) return -16;
    if(gebruik_bekabeld_net)dhcp_stop(&verbinding_mobiel);
    ip4_addr_t nieuwAdres, nieuwMasker, nieuweGatewaywaarde;
    ip4_addr_set_u32(&nieuwAdres, lwip_htonl(ADRES)); ip4_addr_set_u32(&nieuwMasker, lwip_htonl(masker_WAARDE)); ip4_addr_set_u32(&nieuweGatewaywaarde, lwip_htonl(gateway_WAARDE));
    netif_set_addr(&verbinding_mobiel, &nieuwAdres, &nieuwMasker, &nieuweGatewaywaarde);
    return 0;
}

static struct raw_pcb *reactie_eindpunt;
static uint32_t test_ADRES, test_TIJD, reactietijd;
static unsigned test_REEKS, test_id, reactie_REEKS;
static int reactie_Status;
static u8_t heeftAntwoord(void *argumenten, struct raw_pcb *beëindigen_punt, struct pbuf *gegevens, const ip_addr_t *ADRES) {
    (void)argumenten; (void)beëindigen_punt;
    unsigned char kop_WAARDE[20], reactie[16];
    if (reactie_Status != -11 || gegevens->tot_len < 36 ||
        lwip_ntohl(ip4_addr_get_u32(ip_2_ip4(ADRES))) != test_ADRES || pbuf_copy_partial(gegevens, kop_WAARDE, 20, 0) != 20) return 0;
    unsigned header_formaat_wijzigen = (kop_WAARDE[0] & 15) * 4;
    if ((kop_WAARDE[0] >> 4) != 4 || header_formaat_wijzigen < 20 || gegevens->tot_len < header_formaat_wijzigen + 16 ||
        pbuf_copy_partial(gegevens, reactie, 16, header_formaat_wijzigen) != 16 || reactie[0] || reactie[1] ||
        (((unsigned)reactie[4] << 8) | reactie[5]) != test_id ||
        (((unsigned)reactie[6] << 8) | reactie[7]) != test_REEKS ||
        reactie[8] != 'J' || reactie[9] != 'K' || reactie[10] != 'O' || reactie[11] != 'S' ||
        (((uint32_t)reactie[12] << 24) | ((uint32_t)reactie[13] << 16) | ((uint32_t)reactie[14] << 8) | reactie[15]) != test_TIJD) return 0;
    /* raw callback precedes icmp_input: verify the complete ICMP checksum. */
    if (pbuf_remove_header(gegevens, header_formaat_wijzigen)) return 0;
    if (inet_chksum_pbuf(gegevens)) { pbuf_add_header(gegevens, header_formaat_wijzigen); return 0; }
    reactietijd = (uint32_t)leesBordmilliseconden() - test_TIJD; reactie_REEKS = kop_WAARDE[8]; reactie_Status = 0;
    pbuf_free(gegevens); return 1;
}
int START_reactie_test(uint32_t ADRES, unsigned order_WAARDE) {
    if (!isVoorbereid || !netif_is_up(&verbinding_mobiel)) return -100;
    if (!ADRES || (ADRES >> 28) >= 14 || ADRES == 0xffffffffu) return -22;
    if (!reactie_eindpunt) { reactie_eindpunt = raw_new(IP_PROTO_ICMP); if (!reactie_eindpunt) return -12; raw_recv(reactie_eindpunt, heeftAntwoord, 0); }
    test_ADRES = ADRES; test_REEKS = order_WAARDE & 65535; test_id = (test_id + 1) & 65535;
    test_TIJD = leesBordmilliseconden(); reactie_Status = -11; reactietijd = reactie_REEKS = 0;
    unsigned char gegevens[32] = {8,0,0,0};
    gegevens[4] = test_id >> 8; gegevens[5] = test_id; gegevens[6] = test_REEKS >> 8; gegevens[7] = test_REEKS;
    gegevens[8]='J'; gegevens[9]='K'; gegevens[10]='O'; gegevens[11]='S';
    gegevens[12]=test_TIJD >> 24; gegevens[13]=test_TIJD >> 16; gegevens[14]=test_TIJD >> 8; gegevens[15]=test_TIJD;
    for (unsigned plaatsingsindex = 16; plaatsingsindex < sizeof(gegevens); plaatsingsindex++) gegevens[plaatsingsindex] = plaatsingsindex;
    uint16_t verificatie_controlesom = inet_chksum(gegevens, sizeof(gegevens)); memcpy(gegevens + 2, &verificatie_controlesom, 2);
    struct pbuf *datagram = pbuf_alloc(PBUF_IP, sizeof(gegevens), PBUF_RAM); if (!datagram) return -12;
    pbuf_take(datagram, gegevens, sizeof(gegevens)); ip_addr_t doel_eindpunt; ip_addr_set_ip4_u32(&doel_eindpunt, lwip_htonl(ADRES));
    err_t verwerkteWaarde = raw_sendto(reactie_eindpunt, datagram, &doel_eindpunt); pbuf_free(datagram);
    if (verwerkteWaarde) reactie_Status = foutnummer(verwerkteWaarde);
    return verwerkteWaarde ? reactie_Status : 0;
}
int testLezenVanAntwoord(unsigned invoer_WAARDE_962f286b) {
    inspecteerNetwerk();
    return invoer_WAARDE_962f286b == 0 ? reactie_Status : invoer_WAARDE_962f286b == 1 ? (int)reactietijd : invoer_WAARDE_962f286b == 2 ? (int)reactie_REEKS : -22;
}

extern __typeof__(Bereid_voor_net) network_init __attribute__((alias("Bereid_voor_net")));
extern __typeof__(NET_BIND) net_bind __attribute__((alias("NET_BIND")));
extern __typeof__(NET_VERBINDEN) net_connect __attribute__((alias("NET_VERBINDEN")));
extern __typeof__(NET_accepteren) net_accept __attribute__((alias("NET_accepteren")));
extern __typeof__(NET_peer_ADRES) net_peer_address __attribute__((alias("NET_peer_ADRES")));
extern __typeof__(NET_schrijven) net_write __attribute__((alias("NET_schrijven")));
extern __typeof__(Sluiten_net) net_close __attribute__((alias("Sluiten_net")));
extern __typeof__(e_mailen_datagram) net_sendto __attribute__((alias("e_mailen_datagram")));
extern __typeof__(maken_socket_eindpunt) net_socket __attribute__((alias("maken_socket_eindpunt")));
extern __typeof__(net_poortnummer) net_port __attribute__((alias("net_poortnummer")));
extern __typeof__(ontvangen_datagram) net_recvfrom __attribute__((alias("ontvangen_datagram")));
extern __typeof__(peer_poortnummer) net_peer_port __attribute__((alias("peer_poortnummer")));
extern __typeof__(luisterOpNetwerk) net_listen __attribute__((alias("luisterOpNetwerk")));
extern __typeof__(inspecteerNetwerk) network_poll __attribute__((alias("inspecteerNetwerk")));
extern __typeof__(leesNetwerk) net_read __attribute__((alias("leesNetwerk")));
extern __typeof__(hergebruikSocketadres) net_reuse __attribute__((alias("hergebruikSocketadres")));
