#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *טקסט) { int אורך=0;while(טקסט[אורך])אורך++;return אורך; }
static int פלטטקסט(const char *טקסט) { int אורך=글길이(טקסט);return כתיבה_קובץ_נתונים(1,טקסט,אורך)==אורך?0:1; }
#endif
