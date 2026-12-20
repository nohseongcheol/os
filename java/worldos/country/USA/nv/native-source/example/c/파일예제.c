#include "예제규약.h"
int main(void) {
    const char 자료[]="C eʼelyaaígíí: nv 😀\n";
    int eʼelyaaígíí=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(eʼelyaaígíí<0)return 1;
    if(파일자료쓰기(eʼelyaaígíí,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(eʼelyaaígíí,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int nineezgo=파일자료읽기(eʼelyaaígíí,읽은글,sizeof(읽은글)-1);
    파일닫기(eʼelyaaígíí);
    if(nineezgo!=sizeof(자료)-1)return 4;
    for(int námboo=0;námboo<nineezgo;námboo++)if(자료[námboo]!=읽은글[námboo])return 5;
    return 출력(읽은글);
}
