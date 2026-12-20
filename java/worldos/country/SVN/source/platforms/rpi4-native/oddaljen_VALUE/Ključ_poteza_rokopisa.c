#include "oddaljen_VALUE.h"
#include <string.h>
#include "두벌식표.h"
static unsigned nadzor_VALUE,tipka_SHIFT,한글;
typedef struct {unsigned 첫,sredina,끝;} 조합상태;
static 조합상태 조합,LOG_zapis[16];
static unsigned LOG_COUNT;
void potrjevanje_oddaljen_Ključ(void){memset(&조합,0,sizeof(조합));LOG_COUNT=0;}
void inicializirati_oddaljen_Ključ_poteza_rokopisa(void){nadzor_VALUE=tipka_SHIFT=한글=0;potrjevanje_oddaljen_Ključ();}
static void 글넣기(unsigned VALUE){
    unsigned char Besedilo[4];unsigned 수;
    if(VALUE<128){Besedilo[0]=VALUE;수=1;}else if(VALUE<2048){Besedilo[0]=0xc0|(VALUE>>6);Besedilo[1]=0x80|(VALUE&63);수=2;}
    else if(VALUE<65536){Besedilo[0]=0xe0|(VALUE>>12);Besedilo[1]=0x80|((VALUE>>6)&63);Besedilo[2]=0x80|(VALUE&63);수=3;}
    else{Besedilo[0]=0xf0|(VALUE>>18);Besedilo[1]=0x80|((VALUE>>12)&63);Besedilo[2]=0x80|((VALUE>>6)&63);Besedilo[3]=0x80|(VALUE&63);수=4;}
    원격입력넣기(Besedilo,수);
}
static int FIND_vnos(const unsigned *vnos_Seznam,unsigned 수,unsigned VALUE){for(unsigned 순번=0;순번<수;순번++)if(vnos_Seznam[순번]==VALUE)return 순번;return -1;}
static unsigned FIND_dvojnik(const unsigned iskalna_tabela[][3],unsigned 수,unsigned 가,unsigned SECOND_operand){for(unsigned 순번=0;순번<수;순번++)if(iskalna_tabela[순번][0]==가&&iskalna_tabela[순번][1]==SECOND_operand)return iskalna_tabela[순번][2];return 0;}
static unsigned 조합글(void){
    if(조합.첫&&조합.sredina)return 0xac00+(FIND_vnos(첫소리목록,19,조합.첫)*21+FIND_vnos(가운뎃소리목록,21,조합.sredina))*28+(조합.끝?FIND_vnos(끝소리목록,28,조합.끝):0);
    return 조합.첫?조합.첫:조합.sredina;
}
static int 한글넣기(unsigned Ključ_poteza_rokopisa){
    unsigned 자모=0;for(unsigned 순번=0;순번<sizeof(Ključ_Krmarjenje)/sizeof(Ključ_Krmarjenje[0]);순번++)if(Ključ_Krmarjenje[순번][0]==Ključ_poteza_rokopisa)자모=Ključ_Krmarjenje[순번][1];
    if(!자모&&Ključ_poteza_rokopisa>='A'&&Ključ_poteza_rokopisa<='Z')return 한글넣기(Ključ_poteza_rokopisa+32);if(!자모)return 0;
    unsigned 이전=조합글(),potrjevanje_VALUE=0;조합상태 전=조합;
    if(LOG_COUNT<16)LOG_zapis[LOG_COUNT++]=전;
    if(FIND_vnos(첫소리목록,19,자모)>=0){
        if(조합.첫&&조합.sredina&&!조합.끝&&FIND_vnos(끝소리목록,28,자모)>=0)조합.끝=자모;
        else{unsigned prekrivni_element_VALUE=FIND_dvojnik(겹끝소리,11,조합.끝,자모);if(조합.끝&&prekrivni_element_VALUE)조합.끝=prekrivni_element_VALUE;
            else{potrjevanje_VALUE=이전;potrjevanje_oddaljen_Ključ();조합.첫=자모;LOG_COUNT=1;memset(LOG_zapis,0,sizeof(조합상태));}}
    }else if(조합.끝){
        unsigned levi=0,RIGHT=조합.끝;for(unsigned 순번=0;순번<11;순번++)if(겹끝소리[순번][2]==조합.끝){levi=겹끝소리[순번][0];RIGHT=겹끝소리[순번][1];break;}
        조합.끝=levi;potrjevanje_VALUE=조합글();potrjevanje_oddaljen_Ključ();조합.첫=RIGHT;조합.sredina=자모;LOG_COUNT=2;
        memset(LOG_zapis,0,2*sizeof(조합상태));LOG_zapis[1].첫=RIGHT;
    }else if(조합.sredina){unsigned prekrivni_element_VALUE=FIND_dvojnik(겹가운뎃소리,7,조합.sredina,자모);
        if(prekrivni_element_VALUE)조합.sredina=prekrivni_element_VALUE;else{potrjevanje_VALUE=이전;potrjevanje_oddaljen_Ključ();조합.sredina=자모;LOG_COUNT=1;memset(LOG_zapis,0,sizeof(조합상태));}
    }else 조합.sredina=자모;
    if(이전)글넣기(127);if(potrjevanje_VALUE)글넣기(potrjevanje_VALUE);unsigned NOW_VALUE=조합글();if(NOW_VALUE)글넣기(NOW_VALUE);return 1;
}
void oddaljen_Ključ_poteza_rokopisa(unsigned simbol,int pritisniti_VALUE){
    if(simbol==0xffe3||simbol==0xffe4){nadzor_VALUE=pritisniti_VALUE;return;}
    if(simbol==0xffe1||simbol==0xffe2){tipka_SHIFT=pritisniti_VALUE;return;}
    if(!pritisniti_VALUE)return;
    if(simbol==0xffc6||simbol==0xff31||(simbol==32&&tipka_SHIFT&&!nadzor_VALUE)){
        potrjevanje_oddaljen_Ključ();한글=!한글;unsigned char dogodek[]={30,3,한글,0,0,0,0};원격입력넣기(dogodek,7);return;
    }
    if(simbol==0xff08&&한글&&!nadzor_VALUE&&LOG_COUNT){조합=LOG_zapis[--LOG_COUNT];글넣기(127);unsigned Besedilo=조합글();if(Besedilo)글넣기(Besedilo);return;}
    if(한글&&!nadzor_VALUE&&simbol<128&&한글넣기(simbol))return;
    potrjevanje_oddaljen_Ključ();
    if((nadzor_VALUE&&tipka_SHIFT&&(simbol=='t'||simbol=='T'))||simbol==0xffc3||simbol==0xffc9){unsigned char dogodek[]={30,2,simbol==0xffc3?2:simbol==0xffc9?3:1,0,0,0,0};원격입력넣기(dogodek,7);return;}
    const char *Posebno=simbol==0xff08?"\177":simbol==0xff09?"\t":simbol==0xff0d?"\r":simbol==0xff1b?"\033":
        simbol==0xffff?"\033[3~":simbol==0xff50?"\033[H":simbol==0xff57?"\033[F":simbol==0xff51?"\033[D":
        simbol==0xff52?"\033[A":simbol==0xff53?"\033[C":simbol==0xff54?"\033[B":simbol==0xff55?"\033[5~":simbol==0xff56?"\033[6~":0;
    if(Posebno){원격입력넣기((const unsigned char*)Posebno,strlen(Posebno));return;}
    unsigned VALUE=(simbol&0xff000000)==0x01000000?simbol&0xffffff:simbol;
    if(VALUE>0x10ffff||(VALUE>=0xd800&&VALUE<=0xdfff)||(simbol>=0xff00&&simbol<0x1000000))return;
    if(nadzor_VALUE){if(VALUE>='a'&&VALUE<='z')VALUE-=96;else if(VALUE>='A'&&VALUE<='Z')VALUE-=64;}
    글넣기(VALUE);
}
