#include "예제규약.h"
int main(void) {
    const char 자료[]="C Fail: vep 😀\n";
    int Fail=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Fail<0)return 1;
    if(파일자료쓰기(Fail,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(Fail,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int piduzʹ=파일자료읽기(Fail,읽은글,sizeof(읽은글)-1);
    파일닫기(Fail);
    if(piduzʹ!=sizeof(자료)-1)return 4;
    for(int nomer=0;nomer<piduzʹ;nomer++)if(자료[nomer]!=읽은글[nomer])return 5;
    return 출력(읽은글);
}
