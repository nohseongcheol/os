#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *ข้อความ) { int ความยาว=0;while(ข้อความ[ความยาว])ความยาว++;return ความยาว; }
static int ข้อความออก(const char *ข้อความ) { int ความยาว=글길이(ข้อความ);return 파일자료쓰기(1,ข้อความ,ความยาว)==ความยาว?0:1; }
#endif
