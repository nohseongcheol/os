#include "예제규약.h"
int main(void) {
    const char 자료[]="C Dataja: hsb 😀\n";
    int Dataja=Dataju_wočinić("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Dataja<0)return 1;
    if(파일자료쓰기(Dataja,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(Dataja,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int dołhota=파일자료읽기(Dataja,읽은글,sizeof(읽은글)-1);
    파일닫기(Dataja);
    if(dołhota!=sizeof(자료)-1)return 4;
    for(int čisło=0;čisło<dołhota;čisło++)if(자료[čisło]!=읽은글[čisło])return 5;
    return Wudaće(읽은글);
}
