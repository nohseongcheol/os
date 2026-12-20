// 동일 Nederlands 헤더를 사용하는 별도 EL0 bibliotheek. kernel_WAARDE 직접 호출판과 혼합 verbodenWaarde.
#include "BestandsABI.h"
#include "roepAan.h"
#include "NetwerkABI.h"
static int foutcode;
int *pk_errno_location(void) { return &foutcode; }
static intptr_t resultaatGecontroleerd(intptr_t resultaat) { if (resultaat < 0) { foutcode = -resultaat; return -1; } return resultaat; }
int pk_open(const char *pad, int open_Instellingen, ...) { return resultaatGecontroleerd(doeGebruikersaanroep(3, (uintptr_t)pad, open_Instellingen, 0, 0, 0, 0)); }
typeVanIOResultaat pk_read(int fd, void *gegevens_functie, size_t n) { return resultaatGecontroleerd(doeGebruikersaanroep(2, fd, (uintptr_t)gegevens_functie, n, 0, 0, 0)); }
typeVanIOResultaat pk_write(int fd, const void *gegevens_functie, size_t n) { return resultaatGecontroleerd(doeGebruikersaanroep(1, fd, (uintptr_t)gegevens_functie, n, 0, 0, 0)); }
int pk_close(int fd) { return resultaatGecontroleerd(doeGebruikersaanroep(4, fd, 0, 0, 0, 0, 0)); }
Bestand_VERSCHUIVING_TYPE pk_lseek(int fd, Bestand_VERSCHUIVING_TYPE VERSCHUIVING_WAARDE, int zoeken_oorsprong) { return resultaatGecontroleerd(doeGebruikersaanroep(5, fd, VERSCHUIVING_WAARDE, zoeken_oorsprong, 0, 0, 0)); }
int pk_unlink(const char *pad) { return resultaatGecontroleerd(doeGebruikersaanroep(11, (uintptr_t)pad, 0, 0, 0, 0, 0)); }
int pk_ftruncate(int fd, Bestand_VERSCHUIVING_TYPE Grootte) { return resultaatGecontroleerd(doeGebruikersaanroep(10, fd, Grootte, 0, 0, 0, 0)); }
int pk_fsync(int fd) { return resultaatGecontroleerd(doeGebruikersaanroep(12, fd, 0, 0, 0, 0, 0)); }
int pk_size(int fd) { return resultaatGecontroleerd(doeGebruikersaanroep(9, fd, 0, 0, 0, 0, 0)); }
int pk_socket(int ADRES_Gezin, int communicatie_MODUS, int transfer_protocol) { return resultaatGecontroleerd(doeGebruikersaanroep(32, ADRES_Gezin, communicatie_MODUS, transfer_protocol, 0, 0, 0)); }
int pk_bind(int fd, const struct pk_sockaddr *ADRES, pk_socklen_t tijdsduur_WAARDE) {
    return resultaatGecontroleerd(doeGebruikersaanroep(33, fd, (uintptr_t)ADRES, tijdsduur_WAARDE, 0, 0, 0));
}
intptr_t pk_sendto(int fd, const void *gegevens, size_t byte_AANTAL, int Instellingen, const struct pk_sockaddr *ADRES, pk_socklen_t tijdsduur_WAARDE) {
    return resultaatGecontroleerd(doeGebruikersaanroep(34, fd, (uintptr_t)gegevens, byte_AANTAL, Instellingen, (uintptr_t)ADRES, tijdsduur_WAARDE));
}
intptr_t pk_recvfrom(int fd, void *gegevens, size_t byte_AANTAL, int Instellingen, struct pk_sockaddr *ADRES, pk_socklen_t *tijdsduur_WAARDE) {
    return resultaatGecontroleerd(doeGebruikersaanroep(35, fd, (uintptr_t)gegevens, byte_AANTAL, Instellingen, (uintptr_t)ADRES, (uintptr_t)tijdsduur_WAARDE));
}
int pk_getsockname(int fd, struct pk_sockaddr *ADRES, pk_socklen_t *tijdsduur_WAARDE) {
    return resultaatGecontroleerd(doeGebruikersaanroep(36, fd, (uintptr_t)ADRES, (uintptr_t)tijdsduur_WAARDE, 0, 0, 0));
}
int pk_connect(int fd,const struct pk_sockaddr *ADRES,pk_socklen_t tijdsduur_WAARDE){return resultaatGecontroleerd(doeGebruikersaanroep(37,fd,(uintptr_t)ADRES,tijdsduur_WAARDE,0,0,0));}
int pk_listen(int fd,int Wachten_AANTAL){return resultaatGecontroleerd(doeGebruikersaanroep(38,fd,Wachten_AANTAL,0,0,0,0));}
int pk_accept(int fd,struct pk_sockaddr *ADRES,pk_socklen_t *tijdsduur_WAARDE){return resultaatGecontroleerd(doeGebruikersaanroep(39,fd,(uintptr_t)ADRES,(uintptr_t)tijdsduur_WAARDE,0,0,0));}

