#include "예제규약.h"
int main(void) {
    const char 자료[]="C Dosya: lzz 😀\n";
    int Dosya=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Dosya<0)return 1;
    if(파일자료쓰기(Dosya,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(Dosya,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int gunbżenoba=파일자료읽기(Dosya,읽은글,sizeof(읽은글)-1);
    파일닫기(Dosya);
    if(gunbżenoba!=sizeof(자료)-1)return 4;
    for(int k_oreʒxala=0;k_oreʒxala<gunbżenoba;k_oreʒxala++)if(자료[k_oreʒxala]!=읽은글[k_oreʒxala])return 5;
    return 출력(읽은글);
}
