#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *Tekstas) { int ilgis=0;while(Tekstas[ilgis])ilgis++;return ilgis; }
static int Išvestis(const char *Tekstas) { int ilgis=글길이(Tekstas);return rašymas_Failas_duomenys(1,Tekstas,ilgis)==ilgis?0:1; }
#endif
