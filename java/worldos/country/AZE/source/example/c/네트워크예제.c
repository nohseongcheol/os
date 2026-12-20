#include "예제규약.h"
#include <통신규약.h>
int main(int arqument_COUNT,char **인수) {
    if(arqument_COUNT!=2)return çıxış("사용법: ./네트워크 UDP창구번호\n");
    unsigned port_VALUE=0;for(int 수=0;인수[1][수];수++) {
        if(인수[1][수]<'0'||인수[1][수]>'9')return 2;
        port_VALUE=port_VALUE*10+인수[1][수]-'0';if(port_VALUE>65535)return 2;
    }
    if(!port_VALUE)return 2;
    int 종단=통신종단점만들기(bulud_Ailə,전문통신,전문전송규약);if(종단<0)return 3;
    struct 인터넷통신주소 ünvan={0};ünvan.ünvan_Ailə=bulud_Ailə;
    if(BIND_ünvan(종단,(struct 통신주소 *)&ünvan,sizeof(ünvan))<0)return 4;
    ünvan.접속번호=망차례짧은수(port_VALUE);ünvan.İnternet_ünvanı.ünvan_VALUE=Şəbəkə_tam_ədəd(0x0a000202);
    const char 전문[]="C UDP Azerbaijani";
    if(자료전문보내기(종단,전문,sizeof(전문)-1,0,(struct 통신주소 *)&ünvan,sizeof(ünvan))!=sizeof(전문)-1)return 5;
    char cavab[512];unsigned İcra_Et=millisaniyə();int RECEIVED_COUNT;
    do {
        RECEIVED_COUNT=자료전문받기(종단,cavab,sizeof(cavab),0,0,0);
        if(RECEIVED_COUNT<0&&오류번호!=다시시도오류)return 6;
    } while(RECEIVED_COUNT<0&&(unsigned)(millisaniyə()-İcra_Et)<700);
    bağlamaq_fayl(종단);if(RECEIVED_COUNT!=sizeof(전문)-1)return 7;
    for(int 수=0;수<RECEIVED_COUNT;수++)if(전문[수]!=cavab[수])return 8;
    return çıxış("C 네트워크 yoxlamaq: UDP Azerbaijani\n");
}
