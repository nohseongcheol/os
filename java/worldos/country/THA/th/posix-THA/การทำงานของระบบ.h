#pragma once
#include <unistd.h>
#include <fcntl.h>
#include <sys/stat.h>
#include <sys/socket.h>
#include <pthread.h>
#include <stdarg.h>

static inline int เปิด(const char *เส้นทาง, int โหมด, ...) {
    if ((โหมด & O_CREAT)
#ifdef O_TMPFILE
        || (โหมด & O_TMPFILE) == O_TMPFILE
#endif
    ) {
        va_list อาร์กิวเมนต์;
        va_start(อาร์กิวเมนต์, โหมด);
        mode_t ตั้งค่า = va_arg(อาร์กิวเมนต์, mode_t);
        va_end(อาร์กิวเมนต์);
        return (open)(เส้นทาง, โหมด, ตั้งค่า);
    }
    return (open)(เส้นทาง, โหมด);
}

static inline ssize_t อ่าน(int แฟ้ม, void *ข้อมูล, size_t ขนาด) {
    return (read)(แฟ้ม, ข้อมูล, ขนาด);
}

static inline ssize_t เขียน(int แฟ้ม, const void *ข้อมูล, size_t ขนาด) {
    return (write)(แฟ้ม, ข้อมูล, ขนาด);
}

static inline int ปิด(int แฟ้ม) {
    return (close)(แฟ้ม);
}

static inline off_t กำหนดตำแหน่งในไฟล์(int แฟ้ม, off_t ตำแหน่ง, int โหมด) {
    return (lseek)(แฟ้ม, ตำแหน่ง, โหมด);
}

static inline int ซิงค์ไฟล์(int แฟ้ม) {
    return (fsync)(แฟ้ม);
}

static inline int ลบ(const char *เส้นทาง) {
    return (unlink)(เส้นทาง);
}

static inline int เชื่อมต่อ(int แฟ้ม, const struct sockaddr *address, socklen_t ขนาด) {
    return (connect)(แฟ้ม, address, ขนาด);
}
