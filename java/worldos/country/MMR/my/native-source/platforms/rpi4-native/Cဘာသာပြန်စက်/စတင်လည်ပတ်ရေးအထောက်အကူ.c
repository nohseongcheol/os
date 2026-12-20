#include "../အမည်ပေးခြင်း/စက်ချိတ်အမည်များ.h"
#include "ခေါ်လုပ်.h"
extern int main(int,char **);
static char ပေးအချက်အခင်းအကျင်း[8][256];
int သုံးစွဲသူစတင်(int 미사용값){
    (void)미사용값;char *ပေးအချက်စာရင်း[9];int ပေးအချက်များအရေအတွက်=သုံးစွဲသူခေါ်လုပ်(15,UINTPTR_MAX,0,0,0,0,0);
    if(ပေးအချက်များအရေအတွက်<0||ပေးအချက်များအရေအတွက်>8)return 126;
    for(int အစဉ်အမှတ်=0;အစဉ်အမှတ်<ပေးအချက်များအရေအတွက်;အစဉ်အမှတ်++){if(သုံးစွဲသူခေါ်လုပ်(15,အစဉ်အမှတ်,(uintptr_t)ပေးအချက်အခင်းအကျင်း[အစဉ်အမှတ်],256,0,0,0)<0)return 126;ပေးအချက်စာရင်း[အစဉ်အမှတ်]=ပေးအချက်အခင်းအကျင်း[အစဉ်အမှတ်];}ပေးအချက်စာရင်း[ပေးအချက်များအရေအတွက်]=0;
    return main(ပေးအချက်များအရေအတွက်,ပေးအချက်စာရင်း);
}
void *memset(void*ဒေတာနေရာ,int အက္ခရာကုဒ်,size_t အရေအတွက်){unsigned char*ဦးတည်ရာဒေတာ=ဒေတာနေရာ;while(အရေအတွက်--)*ဦးတည်ရာဒေတာ++=အက္ခရာကုဒ်;return ဒေတာနေရာ;}
void *memcpy(void*ဦးတည်ရာဒေတာ,const void*အက္ခရာစဉ်ဒေတာ,size_t အရေအတွက်){unsigned char*ပထမတန်ဖိုး=ဦးတည်ရာဒေတာ;const unsigned char*ဒုတိယတန်ဖိုး=အက္ခရာစဉ်ဒေတာ;while(အရေအတွက်--)*ပထမတန်ဖိုး++=*ဒုတိယတန်ဖိုး++;return ဦးတည်ရာဒေတာ;}
/* 게스트 ELF는 16 KiB 이하: 두 이름이 같은 SVC 본문을 복제하지 않게 한다. */
__attribute__((noinline)) int pk_rectangle(unsigned xတည်နေရာအမှတ်,unsigned yတည်နေရာအမှတ်,unsigned အနံတန်ဖိုး,unsigned အမြင့်တန်ဖိုး,unsigned ပုံမှတ်အရောင်){return မျက်နှာပြင်စတုဂံ(xတည်နေရာအမှတ်,yတည်နေရာအမှတ်,အနံတန်ဖိုး,အမြင့်တန်ဖိုး,ပုံမှတ်အရောင်);}
__attribute__((noinline)) unsigned pk_ticks_ms(void){return သုံးစွဲသူခေါ်လုပ်(7,0,0,0,0,0,0);}
__attribute__((noinline)) int pk_graphics_wait(void){return 화면키기다리기();}
int စတုဂံဆွဲ(unsigned အလျားတည်နေရာ,unsigned ဒေါင်လိုက်တည်နေရာ,unsigned အနံတန်ဖိုး,unsigned အမြင့်တန်ဖိုး,unsigned ပုံမှတ်အရောင်){return pk_rectangle(အလျားတည်နေရာ,ဒေါင်လိုက်တည်နေရာ,အနံတန်ဖိုး,အမြင့်တန်ဖိုး,ပုံမှတ်အရောင်);}
unsigned မီလီစက္ကန့်(void){return pk_ticks_ms();}
int 그림기다리기(void){return pk_graphics_wait();}
int မျက်နှာပြင်အနံ(void){return မျက်နှာပြင်အနံဖတ်();}
int မျက်နှာပြင်အမြင့်(void){return မျက်နှာပြင်အမြင့်ဖတ်();}

extern __typeof__(သုံးစွဲသူစတင်) user_start __attribute__((alias("သုံးစွဲသူစတင်")));
