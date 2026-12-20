#include "파일규약.h"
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

static int result(int τιμή) {
    if (τιμή < 0) { αριθμός_σφάλματος = -τιμή; return -1; }
    return τιμή;
}
static int στείλεΔιαδρομήΣτονΠυρήνα(const char *ΔΙΑΔΡΟΜΗ) {
    if (!ΔΙΑΔΡΟΜΗ) return result(-14);
    size_t διάρκεια_τιμή = 0;
    while (διάρκεια_τιμή < 64 && ΔΙΑΔΡΟΜΗ[διάρκεια_τιμή]) διάρκεια_τιμή++;
    if (result(jfs_path_start((int32_t)διάρκεια_τιμή)) < 0) return -1;
    for (size_t δείκτης_τιμή = 0; δείκτης_τιμή < διάρκεια_τιμή; δείκτης_τιμή++)
        if (result(jfs_path_byte(δείκτης_τιμή, (unsigned char)ΔΙΑΔΡΟΜΗ[δείκτης_τιμή])) < 0) return -1;
    return 0;
}
int ανοίγω_Αρχείο(const char *ΔΙΑΔΡΟΜΗ, int ανοίγω_Ρυθμίσεις, ...) {
    // τρέχων_στοιχείο 파일에는 δικαιώματα 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (στείλεΔιαδρομήΣτονΠυρήνα(ΔΙΑΔΡΟΜΗ) < 0) return -1;
    return result(jfs_open(ανοίγω_Ρυθμίσεις));
}
입출력결과형 파일자료읽기(int fd, void *δεδομένα, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!δεδομένα && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *δεδομένα_θέση = δεδομένα;
    size_t done = 0;
    while (done < count) {
        int τιμή = jfs_read(fd);
        if (τιμή < 0) return done ? (입출력결과형)done : result(τιμή);
        if (τιμή == 256) break;
        δεδομένα_θέση[done++] = τιμή;
    }
    return done;
}
입출력결과형 εγγράφω_Αρχείο_δεδομένα(int fd, const void *δεδομένα, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!δεδομένα && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *δεδομένα_θέση = δεδομένα;
    size_t done = 0;
    while (done < count) {
        int τιμή = jfs_write(fd, δεδομένα_θέση[done]);
        if (τιμή < 0) return done ? (입출력결과형)done : result(τιμή);
        done++;
    }
    return done;
}
int κλείνω_Αρχείο(int fd) { return result(jfs_close(fd)); }
Αρχείο_Υπέρθεση_Τύπος αναζητώ_Αρχείο(int fd, Αρχείο_Υπέρθεση_Τύπος Υπέρθεση_τιμή, int αναζητώ_προέλευση) {
    if (Υπέρθεση_τιμή < -16384 || Υπέρθεση_τιμή > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)Υπέρθεση_τιμή, αναζητώ_προέλευση));
}
int καταργώ_Αρχείο_καταχώρηση_όνομα(const char *ΔΙΑΔΡΟΜΗ) { return στείλεΔιαδρομήΣτονΠυρήνα(ΔΙΑΔΡΟΜΗ) < 0 ? -1 : result(jfs_unlink()); }
int σύνολο_Αρχείο_διάρκεια(int fd, Αρχείο_Υπέρθεση_Τύπος Μέγεθος) {
    if (Μέγεθος < 0 || Μέγεθος > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Μέγεθος));
}
int δέσμευση_Αρχεία(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int μέγεθος_αρχείου(int fd) { return result(jfs_size(fd)); }

/* Αρχείο 함수도 독립된 ελληνικά συνάρτηση_τιμή 심볼로 제공한다. */
int pk_open(const char *ΔΙΑΔΡΟΜΗ,int μέθοδος_λειτουργία,...) { return ανοίγω_Αρχείο(ΔΙΑΔΡΟΜΗ,μέθοδος_λειτουργία); }
입출력결과형 pk_read(int Αρχείο,void *δεδομένα,size_t 개수) { return 파일자료읽기(Αρχείο,δεδομένα,개수); }
입출력결과형 pk_write(int Αρχείο,const void *δεδομένα,size_t 개수) { return εγγράφω_Αρχείο_δεδομένα(Αρχείο,δεδομένα,개수); }
int pk_close(int Αρχείο) { return κλείνω_Αρχείο(Αρχείο); }
Αρχείο_Υπέρθεση_Τύπος pk_lseek(int Αρχείο,Αρχείο_Υπέρθεση_Τύπος απομάκρυνση,int έργο_ρίζα) { return αναζητώ_Αρχείο(Αρχείο,απομάκρυνση,έργο_ρίζα); }
int pk_unlink(const char *ΔΙΑΔΡΟΜΗ) { return καταργώ_Αρχείο_καταχώρηση_όνομα(ΔΙΑΔΡΟΜΗ); }
int pk_ftruncate(int Αρχείο,Αρχείο_Υπέρθεση_Τύπος Μέγεθος) { return σύνολο_Αρχείο_διάρκεια(Αρχείο,Μέγεθος); }
int pk_fsync(int Αρχείο) { return δέσμευση_Αρχεία(Αρχείο); }
int pk_size(int Αρχείο) { return μέγεθος_αρχείου(Αρχείο); }
