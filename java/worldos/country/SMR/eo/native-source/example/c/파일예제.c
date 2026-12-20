#include "예제규약.h"
int main(void) {
    const char datumo[]="C Dosiero: eo 😀\n";
    int Dosiero=Malfermi_dosieron("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Dosiero<0)return 1;
    if(파일자료쓰기(Dosiero,datumo,sizeof(datumo)-1)!=sizeof(datumo)-1)return 2;
    if(파일위치옮기기(Dosiero,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int longo=파일자료읽기(Dosiero,읽은글,sizeof(읽은글)-1);
    파일닫기(Dosiero);
    if(longo!=sizeof(datumo)-1)return 4;
    for(int nombro=0;nombro<longo;nombro++)if(datumo[nombro]!=읽은글[nombro])return 5;
    return Eligo(읽은글);
}
