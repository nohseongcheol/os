#include "../命名/機械連結名前一覧.h"
#include "画面情報.h"
#include <stdint.h>
#include <stddef.h>
#include "利用者.h"
#include "../通信網/通信網.h"
typedef uintptr_t 機械語;
#define 機械レジスタ(先頭位置値) (*(volatile uint32_t *)(uintptr_t)(先頭位置値))
#define 直列装置 0xfe201000u
#define 一般用途入出力 0xfe200000u
#define 受信箱番地 0xfe00b880u
static inline void 記憶障壁(void) { __asm__ volatile("dsb sy" ::: "memory"); }
static uint64_t 時計個数(void) { uint64_t 一時データ; __asm__ volatile("mrs %0, cntpct_el0" : "=r"(一時データ)); return 一時データ; }
static uint64_t 周波数;
static volatile uint32_t 受信箱データ[64] __attribute__((aligned(16)));
static unsigned 画面準備済み;
static uint32_t ARM記憶キビバイト単位;

void *メモリを指定値で埋める(void *書込先, int 埋める値, size_t バイト数) {
    for (size_t バイト位置 = 0; バイト位置 < バイト数; ++バイト位置) {
        ((unsigned char *)書込先)[バイト位置] = (unsigned char)埋める値;
    }
    return 書込先;
}
void *メモリのバイト列を複写する(void *書込先, const void *読取元, size_t バイト数) {
    for (size_t バイト位置 = 0; バイト位置 < バイト数; ++バイト位置) {
        ((unsigned char *)書込先)[バイト位置] = ((const unsigned char *)読取元)[バイト位置];
    }
    return 書込先;
}

static int 受信箱(void) {
    uint32_t 要求 = (uint32_t)(uintptr_t)受信箱データ | 8;
    uint64_t 起動処理 = 時計個数();
    記憶障壁();
    while (機械レジスタ(受信箱番地 + 0x38) & 0x80000000u)
        if (時計個数() - 起動処理 > 周波数) return 0;
    機械レジスタ(受信箱番地 + 0x20) = 要求;
    for (;;) {
        if (!(機械レジスタ(受信箱番地 + 0x18) & 0x40000000u)) {
            uint32_t 返答 = 機械レジスタ(受信箱番地);
            if (返答 == 要求) { 記憶障壁(); return 受信箱データ[1] == 0x80000000u; }
        }
        if (時計個数() - 起動処理 > 周波数) return 0;
    }
}

