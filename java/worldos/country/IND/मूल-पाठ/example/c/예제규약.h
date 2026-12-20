#ifndef 자체예제규약머리
#define 자체예제규약머리
#include <파일규약.h>
#include <화면규약.h>
static int पाठ_की_बाइट_लंबाई(const char *पाठ) { int लंबाई=0;while(पाठ[लंबाई])लंबाई++;return लंबाई; }
static int निर्गम(const char *पाठ) { int लंबाई=पाठ_की_बाइट_लंबाई(पाठ);return लिखना_फ़ाइल_डेटा(1,पाठ,लंबाई)==लंबाई?0:1; }
#endif
