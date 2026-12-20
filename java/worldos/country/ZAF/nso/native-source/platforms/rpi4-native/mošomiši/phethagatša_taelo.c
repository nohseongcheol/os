#include "../명명/기계연결이름.h"
#include "호출.h"
typedef void (*초기화함수)(void);
extern 초기화함수 __init_array_start[], __init_array_end[], __fini_array_start[], __fini_array_end[];
extern int Thomišo_mošomiši_tirišo(int);
int mošomiši_Thomišo(int 전달값) {
    for (초기화함수 *자료위치 = __init_array_start; 자료위치 < __init_array_end; 자료위치++) (*자료위치)();
    int 결과 = Thomišo_mošomiši_tirišo(전달값);
    for (초기화함수 *자료위치 = __fini_array_end; 자료위치 != __fini_array_start;) (*--자료위치)();
    return 결과;
}
void *memset(void *자료위치, int boleng, size_t 항목수) { unsigned char *boyo_data = 자료위치; while (항목수--) *boyo_data++ = boleng; return 자료위치; }
void *memcpy(void *boyo_data, const void *molokoloko_data, size_t 항목수) { unsigned char *첫째값 = boyo_data; const unsigned char *둘째값 = molokoloko_data; while (항목수--) *첫째값++ = *둘째값++; return boyo_data; }

extern __typeof__(mošomiši_Thomišo) user_start __attribute__((alias("mošomiši_Thomišo")));
