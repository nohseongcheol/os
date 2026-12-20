#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 创建端点(int 地址方案, int 网络种类, int 契约编号);
int 绑定地址(int 文件描述符, const struct sockaddr *地址, socklen_t 地址长度);
ssize_t 发送数据报数据(int 文件描述符, const void *数据, size_t 字节个数, int 设置,
               const struct sockaddr *地址, socklen_t 地址长度);
ssize_t 接收数据报数据(int 文件描述符, void *数据, size_t 字节个数, int 设置,
                 struct sockaddr *地址, socklen_t *地址长度);
int 读取套接字地址(int 文件描述符, struct sockaddr *地址, socklen_t *地址长度);
int 更改网络设置(int 文件描述符, int 层值, int 设置名称, const void *值, socklen_t 值长度);
int 解析网络地址(int 地址方案, const char *字符串, void *地址);
const char *格式网络地址(int 地址方案, const void *地址, char *字符串, socklen_t 容量值);
uint16_t 网络短整数(uint16_t 值);
uint32_t 网络整数(uint32_t 值);
uint16_t 设备排序短整数(uint16_t 值);
uint32_t 设备排序整数(uint32_t 值);
#ifdef __cplusplus
}
#endif
#endif
