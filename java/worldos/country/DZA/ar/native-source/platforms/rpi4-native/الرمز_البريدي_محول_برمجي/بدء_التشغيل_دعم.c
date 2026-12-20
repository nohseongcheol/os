#include "../التسمية/أسماء_الربط_الآلي.h"
#include "استدعاء.h"
extern int main(int,char **);
static char وسيطة_صفيف[8][256];
int مستخدم_بدء(int غير_مستعمل){
    (void)غير_مستعمل;char *وسيطة_قائمة[9];int عدد_الوسائط=استدعاء_شفرة_المستخدم(15,UINTPTR_MAX,0,0,0,0,0);
    if(عدد_الوسائط<0||عدد_الوسائط>8)return 126;
    for(int الفهرس_الترتيبي=0;الفهرس_الترتيبي<عدد_الوسائط;الفهرس_الترتيبي++){if(استدعاء_شفرة_المستخدم(15,الفهرس_الترتيبي,(uintptr_t)وسيطة_صفيف[الفهرس_الترتيبي],256,0,0,0)<0)return 126;وسيطة_قائمة[الفهرس_الترتيبي]=وسيطة_صفيف[الفهرس_الترتيبي];}وسيطة_قائمة[عدد_الوسائط]=0;
    return main(عدد_الوسائط,وسيطة_قائمة);
}
void *memset(void*بيانات_منصب,int رمز_الحرف,size_t عدد_العناصر){unsigned char*وجهة_بيانات=بيانات_منصب;while(عدد_العناصر--)*وجهة_بيانات++=رمز_الحرف;return بيانات_منصب;}
void *memcpy(void*وجهة_بيانات,const void*سلسلة_بيانات,size_t عدد_العناصر){unsigned char*القيمة_الأولى=وجهة_بيانات;const unsigned char*القيمة_الثانية=سلسلة_بيانات;while(عدد_العناصر--)*القيمة_الأولى++=*القيمة_الثانية++;return وجهة_بيانات;}
/* 게스트 ELF는 16 KiB 이하: 두 이름이 같은 SVC 본문을 복제하지 않게 한다. */
__attribute__((noinline)) int pk_rectangle(unsigned الإحداثي_س,unsigned الزر_Y_إحداثيات,unsigned العَرض,unsigned ارتفاع_قيمة,unsigned لون_البكسل){return مستطيل_الشاشة(الإحداثي_س,الزر_Y_إحداثيات,العَرض,ارتفاع_قيمة,لون_البكسل);}
__attribute__((noinline)) unsigned pk_ticks_ms(void){return استدعاء_شفرة_المستخدم(7,0,0,0,0,0,0);}
__attribute__((noinline)) int pk_graphics_wait(void){return انتظار_مفتاح_الشاشة();}
int رسم_مستطيل(unsigned الموضع_الأفقي,unsigned عمودي_منصب,unsigned العَرض,unsigned ارتفاع_قيمة,unsigned لون_البكسل){return pk_rectangle(الموضع_الأفقي,عمودي_منصب,العَرض,ارتفاع_قيمة,لون_البكسل);}
unsigned ملي_ثانية(void){return pk_ticks_ms();}
int انتظار_الرسم(void){return pk_graphics_wait();}
int عرض_الشاشة(void){return قراءة_عرض_الشاشة();}
int ارتفاع_الشاشة(void){return قراءة_ارتفاع_الشاشة();}

extern __typeof__(مستخدم_بدء) user_start __attribute__((alias("مستخدم_بدء")));
