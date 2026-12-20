#include "예제규약.h"
int main(void) {
    const char 자료[]="C File: ia 😀\n";
    int File=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(File<0)return 1;
    if(파일자료쓰기(File,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(File,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int longitude=파일자료읽기(File,읽은글,sizeof(읽은글)-1);
    파일닫기(File);
    if(longitude!=sizeof(자료)-1)return 4;
    for(int numero=0;numero<longitude;numero++)if(자료[numero]!=읽은글[numero])return 5;
    return Exito(읽은글);
}