extern int32_t Java対話器出力(int32_t, int32_t), Java対話器入力(void);
extern void 端末バイト(unsigned);
extern int 端末未処理(void);
extern void 端末ポインタ(unsigned,int,int),端末操作キー(unsigned);
extern void 端末入力方式(unsigned);
#include "../遠隔値/遠隔値.h"
static int ストリーム群;
static unsigned UART前回;
機械語 基板ストリーム群(機械語 判定使用済み) { ストリーム群=判定使用済み!=0; return 0; }
機械語 基板チャネル(機械語 チャネル, 機械語 文字コード) {
    if(ストリーム群 && Java対話器出力((int32_t)チャネル,(int32_t)(文字コード&255))) return 0;
    端末バイト(文字コード&255);
    遠隔出力(文字コード&255);
    if ((文字コード&255)==10 && UART前回!=13) {
        while (機械レジスタ(直列装置 + 0x18) & 0x20) __asm__ volatile("yield");
        機械レジスタ(直列装置)=13;
    }
    UART前回=文字コード&255;
    while (機械レジスタ(直列装置 + 0x18) & 0x20) __asm__ volatile("yield");
    機械レジスタ(直列装置) = (uint32_t)文字コード & 255;
    return 0;
}
機械語 基板文字出力(機械語 文字コード) { return 基板チャネル(1,文字コード); }
機械語 基板生文字取得(void) {
    int 遠隔文字=遠隔入力();if(遠隔文字>=0)return 遠隔文字;
    if (機械レジスタ(直列装置 + 0x18) & 0x10) return (uint32_t)-1;
    uint32_t 値 = 機械レジスタ(直列装置);
    if (値 & 0xf00) { 機械レジスタ(直列装置 + 4) = 0; return (uint32_t)-1; }
    return 値 & 255;
}
機械語 基板文字取得(void) {
    通信網調査();
    static unsigned 入力側パケット,使用済み容積; static unsigned char パケットデータ[6];
    if(端末未処理())return (uint32_t)-4096;
    if(ストリーム群){int32_t 文字コード=Java対話器入力();if(文字コード!=-3)return (uint32_t)文字コード;}
    for(;;){
        int 文字コード=(int32_t)基板生文字取得();if(文字コード<0)return (uint32_t)文字コード;
        if(!入力側パケット){if(文字コード!=30)return 文字コード;入力側パケット=1;使用済み容積=0;continue;}
        パケットデータ[使用済み容積++]=文字コード;if(使用済み容積<6)continue;入力側パケット=0;
        if(パケットデータ[0]==1)端末ポインタ(パケットデータ[1],パケットデータ[2]+パケットデータ[3]*256,パケットデータ[4]+パケットデータ[5]*256);
        if(パケットデータ[0]==2)端末操作キー(パケットデータ[1]);
        if(パケットデータ[0]==3)端末入力方式(パケットデータ[1]);
        if(端末未処理())return (uint32_t)-4096;
    }
}
機械語 基板経過ミリ秒(void) { return (uint32_t)(時計個数() / (周波数 / 1000)); }
機械語 基板現行例外水準(void) { uint64_t 一時データ; __asm__ volatile("mrs %0, CurrentEL" : "=r"(一時データ)); return 一時データ >> 2; }
static void 行出力UART(const char *文字列データ) { while (*文字列データ) 基板文字出力((unsigned char)*文字列データ++); }
static void 十六進UART(機械語 項目個数) { const char *十六進数桁数 = "0123456789abcdef"; for (int 文字列データ = 60; 文字列データ >= 0; 文字列データ -= 4) 基板文字出力(十六進数桁数[(項目個数 >> 文字列データ) & 15]); }
機械語 基板停止(機械語 状況値) {
    行出力UART("\r\nHALTED "); 十六進UART(状況値); 行出力UART("\r\n");
    for (;;) __asm__ volatile("wfe");
}
void 中核致命停止(const char *原因値) __attribute__((noreturn));
void 中核致命停止(const char *原因値) { 行出力UART("\r\nPANIC: "); 行出力UART(原因値); 基板停止(1); __builtin_unreachable(); }
void 基板例外(機械語 例外状況, 機械語 命令位置, 機械語 無効番地) {
    行出力UART("\r\nEXCEPTION ESR="); 十六進UART(例外状況);
    行出力UART(" PC="); 十六進UART(命令位置); 行出力UART(" FAR="); 十六進UART(無効番地);
    基板停止(2);
}
int 基板物理機器(void) {
    /* QEMU의 GET_BOARD_SERIAL은 미구현(0). 존재하지 않는 GENET MMIO를 읽지 않는다. */
    受信箱データ[0]=32;受信箱データ[1]=0;受信箱データ[2]=0x10004;受信箱データ[3]=8;受信箱データ[4]=0;
    受信箱データ[5]=受信箱データ[6]=受信箱データ[7]=0;
    return 受信箱()&&受信箱データ[4]==0x80000008u&&(受信箱データ[5]||受信箱データ[6]);
}
int 基板機械番地(unsigned char *番地) {
    受信箱データ[0]=32;受信箱データ[1]=0;受信箱データ[2]=0x10003;受信箱データ[3]=8;受信箱データ[4]=0;
    受信箱データ[5]=受信箱データ[6]=受信箱データ[7]=0;
    if(!受信箱()||(受信箱データ[4]&0x80000000u)==0||(受信箱データ[4]&0xffff)!=6)return 0;
    const unsigned char *データ=(const unsigned char*)&受信箱データ[5];unsigned 総和値=0;
    for(unsigned 序数添字=0;序数添字<6;序数添字++){番地[序数添字]=データ[序数添字];総和値|=データ[序数添字];}return 総和値&&!(番地[0]&1);
}
void 基板初期化処理(void) {
    __asm__ volatile("mrs %0, cntfrq_el0" : "=r"(周波数));
    機械レジスタ(直列装置 + 0x30) = 0;
    // GPIO14/15 ALT0: PL011 UART0, Pi4 전용 pull 레지스터.
    機械レジスタ(一般用途入出力 + 4) = (機械レジスタ(一般用途入出力 + 4) & ~((7u << 12) | (7u << 15))) | (4u << 12) | (4u << 15);
    機械レジスタ(一般用途入出力 + 0xe4) &= ~((3u << 28) | (3u << 30));
    // 펌웨어의 UART 시계를 고정한다. 失敗値 시 config.txt의 48MHz를 사용한다.
    受信箱データ[0] = 36; 受信箱データ[1] = 0; 受信箱データ[2] = 0x38002; 受信箱データ[3] = 12;
    受信箱データ[4] = 0; 受信箱データ[5] = 2; 受信箱データ[6] = 48000000; 受信箱データ[7] = 0; 受信箱データ[8] = 0;
    int 時計正常稼働 = 受信箱();
    uint32_t 速度値 = 時計正常稼働 && 受信箱データ[6] >= 1843200 ? 受信箱データ[6] : 48000000;
    受信箱データ[0]=32; 受信箱データ[1]=0; 受信箱データ[2]=0x10005; 受信箱データ[3]=8; 受信箱データ[4]=0;
    受信箱データ[5]=受信箱データ[6]=受信箱データ[7]=0;
    if (受信箱() && 受信箱データ[4]==0x80000008u) ARM記憶キビバイト単位=受信箱データ[6]/1024;
    uint32_t 除数64 = (uint32_t)(((uint64_t)速度値 * 4 + 57600) / 115200);
    機械レジスタ(直列装置 + 0x44) = 0x7ff;
    機械レジスタ(直列装置 + 0x24) = 除数64 / 64;
    機械レジスタ(直列装置 + 0x28) = 除数64 % 64;
    機械レジスタ(直列装置 + 0x2c) = (3u << 5) | (1u << 4);
    機械レジスタ(直列装置 + 0x38) = 0;
    機械レジスタ(直列装置 + 0x30) = 0x301;
    記憶障壁();
    行出力UART("JKOROS AARCH64 BARE METAL\r\n");
    利用者システム初期化処理();
    通信網用意();
}
機械語 基板FTP(機械語 動作) { return (uint32_t)ファイル転送制御((int)動作); }
機械語 基板通信網状態(機械語 入口値, 機械語 番号) { return 通信網状態読取(入口値, 番号); }
機械語 基板通信網設定値(機械語 動作, 機械語 番地, 機械語 マスク値, 機械語 中継門値) { return (uint32_t)通信網構成(動作, 番地, マスク値, 中継門値); }
機械語 基板送信応答(機械語 番地, 機械語 順序値) { return (uint32_t)応答試験開始処理(番地, 順序値); }
機械語 基板読取応答(機械語 入口値) { return (uint32_t)応答試験読取(入口値); }
機械語 基板電源停止側(void) {
    ファイル転送制御(0);
    for (unsigned 番号=0; 番号<32; 番号++) 通信網閉鎖(番号);
    for (unsigned 番号=0; 番号<4; 番号++) 基板利用者制御(32+番号);
    __asm__ volatile("msr daifset, #15; dsb sy" ::: "memory");
    行出力UART("\r\nPOWER OFF\r\n");
    while (機械レジスタ(直列装置+0x18)&8) __asm__ volatile("yield");
    /* BCM power manager: firmware halt partition, then watchdog reset. */
    機械レジスタ(0xfe100020ul)=0x5a000000u | (機械レジスタ(0xfe100020ul)&~0xfffu) | 0x555;
    機械レジスタ(0xfe100024ul)=0x5a000000u | 10;
    機械レジスタ(0xfe10001cul)=0x5a000000u | (機械レジスタ(0xfe10001cul)&~0x30u) | 0x20;
    記憶障壁();
    for (;;) __asm__ volatile("wfe");
}

