#include "ABIFichier.h"
// 이 기호는 ARM64 AOT 변환기가 Java 메서드의 AAPCS64 래퍼로 만든다.
extern int32_t jfs_path_start(int32_t);
extern int32_t jfs_path_byte(int32_t, int32_t);
extern int32_t jfs_open(int32_t);
extern int32_t jfs_read(int32_t);
extern int32_t jfs_write(int32_t, int32_t);
extern int32_t jfs_close(int32_t);
extern int32_t jfs_seek(int32_t, int32_t, int32_t);
extern int32_t jfs_unlink(void);
extern int32_t jfs_truncate(int32_t, int32_t);
extern int32_t jfs_size(int32_t);

static int résultatInvocation(int valeur) {
    if (valeur < 0) { numéroErreur = -valeur; return -1; }
    return valeur;
}
static int transmettreCheminAuNoyau(const char *chemin) {
    if (!chemin) return résultatInvocation(-14);
    size_t longueur = 0;
    while (longueur < 64 && chemin[longueur]) longueur++;
    if (résultatInvocation(jfs_path_start((int32_t)longueur)) < 0) return -1;
    for (size_t valeurIndiceTableau = 0; valeurIndiceTableau < longueur; valeurIndiceTableau++)
        if (résultatInvocation(jfs_path_byte(valeurIndiceTableau, (unsigned char)chemin[valeurIndiceTableau])) < 0) return -1;
    return 0;
}
int ouvrirFichier(const char *chemin, int ouvrirRéglages, ...) {
    // élémentListeActuel 파일에는 permissionsAccès 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (transmettreCheminAuNoyau(chemin) < 0) return -1;
    return résultatInvocation(jfs_open(ouvrirRéglages));
}
typeRésultatEntréeSortie lireDonnéesFichier(int descripteurFichier, void *Données, size_t nombreÉlémentsOctet) {
    if (nombreÉlémentsOctet > INTPTR_MAX) return résultatInvocation(-22);
    if (!Données && nombreÉlémentsOctet) return résultatInvocation(-14);
    if (!nombreÉlémentsOctet) return résultatInvocation(jfs_seek(descripteurFichier, 0, 1)) < 0 ? -1 : 0;
    unsigned char *positionDonnées = Données;
    size_t nombreÉlémentsAchevé = 0;
    while (nombreÉlémentsAchevé < nombreÉlémentsOctet) {
        int valeur = jfs_read(descripteurFichier);
        if (valeur < 0) return nombreÉlémentsAchevé ? (typeRésultatEntréeSortie)nombreÉlémentsAchevé : résultatInvocation(valeur);
        if (valeur == 256) break;
        positionDonnées[nombreÉlémentsAchevé++] = valeur;
    }
    return nombreÉlémentsAchevé;
}
typeRésultatEntréeSortie écrireDonnéesFichier(int descripteurFichier, const void *Données, size_t nombreÉlémentsOctet) {
    if (nombreÉlémentsOctet > INTPTR_MAX) return résultatInvocation(-22);
    if (!Données && nombreÉlémentsOctet) return résultatInvocation(-14);
    if (!nombreÉlémentsOctet) return résultatInvocation(jfs_seek(descripteurFichier, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *positionDonnées = Données;
    size_t nombreÉlémentsAchevé = 0;
    while (nombreÉlémentsAchevé < nombreÉlémentsOctet) {
        int valeur = jfs_write(descripteurFichier, positionDonnées[nombreÉlémentsAchevé]);
        if (valeur < 0) return nombreÉlémentsAchevé ? (typeRésultatEntréeSortie)nombreÉlémentsAchevé : résultatInvocation(valeur);
        nombreÉlémentsAchevé++;
    }
    return nombreÉlémentsAchevé;
}
int fermerFichier(int descripteurFichier) { return résultatInvocation(jfs_close(descripteurFichier)); }
typeDécalageFichier positionnerFichier(int descripteurFichier, typeDécalageFichier valeurDécalage, int positionnerOrigine) {
    if (valeurDécalage < -16384 || valeurDécalage > 16384) return résultatInvocation(-22);
    return résultatInvocation(jfs_seek(descripteurFichier, (int32_t)valeurDécalage, positionnerOrigine));
}
int supprimerNomEntréeÉlémentFichier(const char *chemin) { return transmettreCheminAuNoyau(chemin) < 0 ? -1 : résultatInvocation(jfs_unlink()); }
int définirLongueurFichier(int descripteurFichier, typeDécalageFichier taille) {
    if (taille < 0 || taille > 16384) return résultatInvocation(-22);
    return résultatInvocation(jfs_truncate(descripteurFichier, (int32_t)taille));
}
int stockageFichierConfirmer(int descripteurFichier) {
    if (résultatInvocation(jfs_size(descripteurFichier)) < 0) return -1;
    return résultatInvocation(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 valeurFaux 응답하지 않는다.
}
int tailleFichier(int descripteurFichier) { return résultatInvocation(jfs_size(descripteurFichier)); }

/* Fichier 함수도 독립된 français Fonction 심볼로 제공한다. */
int pk_open(const char *chemin,int modeMéthode,...) { return ouvrirFichier(chemin,modeMéthode); }
typeRésultatEntréeSortie pk_read(int Fichier,void *Données,size_t nombreÉlémentsÉlémentListe) { return lireDonnéesFichier(Fichier,Données,nombreÉlémentsÉlémentListe); }
typeRésultatEntréeSortie pk_write(int Fichier,const void *Données,size_t nombreÉlémentsÉlémentListe) { return écrireDonnéesFichier(Fichier,Données,nombreÉlémentsÉlémentListe); }
int pk_close(int Fichier) { return fermerFichier(Fichier); }
typeDécalageFichier pk_lseek(int Fichier,typeDécalageFichier valeurDistance,int racineProjet) { return positionnerFichier(Fichier,valeurDistance,racineProjet); }
int pk_unlink(const char *chemin) { return supprimerNomEntréeÉlémentFichier(chemin); }
int pk_ftruncate(int Fichier,typeDécalageFichier taille) { return définirLongueurFichier(Fichier,taille); }
int pk_fsync(int Fichier) { return stockageFichierConfirmer(Fichier); }
int pk_size(int Fichier) { return tailleFichier(Fichier); }
