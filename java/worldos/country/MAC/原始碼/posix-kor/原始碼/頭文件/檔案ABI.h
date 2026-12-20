#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int 打開檔案(const char *檔案條目名稱, int 打開設置, ...);
int 創建檔案(const char *檔案條目名稱, mode_t 授權權限);
ssize_t 讀取檔案資料(int 檔案描述符, void *資料, size_t 位元組個數);
ssize_t 寫入檔案資料(int 檔案描述符, const void *資料, size_t 位元組個數);
int 關閉檔案(int 檔案描述符);
off_t 尋道檔案(int 檔案描述符, off_t 偏移值, int 項目根);
int 複製副本檔案描述符(int 檔案描述符);
int 複製副本檔案描述符位置(int 檔案描述符, int 新建描述符);
int 移除檔案條目名稱(const char *檔案條目名稱);
int 設定檔案長度(int 檔案描述符, off_t 位元組個數);
int 提交檔案存儲裝置(int 檔案描述符);
int 讀取檔案運行狀態(int 檔案描述符, struct stat *狀態值);
int 控制檔案描述符(int 檔案描述符, int 命令, ...);
#ifdef __cplusplus
}
#endif
#define 讀取僅用值 O_RDONLY
#define 寫入僅用值 O_WRONLY
#define 讀取寫入 O_RDWR
#define 創建條件缺失 O_CREAT
#define 創建新建檔案 (O_CREAT | O_EXCL)
#define 截斷內容 O_TRUNC
#define 追加位置結束 O_APPEND
#define 執行行爲非判斷等待狀態 O_NONBLOCK
#define 起點開頭 SEEK_SET
#define 當前根 SEEK_CUR
#define 結束原點 SEEK_END
#define 檔案運行狀態 stat
typedef size_t 位元組個數類型;
typedef ssize_t 輸入輸出結果類型;
typedef off_t 檔案偏移類型;
#endif
