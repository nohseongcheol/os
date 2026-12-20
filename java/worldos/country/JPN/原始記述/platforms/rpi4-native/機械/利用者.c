#include "../命名/機械連結名前一覧.h"
#include "画面情報.h"
// EL0 命令実行 機械 階層値. ファイル データ/정책은 기존 AOT Java 커널에 위임한다.
#include "利用者.h"
#include "ファイルABI.h"
#include "通信網ABI.h"
#include "../通信網/通信網.h"
extern int32_t Java通信網遠隔(int32_t), Java流番地(int32_t);
#define 機械レジスタ(先頭位置値) (*(volatile uint32_t *)(uintptr_t)(先頭位置値))
#define 割込配送器 0xff841000ul
#define 割込CPU接続規約 0xff842000ul
#define ページ容量 4096ul
#define アクセス標識 (1ul << 10)
#define 不在実行許可 (1ul << 53)
#define 利用者不在実行 (1ul << 54)
#define 通常記憶 ((1ul << 2) | (3ul << 8) | アクセス標識)
#define 中核ページ (3ul | 通常記憶 | 不在実行許可 | 利用者不在実行)
#define 利用者読取書込 (3ul | 通常記憶 | (1ul << 6) | 不在実行許可 | 利用者不在実行)
#define 利用者読取専用 (3ul | 通常記憶 | (3ul << 6) | 不在実行許可 | 利用者不在実行)
#define 利用者読取実行 (3ul | 通常記憶 | (3ul << 6) | 不在実行許可)
extern void *memcpy(void *, const void *, size_t);
extern void *memset(void *, int, size_t);
extern uintptr_t 基板文字出力(uintptr_t), 基板文字取得(void), 基板経過ミリ秒(void);
extern uintptr_t 基板画素(uintptr_t, uintptr_t, uintptr_t);
extern uintptr_t 基板描画領域(void);
extern uintptr_t 基板端末(uintptr_t);
extern int 端末未処理(void);
extern int32_t Java対話器対話式(void);
extern int32_t Java経路開始処理(int32_t), Java経路バイト(int32_t,int32_t);
extern int32_t Java作成ディレクトリ(void), Java除去ディレクトリ(void), Java入口種別(void);
extern int 画面呼出(int,unsigned,int,int,int,int,int),画面本文(int,int,const uint32_t *,unsigned);
extern void 画面初期化(int),画面押下(int,unsigned);
extern int 利用者再開(利用者枠組 *,void *);
extern void 利用者浮動小数点保存(void *);
extern int 利用者入場(uintptr_t 入口点, uintptr_t スタック記憶装置, uintptr_t 転送済み値);
extern void 利用者復帰(void);
extern void 中核致命停止(const char *) __attribute__((noreturn));
static uint64_t 根番地[512] __attribute__((aligned(4096)));
static uint64_t 中間[4][512] __attribute__((aligned(4096)));
static uint64_t ページ一覧[利用者ページ個数] __attribute__((aligned(4096)));
static uint8_t 許可一覧表一覧[利用者ページ個数];
static int 活動中, ファイル一覧[16], Linux呼出規約;
static unsigned ソケット端点一覧[24];
extern int32_t Java通信網ソケット(int32_t, int32_t, int32_t), Java通信網結合(int32_t, int32_t, int32_t);
extern int32_t Java通信網格納(int32_t, int32_t), Java通信網取得(int32_t), Java通信網送信(int32_t, int32_t, int32_t, int32_t);
extern int32_t Java通信網受信処理(int32_t, int32_t), Java通信網ポート(int32_t), Java通信網番地(int32_t), Java通信網通信相手(int32_t), Java通信網閉鎖(int32_t);
extern int32_t Java流作成(void),Java流結合(int32_t,int32_t,int32_t),Java流接続待機(int32_t,int32_t),Java流接続(int32_t,int32_t,int32_t),Java流受理(int32_t),Java流読取(int32_t,int32_t),Java流書込(int32_t,int32_t),Java流ポート(int32_t),Java流通信相手(int32_t),Java流閉鎖(int32_t);
static int ソケット通信端点閉鎖(unsigned ファイル取扱い){return ファイル取扱い<40?Java通信網閉鎖(ファイル取扱い):Java流閉鎖(ファイル取扱い);}
static uint64_t 周波数, 期限時間;
static uintptr_t ヒープ終端位置;
// 中核値 셸이 준비한 UTF-8 引数. EL0에는 値複写 호출만 제공한다.
static unsigned 転送済み引数個数, 転送済み引数長さ[8];
static unsigned char 転送済み引数[8][256];
typedef struct {
    int 一時停止済み状況,対話式,Linux呼出規約,ファイル一覧[16]; unsigned ソケット端点一覧[24],引数列個数,引数長[8];
    unsigned char 引数配列[8][256],許可一覧表一覧[利用者ページ個数];
    uintptr_t ヒープ記憶装置; 利用者枠組 実行状態枠組;
    unsigned char 浮動点状況[528] __attribute__((aligned(16)));
} 保存済みプロセス;
static 保存済みプロセス 保存済み[4];
static int 所有者オブジェクト,対話式;
static uint32_t 利用者番号[4], 利用者開始処理時間[4], 利用者累積時間[4], 利用者実行状態時間[4], 次回利用者番号=10;
static unsigned char 利用者命令名前[4][288];
uint32_t 利用者状況読取(unsigned 入口値, unsigned 番号) {
    unsigned 位置添字=番号&3;
    int 状況値=(活動中 && 所有者オブジェクト==(int)位置添字) ? 1 : 保存済み[位置添字].一時停止済み状況 ? 2 : 0;
    if (入口値==0) return 状況値;
    if (!状況値) return 0;
    if (入口値==1) return 利用者番号[位置添字];
    if (入口値==2) {
        unsigned char *ページ一覧一覧=状況値==1?許可一覧表一覧:保存済み[位置添字].許可一覧表一覧;
        unsigned ページ個数=0; for (unsigned 序数添字=0; 序数添字<利用者ページ個数; 序数添字++) if(ページ一覧一覧[序数添字]) ページ個数++;
        return ページ個数*4;
    }
    if (入口値==3) return (uint32_t)基板経過ミリ秒()-利用者開始処理時間[位置添字];
    if (入口値==4) return 利用者累積時間[位置添字]+(状況値==1?(uint32_t)基板経過ミリ秒()-利用者実行状態時間[位置添字]:0);
    if (入口値==5) return 番号/4<sizeof(利用者命令名前[0])?利用者命令名前[位置添字][番号/4]:0;
    return 0;
}
uintptr_t 基板呼出引数開始点(uintptr_t 入口個数) {
    if (活動中 || 入口個数 > 8) return (uint32_t)-22;
    転送済み引数個数 = 入口個数;
    memset(転送済み引数長さ, 0, sizeof(転送済み引数長さ));
    memset(転送済み引数, 0, sizeof(転送済み引数));
    return 0;
}
uintptr_t 基板呼出引数バイト(uintptr_t 検索添字, uintptr_t 現在位置, uintptr_t バイトデータ) {
    if (活動中 || 検索添字 >= 転送済み引数個数 || 現在位置 >= 255 || 現在位置 != 転送済み引数長さ[検索添字] || !バイトデータ || バイトデータ > 255)
        return (uint32_t)-22;
    転送済み引数[検索添字][現在位置] = バイトデータ;
    転送済み引数長さ[検索添字] = 現在位置 + 1;
    return 0;
}
static void 同期表一覧(void) {
    __asm__ volatile("dsb sy; tlbi vmalle1; dsb sy; isb" ::: "memory");
}
static uint64_t 時計値(void) { uint64_t 一時データ; __asm__ volatile("mrs %0, cntpct_el0" : "=r"(一時データ)); return 一時データ; }
static void 待機期限停止(void) {
    __asm__ volatile("msr cntp_ctl_el0, xzr; isb; dsb sy" ::: "memory");
    機械レジスタ(割込配送器 + 0x280) = 1u << 30;
    __asm__ volatile("dsb sy" ::: "memory");
}
static void 待機期限開始処理(void) {
    uint64_t 間隔値 = 周波数 * 2, 有効化 = 1;
    期限時間 = 時計値() + 間隔値;
    __asm__ volatile("msr cntp_tval_el0, %0; msr cntp_ctl_el0, %1; isb" :: "r"(間隔値), "r"(有効化) : "memory");
}
void 利用者システム初期化処理(void) {
    for (unsigned データブロック = 0; データブロック < 4; データブロック++) {
        根番地[データブロック] = (uintptr_t)中間[データブロック] | 3;
        for (unsigned 序数添字 = 0; 序数添字 < 512; 序数添字++) {
            uintptr_t 番地 = ((uintptr_t)データブロック << 30) | ((uintptr_t)序数添字 << 21);
            中間[データブロック][序数添字] = 番地 | 1 | アクセス標識 | 利用者不在実行;
            if (番地 >= 0xfc000000ul) 中間[データブロック][序数添字] |= 不在実行許可; // Device-nGnRnE
            else 中間[データブロック][序数添字] |= 通常記憶; // Normal, non-cacheable
        }
    }
    for (unsigned 第二値 = 0; 第二値 < 利用者ページ個数 / 512; 第二値++)
        中間[0][(利用者基底 >> 21) + 第二値] = (uintptr_t)(ページ一覧 + 第二値 * 512) | 3;
    for (unsigned 序数添字 = 0; 序数添字 < 利用者ページ個数; 序数添字++) ページ一覧[序数添字] = (利用者基底 + 序数添字 * ページ容量) | 中核ページ;
    uint64_t 記憶属性レジスタ = 0x4400, 番地翻訳制御 = 32 | (3ul << 12) | (1ul << 23), 制御レジスタ;
    __asm__ volatile("dsb sy; msr mair_el1, %0; msr tcr_el1, %1; msr ttbr0_el1, %2; msr ttbr1_el1, xzr; isb"
        :: "r"(記憶属性レジスタ), "r"(番地翻訳制御), "r"((uintptr_t)根番地) : "memory");
    同期表一覧();
    __asm__ volatile("mrs %0, sctlr_el1" : "=r"(制御レジスタ));
    制御レジスタ = (制御レジスタ & ~((1ul << 2) | (1ul << 12))) | 1;
    __asm__ volatile("msr sctlr_el1, %0; isb" :: "r"(制御レジスタ) : "memory");
    uint64_t 浮動点状況 = 3ul << 20;
    __asm__ volatile("msr cpacr_el1, %0; isb" :: "r"(浮動点状況) : "memory");
    __asm__ volatile("mrs %0, cntfrq_el0" : "=r"(周波数));
    待機期限停止();
    // Pi4 GIC-400, non-secure physical timer PPI 30. IRQ는 EL0 入口点値 때만 値許可処理.
    機械レジスタ(割込配送器) = 0;
    機械レジスタ(割込配送器 + 0x180) = 0xffffffff;
    機械レジスタ(割込配送器 + 0x80) = 0xffffffff;
    機械レジスタ(割込配送器 + 0x280) = 1u << 30;
    機械レジスタ(割込配送器 + 0x41c) = 0x80808080;
    機械レジスタ(割込配送器 + 0x100) = 1u << 30;
    機械レジスタ(割込CPU接続規約 + 4) = 0xff;
    機械レジスタ(割込CPU接続規約 + 8) = 0;
    // Security 확장이 없는 GICv2는 Secure 뷰로 보인다. Group1 enable과
    // AckCtl을 함께 설정해야 IRQ 30을 IAR에서 判定通常 확인할 数 있다.
    int 安全性 = (機械レジスタ(割込配送器 + 4) & (1u << 10)) != 0;
    機械レジスタ(割込配送器) = 安全性 ? 1 : 3;
    機械レジスタ(割込CPU接続規約) = 安全性 ? 1 : 7;
    __asm__ volatile("dsb sy; isb" ::: "memory");
}

