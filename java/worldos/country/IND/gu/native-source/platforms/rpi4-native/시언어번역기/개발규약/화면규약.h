#ifndef JKOROS_NATIVE_GRAPHICS_H
#define JKOROS_NATIVE_GRAPHICS_H
/* 게스트 cc의 ચલાવો_2 라이브러리가 વાસ્તવિક_ડેટા 프레임버퍼/단조 ઘડિયાળ SVC에 연결한다. */
int pk_rectangle(unsigned x,unsigned y,unsigned width,unsigned height,unsigned color);
unsigned pk_ticks_ms(void);
int pk_graphics_wait(void);
int 네모그리기(unsigned 가로,unsigned ઊભી_સ્થિતિ,unsigned પહોળાઈ,unsigned ઉંચાઈ,unsigned 색상);
unsigned મિલિસેકન્ડ(void);
int 그림기다리기(void);
int 화면너비(void);
int 화면높이(void);
#endif
