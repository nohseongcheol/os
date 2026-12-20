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

static int result(int እሴት) {
    if (እሴት < 0) { 오류번호 = -እሴት; return -1; }
    return እሴት;
}
static int path_set(const char *መተላለፊያ) {
    if (!መተላለፊያ) return result(-14);
    size_t ርዝመት_እሴት = 0;
    while (ርዝመት_እሴት < 64 && መተላለፊያ[ርዝመት_እሴት]) ርዝመት_እሴት++;
    if (result(jfs_path_start((int32_t)ርዝመት_እሴት)) < 0) return -1;
    for (size_t ግርጌአደር_እሴት = 0; ግርጌአደር_እሴት < ርዝመት_እሴት; ግርጌአደር_እሴት++)
        if (result(jfs_path_byte(ግርጌአደር_እሴት, (unsigned char)መተላለፊያ[ግርጌአደር_እሴት])) < 0) return -1;
    return 0;
}
int ክፈት_ፋይል(const char *መተላለፊያ, int ክፈት_ቅንብሮች, ...) {
    // 현재 파일에는 ፈቃዶች 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (path_set(መተላለፊያ) < 0) return -1;
    return result(jfs_open(ክፈት_ቅንብሮች));
}
입출력결과형 파일자료읽기(int fd, void *ውሂብ, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ውሂብ && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *ውሂብ_በቦታ_አስቀመጠ = ውሂብ;
    size_t done = 0;
    while (done < count) {
        int እሴት = jfs_read(fd);
        if (እሴት < 0) return done ? (입출력결과형)done : result(እሴት);
        if (እሴት == 256) break;
        ውሂብ_በቦታ_አስቀመጠ[done++] = እሴት;
    }
    return done;
}
입출력결과형 ጻፍ_ፋይል_ውሂብ(int fd, const void *ውሂብ, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ውሂብ && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *ውሂብ_በቦታ_አስቀመጠ = ውሂብ;
    size_t done = 0;
    while (done < count) {
        int እሴት = jfs_write(fd, ውሂብ_በቦታ_አስቀመጠ[done]);
        if (እሴት < 0) return done ? (입출력결과형)done : result(እሴት);
        done++;
    }
    return done;
}
int ዝጋ_ፋይል(int fd) { return result(jfs_close(fd)); }
ፋይል_ዝንፍ_ተይብ ፈልግ_ፋይል(int fd, ፋይል_ዝንፍ_ተይብ ዝንፍ_እሴት, int origin) {
    if (ዝንፍ_እሴት < -16384 || ዝንፍ_እሴት > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)ዝንፍ_እሴት, origin));
}
int አስወግድ_ፋይል_ምዝግብ_ስም(const char *መተላለፊያ) { return path_set(መተላለፊያ) < 0 ? -1 : result(jfs_unlink()); }
int ስብስብ_ፋይል_ርዝመት(int fd, ፋይል_ዝንፍ_ተይብ መጠን) {
    if (መጠን < 0 || መጠን > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)መጠን));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 ሀሰት 응답하지 않는다.
}
int ፋይል_መጠን_ቀይር(int fd) { return result(jfs_size(fd)); }

/* ፋይል 함수도 독립된 አማርኛ ተግባር_እሴት 심볼로 제공한다. */
int pk_open(const char *መተላለፊያ,int ስልት_ሁነታ,...) { return ክፈት_ፋይል(መተላለፊያ,ስልት_ሁነታ); }
입출력결과형 pk_read(int ፋይል,void *ውሂብ,size_t 개수) { return 파일자료읽기(ፋይል,ውሂብ,개수); }
입출력결과형 pk_write(int ፋይል,const void *ውሂብ,size_t 개수) { return ጻፍ_ፋይል_ውሂብ(ፋይል,ውሂብ,개수); }
int pk_close(int ፋይል) { return ዝጋ_ፋይል(ፋይል); }
ፋይል_ዝንፍ_ተይብ pk_lseek(int ፋይል,ፋይል_ዝንፍ_ተይብ እርቀት,int አሳይ_ስር) { return ፈልግ_ፋይል(ፋይል,እርቀት,አሳይ_ስር); }
int pk_unlink(const char *መተላለፊያ) { return አስወግድ_ፋይል_ምዝግብ_ስም(መተላለፊያ); }
int pk_ftruncate(int ፋይል,ፋይል_ዝንፍ_ተይብ መጠን) { return ስብስብ_ፋይል_ርዝመት(ፋይል,መጠን); }
int pk_fsync(int ፋይል) { return 파일저장확정(ፋይል); }
int pk_size(int ፋይል) { return ፋይል_መጠን_ቀይር(ፋይል); }
