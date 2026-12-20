#ifndef JKOROS_ARM64_NATIVE_FILE_H
#define JKOROS_ARM64_NATIVE_FILE_H
#include <stddef.h>
#include <stdint.h>
#ifdef __cplusplus
extern "C" {
#endif
// 독립된 bare-metal ABI. Linux/i386의 헤더나 libc와 혼합하지 않는다.
typedef intptr_t kiểuKếtQuảVàoRa;
typedef size_t kiểuSốLượngByte;
typedef int64_t kiểuĐộLệchTệp;
int *pk_errno_location(void);
int pk_open(const char *đườngDẫn, int mởCácThiếtLập, ...);
kiểuKếtQuảVàoRa pk_read(int bộMôTảTệp, void *DữLiệu, size_t sốLượngByte);
kiểuKếtQuảVàoRa pk_write(int bộMôTảTệp, const void *DữLiệu, size_t sốLượngByte);
int pk_close(int bộMôTảTệp);
kiểuĐộLệchTệp pk_lseek(int bộMôTảTệp, kiểuĐộLệchTệp giáTrịĐộLệch, int dịchVịGốc);
int pk_unlink(const char *đườngDẫn);
int pk_ftruncate(int bộMôTảTệp, kiểuĐộLệchTệp cỡ);
int pk_fsync(int bộMôTảTệp);
int pk_size(int bộMôTảTệp);
int mởTệp(const char *đườngDẫn, int chếĐộPhươngThức, ...);
kiểuKếtQuảVàoRa đọcDữLiệuTệp(int Tệp, void *DữLiệu, size_t sốLượngPhầnMục);
kiểuKếtQuảVàoRa ghiDữLiệuTệp(int Tệp, const void *DữLiệu, size_t sốLượngPhầnMục);
int đóngTệp(int Tệp);
kiểuĐộLệchTệp dịchVịTệp(int Tệp, kiểuĐộLệchTệp giáTrịKhoảngCách, int gốcCâyDựÁn);
int gỡTênMụcTệp(const char *đườngDẫn);
int đặtGiáTrịĐộDàiTệp(int Tệp, kiểuĐộLệchTệp cỡ);
int lưuTrữTệpChốt(int Tệp);
int cỡTệp(int Tệp);
#ifdef __cplusplus
}
#endif
#define sốLỗi (*pk_errno_location())
#define đọcGiáTrịChỉ 0
#define ghiGiáTrịChỉ 1
#define GhiĐọc 2
#define ThiếuNếuTạo 0x40
#define tạoTệpMới 0xc0
#define CácNộiDungCắtNgắn 0x200
#define thêmCuốiKếtThúcTại 0x400
#define PhầnĐầuTừ 0
#define gốcCâyHiệnTại 1
#define gốcKếtThúc 2
#endif
