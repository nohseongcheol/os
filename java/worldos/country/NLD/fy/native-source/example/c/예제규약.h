#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *Tekst) { int lingtemaat=0;while(Tekst[lingtemaat])lingtemaat++;return lingtemaat; }
static int Utkomst(const char *Tekst) { int lingtemaat=글길이(Tekst);return 파일자료쓰기(1,Tekst,lingtemaat)==lingtemaat?0:1; }
#endif
