#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int 打开文件(const char *文件条目名称, int 打开设置, ...);
int 创建文件(const char *文件条目名称, mode_t 授权权限);
ssize_t 读取文件数据(int 文件描述符, void *数据, size_t 字节个数);
ssize_t 写入文件数据(int 文件描述符, const void *数据, size_t 字节个数);
int 关闭文件(int 文件描述符);
off_t 寻道文件(int 文件描述符, off_t 偏移值, int 项目根);
int 复制副本文件描述符(int 文件描述符);
int 复制副本文件描述符位置(int 文件描述符, int 新建描述符);
int 移除文件条目名称(const char *文件条目名称);
int 设定文件长度(int 文件描述符, off_t 字节个数);
int 提交文件存储装置(int 文件描述符);
int 读取文件运行状态(int 文件描述符, struct stat *状态值);
int 控制文件描述符(int 文件描述符, int 命令, ...);
#ifdef __cplusplus
}
#endif
#define 读取仅用值 O_RDONLY
#define 写入仅用值 O_WRONLY
#define 读取写入 O_RDWR
#define 创建条件缺失 O_CREAT
#define 创建新建文件 (O_CREAT | O_EXCL)
#define 截断内容 O_TRUNC
#define 追加位置结束 O_APPEND
#define 执行行为非判断等待状态 O_NONBLOCK
#define 起点开头 SEEK_SET
#define 当前根 SEEK_CUR
#define 结束原点 SEEK_END
#define 文件运行状态 stat
typedef size_t 字节个数类型;
typedef ssize_t 输入输出结果类型;
typedef off_t 文件偏移类型;
#endif
