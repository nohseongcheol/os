#include "文件ABI.h"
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

static int 调用状态结果(int 值) {
    if (值 < 0) { 错误编号 = -值; return -1; }
    return 值;
}
static int 向内核传递路径(const char *路径) {
    if (!路径) return 调用状态结果(-14);
    size_t 长度 = 0;
    while (长度 < 64 && 路径[长度]) 长度++;
    if (调用状态结果(jfs_path_start((int32_t)长度)) < 0) return -1;
    for (size_t 下标值 = 0; 下标值 < 长度; 下标值++)
        if (调用状态结果(jfs_path_byte(下标值, (unsigned char)路径[下标值])) < 0) return -1;
    return 0;
}
int 打开文件(const char *路径, int 打开设置, ...) {
    // 当前项目 파일에는 存取权限列 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (向内核传递路径(路径) < 0) return -1;
    return 调用状态结果(jfs_open(打开设置));
}
输入输出结果类型 读取文件数据(int 文件描述符, void *数据, size_t 字节个数) {
    if (字节个数 > INTPTR_MAX) return 调用状态结果(-22);
    if (!数据 && 字节个数) return 调用状态结果(-14);
    if (!字节个数) return 调用状态结果(jfs_seek(文件描述符, 0, 1)) < 0 ? -1 : 0;
    unsigned char *数据位置 = 数据;
    size_t 已完成个数 = 0;
    while (已完成个数 < 字节个数) {
        int 值 = jfs_read(文件描述符);
        if (值 < 0) return 已完成个数 ? (输入输出结果类型)已完成个数 : 调用状态结果(值);
        if (值 == 256) break;
        数据位置[已完成个数++] = 值;
    }
    return 已完成个数;
}
输入输出结果类型 写入文件数据(int 文件描述符, const void *数据, size_t 字节个数) {
    if (字节个数 > INTPTR_MAX) return 调用状态结果(-22);
    if (!数据 && 字节个数) return 调用状态结果(-14);
    if (!字节个数) return 调用状态结果(jfs_seek(文件描述符, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *数据位置 = 数据;
    size_t 已完成个数 = 0;
    while (已完成个数 < 字节个数) {
        int 值 = jfs_write(文件描述符, 数据位置[已完成个数]);
        if (值 < 0) return 已完成个数 ? (输入输出结果类型)已完成个数 : 调用状态结果(值);
        已完成个数++;
    }
    return 已完成个数;
}
int 关闭文件(int 文件描述符) { return 调用状态结果(jfs_close(文件描述符)); }
文件偏移类型 寻道文件(int 文件描述符, 文件偏移类型 偏移值, int 寻道原点) {
    if (偏移值 < -16384 || 偏移值 > 16384) return 调用状态结果(-22);
    return 调用状态结果(jfs_seek(文件描述符, (int32_t)偏移值, 寻道原点));
}
int 移除文件条目名称(const char *路径) { return 向内核传递路径(路径) < 0 ? -1 : 调用状态结果(jfs_unlink()); }
int 设定文件长度(int 文件描述符, 文件偏移类型 大小) {
    if (大小 < 0 || 大小 > 16384) return 调用状态结果(-22);
    return 调用状态结果(jfs_truncate(文件描述符, (int32_t)大小));
}
int 提交文件存储装置(int 文件描述符) {
    if (调用状态结果(jfs_size(文件描述符)) < 0) return -1;
    return 调用状态结果(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 假值 응답하지 않는다.
}
int 文件大小(int 文件描述符) { return 调用状态结果(jfs_size(文件描述符)); }

/* 文件 함수도 독립된 中文 函数 심볼로 제공한다. */
int pk_open(const char *路径,int 方法模式,...) { return 打开文件(路径,方法模式); }
输入输出结果类型 pk_read(int 文件,void *数据,size_t 项目个数) { return 读取文件数据(文件,数据,项目个数); }
输入输出结果类型 pk_write(int 文件,const void *数据,size_t 项目个数) { return 写入文件数据(文件,数据,项目个数); }
int pk_close(int 文件) { return 关闭文件(文件); }
文件偏移类型 pk_lseek(int 文件,文件偏移类型 距离值,int 项目根) { return 寻道文件(文件,距离值,项目根); }
int pk_unlink(const char *路径) { return 移除文件条目名称(路径); }
int pk_ftruncate(int 文件,文件偏移类型 大小) { return 设定文件长度(文件,大小); }
int pk_fsync(int 文件) { return 提交文件存储装置(文件); }
int pk_size(int 文件) { return 文件大小(文件); }
