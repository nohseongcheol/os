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
static int path_set(const char *راہ) {
    if (!راہ) return result(-14);
    size_t لمبائی_قدر = 0;
    while (لمبائی_قدر < 64 && راہ[لمبائی_قدر]) لمبائی_قدر++;
    if (result(jfs_path_start((int32_t)لمبائی_قدر)) < 0) return -1;
    for (size_t ذیلی_نوشتہ_قدر = 0; ذیلی_نوشتہ_قدر < لمبائی_قدر; ذیلی_نوشتہ_قدر++)
        if (result(jfs_path_byte(ذیلی_نوشتہ_قدر, (unsigned char)راہ[ذیلی_نوشتہ_قدر])) < 0) return -1;
    return 0;
}
int بنڑاؤ_فائل(const char *راہ, int بنڑاؤ_سیٹنگاں, ...) {
    // 현재 파일에는 اجازتاں 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(راہ) < 0) return -1;
    return result(jfs_open(بنڑاؤ_سیٹنگاں));
}
입출력결과형 파일자료읽기(int fd, void *کوائف, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!کوائف && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = کوائف;
    size_t done = 0;
    while (done < count) {
        int قدر = jfs_read(fd);
        if (قدر < 0) return done ? (입출력결과형)done : result(قدر);
        if (قدر == 256) break;
        p[done++] = قدر;
    }
    return done;
}
입출력결과형 لکھو_فائل_کوائف(int fd, const void *کوائف, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!کوائف && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = کوائف;
    size_t done = 0;
    while (done < count) {
        int قدر = jfs_write(fd, p[done]);
        if (قدر < 0) return done ? (입출력결과형)done : result(قدر);
        done++;
    }
    return done;
}
int بند_کرو_فائل(int fd) { return result(jfs_close(fd)); }
فائل_آف_سیٹ_ٹائپ_کرو تلاش_کرو_فائل(int fd, فائل_آف_سیٹ_ٹائپ_کرو آف_سیٹ_قدر, int origin) {
    if (آف_سیٹ_قدر < -16384 || آف_سیٹ_قدر > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)آف_سیٹ_قدر, origin));
}
int ہٹاؤ_فائل_داخلہ_ناں(const char *راہ) { return path_set(راہ) < 0 ? -1 : result(jfs_unlink()); }
int سیٹ_فائل_لمبائی(int fd, فائل_آف_سیٹ_ٹائپ_کرو سائز) {
    if (سائز < 0 || سائز > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)سائز));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int فائل_سائز(int fd) { return result(jfs_size(fd)); }

/* فائل 함수도 독립된 한국어 فعل_قدر 심볼로 제공한다. */
int pk_open(const char *راہ,int طریقہ_موڈ,...) { return بنڑاؤ_فائل(راہ,طریقہ_موڈ); }
입출력결과형 pk_read(int فائل,void *کوائف,size_t 개수) { return 파일자료읽기(فائل,کوائف,개수); }
입출력결과형 pk_write(int فائل,const void *کوائف,size_t 개수) { return لکھو_فائل_کوائف(فائل,کوائف,개수); }
int pk_close(int فائل) { return بند_کرو_فائل(فائل); }
فائل_آف_سیٹ_ٹائپ_کرو pk_lseek(int فائل,فائل_آف_سیٹ_ٹائپ_کرو 거리,int 기준) { return تلاش_کرو_فائل(فائل,거리,기준); }
int pk_unlink(const char *راہ) { return ہٹاؤ_فائل_داخلہ_ناں(راہ); }
int pk_ftruncate(int فائل,فائل_آف_سیٹ_ٹائپ_کرو سائز) { return سیٹ_فائل_لمبائی(فائل,سائز); }
int pk_fsync(int فائل) { return 파일저장확정(فائل); }
int pk_size(int فائل) { return فائل_سائز(فائل); }
