#include "예제규약.h"
#include <통신규약.h>
int main(int argument_COUNT,char **인수) {
    if(argument_COUNT!=2)return Afvoer("사용법: ./네트워크 UDP창구번호\n");
    unsigned ombou_VALUE=0;for(int aantal=0;인수[1][aantal];aantal++) {
        if(인수[1][aantal]<'0'||인수[1][aantal]>'9')return 2;
        ombou_VALUE=ombou_VALUE*10+인수[1][aantal]-'0';if(ombou_VALUE>65535)return 2;
    }
    if(!ombou_VALUE)return 2;
    int 종단=통신종단점만들기(wolk_Gesin,전문통신,전문전송규약);if(종단<0)return 3;
    struct 인터넷통신주소 adres={0};adres.adres_Gesin=wolk_Gesin;
    if(BIND_adres(종단,(struct 통신주소 *)&adres,sizeof(adres))<0)return 4;
    adres.Poortnommer=망차례짧은수(ombou_VALUE);adres.internetadres.adres_VALUE=Netwerk_heelgetal(0x0a000202);
    const char 전문[]="C UDP af";
    if(자료전문보내기(종단,전문,sizeof(전문)-1,0,(struct 통신주소 *)&adres,sizeof(adres))!=sizeof(전문)-1)return 5;
    char antwoord[512];unsigned Loop=millisekonde();int RECEIVED_COUNT;
    do {
        RECEIVED_COUNT=자료전문받기(종단,antwoord,sizeof(antwoord),0,0,0);
        if(RECEIVED_COUNT<0&&오류번호!=다시시도오류)return 6;
    } while(RECEIVED_COUNT<0&&(unsigned)(millisekonde()-Loop)<700);
    sluit_lêer(종단);if(RECEIVED_COUNT!=sizeof(전문)-1)return 7;
    for(int aantal=0;aantal<RECEIVED_COUNT;aantal++)if(전문[aantal]!=antwoord[aantal])return 8;
    return Afvoer("C 네트워크 verifieer: UDP af\n");
}
