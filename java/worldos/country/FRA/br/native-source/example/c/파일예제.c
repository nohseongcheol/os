#include "예제규약.h"
int main(void) {
    const char 자료[]="C Restr: br 😀\n";
    int Restr=Digeriñ_ur_restr("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Restr<0)return 1;
    if(파일자료쓰기(Restr,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(Restr,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int hed=파일자료읽기(Restr,읽은글,sizeof(읽은글)-1);
    파일닫기(Restr);
    if(hed!=sizeof(자료)-1)return 4;
    for(int niver=0;niver<hed;niver++)if(자료[niver]!=읽은글[niver])return 5;
    return Ec_hankad(읽은글);
}
