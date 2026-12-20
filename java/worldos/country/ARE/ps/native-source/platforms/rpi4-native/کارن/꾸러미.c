#include "../명명/기계연결이름.h"
/* Read-only ZIP/JAR class path in EL0; no host extraction or code execution. */
#include "호출.h"
#include "꾸러미.h"
#include "uzlib.h"
static unsigned char ارشیف[16384], 풀린자료[16385];
static unsigned کچ, 중앙목록, 항목들;
static char ننوت_پاړکى[256];
static unsigned 두바이트읽기(unsigned 현재위치) { return ارشیف[현재위치] | ارشیف[현재위치+1] << 8; }
static uint32_t 네바이트읽기(unsigned 현재위치) { return 두바이트읽기(현재위치) | (uint32_t)두바이트읽기(현재위치+2) << 16; }
static int ټوټه(unsigned 현재위치, unsigned 개수, unsigned 한도) { return 현재위치 <= 한도 && 개수 <= 한도-현재위치; }
static size_t اوږدوالى_ارزښت(const char *مزى_اومتوک) { size_t 개수=0; while(مزى_اومتوک[개수]) 개수++; return 개수; }
static int 같음(const unsigned char *첫째값, const unsigned char *둘째값, unsigned 개수) { for(unsigned 순번=0;순번<개수;순번++)if(첫째값[순번]!=둘째값[순번])return 0;return 1; }
static int دوتنه_پاى(void *미사용값) { (void)미사용값; return -1; }
static int ځانتیا_اومتوک(const char *ليکه,unsigned 사용량,int *진입점있음) {
    if(사용량>=12 && 같음((const unsigned char*)ليکه,(const unsigned char*)"Class-Path: ",12))return -95;
    if(사용량>=12 && 같음((const unsigned char*)ليکه,(const unsigned char*)"Main-Class: ",12)) {
        unsigned ارزښت=사용량-12;if(*진입점있음||!ارزښت||ارزښت>=sizeof(ننوت_پاړکى))return -8;
        for(unsigned 순번=0;순번<ارزښت;순번++){unsigned char 문자값=ليکه[12+순번];if(문자값<=32||문자값=='/'||문자값=='\\')return -8;ننوت_پاړکى[순번]=문자값;}
        ننوت_پاړکى[ارزښت]=0;*진입점있음=1;
    }
    return 0;
}
static int شمېره(unsigned 현재위치, unsigned char *결과자료, unsigned 용량한도) {
    unsigned 메소드=두바이트읽기(현재위치+10), 설정비트=두바이트읽기(현재위치+8), 압축크기=네바이트읽기(현재위치+20), 해제크기=네바이트읽기(현재위치+24), 내부값=네바이트읽기(현재위치+42);
    unsigned نوم=두바이트읽기(현재위치+28);
    if(해제크기>용량한도 || 해제크기>16384 || (메소드!=0 && 메소드!=8) || (설정비트&~0x80e))return -8;
    if(!ټوټه(내부값,30,중앙목록) || 네바이트읽기(내부값)!=0x04034b50 || 두바이트읽기(내부값+8)!=메소드 || 두바이트읽기(내부값+6)!=설정비트 || 두바이트읽기(내부값+26)!=نوم)return -8;
    unsigned 시작위치=내부값+30, 추가영역=두바이트읽기(내부값+28);
    if(!ټوټه(시작위치,نوم,중앙목록) || !같음(ارشیف+시작위치,ارشیف+현재위치+46,نوم))return -8;
    시작위치+=نوم;if(!ټوټه(시작위치,추가영역,중앙목록))return -8;시작위치+=추가영역;
    if(!ټوټه(시작위치,압축크기,중앙목록))return -8;
    if(!(설정비트&8) && (네바이트읽기(내부값+14)!=네바이트읽기(현재위치+16) || 네바이트읽기(내부값+18)!=압축크기 || 네바이트읽기(내부값+22)!=해제크기))return -8;
    if(메소드==0) { if(압축크기!=해제크기)return -8; for(unsigned 순번=0;순번<해제크기;순번++)결과자료[순번]=ارشیف[시작위치+순번]; }
    else {
        uzlib_uncomp_t موخه_اومتوک={0};uzlib_uncompress_init(&موخه_اومتوک,0,0);
        موخه_اومتوک.source=ارشیف+시작위치;موخه_اومتوک.source_limit=موخه_اومتوک.source+압축크기;موخه_اومتوک.source_read_cb=دوتنه_پاى;
        /* One extra output byte lets inflate consume/check the end marker. */
        موخه_اومتوک.dest_start=موخه_اومتوک.dest=풀린자료;موخه_اومتوک.dest_limit=풀린자료+해제크기+1;
        int 반환값=uzlib_uncompress(&موخه_اومتوک);
        if(반환값!=UZLIB_DONE || موخه_اومتوک.eof || موخه_اومتوک.dest!=풀린자료+해제크기 || موخه_اومتوک.source!=موخه_اومتوک.source_limit)return -8;
        for(unsigned 순번=0;순번<해제크기;순번++)결과자료[순번]=풀린자료[순번];
    }
    if((uzlib_crc32(결과자료,해제크기,0xffffffffu)^0xffffffffu)!=네바이트읽기(현재위치+16))return -8;
    return 해제크기;
}
int 꾸러미읽기(const char *نوم, unsigned char *결과자료, unsigned 수용량) {
    if(!항목들)return -2;unsigned 개수=اوږدوالى_ارزښت(نوم),현재위치=중앙목록;
    for(unsigned 순번=0;순번<항목들;순번++) {
        unsigned 이름길이=두바이트읽기(현재위치+28);
        if(이름길이==개수 && 같음(ارشیف+현재위치+46,(const unsigned char*)نوم,개수))return شمېره(현재위치,결과자료,수용량);
        현재위치+=46+이름길이+두바이트읽기(현재위치+30)+두바이트읽기(현재위치+32);
    }
    return -2;
}
const char *꾸러미진입클래스(void) { return ننوت_پاړکى; }
int 꾸러미열기(const char *파일이름) {
    항목들=0;ننوت_پاړکى[0]=0;
    intptr_t دوتنه_لاستى=사용자호출(3,(uintptr_t)파일이름,0,0,0,0,0);if(دوتنه_لاستى<0)return دوتنه_لاستى;
    intptr_t 개수=사용자호출(9,دوتنه_لاستى,0,0,0,0,0);
    if(개수<22 || 개수>(intptr_t)sizeof(ارشیف)) { 사용자호출(4,دوتنه_لاستى,0,0,0,0,0);return -8; }
    intptr_t 받은수=사용자호출(2,دوتنه_لاستى,(uintptr_t)ارشیف,개수,0,0,0);사용자호출(4,دوتنه_لاستى,0,0,0,0,0);
    if(받은수!=개수)return -5;کچ=개수;
    unsigned 끝위치=کچ-22;
    for(;;) { if(네바이트읽기(끝위치)==0x06054b50 && 끝위치+22+두바이트읽기(끝위치+20)==کچ)break; if(!끝위치)return -8;끝위치--; }
    unsigned 항목수=두바이트읽기(끝위치+10);중앙목록=네바이트읽기(끝위치+16);
    if(두바이트읽기(끝위치+4)||두바이트읽기(끝위치+6)||두바이트읽기(끝위치+8)!=항목수||!항목수||항목수>256||!ټوټه(중앙목록,네바이트읽기(끝위치+12),끝위치)||중앙목록+네바이트읽기(끝위치+12)!=끝위치)return -8;
    unsigned 현재위치=중앙목록;
    for(unsigned 순번=0;순번<항목수;순번++) {
        if(!ټوټه(현재위치,46,끝위치)||네바이트읽기(현재위치)!=0x02014b50||두바이트읽기(현재위치+34))return -8;
        unsigned 이름길이=두바이트읽기(현재위치+28),بل=46+이름길이+두바이트읽기(현재위치+30)+두바이트읽기(현재위치+32);
        if(!이름길이||이름길이>511||!ټوټه(현재위치,بل,끝위치)||네바이트읽기(현재위치+24)>16384)return -8;
        for(unsigned 안쪽순번=0;안쪽순번<이름길이;안쪽순번++)if(!ارشیف[현재위치+46+안쪽순번])return -8;
        unsigned 다른항목=중앙목록;
        for(unsigned 안쪽순번=0;안쪽순번<순번;안쪽순번++){unsigned اوږدوالى_اومتوک=두바이트읽기(다른항목+28);if(اوږدوالى_اومتوک==이름길이&&같음(ارشیف+다른항목+46,ارشیف+현재위치+46,اوږدوالى_اومتوک))return -8;다른항목+=46+اوږدوالى_اومتوک+두바이트읽기(다른항목+30)+두바이트읽기(다른항목+32);}
        현재위치+=بل;
    }
    if(현재위치!=끝위치)return -8;항목들=항목수;
    unsigned char 꾸러미명세[4096];int 묶음수=꾸러미읽기("META-INF/MANIFEST.MF",꾸러미명세,sizeof(꾸러미명세)-1);if(묶음수<0){항목들=0;return -8;}
    꾸러미명세[묶음수]=0;
    char 논리크기[512];unsigned 사용량=0,لړیال_ارزښت=0;int 진입점있음=0;
    while(لړیال_ارزښت<(unsigned)묶음수) {
        unsigned ځغلول=لړیال_ارزښت;while(لړیال_ارزښت<(unsigned)묶음수 && 꾸러미명세[لړیال_ارزښت]!='\n')لړیال_ارزښت++;
        unsigned اوږدوالى_اومتوک=لړیال_ارزښت-ځغلول;if(لړیال_ارزښت<(unsigned)묶음수)لړیال_ارزښت++;if(اوږدوالى_اومتوک && 꾸러미명세[ځغلول+اوږدوالى_اومتوک-1]=='\r')اوږدوالى_اومتوک--;
        if(사용량 && اوږدوالى_اومتوک && 꾸러미명세[ځغلول]==' ') {ځغلول++;اوږدوالى_اومتوک--;}
        else {
            int نتيجه=ځانتیا_اومتوک(논리크기,사용량,&진입점있음);if(نتيجه)return نتيجه;
            사용량=0;if(!اوږدوالى_اومتوک)break;
        }
        if(اوږدوالى_اومتوک>sizeof(논리크기)-사용량)return -8;
        for(unsigned 순번=0;순번<اوږدوالى_اومتوک;순번++)논리크기[사용량++]=꾸러미명세[ځغلول+순번];
    }
    /* The last attribute may be followed by only one newline. */
    int نتيجه=ځانتیا_اومتوک(논리크기,사용량,&진입점있음);if(نتيجه)return نتيجه;
    return 진입점있음?0:-8;
}

extern __typeof__(꾸러미열기) jar_open __attribute__((alias("꾸러미열기")));
extern __typeof__(꾸러미읽기) jar_read __attribute__((alias("꾸러미읽기")));
extern __typeof__(꾸러미진입클래스) jar_main __attribute__((alias("꾸러미진입클래스")));
