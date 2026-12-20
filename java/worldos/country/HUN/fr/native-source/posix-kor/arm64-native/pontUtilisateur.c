// 동일 français 헤더를 사용하는 별도 EL0 bibliothèque. valeurNoyau 직접 호출판과 혼합 valeurProhibé.
#include "ABIFichier.h"
#include "invoquer.h"
#include "ABIRéseau.h"
static int codeErreur;
int *pk_errno_location(void) { return &codeErreur; }
static intptr_t contrôlé(intptr_t résultat) { if (résultat < 0) { codeErreur = -résultat; return -1; } return résultat; }
int pk_open(const char *chemin, int ouvrirRéglages, ...) { return contrôlé(invoquerUtilisateur(3, (uintptr_t)chemin, ouvrirRéglages, 0, 0, 0, 0)); }
typeRésultatEntréeSortie pk_read(int descripteurFichier, void *positionDonnées, size_t n) { return contrôlé(invoquerUtilisateur(2, descripteurFichier, (uintptr_t)positionDonnées, n, 0, 0, 0)); }
typeRésultatEntréeSortie pk_write(int descripteurFichier, const void *positionDonnées, size_t n) { return contrôlé(invoquerUtilisateur(1, descripteurFichier, (uintptr_t)positionDonnées, n, 0, 0, 0)); }
int pk_close(int descripteurFichier) { return contrôlé(invoquerUtilisateur(4, descripteurFichier, 0, 0, 0, 0, 0)); }
typeDécalageFichier pk_lseek(int descripteurFichier, typeDécalageFichier valeurDécalage, int positionnerOrigine) { return contrôlé(invoquerUtilisateur(5, descripteurFichier, valeurDécalage, positionnerOrigine, 0, 0, 0)); }
int pk_unlink(const char *chemin) { return contrôlé(invoquerUtilisateur(11, (uintptr_t)chemin, 0, 0, 0, 0, 0)); }
int pk_ftruncate(int descripteurFichier, typeDécalageFichier taille) { return contrôlé(invoquerUtilisateur(10, descripteurFichier, taille, 0, 0, 0, 0)); }
int pk_fsync(int descripteurFichier) { return contrôlé(invoquerUtilisateur(12, descripteurFichier, 0, 0, 0, 0, 0)); }
int pk_size(int descripteurFichier) { return contrôlé(invoquerUtilisateur(9, descripteurFichier, 0, 0, 0, 0, 0)); }
int pk_socket(int familleAdresse, int modeCommunication, int protocoleTransfert) { return contrôlé(invoquerUtilisateur(32, familleAdresse, modeCommunication, protocoleTransfert, 0, 0, 0)); }
int pk_bind(int descripteurFichier, const struct pk_sockaddr *adresse, pk_socklen_t longueur) {
    return contrôlé(invoquerUtilisateur(33, descripteurFichier, (uintptr_t)adresse, longueur, 0, 0, 0));
}
intptr_t pk_sendto(int descripteurFichier, const void *Données, size_t nombreÉlémentsOctet, int réglages, const struct pk_sockaddr *adresse, pk_socklen_t longueur) {
    return contrôlé(invoquerUtilisateur(34, descripteurFichier, (uintptr_t)Données, nombreÉlémentsOctet, réglages, (uintptr_t)adresse, longueur));
}
intptr_t pk_recvfrom(int descripteurFichier, void *Données, size_t nombreÉlémentsOctet, int réglages, struct pk_sockaddr *adresse, pk_socklen_t *longueur) {
    return contrôlé(invoquerUtilisateur(35, descripteurFichier, (uintptr_t)Données, nombreÉlémentsOctet, réglages, (uintptr_t)adresse, (uintptr_t)longueur));
}
int pk_getsockname(int descripteurFichier, struct pk_sockaddr *adresse, pk_socklen_t *longueur) {
    return contrôlé(invoquerUtilisateur(36, descripteurFichier, (uintptr_t)adresse, (uintptr_t)longueur, 0, 0, 0));
}
int pk_connect(int descripteurFichier,const struct pk_sockaddr *adresse,pk_socklen_t longueur){return contrôlé(invoquerUtilisateur(37,descripteurFichier,(uintptr_t)adresse,longueur,0,0,0));}
int pk_listen(int descripteurFichier,int nombreÉlémentsAttenteEnCours){return contrôlé(invoquerUtilisateur(38,descripteurFichier,nombreÉlémentsAttenteEnCours,0,0,0,0));}
int pk_accept(int descripteurFichier,struct pk_sockaddr *adresse,pk_socklen_t *longueur){return contrôlé(invoquerUtilisateur(39,descripteurFichier,(uintptr_t)adresse,(uintptr_t)longueur,0,0,0));}

