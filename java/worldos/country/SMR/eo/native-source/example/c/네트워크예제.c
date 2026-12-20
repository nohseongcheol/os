#include "예제규약.h"
#include <통신규약.h>
int main(int 인수수,char **Argumentoj) {
    if(인수수!=2)return Eligo("사용법: ./komputila_reto UDP창구번호\n");
    unsigned 창구=0;for(int nombro=0;Argumentoj[1][nombro];nombro++) {
        if(Argumentoj[1][nombro]<'0'||Argumentoj[1][nombro]>'9')return 2;
        창구=창구*10+Argumentoj[1][nombro]-'0';if(창구>65535)return 2;
    }
    if(!창구)return 2;
    int 종단=통신종단점만들기(인터넷주소갈래,전문통신,전문전송규약);if(종단<0)return 3;
    struct 인터넷통신주소 adreso={0};adreso.주소갈래=인터넷주소갈래;
    if(통신주소묶기(종단,(struct 통신주소 *)&adreso,sizeof(adreso))<0)return 4;
    adreso.Porda_numero=망차례짧은수(창구);adreso.인터넷주소.주소값=망차례정수(0x0a000202);
    const char 전문[]="C UDP eo";
    if(자료전문보내기(종단,전문,sizeof(전문)-1,0,(struct 통신주소 *)&adreso,sizeof(adreso))!=sizeof(전문)-1)return 5;
    char 응답[512];unsigned Ruli=milisekundo();int 받은수;
    do {
        받은수=자료전문받기(종단,응답,sizeof(응답),0,0,0);
        if(받은수<0&&오류번호!=다시시도오류)return 6;
    } while(받은수<0&&(unsigned)(milisekundo()-Ruli)<700);
    파일닫기(종단);if(받은수!=sizeof(전문)-1)return 7;
    for(int nombro=0;nombro<받은수;nombro++)if(전문[nombro]!=응답[nombro])return 8;
    return Eligo("C komputila_reto 확인: UDP eo\n");
}
