#include "예제규약.h"
#include <통신규약.h>
int main(int 인수수,char **Arguminten) {
    if(인수수!=2)return Utkomst("사용법: ./네트워크 UDP창구번호\n");
    unsigned 창구=0;for(int nûmer=0;Arguminten[1][nûmer];nûmer++) {
        if(Arguminten[1][nûmer]<'0'||Arguminten[1][nûmer]>'9')return 2;
        창구=창구*10+Arguminten[1][nûmer]-'0';if(창구>65535)return 2;
    }
    if(!창구)return 2;
    int 종단=통신종단점만들기(인터넷주소갈래,전문통신,전문전송규약);if(종단<0)return 3;
    struct 인터넷통신주소 Adres={0};Adres.주소갈래=인터넷주소갈래;
    if(통신주소묶기(종단,(struct 통신주소 *)&Adres,sizeof(Adres))<0)return 4;
    Adres.Poartenûmer=망차례짧은수(창구);Adres.인터넷주소.주소값=망차례정수(0x0a000202);
    const char 전문[]="C UDP fy";
    if(자료전문보내기(종단,전문,sizeof(전문)-1,0,(struct 통신주소 *)&Adres,sizeof(Adres))!=sizeof(전문)-1)return 5;
    char 응답[512];unsigned Start=millisekonde();int 받은수;
    do {
        받은수=자료전문받기(종단,응답,sizeof(응답),0,0,0);
        if(받은수<0&&오류번호!=다시시도오류)return 6;
    } while(받은수<0&&(unsigned)(millisekonde()-Start)<700);
    파일닫기(종단);if(받은수!=sizeof(전문)-1)return 7;
    for(int nûmer=0;nûmer<받은수;nûmer++)if(전문[nûmer]!=응답[nûmer])return 8;
    return Utkomst("C 네트워크 확인: UDP fy\n");
}