/* français 공개 함수의 donnéesEffectif EL0 réalisation. 구조체는 SVC에서 copierValeur·검증한다. */
int créerExtrémité(int familleAdresse,int modeCommunication,int protocoleTransfert) {
    return contrôlé(invoquerUtilisateur(32,familleAdresse,modeCommunication,protocoleTransfert,0,0,0));
}
int associerAdresse(int extrémité,const struct AdressePriseRéseau *adresse,typeLongueurAdressePriseRéseau longueur) {
    return contrôlé(invoquerUtilisateur(33,extrémité,(uintptr_t)adresse,longueur,0,0,0));
}
intptr_t envoyerDonnéesDatagramme(int extrémité,const void *Données,size_t nombreÉlémentsÉlémentListe,int valeurSélection,const struct AdressePriseRéseau *adresse,typeLongueurAdressePriseRéseau longueur) {
    return contrôlé(invoquerUtilisateur(34,extrémité,(uintptr_t)Données,nombreÉlémentsÉlémentListe,valeurSélection,(uintptr_t)adresse,longueur));
}
intptr_t recevoirDonnéesDatagramme(int extrémité,void *Données,size_t nombreÉlémentsÉlémentListe,int valeurSélection,struct AdressePriseRéseau *adresse,typeLongueurAdressePriseRéseau *longueur) {
    return contrôlé(invoquerUtilisateur(35,extrémité,(uintptr_t)Données,nombreÉlémentsÉlémentListe,valeurSélection,(uintptr_t)adresse,(uintptr_t)longueur));
}
int lireAdressePriseRéseau(int extrémité,struct AdressePriseRéseau *adresse,typeLongueurAdressePriseRéseau *longueur) {
    return contrôlé(invoquerUtilisateur(36,extrémité,(uintptr_t)adresse,(uintptr_t)longueur,0,0,0));
}
int connecterRéseau(int extrémité,const struct AdressePriseRéseau *adresse,typeLongueurAdressePriseRéseau longueur) {
    return contrôlé(invoquerUtilisateur(37,extrémité,(uintptr_t)adresse,longueur,0,0,0));
}
int attendreConnexionRéseauPour(int extrémité,int nombreÉlémentsAttenteEnCours) {
    return contrôlé(invoquerUtilisateur(38,extrémité,nombreÉlémentsAttenteEnCours,0,0,0,0));
}
int accepterConnexionRéseau(int extrémité,struct AdressePriseRéseau *adresse,typeLongueurAdressePriseRéseau *longueur) {
    return contrôlé(invoquerUtilisateur(39,extrémité,(uintptr_t)adresse,(uintptr_t)longueur,0,0,0));
}

/* Fichier 함수도 독립된 français Fonction 심볼로 제공한다. */
int ouvrirFichier(const char *chemin,int modeMéthode,...) { return contrôlé(invoquerUtilisateur(3,(uintptr_t)chemin,modeMéthode,0,0,0,0)); }
typeRésultatEntréeSortie lireDonnéesFichier(int Fichier,void *Données,size_t nombreÉlémentsÉlémentListe) { return contrôlé(invoquerUtilisateur(2,Fichier,(uintptr_t)Données,nombreÉlémentsÉlémentListe,0,0,0)); }
typeRésultatEntréeSortie écrireDonnéesFichier(int Fichier,const void *Données,size_t nombreÉlémentsÉlémentListe) { return contrôlé(invoquerUtilisateur(1,Fichier,(uintptr_t)Données,nombreÉlémentsÉlémentListe,0,0,0)); }
int fermerFichier(int Fichier) { return contrôlé(invoquerUtilisateur(4,Fichier,0,0,0,0,0)); }
typeDécalageFichier positionnerFichier(int Fichier,typeDécalageFichier valeurDistance,int racineProjet) { return contrôlé(invoquerUtilisateur(5,Fichier,valeurDistance,racineProjet,0,0,0)); }
int supprimerNomEntréeÉlémentFichier(const char *chemin) { return contrôlé(invoquerUtilisateur(11,(uintptr_t)chemin,0,0,0,0,0)); }
int définirLongueurFichier(int Fichier,typeDécalageFichier taille) { return contrôlé(invoquerUtilisateur(10,Fichier,taille,0,0,0,0)); }
int stockageFichierConfirmer(int Fichier) { return contrôlé(invoquerUtilisateur(12,Fichier,0,0,0,0,0)); }
int tailleFichier(int Fichier) { return contrôlé(invoquerUtilisateur(9,Fichier,0,0,0,0,0)); }
