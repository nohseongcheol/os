#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int ファイル開放(const char *ファイル入口名前, int 設定値開放, ...);
int ファイル作成(const char *ファイル入口名前, mode_t 許可許可権);
ssize_t ファイルデータ読取(int ファイル記述子, void *データ, size_t バイト個数);
ssize_t ファイルデータ書込(int ファイル記述子, const void *データ, size_t バイト個数);
int ファイル閉鎖(int ファイル記述子);
off_t ファイル位置移動(int ファイル記述子, off_t 変位量値, int 計画根);
int 複製ファイル記述子(int ファイル記述子);
int 複製ファイル記述子位置(int ファイル記述子, int 新規記述子);
int ファイル入口名前除去(const char *ファイル入口名前);
int ファイル長さ設定(int ファイル記述子, off_t バイト個数);
int 確定ファイル記憶装置(int ファイル記述子);
int ファイル状態読取(int ファイル記述子, struct stat *状況値);
int 制御ファイル記述子(int ファイル記述子, int 命令, ...);
#ifdef __cplusplus
}
#endif
#define 専用値読取 O_RDONLY
#define 専用値書込 O_WRONLY
#define 読取書込 O_RDWR
#define 作成条件未存在 O_CREAT
#define 新規ファイル作成 (O_CREAT | O_EXCL)
#define 切詰め内容 O_TRUNC
#define 位置終端位置追記 O_APPEND
#define 実施否定待合 O_NONBLOCK
#define 起点先頭 SEEK_SET
#define 現在根 SEEK_CUR
#define 終端位置原点 SEEK_END
#define ファイル状態 stat
typedef size_t バイト個数型;
typedef ssize_t 入出力結果型;
typedef off_t ファイル変位量型;
#endif
