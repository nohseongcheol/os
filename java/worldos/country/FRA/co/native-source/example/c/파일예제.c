#include "예제규약.h"
int main(void) {
    const char 자료[]="C Schedariu: co 😀\n";
    int Schedariu=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Schedariu<0)return 1;
    if(파일자료쓰기(Schedariu,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(Schedariu,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int 길이=파일자료읽기(Schedariu,읽은글,sizeof(읽은글)-1);
    파일닫기(Schedariu);
    if(길이!=sizeof(자료)-1)return 4;
    for(int numeru=0;numeru<길이;numeru++)if(자료[numeru]!=읽은글[numeru])return 5;
    return 출력(읽은글);
}
