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

static int result(int قدر) {
    if (قدر < 0) { 오류번호 = -قدر; return -1; }
    return قدر;
}
static int path_set(const char *راههه) {
    if (!راههه) return result(-14);
    size_t لمبائي_قدر = 0;
    while (لمبائي_قدر < 64 && راههه[لمبائي_قدر]) لمبائي_قدر++;
    if (result(jfs_path_start((int32_t)لمبائي_قدر)) < 0) return -1;
    for (size_t ذيلي_نوشته_قدر = 0; ذيلي_نوشته_قدر < لمبائي_قدر; ذيلي_نوشته_قدر++)
        if (result(jfs_path_byte(ذيلي_نوشته_قدر, (unsigned char)راههه[ذيلي_نوشته_قدر])) < 0) return -1;
    return 0;
}
int ٺاھيو_فائل(const char *راههه, int ٺاھيو_سيٽنگون, ...) {
    // 현재 파일에는 اجازتون 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(راههه) < 0) return -1;
    return result(jfs_open(ٺاھيو_سيٽنگون));
}
입출력결과형 파일자료읽기(int fd, void *ڪوائف, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ڪوائف && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = ڪوائف;
    size_t done = 0;
    while (done < count) {
        int قدر = jfs_read(fd);
        if (قدر < 0) return done ? (입출력결과형)done : result(قدر);
        if (قدر == 256) break;
        p[done++] = قدر;
    }
    return done;
}
입출력결과형 لکو_فائل_ڪوائف(int fd, const void *ڪوائف, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ڪوائف && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = ڪوائف;
    size_t done = 0;
    while (done < count) {
        int قدر = jfs_write(fd, p[done]);
        if (قدر < 0) return done ? (입출력결과형)done : result(قدر);
        done++;
    }
    return done;
}
int بند_ڪرڻ_فائل(int fd) { return result(jfs_close(fd)); }
فائل_آف_سيٽ_قسم ڳولا_فائل(int fd, فائل_آف_سيٽ_قسم آف_سيٽ_قدر, int origin) {
    if (آف_سيٽ_قدر < -16384 || آف_سيٽ_قدر > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)آف_سيٽ_قدر, origin));
}
int هٽايو_فائل_داخلا_نالو(const char *راههه) { return path_set(راههه) < 0 ? -1 : result(jfs_unlink()); }
int سيٽ_فائل_لمبائي(int fd, فائل_آف_سيٽ_قسم سائيز) {
    if (سائيز < 0 || سائيز > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)سائيز));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 غلط 응답하지 않는다.
}
int فائل_سائيز(int fd) { return result(jfs_size(fd)); }

/* فائل 함수도 독립된 한국어 فعل_قدر 심볼로 제공한다. */
int pk_open(const char *راههه,int طريقو_موڊ,...) { return ٺاھيو_فائل(راههه,طريقو_موڊ); }
입출력결과형 pk_read(int فائل,void *ڪوائف,size_t 개수) { return 파일자료읽기(فائل,ڪوائف,개수); }
입출력결과형 pk_write(int فائل,const void *ڪوائف,size_t 개수) { return لکو_فائل_ڪوائف(فائل,ڪوائف,개수); }
int pk_close(int فائل) { return بند_ڪرڻ_فائل(فائل); }
فائل_آف_سيٽ_قسم pk_lseek(int فائل,فائل_آف_سيٽ_قسم 거리,int 기준) { return ڳولا_فائل(فائل,거리,기준); }
int pk_unlink(const char *راههه) { return هٽايو_فائل_داخلا_نالو(راههه); }
int pk_ftruncate(int فائل,فائل_آف_سيٽ_قسم سائيز) { return سيٽ_فائل_لمبائي(فائل,سائيز); }
int pk_fsync(int فائل) { return 파일저장확정(فائل); }
int pk_size(int فائل) { return فائل_سائيز(فائل); }
