#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *טעקסט) { int לענג=0;while(טעקסט[לענג])לענג++;return לענג; }
static int 출력(const char *טעקסט) { int לענג=글길이(טעקסט);return 파일자료쓰기(1,טעקסט,לענג)==לענג?0:1; }
#endif
