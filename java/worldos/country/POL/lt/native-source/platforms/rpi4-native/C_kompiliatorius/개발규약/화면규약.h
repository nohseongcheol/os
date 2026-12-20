#ifndef JKOROS_NATIVE_GRAPHICS_H
#define JKOROS_NATIVE_GRAPHICS_H
/* 게스트 cc의 Paleisti 라이브러리가 faktinis_duomenys 프레임버퍼/단조 laikrodis SVC에 연결한다. */
int pk_rectangle(unsigned x,unsigned y,unsigned width,unsigned height,unsigned color);
unsigned pk_ticks_ms(void);
int pk_graphics_wait(void);
int piešti_stačiakampis(unsigned 가로,unsigned segmentas_padėtis,unsigned plotis,unsigned aukštis,unsigned 색상);
unsigned milisekundė(void);
int 그림기다리기(void);
int 화면너비(void);
int 화면높이(void);
#endif
