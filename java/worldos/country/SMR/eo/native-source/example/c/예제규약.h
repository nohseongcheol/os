#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *Teksto) { int longo=0;while(Teksto[longo])longo++;return longo; }
static int Eligo(const char *Teksto) { int longo=글길이(Teksto);return 파일자료쓰기(1,Teksto,longo)==longo?0:1; }
#endif
