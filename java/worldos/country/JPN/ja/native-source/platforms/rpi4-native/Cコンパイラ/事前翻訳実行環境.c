#include "../命名/機械連結名前一覧.h"
/* Small native runtime for jaot's explicitly checked static Java subset. */
#include "呼出.h"
#include "ファイルABI.h"
typedef unsigned long 機械語;
static 機械語 ヒープ記憶装置[8192];static unsigned 使用済み容積;
void Java失敗(void){const char 文[]="AOT runtime error\n";ファイルデータ書込(2,文,sizeof(文)-1);利用者呼出(6,1,0,0,0,0,0);for(;;){}}
void Java積載(機械語 *スタック記憶装置,int *深さ値,機械語 値){if(*深さ値<0||*深さ値>=128)Java失敗();スタック記憶装置[(*深さ値)++]=値;}
機械語 Java取出し値(機械語 *スタック記憶装置,int *深さ値){if(*深さ値<=0||*深さ値>128)Java失敗();return スタック記憶装置[--*深さ値];}
機械語 Java配列(int 項目個数){if(項目個数<0||(unsigned)項目個数+1>8192-使用済み容積)Java失敗();機械語*データ位置=ヒープ記憶装置+使用済み容積;使用済み容積+=項目個数+1;データ位置[0]=項目個数;return (機械語)データ位置;}
機械語 *Java添字(機械語 オブジェクト参照,int 項目個数){機械語*データ位置=(機械語*)オブジェクト参照;if(!データ位置||項目個数<0||(機械語)項目個数>=データ位置[0])Java失敗();return データ位置+項目個数+1;}
int Java長さ(機械語 オブジェクト参照){if(!オブジェクト参照)Java失敗();return *(機械語*)オブジェクト参照;}
int Java除算(int 横座標,int 縦座標,int 剰余値){if(!縦座標)Java失敗();if(横座標==(-2147483647-1)&&縦座標==-1)return 剰余値?0:横座標;return 剰余値?横座標%縦座標:横座標/縦座標;}
static unsigned 長さ(const char*文字列データ){unsigned 項目個数=0;if(!文字列データ)Java失敗();while(文字列データ[項目個数])項目個数++;return 項目個数;}
void Java表示(機械語 データ位置,int 数値値,int 改行){
    if(数値値){char 第二値[16];unsigned 項目個数=0;int 値=(int)データ位置;unsigned 符号なし値=値<0?0-(unsigned)値:値;do{第二値[項目個数++]='0'+符号なし値%10;符号なし値/=10;}while(符号なし値);if(値<0)第二値[項目個数++]='-';while(項目個数)ファイルデータ書込(1,第二値+--項目個数,1);}
    else{const char*文字列データ=データ位置?(const char*)データ位置:"null";ファイルデータ書込(1,文字列データ,長さ(文字列データ));}if(改行)ファイルデータ書込(1,"\n",1);
}
機械語 Javaファイル書込(機械語 経路,機械語 値){const char*文字列データ=(const char*)値;unsigned 項目個数=長さ(文字列データ);int ファイル取扱い=ファイル開放((const char*)経路,専用値書込|作成条件未存在|切詰め内容,0600);if(ファイル取扱い<0)Java失敗();int 返却済み値=ファイルデータ書込(ファイル取扱い,文字列データ,項目個数);ファイル閉鎖(ファイル取扱い);if(返却済み値!=(int)項目個数)Java失敗();return 0;}
機械語 Javaファイル読込(機械語 経路){int ファイル取扱い=ファイル開放((const char*)経路,専用値読取,0);if(ファイル取扱い<0)Java失敗();int 項目個数=ファイル容量(ファイル取扱い);if(項目個数<0||項目個数>16384||(unsigned)(項目個数+8)/8>8192-使用済み容積)Java失敗();char*データ位置=(char*)(ヒープ記憶装置+使用済み容積);使用済み容積+=(項目個数+8)/8;int 返却済み値=ファイルデータ読取(ファイル取扱い,データ位置,項目個数);ファイル閉鎖(ファイル取扱い);if(返却済み値!=項目個数)Java失敗();データ位置[項目個数]=0;return (機械語)データ位置;}

extern __typeof__(Javaファイル書込) jfwrite __attribute__((alias("Javaファイル書込")));
extern __typeof__(Javaファイル読込) jfread __attribute__((alias("Javaファイル読込")));
extern __typeof__(Java取出し値) jpop __attribute__((alias("Java取出し値")));
extern __typeof__(Java失敗) jfail __attribute__((alias("Java失敗")));
extern __typeof__(Java添字) jindex __attribute__((alias("Java添字")));
extern __typeof__(Java積載) jpush __attribute__((alias("Java積載")));
extern __typeof__(Java表示) jprint __attribute__((alias("Java表示")));
extern __typeof__(Java配列) jarray __attribute__((alias("Java配列")));
extern __typeof__(Java長さ) jlength __attribute__((alias("Java長さ")));
extern __typeof__(Java除算) jdivide __attribute__((alias("Java除算")));
