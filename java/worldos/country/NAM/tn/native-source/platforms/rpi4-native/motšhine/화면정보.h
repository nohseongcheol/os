#ifndef 자체화면정보머리
#define 자체화면정보머리
#include <stdint.h>
/* 초기화가 끝난 tota_tshedimosetso RGB32 화면 lekanya. 준비되지 않았으면 0이다. */
uintptr_t 보드화면너비(void);
uintptr_t 보드화면높이(void);
/* 0: fitlhegileng_Boleng, 1: 화살표, 2: 좌상↔우하, 3: 우상↔좌하. */
void 보드포인터(int 가로, int 세로, unsigned popego_Boleng);
/* 한 번에 32줄을 완성한 Morago_Boleng, 달라진 화소만 tota_tshedimosetso 화면에 옮긴다. */
void 보드그림준비(volatile uint32_t *tshedimosetso, unsigned 폭, unsigned boleele_Boleng, unsigned kgaoganyomela_Boleng);
int 보드그림범위(int *가로, int *세로, int *폭, int *boleele_Boleng);
int 보드그림시작(int 가로, int 세로, int 폭, int boleele_Boleng);
void 보드그림마침(void);
void 보드사각그림(int 가로, int 세로, int 폭, int boleele_Boleng, uint32_t mmala);
/* tota_tshedimosetso bontsha_Boleng 메모리에 기록한 phele 수. sesupi 갱신은 제외한다. */
uint64_t 보드그림기록수(void);
uint32_t 보드화면읽기(unsigned 가로, unsigned 세로);
#endif
