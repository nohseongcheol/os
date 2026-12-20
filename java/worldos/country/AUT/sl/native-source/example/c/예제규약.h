#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *Besedilo) { int dolžina=0;while(Besedilo[dolžina])dolžina++;return dolžina; }
static int Izpis(const char *Besedilo) { int dolžina=글길이(Besedilo);return pisati_Datoteka_podatki(1,Besedilo,dolžina)==dolžina?0:1; }
#endif
