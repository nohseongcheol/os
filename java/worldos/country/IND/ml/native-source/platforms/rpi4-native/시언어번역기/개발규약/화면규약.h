#ifndef JKOROS_NATIVE_GRAPHICS_H
#define JKOROS_NATIVE_GRAPHICS_H
/* 게스트 cc의 നടപ്പിലാക്കുക 라이브러리가 വാസ്തവമായ_ഡാറ്റാ 프레임버퍼/단조 ഘടികാരം SVC에 연결한다. */
int pk_rectangle(unsigned x,unsigned y,unsigned width,unsigned height,unsigned color);
unsigned pk_ticks_ms(void);
int pk_graphics_wait(void);
int 네모그리기(unsigned 가로,unsigned ലംബം_പദവി,unsigned വീതി,unsigned ഉയരം,unsigned 색상);
unsigned മില്ലിസെക്കൻഡ്(void);
int 그림기다리기(void);
int 화면너비(void);
int 화면높이(void);
#endif
