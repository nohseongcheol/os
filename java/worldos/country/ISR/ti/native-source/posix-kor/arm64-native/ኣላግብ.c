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

static int result(int ዋጋ) {
    if (ዋጋ < 0) { 오류번호 = -ዋጋ; return -1; }
    return ዋጋ;
}
static int path_set(const char *መገዲ) {
    if (!መገዲ) return result(-14);
    size_t ንውሓት_ዋጋ = 0;
    while (ንውሓት_ዋጋ < 64 && መገዲ[ንውሓት_ዋጋ]) ንውሓት_ዋጋ++;
    if (result(jfs_path_start((int32_t)ንውሓት_ዋጋ)) < 0) return -1;
    for (size_t ትሑት_ጽሑፍ_ዋጋ = 0; ትሑት_ጽሑፍ_ዋጋ < ንውሓት_ዋጋ; ትሑት_ጽሑፍ_ዋጋ++)
        if (result(jfs_path_byte(ትሑት_ጽሑፍ_ዋጋ, (unsigned char)መገዲ[ትሑት_ጽሑፍ_ዋጋ])) < 0) return -1;
    return 0;
}
int ክፈት_ፋይል(const char *መገዲ, int ክፈት_ኣቀማምጣታት, ...) {
    // 현재 파일에는 ፍቓዳት 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(መገዲ) < 0) return -1;
    return result(jfs_open(ክፈት_ኣቀማምጣታት));
}
입출력결과형 파일자료읽기(int fd, void *ሓበሬታ, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ሓበሬታ && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *p = ሓበሬታ;
    size_t done = 0;
    while (done < count) {
        int ዋጋ = jfs_read(fd);
        if (ዋጋ < 0) return done ? (입출력결과형)done : result(ዋጋ);
        if (ዋጋ == 256) break;
        p[done++] = ዋጋ;
    }
    return done;
}
입출력결과형 ጸሓፍ_ፋይል_ሓበሬታ(int fd, const void *ሓበሬታ, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ሓበሬታ && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *p = ሓበሬታ;
    size_t done = 0;
    while (done < count) {
        int ዋጋ = jfs_write(fd, p[done]);
        if (ዋጋ < 0) return done ? (입출력결과형)done : result(ዋጋ);
        done++;
    }
    return done;
}
int ዕጸው_ፋይል(int fd) { return result(jfs_close(fd)); }
ፋይል_ሽፋን_ዓይነት መድለዪ_ፋይል(int fd, ፋይል_ሽፋን_ዓይነት ሽፋን_ዋጋ, int origin) {
    if (ሽፋን_ዋጋ < -16384 || ሽፋን_ዋጋ > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)ሽፋን_ዋጋ, origin));
}
int ኣልግስ_ፋይል_ምእታው_ሽም(const char *መገዲ) { return path_set(መገዲ) < 0 ? -1 : result(jfs_unlink()); }
int እኩብ_ፋይል_ንውሓት(int fd, ፋይል_ሽፋን_ዓይነት መጠን) {
    if (መጠን < 0 || መጠን > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)መጠን));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 거짓 응답하지 않는다.
}
int ፋይል_መጠን(int fd) { return result(jfs_size(fd)); }

/* ፋይል 함수도 독립된 ትግርኛ ተግባር_ዋጋ 심볼로 제공한다. */
int pk_open(const char *መገዲ,int ሜላ_ኹነት,...) { return ክፈት_ፋይል(መገዲ,ሜላ_ኹነት); }
입출력결과형 pk_read(int ፋይል,void *ሓበሬታ,size_t 개수) { return 파일자료읽기(ፋይል,ሓበሬታ,개수); }
입출력결과형 pk_write(int ፋይል,const void *ሓበሬታ,size_t 개수) { return ጸሓፍ_ፋይል_ሓበሬታ(ፋይል,ሓበሬታ,개수); }
int pk_close(int ፋይል) { return ዕጸው_ፋይል(ፋይል); }
ፋይል_ሽፋን_ዓይነት pk_lseek(int ፋይል,ፋይል_ሽፋን_ዓይነት 거리,int 기준) { return መድለዪ_ፋይል(ፋይል,거리,기준); }
int pk_unlink(const char *መገዲ) { return ኣልግስ_ፋይል_ምእታው_ሽም(መገዲ); }
int pk_ftruncate(int ፋይል,ፋይል_ሽፋን_ዓይነት መጠን) { return እኩብ_ፋይል_ንውሓት(ፋይል,መጠን); }
int pk_fsync(int ፋይል) { return 파일저장확정(ፋይል); }
int pk_size(int ፋይል) { return ፋይል_መጠን(ፋይል); }
