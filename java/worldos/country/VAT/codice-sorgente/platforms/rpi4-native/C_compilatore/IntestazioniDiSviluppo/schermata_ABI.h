#ifndef JKOROS_NATIVE_GRAPHICS_H
#define JKOROS_NATIVE_GRAPHICS_H
/* 게스트 cc의 avvia 라이브러리가 effettivo_dati 프레임버퍼/단조 clock SVC에 연결한다. */
int pk_rectangle(unsigned x,unsigned y,unsigned width,unsigned height,unsigned color);
unsigned pk_ticks_ms(void);
int pk_graphics_wait(void);
int Disegno_rettangolo(unsigned posizioneOrizzontale,unsigned Verticale_funzione,unsigned larghezza,unsigned altezza_VALORE,unsigned coloreDelPixel);
unsigned millisecondo(void);
int attendiIlDisegno(void);
int larghezzaDelloSchermo(void);
int schermata_altezza(void);
#endif
