#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *Soratra) { int halavana=0;while(Soratra[halavana])halavana++;return halavana; }
static int 출력(const char *Soratra) { int halavana=글길이(Soratra);return 파일자료쓰기(1,Soratra,halavana)==halavana?0:1; }
#endif
