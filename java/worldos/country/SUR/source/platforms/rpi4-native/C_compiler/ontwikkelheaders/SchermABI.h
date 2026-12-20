#ifndef JKOROS_NATIVE_GRAPHICS_H
#define JKOROS_NATIVE_GRAPHICS_H
/* 게스트 cc의 starten 라이브러리가 werkelijk_gegevens 프레임버퍼/단조 Klok SVC에 연결한다. */
int pk_rectangle(unsigned x,unsigned y,unsigned width,unsigned height,unsigned color);
unsigned pk_ticks_ms(void);
int pk_graphics_wait(void);
int Tekenen_rechthoek(unsigned horizontalePositie,unsigned Verticaal_functie,unsigned breedte,unsigned hoogte_WAARDE,unsigned pixelkleur);
unsigned milliseconde(void);
int wachtTotTekeningKlaarIs(void);
int schermbreedte(void);
int scherm_hoogte(void);
#endif
