#include "예제규약.h"
int main(void) {
    const char 자료[]="C Fichero: an 😀\n";
    int Fichero=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Fichero<0)return 1;
    if(파일자료쓰기(Fichero,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(Fichero,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int Longaria=파일자료읽기(Fichero,읽은글,sizeof(읽은글)-1);
    파일닫기(Fichero);
    if(Longaria!=sizeof(자료)-1)return 4;
    for(int 수=0;수<Longaria;수++)if(자료[수]!=읽은글[수])return 5;
    return salida(읽은글);
}
