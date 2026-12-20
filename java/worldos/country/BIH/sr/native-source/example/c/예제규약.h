#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *Текст) { int дужина=0;while(Текст[дужина])дужина++;return дужина; }
static int Излаз(const char *Текст) { int дужина=글길이(Текст);return 파일자료쓰기(1,Текст,дужина)==дужина?0:1; }
#endif