typedef struct {
    unsigned char 識別符号[16]; uint16_t 型分類, 機械型; uint32_t 版番号;
    uint64_t 入口点, プログラムヘッダー変位量, 区画ヘッダー変位量; uint32_t 構成設定ビット列;
    uint16_t 実行形式ヘッダー容量, プログラムヘッダー入口容量, プログラムヘッダー個数, 区画ヘッダー入口容量, 区画ヘッダー個数, 区画名前表添字;
} ELFヘッダー;
typedef struct { uint32_t 型分類, 構成設定ビット列; uint64_t 変位量値, 番地, 物理番地, ファイル領域容量, メモリ容量, 整列境界位置; } ELFプログラム;
_Static_assert(sizeof(ELFヘッダー) == 64 && sizeof(ELFプログラム) == 56, "ELF layout");
_Static_assert(sizeof(利用者枠組) == 272, "exception assembly layout");
static int 包含済み(uint64_t 変位量値, uint64_t 容量, uint64_t 終端位置変位量) {
    return 変位量値 <= 終端位置変位量 && 容量 <= 終端位置変位量 - 変位量値;
}
static int 補助情報検査(const unsigned char *データ位置, size_t 容量) {
    size_t 現在位置 = 0;
    while (包含済み(現在位置, 12, 容量)) {
        uint32_t 字句用語一覧[3]; memcpy(字句用語一覧, データ位置 + 現在位置, 12); 現在位置 += 12;
        uint64_t 名前領域容量 = ((uint64_t)字句用語一覧[0] + 3) & ~3ul;
        uint64_t 記述子容量 = ((uint64_t)字句用語一覧[1] + 3) & ~3ul;
        if (!包含済み(現在位置, 名前領域容量, 容量) || !包含済み(現在位置 + 名前領域容量, 記述子容量, 容量)) return 0;
        const unsigned char 名前[] = {'J','K','O','R','O','S',0};
        int 判定等価 = 字句用語一覧[0] == sizeof(名前) && 字句用語一覧[1] == 4 && 字句用語一覧[2] == 1;
        if (判定等価) for (unsigned 序数添字 = 0; 序数添字 < sizeof(名前); 序数添字++) if (データ位置[現在位置 + 序数添字] != 名前[序数添字]) 判定等価 = 0;
        uint32_t 版番号 = 0;
        if (判定等価) memcpy(&版番号, データ位置 + 現在位置 + 名前領域容量, 4);
        if (判定等価 && 版番号 == 1) return 1;
        現在位置 += 名前領域容量 + 記述子容量;
    }
    return 0;
}
static int ELF妥当性検査(const unsigned char *データ, size_t 容量, int Linux方式) {
    if (容量 < sizeof(ELFヘッダー)) return 利用者実行形式エラー;
    ELFヘッダー 実行形式ヘッダー; memcpy(&実行形式ヘッダー, データ, sizeof(実行形式ヘッダー));
    if (実行形式ヘッダー.識別符号[0] != 127 || 実行形式ヘッダー.識別符号[1] != 'E' || 実行形式ヘッダー.識別符号[2] != 'L' || 実行形式ヘッダー.識別符号[3] != 'F' ||
        実行形式ヘッダー.識別符号[4] != 2 || 実行形式ヘッダー.識別符号[5] != 1 || 実行形式ヘッダー.識別符号[6] != 1 || (実行形式ヘッダー.識別符号[7] != 0 && (!Linux方式 || 実行形式ヘッダー.識別符号[7] != 3)) ||
        実行形式ヘッダー.型分類 != 2 || 実行形式ヘッダー.機械型 != 183 || 実行形式ヘッダー.版番号 != 1 || 実行形式ヘッダー.構成設定ビット列 || 実行形式ヘッダー.実行形式ヘッダー容量 != sizeof(実行形式ヘッダー) ||
        実行形式ヘッダー.プログラムヘッダー入口容量 != sizeof(ELFプログラム) || !実行形式ヘッダー.プログラムヘッダー個数 || 実行形式ヘッダー.プログラムヘッダー個数 > 16 ||
        実行形式ヘッダー.プログラムヘッダー変位量 < sizeof(実行形式ヘッダー) || !包含済み(実行形式ヘッダー.プログラムヘッダー変位量, (uint64_t)実行形式ヘッダー.プログラムヘッダー個数 * sizeof(ELFプログラム), 容量)) return 利用者実行形式エラー;
    uint8_t 使用済み容積[(利用者イメージ終端位置 - 利用者基底) / ページ容量] = {0};
    int 妥当入口点 = 0, ABI正常状態 = 0, 読込項目 = 0;
    for (unsigned 序数添字 = 0; 序数添字 < 実行形式ヘッダー.プログラムヘッダー個数; 序数添字++) {
        ELFプログラム データ位置; memcpy(&データ位置, データ + 実行形式ヘッダー.プログラムヘッダー変位量 + 序数添字 * sizeof(データ位置), sizeof(データ位置));
        if (データ位置.型分類 == 4) {
            if (!包含済み(データ位置.変位量値, データ位置.ファイル領域容量, 容量)) return 利用者実行形式エラー;
            if (補助情報検査(データ + データ位置.変位量値, データ位置.ファイル領域容量)) ABI正常状態 = 1;
            continue;
        }
        if (データ位置.型分類 == 0 || データ位置.型分類 == 6 || (データ位置.型分類 == 0x6474e551 && !(データ位置.構成設定ビット列 & 1))) continue;
        if (データ位置.型分類 != 1) return 利用者実行形式エラー; // PT_INTERP, DYNAMIC, TLS 判定未対応
        if (!データ位置.メモリ容量) continue;
        if (データ位置.構成設定ビット列 & ~7u || !(データ位置.構成設定ビット列 & 4) || (データ位置.構成設定ビット列 & 3) == 3 || データ位置.ファイル領域容量 > データ位置.メモリ容量 ||
            (データ位置.ファイル領域容量 && !包含済み(データ位置.変位量値, データ位置.ファイル領域容量, 容量)) || データ位置.番地 < 利用者基底 ||
            !包含済み(データ位置.番地, データ位置.メモリ容量, 利用者イメージ終端位置) ||
            (!Linux方式 && ((データ位置.番地 & (ページ容量 - 1)) || (データ位置.変位量値 & (ページ容量 - 1)) || データ位置.整列境界位置 != ページ容量)) ||
            (Linux方式 && (((データ位置.番地 ^ データ位置.変位量値) & (ページ容量 - 1)) || !データ位置.整列境界位置 ||
                (データ位置.整列境界位置 & (データ位置.整列境界位置 - 1)) || データ位置.整列境界位置 > 0x200000 || ((データ位置.番地 ^ データ位置.変位量値) & (データ位置.整列境界位置 - 1))))) return 利用者実行形式エラー;
        unsigned 先頭位置入口 = (データ位置.番地 - 利用者基底) / ページ容量;
        unsigned 入口個数 = ((データ位置.番地 & (ページ容量 - 1)) + データ位置.メモリ容量 + ページ容量 - 1) / ページ容量;
        for (unsigned ページ値 = 先頭位置入口; ページ値 < 先頭位置入口 + 入口個数; ページ値++) {
            if (使用済み容積[ページ値]) return 利用者実行形式エラー;
            使用済み容積[ページ値] = 1;
        }
        if ((データ位置.構成設定ビット列 & 1) && 実行形式ヘッダー.入口点 >= データ位置.番地 && 実行形式ヘッダー.入口点 < データ位置.番地 + データ位置.ファイル領域容量 && !(実行形式ヘッダー.入口点 & 3)) 妥当入口点 = 1;
        読込項目++;
    }
    return 妥当入口点 && (Linux方式 ? !ABI正常状態 : ABI正常状態) && 読込項目 ? 0 : 利用者実行形式エラー;
}
int 利用者妥当性検査ELF(const unsigned char *データ, size_t 容量) { return ELF妥当性検査(データ, 容量, 0); }
static void ページ配置(uintptr_t 番地, uint64_t 構成設定ビット列, unsigned アクセス許可一覧表) {
    unsigned 検索添字 = (番地 - 利用者基底) / ページ容量;
    ページ一覧[検索添字] = 番地 | 構成設定ビット列;
    許可一覧表一覧[検索添字] = アクセス許可一覧表;
}
static int 利用者範囲(uintptr_t 番地, size_t 入口個数, int 書込中) {
    if (番地 < 利用者基底 || !包含済み(番地, 入口個数, 利用者終端位置)) return 0;
    if (!入口個数) return 1;
    unsigned 先頭位置入口 = (番地 - 利用者基底) / ページ容量, 末尾項目 = (番地 + 入口個数 - 1 - 利用者基底) / ページ容量;
    for (unsigned 序数添字 = 先頭位置入口; 序数添字 <= 末尾項目; 序数添字++) if (!(許可一覧表一覧[序数添字] & (書込中 ? 2 : 1))) return 0;
    return 1;
}
static int 経路複写(uintptr_t 番地, char *経路) {
    for (unsigned 序数添字 = 0; 序数添字 < 65; 序数添字++) {
        if (!利用者範囲(番地, 1, 0)) return -14;
        経路[序数添字] = *(const char *)番地++;
        if (!経路[序数添字]) return 0;
    }
    return -36;
}
static intptr_t 中核結果(intptr_t 結果) { return 結果 < 0 ? -エラー番号 : 結果; }
static int 対応付け済みファイル記述子(uint64_t ファイル取扱い) { return ファイル取扱い >= 3 && ファイル取扱い < 19 ? ファイル一覧[ファイル取扱い - 3] : -1; }
static int ソケット通信端点所有者(uint64_t ファイル取扱い) { return ファイル取扱い >= 32 && ファイル取扱い < 56 && ソケット端点一覧[ファイル取扱い - 32]; }
static int 番地入力(uintptr_t 指示中値, size_t 長さ, struct pk_sockaddr_in *番地) {
    if (長さ != sizeof(*番地)) return -22;
    if (!利用者範囲(指示中値, 長さ, 0)) return -14;
    memcpy(番地, (const void *)指示中値, sizeof(*番地));
    return 番地->sin_family == AF_INET ? 0 : -97;
}
static int 番地出力検査(uintptr_t 指示中値, uintptr_t 長さポインタ, pk_socklen_t *緩衝域容積) {
    if (!利用者範囲(長さポインタ, sizeof(*緩衝域容積), 1)) return -14;
    memcpy(緩衝域容積, (const void *)長さポインタ, sizeof(*緩衝域容積));
    if (*緩衝域容積 > sizeof(struct pk_sockaddr_in)) *緩衝域容積 = sizeof(struct pk_sockaddr_in);
    if (*緩衝域容積 && !利用者範囲(指示中値, *緩衝域容積, 1)) return -14;
    return 0;
}
static void 番地出力(uintptr_t 指示中値, uintptr_t 長さポインタ, pk_socklen_t 緩衝域容積, int 番地, int ポート番号) {
    struct pk_sockaddr_in 値; memset(&値, 0, sizeof(値));
    値.sin_family = AF_INET; 値.sin_port = pk_htons(ポート番号); 値.sin_addr.s_addr = pk_htonl(番地);
    if (緩衝域容積) memcpy((void *)指示中値, &値, 緩衝域容積);
    pk_socklen_t 長さ = sizeof(値); memcpy((void *)長さポインタ, &長さ, sizeof(長さ));
}
extern uintptr_t 基板チャネル(uintptr_t, uintptr_t);
static intptr_t 自前システム呼出し(利用者枠組 *ファイル入口) {
    uintptr_t 先頭位置値 = ファイル入口->データレジスタ[0], 第二値 = ファイル入口->データレジスタ[1], 文字コード = ファイル入口->データレジスタ[2];
    char 経路[65];
    int ファイル取扱い, 結果;
    switch (ファイル入口->データレジスタ[8]) {
    case 0: return 1; // 内蔵 ABI 버전
    case 1: // write: ポインタ 전체를 검사한 後端値 出力/ファイル 値変更
        if (文字コード > 65536) return -22;
        if (!利用者範囲(第二値, 文字コード, 0)) return -14;
        if (先頭位置値 == 1 || 先頭位置値 == 2) {
            uint64_t 出力開始処理=時計値();
            for (size_t 序数添字 = 0; 序数添字 < 文字コード; 序数添字++) 基板チャネル(先頭位置値, ((const unsigned char *)第二値)[序数添字]);
            /* 큰 tty를 그린 中核値 시간만 돌려준다. EL0 計算結果 기한은 늘리지 않는다. */
            if(対話式){
                期限時間+=時計値()-出力開始処理;
                __asm__ volatile("msr cntp_cval_el0, %0; isb" :: "r"(期限時間) : "memory");
            }
            return 文字コード;
        }
        if(先頭位置値>=40&&ソケット通信端点所有者(先頭位置値)){
            size_t 項目個数=文字コード>512?512:文字コード;for(size_t 序数添字=0;序数添字<項目個数;序数添字++)Java通信網格納(序数添字,((const unsigned char *)第二値)[序数添字]);return Java流書込(先頭位置値,項目個数);
        }
        ファイル取扱い = 対応付け済みファイル記述子(先頭位置値); if (ファイル取扱い < 0) return -9;
        return 中核結果(pk_write(ファイル取扱い, (const void *)第二値, 文字コード));
    case 2:
        if (文字コード > 65536) return -22;
        if (!利用者範囲(第二値, 文字コード, 1)) return -14;
        if (先頭位置値 == 0) {
            size_t 項目個数 = 0;
            while (項目個数 < 文字コード) {
                int 文字値 = (int32_t)基板文字取得(); if (文字値 == -2) return 項目個数; if (文字値 < 0) break;
                ((unsigned char *)第二値)[項目個数++] = 文字値;
            }
            return 項目個数 ? (intptr_t)項目個数 : (文字コード ? -11 : 0);
        }
        if(先頭位置値>=40&&ソケット通信端点所有者(先頭位置値)){
            結果=Java流読取(先頭位置値,文字コード>512?512:文字コード);if(結果>0)for(int 序数添字=0;序数添字<結果;序数添字++)((unsigned char *)第二値)[序数添字]=Java通信網取得(序数添字);return 結果;
        }
        ファイル取扱い = 対応付け済みファイル記述子(先頭位置値); if (ファイル取扱い < 0) return -9;
        return 中核結果(pk_read(ファイル取扱い, (void *)第二値, 文字コード));
    case 3:
        結果 = 経路複写(先頭位置値, 経路); if (結果) return 結果;
        if (第二値 > 0x7ff) return -22;
        for (unsigned 序数添字 = 0; 序数添字 < 16; 序数添字++) if (ファイル一覧[序数添字] < 0) {
            ファイル取扱い = pk_open(経路, (int)第二値, 0600);
            if (ファイル取扱い < 0) return -エラー番号;
            ファイル一覧[序数添字] = ファイル取扱い; return 序数添字 + 3;
        }
        return -24;
    case 4:
        if (ソケット通信端点所有者(先頭位置値)) { 結果 = ソケット通信端点閉鎖(先頭位置値); if (!結果) ソケット端点一覧[先頭位置値 - 32] = 0; return 結果; }
        ファイル取扱い = 対応付け済みファイル記述子(先頭位置値); if (ファイル取扱い < 0) return -9;
        結果 = pk_close(ファイル取扱い); if (!結果) ファイル一覧[先頭位置値 - 3] = -1;
        return 中核結果(結果);
    case 5:
        ファイル取扱い = 対応付け済みファイル記述子(先頭位置値); if (ファイル取扱い < 0) return -9;
        if (文字コード > 2) return -22;
        return 中核結果(pk_lseek(ファイル取扱い, (int64_t)第二値, 文字コード));
    case 7: return 基板経過ミリ秒();
    case 8: { // brk: 별도 利用者 RW/NX ヒープ値, 새로 노출되는 페이지는 0으로 初期化
        if (!先頭位置値) return ヒープ終端位置;
        if (先頭位置値 < 利用者イメージ終端位置 || 先頭位置値 > 利用者ヒープ終端位置) return -12;
        uintptr_t 旧ページ一覧 = (ヒープ終端位置 + ページ容量 - 1) & ~(ページ容量 - 1);
        uintptr_t 新規ページ一覧 = (先頭位置値 + ページ容量 - 1) & ~(ページ容量 - 1);
        if (新規ページ一覧 > 旧ページ一覧) {
            for (uintptr_t データ位置 = 旧ページ一覧; データ位置 < 新規ページ一覧; データ位置 += ページ容量) ページ配置(データ位置, 中核ページ, 0);
            同期表一覧();
            memset((void *)旧ページ一覧, 0, 新規ページ一覧 - 旧ページ一覧);
            for (uintptr_t データ位置 = 旧ページ一覧; データ位置 < 新規ページ一覧; データ位置 += ページ容量) ページ配置(データ位置, 利用者読取書込, 3);
        } else {
            for (uintptr_t データ位置 = 新規ページ一覧; データ位置 < 旧ページ一覧; データ位置 += ページ容量) {
                ページ一覧[(データ位置 - 利用者基底) / ページ容量] = 0; 許可一覧表一覧[(データ位置 - 利用者基底) / ページ容量] = 0;
            }
        }
        ヒープ終端位置 = 先頭位置値; 同期表一覧(); return 先頭位置値;
    }
    case 9:
        ファイル取扱い = 対応付け済みファイル記述子(先頭位置値); return ファイル取扱い < 0 ? -9 : 中核結果(pk_size(ファイル取扱い));
    case 10:
        ファイル取扱い = 対応付け済みファイル記述子(先頭位置値); return ファイル取扱い < 0 ? -9 : 中核結果(pk_ftruncate(ファイル取扱い, (int64_t)第二値));
    case 11:
        結果 = 経路複写(先頭位置値, 経路); return 結果 ? 結果 : 中核結果(pk_unlink(経路));
    case 12:
        ファイル取扱い = 対応付け済みファイル記述子(先頭位置値); return ファイル取扱い < 0 ? -9 : 中核結果(pk_fsync(ファイル取扱い));
    case 13: { // 그래픽 기초 API: 利用者 포인터로 MMIO/framebuffer를 직접 노출하지 않음
        uintptr_t 要求済み幅値 = ファイル入口->データレジスタ[3], 要求済み高さ値 = ファイル入口->データレジスタ[4];
        if (!基板描画領域()) return -19;
        uintptr_t 画面跨域 = 基板画面幅(), 画面長さ = 基板画面高さ();
        if (先頭位置値 > 画面跨域 || 第二値 > 画面長さ || 要求済み幅値 > 画面跨域 - 先頭位置値 || 要求済み高さ値 > 画面長さ - 第二値) return -22;
        for (uintptr_t 縦座標 = 第二値; 縦座標 < 第二値 + 要求済み高さ値; 縦座標++) for (uintptr_t 横座標 = 先頭位置値; 横座標 < 先頭位置値 + 要求済み幅値; 横座標++) 基板画素(横座標, 縦座標, 文字コード);
        return 0;
    }
    case 14: return (int32_t)基板文字取得();
    case 15: // args(-1,0,0)=項目個数; args(index,buffer,capacity)=UTF-8 長さ
        if (先頭位置値 == UINTPTR_MAX) return 転送済み引数個数;
        if (先頭位置値 >= 転送済み引数個数) return -22;
        if (文字コード <= 転送済み引数長さ[先頭位置値]) return -36;
        if (!利用者範囲(第二値, 転送済み引数長さ[先頭位置値] + 1, 1)) return -14;
        memcpy((void *)第二値, 転送済み引数[先頭位置値], 転送済み引数長さ[先頭位置値] + 1);
        return 転送済み引数長さ[先頭位置値];
    case 16: // Interactive tty: cooperative wait renews the 2-second CPU deadline.
        if(先頭位置値==0){if(!Java対話器対話式())return -95;対話式=1;return 基板端末(13);}
        if(先頭位置値==2){対話式=0;return 0;}
        if(先頭位置値==3)return 基板端末(13);
        if(先頭位置値!=1||!対話式)return -22;
        結果=(int32_t)基板文字取得();
        if(結果==-4096)return 結果;
        待機期限開始処理();return 結果<0?-11:結果;
    case 17: { // 유한한 협력 値待合: 通信 처리를 계속하며 CPU 독점 제한을 새로 시작한다.
        if (先頭位置値 > 100) return -22;
        uint64_t 終端位置時間 = 時計値() + 周波数 * 先頭位置値 / 1000;
        do { 通信網調査(); ファイル転送調査(); __asm__ volatile("yield"); } while (時計値() < 終端位置時間);
        待機期限開始処理(); return 0;
    }
    case 18: { // kind(0), mkdir(1), rmdir(2); VFS가 경로와 親値·빈 폴더를 검사한다.
        if (第二値 > 2) return -22;
        結果 = 経路複写(先頭位置値, 経路); if (結果) return 結果;
        unsigned 長さ = 0; while (経路[長さ]) 長さ++;
        結果 = Java経路開始処理(長さ); if (結果 < 0) return 結果;
        for (unsigned 序数添字 = 0; 序数添字 < 長さ; 序数添字++) Java経路バイト(序数添字, (unsigned char)経路[序数添字]);
        return 第二値 == 0 ? Java入口種別() : 第二値 == 1 ? Java作成ディレクトリ() : Java除去ディレクトリ();
    }
    case 20:
        if(先頭位置値==5){int 文字値=(int32_t)基板文字取得();if(文字値==-4096)return 文字値;if(文字値>=0)画面押下(所有者オブジェクト,文字値);待機期限開始処理();}
        if(先頭位置値==3&&文字コード){if(!Java対話器対話式())return -95;対話式=1;基板端末(300);}
        return 画面呼出(所有者オブジェクト,先頭位置値,第二値,文字コード,ファイル入口->データレジスタ[3],ファイル入口->データレジスタ[4],ファイル入口->データレジスタ[5]);
    case 21:
        if(文字コード>127)return -22;if(!利用者範囲(第二値,文字コード*sizeof(uint32_t),0))return -14;
        return 画面本文(所有者オブジェクト,先頭位置値,(const uint32_t *)第二値,文字コード);
    case 22: // 画面 容量 照会値: 0=幅値, 1=高さ値. 사용자에게 주소를 노출하지 않는다.
        if (先頭位置値 > 1) return -22;
        if (!基板描画領域()) return -19;
        return 先頭位置値 == 0 ? 基板画面幅() : 基板画面高さ();
    case 32:
        if (先頭位置値 != AF_INET) return -97;
        if(第二値==SOCK_STREAM&&(文字コード==0||文字コード==6))結果=Java流作成();
        else if(第二値==SOCK_DGRAM&&(文字コード==0||文字コード==IPPROTO_UDP))結果=Java通信網ソケット(先頭位置値,第二値,文字コード);
        else return -93;
        if (結果 >= 32 && 結果 < 56) ソケット端点一覧[結果 - 32] = 1;
        return 結果;
    case 33: {
        if (!ソケット通信端点所有者(先頭位置値)) return -9;
        struct pk_sockaddr_in 番地;
        結果 = 番地入力(第二値, 文字コード, &番地); if (結果) return 結果;
        return 先頭位置値>=40?Java流結合(先頭位置値,pk_htonl(番地.sin_addr.s_addr),pk_htons(番地.sin_port)):Java通信網結合(先頭位置値, pk_htonl(番地.sin_addr.s_addr), pk_htons(番地.sin_port));
    }
    case 34: {
        if (!ソケット通信端点所有者(先頭位置値)) return -9;
        if(先頭位置値>=40)return -95;
        if (ファイル入口->データレジスタ[3]) return -95;
        if (文字コード > 512) return -90;
        if (文字コード && !利用者範囲(第二値, 文字コード, 0)) return -14;
        struct pk_sockaddr_in 番地;
        結果 = 番地入力(ファイル入口->データレジスタ[4], ファイル入口->データレジスタ[5], &番地); if (結果) return 結果;
        for (unsigned 序数添字 = 0; 序数添字 < 文字コード; 序数添字++) Java通信網格納(序数添字, ((const unsigned char *)第二値)[序数添字]);
        return Java通信網送信(先頭位置値, pk_htonl(番地.sin_addr.s_addr), pk_htons(番地.sin_port), 文字コード);
    }
    case 35: {
        if (!ソケット通信端点所有者(先頭位置値)) return -9;
        if(先頭位置値>=40)return -95;
        if (ファイル入口->データレジスタ[3]) return -95;
        if (文字コード > 512) return -90;
        if (文字コード && !利用者範囲(第二値, 文字コード, 1)) return -14;
        pk_socklen_t 緩衝域容積 = 0;
        if (ファイル入口->データレジスタ[4]) { 結果 = 番地出力検査(ファイル入口->データレジスタ[4], ファイル入口->データレジスタ[5], &緩衝域容積); if (結果) return 結果; }
        結果 = Java通信網受信処理(先頭位置値, 文字コード); if (結果 < 0) return 結果;
        for (int 序数添字 = 0; 序数添字 < 結果; 序数添字++) ((unsigned char *)第二値)[序数添字] = Java通信網取得(序数添字);
        if (ファイル入口->データレジスタ[4]) 番地出力(ファイル入口->データレジスタ[4], ファイル入口->データレジスタ[5], 緩衝域容積, Java通信網遠隔(先頭位置値), Java通信網通信相手(先頭位置値));
        return 結果;
    }
    case 36: {
        if (!ソケット通信端点所有者(先頭位置値)) return -9;
        pk_socklen_t 緩衝域容積;
        結果 = 番地出力検査(第二値, 文字コード, &緩衝域容積); if (結果) return 結果;
        番地出力(第二値,文字コード,緩衝域容積,先頭位置値>=40?Java流番地(先頭位置値):Java通信網番地(先頭位置値),先頭位置値>=40?Java流ポート(先頭位置値):Java通信網ポート(先頭位置値)); return 0;
    }
    case 37: {
        if(先頭位置値<40||!ソケット通信端点所有者(先頭位置値))return -9;struct pk_sockaddr_in 番地;
        結果=番地入力(第二値,文字コード,&番地);if(結果)return 結果;
        return Java流接続(先頭位置値,pk_htonl(番地.sin_addr.s_addr),pk_htons(番地.sin_port));
    }
    case 38: return 先頭位置値>=40&&ソケット通信端点所有者(先頭位置値)?Java流接続待機(先頭位置値,第二値):-9;
    case 39:
        if(先頭位置値<40||!ソケット通信端点所有者(先頭位置値))return -9;
        if(第二値||文字コード)return -95;結果=Java流受理(先頭位置値);if(結果>=40&&結果<56)ソケット端点一覧[結果-32]=1;return 結果;
    case 40: return 先頭位置値>=40&&ソケット通信端点所有者(先頭位置値)?Java流通信相手(先頭位置値):-9;
    default: return -38; // 判定未対応 기능을 성공으로 가장하지 않음
    }
}
#include "Linux互換性.inc"
static intptr_t システム呼出(利用者枠組 *ファイル入口) {
    通信網調査();
    return Linux呼出規約 ? Linuxシステム呼出し(ファイル入口) : 自前システム呼出し(ファイル入口);
}
static void 復帰中核(利用者枠組 *ファイル入口, int 結果) {
    待機期限停止();
    ファイル入口->データレジスタ[0] = (uint64_t)(int64_t)結果;
    ファイル入口->命令位置 = (uintptr_t)利用者復帰;
    ファイル入口->状況コード = 0x3c5; // EL1h, DAIF masked
}
int 利用者例外(利用者枠組 *ファイル入口, unsigned 割込捕捉) {
    if (!活動中 || (ファイル入口->状況コード & 15) != 0) return 0;
    if (割込捕捉) {
        uint32_t 確認応答値 = 機械レジスタ(割込CPU接続規約 + 0xc), 識別子値 = 確認応答値 & 1023;
        if (識別子値 == 30) { 復帰中核(ファイル入口, 利用者待機期限); 機械レジスタ(割込CPU接続規約 + 0x10) = 確認応答値; return 1; }
        if (識別子値 < 1020) 機械レジスタ(割込CPU接続規約 + 0x10) = 確認応答値;
        return 1;
    }
    uint64_t 例外状況; __asm__ volatile("mrs %0, esr_el1" : "=r"(例外状況));
    if (時計値() >= 期限時間) { 復帰中核(ファイル入口, 利用者待機期限); return 1; }
    unsigned 例外分類 = 例外状況 >> 26;
    if (例外分類 == 0x15 && (例外状況 & 0xffff) == 0) {
        if (Linux呼出規約 ? ファイル入口->データレジスタ[8] == 93 || ファイル入口->データレジスタ[8] == 94 : ファイル入口->データレジスタ[8] == 6) 復帰中核(ファイル入口, (int)(ファイル入口->データレジスタ[0] & 255));
        else {
            intptr_t 結果=システム呼出(ファイル入口);
            if(結果==-4096&&対話式){
                保存済み[所有者オブジェクト].実行状態枠組=*ファイル入口;保存済み[所有者オブジェクト].実行状態枠組.命令位置-=4;
                利用者浮動小数点保存(保存済み[所有者オブジェクト].浮動点状況);復帰中核(ファイル入口,利用者中断済み);
            }else ファイル入口->データレジスタ[0]=(uint64_t)結果;
        }
    } else 復帰中核(ファイル入口, 例外分類 == 0x24 ? 利用者データエラー : 例外分類 == 0x20 ? 利用者実行状態エラー : 利用者無効命令語);
    return 1;
}

