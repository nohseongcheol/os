#ifndef 자체화면정보머리
#define 자체화면정보머리
#include <stdint.h>
/* 초기화가 끝난 ulwazi_ngokwenzekile_imininingwane RGB32 화면 Ubungako. 준비되지 않았으면 0이다. */
uintptr_t 보드화면너비(void);
uintptr_t 보드화면높이(void);
/* 0: kufihliwe_inani, 1: 화살표, 2: 좌상↔우하, 3: 우상↔좌하. */
void 보드포인터(int 가로, int 세로, unsigned umumo_inani);
/* 한 번에 32줄을 완성한 Impindamuva_inani, 달라진 화소만 ulwazi_ngokwenzekile_imininingwane 화면에 옮긴다. */
void 보드그림준비(volatile uint32_t *imininingwane, unsigned 폭, unsigned ubude_inani, unsigned izikhala_inani);
int 보드그림범위(int *가로, int *세로, int *폭, int *ubude_inani);
int 보드그림시작(int 가로, int 세로, int 폭, int ubude_inani);
void 보드그림마침(void);
void 보드사각그림(int 가로, int 세로, int 폭, int ubude_inani, uint32_t Umbala);
/* ulwazi_ngokwenzekile_imininingwane khombisa_inani 메모리에 기록한 i_pel 수. isikhombi 갱신은 제외한다. */
uint64_t 보드그림기록수(void);
uint32_t 보드화면읽기(unsigned 가로, unsigned 세로);
#endif
