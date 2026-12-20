#include "ungasittuq_atuutilik.h"
#include <string.h>
#include "두벌식표.h"
static unsigned aulattivik_atuutilik,SHIFT_naqigaq,한글;
typedef struct {unsigned 첫,ᕿᑎᖅ,끝;} 조합상태;
static 조합상태 조합,papattivik_sanimukutaak[16];
static unsigned 기록수;
void 원격글쇠확정(void){memset(&조합,0,sizeof(조합));기록수=0;}
void 원격글쇠초기화(void){aulattivik_atuutilik=SHIFT_naqigaq=한글=0;원격글쇠확정();}
static void 글넣기(unsigned atuutilik){
    unsigned char titiqqaq[4];unsigned ᓈᓴᐅᑦ;
    if(atuutilik<128){titiqqaq[0]=atuutilik;ᓈᓴᐅᑦ=1;}else if(atuutilik<2048){titiqqaq[0]=0xc0|(atuutilik>>6);titiqqaq[1]=0x80|(atuutilik&63);ᓈᓴᐅᑦ=2;}
    else if(atuutilik<65536){titiqqaq[0]=0xe0|(atuutilik>>12);titiqqaq[1]=0x80|((atuutilik>>6)&63);titiqqaq[2]=0x80|(atuutilik&63);ᓈᓴᐅᑦ=3;}
    else{titiqqaq[0]=0xf0|(atuutilik>>18);titiqqaq[1]=0x80|((atuutilik>>12)&63);titiqqaq[2]=0x80|((atuutilik>>6)&63);titiqqaq[3]=0x80|(atuutilik&63);ᓈᓴᐅᑦ=4;}
    원격입력넣기(titiqqaq,ᓈᓴᐅᑦ);
}
static int nanili_Iliniku(const unsigned *Iliniku_Titiqpalliagaq,unsigned ᓈᓴᐅᑦ,unsigned atuutilik){for(unsigned 순번=0;순번<ᓈᓴᐅᑦ;순번++)if(Iliniku_Titiqpalliagaq[순번]==atuutilik)return 순번;return -1;}
static unsigned 겹찾기(const unsigned 표[][3],unsigned ᓈᓴᐅᑦ,unsigned 가,unsigned 나){for(unsigned 순번=0;순번<ᓈᓴᐅᑦ;순번++)if(표[순번][0]==가&&표[순번][1]==나)return 표[순번][2];return 0;}
static unsigned 조합글(void){
    if(조합.첫&&조합.ᕿᑎᖅ)return 0xac00+(nanili_Iliniku(첫소리목록,19,조합.첫)*21+nanili_Iliniku(가운뎃소리목록,21,조합.ᕿᑎᖅ))*28+(조합.끝?nanili_Iliniku(끝소리목록,28,조합.끝):0);
    return 조합.첫?조합.첫:조합.ᕿᑎᖅ;
}
static int 한글넣기(unsigned 글쇠){
    unsigned 자모=0;for(unsigned 순번=0;순번<sizeof(naqigaq_ilinganinga)/sizeof(naqigaq_ilinganinga[0]);순번++)if(naqigaq_ilinganinga[순번][0]==글쇠)자모=naqigaq_ilinganinga[순번][1];
    if(!자모&&글쇠>='A'&&글쇠<='Z')return 한글넣기(글쇠+32);if(!자모)return 0;
    unsigned 이전=조합글(),확정=0;조합상태 전=조합;
    if(기록수<16)papattivik_sanimukutaak[기록수++]=전;
    if(nanili_Iliniku(첫소리목록,19,자모)>=0){
        if(조합.첫&&조합.ᕿᑎᖅ&&!조합.끝&&nanili_Iliniku(끝소리목록,28,자모)>=0)조합.끝=자모;
        else{unsigned 겹=겹찾기(겹끝소리,11,조합.끝,자모);if(조합.끝&&겹)조합.끝=겹;
            else{확정=이전;원격글쇠확정();조합.첫=자모;기록수=1;memset(papattivik_sanimukutaak,0,sizeof(조합상태));}}
    }else if(조합.끝){
        unsigned 왼쪽=0,오른쪽=조합.끝;for(unsigned 순번=0;순번<11;순번++)if(겹끝소리[순번][2]==조합.끝){왼쪽=겹끝소리[순번][0];오른쪽=겹끝소리[순번][1];break;}
        조합.끝=왼쪽;확정=조합글();원격글쇠확정();조합.첫=오른쪽;조합.ᕿᑎᖅ=자모;기록수=2;
        memset(papattivik_sanimukutaak,0,2*sizeof(조합상태));papattivik_sanimukutaak[1].첫=오른쪽;
    }else if(조합.ᕿᑎᖅ){unsigned 겹=겹찾기(겹가운뎃소리,7,조합.ᕿᑎᖅ,자모);
        if(겹)조합.ᕿᑎᖅ=겹;else{확정=이전;원격글쇠확정();조합.ᕿᑎᖅ=자모;기록수=1;memset(papattivik_sanimukutaak,0,sizeof(조합상태));}
    }else 조합.ᕿᑎᖅ=자모;
    if(이전)글넣기(127);if(확정)글넣기(확정);unsigned 지금=조합글();if(지금)글넣기(지금);return 1;
}
void 원격글쇠(unsigned 기호,int 누름){
    if(기호==0xffe3||기호==0xffe4){aulattivik_atuutilik=누름;return;}
    if(기호==0xffe1||기호==0xffe2){SHIFT_naqigaq=누름;return;}
    if(!누름)return;
    if(기호==0xffc6||기호==0xff31||(기호==32&&SHIFT_naqigaq&&!aulattivik_atuutilik)){
        원격글쇠확정();한글=!한글;unsigned char piniku[]={30,3,한글,0,0,0,0};원격입력넣기(piniku,7);return;
    }
    if(기호==0xff08&&한글&&!aulattivik_atuutilik&&기록수){조합=papattivik_sanimukutaak[--기록수];글넣기(127);unsigned titiqqaq=조합글();if(titiqqaq)글넣기(titiqqaq);return;}
    if(한글&&!aulattivik_atuutilik&&기호<128&&한글넣기(기호))return;
    원격글쇠확정();
    if((aulattivik_atuutilik&&SHIFT_naqigaq&&(기호=='t'||기호=='T'))||기호==0xffc3||기호==0xffc9){unsigned char piniku[]={30,2,기호==0xffc3?2:기호==0xffc9?3:1,0,0,0,0};원격입력넣기(piniku,7);return;}
    const char *특수=기호==0xff08?"\177":기호==0xff09?"\t":기호==0xff0d?"\r":기호==0xff1b?"\033":
        기호==0xffff?"\033[3~":기호==0xff50?"\033[H":기호==0xff57?"\033[F":기호==0xff51?"\033[D":
        기호==0xff52?"\033[A":기호==0xff53?"\033[C":기호==0xff54?"\033[B":기호==0xff55?"\033[5~":기호==0xff56?"\033[6~":0;
    if(특수){원격입력넣기((const unsigned char*)특수,strlen(특수));return;}
    unsigned atuutilik=(기호&0xff000000)==0x01000000?기호&0xffffff:기호;
    if(atuutilik>0x10ffff||(atuutilik>=0xd800&&atuutilik<=0xdfff)||(기호>=0xff00&&기호<0x1000000))return;
    if(aulattivik_atuutilik){if(atuutilik>='a'&&atuutilik<='z')atuutilik-=96;else if(atuutilik>='A'&&atuutilik<='Z')atuutilik-=64;}
    글넣기(atuutilik);
}
