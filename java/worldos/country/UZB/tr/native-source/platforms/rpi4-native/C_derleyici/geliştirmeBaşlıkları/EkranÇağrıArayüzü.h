#ifndef JKOROS_NATIVE_GRAPHICS_H
#define JKOROS_NATIVE_GRAPHICS_H
/* 게스트 cc의 çalıştır 라이브러리가 fiili_veri 프레임버퍼/단조 Saat SVC에 연결한다. */
int pk_rectangle(unsigned x,unsigned y,unsigned width,unsigned height,unsigned color);
unsigned pk_ticks_ms(void);
int pk_graphics_wait(void);
int Çizim_dikdörtgen(unsigned yatayKonum,unsigned Dikey_konum,unsigned genişliği,unsigned boyu,unsigned pikselRengi);
unsigned milisaniye(void);
int çizimiBekle(void);
int ekranGenişliği(void);
int ekranYüksekliği(void);
#endif
