#include "../नामकरण/मशीन_लिंक_नावे.h"
#include "आवाहन.h"
extern int main(int,char **);
static char वितर्क_ऍरे[8][256];
int प्रयोक्ता_प्रारंभ(int नवापरलेले){
    (void)नवापरलेले;char *वितर्क_यादी[9];int वितर्क_संख्या_e5e1cf1c=प्रयोक्ता_आवाहन(15,UINTPTR_MAX,0,0,0,0,0);
    if(वितर्क_संख्या_e5e1cf1c<0||वितर्क_संख्या_e5e1cf1c>8)return 126;
    for(int क्रमांक_अनुक्रमणिका=0;क्रमांक_अनुक्रमणिका<वितर्क_संख्या_e5e1cf1c;क्रमांक_अनुक्रमणिका++){if(प्रयोक्ता_आवाहन(15,क्रमांक_अनुक्रमणिका,(uintptr_t)वितर्क_ऍरे[क्रमांक_अनुक्रमणिका],256,0,0,0)<0)return 126;वितर्क_यादी[क्रमांक_अनुक्रमणिका]=वितर्क_ऍरे[क्रमांक_अनुक्रमणिका];}वितर्क_यादी[वितर्क_संख्या_e5e1cf1c]=0;
    return main(वितर्क_संख्या_e5e1cf1c,वितर्क_यादी);
}
void *memset(void*डेटा_स्थान,int वर्ण_कोड,size_t आयटम_संख्या){unsigned char*गंतव्यस्थान_डेटा=डेटा_स्थान;while(आयटम_संख्या--)*गंतव्यस्थान_डेटा++=वर्ण_कोड;return डेटा_स्थान;}
void *memcpy(void*गंतव्यस्थान_डेटा,const void*स्ट्रींग_डेटा,size_t आयटम_संख्या){unsigned char*पहिले_मूल्य=गंतव्यस्थान_डेटा;const unsigned char*दुसरे_मूल्य=स्ट्रींग_डेटा;while(आयटम_संख्या--)*पहिले_मूल्य++=*दुसरे_मूल्य++;return गंतव्यस्थान_डेटा;}
/* 게스트 ELF는 16 KiB 이하: 두 이름이 같은 SVC 본문을 복제하지 않게 한다. */
__attribute__((noinline)) int pk_rectangle(unsigned आडवे_समन्वयीत,unsigned उभे_समन्वयीत,unsigned रुंदी_मूल्य,unsigned उंची_मूल्य,unsigned पिक्सेल_रंग){return पडदा_आयत(आडवे_समन्वयीत,उभे_समन्वयीत,रुंदी_मूल्य,उंची_मूल्य,पिक्सेल_रंग);}
__attribute__((noinline)) unsigned pk_ticks_ms(void){return प्रयोक्ता_आवाहन(7,0,0,0,0,0,0);}
__attribute__((noinline)) int pk_graphics_wait(void){return प्रतीक्षा_करा_साठी_पडदा_कळ();}
int आयत_आरेखित_करा(unsigned आडवे_स्थान,unsigned अनुलंब_स्थान,unsigned रुंदी_मूल्य,unsigned उंची_मूल्य,unsigned पिक्सेल_रंग){return pk_rectangle(आडवे_स्थान,अनुलंब_स्थान,रुंदी_मूल्य,उंची_मूल्य,पिक्सेल_रंग);}
unsigned मिलिसेकंद(void){return pk_ticks_ms();}
int प्रतीक्षा_करा_साठी_रेखांकन(void){return pk_graphics_wait();}
int पडदा_रुंदी(void){return पडदा_रुंदी_वाचा();}
int पडदा_उंची(void){return पडदा_उंची_वाचा();}

extern __typeof__(प्रयोक्ता_प्रारंभ) user_start __attribute__((alias("प्रयोक्ता_प्रारंभ")));
