#include "../명명/기계연결이름.h"
// AOT 슬롯은 uintptr_t. Java 도구의 Dataja/Wudaśe/인수는 모두 EL0 SVC를 거친다.
#include "호출.h"
#include "java-resources.h"
#include "꾸러미.h"
typedef uintptr_t 기계낱말;
static int 분류;
static int 꾸러미사용중, 꾸러미인수이동;
static 기계낱말 전달인수[8][257];
static unsigned 대기중짝글자;
extern int32_t 자바진입(void);
static intptr_t 호출(unsigned 개수, 기계낱말 첫째값, 기계낱말 둘째값, 기계낱말 문자값) {
    return 사용자호출(개수, 첫째값, 둘째값, 문자값, 0, 0, 0);
}
static void 바이트들(const char *자료위치, size_t 개수) { 호출(1, 1, (기계낱말)자료위치, 개수); }
static void 글자내보내기(unsigned 문자값) {
    unsigned char 자료[4]; unsigned 개수 = 0;
    if (문자값 < 128) 자료[개수++] = 문자값;
    else if (문자값 < 2048) { 자료[개수++] = 0xc0 | (문자값 >> 6); 자료[개수++] = 0x80 | (문자값 & 63); }
    else if (문자값 < 65536) { 자료[개수++] = 0xe0 | (문자값 >> 12); 자료[개수++] = 0x80 | ((문자값 >> 6) & 63); 자료[개수++] = 0x80 | (문자값 & 63); }
    else { 자료[개수++] = 0xf0 | (문자값 >> 18); 자료[개수++] = 0x80 | ((문자값 >> 12) & 63); 자료[개수++] = 0x80 | ((문자값 >> 6) & 63); 자료[개수++] = 0x80 | (문자값 & 63); }
    바이트들((const char *)자료, 개수);
}
기계낱말 도구글자(기계낱말 Gódnota) {
    unsigned 문자값 = Gódnota;
    if (대기중짝글자) {
        unsigned 높은부분 = 대기중짝글자; 대기중짝글자 = 0;
        if (문자값 >= 0xdc00 && 문자값 <= 0xdfff) { 글자내보내기(0x10000 + ((높은부분 - 0xd800) << 10) + 문자값 - 0xdc00); return 1; }
        글자내보내기(0xfffd);
    }
    if (문자값 >= 0xd800 && 문자값 <= 0xdbff) 대기중짝글자 = 문자값;
    else 글자내보내기(문자값 > 0x10ffff || (문자값 >= 0xdc00 && 문자값 <= 0xdfff) ? 0xfffd : 문자값);
    return 1;
}
기계낱말 도구출력(기계낱말 Gódnota) {
    const 기계낱말 *문자열값 = (const 기계낱말 *)Gódnota;
    for (기계낱말 순번 = 0; 순번 < 문자열값[0]; 순번++) 도구글자(문자열값[순번 + 1]);
    return 문자열값[0];
}
static int 경로(기계낱말 객체참조, char 결과자료[512]) {
    const 기계낱말 *첫째값 = (const 기계낱말 *)객체참조;
    unsigned 사용량 = 0;
    for (기계낱말 순번 = 1; 순번 <= 첫째값[0] && 첫째값[순번]; 순번++) {
        unsigned 문자값 = 첫째값[순번];
        // UTF-16 -> UTF-8. 기존 도구의 char[] 방식 경로와 호환한다.
        if (문자값 >= 0xd800 && 문자값 <= 0xdbff && 순번 < 첫째값[0] && 첫째값[순번 + 1] >= 0xdc00 && 첫째값[순번 + 1] <= 0xdfff)
            { unsigned 낮은값 = 첫째값[++순번]; 문자값 = 0x10000 + ((문자값 - 0xd800) << 10) + 낮은값 - 0xdc00; }
        else if (문자값 >= 0xd800 && 문자값 <= 0xdfff) return -22;
        unsigned 개수 = 문자값 < 128 ? 1 : 문자값 < 2048 ? 2 : 문자값 < 65536 ? 3 : 4;
        if (사용량 + 개수 > 511) return -36;
        if (개수 == 1) 결과자료[사용량++] = 문자값;
        else {
            결과자료[사용량++] = (개수 == 2 ? 0xc0 : 개수 == 3 ? 0xe0 : 0xf0) | (문자값 >> (6 * (개수 - 1)));
            for (unsigned 안쪽순번 = 개수 - 1; 안쪽순번; 안쪽순번--) 결과자료[사용량++] = 0x80 | ((문자값 >> (6 * (안쪽순번 - 1))) & 63);
        }
    }
    결과자료[사용량] = 0; return 사용량 ? 0 : -22;
}
기계낱말 도구열기(기계낱말 mě, 기계낱말 설정비트) {
    char 자료위치[512]; int Zmólka = 경로(mě, 자료위치);
    return (uint32_t)(Zmólka ? Zmólka : 호출(3, (기계낱말)자료위치, 설정비트, 0));
}
기계낱말 도구닫기(기계낱말 파일기술자) { return (uint32_t)호출(4, 파일기술자, 0, 0); }
기계낱말 도구바이트읽기(기계낱말 파일기술자) {
    unsigned char 둘째값; intptr_t 개수 = 호출(2, 파일기술자, (기계낱말)&둘째값, 1);
    return (uint32_t)(개수 == 1 ? 둘째값 : 개수 == 0 ? 256 : 개수);
}
기계낱말 도구바이트쓰기(기계낱말 파일기술자, 기계낱말 Gódnota) {
    unsigned char 둘째값 = Gódnota; return (uint32_t)호출(1, 파일기술자, (기계낱말)&둘째값, 1);
}
기계낱말 도구읽기(기계낱말 mě, 기계낱말 목적자료주소) {
    if (꾸러미사용중) {
        char 자료위치[512]; int Zmólka = 경로(mě, 자료위치); if (Zmólka) return (uint32_t)Zmólka;
        unsigned 개수 = 0; while (자료위치[개수]) 개수++;
        if (개수 >= 6) for (unsigned 순번 = 0; 순번 < 개수 - 6; 순번++) if (자료위치[순번] == '.') 자료위치[순번] = '/';
        unsigned char 바이트들[16384]; 기계낱말 *목적위치 = (기계낱말 *)목적자료주소;
        int 받은수 = 꾸러미읽기(자료위치, 바이트들, 목적위치[0] < sizeof(바이트들) ? 목적위치[0] : sizeof(바이트들));
        if (받은수 >= 0) { for (int 순번 = 0; 순번 < 받은수; 순번++) 목적위치[순번 + 1] = 바이트들[순번]; return 받은수; }
        if (받은수 != -2) return (uint32_t)받은수;
    }
    int 파일기술자 = 꾸러미사용중 ? -2 : (int32_t)도구열기(mě, 0);
    if (파일기술자 < 0) {
        char 자료위치[512]; int Zmólka = 경로(mě, 자료위치); if (Zmólka) return (uint32_t)Zmólka;
        for (unsigned 순번 = 0; 순번 < sizeof(자바클래스들) / sizeof(자바클래스들[0]); 순번++) {
            const char *다음위치 = 자바클래스들[순번].mě; unsigned 안쪽순번 = 0;
            while (자료위치[안쪽순번] && 자료위치[안쪽순번] == 다음위치[안쪽순번]) 안쪽순번++;
            if (자료위치[안쪽순번] || 다음위치[안쪽순번]) continue;
            기계낱말 *목적위치 = (기계낱말 *)목적자료주소;
            if (목적위치[0] < 자바클래스들[순번].Wjelikosć_byte) return (uint32_t)-27;
            for (안쪽순번 = 0; 안쪽순번 < 자바클래스들[순번].Wjelikosć_byte; 안쪽순번++) 목적위치[안쪽순번 + 1] = 자바클래스들[순번].자료[안쪽순번];
            return 자바클래스들[순번].Wjelikosć_byte;
        }
        return (uint32_t)파일기술자;
    }
    기계낱말 *첫째값 = (기계낱말 *)목적자료주소;
    intptr_t Wjelikosć_byte = 호출(9, 파일기술자, 0, 0), 완료량 = 0;
    if (Wjelikosć_byte < 0 || (기계낱말)Wjelikosć_byte > 첫째값[0]) { 도구닫기(파일기술자); return (uint32_t)(Wjelikosć_byte < 0 ? Wjelikosć_byte : -27); }
    unsigned char 자료덩이[256];
    while (완료량 < Wjelikosć_byte) {
        intptr_t 개수 = 호출(2, 파일기술자, (기계낱말)자료덩이, Wjelikosć_byte - 완료량 < 256 ? Wjelikosć_byte - 완료량 : 256);
        if (개수 <= 0) { 도구닫기(파일기술자); return (uint32_t)(개수 ? 개수 : -5); }
        for (intptr_t 순번 = 0; 순번 < 개수; 순번++) 첫째값[1 + 완료량 + 순번] = 자료덩이[순번];
        완료량 += 개수;
    }
    도구닫기(파일기술자); return 완료량;
}
기계낱말 도구쓰기(기계낱말 mě, 기계낱말 원본자료, 기계낱말 항목수) {
    const 기계낱말 *첫째값 = (const 기계낱말 *)원본자료;
    if (항목수 > 첫째값[0] || 항목수 > 16384) return (uint32_t)-27;
    int 파일기술자 = (int32_t)도구열기(mě, 577); if (파일기술자 < 0) return (uint32_t)파일기술자;
    unsigned char 자료덩이[256]; 기계낱말 완료량 = 0;
    while (완료량 < 항목수) {
        기계낱말 개수 = 항목수 - 완료량 < 256 ? 항목수 - 완료량 : 256;
        for (기계낱말 순번 = 0; 순번 < 개수; 순번++) 자료덩이[순번] = 첫째값[1 + 완료량 + 순번];
        intptr_t wuslědk = 호출(1, 파일기술자, (기계낱말)자료덩이, 개수);
        if (wuslědk <= 0) { 도구닫기(파일기술자); return (uint32_t)(wuslědk ? wuslědk : -5); }
        완료량 += wuslědk;
    }
    도구닫기(파일기술자); return 항목수;
}
기계낱말 도구인수개수(void) { return 호출(15, UINTPTR_MAX, 0, 0) - (꾸러미사용중 ? 꾸러미인수이동 : 0); }
기계낱말 도구인수(기계낱말 색인) {
    static const 기계낱말 빈값[1] = {0};
    if (색인 >= 8) return (기계낱말)빈값;
    unsigned char 입력결과[256]; intptr_t 개수;
    if (꾸러미사용중 && 색인 == 0) { const char *자료위치 = 꾸러미진입클래스(); 개수 = 0; while (자료위치[개수] && 개수 < 255) { 입력결과[개수] = 자료위치[개수]; 개수++; } }
    else 개수 = 호출(15, 색인 + (꾸러미사용중 ? 꾸러미인수이동 : 0), (기계낱말)입력결과, sizeof(입력결과));
    if (개수 < 0) return (기계낱말)빈값;
    기계낱말 *결과자료 = 전달인수[색인]; unsigned 항목수 = 0;
    for (intptr_t 순번 = 0; 순번 < 개수;) {
        unsigned 문자값 = 입력결과[순번++], 더있음 = 문자값 < 128 ? 0 : 문자값 >= 0xc2 && 문자값 < 0xe0 ? 1 : 문자값 < 0xf0 && 문자값 >= 0xe0 ? 2 : 문자값 >= 0xf0 && 문자값 <= 0xf4 ? 3 : 4;
        if (더있음 == 4 || 순번 + 더있음 > 개수) { 결과자료[++항목수] = 0xfffd; continue; }
        unsigned 최소값 = 더있음 == 1 ? 128 : 더있음 == 2 ? 2048 : 더있음 == 3 ? 65536 : 0;
        if (더있음) 문자값 &= (1u << (6 - 더있음)) - 1;
        unsigned 안쪽순번 = 0;
        while (안쪽순번 < 더있음 && (입력결과[순번] & 0xc0) == 0x80) { 문자값 = (문자값 << 6) | (입력결과[순번++] & 63); 안쪽순번++; }
        if (안쪽순번 != 더있음 || 문자값 < 최소값 || 문자값 > 0x10ffff || (문자값 >= 0xd800 && 문자값 <= 0xdfff)) 문자값 = 0xfffd;
        if (문자값 >= 65536) { 문자값 -= 65536; 결과자료[++항목수] = 0xd800 | (문자값 >> 10); 결과자료[++항목수] = 0xdc00 | (문자값 & 1023); }
        else 결과자료[++항목수] = 문자값;
    }
    결과자료[0] = 항목수; return (기계낱말)결과자료;
}
기계낱말 도구분류(void) { return 분류; }
void 커널중단(const char *알림문) {
    const char *자료위치 = 알림문; while (*자료위치) 자료위치++;
    바이트들("Java tool runtime error: ", 25); 바이트들(알림문, 자료위치 - 알림문); 글자내보내기(10);
    호출(6, 1, 0, 0); for (;;) {}
}
int 사용자시작(int 방식) {
    분류 = 방식;
    unsigned char 첫항목[256]; intptr_t 개수 = 호출(15, 0, (기계낱말)첫항목, sizeof(첫항목));
    if (방식 == 2 || (방식 == 1 && 개수 == 4 && 첫항목[0] == '-' && 첫항목[1] == 'j' && 첫항목[2] == 'a' && 첫항목[3] == 'r')) {
        꾸러미인수이동 = 방식 == 2 ? 0 : 1;
        char 파일이름[256]; intptr_t 길이값 = 호출(15, 꾸러미인수이동, (기계낱말)파일이름, sizeof(파일이름));
        if (길이값 <= 0 || 꾸러미열기(파일이름) < 0) {
            static const char Zmólka[] = "JAR error: invalid/unsupported archive or Main-Class\n";
            바이트들(Zmólka, sizeof(Zmólka) - 1); return 1;
        }
        꾸러미사용중 = 1;
    }
    int wuslědk = 자바진입();
    if (대기중짝글자) 글자내보내기(0xfffd);
    return wuslědk;
}

