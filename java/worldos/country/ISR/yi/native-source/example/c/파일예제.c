#include "예제규약.h"
int main(void) {
    const char דאַטן[]="C טעקע: yi 😀\n";
    int טעקע=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(טעקע<0)return 1;
    if(파일자료쓰기(טעקע,דאַטן,sizeof(דאַטן)-1)!=sizeof(דאַטן)-1)return 2;
    if(파일위치옮기기(טעקע,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int לענג=파일자료읽기(טעקע,읽은글,sizeof(읽은글)-1);
    파일닫기(טעקע);
    if(לענג!=sizeof(דאַטן)-1)return 4;
    for(int 수=0;수<לענג;수++)if(דאַטן[수]!=읽은글[수])return 5;
    return 출력(읽은글);
}
