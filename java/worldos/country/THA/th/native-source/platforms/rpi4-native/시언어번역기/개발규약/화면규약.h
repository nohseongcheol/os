#ifndef JKOROS_NATIVE_GRAPHICS_H
#define JKOROS_NATIVE_GRAPHICS_H
/* 게스트 cc의 เรียกใช้งาน 라이브러리가 ค่าจริง_ข้อมูล 프레임버퍼/단조 นาฬิกา SVC에 연결한다. */
int pk_rectangle(unsigned x,unsigned y,unsigned width,unsigned height,unsigned color);
unsigned pk_ticks_ms(void);
int pk_graphics_wait(void);
int วาด_สี่เหลี่ยมผืนผ้า(unsigned 가로,unsigned แนวตั้ง_ตําแหน่ง,unsigned ความกว้าง,unsigned ความสูง,unsigned 색상);
unsigned มิลลิวินาที(void);
int 그림기다리기(void);
int 화면너비(void);
int 화면높이(void);
#endif