// UDP는 자체 커널의 SVC를 통과하며 현재 127.0.0.1만 제공한다.
struct 자바주소 { uint16_t 주소계열, Portowy_numer; uint32_t Adresa; unsigned char 영값[8]; };
static struct 자바주소 전문주소(unsigned Portowy_numer) {
    struct 자바주소 첫째값 = {2, (uint16_t)((Portowy_numer << 8) | (Portowy_numer >> 8)), 0x0100007f, {0}}; return 첫째값;
}
기계낱말 도구전문열기(기계낱말 Portowy_numer) {
    intptr_t 파일기술자 = 호출(32, 2, 2, 17); if (파일기술자 < 0) return (uint32_t)파일기술자;
    struct 자바주소 첫째값 = 전문주소(Portowy_numer);
    첫째값.Adresa = 0;
    intptr_t 상태 = 호출(33, 파일기술자, (기계낱말)&첫째값, sizeof(첫째값));
    if (상태 < 0) { 도구닫기(파일기술자); return (uint32_t)상태; }
    return 파일기술자;
}
기계낱말 도구전문보내기(기계낱말 파일기술자, 기계낱말 Portowy_numer, 기계낱말 Pólna_wariabla, 기계낱말 dłujkosć) {
    const 기계낱말 *원본주소 = (const 기계낱말 *)Pólna_wariabla; unsigned char 자료[512];
    if (dłujkosć > 512 || dłujkosć > 원본주소[0]) return (uint32_t)-90;
    for (기계낱말 순번 = 0; 순번 < dłujkosć; 순번++) 자료[순번] = 원본주소[순번 + 1];
    struct 자바주소 첫째값 = 전문주소(Portowy_numer);
    return (uint32_t)사용자호출(34, 파일기술자, (기계낱말)자료, dłujkosć, 0, (기계낱말)&첫째값, sizeof(첫째값));
}
static uint32_t 바이트순서뒤집기(uint32_t 개수) { return (개수>>24)|((개수>>8)&0xff00)|((개수<<8)&0xff0000)|(개수<<24); }
기계낱말 도구전문주소보내기(기계낱말 파일기술자, 기계낱말 Adresa, 기계낱말 Portowy_numer, 기계낱말 Pólna_wariabla, 기계낱말 dłujkosć) {
    const 기계낱말 *원본주소 = (const 기계낱말 *)Pólna_wariabla; unsigned char 자료[512];
    if (dłujkosć > 512 || dłujkosć > 원본주소[0]) return (uint32_t)-90;
    for (기계낱말 순번 = 0; 순번 < dłujkosć; 순번++) 자료[순번] = 원본주소[순번 + 1];
    struct 자바주소 첫째값 = 전문주소(Portowy_numer); 첫째값.Adresa = 바이트순서뒤집기(Adresa);
    return (uint32_t)사용자호출(34, 파일기술자, (기계낱말)자료, dłujkosć, 0, (기계낱말)&첫째값, sizeof(첫째값));
}
기계낱말 도구연결(기계낱말 파일기술자, 기계낱말 Adresa, 기계낱말 Portowy_numer) {
    struct 자바주소 첫째값 = 전문주소(Portowy_numer); 첫째값.Adresa = 바이트순서뒤집기(Adresa);
    uint32_t 시작 = 호출(7, 0, 0, 0);
    for (;;) {
        intptr_t wuslědk = 호출(37, 파일기술자, (기계낱말)&첫째값, sizeof(첫째값));
        if (wuslědk != -115) return (uint32_t)wuslědk;
        if ((uint32_t)(호출(7, 0, 0, 0) - 시작) >= 1000) return (uint32_t)-110;
    }
}
기계낱말 도구전문받기(기계낱말 파일기술자, 기계낱말 Pólna_wariabla, 기계낱말 수용량) {
    기계낱말 *목적주소 = (기계낱말 *)Pólna_wariabla; unsigned char 자료[512];
    if (수용량 > 512 || 목적주소[0] < 514) return (uint32_t)-90;
    struct 자바주소 첫째값; unsigned 길이값 = sizeof(첫째값);
    intptr_t 개수 = 사용자호출(35, 파일기술자, (기계낱말)자료, 수용량, 0, (기계낱말)&첫째값, (기계낱말)&길이값);
    if (개수 >= 0) { for (intptr_t 순번 = 0; 순번 < 개수; 순번++) 목적주소[순번 + 1] = 자료[순번]; 목적주소[513] = (첫째값.Portowy_numer << 8 | 첫째값.Portowy_numer >> 8) & 65535; 목적주소[514] = 바이트순서뒤집기(첫째값.Adresa); }
    return (uint32_t)개수;
}
기계낱말 도구전문접속번호(기계낱말 파일기술자) {
    struct 자바주소 첫째값; unsigned 길이값 = sizeof(첫째값);
    intptr_t 반환값 = 호출(36, 파일기술자, (기계낱말)&첫째값, (기계낱말)&길이값);
    return (uint32_t)(반환값 < 0 ? 반환값 : (첫째값.Portowy_numer << 8 | 첫째값.Portowy_numer >> 8) & 65535);
}
기계낱말 도구밀리초(void) { return (uint32_t)호출(7, 0, 0, 0); }
기계낱말 도구화면너비(void) { return (uint32_t)화면너비읽기(); }
기계낱말 도구화면높이(void) { return (uint32_t)화면높이읽기(); }
기계낱말 도구화면기다리기(void) { return (uint32_t)화면키기다리기(); }
기계낱말 도구사각형(기계낱말 가로좌표, 기계낱말 세로좌표, 기계낱말 너비값, 기계낱말 높이값, 기계낱말 색상) {
    return (uint32_t)사용자호출(13, 가로좌표, 세로좌표, 색상, 너비값, 높이값, 0);
}

