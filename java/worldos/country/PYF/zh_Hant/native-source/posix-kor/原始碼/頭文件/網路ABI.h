#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 創建端點(int 地址方案, int 網路種類, int 契約編號);
int 綁定地址(int 檔案描述符, const struct sockaddr *地址, socklen_t 地址長度);
ssize_t 發送數據報資料(int 檔案描述符, const void *資料, size_t 位元組個數, int 設置,
               const struct sockaddr *地址, socklen_t 地址長度);
ssize_t 接收數據報資料(int 檔案描述符, void *資料, size_t 位元組個數, int 設置,
                 struct sockaddr *地址, socklen_t *地址長度);
int 讀取通訊端地址(int 檔案描述符, struct sockaddr *地址, socklen_t *地址長度);
int 更改網路設置(int 檔案描述符, int 層值, int 設置名稱, const void *值, socklen_t 值長度);
int 解析網路地址(int 地址方案, const char *字符串, void *地址);
const char *格式網路地址(int 地址方案, const void *地址, char *字符串, socklen_t 容量值);
uint16_t 網路短整數(uint16_t 值);
uint32_t 網路整數(uint32_t 值);
uint16_t 設備排序短整數(uint16_t 值);
uint32_t 設備排序整數(uint32_t 值);
#ifdef __cplusplus
}
#endif
#endif
