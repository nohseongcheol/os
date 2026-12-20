#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int ouvrirFichier(const char *nomEntréeÉlémentFichier, int ouvrirRéglages, ...);
int créerFichier(const char *nomEntréeÉlémentFichier, mode_t accorderPermission);
ssize_t lireDonnéesFichier(int descripteurFichier, void *Données, size_t nombreÉlémentsOctet);
ssize_t écrireDonnéesFichier(int descripteurFichier, const void *Données, size_t nombreÉlémentsOctet);
int fermerFichier(int descripteurFichier);
off_t positionnerFichier(int descripteurFichier, off_t valeurDécalage, int racineProjet);
int descripteurFichierDuplicata(int descripteurFichier);
int àPositionDescripteurFichierDuplicata(int descripteurFichier, int descripteurNouveau);
int supprimerNomEntréeÉlémentFichier(const char *nomEntréeÉlémentFichier);
int définirLongueurFichier(int descripteurFichier, off_t nombreÉlémentsOctet);
int stockageFichierConfirmer(int descripteurFichier);
int lireÉtatFichier(int descripteurFichier, struct stat *valeurÉtatValeur);
int descripteurFichierContrôle(int descripteurFichier, int commande, ...);
#ifdef __cplusplus
}
#endif
#define lireValeurSeulement O_RDONLY
#define écrireValeurSeulement O_WRONLY
#define ÉcrireLire O_RDWR
#define ManquantSiCréer O_CREAT
#define créerFichierNouveau (O_CREAT | O_EXCL)
#define ContenuTronquer O_TRUNC
#define ajouterFinFinÀPosition O_APPEND
#define attendrePasFaire O_NONBLOCK
#define DébutDepuis SEEK_SET
#define racineActuel SEEK_CUR
#define origineFin SEEK_END
#define étatFichier stat
typedef size_t typeNombreÉlémentsOctet;
typedef ssize_t typeRésultatEntréeSortie;
typedef off_t typeDécalageFichier;
#endif
