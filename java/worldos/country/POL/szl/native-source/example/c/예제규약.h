#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *글) { int dugość=0;while(글[dugość])dugość++;return dugość; }
static int Wychōd(const char *글) { int dugość=글길이(글);return 파일자료쓰기(1,글,dugość)==dugość?0:1; }
#endif
