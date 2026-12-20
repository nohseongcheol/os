#ifndef JKOROS_NATIVE_GRAPHICS_H
#define JKOROS_NATIVE_GRAPHICS_H
/* 게스트 cc의 iniciar 라이브러리가 real_dados 프레임버퍼/단조 Relógio SVC에 연결한다. */
int pk_rectangle(unsigned x,unsigned y,unsigned width,unsigned height,unsigned color);
unsigned pk_ticks_ms(void);
int pk_graphics_wait(void);
int emitir_retângulo(unsigned posiçãoHorizontal,unsigned Vertical_cargo,unsigned valorDaLargura,unsigned altura_VALOR,unsigned corDoPixel);
unsigned milissegundos(void);
int aguardarPeloDesenho(void);
int larguraDaTela(void);
int tela_altura(void);
#endif