/* Nederlands 공개 함수의 werkelijk_gegevens EL0 implementatie. 구조체는 SVC에서 kopiëren_WAARDE·검증한다. */
int maken_eindpunt(int ADRES_Gezin,int communicatie_MODUS,int transfer_protocol) {
    return resultaatGecontroleerd(doeGebruikersaanroep(32,ADRES_Gezin,communicatie_MODUS,transfer_protocol,0,0,0));
}
int BIND_ADRES(int eindpunt,const struct socket_ADRES *ADRES,socket_ADRES_tijdsduur_TYPE tijdsduur_WAARDE) {
    return resultaatGecontroleerd(doeGebruikersaanroep(33,eindpunt,(uintptr_t)ADRES,tijdsduur_WAARDE,0,0,0));
}
intptr_t e_mailen_datagram_gegevens(int eindpunt,const void *gegevens,size_t item_AANTAL,int selectie_WAARDE,const struct socket_ADRES *ADRES,socket_ADRES_tijdsduur_TYPE tijdsduur_WAARDE) {
    return resultaatGecontroleerd(doeGebruikersaanroep(34,eindpunt,(uintptr_t)gegevens,item_AANTAL,selectie_WAARDE,(uintptr_t)ADRES,tijdsduur_WAARDE));
}
intptr_t ontvangen_datagram_gegevens(int eindpunt,void *gegevens,size_t item_AANTAL,int selectie_WAARDE,struct socket_ADRES *ADRES,socket_ADRES_tijdsduur_TYPE *tijdsduur_WAARDE) {
    return resultaatGecontroleerd(doeGebruikersaanroep(35,eindpunt,(uintptr_t)gegevens,item_AANTAL,selectie_WAARDE,(uintptr_t)ADRES,(uintptr_t)tijdsduur_WAARDE));
}
int leesSocketadres(int eindpunt,struct socket_ADRES *ADRES,socket_ADRES_tijdsduur_TYPE *tijdsduur_WAARDE) {
    return resultaatGecontroleerd(doeGebruikersaanroep(36,eindpunt,(uintptr_t)ADRES,(uintptr_t)tijdsduur_WAARDE,0,0,0));
}
int VERBINDEN_net(int eindpunt,const struct socket_ADRES *ADRES,socket_ADRES_tijdsduur_TYPE tijdsduur_WAARDE) {
    return resultaatGecontroleerd(doeGebruikersaanroep(37,eindpunt,(uintptr_t)ADRES,tijdsduur_WAARDE,0,0,0));
}
int wachtOpNetwerkverbinding(int eindpunt,int Wachten_AANTAL) {
    return resultaatGecontroleerd(doeGebruikersaanroep(38,eindpunt,Wachten_AANTAL,0,0,0,0));
}
int accepteren_netwerkverbinding(int eindpunt,struct socket_ADRES *ADRES,socket_ADRES_tijdsduur_TYPE *tijdsduur_WAARDE) {
    return resultaatGecontroleerd(doeGebruikersaanroep(39,eindpunt,(uintptr_t)ADRES,(uintptr_t)tijdsduur_WAARDE,0,0,0));
}

/* bestand 함수도 독립된 Nederlands FUNCTIE_WAARDE 심볼로 제공한다. */
int open_Bestand(const char *pad,int methode_MODUS,...) { return resultaatGecontroleerd(doeGebruikersaanroep(3,(uintptr_t)pad,methode_MODUS,0,0,0,0)); }
typeVanIOResultaat leesBestandsgegevens(int bestand,void *gegevens,size_t item_AANTAL) { return resultaatGecontroleerd(doeGebruikersaanroep(2,bestand,(uintptr_t)gegevens,item_AANTAL,0,0,0)); }
typeVanIOResultaat schrijven_Bestand_gegevens(int bestand,const void *gegevens,size_t item_AANTAL) { return resultaatGecontroleerd(doeGebruikersaanroep(1,bestand,(uintptr_t)gegevens,item_AANTAL,0,0,0)); }
int Sluiten_Bestand(int bestand) { return resultaatGecontroleerd(doeGebruikersaanroep(4,bestand,0,0,0,0,0)); }
Bestand_VERSCHUIVING_TYPE zoeken_Bestand(int bestand,Bestand_VERSCHUIVING_TYPE afstand,int Taken_wortel) { return resultaatGecontroleerd(doeGebruikersaanroep(5,bestand,afstand,Taken_wortel,0,0,0)); }
int verwijderen_Bestand_invoer_naam(const char *pad) { return resultaatGecontroleerd(doeGebruikersaanroep(11,(uintptr_t)pad,0,0,0,0,0)); }
int set_Bestand_tijdsduur(int bestand,Bestand_VERSCHUIVING_TYPE Grootte) { return resultaatGecontroleerd(doeGebruikersaanroep(10,bestand,Grootte,0,0,0,0)); }
int doorvoeren_Files(int bestand) { return resultaatGecontroleerd(doeGebruikersaanroep(12,bestand,0,0,0,0,0)); }
int bestandsgrootte(int bestand) { return resultaatGecontroleerd(doeGebruikersaanroep(9,bestand,0,0,0,0,0)); }
