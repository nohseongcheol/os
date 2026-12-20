#ifndef systeemeigen_net_header
#define systeemeigen_net_header
#include <stdint.h>
#include <stddef.h>
void Bereid_voor_net(void);
void inspecteerNetwerk(void);
int maken_socket_eindpunt(int TYPE_gebied);
int NET_BIND(int bestandsingang, uint32_t ADRES, unsigned poortnummer);
int luisterOpNetwerk(int bestandsingang);
void hergebruikSocketadres(int bestandsingang);
int NET_VERBINDEN(int bestandsingang, uint32_t ADRES, unsigned poortnummer);
int NET_accepteren(int bestandsingang);
int leesNetwerk(int bestandsingang, void *gegevens, unsigned item_AANTAL);
int NET_schrijven(int bestandsingang, const void *gegevens, unsigned item_AANTAL);
int e_mailen_datagram(int bestandsingang, const void *gegevens, unsigned item_AANTAL, uint32_t ADRES, unsigned poortnummer);
int ontvangen_datagram(int bestandsingang, void *gegevens, unsigned item_AANTAL);
unsigned net_poortnummer(int bestandsingang);
unsigned peer_poortnummer(int bestandsingang);
uint32_t NET_peer_ADRES(int bestandsingang);
void Sluiten_net(int bestandsingang);
int bestandsoverdracht_controle(int Actie);
void inspecteerBestandsoverdracht(void);
uint32_t leesNetwerkstatus(unsigned invoer_WAARDE_962f286b, unsigned INDEX);
int configureren_net(unsigned Actie, uint32_t ADRES, uint32_t masker_WAARDE, uint32_t gateway_WAARDE);
int START_reactie_test(uint32_t ADRES, unsigned order_WAARDE);
int testLezenVanAntwoord(unsigned invoer_WAARDE_962f286b);
#endif
