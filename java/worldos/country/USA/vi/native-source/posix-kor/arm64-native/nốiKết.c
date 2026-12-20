#include "ABITệp.h"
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

static int kếtQuảLờiGọi(int giáTrị) {
    if (giáTrị < 0) { sốLỗi = -giáTrị; return -1; }
    return giáTrị;
}
static int chuyểnĐườngDẫnChoNhân(const char *đườngDẫn) {
    if (!đườngDẫn) return kếtQuảLờiGọi(-14);
    size_t độDài = 0;
    while (độDài < 64 && đườngDẫn[độDài]) độDài++;
    if (kếtQuảLờiGọi(jfs_path_start((int32_t)độDài)) < 0) return -1;
    for (size_t giáTrịChỉSốDưới = 0; giáTrịChỉSốDưới < độDài; giáTrịChỉSốDưới++)
        if (kếtQuảLờiGọi(jfs_path_byte(giáTrịChỉSốDưới, (unsigned char)đườngDẫn[giáTrịChỉSốDưới])) < 0) return -1;
    return 0;
}
int mởTệp(const char *đườngDẫn, int mởCácThiếtLập, ...) {
    // phầnMụcHiệnTại 파일에는 cácQuyềnTruyCập 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (chuyểnĐườngDẫnChoNhân(đườngDẫn) < 0) return -1;
    return kếtQuảLờiGọi(jfs_open(mởCácThiếtLập));
}
kiểuKếtQuảVàoRa đọcDữLiệuTệp(int bộMôTảTệp, void *DữLiệu, size_t sốLượngByte) {
    if (sốLượngByte > INTPTR_MAX) return kếtQuảLờiGọi(-22);
    if (!DữLiệu && sốLượngByte) return kếtQuảLờiGọi(-14);
    if (!sốLượngByte) return kếtQuảLờiGọi(jfs_seek(bộMôTảTệp, 0, 1)) < 0 ? -1 : 0;
    unsigned char *vịTríDữLiệu = DữLiệu;
    size_t sốLượngĐãHoànTất = 0;
    while (sốLượngĐãHoànTất < sốLượngByte) {
        int giáTrị = jfs_read(bộMôTảTệp);
        if (giáTrị < 0) return sốLượngĐãHoànTất ? (kiểuKếtQuảVàoRa)sốLượngĐãHoànTất : kếtQuảLờiGọi(giáTrị);
        if (giáTrị == 256) break;
        vịTríDữLiệu[sốLượngĐãHoànTất++] = giáTrị;
    }
    return sốLượngĐãHoànTất;
}
kiểuKếtQuảVàoRa ghiDữLiệuTệp(int bộMôTảTệp, const void *DữLiệu, size_t sốLượngByte) {
    if (sốLượngByte > INTPTR_MAX) return kếtQuảLờiGọi(-22);
    if (!DữLiệu && sốLượngByte) return kếtQuảLờiGọi(-14);
    if (!sốLượngByte) return kếtQuảLờiGọi(jfs_seek(bộMôTảTệp, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *vịTríDữLiệu = DữLiệu;
    size_t sốLượngĐãHoànTất = 0;
    while (sốLượngĐãHoànTất < sốLượngByte) {
        int giáTrị = jfs_write(bộMôTảTệp, vịTríDữLiệu[sốLượngĐãHoànTất]);
        if (giáTrị < 0) return sốLượngĐãHoànTất ? (kiểuKếtQuảVàoRa)sốLượngĐãHoànTất : kếtQuảLờiGọi(giáTrị);
        sốLượngĐãHoànTất++;
    }
    return sốLượngĐãHoànTất;
}
int đóngTệp(int bộMôTảTệp) { return kếtQuảLờiGọi(jfs_close(bộMôTảTệp)); }
kiểuĐộLệchTệp dịchVịTệp(int bộMôTảTệp, kiểuĐộLệchTệp giáTrịĐộLệch, int dịchVịGốc) {
    if (giáTrịĐộLệch < -16384 || giáTrịĐộLệch > 16384) return kếtQuảLờiGọi(-22);
    return kếtQuảLờiGọi(jfs_seek(bộMôTảTệp, (int32_t)giáTrịĐộLệch, dịchVịGốc));
}
int gỡTênMụcTệp(const char *đườngDẫn) { return chuyểnĐườngDẫnChoNhân(đườngDẫn) < 0 ? -1 : kếtQuảLờiGọi(jfs_unlink()); }
int đặtGiáTrịĐộDàiTệp(int bộMôTảTệp, kiểuĐộLệchTệp cỡ) {
    if (cỡ < 0 || cỡ > 16384) return kếtQuảLờiGọi(-22);
    return kếtQuảLờiGọi(jfs_truncate(bộMôTảTệp, (int32_t)cỡ));
}
int lưuTrữTệpChốt(int bộMôTảTệp) {
    if (kếtQuảLờiGọi(jfs_size(bộMôTảTệp)) < 0) return -1;
    return kếtQuảLờiGọi(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 giáTrịSaiLuậnLý 응답하지 않는다.
}
int cỡTệp(int bộMôTảTệp) { return kếtQuảLờiGọi(jfs_size(bộMôTảTệp)); }

/* Tệp 함수도 독립된 tiếngViệt Hàm 심볼로 제공한다. */
int pk_open(const char *đườngDẫn,int chếĐộPhươngThức,...) { return mởTệp(đườngDẫn,chếĐộPhươngThức); }
kiểuKếtQuảVàoRa pk_read(int Tệp,void *DữLiệu,size_t sốLượngPhầnMục) { return đọcDữLiệuTệp(Tệp,DữLiệu,sốLượngPhầnMục); }
kiểuKếtQuảVàoRa pk_write(int Tệp,const void *DữLiệu,size_t sốLượngPhầnMục) { return ghiDữLiệuTệp(Tệp,DữLiệu,sốLượngPhầnMục); }
int pk_close(int Tệp) { return đóngTệp(Tệp); }
kiểuĐộLệchTệp pk_lseek(int Tệp,kiểuĐộLệchTệp giáTrịKhoảngCách,int gốcCâyDựÁn) { return dịchVịTệp(Tệp,giáTrịKhoảngCách,gốcCâyDựÁn); }
int pk_unlink(const char *đườngDẫn) { return gỡTênMụcTệp(đườngDẫn); }
int pk_ftruncate(int Tệp,kiểuĐộLệchTệp cỡ) { return đặtGiáTrịĐộDàiTệp(Tệp,cỡ); }
int pk_fsync(int Tệp) { return lưuTrữTệpChốt(Tệp); }
int pk_size(int Tệp) { return cỡTệp(Tệp); }
