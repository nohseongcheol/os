#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *Text) { int Längd=0;while(Text[Längd])Längd++;return Längd; }
static int Utgaav(const char *Text) { int Längd=글길이(Text);return 파일자료쓰기(1,Text,Längd)==Längd?0:1; }
#endif
