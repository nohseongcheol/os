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

static int result(int મૂલ્ય) {
    if (મૂલ્ય < 0) { 오류번호 = -મૂલ્ય; return -1; }
    return મૂલ્ય;
}
static int path_set(const char *પથ) {
    if (!પથ) return result(-14);
    size_t લંબાઈ_મૂલ્ય = 0;
    while (લંબાઈ_મૂલ્ય < 64 && પથ[લંબાઈ_મૂલ્ય]) લંબાઈ_મૂલ્ય++;
    if (result(jfs_path_start((int32_t)લંબાઈ_મૂલ્ય)) < 0) return -1;
    for (size_t સબસ્ક્રિપ્ટ_મૂલ્ય = 0; સબસ્ક્રિપ્ટ_મૂલ્ય < લંબાઈ_મૂલ્ય; સબસ્ક્રિપ્ટ_મૂલ્ય++)
        if (result(jfs_path_byte(સબસ્ક્રિપ્ટ_મૂલ્ય, (unsigned char)પથ[સબસ્ક્રિપ્ટ_મૂલ્ય])) < 0) return -1;
    return 0;
}
int બનાવો_ફાઇલ(const char *પથ, int બનાવો_સેટિંગ્સ, ...) {
    // 현재 파일에는 અનુમતિ 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(પથ) < 0) return -1;
    return result(jfs_open(બનાવો_સેટિંગ્સ));
}
입출력결과형 파일자료읽기(int fd, void *ડેટા, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ડેટા && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *ડેટા_સ્થિતિ = ડેટા;
    size_t done = 0;
    while (done < count) {
        int મૂલ્ય = jfs_read(fd);
        if (મૂલ્ય < 0) return done ? (입출력결과형)done : result(મૂલ્ય);
        if (મૂલ્ય == 256) break;
        ડેટા_સ્થિતિ[done++] = મૂલ્ય;
    }
    return done;
}
입출력결과형 લખો_ફાઇલ_ડેટા(int fd, const void *ડેટા, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ડેટા && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *ડેટા_સ્થિતિ = ડેટા;
    size_t done = 0;
    while (done < count) {
        int મૂલ્ય = jfs_write(fd, ડેટા_સ્થિતિ[done]);
        if (મૂલ્ય < 0) return done ? (입출력결과형)done : result(મૂલ્ય);
        done++;
    }
    return done;
}
int બંધ_કરો_ફાઇલ(int fd) { return result(jfs_close(fd)); }
ફાઇલ_ઑફસેટ_લખો સીક_ફાઇલ(int fd, ફાઇલ_ઑફસેટ_લખો ઑફસેટ_મૂલ્ય, int origin) {
    if (ઑફસેટ_મૂલ્ય < -16384 || ઑફસેટ_મૂલ્ય > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)ઑફસેટ_મૂલ્ય, origin));
}
int કાઢી_નાંખો_ફાઇલ_પ્રવેશ_નામ(const char *પથ) { return path_set(પથ) < 0 ? -1 : result(jfs_unlink()); }
int સેટ_ફાઇલ_લંબાઈ(int fd, ફાઇલ_ઑફસેટ_લખો માપ) {
    if (માપ < 0 || માપ > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)માપ));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 ખોટું 응답하지 않는다.
}
int ફાઇલ_આકાર(int fd) { return result(jfs_size(fd)); }

/* ફાઈલ 함수도 독립된 ગુજરાતી ફંક્શંસ_મૂલ્ય 심볼로 제공한다. */
int pk_open(const char *પથ,int પદ્ધતિ_મોડ,...) { return બનાવો_ફાઇલ(પથ,પદ્ધતિ_મોડ); }
입출력결과형 pk_read(int ફાઈલ,void *ડેટા,size_t 개수) { return 파일자료읽기(ફાઈલ,ડેટા,개수); }
입출력결과형 pk_write(int ફાઈલ,const void *ડેટા,size_t 개수) { return લખો_ફાઇલ_ડેટા(ફાઈલ,ડેટા,개수); }
int pk_close(int ફાઈલ) { return બંધ_કરો_ફાઇલ(ફાઈલ); }
ફાઇલ_ઑફસેટ_લખો pk_lseek(int ફાઈલ,ફાઇલ_ઑફસેટ_લખો 거리,int પ્રોજેક્ટ_રૂટ) { return સીક_ફાઇલ(ફાઈલ,거리,પ્રોજેક્ટ_રૂટ); }
int pk_unlink(const char *પથ) { return કાઢી_નાંખો_ફાઇલ_પ્રવેશ_નામ(પથ); }
int pk_ftruncate(int ફાઈલ,ફાઇલ_ઑફસેટ_લખો માપ) { return સેટ_ફાઇલ_લંબાઈ(ફાઈલ,માપ); }
int pk_fsync(int ફાઈલ) { return 파일저장확정(ફાઈલ); }
int pk_size(int ફાઈલ) { return ફાઇલ_આકાર(ફાઈલ); }
