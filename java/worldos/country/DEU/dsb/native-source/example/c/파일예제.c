#include "예제규약.h"
int main(void) {
    const char 자료[]="C Dataja: dsb 😀\n";
    int Dataja=Dataju_wócyniś("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Dataja<0)return 1;
    if(파일자료쓰기(Dataja,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(Dataja,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int dłujkosć=파일자료읽기(Dataja,읽은글,sizeof(읽은글)-1);
    파일닫기(Dataja);
    if(dłujkosć!=sizeof(자료)-1)return 4;
    for(int numer=0;numer<dłujkosć;numer++)if(자료[numer]!=읽은글[numer])return 5;
    return Wudaśe(읽은글);
}
