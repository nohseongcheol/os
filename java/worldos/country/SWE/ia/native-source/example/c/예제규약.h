#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *texto) { int longitude=0;while(texto[longitude])longitude++;return longitude; }
static int Exito(const char *texto) { int longitude=글길이(texto);return 파일자료쓰기(1,texto,longitude)==longitude?0:1; }
#endif
