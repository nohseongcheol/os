#include "예제규약.h"
int main(void) {
    const char 자료[]="C Fiila: se 😀\n";
    int Fiila=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Fiila<0)return 1;
    if(파일자료쓰기(Fiila,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(Fiila,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int guhkkodat=파일자료읽기(Fiila,읽은글,sizeof(읽은글)-1);
    파일닫기(Fiila);
    if(guhkkodat!=sizeof(자료)-1)return 4;
    for(int nummar=0;nummar<guhkkodat;nummar++)if(자료[nummar]!=읽은글[nummar])return 5;
    return 출력(읽은글);
}
