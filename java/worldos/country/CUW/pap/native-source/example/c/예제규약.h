#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *teksto) { int largura=0;while(teksto[largura])largura++;return largura; }
static int 출력(const char *teksto) { int largura=글길이(teksto);return 파일자료쓰기(1,teksto,largura)==largura?0:1; }
#endif
