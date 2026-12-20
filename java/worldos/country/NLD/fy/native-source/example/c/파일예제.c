#include "예제규약.h"
int main(void) {
    const char 자료[]="C Bestân: fy 😀\n";
    int Bestân=Iepenje_triem("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Bestân<0)return 1;
    if(파일자료쓰기(Bestân,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(Bestân,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int lingtemaat=파일자료읽기(Bestân,읽은글,sizeof(읽은글)-1);
    파일닫기(Bestân);
    if(lingtemaat!=sizeof(자료)-1)return 4;
    for(int nûmer=0;nûmer<lingtemaat;nûmer++)if(자료[nûmer]!=읽은글[nûmer])return 5;
    return Utkomst(읽은글);
}
