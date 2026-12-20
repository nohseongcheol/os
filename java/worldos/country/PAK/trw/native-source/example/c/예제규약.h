#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *글) { int ڙیگا_چا=0;while(글[ڙیگا_چا])ڙیگا_چا++;return ڙیگا_چا; }
static int 출력(const char *글) { int ڙیگا_چا=글길이(글);return 파일자료쓰기(1,글,ڙیگا_چا)==ڙیگا_چا?0:1; }
#endif
