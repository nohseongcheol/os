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

static int result(int ค่า) {
    if (ค่า < 0) { หมายเลขข้อผิดพลาด = -ค่า; return -1; }
    return ค่า;
}
static int ส่งเส้นทางไปยังเคอร์เนล(const char *เส้นทาง) {
    if (!เส้นทาง) return result(-14);
    size_t length = 0;
    while (length < 64 && เส้นทาง[length]) length++;
    if (result(jfs_path_start((int32_t)length)) < 0) return -1;
    for (size_t ตัวห้อย_ค่า = 0; ตัวห้อย_ค่า < length; ตัวห้อย_ค่า++)
        if (result(jfs_path_byte(ตัวห้อย_ค่า, (unsigned char)เส้นทาง[ตัวห้อย_ค่า])) < 0) return -1;
    return 0;
}
int เปิด_แฟ้ม(const char *เส้นทาง, int เปิด_การตั้งค่า, ...) {
    // ปัจจุบัน_รายการ 파일에는 สิทธิ์_40947486 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (ส่งเส้นทางไปยังเคอร์เนล(เส้นทาง) < 0) return -1;
    return result(jfs_open(เปิด_การตั้งค่า));
}
입출력결과형 파일자료읽기(int fd, void *ข้อมูล, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ข้อมูล && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *ข้อมูล_ตําแหน่ง = ข้อมูล;
    size_t done = 0;
    while (done < count) {
        int ค่า = jfs_read(fd);
        if (ค่า < 0) return done ? (입출력결과형)done : result(ค่า);
        if (ค่า == 256) break;
        ข้อมูล_ตําแหน่ง[done++] = ค่า;
    }
    return done;
}
입출력결과형 파일자료쓰기(int fd, const void *ข้อมูล, size_t count) {
    if (count > INTPTR_MAX) return result(-22);
    if (!ข้อมูล && count) return result(-14);
    if (!count) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *ข้อมูล_ตําแหน่ง = ข้อมูล;
    size_t done = 0;
    while (done < count) {
        int ค่า = jfs_write(fd, ข้อมูล_ตําแหน่ง[done]);
        if (ค่า < 0) return done ? (입출력결과형)done : result(ค่า);
        done++;
    }
    return done;
}
int ปิด_แฟ้ม(int fd) { return result(jfs_close(fd)); }
แฟ้ม_ออฟเซต_ชนิด กรอ_แฟ้ม(int fd, แฟ้ม_ออฟเซต_ชนิด ออฟเซต_ค่า, int origin) {
    if (ออฟเซต_ค่า < -16384 || ออฟเซต_ค่า > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)ออฟเซต_ค่า, origin));
}
int นําออก_แฟ้ม_รายการ_ชื่อ(const char *เส้นทาง) { return ส่งเส้นทางไปยังเคอร์เนล(เส้นทาง) < 0 ? -1 : result(jfs_unlink()); }
int 파일길이정하기(int fd, แฟ้ม_ออฟเซต_ชนิด ขนาด) {
    if (ขนาด < 0 || ขนาด > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)ขนาด));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 เท็จ 응답하지 않는다.
}
int ขนาดแฟ้ม(int fd) { return result(jfs_size(fd)); }

/* แฟ้ม 함수도 독립된 ไทย ฟังก์ชัน_ค่า 심볼로 제공한다. */
int pk_open(const char *เส้นทาง,int เมธอด_โหมด,...) { return เปิด_แฟ้ม(เส้นทาง,เมธอด_โหมด); }
입출력결과형 pk_read(int แฟ้ม,void *ข้อมูล,size_t 개수) { return 파일자료읽기(แฟ้ม,ข้อมูล,개수); }
입출력결과형 pk_write(int แฟ้ม,const void *ข้อมูล,size_t 개수) { return 파일자료쓰기(แฟ้ม,ข้อมูล,개수); }
int pk_close(int แฟ้ม) { return ปิด_แฟ้ม(แฟ้ม); }
แฟ้ม_ออฟเซต_ชนิด pk_lseek(int แฟ้ม,แฟ้ม_ออฟเซต_ชนิด ระยะห่าง,int แสดง_ราก) { return กรอ_แฟ้ม(แฟ้ม,ระยะห่าง,แสดง_ราก); }
int pk_unlink(const char *เส้นทาง) { return นําออก_แฟ้ม_รายการ_ชื่อ(เส้นทาง); }
int pk_ftruncate(int แฟ้ม,แฟ้ม_ออฟเซต_ชนิด ขนาด) { return 파일길이정하기(แฟ้ม,ขนาด); }
int pk_fsync(int แฟ้ม) { return 파일저장확정(แฟ้ม); }
int pk_size(int แฟ้ม) { return ขนาดแฟ้ม(แฟ้ม); }
