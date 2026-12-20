#include "예제규약.h"
int main(void) {
    const char 자료[]="C archìviu: sc 😀\n";
    int archìviu=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(archìviu<0)return 1;
    if(파일자료쓰기(archìviu,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(archìviu,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int Longària=파일자료읽기(archìviu,읽은글,sizeof(읽은글)-1);
    파일닫기(archìviu);
    if(Longària!=sizeof(자료)-1)return 4;
    for(int numeru=0;numeru<Longària;numeru++)if(자료[numeru]!=읽은글[numeru])return 5;
    return 출력(읽은글);
}
