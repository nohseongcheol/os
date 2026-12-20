#include "예제규약.h"
int main(void) {
    const char nheeghyn[]="C COADAN: gv 😀\n";
    int COADAN=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(COADAN<0)return 1;
    if(파일자료쓰기(COADAN,nheeghyn,sizeof(nheeghyn)-1)!=sizeof(nheeghyn)-1)return 2;
    if(파일위치옮기기(COADAN,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int 길이=파일자료읽기(COADAN,읽은글,sizeof(읽은글)-1);
    파일닫기(COADAN);
    if(길이!=sizeof(nheeghyn)-1)return 4;
    for(int earroo=0;earroo<길이;earroo++)if(nheeghyn[earroo]!=읽은글[earroo])return 5;
    return 출력(읽은글);
}
