#include "예제규약.h"
int main(void) {
    const char 자료[]="C Eemage: sco 😀\n";
    int Eemage=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Eemage<0)return 1;
    if(파일자료쓰기(Eemage,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(Eemage,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int lenth=파일자료읽기(Eemage,읽은글,sizeof(읽은글)-1);
    파일닫기(Eemage);
    if(lenth!=sizeof(자료)-1)return 4;
    for(int nummer=0;nummer<lenth;nummer++)if(자료[nummer]!=읽은글[nummer])return 5;
    return 출력(읽은글);
}
