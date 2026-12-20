#include "예제규약.h"
int main(void) {
    const char тодэт[]="C Файл: udm 😀\n";
    int Файл=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(Файл<0)return 1;
    if(파일자료쓰기(Файл,тодэт,sizeof(тодэт)-1)!=sizeof(тодэт)-1)return 2;
    if(파일위치옮기기(Файл,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int кузьдалаез=파일자료읽기(Файл,읽은글,sizeof(읽은글)-1);
    파일닫기(Файл);
    if(кузьдалаез!=sizeof(тодэт)-1)return 4;
    for(int 수=0;수<кузьдалаез;수++)if(тодэт[수]!=읽은글[수])return 5;
    return 출력(읽은글);
}
