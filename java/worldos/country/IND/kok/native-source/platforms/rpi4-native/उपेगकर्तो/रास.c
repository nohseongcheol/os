#include "../명명/기계연결이름.h"
/* Read-only ZIP/JAR class path in EL0; no host extraction or code execution. */
#include "호출.h"
#include "रास.h"
#include "uzlib.h"
static unsigned char संग्रह[16384], 풀린자료[16385];
static unsigned आवाठ, 중앙목록, 항목들;
static char प्रवेश_वर्ग[256];
static unsigned 두바이트읽기(unsigned 현재위치) { return संग्रह[현재위치] | संग्रह[현재위치+1] << 8; }
static uint32_t 네바이트읽기(unsigned 현재위치) { return 두바이트읽기(현재위치) | (uint32_t)두바이트읽기(현재위치+2) << 16; }
static int क्लिप(unsigned 현재위치, unsigned आयटम_COUNT, unsigned 한도) { return 현재위치 <= 한도 && आयटम_COUNT <= 한도-현재위치; }
static size_t लांबाय_मोल(const char *स्ट्रिंग_डेटा) { size_t आयटम_COUNT=0; while(स्ट्रिंग_डेटा[आयटम_COUNT]) आयटम_COUNT++; return आयटम_COUNT; }
static int 같음(const unsigned char *첫째값, const unsigned char *SECOND_मोल, unsigned आयटम_COUNT) { for(unsigned 순번=0;순번<आयटम_COUNT;순번++)if(첫째값[순번]!=SECOND_मोल[순번])return 0;return 1; }
static int फायल_सोपोवचें(void *미사용값) { (void)미사용값; return -1; }
static int खाशेलपण_डेटा(const char *रेग,unsigned 사용량,int *진입점있음) {
    if(사용량>=12 && 같음((const unsigned char*)रेग,(const unsigned char*)"Class-Path: ",12))return -95;
    if(사용량>=12 && 같음((const unsigned char*)रेग,(const unsigned char*)"Main-Class: ",12)) {
        unsigned मोल=사용량-12;if(*진입점있음||!मोल||मोल>=sizeof(प्रवेश_वर्ग))return -8;
        for(unsigned 순번=0;순번<मोल;순번++){unsigned char वर्ण_कोड=रेग[12+순번];if(वर्ण_कोड<=32||वर्ण_कोड=='/'||वर्ण_कोड=='\\')return -8;प्रवेश_वर्ग[순번]=वर्ण_कोड;}
        प्रवेश_वर्ग[मोल]=0;*진입점있음=1;
    }
    return 0;
}
static int वांगडी(unsigned 현재위치, unsigned char *मेजप_डेटा, unsigned 용량한도) {
    unsigned पद्दत_प्रवेश=두바이트읽기(현재위치+10), 설정비트=두바이트읽기(현재위치+8), 압축크기=네바이트읽기(현재위치+20), रिलीज_आवाठ=네바이트읽기(현재위치+24), थळावो=네바이트읽기(현재위치+42);
    unsigned नांव=두바이트읽기(현재위치+28);
    if(रिलीज_आवाठ>용량한도 || रिलीज_आवाठ>16384 || (पद्दत_प्रवेश!=0 && पद्दत_प्रवेश!=8) || (설정비트&~0x80e))return -8;
    if(!क्लिप(थळावो,30,중앙목록) || 네바이트읽기(थळावो)!=0x04034b50 || 두바이트읽기(थळावो+8)!=पद्दत_प्रवेश || 두바이트읽기(थळावो+6)!=설정비트 || 두바이트읽기(थळावो+26)!=नांव)return -8;
    unsigned Start_ऑफसॅट=थळावो+30, 추가영역=두바이트읽기(थळावो+28);
    if(!क्लिप(Start_ऑफसॅट,नांव,중앙목록) || !같음(संग्रह+Start_ऑफसॅट,संग्रह+현재위치+46,नांव))return -8;
    Start_ऑफसॅट+=नांव;if(!क्लिप(Start_ऑफसॅट,추가영역,중앙목록))return -8;Start_ऑफसॅट+=추가영역;
    if(!क्लिप(Start_ऑफसॅट,압축크기,중앙목록))return -8;
    if(!(설정비트&8) && (네바이트읽기(थळावो+14)!=네바이트읽기(현재위치+16) || 네바이트읽기(थळावो+18)!=압축크기 || 네바이트읽기(थळावो+22)!=रिलीज_आवाठ))return -8;
    if(पद्दत_प्रवेश==0) { if(압축크기!=रिलीज_आवाठ)return -8; for(unsigned 순번=0;순번<रिलीज_आवाठ;순번++)मेजप_डेटा[순번]=संग्रह[Start_ऑफसॅट+순번]; }
    else {
        uzlib_uncomp_t नियुक्त_स्थान_डेटा={0};uzlib_uncompress_init(&नियुक्त_स्थान_डेटा,0,0);
        नियुक्त_स्थान_डेटा.source=संग्रह+Start_ऑफसॅट;नियुक्त_स्थान_डेटा.source_limit=नियुक्त_स्थान_डेटा.source+압축크기;नियुक्त_स्थान_डेटा.source_read_cb=फायल_सोपोवचें;
        /* One extra output byte lets inflate consume/check the end marker. */
        नियुक्त_स्थान_डेटा.dest_start=नियुक्त_स्थान_डेटा.dest=풀린자료;नियुक्त_स्थान_डेटा.dest_limit=풀린자료+रिलीज_आवाठ+1;
        int 반환값=uzlib_uncompress(&नियुक्त_स्थान_डेटा);
        if(반환값!=UZLIB_DONE || नियुक्त_स्थान_डेटा.eof || नियुक्त_स्थान_डेटा.dest!=풀린자료+रिलीज_आवाठ || नियुक्त_स्थान_डेटा.source!=नियुक्त_स्थान_डेटा.source_limit)return -8;
        for(unsigned 순번=0;순번<रिलीज_आवाठ;순번++)मेजप_डेटा[순번]=풀린자료[순번];
    }
    if((uzlib_crc32(मेजप_डेटा,रिलीज_आवाठ,0xffffffffu)^0xffffffffu)!=네바이트읽기(현재위치+16))return -8;
    return रिलीज_आवाठ;
}
int 꾸러미읽기(const char *नांव, unsigned char *मेजप_डेटा, unsigned 수용량) {
    if(!항목들)return -2;unsigned आयटम_COUNT=लांबाय_मोल(नांव),현재위치=중앙목록;
    for(unsigned 순번=0;순번<항목들;순번++) {
        unsigned 이름길이=두바이트읽기(현재위치+28);
        if(이름길이==आयटम_COUNT && 같음(संग्रह+현재위치+46,(const unsigned char*)नांव,आयटम_COUNT))return वांगडी(현재위치,मेजप_डेटा,수용량);
        현재위치+=46+이름길이+두바이트읽기(현재위치+30)+두바이트읽기(현재위치+32);
    }
    return -2;
}
const char *꾸러미진입클래스(void) { return प्रवेश_वर्ग; }
int 꾸러미열기(const char *फायल_प्रवेश_नांव) {
    항목들=0;प्रवेश_वर्ग[0]=0;
    intptr_t फायल_हँडल=사용자호출(3,(uintptr_t)फायल_प्रवेश_नांव,0,0,0,0,0);if(फायल_हँडल<0)return फायल_हँडल;
    intptr_t आयटम_COUNT=사용자호출(9,फायल_हँडल,0,0,0,0,0);
    if(आयटम_COUNT<22 || आयटम_COUNT>(intptr_t)sizeof(संग्रह)) { 사용자호출(4,फायल_हँडल,0,0,0,0,0);return -8; }
    intptr_t RECEIVED_COUNT=사용자호출(2,फायल_हँडल,(uintptr_t)संग्रह,आयटम_COUNT,0,0,0);사용자호출(4,फायल_हँडल,0,0,0,0,0);
    if(RECEIVED_COUNT!=आयटम_COUNT)return -5;आवाठ=आयटम_COUNT;
    unsigned सोपोवचें_ऑफसॅट=आवाठ-22;
    for(;;) { if(네바이트읽기(सोपोवचें_ऑफसॅट)==0x06054b50 && सोपोवचें_ऑफसॅट+22+두바이트읽기(सोपोवचें_ऑफसॅट+20)==आवाठ)break; if(!सोपोवचें_ऑफसॅट)return -8;सोपोवचें_ऑफसॅट--; }
    unsigned प्रवेश_COUNT=두바이트읽기(सोपोवचें_ऑफसॅट+10);중앙목록=네바이트읽기(सोपोवचें_ऑफसॅट+16);
    if(두바이트읽기(सोपोवचें_ऑफसॅट+4)||두바이트읽기(सोपोवचें_ऑफसॅट+6)||두바이트읽기(सोपोवचें_ऑफसॅट+8)!=प्रवेश_COUNT||!प्रवेश_COUNT||प्रवेश_COUNT>256||!क्लिप(중앙목록,네바이트읽기(सोपोवचें_ऑफसॅट+12),सोपोवचें_ऑफसॅट)||중앙목록+네바이트읽기(सोपोवचें_ऑफसॅट+12)!=सोपोवचें_ऑफसॅट)return -8;
    unsigned 현재위치=중앙목록;
    for(unsigned 순번=0;순번<प्रवेश_COUNT;순번++) {
        if(!क्लिप(현재위치,46,सोपोवचें_ऑफसॅट)||네바이트읽기(현재위치)!=0x02014b50||두바이트읽기(현재위치+34))return -8;
        unsigned 이름길이=두바이트읽기(현재위치+28),फुडलें_आयटम=46+이름길이+두바이트읽기(현재위치+30)+두바이트읽기(현재위치+32);
        if(!이름길이||이름길이>511||!क्लिप(현재위치,फुडलें_आयटम,सोपोवचें_ऑफसॅट)||네바이트읽기(현재위치+24)>16384)return -8;
        for(unsigned 안쪽순번=0;안쪽순번<이름길이;안쪽순번++)if(!संग्रह[현재위치+46+안쪽순번])return -8;
        unsigned 다른항목=중앙목록;
        for(unsigned 안쪽순번=0;안쪽순번<순번;안쪽순번++){unsigned लांबाय_डेटा=두바이트읽기(다른항목+28);if(लांबाय_डेटा==이름길이&&같음(संग्रह+다른항목+46,संग्रह+현재위치+46,लांबाय_डेटा))return -8;다른항목+=46+लांबाय_डेटा+두바이트읽기(다른항목+30)+두바이트읽기(다른항목+32);}
        현재위치+=फुडलें_आयटम;
    }
    if(현재위치!=सोपोवचें_ऑफसॅट)return -8;항목들=प्रवेश_COUNT;
    unsigned char 꾸러미명세[4096];int गट_आवाठ=꾸러미읽기("META-INF/MANIFEST.MF",꾸러미명세,sizeof(꾸러미명세)-1);if(गट_आवाठ<0){항목들=0;return -8;}
    꾸러미명세[गट_आवाठ]=0;
    char 논리크기[512];unsigned 사용량=0,INDEX_मोल=0;int 진입점있음=0;
    while(INDEX_मोल<(unsigned)गट_आवाठ) {
        unsigned चलोवप=INDEX_मोल;while(INDEX_मोल<(unsigned)गट_आवाठ && 꾸러미명세[INDEX_मोल]!='\n')INDEX_मोल++;
        unsigned लांबाय_डेटा=INDEX_मोल-चलोवप;if(INDEX_मोल<(unsigned)गट_आवाठ)INDEX_मोल++;if(लांबाय_डेटा && 꾸러미명세[चलोवप+लांबाय_डेटा-1]=='\r')लांबाय_डेटा--;
        if(사용량 && लांबाय_डेटा && 꾸러미명세[चलोवप]==' ') {चलोवप++;लांबाय_डेटा--;}
        else {
            int मेजप=खाशेलपण_डेटा(논리크기,사용량,&진입점있음);if(मेजप)return मेजप;
            사용량=0;if(!लांबाय_डेटा)break;
        }
        if(लांबाय_डेटा>sizeof(논리크기)-사용량)return -8;
        for(unsigned 순번=0;순번<लांबाय_डेटा;순번++)논리크기[사용량++]=꾸러미명세[चलोवप+순번];
    }
    /* The last attribute may be followed by only one newline. */
    int मेजप=खाशेलपण_डेटा(논리크기,사용량,&진입점있음);if(मेजप)return मेजप;
    return 진입점있음?0:-8;
}

extern __typeof__(꾸러미열기) jar_open __attribute__((alias("꾸러미열기")));
extern __typeof__(꾸러미읽기) jar_read __attribute__((alias("꾸러미읽기")));
extern __typeof__(꾸러미진입클래스) jar_main __attribute__((alias("꾸러미진입클래스")));
