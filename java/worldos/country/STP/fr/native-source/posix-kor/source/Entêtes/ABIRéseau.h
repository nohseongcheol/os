#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int créerExtrémité(int schémaAdresse, int genreRéseau, int numéroContrat);
int associerAdresse(int descripteurFichier, const struct sockaddr *adresse, socklen_t longueurAdresse);
ssize_t envoyerDonnéesDatagramme(int descripteurFichier, const void *Données, size_t nombreÉlémentsOctet, int réglages,
               const struct sockaddr *adresse, socklen_t longueurAdresse);
ssize_t recevoirDonnéesDatagramme(int descripteurFichier, void *Données, size_t nombreÉlémentsOctet, int réglages,
                 struct sockaddr *adresse, socklen_t *longueurAdresse);
int lireAdressePriseRéseau(int descripteurFichier, struct sockaddr *adresse, socklen_t *longueurAdresse);
int changerRéglagesRéseau(int descripteurFichier, int valeurCouche, int nomRéglages, const void *valeur, socklen_t longueurValeur);
int analyserAdresseRéseau(int schémaAdresse, const char *Chaîne, void *adresse);
const char *adresseRéseauFormat(int schémaAdresse, const void *adresse, char *Chaîne, socklen_t valeurCapacité);
uint16_t courtRéseau(uint16_t valeur);
uint32_t entierRéseau(uint32_t valeur);
uint16_t courtOrdrePériphérique(uint16_t valeur);
uint32_t entierOrdrePériphérique(uint32_t valeur);
#ifdef __cplusplus
}
#endif
#endif
