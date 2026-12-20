#include "예제규약.h"
int main(void) {
    const char 자료[]="C Fichye: Haitian 😀\n";
    int Fichye=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Fichye<0)return 1;
    if(파일자료쓰기(Fichye,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(Fichye,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int longè=파일자료읽기(Fichye,읽은글,sizeof(읽은글)-1);
    파일닫기(Fichye);
    if(longè!=sizeof(자료)-1)return 4;
    for(int nimewo=0;nimewo<longè;nimewo++)if(자료[nimewo]!=읽은글[nimewo])return 5;
    return 출력(읽은글);
}