機械語 基板描画領域(void) {
    if (画面準備済み) return 1;
    /* QEMU xres/yres 또는 Pi 펌웨어의 HDMI 설정에서 現在項目 크기를 읽는다. */
    const uint32_t 照会値[] = {8 * 4, 0, 0x40003, 8, 0, 0, 0, 0};
    uint32_t 要求済み幅 = 640, 要求済み高さ = 480;
    for (size_t 序数添字 = 0; 序数添字 < sizeof(照会値)/4; 序数添字++) 受信箱データ[序数添字] = 照会値[序数添字];
    if (受信箱() && 受信箱データ[4] == 0x80000008u &&
        受信箱データ[5] >= 640 && 受信箱データ[5] <= 1920 &&
        受信箱データ[6] >= 480 && 受信箱データ[6] <= 1080) {
        要求済み幅 = 受信箱データ[5]; 要求済み高さ = 受信箱データ[6];
    }
    const uint32_t 要求[] = {
        35 * 4, 0,
        0x48003, 8, 0, 要求済み幅, 要求済み高さ,
        0x48004, 8, 0, 要求済み幅, 要求済み高さ,
        0x48005, 4, 0, 32,
        0x48006, 4, 0, 1,
        0x48009, 8, 0, 0, 0,
        0x40001, 8, 0, 4096, 0,
        0x40008, 4, 0, 0,
        0
    };
    for (size_t 序数添字 = 0; 序数添字 < sizeof(要求)/4; 序数添字++) 受信箱データ[序数添字] = 要求[序数添字];
    // 上端値 메시지의 実際データ 길이를 使用値: 태그 入口追記 시 長さ 불일치를 방지한다.
    受信箱データ[0] = sizeof(要求);
    if (!受信箱()) return 0;
    const unsigned 応答列[] = {4, 9, 14, 18, 22, 27, 32};
    const unsigned 応答長さ[] = {8, 8, 4, 4, 8, 8, 4};
    for (unsigned 序数添字 = 0; 序数添字 < sizeof(応答列)/sizeof(応答列[0]); 序数添字++)
        if (受信箱データ[応答列[序数添字]] != (0x80000000u | 応答長さ[序数添字])) return 0;
    uint32_t 背景値 = 受信箱データ[28] & 0x3fffffffu;
    uint32_t 容量 = 受信箱データ[29];
    uint32_t 受信済み幅 = 受信箱データ[5], 受信済み高さ = 受信箱データ[6], 受信済み行間隔 = 受信箱データ[33];
    if (受信箱データ[15] != 32 || 受信箱データ[19] != 1 ||
        受信済み幅 < 640 || 受信済み幅 > 1920 || 受信済み高さ < 480 || 受信済み高さ > 1080 ||
        受信箱データ[10] < 受信済み幅 || 受信箱データ[11] < 受信済み高さ || 受信箱データ[23] || 受信箱データ[24] ||
        !背景値 || 背景値 < 0x1000000 || (背景値 & 3) || 受信済み行間隔 < 受信済み幅 * 4 || (受信済み行間隔 & 3) ||
        (uint64_t)受信済み行間隔 * 受信済み高さ > 容量 || (uint64_t)背景値 + 容量 > 0x40000000u)
        return 0;
    基板用意描画中((volatile uint32_t *)(uintptr_t)背景値, 受信済み幅, 受信済み高さ, 受信済み行間隔);
    画面準備済み = 1;
    return 1;
}

