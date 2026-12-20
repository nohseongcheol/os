#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *Testenn) { int hed=0;while(Testenn[hed])hed++;return hed; }
static int Ec_hankad(const char *Testenn) { int hed=글길이(Testenn);return 파일자료쓰기(1,Testenn,hed)==hed?0:1; }
#endif
