#include "예제규약.h"
int main(void) {
    const char 자료[]="C Figure: fur 😀\n";
    int Figure=Vierç_file("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Figure<0)return 1;
    if(파일자료쓰기(Figure,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(Figure,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int 길이=파일자료읽기(Figure,읽은글,sizeof(읽은글)-1);
    파일닫기(Figure);
    if(길이!=sizeof(자료)-1)return 4;
    for(int numar=0;numar<길이;numar++)if(자료[numar]!=읽은글[numar])return 5;
    return Jessude(읽은글);
}
