#include "예제규약.h"
int main(void) {
    const char 자료[]="C Rakitra: Malagasy 😀\n";
    int Rakitra=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Rakitra<0)return 1;
    if(파일자료쓰기(Rakitra,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(Rakitra,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int halavana=파일자료읽기(Rakitra,읽은글,sizeof(읽은글)-1);
    파일닫기(Rakitra);
    if(halavana!=sizeof(자료)-1)return 4;
    for(int nomerao=0;nomerao<halavana;nomerao++)if(자료[nomerao]!=읽은글[nomerao])return 5;
    return 출력(읽은글);
}
