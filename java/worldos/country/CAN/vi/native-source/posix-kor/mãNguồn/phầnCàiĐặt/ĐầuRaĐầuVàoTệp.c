#include <ABITệp.h>
#include "RanhGiớiGọi.h"

int sốLỗi;
int kếtQuảLờiGọi(int kếtQuả) {
    if (kếtQuả < 0) { sốLỗi = -kếtQuả; return -1; }
    return kếtQuả;
}
int mởTệp(const char *tênMụcTệp, int mởCácThiếtLập, ...) {
    mode_t cấpQuyềnQuyền = 0;
    if (mởCácThiếtLập & O_CREAT) {
        __builtin_va_list cácĐốiSố;
        __builtin_va_start(cácĐốiSố, mởCácThiếtLập);
        cấpQuyềnQuyền = __builtin_va_arg(cácĐốiSố, mode_t);
        __builtin_va_end(cácĐốiSố);
    }
    return kếtQuảLờiGọi(jkoros_syscall(30, (int)tênMụcTệp, mởCácThiếtLập, cấpQuyềnQuyền, 0, 0));
}
int tạoTệp(const char *tênMụcTệp, mode_t cấpQuyềnQuyền) { return mởTệp(tênMụcTệp, O_WRONLY | O_CREAT | O_TRUNC, cấpQuyềnQuyền); }
ssize_t đọcDữLiệuTệp(int bộMôTảTệp, void *DữLiệu, size_t sốLượngByte) {
    return kếtQuảLờiGọi(jkoros_syscall(31, bộMôTảTệp, (int)DữLiệu, sốLượngByte, 0, 0));
}
ssize_t ghiDữLiệuTệp(int bộMôTảTệp, const void *DữLiệu, size_t sốLượngByte) {
    return kếtQuảLờiGọi(jkoros_syscall(32, bộMôTảTệp, (int)DữLiệu, sốLượngByte, 0, 0));
}
int đóngTệp(int bộMôTảTệp) { return kếtQuảLờiGọi(jkoros_syscall(33, bộMôTảTệp, 0, 0, 0, 0)); }
off_t dịchVịTệp(int bộMôTảTệp, off_t giáTrịĐộLệch, int gốcCâyDựÁn) {
    return kếtQuảLờiGọi(jkoros_syscall(34, bộMôTảTệp, giáTrịĐộLệch, gốcCâyDựÁn, 0, 0));
}
int bộMôTảTệpBảnSao(int bộMôTảTệp) { return kếtQuảLờiGọi(jkoros_syscall(35, bộMôTảTệp, 0, 0, 0, 0)); }
int tạiBộMôTảTệpBảnSao(int bộMôTảTệp, int bộMôTảMới) { return kếtQuảLờiGọi(jkoros_syscall(36, bộMôTảTệp, bộMôTảMới, 0, 0, 0)); }
int đọcTìnhTrạngTệp(int bộMôTảTệp, struct stat *giáTrịTrạngThái) { return kếtQuảLờiGọi(jkoros_syscall(37, bộMôTảTệp, (int)giáTrịTrạngThái, 0, 0, 0)); }
int gỡTênMụcTệp(const char *tênMụcTệp) { return kếtQuảLờiGọi(jkoros_syscall(38, (int)tênMụcTệp, 0, 0, 0, 0)); }
int đặtGiáTrịĐộDàiTệp(int bộMôTảTệp, off_t sốLượngByte) { return kếtQuảLờiGọi(jkoros_syscall(39, bộMôTảTệp, sốLượngByte, 0, 0, 0)); }
int lưuTrữTệpChốt(int bộMôTảTệp) { return kếtQuảLờiGọi(jkoros_syscall(47, bộMôTảTệp, 0, 0, 0, 0)); }
int bộMôTảTệpĐiềuKhiển(int bộMôTảTệp, int lệnh, ...) {
    int giáTrị = 0;
    if (lệnh == F_DUPFD || lệnh == F_DUPFD_CLOEXEC || lệnh == F_SETFD || lệnh == F_SETFL) {
        __builtin_va_list cácĐốiSố;
        __builtin_va_start(cácĐốiSố, lệnh); giáTrị = __builtin_va_arg(cácĐốiSố, int); __builtin_va_end(cácĐốiSố);
    }
    return kếtQuảLờiGọi(jkoros_syscall(40, bộMôTảTệp, lệnh, giáTrị, 0, 0));
}

int open(const char *tênMụcTệp, int mởCácThiếtLập, ...) {
    mode_t cấpQuyềnQuyền = 0;
    if (mởCácThiếtLập & O_CREAT) {
        __builtin_va_list cácĐốiSố;
        __builtin_va_start(cácĐốiSố, mởCácThiếtLập);
        cấpQuyềnQuyền = __builtin_va_arg(cácĐốiSố, mode_t);
        __builtin_va_end(cácĐốiSố);
    }
    return mởTệp(tênMụcTệp, mởCácThiếtLập, cấpQuyềnQuyền);
}
int creat(const char *tênMụcTệp, mode_t cấpQuyềnQuyền) {
    return tạoTệp(tênMụcTệp, cấpQuyềnQuyền);
}
ssize_t read(int bộMôTảTệp, void *DữLiệu, size_t sốLượngByte) {
    return đọcDữLiệuTệp(bộMôTảTệp, DữLiệu, sốLượngByte);
}
ssize_t write(int bộMôTảTệp, const void *DữLiệu, size_t sốLượngByte) {
    return ghiDữLiệuTệp(bộMôTảTệp, DữLiệu, sốLượngByte);
}
int close(int bộMôTảTệp) {
    return đóngTệp(bộMôTảTệp);
}
off_t lseek(int bộMôTảTệp, off_t giáTrịĐộLệch, int gốcCâyDựÁn) {
    return dịchVịTệp(bộMôTảTệp, giáTrịĐộLệch, gốcCâyDựÁn);
}
int dup(int bộMôTảTệp) {
    return bộMôTảTệpBảnSao(bộMôTảTệp);
}
int dup2(int bộMôTảTệp, int bộMôTảMới) {
    return tạiBộMôTảTệpBảnSao(bộMôTảTệp, bộMôTảMới);
}
int unlink(const char *tênMụcTệp) {
    return gỡTênMụcTệp(tênMụcTệp);
}
int ftruncate(int bộMôTảTệp, off_t sốLượngByte) {
    return đặtGiáTrịĐộDàiTệp(bộMôTảTệp, sốLượngByte);
}
int fsync(int bộMôTảTệp) {
    return lưuTrữTệpChốt(bộMôTảTệp);
}
int fstat(int bộMôTảTệp, struct stat *giáTrịTrạngThái) {
    return đọcTìnhTrạngTệp(bộMôTảTệp, giáTrịTrạngThái);
}
int fcntl(int bộMôTảTệp, int lệnh, ...) {
    int giáTrị = 0;
    if (lệnh == F_DUPFD || lệnh == F_DUPFD_CLOEXEC || lệnh == F_SETFD || lệnh == F_SETFL) {
        __builtin_va_list cácĐốiSố;
        __builtin_va_start(cácĐốiSố, lệnh); giáTrị = __builtin_va_arg(cácĐốiSố, int); __builtin_va_end(cácĐốiSố);
    }
    return bộMôTảTệpĐiềuKhiển(bộMôTảTệp, lệnh, giáTrị);
}
