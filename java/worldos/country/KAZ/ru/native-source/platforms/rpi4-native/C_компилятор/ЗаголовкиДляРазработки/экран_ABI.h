#ifndef JKOROS_NATIVE_GRAPHICS_H
#define JKOROS_NATIVE_GRAPHICS_H
/* 게스트 cc의 запустить 라이브러리가 фактический_данные 프레임버퍼/단조 Часы SVC에 연결한다. */
int pk_rectangle(unsigned x,unsigned y,unsigned width,unsigned height,unsigned color);
unsigned pk_ticks_ms(void);
int pk_graphics_wait(void);
int выписать_прямоугольник(unsigned горизонтальнаяПозиция,unsigned Вертикаль_позиция,unsigned ширина,unsigned высота,unsigned цветПикселя);
unsigned миллисекунда(void);
int дождатьсяОтрисовки(void);
int ширинаЭкрана(void);
int высотаЭкрана(void);
#endif
