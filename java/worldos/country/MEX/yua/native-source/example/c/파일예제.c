#include "예제규약.h"
int main(void) {
    const char 자료[]="C Aarchiboj: yua 😀\n";
    int Aarchiboj=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Aarchiboj<0)return 1;
    if(파일자료쓰기(Aarchiboj,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(Aarchiboj,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int chowakil=파일자료읽기(Aarchiboj,읽은글,sizeof(읽은글)-1);
    파일닫기(Aarchiboj);
    if(chowakil!=sizeof(자료)-1)return 4;
    for(int xook=0;xook<chowakil;xook++)if(자료[xook]!=읽은글[xook])return 5;
    return 출력(읽은글);
}
