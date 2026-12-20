#include "예제규약.h"
int main(void) {
    const char 자료[]="C tabularium_informaticum: la 😀\n";
    int tabularium_informaticum=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(tabularium_informaticum<0)return 1;
    if(파일자료쓰기(tabularium_informaticum,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(tabularium_informaticum,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int longitūdō=파일자료읽기(tabularium_informaticum,읽은글,sizeof(읽은글)-1);
    파일닫기(tabularium_informaticum);
    if(longitūdō!=sizeof(자료)-1)return 4;
    for(int numerus=0;numerus<longitūdō;numerus++)if(자료[numerus]!=읽은글[numerus])return 5;
    return 출력(읽은글);
}