기계낱말 도구흐름(기계낱말 Akcija,기계낱말 파일기술자,기계낱말 Gódnota){
    if(Akcija==0)return (uint32_t)호출(32,2,1,6);
    struct 자바주소 첫째값=전문주소(Gódnota);
    if(Akcija==1){첫째값.Adresa=0;intptr_t 반환값=호출(33,파일기술자,(기계낱말)&첫째값,sizeof(첫째값));return (uint32_t)(반환값<0?반환값:호출(38,파일기술자,4,0));}
    if(Akcija==2)return (uint32_t)호출(37,파일기술자,(기계낱말)&첫째값,sizeof(첫째값));
    if(Akcija==3)return (uint32_t)호출(39,파일기술자,0,0);
    if(Akcija==4)return 도구전문접속번호(파일기술자);
    if(Akcija==5)return (uint32_t)호출(40,파일기술자,0,0);
    return (uint32_t)-22;
}
기계낱말 도구화면(기계낱말 Akcija,기계낱말 식별자,기계낱말 첫째값,기계낱말 둘째값,기계낱말 문자값,기계낱말 목적자료){return (uint32_t)사용자호출(20,Akcija,식별자,첫째값,둘째값,문자값,목적자료);}
기계낱말 도구화면글(기계낱말 식별자,기계낱말 Pólna_wariabla,기계낱말 개수){
    const 기계낱말 *원본주소=(const 기계낱말 *)Pólna_wariabla;uint32_t 자료[127];unsigned 항목수=0;
    if(개수>원본주소[0])return (uint32_t)-22;
    for(기계낱말 순번=0;순번<개수;순번++){unsigned 글자부호=원본주소[순번+1];if(글자부호>=0xd800&&글자부호<=0xdbff&&순번+1<개수){unsigned 낮은값=원본주소[++순번+1];if(낮은값<0xdc00||낮은값>0xdfff)return (uint32_t)-22;글자부호=0x10000+((글자부호-0xd800)<<10)+낮은값-0xdc00;}if(항목수==127)return (uint32_t)-22;자료[항목수++]=글자부호;}
    return (uint32_t)사용자호출(21,식별자,(기계낱말)자료,항목수,0,0,0);
}

