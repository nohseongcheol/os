#ifndef JKOROS_NATIVE_GRAPHICS_H
#define JKOROS_NATIVE_GRAPHICS_H
/* 게스트 cc의 تشغيل 라이브러리가 الفعلي_بيانات 프레임버퍼/단조 ساعة SVC에 연결한다. */
int pk_rectangle(unsigned x,unsigned y,unsigned width,unsigned height,unsigned color);
unsigned pk_ticks_ms(void);
int pk_graphics_wait(void);
int رسم_مستطيل(unsigned الموضع_الأفقي,unsigned عمودي_منصب,unsigned العَرض,unsigned ارتفاع_قيمة,unsigned لون_البكسل);
unsigned ملي_ثانية(void);
int انتظار_الرسم(void);
int عرض_الشاشة(void);
int ارتفاع_الشاشة(void);
#endif
