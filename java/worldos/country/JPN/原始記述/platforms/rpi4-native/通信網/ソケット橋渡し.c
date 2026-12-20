#include "../命名/機械連結名前一覧.h"
/* Preserve the deterministic Java loopback endpoints; route external IPv4 to lwIP. */
#include "通信網.h"
extern int32_t Java折返し網ソケット(int32_t,int32_t,int32_t), Java折返し網結合(int32_t,int32_t,int32_t);
extern int32_t Java折返し網送信(int32_t,int32_t,int32_t,int32_t), Java折返し網受信処理(int32_t,int32_t);
extern int32_t Java折返し網ポート(int32_t), Java折返し網番地(int32_t), Java折返し網通信相手(int32_t), Java折返し網閉鎖(int32_t);
extern int32_t Java通信網格納(int32_t,int32_t),Java通信網取得(int32_t);
extern int32_t Java折返し流作成(void),Java折返し流結合(int32_t,int32_t,int32_t),Java折返し流接続待機(int32_t,int32_t);
extern int32_t Java折返し流接続(int32_t,int32_t,int32_t),Java折返し流受理(int32_t),Java折返し流読取(int32_t,int32_t),Java折返し流書込(int32_t,int32_t);
extern int32_t Java折返し流ポート(int32_t),Java折返し流通信相手(int32_t),Java折返し流閉鎖(int32_t);
static int 外部[24];
static int 任意番地[24], 二重待受器[24], UDP外部通信相手[8], 割当済み番地[8];
static int 外部番号(int ファイル取扱い) { return ファイル取扱い>=32 && ファイル取扱い<56 ? 外部[ファイル取扱い-32]-1 : -1; }
static int 貼付け本文(int ファイル取扱い,int 型分類) {
    if(ファイル取扱い<32||ファイル取扱い>=56)return -9;int 前回項目=外部番号(ファイル取扱い);if(前回項目>=0)return 前回項目;
    int 項目個数=ソケット通信端点作成(型分類);if(項目個数>=0)外部[ファイル取扱い-32]=項目個数+1;return 項目個数;
}
int32_t Java通信網ソケット(int32_t 先頭位置値,int32_t 第二値,int32_t 文字コード){return Java折返し網ソケット(先頭位置値,第二値,文字コード);}
int32_t Java通信網結合(int32_t ファイル取扱い,int32_t インターネット番地,int32_t ポート番号){
    if(インターネット番地==0x7f000001)return Java折返し網結合(ファイル取扱い,インターネット番地,ポート番号);
    if(インターネット番地!=0&&インターネット番地!=通信網状態読取(0,0))return -99;
    int 返却済み値=Java折返し網結合(ファイル取扱い,0,ポート番号);if(返却済み値<0)return 返却済み値;
    int 項目個数=貼付け本文(ファイル取扱い,2);if(項目個数<0)return 項目個数;返却済み値=網結合(項目個数,通信網状態読取(0,0),Java折返し網ポート(ファイル取扱い));if(!返却済み値)割当済み番地[ファイル取扱い-32]=インターネット番地;return 返却済み値;
}
int32_t Java通信網送信(int32_t ファイル取扱い,int32_t インターネット番地,int32_t ポート番号,int32_t 容量){
    if(インターネット番地==0x7f000001)return Java折返し網送信(ファイル取扱い,インターネット番地,ポート番号,容量);
    if(容量<0||容量>512)return -90;if(ポート番号<1||ポート番号>65535)return -22;
    if(Java折返し網ポート(ファイル取扱い)<0)return -9;
    if(Java折返し網番地(ファイル取扱い)==0x7f000001)return -101;
    int 項目個数=外部番号(ファイル取扱い);if(項目個数<0){int 返却済み値=0;if(Java折返し網ポート(ファイル取扱い)==0)返却済み値=Java折返し網結合(ファイル取扱い,0,0);if(返却済み値<0)return 返却済み値;項目個数=貼付け本文(ファイル取扱い,2);if(項目個数<0)return 項目個数;返却済み値=網結合(項目個数,通信網状態読取(0,0),Java折返し網ポート(ファイル取扱い));if(返却済み値<0)return 返却済み値;}
    unsigned char データ[512];for(int 序数添字=0;序数添字<容量;序数添字++)データ[序数添字]=Java通信網取得(序数添字);return データグラム送信(項目個数,データ,容量,インターネット番地,ポート番号);
}
int32_t Java通信網受信処理(int32_t ファイル取扱い,int32_t 容量){
    int 項目個数=外部番号(ファイル取扱い);if(項目個数<0)return Java折返し網受信処理(ファイル取扱い,容量);if(容量<0||容量>512)return -22;
    int 局所=Java折返し網受信処理(ファイル取扱い,容量);if(局所!=-11){UDP外部通信相手[ファイル取扱い-32]=0;return 局所;}
    unsigned char データ[512];int 返却済み値=データグラム受取(項目個数,データ,容量);if(返却済み値>=0)UDP外部通信相手[ファイル取扱い-32]=1;for(int 序数添字=0;序数添字<返却済み値;序数添字++)Java通信網格納(序数添字,データ[序数添字]);return 返却済み値;
}
int32_t Java通信網ポート(int32_t ファイル取扱い){int 項目個数=外部番号(ファイル取扱い);return 項目個数<0?Java折返し網ポート(ファイル取扱い):(int32_t)通信網ポート番号(項目個数);}
int32_t Java通信網番地(int32_t ファイル取扱い){return 外部番号(ファイル取扱い)<0?Java折返し網番地(ファイル取扱い):割当済み番地[ファイル取扱い-32];}
int32_t Java通信網通信相手(int32_t ファイル取扱い){int 項目個数=外部番号(ファイル取扱い);return 項目個数<0||!UDP外部通信相手[ファイル取扱い-32]?Java折返し網通信相手(ファイル取扱い):(int32_t)通信相手ポート番号(項目個数);}
int32_t Java通信網遠隔(int32_t ファイル取扱い){int 項目個数=外部番号(ファイル取扱い);return 項目個数<0||!UDP外部通信相手[ファイル取扱い-32]?0x7f000001:(int32_t)網通信相手番地(項目個数);}
int32_t Java通信網閉鎖(int32_t ファイル取扱い){int 項目個数=外部番号(ファイル取扱い);if(項目個数>=0){通信網閉鎖(項目個数);外部[ファイル取扱い-32]=0;}if(ファイル取扱い>=32&&ファイル取扱い<40)UDP外部通信相手[ファイル取扱い-32]=割当済み番地[ファイル取扱い-32]=0;return Java折返し網閉鎖(ファイル取扱い);}
int32_t Java流作成(void){return Java折返し流作成();}
int32_t Java流結合(int32_t ファイル取扱い,int32_t インターネット番地,int32_t ポート番号){
    if(インターネット番地==0||インターネット番地==0x7f000001){int 返却済み値=Java折返し流結合(ファイル取扱い,インターネット番地,ポート番号);if(!返却済み値)任意番地[ファイル取扱い-32]=インターネット番地==0;return 返却済み値;}
    if(インターネット番地!=通信網状態読取(0,0))return -99;int 返却済み値=Java折返し流結合(ファイル取扱い,0,ポート番号);if(返却済み値<0)return 返却済み値;
    int 項目個数=貼付け本文(ファイル取扱い,1);return 項目個数<0?項目個数:網結合(項目個数,インターネット番地,Java折返し流ポート(ファイル取扱い));
}
int32_t Java流接続待機(int32_t ファイル取扱い,int32_t 接続待ち数){
    int 項目個数=外部番号(ファイル取扱い);if(項目個数<0){int 返却済み値=Java折返し流接続待機(ファイル取扱い,接続待ち数);if(返却済み値<0||!任意番地[ファイル取扱い-32])return 返却済み値;
        項目個数=貼付け本文(ファイル取扱い,1);if(項目個数<0)return 項目個数;返却済み値=網結合(項目個数,通信網状態読取(0,0),Java折返し流ポート(ファイル取扱い));if(返却済み値<0)return 返却済み値;二重待受器[ファイル取扱い-32]=1;
    }return 接続待ち数<1?-22:網接続待機(項目個数);
}
int32_t Java流接続(int32_t ファイル取扱い,int32_t インターネット番地,int32_t ポート番号){
    if(インターネット番地==0x7f000001 && 外部番号(ファイル取扱い)<0)return Java折返し流接続(ファイル取扱い,インターネット番地,ポート番号);
    if(Java折返し流ポート(ファイル取扱い)<0)return -9;int 項目個数=貼付け本文(ファイル取扱い,1);return 項目個数<0?項目個数:網接続(項目個数,インターネット番地,ポート番号);
}
int32_t Java流受理(int32_t ファイル取扱い){
    int 項目個数=外部番号(ファイル取扱い);if(項目個数<0)return Java折返し流受理(ファイル取扱い);
    if(二重待受器[ファイル取扱い-32]){int 局所=Java折返し流受理(ファイル取扱い);if(局所!=-11)return 局所;}
    int 通信相手値=網受理(項目個数);if(通信相手値<0)return 通信相手値;
    int 対象値=Java折返し流作成();if(対象値<0){通信網閉鎖(通信相手値);return 対象値;}外部[対象値-32]=通信相手値+1;return 対象値;
}
int32_t Java流読取(int32_t ファイル取扱い,int32_t 容量){
    int 項目個数=外部番号(ファイル取扱い);if(項目個数<0)return Java折返し流読取(ファイル取扱い,容量);if(容量<0||容量>512)return -22;
    unsigned char データ[512];int 返却済み値=網読取(項目個数,データ,容量);for(int 序数添字=0;序数添字<返却済み値;序数添字++)Java通信網格納(序数添字,データ[序数添字]);return 返却済み値;
}
int32_t Java流書込(int32_t ファイル取扱い,int32_t 容量){
    int 項目個数=外部番号(ファイル取扱い);if(項目個数<0)return Java折返し流書込(ファイル取扱い,容量);if(容量<0||容量>512)return -22;
    unsigned char データ[512];for(int 序数添字=0;序数添字<容量;序数添字++)データ[序数添字]=Java通信網取得(序数添字);return 網書込(項目個数,データ,容量);
}
int32_t Java流ポート(int32_t ファイル取扱い){int 項目個数=外部番号(ファイル取扱い);return 項目個数<0?Java折返し流ポート(ファイル取扱い):(int32_t)通信網ポート番号(項目個数);}
int32_t Java流通信相手(int32_t ファイル取扱い){int 項目個数=外部番号(ファイル取扱い);return 項目個数<0?Java折返し流通信相手(ファイル取扱い):(int32_t)通信相手ポート番号(項目個数);}
int32_t Java流番地(int32_t ファイル取扱い){return 外部番号(ファイル取扱い)<0?0x7f000001:二重待受器[ファイル取扱い-32]?0:通信網状態読取(0,0);}
int32_t Java流閉鎖(int32_t ファイル取扱い){int 項目個数=外部番号(ファイル取扱い);if(項目個数>=0){通信網閉鎖(項目個数);外部[ファイル取扱い-32]=0;}if(ファイル取扱い>=40&&ファイル取扱い<56)任意番地[ファイル取扱い-32]=二重待受器[ファイル取扱い-32]=0;return Java折返し流閉鎖(ファイル取扱い);}

