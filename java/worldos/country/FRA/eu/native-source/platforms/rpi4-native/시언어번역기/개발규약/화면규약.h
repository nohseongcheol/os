#ifndef JKOROS_NATIVE_GRAPHICS_H
#define JKOROS_NATIVE_GRAPHICS_H
/* 게스트 cc의 Exekutatu_2 라이브러리가 benetako_datuak 프레임버퍼/단조 erloju SVC에 연결한다. */
int pk_rectangle(unsigned x,unsigned y,unsigned width,unsigned height,unsigned color);
unsigned pk_ticks_ms(void);
int pk_graphics_wait(void);
int 네모그리기(unsigned 가로,unsigned Bertikala_kargu,unsigned zabalera,unsigned altuera,unsigned 색상);
unsigned milisegundo(void);
int 그림기다리기(void);
int 화면너비(void);
int 화면높이(void);
#endif
