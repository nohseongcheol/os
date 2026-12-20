#include "예제규약.h"
#include <통신규약.h>
int main(int 인수수,char **인수) {
    if(인수수!=2)return 출력("사용법: ./네트워크 UDP창구번호\n");
    unsigned kapputigaq_atuutilik=0;for(int ᓈᓴᐅᑦ=0;인수[1][ᓈᓴᐅᑦ];ᓈᓴᐅᑦ++) {
        if(인수[1][ᓈᓴᐅᑦ]<'0'||인수[1][ᓈᓴᐅᑦ]>'9')return 2;
        kapputigaq_atuutilik=kapputigaq_atuutilik*10+인수[1][ᓈᓴᐅᑦ]-'0';if(kapputigaq_atuutilik>65535)return 2;
    }
    if(!kapputigaq_atuutilik)return 2;
    int 종단=통신종단점만들기(cloud_illumiuqatigiit,전문통신,전문전송규약);if(종단<0)return 3;
    struct 인터넷통신주소 turaarut={0};turaarut.turaarut_illumiuqatigiit=cloud_illumiuqatigiit;
    if(unittilli_turaarut(종단,(struct 통신주소 *)&turaarut,sizeof(turaarut))<0)return 4;
    turaarut.접속번호=망차례짧은수(kapputigaq_atuutilik);turaarut.Ikiaqqivikkut_turaarut.turaarut_atuutilik=Kasuqatigiitsimajut_naasaut(0x0a000202);
    const char 전문[]="C UDP iu";
    if(자료전문보내기(종단,전문,sizeof(전문)-1,0,(struct 통신주소 *)&turaarut,sizeof(turaarut))!=sizeof(전문)-1)return 5;
    char 응답[512];unsigned 시작=밀리초();int 받은수;
    do {
        받은수=자료전문받기(종단,응답,sizeof(응답),0,0,0);
        if(받은수<0&&오류번호!=다시시도오류)return 6;
    } while(받은수<0&&(unsigned)(밀리초()-시작)<700);
    matuli_ini(종단);if(받은수!=sizeof(전문)-1)return 7;
    for(int ᓈᓴᐅᑦ=0;ᓈᓴᐅᑦ<받은수;ᓈᓴᐅᑦ++)if(전문[ᓈᓴᐅᑦ]!=응답[ᓈᓴᐅᑦ])return 8;
    return 출력("C 네트워크 nalunairli_1aacb54c: UDP iu\n");
}
