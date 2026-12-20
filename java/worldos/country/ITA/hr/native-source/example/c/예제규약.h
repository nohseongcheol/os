#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *Tekst) { int duljina=0;while(Tekst[duljina])duljina++;return duljina; }
static int Izlaz(const char *Tekst) { int duljina=글길이(Tekst);return zapisivanje_Datoteka_podaci(1,Tekst,duljina)==duljina?0:1; }
#endif
