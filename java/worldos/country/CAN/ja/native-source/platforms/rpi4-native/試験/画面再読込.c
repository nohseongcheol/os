#include "../命名/機械連結名前一覧.h"
#include "../機械/画面情報.h"
#include <assert.h>
#include <stdint.h>
#include <stdio.h>
#include <string.h>
#include <time.h>
#include <stdlib.h>
void 中核致命停止(const char *説明){fputs(説明,stderr);abort();}
extern uintptr_t 基板端末(uintptr_t),基板画素(uintptr_t,uintptr_t,uintptr_t);
extern void 端末ポインタ(unsigned,int,int),端末バイト(unsigned);
extern int 画面呼出(int,unsigned,int,int,int,int,int);
static uint32_t 画面[1080][1936],比較状態イメージ[1080][1936];
uintptr_t 基板描画領域(void){return 1;}
static void 全量比較(void){
    基板ポインタ(0,0,0);memcpy(比較状態イメージ,画面,sizeof(画面));
    uint64_t 前回項目=基板描画中個数();基板端末(3);
    assert(memcmp(比較状態イメージ,画面,sizeof(画面))==0);
    assert(基板描画中個数()==前回項目); /* 같은 화면을 再試行処理値 그려도 値表示 메모리에 쓰지 않는다. */
}
static void 本文書込(const char *文){while(*文)端末バイト((unsigned char)*文++);}
int main(void){
    基板用意描画中(&画面[0][0],1920,1080,sizeof(画面[0]));
    基板端末(300);本文書込("先頭位置項目 창의 한글 データ\n");
    for(int 番号=1;番号<4;番号++){基板端末(1);基板端末(100+番号);本文書込("겹친 창의 한글 データ\n\033[41m색칠한 空白読飛ばし     \033[0m\n");}
    全量比較();
    int 水平位置=60,垂直位置=102,幅跨域=568,高さ値=360;
    uint64_t 移動履歴記録=0;double 移動量時間=0;
    for(int 列順値=0;列順値<80;列順値++){
        端末ポインタ(1,水平位置+100,垂直位置+15);
        int 新規水平位置=80+(列順値*37)%850,新規垂直位置=50+(列順値*13)%450;
        基板画素(1900,1050,0x123456); /* 再読込 領域値 밖의 利用者 描画 */
        uint64_t 前回項目=基板描画中個数();clock_t 起動処理=clock();
        端末ポインタ(1,新規水平位置+100,新規垂直位置+15);
        移動量時間+=(double)(clock()-起動処理)/CLOCKS_PER_SEC;
        移動履歴記録+=基板描画中個数()-前回項目;
        assert(基板描画中個数()-前回項目<=2u*幅跨域*高さ値);
        assert(画面[1050][1900]==0x123456);
        基板画素(1900,1050,0x302018);
        端末ポインタ(0,新規水平位置+100,新規垂直位置+15);水平位置=新規水平位置;垂直位置=新規垂直位置;
        全量比較();
    }
    for(int 列順値=0;列順値<40;列順値++){
        int 新規幅=360+(列順値*29)%700,新規高さ=216+(列順値*17)%350;
        if(新規幅>1920-水平位置)新規幅=1920-水平位置;if(新規高さ>1080-垂直位置)新規高さ=1080-垂直位置;
        端末ポインタ(1,水平位置+幅跨域-4,垂直位置+高さ値-4);
        端末ポインタ(1,水平位置+新規幅-4,垂直位置+新規高さ-4);
        uint64_t 前回項目=基板描画中個数();
        端末ポインタ(1,水平位置+新規幅-4,垂直位置+新規高さ-4);
        assert(基板描画中個数()==前回項目); /* 같은 좌표의 중복 イベント */
        端末ポインタ(0,水平位置+新規幅-4,垂直位置+新規高さ-4);幅跨域=新規幅;高さ値=新規高さ;
        全量比較();
    }
    /* 切抜き済み値 범위와 実際データ 行 간격을 지킨다. */
    for(int 行=0;行<1080;行++)for(int 槽入口=1920;槽入口<1936;槽入口++)assert(画面[行][槽入口]==0);
    assert(!基板開始処理描画中(0,0,1920,33));
    printf("PASS: 80 moves, 40 resizes, 4 overlapping windows; %.3f ms/move; %llu framebuffer writes/move\n",移動量時間*1000/80,(unsigned long long)(移動履歴記録/80));
    return 0;
}

extern __typeof__(中核致命停止) kernel_panic __attribute__((alias("中核致命停止")));
extern __typeof__(基板描画領域) board_framebuffer __attribute__((alias("基板描画領域")));
