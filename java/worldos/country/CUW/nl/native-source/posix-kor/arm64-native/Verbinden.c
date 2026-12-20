#include "BestandsABI.h"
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

static int result(int WAARDE) {
    if (WAARDE < 0) { foutnummer = -WAARDE; return -1; }
    return WAARDE;
}
static int padAanKernelDoorgeven(const char *pad) {
    if (!pad) return result(-14);
    size_t tijdsduur_WAARDE = 0;
    while (tijdsduur_WAARDE < 64 && pad[tijdsduur_WAARDE]) tijdsduur_WAARDE++;
    if (result(jfs_path_start((int32_t)tijdsduur_WAARDE)) < 0) return -1;
    for (size_t subscript_WAARDE = 0; subscript_WAARDE < tijdsduur_WAARDE; subscript_WAARDE++)
        if (result(jfs_path_byte(subscript_WAARDE, (unsigned char)pad[subscript_WAARDE])) < 0) return -1;
    return 0;
}
int open_Bestand(const char *pad, int open_Instellingen, ...) {
    // actueel_item 파일에는 machtigingen 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (padAanKernelDoorgeven(pad) < 0) return -1;
    return result(jfs_open(open_Instellingen));
}
typeVanIOResultaat leesBestandsgegevens(int fd, void *gegevens, size_t byte_AANTAL) {
    if (byte_AANTAL > INTPTR_MAX) return result(-22);
    if (!gegevens && byte_AANTAL) return result(-14);
    if (!byte_AANTAL) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *gegevens_functie = gegevens;
    size_t Voltooid_AANTAL = 0;
    while (Voltooid_AANTAL < byte_AANTAL) {
        int WAARDE = jfs_read(fd);
        if (WAARDE < 0) return Voltooid_AANTAL ? (typeVanIOResultaat)Voltooid_AANTAL : result(WAARDE);
        if (WAARDE == 256) break;
        gegevens_functie[Voltooid_AANTAL++] = WAARDE;
    }
    return Voltooid_AANTAL;
}
typeVanIOResultaat schrijven_Bestand_gegevens(int fd, const void *gegevens, size_t byte_AANTAL) {
    if (byte_AANTAL > INTPTR_MAX) return result(-22);
    if (!gegevens && byte_AANTAL) return result(-14);
    if (!byte_AANTAL) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *gegevens_functie = gegevens;
    size_t Voltooid_AANTAL = 0;
    while (Voltooid_AANTAL < byte_AANTAL) {
        int WAARDE = jfs_write(fd, gegevens_functie[Voltooid_AANTAL]);
        if (WAARDE < 0) return Voltooid_AANTAL ? (typeVanIOResultaat)Voltooid_AANTAL : result(WAARDE);
        Voltooid_AANTAL++;
    }
    return Voltooid_AANTAL;
}
int Sluiten_Bestand(int fd) { return result(jfs_close(fd)); }
Bestand_VERSCHUIVING_TYPE zoeken_Bestand(int fd, Bestand_VERSCHUIVING_TYPE VERSCHUIVING_WAARDE, int zoeken_oorsprong) {
    if (VERSCHUIVING_WAARDE < -16384 || VERSCHUIVING_WAARDE > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)VERSCHUIVING_WAARDE, zoeken_oorsprong));
}
int verwijderen_Bestand_invoer_naam(const char *pad) { return padAanKernelDoorgeven(pad) < 0 ? -1 : result(jfs_unlink()); }
int set_Bestand_tijdsduur(int fd, Bestand_VERSCHUIVING_TYPE Grootte) {
    if (Grootte < 0 || Grootte > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Grootte));
}
int doorvoeren_Files(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 ONWAAR_WAARDE 응답하지 않는다.
}
int bestandsgrootte(int fd) { return result(jfs_size(fd)); }

/* bestand 함수도 독립된 Nederlands FUNCTIE_WAARDE 심볼로 제공한다. */
int pk_open(const char *pad,int methode_MODUS,...) { return open_Bestand(pad,methode_MODUS); }
typeVanIOResultaat pk_read(int bestand,void *gegevens,size_t item_AANTAL) { return leesBestandsgegevens(bestand,gegevens,item_AANTAL); }
typeVanIOResultaat pk_write(int bestand,const void *gegevens,size_t item_AANTAL) { return schrijven_Bestand_gegevens(bestand,gegevens,item_AANTAL); }
int pk_close(int bestand) { return Sluiten_Bestand(bestand); }
Bestand_VERSCHUIVING_TYPE pk_lseek(int bestand,Bestand_VERSCHUIVING_TYPE afstand,int Taken_wortel) { return zoeken_Bestand(bestand,afstand,Taken_wortel); }
int pk_unlink(const char *pad) { return verwijderen_Bestand_invoer_naam(pad); }
int pk_ftruncate(int bestand,Bestand_VERSCHUIVING_TYPE Grootte) { return set_Bestand_tijdsduur(bestand,Grootte); }
int pk_fsync(int bestand) { return doorvoeren_Files(bestand); }
int pk_size(int bestand) { return bestandsgrootte(bestand); }
