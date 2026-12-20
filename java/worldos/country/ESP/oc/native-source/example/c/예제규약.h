#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *Tèxte) { int longor=0;while(Tèxte[longor])longor++;return longor; }
static int Sortida(const char *Tèxte) { int longor=글길이(Tèxte);return 파일자료쓰기(1,Tèxte,longor)==longor?0:1; }
#endif
