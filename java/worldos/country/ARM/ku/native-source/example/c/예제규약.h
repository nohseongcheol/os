#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *Nivîs) { int dirêjahî=0;while(Nivîs[dirêjahî])dirêjahî++;return dirêjahî; }
static int 출력(const char *Nivîs) { int dirêjahî=글길이(Nivîs);return 파일자료쓰기(1,Nivîs,dirêjahî)==dirêjahî?0:1; }
#endif
