#include "ファイルABI.h"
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

static int 呼出状態結果(int 値) {
    if (値 < 0) { エラー番号 = -値; return -1; }
    return 値;
}
static int カーネルにパスを渡す(const char *経路) {
    if (!経路) return 呼出状態結果(-14);
    size_t 長さ = 0;
    while (長さ < 64 && 経路[長さ]) 長さ++;
    if (呼出状態結果(jfs_path_start((int32_t)長さ)) < 0) return -1;
    for (size_t 添え字値 = 0; 添え字値 < 長さ; 添え字値++)
        if (呼出状態結果(jfs_path_byte(添え字値, (unsigned char)経路[添え字値])) < 0) return -1;
    return 0;
}
int ファイル開放(const char *経路, int 設定値開放, ...) {
    // 現在項目 파일에는 アクセス許可一覧表 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (カーネルにパスを渡す(経路) < 0) return -1;
    return 呼出状態結果(jfs_open(設定値開放));
}
入出力結果型 ファイルデータ読取(int ファイル記述子, void *データ, size_t バイト個数) {
    if (バイト個数 > INTPTR_MAX) return 呼出状態結果(-22);
    if (!データ && バイト個数) return 呼出状態結果(-14);
    if (!バイト個数) return 呼出状態結果(jfs_seek(ファイル記述子, 0, 1)) < 0 ? -1 : 0;
    unsigned char *データ位置 = データ;
    size_t 完了済み個数 = 0;
    while (完了済み個数 < バイト個数) {
        int 値 = jfs_read(ファイル記述子);
        if (値 < 0) return 完了済み個数 ? (入出力結果型)完了済み個数 : 呼出状態結果(値);
        if (値 == 256) break;
        データ位置[完了済み個数++] = 値;
    }
    return 完了済み個数;
}
入出力結果型 ファイルデータ書込(int ファイル記述子, const void *データ, size_t バイト個数) {
    if (バイト個数 > INTPTR_MAX) return 呼出状態結果(-22);
    if (!データ && バイト個数) return 呼出状態結果(-14);
    if (!バイト個数) return 呼出状態結果(jfs_seek(ファイル記述子, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *データ位置 = データ;
    size_t 完了済み個数 = 0;
    while (完了済み個数 < バイト個数) {
        int 値 = jfs_write(ファイル記述子, データ位置[完了済み個数]);
        if (値 < 0) return 完了済み個数 ? (入出力結果型)完了済み個数 : 呼出状態結果(値);
        完了済み個数++;
    }
    return 完了済み個数;
}
int ファイル閉鎖(int ファイル記述子) { return 呼出状態結果(jfs_close(ファイル記述子)); }
ファイル変位量型 ファイル位置移動(int ファイル記述子, ファイル変位量型 変位量値, int 原点位置移動) {
    if (変位量値 < -16384 || 変位量値 > 16384) return 呼出状態結果(-22);
    return 呼出状態結果(jfs_seek(ファイル記述子, (int32_t)変位量値, 原点位置移動));
}
int ファイル入口名前除去(const char *経路) { return カーネルにパスを渡す(経路) < 0 ? -1 : 呼出状態結果(jfs_unlink()); }
int ファイル長さ設定(int ファイル記述子, ファイル変位量型 容量) {
    if (容量 < 0 || 容量 > 16384) return 呼出状態結果(-22);
    return 呼出状態結果(jfs_truncate(ファイル記述子, (int32_t)容量));
}
int 確定ファイル記憶装置(int ファイル記述子) {
    if (呼出状態結果(jfs_size(ファイル記述子)) < 0) return -1;
    return 呼出状態結果(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 偽値 응답하지 않는다.
}
int ファイル容量(int ファイル記述子) { return 呼出状態結果(jfs_size(ファイル記述子)); }

/* ファイル 함수도 독립된 日本語 関数 심볼로 제공한다. */
int pk_open(const char *経路,int メソッド方式,...) { return ファイル開放(経路,メソッド方式); }
入出力結果型 pk_read(int ファイル,void *データ,size_t 項目個数) { return ファイルデータ読取(ファイル,データ,項目個数); }
入出力結果型 pk_write(int ファイル,const void *データ,size_t 項目個数) { return ファイルデータ書込(ファイル,データ,項目個数); }
int pk_close(int ファイル) { return ファイル閉鎖(ファイル); }
ファイル変位量型 pk_lseek(int ファイル,ファイル変位量型 距離値,int 計画根) { return ファイル位置移動(ファイル,距離値,計画根); }
int pk_unlink(const char *経路) { return ファイル入口名前除去(経路); }
int pk_ftruncate(int ファイル,ファイル変位量型 容量) { return ファイル長さ設定(ファイル,容量); }
int pk_fsync(int ファイル) { return 確定ファイル記憶装置(ファイル); }
int pk_size(int ファイル) { return ファイル容量(ファイル); }
