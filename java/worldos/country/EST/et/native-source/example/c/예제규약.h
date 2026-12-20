#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *Tekst) { int pikkus=0;while(Tekst[pikkus])pikkus++;return pikkus; }
static int Väljund(const char *Tekst) { int pikkus=글길이(Tekst);return kirjutamine_Fail_andmed(1,Tekst,pikkus)==pikkus?0:1; }
#endif
