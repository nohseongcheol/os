#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *글) { int Vhulapfu=0;while(글[Vhulapfu])Vhulapfu++;return Vhulapfu; }
static int 출력(const char *글) { int Vhulapfu=글길이(글);return 파일자료쓰기(1,글,Vhulapfu)==Vhulapfu?0:1; }
#endif
