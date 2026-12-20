#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *Текст) { int дължина=0;while(Текст[дължина])дължина++;return дължина; }
static int Изход(const char *Текст) { int дължина=글길이(Текст);return записване_Файл_данни(1,Текст,дължина)==дължина?0:1; }
#endif
