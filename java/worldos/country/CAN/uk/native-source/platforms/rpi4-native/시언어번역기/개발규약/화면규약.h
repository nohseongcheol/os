#ifndef JKOROS_NATIVE_GRAPHICS_H
#define JKOROS_NATIVE_GRAPHICS_H
/* 게스트 cc의 запустити 라이브러리가 фактично_дані 프레임버퍼/단조 Годинник SVC에 연결한다. */
int pk_rectangle(unsigned x,unsigned y,unsigned width,unsigned height,unsigned color);
unsigned pk_ticks_ms(void);
int pk_graphics_wait(void);
int малювати_прямокутник(unsigned 가로,unsigned Вертикаль_посада,unsigned ширина,unsigned висота,unsigned 색상);
unsigned мілісекунда(void);
int 그림기다리기(void);
int 화면너비(void);
int 화면높이(void);
#endif
