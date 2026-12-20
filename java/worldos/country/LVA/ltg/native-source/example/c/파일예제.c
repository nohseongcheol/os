#include "예제규약.h"
int main(void) {
    const char 자료[]="C Fails: ltg 😀\n";
    int Fails=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Fails<0)return 1;
    if(파일자료쓰기(Fails,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(Fails,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int garums=파일자료읽기(Fails,읽은글,sizeof(읽은글)-1);
    파일닫기(Fails);
    if(garums!=sizeof(자료)-1)return 4;
    for(int numers=0;numers<garums;numers++)if(자료[numers]!=읽은글[numers])return 5;
    return 출력(읽은글);
}
