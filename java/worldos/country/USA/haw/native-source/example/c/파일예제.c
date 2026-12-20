#include "예제규약.h"
int main(void) {
    const char 자료[]="C Waihona: haw 😀\n";
    int Waihona=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Waihona<0)return 1;
    if(파일자료쓰기(Waihona,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(Waihona,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int lōʻihi=파일자료읽기(Waihona,읽은글,sizeof(읽은글)-1);
    파일닫기(Waihona);
    if(lōʻihi!=sizeof(자료)-1)return 4;
    for(int helu=0;helu<lōʻihi;helu++)if(자료[helu]!=읽은글[helu])return 5;
    return 출력(읽은글);
}
