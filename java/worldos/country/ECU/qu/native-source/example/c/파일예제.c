#include "예제규약.h"
int main(void) {
    const char 자료[]="C antañiqiq_khipu: qu 😀\n";
    int antañiqiq_khipu=파일열기("c.txt",읽고쓰기|없으면만들기|내용비우기,0600);
    if(antañiqiq_khipu<0)return 1;
    if(파일자료쓰기(antañiqiq_khipu,자료,sizeof(자료)-1)!=sizeof(자료)-1)return 2;
    if(파일위치옮기기(antañiqiq_khipu,0,처음기준)!=0)return 3;
    char 읽은글[128]={0};int karu_kay=파일자료읽기(antañiqiq_khipu,읽은글,sizeof(읽은글)-1);
    파일닫기(antañiqiq_khipu);
    if(karu_kay!=sizeof(자료)-1)return 4;
    for(int yupana=0;yupana<karu_kay;yupana++)if(자료[yupana]!=읽은글[yupana])return 5;
    return 출력(읽은글);
}
