#include "예제규약.h"
int main(void) {
    const char 자료[]="C File: vec 😀\n";
    int File=Verzi_file("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(File<0)return 1;
    if(파일자료쓰기(File,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(File,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int longhesa=파일자료읽기(File,읽은글,sizeof(읽은글)-1);
    파일닫기(File);
    if(longhesa!=sizeof(자료)-1)return 4;
    for(int nùmaro=0;nùmaro<longhesa;nùmaro++)if(자료[nùmaro]!=읽은글[nùmaro])return 5;
    return 출력(읽은글);
}
