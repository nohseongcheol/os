#include "예제규약.h"
int main(void) {
    const char 자료[]="C Failo: ki 😀\n";
    int Failo=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Failo<0)return 1;
    if(파일자료쓰기(Failo,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(Failo,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int ũraihu=파일자료읽기(Failo,읽은글,sizeof(읽은글)-1);
    파일닫기(Failo);
    if(ũraihu!=sizeof(자료)-1)return 4;
    for(int 수=0;수<ũraihu;수++)if(자료[수]!=읽은글[수])return 5;
    return 출력(읽은글);
}
