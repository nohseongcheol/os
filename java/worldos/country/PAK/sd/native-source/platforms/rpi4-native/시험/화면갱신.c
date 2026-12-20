#include "../명명/기계연결이름.h"
#include "../مشين/화면정보.h"
#include <assert.h>
#include <stdint.h>
#include <stdio.h>
#include <string.h>
#include <time.h>
#include <stdlib.h>
void 커널중단(const char *تشريح){fputs(تشريح,stderr);abort();}
extern uintptr_t 보드터미널(uintptr_t),보드화소(uintptr_t,uintptr_t,uintptr_t);
extern void 터미널가리킴(unsigned,int,int),터미널바이트(unsigned);
extern int 화면호출(int,unsigned,int,int,int,int,int);
static uint32_t 화면[1080][1936],비교그림[1080][1936];
uintptr_t 보드화면기억공간(void){return 1;}
static void 전체와비교(void){
    보드포인터(0,0,0);memcpy(비교그림,화면,sizeof(화면));
    uint64_t 이전=보드그림기록수();보드터미널(3);
    assert(memcmp(비교그림,화면,sizeof(화면))==0);
    assert(보드그림기록수()==이전); /* 같은 화면을 다시 그려도 نمائش_ڪريو_قدر 메모리에 쓰지 않는다. */
}
static void لکو_متن(const char *متن){while(*متن)터미널바이트((unsigned char)*متن++);}
int main(void){
    보드그림준비(&화면[0][0],1920,1080,sizeof(화면[0]));
    보드터미널(300);لکو_متن("첫 창의 한글 ڪوائف\n");
    for(int ابتدائي=1;ابتدائي<4;ابتدائي++){보드터미널(1);보드터미널(100+ابتدائي);لکو_متن("겹친 창의 한글 ڪوائف\n\033[41m색칠한 빈칸     \033[0m\n");}
    전체와비교();
    int 가로=60,세로=102,폭=568,اوچائي=360;
    uint64_t وڌايو_لاگ=0;double 이동시간=0;
    for(int ترتيب_قدر_e9fa7815=0;ترتيب_قدر_e9fa7815<80;ترتيب_قدر_e9fa7815++){
        터미널가리킴(1,가로+100,세로+15);
        int 새가로=80+(ترتيب_قدر_e9fa7815*37)%850,새세로=50+(ترتيب_قدر_e9fa7815*13)%450;
        보드화소(1900,1050,0x123456); /* ٻيهر_تازو_ڪريو 영역 밖의 صارف ڊرائنگ_قدر */
        uint64_t 이전=보드그림기록수();clock_t هلائڻ=clock();
        터미널가리킴(1,새가로+100,새세로+15);
        이동시간+=(double)(clock()-هلائڻ)/CLOCKS_PER_SEC;
        وڌايو_لاگ+=보드그림기록수()-이전;
        assert(보드그림기록수()-이전<=2u*폭*اوچائي);
        assert(화면[1050][1900]==0x123456);
        보드화소(1900,1050,0x302018);
        터미널가리킴(0,새가로+100,새세로+15);가로=새가로;세로=새세로;
        전체와비교();
    }
    for(int ترتيب_قدر_e9fa7815=0;ترتيب_قدر_e9fa7815<40;ترتيب_قدر_e9fa7815++){
        int 새폭=360+(ترتيب_قدر_e9fa7815*29)%700,새높이=216+(ترتيب_قدر_e9fa7815*17)%350;
        if(새폭>1920-가로)새폭=1920-가로;if(새높이>1080-세로)새높이=1080-세로;
        터미널가리킴(1,가로+폭-4,세로+اوچائي-4);
        터미널가리킴(1,가로+새폭-4,세로+새높이-4);
        uint64_t 이전=보드그림기록수();
        터미널가리킴(1,가로+새폭-4,세로+새높이-4);
        assert(보드그림기록수()==이전); /* 같은 좌표의 중복 واقعو */
        터미널가리킴(0,가로+새폭-4,세로+새높이-4);폭=새폭;اوچائي=새높이;
        전체와비교();
    }
    /* 잘린 범위와 اصلي_ڪوائف لڪير 간격을 지킨다. */
    for(int لڪير=0;لڪير<1080;لڪير++)for(int سوراخ_داخلا=1920;سوراخ_داخلا<1936;سوراخ_داخلا++)assert(화면[لڪير][سوراخ_داخلا]==0);
    assert(!보드그림시작(0,0,1920,33));
    printf("PASS: 80 moves, 40 resizes, 4 overlapping windows; %.3f ms/move; %llu framebuffer writes/move\n",이동시간*1000/80,(unsigned long long)(وڌايو_لاگ/80));
    return 0;
}

extern __typeof__(보드화면기억공간) board_framebuffer __attribute__((alias("보드화면기억공간")));
extern __typeof__(커널중단) kernel_panic __attribute__((alias("커널중단")));
