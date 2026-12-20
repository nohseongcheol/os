#ifndef JKOROS_NATIVE_GRAPHICS_H
#define JKOROS_NATIVE_GRAPHICS_H
/* 게스트 cc의 jalankan 라이브러리가 aktual_data 프레임버퍼/단조 Jam SVC에 연결한다. */
int pk_rectangle(unsigned x,unsigned y,unsigned width,unsigned height,unsigned color);
unsigned pk_ticks_ms(void);
int pk_graphics_wait(void);
int Gambar_persegi(unsigned 가로,unsigned Vertikal_posisi,unsigned lebar,unsigned tinggi,unsigned 색상);
unsigned milidetik(void);
int 그림기다리기(void);
int 화면너비(void);
int 화면높이(void);
#endif
