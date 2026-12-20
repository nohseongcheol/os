#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int 通信端点作成(int 番地方式体系, int 通信網種別, int 契約番号);
int 番地結合(int ファイル記述子, const struct sockaddr *番地, socklen_t 番地長さ);
ssize_t データグラムデータ送信(int ファイル記述子, const void *データ, size_t バイト個数, int 設定値,
               const struct sockaddr *番地, socklen_t 番地長さ);
ssize_t データグラムデータ受取(int ファイル記述子, void *データ, size_t バイト個数, int 設定値,
                 struct sockaddr *番地, socklen_t *番地長さ);
int ソケット番地読取(int ファイル記述子, struct sockaddr *番地, socklen_t *番地長さ);
int 通信網設定値変更(int ファイル記述子, int 階層値, int 設定値名前, const void *値, socklen_t 値長さ);
int 通信網番地解析(int 番地方式体系, const char *文字列, void *番地);
const char *書式通信網番地(int 番地方式体系, const void *番地, char *文字列, socklen_t 容積値);
uint16_t 通信網短整数(uint16_t 値);
uint32_t 通信網整数値(uint32_t 値);
uint16_t 装置順序短整数(uint16_t 値);
uint32_t 装置順序整数値(uint32_t 値);
#ifdef __cplusplus
}
#endif
#endif
