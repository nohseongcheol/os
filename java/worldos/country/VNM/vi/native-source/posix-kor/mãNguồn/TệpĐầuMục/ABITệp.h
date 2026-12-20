#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int mởTệp(const char *tênMụcTệp, int mởCácThiếtLập, ...);
int tạoTệp(const char *tênMụcTệp, mode_t cấpQuyềnQuyền);
ssize_t đọcDữLiệuTệp(int bộMôTảTệp, void *DữLiệu, size_t sốLượngByte);
ssize_t ghiDữLiệuTệp(int bộMôTảTệp, const void *DữLiệu, size_t sốLượngByte);
int đóngTệp(int bộMôTảTệp);
off_t dịchVịTệp(int bộMôTảTệp, off_t giáTrịĐộLệch, int gốcCâyDựÁn);
int bộMôTảTệpBảnSao(int bộMôTảTệp);
int tạiBộMôTảTệpBảnSao(int bộMôTảTệp, int bộMôTảMới);
int gỡTênMụcTệp(const char *tênMụcTệp);
int đặtGiáTrịĐộDàiTệp(int bộMôTảTệp, off_t sốLượngByte);
int lưuTrữTệpChốt(int bộMôTảTệp);
int đọcTìnhTrạngTệp(int bộMôTảTệp, struct stat *giáTrịTrạngThái);
int bộMôTảTệpĐiềuKhiển(int bộMôTảTệp, int lệnh, ...);
#ifdef __cplusplus
}
#endif
#define đọcGiáTrịChỉ O_RDONLY
#define ghiGiáTrịChỉ O_WRONLY
#define GhiĐọc O_RDWR
#define ThiếuNếuTạo O_CREAT
#define tạoTệpMới (O_CREAT | O_EXCL)
#define CácNộiDungCắtNgắn O_TRUNC
#define thêmCuốiKếtThúcTại O_APPEND
#define chờKhôngThựcHiện O_NONBLOCK
#define PhầnĐầuTừ SEEK_SET
#define gốcCâyHiệnTại SEEK_CUR
#define gốcKếtThúc SEEK_END
#define tìnhTrạngTệp stat
typedef size_t kiểuSốLượngByte;
typedef ssize_t kiểuKếtQuảVàoRa;
typedef off_t kiểuĐộLệchTệp;
#endif
