#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int 글길이(const char *पाठ) { int लंबाई=0;while(पाठ[लंबाई])लंबाई++;return लंबाई; }
static int आउटपुट(const char *पाठ) { int लंबाई=글길이(पाठ);return 파일자료쓰기(1,पाठ,लंबाई)==लंबाई?0:1; }
#endif