// 생성된 const ELF 集合値: 실행은 반드시 プログラム 헤더 검증을 통과해야 한다.
typedef struct { const unsigned char *データ; size_t 容量; unsigned 転送済み値; } 実行項目;
#include "programs.h"
static void *瞬時記録(unsigned 位置添字){return (void *)(0x04000000ul+位置添字*(利用者終端位置-利用者基底));}
static int プログラム終了処理(int 結果){
    利用者累積時間[所有者オブジェクト]+=(uint32_t)基板経過ミリ秒()-利用者実行状態時間[所有者オブジェクト];
    待機期限停止();活動中=0;
    if(結果==利用者中断済み){
        保存済みプロセス *文字列データ=&保存済み[所有者オブジェクト];文字列データ->一時停止済み状況=1;文字列データ->対話式=対話式;文字列データ->Linux呼出規約=Linux呼出規約;文字列データ->ヒープ記憶装置=ヒープ終端位置;文字列データ->引数列個数=転送済み引数個数;
        memcpy(文字列データ->許可一覧表一覧,許可一覧表一覧,sizeof(許可一覧表一覧));memcpy(文字列データ->ファイル一覧,ファイル一覧,sizeof(ファイル一覧));memcpy(文字列データ->ソケット端点一覧,ソケット端点一覧,sizeof(ソケット端点一覧));
        memcpy(文字列データ->引数配列,転送済み引数,sizeof(転送済み引数));memcpy(文字列データ->引数長,転送済み引数長さ,sizeof(転送済み引数長さ));
        for(unsigned 序数添字=0;序数添字<利用者ページ個数;序数添字++)if(許可一覧表一覧[序数添字])memcpy((unsigned char *)瞬時記録(所有者オブジェクト)+序数添字*ページ容量,(void *)(利用者基底+序数添字*ページ容量),ページ容量);
    }else{
        保存済み[所有者オブジェクト].一時停止済み状況=0;画面初期化(所有者オブジェクト);
        for(unsigned 序数添字=0;序数添字<16;序数添字++)if(ファイル一覧[序数添字]>=0)pk_close(ファイル一覧[序数添字]);
        for(unsigned 序数添字=0;序数添字<24;序数添字++)if(ソケット端点一覧[序数添字])ソケット通信端点閉鎖(序数添字+32);
    }
    for(unsigned 序数添字=0;序数添字<利用者ページ個数;序数添字++){ページ一覧[序数添字]=0;許可一覧表一覧[序数添字]=0;}同期表一覧();return 結果;
}
uintptr_t 基板利用者制御(uintptr_t 動作){
    unsigned 位置添字=動作&15;if(位置添字>=4||活動中)return (uint32_t)-22;
    保存済みプロセス *文字列データ=&保存済み[位置添字];
    if(動作>=32){if(文字列データ->一時停止済み状況){for(unsigned 序数添字=0;序数添字<16;序数添字++)if(文字列データ->ファイル一覧[序数添字]>=0)pk_close(文字列データ->ファイル一覧[序数添字]);for(unsigned 序数添字=0;序数添字<24;序数添字++)if(文字列データ->ソケット端点一覧[序数添字])ソケット通信端点閉鎖(序数添字+32);}文字列データ->一時停止済み状況=0;画面初期化(位置添字);return 0;}
    if(動作>=16)return 文字列データ->一時停止済み状況;
    if(!文字列データ->一時停止済み状況)return (uint32_t)-22;
    所有者オブジェクト=位置添字;対話式=文字列データ->対話式;Linux呼出規約=文字列データ->Linux呼出規約;ヒープ終端位置=文字列データ->ヒープ記憶装置;転送済み引数個数=文字列データ->引数列個数;
    memcpy(ファイル一覧,文字列データ->ファイル一覧,sizeof(ファイル一覧));memcpy(ソケット端点一覧,文字列データ->ソケット端点一覧,sizeof(ソケット端点一覧));memcpy(転送済み引数,文字列データ->引数配列,sizeof(転送済み引数));memcpy(転送済み引数長さ,文字列データ->引数長,sizeof(転送済み引数長さ));
    for(unsigned 序数添字=0;序数添字<利用者ページ個数;序数添字++)ページ一覧[序数添字]=(利用者基底+序数添字*ページ容量)|中核ページ;同期表一覧();
    memset((void *)利用者基底,0,利用者終端位置-利用者基底);
    for(unsigned 序数添字=0;序数添字<利用者ページ個数;序数添字++)if(文字列データ->許可一覧表一覧[序数添字])memcpy((void *)(利用者基底+序数添字*ページ容量),(unsigned char *)瞬時記録(位置添字)+序数添字*ページ容量,ページ容量);
    memcpy(許可一覧表一覧,文字列データ->許可一覧表一覧,sizeof(許可一覧表一覧));
    for(unsigned 序数添字=0;序数添字<利用者ページ個数;序数添字++){unsigned データ位置=許可一覧表一覧[序数添字];ページ一覧[序数添字]=データ位置?(利用者基底+序数添字*ページ容量)|(データ位置==3?利用者読取書込:データ位置==5?利用者読取実行:利用者読取専用):0;}
    同期表一覧();__asm__ volatile("ic iallu; dsb sy; isb" ::: "memory");活動中=1;文字列データ->一時停止済み状況=0;待機期限開始処理();
    利用者実行状態時間[所有者オブジェクト]=基板経過ミリ秒();
    return (uint32_t)プログラム終了処理(利用者再開(&文字列データ->実行状態枠組,文字列データ->浮動点状況));
}
static int プログラム起動処理(const unsigned char *データ, size_t 容量, unsigned 転送済み値, int Linux方式, const char *名前) {
    if (活動中) return -16;
    所有者オブジェクト=基板端末(11);if(所有者オブジェクト<0||所有者オブジェクト>3||保存済み[所有者オブジェクト].一時停止済み状況)return -16;対話式=0;
    int 妥当 = ELF妥当性検査(データ, 容量, Linux方式); if (妥当) return 妥当;
    Linux呼出規約 = Linux方式;
    unsigned 名前添字=0;
    while (*名前 && 名前添字<31) 利用者命令名前[所有者オブジェクト][名前添字++]=(unsigned char)*名前++;
    if (転送済み引数個数 && 転送済み引数長さ[0]) {
        if (名前添字) 利用者命令名前[所有者オブジェクト][名前添字++]=' ';
        for (unsigned 位置添字=0; 位置添字<転送済み引数長さ[0]; 位置添字++) 利用者命令名前[所有者オブジェクト][名前添字++]=転送済み引数[0][位置添字];
    }
    利用者命令名前[所有者オブジェクト][名前添字]=0; 利用者番号[所有者オブジェクト]=次回利用者番号++;
    if (次回利用者番号>0x7fffffffu) 次回利用者番号=10;
    利用者開始処理時間[所有者オブジェクト]=基板経過ミリ秒(); 利用者累積時間[所有者オブジェクト]=0;
    for (unsigned 序数添字 = 0; 序数添字 < 利用者ページ個数; 序数添字++) ページ一覧[序数添字] = (利用者基底 + 序数添字 * ページ容量) | 中核ページ;
    同期表一覧();
    memset((void *)利用者基底, 0, 利用者終端位置 - 利用者基底);
    memset(許可一覧表一覧, 0, sizeof(許可一覧表一覧));
    ELFヘッダー 実行形式ヘッダー; memcpy(&実行形式ヘッダー, データ, sizeof(実行形式ヘッダー));
    for (unsigned 序数添字 = 0; 序数添字 < 実行形式ヘッダー.プログラムヘッダー個数; 序数添字++) {
        ELFプログラム データ位置; memcpy(&データ位置, データ + 実行形式ヘッダー.プログラムヘッダー変位量 + 序数添字 * sizeof(データ位置), sizeof(データ位置));
        if (データ位置.型分類 != 1 || !データ位置.メモリ容量) continue;
        if (データ位置.ファイル領域容量) memcpy((void *)(uintptr_t)データ位置.番地, データ + データ位置.変位量値, データ位置.ファイル領域容量);
        for (uintptr_t 現在位置 = データ位置.番地 & ~(ページ容量 - 1); 現在位置 < データ位置.番地 + データ位置.メモリ容量; 現在位置 += ページ容量) {
            許可一覧表一覧[(現在位置 - 利用者基底) / ページ容量] = (データ位置.構成設定ビット列 & 2) ? 3 : ((データ位置.構成設定ビット列 & 1) ? 5 : 1);
        }
    }
    for (uintptr_t 現在位置 = 利用者スタック番地; 現在位置 < 利用者終端位置; 現在位置 += ページ容量) 許可一覧表一覧[(現在位置 - 利用者基底) / ページ容量] = 3;
    uintptr_t 初期スタック = Linux方式 ? Linux開始処理スタック(実行形式ヘッダー.入口点) : 利用者終端位置;
    for (unsigned 序数添字 = 0; 序数添字 < 利用者ページ個数; 序数添字++) {
        unsigned アクセス許可一覧表 = 許可一覧表一覧[序数添字];
        ページ一覧[序数添字] = アクセス許可一覧表 ? (利用者基底 + 序数添字 * ページ容量) | (アクセス許可一覧表 == 3 ? 利用者読取書込 : アクセス許可一覧表 == 5 ? 利用者読取実行 : 利用者読取専用) : 0;
    }
    同期表一覧();
    __asm__ volatile("ic iallu; dsb sy; isb" ::: "memory");
    for (unsigned 序数添字 = 0; 序数添字 < 16; 序数添字++) ファイル一覧[序数添字] = -1;
    memset(ソケット端点一覧, 0, sizeof(ソケット端点一覧));
    ヒープ終端位置 = 利用者イメージ終端位置;
    活動中 = 1; 待機期限開始処理();
    利用者実行状態時間[所有者オブジェクト]=基板経過ミリ秒();
    int 結果 = 利用者入場(実行形式ヘッダー.入口点, 初期スタック, 転送済み値);
    return プログラム終了処理(結果);
}
uintptr_t 基板利用者起動処理(uintptr_t 検索添字) {
    if (検索添字 >= sizeof(実行形式登録項目一覧) / sizeof(実行形式登録項目一覧[0])) return (uint32_t)-22;
    const char *名前=検索添字==10?"javac":検索添字==11?"java":検索添字==12?"python":検索添字==13?"vi":検索添字==14?"jar":検索添字==15?"cc":検索添字==16?"jaot":"ELF";
    return (uint32_t)プログラム起動処理(実行形式登録項目一覧[検索添字].データ, 実行形式登録項目一覧[検索添字].容量, 実行形式登録項目一覧[検索添字].転送済み値, 0, 名前);
}
static uintptr_t ファイル実行(int Linux方式) {
    static unsigned char イメージ[16384];
    if (活動中 || !転送済み引数個数) return (uint32_t)-22;
    int ファイル取扱い = pk_open((const char *)転送済み引数[0], 専用値読取, 0);
    if (ファイル取扱い < 0) return (uint32_t)-エラー番号;
    int 容量 = pk_size(ファイル取扱い);
    if (容量 < 0 || (unsigned)容量 > sizeof(イメージ)) { pk_close(ファイル取扱い); return (uint32_t)-27; }
    int 受信済み個数 = pk_read(ファイル取扱い, イメージ, 容量); pk_close(ファイル取扱い);
    if (受信済み個数 != 容量) return (uint32_t)-5;
    return (uint32_t)プログラム起動処理(イメージ, 容量, 0, Linux方式, "");
}
uintptr_t 基板利用者ファイル(void) { return ファイル実行(0); }
uintptr_t 基板利用者Linuxファイル(void) { return ファイル実行(1); }
uintptr_t 基板利用者妥当性検査(void) {
    for (unsigned 序数添字 = 0; 序数添字 < sizeof(無効実行形式一覧) / sizeof(無効実行形式一覧[0]); 序数添字++)
        if (利用者妥当性検査ELF(無効実行形式一覧[序数添字].データ, 無効実行形式一覧[序数添字].容量) != 利用者実行形式エラー) return 序数添字 + 1;
    return 0;
}

extern __typeof__(利用者システム初期化処理) user_system_init __attribute__((alias("利用者システム初期化処理")));
extern __typeof__(利用者例外) user_exception __attribute__((alias("利用者例外")));
extern __typeof__(利用者妥当性検査ELF) user_validate_elf __attribute__((alias("利用者妥当性検査ELF")));
extern __typeof__(基板利用者Linuxファイル) board_user_linux_file __attribute__((alias("基板利用者Linuxファイル")));
extern __typeof__(基板利用者ファイル) board_user_file __attribute__((alias("基板利用者ファイル")));
extern __typeof__(基板利用者制御) board_user_control __attribute__((alias("基板利用者制御")));
extern __typeof__(基板利用者妥当性検査) board_user_validate __attribute__((alias("基板利用者妥当性検査")));
extern __typeof__(基板利用者起動処理) board_user_run __attribute__((alias("基板利用者起動処理")));
extern __typeof__(基板呼出引数バイト) board_args_byte __attribute__((alias("基板呼出引数バイト")));
extern __typeof__(基板呼出引数開始点) board_args_begin __attribute__((alias("基板呼出引数開始点")));