extern __typeof__(Java流ポート) jstream_port __attribute__((alias("Java流ポート")));
extern __typeof__(Java流作成) jstream_create __attribute__((alias("Java流作成")));
extern __typeof__(Java流受理) jstream_accept __attribute__((alias("Java流受理")));
extern __typeof__(Java流接続) jstream_connect __attribute__((alias("Java流接続")));
extern __typeof__(Java流接続待機) jstream_listen __attribute__((alias("Java流接続待機")));
extern __typeof__(Java流書込) jstream_write __attribute__((alias("Java流書込")));
extern __typeof__(Java流番地) jstream_address __attribute__((alias("Java流番地")));
extern __typeof__(Java流結合) jstream_bind __attribute__((alias("Java流結合")));
extern __typeof__(Java流読取) jstream_read __attribute__((alias("Java流読取")));
extern __typeof__(Java流通信相手) jstream_peer __attribute__((alias("Java流通信相手")));
extern __typeof__(Java流閉鎖) jstream_close __attribute__((alias("Java流閉鎖")));
extern __typeof__(Java通信網ソケット) jnet_socket __attribute__((alias("Java通信網ソケット")));
extern __typeof__(Java通信網ポート) jnet_port __attribute__((alias("Java通信網ポート")));
extern __typeof__(Java通信網受信処理) jnet_recv __attribute__((alias("Java通信網受信処理")));
extern __typeof__(Java通信網番地) jnet_address __attribute__((alias("Java通信網番地")));
extern __typeof__(Java通信網結合) jnet_bind __attribute__((alias("Java通信網結合")));
extern __typeof__(Java通信網送信) jnet_send __attribute__((alias("Java通信網送信")));
extern __typeof__(Java通信網通信相手) jnet_peer __attribute__((alias("Java通信網通信相手")));
extern __typeof__(Java通信網遠隔) jnet_remote __attribute__((alias("Java通信網遠隔")));
extern __typeof__(Java通信網閉鎖) jnet_close __attribute__((alias("Java通信網閉鎖")));
