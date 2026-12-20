#include "../명명/기계연결이름.h"
#include "호출.h"
typedef void (*초기화함수)(void);
extern 초기화함수 __init_array_start[], __init_array_end[], __fini_array_start[], __fini_array_end[];
extern int Fara_Mai_anfani_da_kwamfuta_Shiri(int);
int Mai_anfani_da_kwamfuta_Fara(int 전달값) {
    for (초기화함수 *자료위치 = __init_array_start; 자료위치 < __init_array_end; 자료위치++) (*자료위치)();
    int 결과 = Fara_Mai_anfani_da_kwamfuta_Shiri(전달값);
    for (초기화함수 *자료위치 = __fini_array_end; 자료위치 != __fini_array_start;) (*--자료위치)();
    return 결과;
}
void *memset(void *자료위치, int Daraja, size_t 항목수) { unsigned char *Zangon_ƙarshe_Tarin_bayani = 자료위치; while (항목수--) *Zangon_ƙarshe_Tarin_bayani++ = Daraja; return 자료위치; }
void *memcpy(void *Zangon_ƙarshe_Tarin_bayani, const void *Zare_Tarin_bayani, size_t 항목수) { unsigned char *첫째값 = Zangon_ƙarshe_Tarin_bayani; const unsigned char *둘째값 = Zare_Tarin_bayani; while (항목수--) *첫째값++ = *둘째값++; return Zangon_ƙarshe_Tarin_bayani; }

extern __typeof__(Mai_anfani_da_kwamfuta_Fara) user_start __attribute__((alias("Mai_anfani_da_kwamfuta_Fara")));