extern __typeof__(도구글자) tool_character __attribute__((alias("도구글자")));
extern __typeof__(도구닫기) tool_close __attribute__((alias("도구닫기")));
extern __typeof__(도구밀리초) tool_millis __attribute__((alias("도구밀리초")));
extern __typeof__(도구바이트쓰기) tool_write_byte __attribute__((alias("도구바이트쓰기")));
extern __typeof__(도구바이트읽기) tool_read_byte __attribute__((alias("도구바이트읽기")));
extern __typeof__(도구분류) tool_kind __attribute__((alias("도구분류")));
extern __typeof__(도구사각형) tool_rectangle __attribute__((alias("도구사각형")));
extern __typeof__(도구쓰기) tool_write __attribute__((alias("도구쓰기")));
extern __typeof__(도구연결) tool_connect __attribute__((alias("도구연결")));
extern __typeof__(도구열기) tool_open __attribute__((alias("도구열기")));
extern __typeof__(도구인수) tool_argument __attribute__((alias("도구인수")));
extern __typeof__(도구인수개수) tool_argc __attribute__((alias("도구인수개수")));
extern __typeof__(도구읽기) tool_read __attribute__((alias("도구읽기")));
extern __typeof__(도구전문받기) tool_udp_recv __attribute__((alias("도구전문받기")));
extern __typeof__(도구전문보내기) tool_udp_send __attribute__((alias("도구전문보내기")));
extern __typeof__(도구전문열기) tool_udp_open __attribute__((alias("도구전문열기")));
extern __typeof__(도구전문접속번호) tool_udp_port __attribute__((alias("도구전문접속번호")));
extern __typeof__(도구전문주소보내기) tool_udp_send_address __attribute__((alias("도구전문주소보내기")));
extern __typeof__(도구출력) tool_print __attribute__((alias("도구출력")));
extern __typeof__(도구화면) tool_gui __attribute__((alias("도구화면")));
extern __typeof__(도구화면글) tool_gui_text __attribute__((alias("도구화면글")));
extern __typeof__(도구화면기다리기) tool_graphics_wait __attribute__((alias("도구화면기다리기")));
extern __typeof__(도구흐름) tool_stream __attribute__((alias("도구흐름")));
extern __typeof__(커널중단) kernel_panic __attribute__((alias("커널중단")));