// 단일 코어의 협력식 スレッド値. MMU 격리, 선점, pthread ABI는 아직 없다.
typedef struct { uint64_t 保存済み[13]; } 文脈;
static 文脈 文脈一覧[3];
static unsigned char スタック群[2][65536] __attribute__((aligned(16)));
static int 判定稼働状態[3] = {1, 0, 0};
static int 現在作業;
extern void 文脈切替(文脈 *, 文脈 *);
extern void Java作業(int32_t);
機械語 基板実行権譲渡(void) {
    通信網調査();
    int 前回項目 = 現在作業, 次回項目 = (前回項目 + 1) % 3;
    while (次回項目 != 前回項目 && !判定稼働状態[次回項目]) 次回項目 = (次回項目 + 1) % 3;
    if (次回項目 != 前回項目) {
        for (unsigned 序数添字 = 0; 序数添字 < 2; 序数添字++)
            if (判定稼働状態[序数添字 + 1] && *(uint64_t *)スタック群[序数添字] != 0x6b6f726f7373746bull)
                中核致命停止("task stack guard");
        現在作業 = 次回項目;
        文脈切替(&文脈一覧[前回項目], &文脈一覧[次回項目]);
    }
    return 0;
}
static void 作業起動手順(void) {
    Java作業(現在作業);
    判定稼働状態[現在作業] = 0;
    基板実行権譲渡();
    中核致命停止("finished task resumed");
}
機械語 基板作業作成(機械語 識別子値) {
    if (識別子値 < 1 || 識別子値 > 2 || 判定稼働状態[識別子値]) return (uint32_t)-1;
    メモリを指定値で埋める(&文脈一覧[識別子値], 0, sizeof(文脈));
    *(uint64_t *)スタック群[識別子値 - 1] = 0x6b6f726f7373746bull;
    文脈一覧[識別子値].保存済み[11] = (uintptr_t)作業起動手順;
    文脈一覧[識別子値].保存済み[12] = (uintptr_t)(スタック群[識別子値 - 1] + sizeof(スタック群[0]));
    判定稼働状態[識別子値] = 1;
    return 0;
}
機械語 基板作業状況(機械語 識別子値) { return 識別子値 < 3 ? 判定稼働状態[識別子値] : (uint32_t)-1; }
extern 機械語 事前翻訳記憶検索(機械語);
extern uint32_t 利用者状況読取(unsigned, unsigned);
extern unsigned char スタック上端[];
機械語 基板照会システム(機械語 入口値, 機械語 番号) {
    if (入口値==0) return ARM記憶キビバイト単位;
    if (入口値==1) return ((uintptr_t)スタック上端-0x80000+1023)/1024;
    if (入口値==2 || 入口値==3) return 事前翻訳記憶検索(入口値==3);
    if (入口値==4) return 画面準備済み ? (基板画面幅()*基板画面高さ()*4+1023)/1024 : 0;
    if (入口値==5) return 80*1024; /* 命令実行 番地領域 16 MiB + 네 세션 値保持 番地領域. */
    if (入口値>=20) return 利用者状況読取(入口値-20, 番号);
    return 0;
}
int *pk_errno_location(void) { static int エラー一覧[3]; return &エラー一覧[現在作業]; }

