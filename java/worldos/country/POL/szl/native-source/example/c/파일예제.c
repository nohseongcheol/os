#include "예제규약.h"
int main(void) {
    const char 자료[]="C Zbiōr: szl 😀\n";
    int Zbiōr=Ôtwōrz_zbiōr("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Zbiōr<0)return 1;
    if(파일자료쓰기(Zbiōr,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(Zbiōr,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int dugość=파일자료읽기(Zbiōr,읽은글,sizeof(읽은글)-1);
    파일닫기(Zbiōr);
    if(dugość!=sizeof(자료)-1)return 4;
    for(int ličba=0;ličba<dugość;ličba++)if(자료[ličba]!=읽은글[ličba])return 5;
    return Wychōd(읽은글);
}
