#include "檔案ABI.h"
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

static int 調用狀態結果(int 值) {
    if (值 < 0) { 錯誤編號 = -值; return -1; }
    return 值;
}
static int 將路徑傳給核心(const char *路徑) {
    if (!路徑) return 調用狀態結果(-14);
    size_t 長度 = 0;
    while (長度 < 64 && 路徑[長度]) 長度++;
    if (調用狀態結果(jfs_path_start((int32_t)長度)) < 0) return -1;
    for (size_t 下標值 = 0; 下標值 < 長度; 下標值++)
        if (調用狀態結果(jfs_path_byte(下標值, (unsigned char)路徑[下標值])) < 0) return -1;
    return 0;
}
int 打開檔案(const char *路徑, int 打開設置, ...) {
    // 當前項目 파일에는 存取權限列 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (將路徑傳給核心(路徑) < 0) return -1;
    return 調用狀態結果(jfs_open(打開設置));
}
輸入輸出結果類型 讀取檔案資料(int 檔案描述符, void *資料, size_t 位元組個數) {
    if (位元組個數 > INTPTR_MAX) return 調用狀態結果(-22);
    if (!資料 && 位元組個數) return 調用狀態結果(-14);
    if (!位元組個數) return 調用狀態結果(jfs_seek(檔案描述符, 0, 1)) < 0 ? -1 : 0;
    unsigned char *資料位置 = 資料;
    size_t 已完成個數 = 0;
    while (已完成個數 < 位元組個數) {
        int 值 = jfs_read(檔案描述符);
        if (值 < 0) return 已完成個數 ? (輸入輸出結果類型)已完成個數 : 調用狀態結果(值);
        if (值 == 256) break;
        資料位置[已完成個數++] = 值;
    }
    return 已完成個數;
}
輸入輸出結果類型 寫入檔案資料(int 檔案描述符, const void *資料, size_t 位元組個數) {
    if (位元組個數 > INTPTR_MAX) return 調用狀態結果(-22);
    if (!資料 && 位元組個數) return 調用狀態結果(-14);
    if (!位元組個數) return 調用狀態結果(jfs_seek(檔案描述符, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *資料位置 = 資料;
    size_t 已完成個數 = 0;
    while (已完成個數 < 位元組個數) {
        int 值 = jfs_write(檔案描述符, 資料位置[已完成個數]);
        if (值 < 0) return 已完成個數 ? (輸入輸出結果類型)已完成個數 : 調用狀態結果(值);
        已完成個數++;
    }
    return 已完成個數;
}
int 關閉檔案(int 檔案描述符) { return 調用狀態結果(jfs_close(檔案描述符)); }
檔案偏移類型 尋道檔案(int 檔案描述符, 檔案偏移類型 偏移值, int 尋道原點) {
    if (偏移值 < -16384 || 偏移值 > 16384) return 調用狀態結果(-22);
    return 調用狀態結果(jfs_seek(檔案描述符, (int32_t)偏移值, 尋道原點));
}
int 移除檔案條目名稱(const char *路徑) { return 將路徑傳給核心(路徑) < 0 ? -1 : 調用狀態結果(jfs_unlink()); }
int 設定檔案長度(int 檔案描述符, 檔案偏移類型 大小) {
    if (大小 < 0 || 大小 > 16384) return 調用狀態結果(-22);
    return 調用狀態結果(jfs_truncate(檔案描述符, (int32_t)大小));
}
int 提交檔案存儲裝置(int 檔案描述符) {
    if (調用狀態結果(jfs_size(檔案描述符)) < 0) return -1;
    return 調用狀態結果(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 假值 응답하지 않는다.
}
int 檔案大小(int 檔案描述符) { return 調用狀態結果(jfs_size(檔案描述符)); }

/* 檔案 함수도 독립된 中文 函數 심볼로 제공한다. */
int pk_open(const char *路徑,int 方法模式,...) { return 打開檔案(路徑,方法模式); }
輸入輸出結果類型 pk_read(int 檔案,void *資料,size_t 項目個數) { return 讀取檔案資料(檔案,資料,項目個數); }
輸入輸出結果類型 pk_write(int 檔案,const void *資料,size_t 項目個數) { return 寫入檔案資料(檔案,資料,項目個數); }
int pk_close(int 檔案) { return 關閉檔案(檔案); }
檔案偏移類型 pk_lseek(int 檔案,檔案偏移類型 距離值,int 項目根) { return 尋道檔案(檔案,距離值,項目根); }
int pk_unlink(const char *路徑) { return 移除檔案條目名稱(路徑); }
int pk_ftruncate(int 檔案,檔案偏移類型 大小) { return 設定檔案長度(檔案,大小); }
int pk_fsync(int 檔案) { return 提交檔案存儲裝置(檔案); }
int pk_size(int 檔案) { return 檔案大小(檔案); }
