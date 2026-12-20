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

static int result(int மதிப்பு) {
    if (மதிப்பு < 0) { 오류번호 = -மதிப்பு; return -1; }
    return மதிப்பு;
}
static int கருவகத்திற்குப்பாதையைஅனுப்பு(const char *பாதை_2) {
    if (!பாதை_2) return result(-14);
    size_t நீளம்_மதிப்பு = 0;
    while (நீளம்_மதிப்பு < 64 && பாதை_2[நீளம்_மதிப்பு]) நீளம்_மதிப்பு++;
    if (result(jfs_path_start((int32_t)நீளம்_மதிப்பு)) < 0) return -1;
    for (size_t கீழ்_ஒட்டு_மதிப்பு = 0; கீழ்_ஒட்டு_மதிப்பு < நீளம்_மதிப்பு; கீழ்_ஒட்டு_மதிப்பு++)
        if (result(jfs_path_byte(கீழ்_ஒட்டு_மதிப்பு, (unsigned char)பாதை_2[கீழ்_ஒட்டு_மதிப்பு])) < 0) return -1;
    return 0;
}
int திற_கோப்பு(const char *பாதை_2, int திற_அமைப்புகள், ...) {
    // 현재 파일에는 அனுமதிகள் 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (கருவகத்திற்குப்பாதையைஅனுப்பு(பாதை_2) < 0) return -1;
    return result(jfs_open(திற_அமைப்புகள்));
}
입출력결과형 파일자료읽기(int fd, void *தரவு, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!தரவு && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *தரவு_நிலை = தரவு;
    size_t done = 0;
    while (done < count) {
        int மதிப்பு = jfs_read(fd);
        if (மதிப்பு < 0) return done ? (입출력결과형)done : result(மதிப்பு);
        if (மதிப்பு == 256) break;
        தரவு_நிலை[done++] = மதிப்பு;
    }
    return done;
}
입출력결과형 எழுது_கோப்பு_தரவு(int fd, const void *தரவு, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!தரவு && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *தரவு_நிலை = தரவு;
    size_t done = 0;
    while (done < count) {
        int மதிப்பு = jfs_write(fd, தரவு_நிலை[done]);
        if (மதிப்பு < 0) return done ? (입출력결과형)done : result(மதிப்பு);
        done++;
    }
    return done;
}
int மூடு_கோப்பு(int fd) { return result(jfs_close(fd)); }
கோப்பு_ஆஃப்செட்_வகை தேடு_கோப்பு(int fd, கோப்பு_ஆஃப்செட்_வகை ஆஃப்செட்_மதிப்பு, int origin) {
    if (ஆஃப்செட்_மதிப்பு < -16384 || ஆஃப்செட்_மதிப்பு > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)ஆஃப்செட்_மதிப்பு, origin));
}
int அகற்று_கோப்பு_உள்ளீடு_பெயர்(const char *பாதை_2) { return கருவகத்திற்குப்பாதையைஅனுப்பு(பாதை_2) < 0 ? -1 : result(jfs_unlink()); }
int அமை_கோப்பு_நீளம்(int fd, கோப்பு_ஆஃப்செட்_வகை அளவு) {
    if (அளவு < 0 || அளவு > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)அளவு));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 பொய் 응답하지 않는다.
}
int கோப்பு_அளவு(int fd) { return result(jfs_size(fd)); }

/* கோப்பின்_பெயர் 함수도 독립된 தமிழ் செயல்பாடு_மதிப்பு 심볼로 제공한다. */
int pk_open(const char *பாதை_2,int முறை_பயன்முறை,...) { return திற_கோப்பு(பாதை_2,முறை_பயன்முறை); }
입출력결과형 pk_read(int கோப்பின்_பெயர்,void *தரவு,size_t 개수) { return 파일자료읽기(கோப்பின்_பெயர்,தரவு,개수); }
입출력결과형 pk_write(int கோப்பின்_பெயர்,const void *தரவு,size_t 개수) { return எழுது_கோப்பு_தரவு(கோப்பின்_பெயர்,தரவு,개수); }
int pk_close(int கோப்பின்_பெயர்) { return மூடு_கோப்பு(கோப்பின்_பெயர்); }
கோப்பு_ஆஃப்செட்_வகை pk_lseek(int கோப்பின்_பெயர்,கோப்பு_ஆஃப்செட்_வகை தொலைவு,int திட்டப்பணி_மூலம்) { return தேடு_கோப்பு(கோப்பின்_பெயர்,தொலைவு,திட்டப்பணி_மூலம்); }
int pk_unlink(const char *பாதை_2) { return அகற்று_கோப்பு_உள்ளீடு_பெயர்(பாதை_2); }
int pk_ftruncate(int கோப்பின்_பெயர்,கோப்பு_ஆஃப்செட்_வகை அளவு) { return அமை_கோப்பு_நீளம்(கோப்பின்_பெயர்,அளவு); }
int pk_fsync(int கோப்பின்_பெயர்) { return 파일저장확정(கோப்பின்_பெயர்); }
int pk_size(int கோப்பின்_பெயர்) { return கோப்பு_அளவு(கோப்பின்_பெயர்); }
