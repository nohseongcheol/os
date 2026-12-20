#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *teaksta) { int guhkkodat=0;while(teaksta[guhkkodat])guhkkodat++;return guhkkodat; }
static int 출력(const char *teaksta) { int guhkkodat=글길이(teaksta);return 파일자료쓰기(1,teaksta,guhkkodat)==guhkkodat?0:1; }
#endif
