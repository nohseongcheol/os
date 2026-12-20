#ifndef JKOROS_NATIVE_GRAPHICS_H
#define JKOROS_NATIVE_GRAPHICS_H
/* 게스트 cc의 செயல்படுத்துக 라이브러리가 அசல்_தரவு 프레임버퍼/단조 கடிகாரம் SVC에 연결한다. */
int pk_rectangle(unsigned x,unsigned y,unsigned width,unsigned height,unsigned color);
unsigned pk_ticks_ms(void);
int pk_graphics_wait(void);
int 네모그리기(unsigned 가로,unsigned வெர்டிகல்_நிலை,unsigned அகலம்,unsigned உயரம்,unsigned 색상);
unsigned மில்லிவிநாடி(void);
int 그림기다리기(void);
int 화면너비(void);
int 화면높이(void);
#endif