extern __typeof__(中核致命停止) kernel_panic __attribute__((alias("中核致命停止")));
extern __typeof__(基板FTP) board_ftp __attribute__((alias("基板FTP")));
extern __typeof__(基板ストリーム群) board_streams __attribute__((alias("基板ストリーム群")));
extern __typeof__(基板チャネル) board_channel __attribute__((alias("基板チャネル")));
extern __typeof__(基板作業作成) board_task_create __attribute__((alias("基板作業作成")));
extern __typeof__(基板作業状況) board_task_state __attribute__((alias("基板作業状況")));
extern __typeof__(基板例外) board_exception __attribute__((alias("基板例外")));
extern __typeof__(基板停止) board_stop __attribute__((alias("基板停止")));
extern __typeof__(基板初期化処理) board_init __attribute__((alias("基板初期化処理")));
extern __typeof__(基板実行権譲渡) board_yield __attribute__((alias("基板実行権譲渡")));
extern __typeof__(基板描画領域) board_framebuffer __attribute__((alias("基板描画領域")));
extern __typeof__(基板文字出力) board_putc __attribute__((alias("基板文字出力")));
extern __typeof__(基板文字取得) board_getc __attribute__((alias("基板文字取得")));
extern __typeof__(基板現行例外水準) board_el __attribute__((alias("基板現行例外水準")));
extern __typeof__(基板生文字取得) board_raw_getc __attribute__((alias("基板生文字取得")));
extern __typeof__(基板経過ミリ秒) board_millis __attribute__((alias("基板経過ミリ秒")));
extern __typeof__(メモリを指定値で埋める) memset __attribute__((alias("メモリを指定値で埋める")));
extern __typeof__(メモリのバイト列を複写する) memcpy __attribute__((alias("メモリのバイト列を複写する")));
