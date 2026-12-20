#include "../명명/기계연결이름.h"
#include "호출.h"
typedef void (*초기화함수)(void);
extern 초기화함수 __init_array_start[], __init_array_end[], __fini_array_start[], __fini_array_end[];
extern int مکھ_صارف_ایپ(int);
int صارف_مکھ(int 전달값) {
    for (초기화함수 *자료위치 = __init_array_start; 자료위치 < __init_array_end; 자료위치++) (*자료위치)();
    int نَتِیجَہ = مکھ_صارف_ایپ(전달값);
    for (초기화함수 *자료위치 = __fini_array_end; 자료위치 != __fini_array_start;) (*--자료위치)();
    return نَتِیجَہ;
}
void *memset(void *자료위치, int قدر, size_t 항목수) { unsigned char *منزل_مقصود_کوائف = 자료위치; while (항목수--) *منزل_مقصود_کوائف++ = قدر; return 자료위치; }
void *memcpy(void *منزل_مقصود_کوائف, const void *سٹرنگ_کوائف, size_t 항목수) { unsigned char *첫째값 = منزل_مقصود_کوائف; const unsigned char *둘째값 = سٹرنگ_کوائف; while (항목수--) *첫째값++ = *둘째값++; return منزل_مقصود_کوائف; }

extern __typeof__(صارف_مکھ) user_start __attribute__((alias("صارف_مکھ")));
