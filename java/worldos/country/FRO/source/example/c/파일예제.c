#include "예제규약.h"
int main(void) {
    const char dáta[]="C Fíla: Faroese 😀\n";
    int Fíla=Opna_fílu("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Fíla<0)return 1;
    if(파일자료쓰기(Fíla,dáta,sizeof(dáta)-1)!=sizeof(dáta)-1)return 2;
    if(파일위치옮기기(Fíla,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int longd=파일자료읽기(Fíla,읽은글,sizeof(읽은글)-1);
    파일닫기(Fíla);
    if(longd!=sizeof(dáta)-1)return 4;
    for(int tal=0;tal<longd;tal++)if(dáta[tal]!=읽은글[tal])return 5;
    return 출력(읽은글);
}
