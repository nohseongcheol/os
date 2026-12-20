#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *Testu) { int Longària=0;while(Testu[Longària])Longària++;return Longària; }
static int 출력(const char *Testu) { int Longària=글길이(Testu);return 파일자료쓰기(1,Testu,Longària)==Longària?0:1; }
#endif
