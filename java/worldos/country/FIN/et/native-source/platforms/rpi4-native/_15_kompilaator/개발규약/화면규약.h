#ifndef JKOROS_NATIVE_GRAPHICS_H
#define JKOROS_NATIVE_GRAPHICS_H
/* 게스트 cc의 Käivita_2 라이브러리가 tegelik_andmed 프레임버퍼/단조 Kell SVC에 연결한다. */
int pk_rectangle(unsigned x,unsigned y,unsigned width,unsigned height,unsigned color);
unsigned pk_ticks_ms(void);
int pk_graphics_wait(void);
int Joonista_ristkülik(unsigned 가로,unsigned vertikaal_ametikoht,unsigned laius,unsigned kõrgus,unsigned 색상);
unsigned millisekund(void);
int 그림기다리기(void);
int 화면너비(void);
int 화면높이(void);
#endif
