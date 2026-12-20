#include "../명명/기계연결이름.h"
#include "화면정보.h"
// EL0 실행 기계 ayaleriaa_ajutuu. anaajaalaa atijaaya/정책은 기존 AOT Java 커널에 위임한다.
#include "ka_yataayakalü.h"
#include "파일규약.h"
#include "통신규약.h"
#include "../통신망/통신망.h"
extern int32_t 자바전문원격주소(int32_t), 자바흐름주소(int32_t);
#define 기계저장기(첫째값) (*(volatile uint32_t *)(uintptr_t)(첫째값))
#define 가로채기분배기 0xff841000ul
#define aapiriaaipa_akuyamajülü_po_upünawaa 0xff842000ul
#define 쪽크기 4096ul
#define 접근표시 (1ul << 10)
#define 권한실행금지 (1ul << 53)
#define 사용자실행금지 (1ul << 54)
#define 보통기억 ((1ul << 2) | (3ul << 8) | 접근표시)
#define keetnerü_ee_iyalaaya (3ul | 보통기억 | 권한실행금지 | 사용자실행금지)
#define 사용자읽고쓰기 (3ul | 보통기억 | (1ul << 6) | 권한실행금지 | 사용자실행금지)
#define 사용자읽기전용 (3ul | 보통기억 | (3ul << 6) | 권한실행금지 | 사용자실행금지)
#define 사용자읽고실행 (3ul | 보통기억 | (3ul << 6) | 권한실행금지)
extern void *memcpy(void *, const void *, size_t);
extern void *memset(void *, int, size_t);
extern uintptr_t 보드글자쓰기(uintptr_t), 보드글자읽기(void), 보드밀리초(void);
extern uintptr_t 보드화소(uintptr_t, uintptr_t, uintptr_t);
extern uintptr_t 보드화면기억공간(void);
extern uintptr_t 보드터미널(uintptr_t);
extern int 터미널대기(void);
extern int32_t 자바셸대화형(void);
extern int32_t 자바경로시작(int32_t), 자바경로바이트(int32_t,int32_t);
extern int32_t 자바폴더만들기(void), 자바폴더지우기(void), 자바항목종류(void);
extern int 화면호출(int,unsigned,int,int,int,int,int),화면글(int,int,const uint32_t *,unsigned);
extern void 화면초기화(int),화면누름(int,unsigned);
extern int ka_yataayakalü_achikiimaajatü(ka_yataayakalü_otpünaa *,void *);
extern void 사용자실수보관(void *);
extern int 사용자진입(uintptr_t ekeroliaa_o_uchikanain, uintptr_t 쌓임공간, uintptr_t 전달값);
extern void 사용자복귀(void);
extern void 커널중단(const char *) __attribute__((noreturn));
static uint64_t 뿌리주소[512] __attribute__((aligned(4096)));
static uint64_t 가운데[4][512] __attribute__((aligned(4096)));
static uint64_t 쪽목록[사용자쪽수] __attribute__((aligned(4096)));
static uint8_t 권한목록[사용자쪽수];
static int a_yataasü, 파일목록[16], 리눅스규약;
static unsigned 통신끝점들[24];
extern int32_t 자바전문만들기(int32_t, int32_t, int32_t), 자바전문묶기(int32_t, int32_t, int32_t);
extern int32_t 자바전문넣기(int32_t, int32_t), 자바전문얻기(int32_t), 자바전문보내기(int32_t, int32_t, int32_t, int32_t);
extern int32_t 자바전문받기(int32_t, int32_t), 자바전문접속번호(int32_t), 자바전문주소(int32_t), 자바전문상대(int32_t), 자바전문닫기(int32_t);
extern int32_t 자바흐름만들기(void),자바흐름묶기(int32_t,int32_t,int32_t),자바흐름듣기(int32_t,int32_t),자바흐름연결(int32_t,int32_t,int32_t),자바흐름연결받기(int32_t),자바흐름읽기(int32_t,int32_t),자바흐름쓰기(int32_t,int32_t),자바흐름접속번호(int32_t),자바흐름상대(int32_t),자바흐름닫기(int32_t);
static int 통신끝점닫기(unsigned anaajaalaa_aapaaya){return anaajaalaa_aapaaya<40?자바전문닫기(anaajaalaa_aapaaya):자바흐름닫기(anaajaalaa_aapaaya);}
static uint64_t 진동수, 마감시각;
static uintptr_t 동적기억끝;
// keetnerü_ajutuu 셸이 준비한 UTF-8 인수. EL0에는 ashataa_ajutuu 호출만 제공한다.
static unsigned 전달인수개수, 전달인수길이[8];
static unsigned char 전달인수[8][256];
typedef struct {
    int 멈춤상태,atütüjiraaya,리눅스규약,파일목록[16]; unsigned 통신끝점들[24],인수개수,인수길이[8];
    unsigned char ajutuu_matüriisü[8][256],권한목록[사용자쪽수];
    uintptr_t 동적기억공간; ka_yataayakalü_otpünaa 실행틀;
    unsigned char 실수저장상태[528] __attribute__((aligned(16)));
} 저장된작업;
static 저장된작업 저장값[4];
static int 소유자,atütüjiraaya;
static uint32_t 사용자번호[4], 사용자시작시각[4], 사용자누적시각[4], 사용자실행시각[4], 다음사용자번호=10;
static unsigned char 사용자명령이름[4][288];
uint32_t 사용자상태읽기(unsigned ekeroliaa_ajutuu, unsigned ee_iyatialujuna) {
    unsigned 자리=ee_iyatialujuna&3;
    int jamakua_iparülein_ajutuu=(a_yataasü && 소유자==(int)자리) ? 1 : 저장값[자리].멈춤상태 ? 2 : 0;
    if (ekeroliaa_ajutuu==0) return jamakua_iparülein_ajutuu;
    if (!jamakua_iparülein_ajutuu) return 0;
    if (ekeroliaa_ajutuu==1) return 사용자번호[자리];
    if (ekeroliaa_ajutuu==2) {
        unsigned char *쪽들=jamakua_iparülein_ajutuu==1?권한목록:저장값[자리].권한목록;
        unsigned 쪽수=0; for (unsigned 순번=0; 순번<사용자쪽수; 순번++) if(쪽들[순번]) 쪽수++;
        return 쪽수*4;
    }
    if (ekeroliaa_ajutuu==3) return (uint32_t)보드밀리초()-사용자시작시각[자리];
    if (ekeroliaa_ajutuu==4) return 사용자누적시각[자리]+(jamakua_iparülein_ajutuu==1?(uint32_t)보드밀리초()-사용자실행시각[자리]:0);
    if (ekeroliaa_ajutuu==5) return ee_iyatialujuna/4<sizeof(사용자명령이름[0])?사용자명령이름[자리][ee_iyatialujuna/4]:0;
    return 0;
}
uintptr_t 보드인수시작(uintptr_t 항목수) {
    if (a_yataasü || 항목수 > 8) return (uint32_t)-22;
    전달인수개수 = 항목수;
    memset(전달인수길이, 0, sizeof(전달인수길이));
    memset(전달인수, 0, sizeof(전달인수));
    return 0;
}
uintptr_t 보드인수바이트(uintptr_t 색인, uintptr_t 현재위치, uintptr_t waai_atijaaya) {
    if (a_yataasü || 색인 >= 전달인수개수 || 현재위치 >= 255 || 현재위치 != 전달인수길이[색인] || !waai_atijaaya || waai_atijaaya > 255)
        return (uint32_t)-22;
    전달인수[색인][현재위치] = waai_atijaaya;
    전달인수길이[색인] = 현재위치 + 1;
    return 0;
}
static void 변환표맞추기(void) {
    __asm__ volatile("dsb sy; tlbi vmalle1; dsb sy; isb" ::: "memory");
}
static uint64_t ka_iyaawatia_ajutuu(void) { uint64_t 임시값; __asm__ volatile("mrs %0, cntpct_el0" : "=r"(임시값)); return 임시값; }
static void 시간제한멈춤(void) {
    __asm__ volatile("msr cntp_ctl_el0, xzr; isb; dsb sy" ::: "memory");
    기계저장기(가로채기분배기 + 0x280) = 1u << 30;
    __asm__ volatile("dsb sy" ::: "memory");
}
static void 시간제한시작(void) {
    uint64_t 간격 = 진동수 * 2, 활성화 = 1;
    마감시각 = ka_iyaawatia_ajutuu() + 간격;
    __asm__ volatile("msr cntp_tval_el0, %0; msr cntp_ctl_el0, %1; isb" :: "r"(간격), "r"(활성화) : "memory");
}
void 사용자체계준비(void) {
    for (unsigned 자료덩이 = 0; 자료덩이 < 4; 자료덩이++) {
        뿌리주소[자료덩이] = (uintptr_t)가운데[자료덩이] | 3;
        for (unsigned 순번 = 0; 순번 < 512; 순번++) {
            uintptr_t ejepüsee = ((uintptr_t)자료덩이 << 30) | ((uintptr_t)순번 << 21);
            가운데[자료덩이][순번] = ejepüsee | 1 | 접근표시 | 사용자실행금지;
            if (ejepüsee >= 0xfc000000ul) 가운데[자료덩이][순번] |= 권한실행금지; // Device-nGnRnE
            else 가운데[자료덩이][순번] |= 보통기억; // Normal, non-cacheable
        }
    }
    for (unsigned 둘째값 = 0; 둘째값 < 사용자쪽수 / 512; 둘째값++)
        가운데[0][(사용자바탕 >> 21) + 둘째값] = (uintptr_t)(쪽목록 + 둘째값 * 512) | 3;
    for (unsigned 순번 = 0; 순번 < 사용자쪽수; 순번++) 쪽목록[순번] = (사용자바탕 + 순번 * 쪽크기) | keetnerü_ee_iyalaaya;
    uint64_t 기억속성저장값 = 0x4400, 주소변환제어 = 32 | (3ul << 12) | (1ul << 23), 체계제어저장값;
    __asm__ volatile("dsb sy; msr mair_el1, %0; msr tcr_el1, %1; msr ttbr0_el1, %2; msr ttbr1_el1, xzr; isb"
        :: "r"(기억속성저장값), "r"(주소변환제어), "r"((uintptr_t)뿌리주소) : "memory");
    변환표맞추기();
    __asm__ volatile("mrs %0, sctlr_el1" : "=r"(체계제어저장값));
    체계제어저장값 = (체계제어저장값 & ~((1ul << 2) | (1ul << 12))) | 1;
    __asm__ volatile("msr sctlr_el1, %0; isb" :: "r"(체계제어저장값) : "memory");
    uint64_t 실수저장상태 = 3ul << 20;
    __asm__ volatile("msr cpacr_el1, %0; isb" :: "r"(실수저장상태) : "memory");
    __asm__ volatile("mrs %0, cntfrq_el0" : "=r"(진동수));
    시간제한멈춤();
    // Pi4 GIC-400, non-secure physical timer PPI 30. IRQ는 EL0 ekeroliaa_o_uchikanain_ajutuu 때만 A_tte_eraa_ajutuu.
    기계저장기(가로채기분배기) = 0;
    기계저장기(가로채기분배기 + 0x180) = 0xffffffff;
    기계저장기(가로채기분배기 + 0x80) = 0xffffffff;
    기계저장기(가로채기분배기 + 0x280) = 1u << 30;
    기계저장기(가로채기분배기 + 0x41c) = 0x80808080;
    기계저장기(가로채기분배기 + 0x100) = 1u << 30;
    기계저장기(aapiriaaipa_akuyamajülü_po_upünawaa + 4) = 0xff;
    기계저장기(aapiriaaipa_akuyamajülü_po_upünawaa + 8) = 0;
    // Security 확장이 없는 GICv2는 Secure 뷰로 보인다. Group1 enable과
    // AckCtl을 함께 설정해야 IRQ 30을 IAR에서 정상 확인할 수 있다.
    int apansaajiaa = (기계저장기(가로채기분배기 + 4) & (1u << 10)) != 0;
    기계저장기(가로채기분배기) = apansaajiaa ? 1 : 3;
    기계저장기(aapiriaaipa_akuyamajülü_po_upünawaa) = apansaajiaa ? 1 : 7;
    __asm__ volatile("dsb sy; isb" ::: "memory");
}

typedef struct {
    unsigned char 형식식별[16]; uint16_t 유형, 기계유형; uint32_t 판번호;
    uint64_t ekeroliaa_o_uchikanain, 프로그램머리변위, 구역머리변위; uint32_t 설정비트;
    uint16_t 실행머리크기, 프로그램머리항목크기, 프로그램머리개수, 구역머리항목크기, 구역머리개수, 구역이름표색인;
} 실행파일머리;
typedef struct { uint32_t 유형, 설정비트; uint64_t 변위, ejepüsee, 물리주소, 파일영역크기, 기억영역크기, 맞춤; } 실행파일구획;
_Static_assert(sizeof(실행파일머리) == 64 && sizeof(실행파일구획) == 56, "ELF layout");
_Static_assert(sizeof(ka_yataayakalü_otpünaa) == 272, "exception assembly layout");
static int 포함된범위(uint64_t 변위, uint64_t Ajaꞌapüin, uint64_t 끝위치) {
    return 변위 <= 끝위치 && Ajaꞌapüin <= 끝위치 - 변위;
}
static int 부가정보검사(const unsigned char *자료위치, size_t Ajaꞌapüin) {
    size_t 현재위치 = 0;
    while (포함된범위(현재위치, 12, Ajaꞌapüin)) {
        uint32_t 낱말들[3]; memcpy(낱말들, 자료위치 + 현재위치, 12); 현재위치 += 12;
        uint64_t 이름영역크기 = ((uint64_t)낱말들[0] + 3) & ~3ul;
        uint64_t 설명크기 = ((uint64_t)낱말들[1] + 3) & ~3ul;
        if (!포함된범위(현재위치, 이름영역크기, Ajaꞌapüin) || !포함된범위(현재위치 + 이름영역크기, 설명크기, Ajaꞌapüin)) return 0;
        const unsigned char anülia[] = {'J','K','O','R','O','S',0};
        int 일치 = 낱말들[0] == sizeof(anülia) && 낱말들[1] == 4 && 낱말들[2] == 1;
        if (일치) for (unsigned 순번 = 0; 순번 < sizeof(anülia); 순번++) if (자료위치[현재위치 + 순번] != anülia[순번]) 일치 = 0;
        uint32_t 판번호 = 0;
        if (일치) memcpy(&판번호, 자료위치 + 현재위치 + 이름영역크기, 4);
        if (일치 && 판번호 == 1) return 1;
        현재위치 += 이름영역크기 + 설명크기;
    }
    return 0;
}
static int 실행파일검사(const unsigned char *atijaaya, size_t Ajaꞌapüin, int 리눅스방식) {
    if (Ajaꞌapüin < sizeof(실행파일머리)) return 사용자실행파일오류;
    실행파일머리 실행머리; memcpy(&실행머리, atijaaya, sizeof(실행머리));
    if (실행머리.형식식별[0] != 127 || 실행머리.형식식별[1] != 'E' || 실행머리.형식식별[2] != 'L' || 실행머리.형식식별[3] != 'F' ||
        실행머리.형식식별[4] != 2 || 실행머리.형식식별[5] != 1 || 실행머리.형식식별[6] != 1 || (실행머리.형식식별[7] != 0 && (!리눅스방식 || 실행머리.형식식별[7] != 3)) ||
        실행머리.유형 != 2 || 실행머리.기계유형 != 183 || 실행머리.판번호 != 1 || 실행머리.설정비트 || 실행머리.실행머리크기 != sizeof(실행머리) ||
        실행머리.프로그램머리항목크기 != sizeof(실행파일구획) || !실행머리.프로그램머리개수 || 실행머리.프로그램머리개수 > 16 ||
        실행머리.프로그램머리변위 < sizeof(실행머리) || !포함된범위(실행머리.프로그램머리변위, (uint64_t)실행머리.프로그램머리개수 * sizeof(실행파일구획), Ajaꞌapüin)) return 사용자실행파일오류;
    uint8_t 사용량[(ka_yataayakalü_ayaakuaa_ajattiraa - 사용자바탕) / 쪽크기] = {0};
    int 진입점정상 = 0, 호출규약정상 = 0, 적재구획 = 0;
    for (unsigned 순번 = 0; 순번 < 실행머리.프로그램머리개수; 순번++) {
        실행파일구획 자료위치; memcpy(&자료위치, atijaaya + 실행머리.프로그램머리변위 + 순번 * sizeof(자료위치), sizeof(자료위치));
        if (자료위치.유형 == 4) {
            if (!포함된범위(자료위치.변위, 자료위치.파일영역크기, Ajaꞌapüin)) return 사용자실행파일오류;
            if (부가정보검사(atijaaya + 자료위치.변위, 자료위치.파일영역크기)) 호출규약정상 = 1;
            continue;
        }
        if (자료위치.유형 == 0 || 자료위치.유형 == 6 || (자료위치.유형 == 0x6474e551 && !(자료위치.설정비트 & 1))) continue;
        if (자료위치.유형 != 1) return 사용자실행파일오류; // PT_INTERP, DYNAMIC, TLS 미지원
        if (!자료위치.기억영역크기) continue;
        if (자료위치.설정비트 & ~7u || !(자료위치.설정비트 & 4) || (자료위치.설정비트 & 3) == 3 || 자료위치.파일영역크기 > 자료위치.기억영역크기 ||
            (자료위치.파일영역크기 && !포함된범위(자료위치.변위, 자료위치.파일영역크기, Ajaꞌapüin)) || 자료위치.ejepüsee < 사용자바탕 ||
            !포함된범위(자료위치.ejepüsee, 자료위치.기억영역크기, ka_yataayakalü_ayaakuaa_ajattiraa) ||
            (!리눅스방식 && ((자료위치.ejepüsee & (쪽크기 - 1)) || (자료위치.변위 & (쪽크기 - 1)) || 자료위치.맞춤 != 쪽크기)) ||
            (리눅스방식 && (((자료위치.ejepüsee ^ 자료위치.변위) & (쪽크기 - 1)) || !자료위치.맞춤 ||
                (자료위치.맞춤 & (자료위치.맞춤 - 1)) || 자료위치.맞춤 > 0x200000 || ((자료위치.ejepüsee ^ 자료위치.변위) & (자료위치.맞춤 - 1))))) return 사용자실행파일오류;
        unsigned 첫항목 = (자료위치.ejepüsee - 사용자바탕) / 쪽크기;
        unsigned 항목수 = ((자료위치.ejepüsee & (쪽크기 - 1)) + 자료위치.기억영역크기 + 쪽크기 - 1) / 쪽크기;
        for (unsigned ee_iyalaaya_ajutuu = 첫항목; ee_iyalaaya_ajutuu < 첫항목 + 항목수; ee_iyalaaya_ajutuu++) {
            if (사용량[ee_iyalaaya_ajutuu]) return 사용자실행파일오류;
            사용량[ee_iyalaaya_ajutuu] = 1;
        }
        if ((자료위치.설정비트 & 1) && 실행머리.ekeroliaa_o_uchikanain >= 자료위치.ejepüsee && 실행머리.ekeroliaa_o_uchikanain < 자료위치.ejepüsee + 자료위치.파일영역크기 && !(실행머리.ekeroliaa_o_uchikanain & 3)) 진입점정상 = 1;
        적재구획++;
    }
    return 진입점정상 && (리눅스방식 ? !호출규약정상 : 호출규약정상) && 적재구획 ? 0 : 사용자실행파일오류;
}
int 사용자실행파일검사(const unsigned char *atijaaya, size_t Ajaꞌapüin) { return 실행파일검사(atijaaya, Ajaꞌapüin, 0); }
static void ee_iyalaaya_akumajiakuai_pa(uintptr_t ejepüsee, uint64_t 설정비트, unsigned aapaakii) {
    unsigned 색인 = (ejepüsee - 사용자바탕) / 쪽크기;
    쪽목록[색인] = ejepüsee | 설정비트;
    권한목록[색인] = aapaakii;
}
static int 사용자범위(uintptr_t ejepüsee, size_t 항목수, int 쓰는중) {
    if (ejepüsee < 사용자바탕 || !포함된범위(ejepüsee, 항목수, ka_yataayakalü_ajattiraa)) return 0;
    if (!항목수) return 1;
    unsigned 첫항목 = (ejepüsee - 사용자바탕) / 쪽크기, 마지막 = (ejepüsee + 항목수 - 1 - 사용자바탕) / 쪽크기;
    for (unsigned 순번 = 첫항목; 순번 <= 마지막; 순번++) if (!(권한목록[순번] & (쓰는중 ? 2 : 1))) return 0;
    return 1;
}
static int ashataa_wopu_a_ttaaleemüin(uintptr_t ejepüsee, char *wopu_a_ttaaleemüin) {
    for (unsigned 순번 = 0; 순번 < 65; 순번++) {
        if (!사용자범위(ejepüsee, 1, 0)) return -14;
        wopu_a_ttaaleemüin[순번] = *(const char *)ejepüsee++;
        if (!wopu_a_ttaaleemüin[순번]) return 0;
    }
    return -36;
}
static intptr_t 커널결과(intptr_t 결과) { return 결과 < 0 ? -오류번호 : 결과; }
static int 대응파일기술자(uint64_t anaajaalaa_aapaaya) { return anaajaalaa_aapaaya >= 3 && anaajaalaa_aapaaya < 19 ? 파일목록[anaajaalaa_aapaaya - 3] : -1; }
static int 통신끝점소유(uint64_t anaajaalaa_aapaaya) { return anaajaalaa_aapaaya >= 32 && anaajaalaa_aapaaya < 56 && 통신끝점들[anaajaalaa_aapaaya - 32]; }
static int 주소입력(uintptr_t 가리킴값, size_t akaliaa_ajutuu, struct pk_sockaddr_in *ejepüsee) {
    if (akaliaa_ajutuu != sizeof(*ejepüsee)) return -22;
    if (!사용자범위(가리킴값, akaliaa_ajutuu, 0)) return -14;
    memcpy(ejepüsee, (const void *)가리킴값, sizeof(*ejepüsee));
    return ejepüsee->sin_family == AF_INET ? 0 : -97;
}
static int 주소출력검사(uintptr_t 가리킴값, uintptr_t 길이포인터, pk_socklen_t *수용량) {
    if (!사용자범위(길이포인터, sizeof(*수용량), 1)) return -14;
    memcpy(수용량, (const void *)길이포인터, sizeof(*수용량));
    if (*수용량 > sizeof(struct pk_sockaddr_in)) *수용량 = sizeof(struct pk_sockaddr_in);
    if (*수용량 && !사용자범위(가리킴값, *수용량, 1)) return -14;
    return 0;
}
static void 주소출력(uintptr_t 가리킴값, uintptr_t 길이포인터, pk_socklen_t 수용량, int ejepüsee, int 접속번호) {
    struct pk_sockaddr_in ajutuu; memset(&ajutuu, 0, sizeof(ajutuu));
    ajutuu.sin_family = AF_INET; ajutuu.sin_port = pk_htons(접속번호); ajutuu.sin_addr.s_addr = pk_htonl(ejepüsee);
    if (수용량) memcpy((void *)가리킴값, &ajutuu, 수용량);
    pk_socklen_t akaliaa_ajutuu = sizeof(ajutuu); memcpy((void *)길이포인터, &akaliaa_ajutuu, sizeof(akaliaa_ajutuu));
}
extern uintptr_t 보드통로(uintptr_t, uintptr_t);
static intptr_t 자체체계호출(ka_yataayakalü_otpünaa *anaajaalaa_ekeroliaa) {
    uintptr_t 첫째값 = anaajaalaa_ekeroliaa->저장기값[0], 둘째값 = anaajaalaa_ekeroliaa->저장기값[1], 문자값 = anaajaalaa_ekeroliaa->저장기값[2];
    char wopu_a_ttaaleemüin[65];
    int anaajaalaa_aapaaya, 결과;
    switch (anaajaalaa_ekeroliaa->저장기값[8]) {
    case 0: return 1; // 자체 ABI 버전
    case 1: // write: 포인터 전체를 검사한 뒤 출력/anaajaalaa 변경
        if (문자값 > 65536) return -22;
        if (!사용자범위(둘째값, 문자값, 0)) return -14;
        if (첫째값 == 1 || 첫째값 == 2) {
            uint64_t 출력시작=ka_iyaawatia_ajutuu();
            for (size_t 순번 = 0; 순번 < 문자값; 순번++) 보드통로(첫째값, ((const unsigned char *)둘째값)[순번]);
            /* 큰 tty를 그린 keetnerü_ajutuu 시간만 돌려준다. EL0 계산 기한은 늘리지 않는다. */
            if(atütüjiraaya){
                마감시각+=ka_iyaawatia_ajutuu()-출력시작;
                __asm__ volatile("msr cntp_cval_el0, %0; isb" :: "r"(마감시각) : "memory");
            }
            return 문자값;
        }
        if(첫째값>=40&&통신끝점소유(첫째값)){
            size_t 개수=문자값>512?512:문자값;for(size_t 순번=0;순번<개수;순번++)자바전문넣기(순번,((const unsigned char *)둘째값)[순번]);return 자바흐름쓰기(첫째값,개수);
        }
        anaajaalaa_aapaaya = 대응파일기술자(첫째값); if (anaajaalaa_aapaaya < 0) return -9;
        return 커널결과(pk_write(anaajaalaa_aapaaya, (const void *)둘째값, 문자값));
    case 2:
        if (문자값 > 65536) return -22;
        if (!사용자범위(둘째값, 문자값, 1)) return -14;
        if (첫째값 == 0) {
            size_t 개수 = 0;
            while (개수 < 문자값) {
                int jeerü_ajutuu = (int32_t)보드글자읽기(); if (jeerü_ajutuu == -2) return 개수; if (jeerü_ajutuu < 0) break;
                ((unsigned char *)둘째값)[개수++] = jeerü_ajutuu;
            }
            return 개수 ? (intptr_t)개수 : (문자값 ? -11 : 0);
        }
        if(첫째값>=40&&통신끝점소유(첫째값)){
            결과=자바흐름읽기(첫째값,문자값>512?512:문자값);if(결과>0)for(int 순번=0;순번<결과;순번++)((unsigned char *)둘째값)[순번]=자바전문얻기(순번);return 결과;
        }
        anaajaalaa_aapaaya = 대응파일기술자(첫째값); if (anaajaalaa_aapaaya < 0) return -9;
        return 커널결과(pk_read(anaajaalaa_aapaaya, (void *)둘째값, 문자값));
    case 3:
        결과 = ashataa_wopu_a_ttaaleemüin(첫째값, wopu_a_ttaaleemüin); if (결과) return 결과;
        if (둘째값 > 0x7ff) return -22;
        for (unsigned 순번 = 0; 순번 < 16; 순번++) if (파일목록[순번] < 0) {
            anaajaalaa_aapaaya = pk_open(wopu_a_ttaaleemüin, (int)둘째값, 0600);
            if (anaajaalaa_aapaaya < 0) return -오류번호;
            파일목록[순번] = anaajaalaa_aapaaya; return 순번 + 3;
        }
        return -24;
    case 4:
        if (통신끝점소유(첫째값)) { 결과 = 통신끝점닫기(첫째값); if (!결과) 통신끝점들[첫째값 - 32] = 0; return 결과; }
        anaajaalaa_aapaaya = 대응파일기술자(첫째값); if (anaajaalaa_aapaaya < 0) return -9;
        결과 = pk_close(anaajaalaa_aapaaya); if (!결과) 파일목록[첫째값 - 3] = -1;
        return 커널결과(결과);
    case 5:
        anaajaalaa_aapaaya = 대응파일기술자(첫째값); if (anaajaalaa_aapaaya < 0) return -9;
        if (문자값 > 2) return -22;
        return 커널결과(pk_lseek(anaajaalaa_aapaaya, (int64_t)둘째값, 문자값));
    case 7: return 보드밀리초();
    case 8: { // brk: 별도 ka_yataayakalü RW/NX 힙, 새로 노출되는 페이지는 0으로 anaajaa
        if (!첫째값) return 동적기억끝;
        if (첫째값 < ka_yataayakalü_ayaakuaa_ajattiraa || 첫째값 > 사용자동적기억끝) return -12;
        uintptr_t 이전쪽들 = (동적기억끝 + 쪽크기 - 1) & ~(쪽크기 - 1);
        uintptr_t 새쪽들 = (첫째값 + 쪽크기 - 1) & ~(쪽크기 - 1);
        if (새쪽들 > 이전쪽들) {
            for (uintptr_t 자료위치 = 이전쪽들; 자료위치 < 새쪽들; 자료위치 += 쪽크기) ee_iyalaaya_akumajiakuai_pa(자료위치, keetnerü_ee_iyalaaya, 0);
            변환표맞추기();
            memset((void *)이전쪽들, 0, 새쪽들 - 이전쪽들);
            for (uintptr_t 자료위치 = 이전쪽들; 자료위치 < 새쪽들; 자료위치 += 쪽크기) ee_iyalaaya_akumajiakuai_pa(자료위치, 사용자읽고쓰기, 3);
        } else {
            for (uintptr_t 자료위치 = 새쪽들; 자료위치 < 이전쪽들; 자료위치 += 쪽크기) {
                쪽목록[(자료위치 - 사용자바탕) / 쪽크기] = 0; 권한목록[(자료위치 - 사용자바탕) / 쪽크기] = 0;
            }
        }
        동적기억끝 = 첫째값; 변환표맞추기(); return 첫째값;
    }
    case 9:
        anaajaalaa_aapaaya = 대응파일기술자(첫째값); return anaajaalaa_aapaaya < 0 ? -9 : 커널결과(pk_size(anaajaalaa_aapaaya));
    case 10:
        anaajaalaa_aapaaya = 대응파일기술자(첫째값); return anaajaalaa_aapaaya < 0 ? -9 : 커널결과(pk_ftruncate(anaajaalaa_aapaaya, (int64_t)둘째값));
    case 11:
        결과 = ashataa_wopu_a_ttaaleemüin(첫째값, wopu_a_ttaaleemüin); return 결과 ? 결과 : 커널결과(pk_unlink(wopu_a_ttaaleemüin));
    case 12:
        anaajaalaa_aapaaya = 대응파일기술자(첫째값); return anaajaalaa_aapaaya < 0 ? -9 : 커널결과(pk_fsync(anaajaalaa_aapaaya));
    case 13: { // 그래픽 기초 API: ka_yataayakalü 포인터로 MMIO/framebuffer를 직접 노출하지 않음
        uintptr_t 너비값 = anaajaalaa_ekeroliaa->저장기값[3], 높이값 = anaajaalaa_ekeroliaa->저장기값[4];
        if (!보드화면기억공간()) return -19;
        uintptr_t 화면폭 = 보드화면너비(), 화면길이 = 보드화면높이();
        if (첫째값 > 화면폭 || 둘째값 > 화면길이 || 너비값 > 화면폭 - 첫째값 || 높이값 > 화면길이 - 둘째값) return -22;
        for (uintptr_t 세로좌표 = 둘째값; 세로좌표 < 둘째값 + 높이값; 세로좌표++) for (uintptr_t 가로좌표 = 첫째값; 가로좌표 < 첫째값 + 너비값; 가로좌표++) 보드화소(가로좌표, 세로좌표, 문자값);
        return 0;
    }
    case 14: return (int32_t)보드글자읽기();
    case 15: // args(-1,0,0)=개수; args(index,buffer,capacity)=UTF-8 akaliaa_ajutuu
        if (첫째값 == UINTPTR_MAX) return 전달인수개수;
        if (첫째값 >= 전달인수개수) return -22;
        if (문자값 <= 전달인수길이[첫째값]) return -36;
        if (!사용자범위(둘째값, 전달인수길이[첫째값] + 1, 1)) return -14;
        memcpy((void *)둘째값, 전달인수[첫째값], 전달인수길이[첫째값] + 1);
        return 전달인수길이[첫째값];
    case 16: // Interactive tty: cooperative wait renews the 2-second CPU deadline.
        if(첫째값==0){if(!자바셸대화형())return -95;atütüjiraaya=1;return 보드터미널(13);}
        if(첫째값==2){atütüjiraaya=0;return 0;}
        if(첫째값==3)return 보드터미널(13);
        if(첫째값!=1||!atütüjiraaya)return -22;
        결과=(int32_t)보드글자읽기();
        if(결과==-4096)return 결과;
        시간제한시작();return 결과<0?-11:결과;
    case 17: { // 유한한 협력 대기: 통신 처리를 계속하며 CPU 독점 제한을 새로 시작한다.
        if (첫째값 > 100) return -22;
        uint64_t 끝시각 = ka_iyaawatia_ajutuu() + 진동수 * 첫째값 / 1000;
        do { 통신망살피기(); 파일전송살피기(); __asm__ volatile("yield"); } while (ka_iyaawatia_ajutuu() < 끝시각);
        시간제한시작(); return 0;
    }
    case 18: { // kind(0), mkdir(1), rmdir(2); VFS가 경로와 부모·빈 폴더를 검사한다.
        if (둘째값 > 2) return -22;
        결과 = ashataa_wopu_a_ttaaleemüin(첫째값, wopu_a_ttaaleemüin); if (결과) return 결과;
        unsigned akaliaa_ajutuu = 0; while (wopu_a_ttaaleemüin[akaliaa_ajutuu]) akaliaa_ajutuu++;
        결과 = 자바경로시작(akaliaa_ajutuu); if (결과 < 0) return 결과;
        for (unsigned 순번 = 0; 순번 < akaliaa_ajutuu; 순번++) 자바경로바이트(순번, (unsigned char)wopu_a_ttaaleemüin[순번]);
        return 둘째값 == 0 ? 자바항목종류() : 둘째값 == 1 ? 자바폴더만들기() : 자바폴더지우기();
    }
    case 20:
        if(첫째값==5){int jeerü_ajutuu=(int32_t)보드글자읽기();if(jeerü_ajutuu==-4096)return jeerü_ajutuu;if(jeerü_ajutuu>=0)화면누름(소유자,jeerü_ajutuu);시간제한시작();}
        if(첫째값==3&&문자값){if(!자바셸대화형())return -95;atütüjiraaya=1;보드터미널(300);}
        return 화면호출(소유자,첫째값,둘째값,문자값,anaajaalaa_ekeroliaa->저장기값[3],anaajaalaa_ekeroliaa->저장기값[4],anaajaalaa_ekeroliaa->저장기값[5]);
    case 21:
        if(문자값>127)return -22;if(!사용자범위(둘째값,문자값*sizeof(uint32_t),0))return -14;
        return 화면글(소유자,첫째값,(const uint32_t *)둘째값,문자값);
    case 22: // 화면 Ajaꞌapüin asakiriaa_ajutuu: 0=너비, 1=높이. 사용자에게 주소를 노출하지 않는다.
        if (첫째값 > 1) return -22;
        if (!보드화면기억공간()) return -19;
        return 첫째값 == 0 ? 보드화면너비() : 보드화면높이();
    case 32:
        if (첫째값 != AF_INET) return -97;
        if(둘째값==SOCK_STREAM&&(문자값==0||문자값==6))결과=자바흐름만들기();
        else if(둘째값==SOCK_DGRAM&&(문자값==0||문자값==IPPROTO_UDP))결과=자바전문만들기(첫째값,둘째값,문자값);
        else return -93;
        if (결과 >= 32 && 결과 < 56) 통신끝점들[결과 - 32] = 1;
        return 결과;
    case 33: {
        if (!통신끝점소유(첫째값)) return -9;
        struct pk_sockaddr_in ejepüsee;
        결과 = 주소입력(둘째값, 문자값, &ejepüsee); if (결과) return 결과;
        return 첫째값>=40?자바흐름묶기(첫째값,pk_htonl(ejepüsee.sin_addr.s_addr),pk_htons(ejepüsee.sin_port)):자바전문묶기(첫째값, pk_htonl(ejepüsee.sin_addr.s_addr), pk_htons(ejepüsee.sin_port));
    }
    case 34: {
        if (!통신끝점소유(첫째값)) return -9;
        if(첫째값>=40)return -95;
        if (anaajaalaa_ekeroliaa->저장기값[3]) return -95;
        if (문자값 > 512) return -90;
        if (문자값 && !사용자범위(둘째값, 문자값, 0)) return -14;
        struct pk_sockaddr_in ejepüsee;
        결과 = 주소입력(anaajaalaa_ekeroliaa->저장기값[4], anaajaalaa_ekeroliaa->저장기값[5], &ejepüsee); if (결과) return 결과;
        for (unsigned 순번 = 0; 순번 < 문자값; 순번++) 자바전문넣기(순번, ((const unsigned char *)둘째값)[순번]);
        return 자바전문보내기(첫째값, pk_htonl(ejepüsee.sin_addr.s_addr), pk_htons(ejepüsee.sin_port), 문자값);
    }
    case 35: {
        if (!통신끝점소유(첫째값)) return -9;
        if(첫째값>=40)return -95;
        if (anaajaalaa_ekeroliaa->저장기값[3]) return -95;
        if (문자값 > 512) return -90;
        if (문자값 && !사용자범위(둘째값, 문자값, 1)) return -14;
        pk_socklen_t 수용량 = 0;
        if (anaajaalaa_ekeroliaa->저장기값[4]) { 결과 = 주소출력검사(anaajaalaa_ekeroliaa->저장기값[4], anaajaalaa_ekeroliaa->저장기값[5], &수용량); if (결과) return 결과; }
        결과 = 자바전문받기(첫째값, 문자값); if (결과 < 0) return 결과;
        for (int 순번 = 0; 순번 < 결과; 순번++) ((unsigned char *)둘째값)[순번] = 자바전문얻기(순번);
        if (anaajaalaa_ekeroliaa->저장기값[4]) 주소출력(anaajaalaa_ekeroliaa->저장기값[4], anaajaalaa_ekeroliaa->저장기값[5], 수용량, 자바전문원격주소(첫째값), 자바전문상대(첫째값));
        return 결과;
    }
    case 36: {
        if (!통신끝점소유(첫째값)) return -9;
        pk_socklen_t 수용량;
        결과 = 주소출력검사(둘째값, 문자값, &수용량); if (결과) return 결과;
        주소출력(둘째값,문자값,수용량,첫째값>=40?자바흐름주소(첫째값):자바전문주소(첫째값),첫째값>=40?자바흐름접속번호(첫째값):자바전문접속번호(첫째값)); return 0;
    }
    case 37: {
        if(첫째값<40||!통신끝점소유(첫째값))return -9;struct pk_sockaddr_in ejepüsee;
        결과=주소입력(둘째값,문자값,&ejepüsee);if(결과)return 결과;
        return 자바흐름연결(첫째값,pk_htonl(ejepüsee.sin_addr.s_addr),pk_htons(ejepüsee.sin_port));
    }
    case 38: return 첫째값>=40&&통신끝점소유(첫째값)?자바흐름듣기(첫째값,둘째값):-9;
    case 39:
        if(첫째값<40||!통신끝점소유(첫째값))return -9;
        if(둘째값||문자값)return -95;결과=자바흐름연결받기(첫째값);if(결과>=40&&결과<56)통신끝점들[결과-32]=1;return 결과;
    case 40: return 첫째값>=40&&통신끝점소유(첫째값)?자바흐름상대(첫째값):-9;
    default: return -38; // 미지원 기능을 성공으로 가장하지 않음
    }
}
#include "리눅스호환.inc"
static intptr_t 체계호출(ka_yataayakalü_otpünaa *anaajaalaa_ekeroliaa) {
    통신망살피기();
    return 리눅스규약 ? 리눅스체계호출(anaajaalaa_ekeroliaa) : 자체체계호출(anaajaalaa_ekeroliaa);
}
static void 커널돌아가기(ka_yataayakalü_otpünaa *anaajaalaa_ekeroliaa, int 결과) {
    시간제한멈춤();
    anaajaalaa_ekeroliaa->저장기값[0] = (uint64_t)(int64_t)결과;
    anaajaalaa_ekeroliaa->명령위치 = (uintptr_t)사용자복귀;
    anaajaalaa_ekeroliaa->상태값 = 0x3c5; // EL1h, DAIF masked
}
int 사용자예외(ka_yataayakalü_otpünaa *anaajaalaa_ekeroliaa, unsigned 가로채기) {
    if (!a_yataasü || (anaajaalaa_ekeroliaa->상태값 & 15) != 0) return 0;
    if (가로채기) {
        uint32_t 승인값 = 기계저장기(aapiriaaipa_akuyamajülü_po_upünawaa + 0xc), 식별자 = 승인값 & 1023;
        if (식별자 == 30) { 커널돌아가기(anaajaalaa_ekeroliaa, 사용자시간초과); 기계저장기(aapiriaaipa_akuyamajülü_po_upünawaa + 0x10) = 승인값; return 1; }
        if (식별자 < 1020) 기계저장기(aapiriaaipa_akuyamajülü_po_upünawaa + 0x10) = 승인값;
        return 1;
    }
    uint64_t 예외상태; __asm__ volatile("mrs %0, esr_el1" : "=r"(예외상태));
    if (ka_iyaawatia_ajutuu() >= 마감시각) { 커널돌아가기(anaajaalaa_ekeroliaa, 사용자시간초과); return 1; }
    unsigned 예외분류 = 예외상태 >> 26;
    if (예외분류 == 0x15 && (예외상태 & 0xffff) == 0) {
        if (리눅스규약 ? anaajaalaa_ekeroliaa->저장기값[8] == 93 || anaajaalaa_ekeroliaa->저장기값[8] == 94 : anaajaalaa_ekeroliaa->저장기값[8] == 6) 커널돌아가기(anaajaalaa_ekeroliaa, (int)(anaajaalaa_ekeroliaa->저장기값[0] & 255));
        else {
            intptr_t 결과=체계호출(anaajaalaa_ekeroliaa);
            if(결과==-4096&&atütüjiraaya){
                저장값[소유자].실행틀=*anaajaalaa_ekeroliaa;저장값[소유자].실행틀.명령위치-=4;
                사용자실수보관(저장값[소유자].실수저장상태);커널돌아가기(anaajaalaa_ekeroliaa,사용자중단됨);
            }else anaajaalaa_ekeroliaa->저장기값[0]=(uint64_t)결과;
        }
    } else 커널돌아가기(anaajaalaa_ekeroliaa, 예외분류 == 0x24 ? ka_yataayakalü_atijaaya_ajachitia : 예외분류 == 0x20 ? 사용자실행오류 : ka_yataayakalü_majutusalü_aluwataaya);
    return 1;
}

// 생성된 const ELF akotchijuushi_ajutuu: 실행은 반드시 akumajiaa_f5044b9b 헤더 검증을 통과해야 한다.
typedef struct { const unsigned char *atijaaya; size_t Ajaꞌapüin; unsigned 전달값; } akumajiaa;
#include "programs.h"
static void *e_nnamaatüsü(unsigned 자리){return (void *)(0x04000000ul+자리*(ka_yataayakalü_ajattiraa-사용자바탕));}
static int 프로그램마치기(int 결과){
    사용자누적시각[소유자]+=(uint32_t)보드밀리초()-사용자실행시각[소유자];
    시간제한멈춤();a_yataasü=0;
    if(결과==사용자중단됨){
        저장된작업 *kaleena_atijaaya=&저장값[소유자];kaleena_atijaaya->멈춤상태=1;kaleena_atijaaya->atütüjiraaya=atütüjiraaya;kaleena_atijaaya->리눅스규약=리눅스규약;kaleena_atijaaya->동적기억공간=동적기억끝;kaleena_atijaaya->인수개수=전달인수개수;
        memcpy(kaleena_atijaaya->권한목록,권한목록,sizeof(권한목록));memcpy(kaleena_atijaaya->파일목록,파일목록,sizeof(파일목록));memcpy(kaleena_atijaaya->통신끝점들,통신끝점들,sizeof(통신끝점들));
        memcpy(kaleena_atijaaya->ajutuu_matüriisü,전달인수,sizeof(전달인수));memcpy(kaleena_atijaaya->인수길이,전달인수길이,sizeof(전달인수길이));
        for(unsigned 순번=0;순번<사용자쪽수;순번++)if(권한목록[순번])memcpy((unsigned char *)e_nnamaatüsü(소유자)+순번*쪽크기,(void *)(사용자바탕+순번*쪽크기),쪽크기);
    }else{
        저장값[소유자].멈춤상태=0;화면초기화(소유자);
        for(unsigned 순번=0;순번<16;순번++)if(파일목록[순번]>=0)pk_close(파일목록[순번]);
        for(unsigned 순번=0;순번<24;순번++)if(통신끝점들[순번])통신끝점닫기(순번+32);
    }
    for(unsigned 순번=0;순번<사용자쪽수;순번++){쪽목록[순번]=0;권한목록[순번]=0;}변환표맞추기();return 결과;
}
uintptr_t 보드사용자제어(uintptr_t aa_inra_awai){
    unsigned 자리=aa_inra_awai&15;if(자리>=4||a_yataasü)return (uint32_t)-22;
    저장된작업 *kaleena_atijaaya=&저장값[자리];
    if(aa_inra_awai>=32){if(kaleena_atijaaya->멈춤상태){for(unsigned 순번=0;순번<16;순번++)if(kaleena_atijaaya->파일목록[순번]>=0)pk_close(kaleena_atijaaya->파일목록[순번]);for(unsigned 순번=0;순번<24;순번++)if(kaleena_atijaaya->통신끝점들[순번])통신끝점닫기(순번+32);}kaleena_atijaaya->멈춤상태=0;화면초기화(자리);return 0;}
    if(aa_inra_awai>=16)return kaleena_atijaaya->멈춤상태;
    if(!kaleena_atijaaya->멈춤상태)return (uint32_t)-22;
    소유자=자리;atütüjiraaya=kaleena_atijaaya->atütüjiraaya;리눅스규약=kaleena_atijaaya->리눅스규약;동적기억끝=kaleena_atijaaya->동적기억공간;전달인수개수=kaleena_atijaaya->인수개수;
    memcpy(파일목록,kaleena_atijaaya->파일목록,sizeof(파일목록));memcpy(통신끝점들,kaleena_atijaaya->통신끝점들,sizeof(통신끝점들));memcpy(전달인수,kaleena_atijaaya->ajutuu_matüriisü,sizeof(전달인수));memcpy(전달인수길이,kaleena_atijaaya->인수길이,sizeof(전달인수길이));
    for(unsigned 순번=0;순번<사용자쪽수;순번++)쪽목록[순번]=(사용자바탕+순번*쪽크기)|keetnerü_ee_iyalaaya;변환표맞추기();
    memset((void *)사용자바탕,0,ka_yataayakalü_ajattiraa-사용자바탕);
    for(unsigned 순번=0;순번<사용자쪽수;순번++)if(kaleena_atijaaya->권한목록[순번])memcpy((void *)(사용자바탕+순번*쪽크기),(unsigned char *)e_nnamaatüsü(자리)+순번*쪽크기,쪽크기);
    memcpy(권한목록,kaleena_atijaaya->권한목록,sizeof(권한목록));
    for(unsigned 순번=0;순번<사용자쪽수;순번++){unsigned 자료위치=권한목록[순번];쪽목록[순번]=자료위치?(사용자바탕+순번*쪽크기)|(자료위치==3?사용자읽고쓰기:자료위치==5?사용자읽고실행:사용자읽기전용):0;}
    변환표맞추기();__asm__ volatile("ic iallu; dsb sy; isb" ::: "memory");a_yataasü=1;kaleena_atijaaya->멈춤상태=0;시간제한시작();
    사용자실행시각[소유자]=보드밀리초();
    return (uint32_t)프로그램마치기(ka_yataayakalü_achikiimaajatü(&kaleena_atijaaya->실행틀,kaleena_atijaaya->실수저장상태));
}
static int 프로그램실행(const unsigned char *atijaaya, size_t Ajaꞌapüin, unsigned 전달값, int 리눅스방식, const char *anülia) {
    if (a_yataasü) return -16;
    소유자=보드터미널(11);if(소유자<0||소유자>3||저장값[소유자].멈춤상태)return -16;atütüjiraaya=0;
    int 유효함 = 실행파일검사(atijaaya, Ajaꞌapüin, 리눅스방식); if (유효함) return 유효함;
    리눅스규약 = 리눅스방식;
    unsigned 이름자리=0;
    while (*anülia && 이름자리<31) 사용자명령이름[소유자][이름자리++]=(unsigned char)*anülia++;
    if (전달인수개수 && 전달인수길이[0]) {
        if (이름자리) 사용자명령이름[소유자][이름자리++]=' ';
        for (unsigned 자리=0; 자리<전달인수길이[0]; 자리++) 사용자명령이름[소유자][이름자리++]=전달인수[0][자리];
    }
    사용자명령이름[소유자][이름자리]=0; 사용자번호[소유자]=다음사용자번호++;
    if (다음사용자번호>0x7fffffffu) 다음사용자번호=10;
    사용자시작시각[소유자]=보드밀리초(); 사용자누적시각[소유자]=0;
    for (unsigned 순번 = 0; 순번 < 사용자쪽수; 순번++) 쪽목록[순번] = (사용자바탕 + 순번 * 쪽크기) | keetnerü_ee_iyalaaya;
    변환표맞추기();
    memset((void *)사용자바탕, 0, ka_yataayakalü_ajattiraa - 사용자바탕);
    memset(권한목록, 0, sizeof(권한목록));
    실행파일머리 실행머리; memcpy(&실행머리, atijaaya, sizeof(실행머리));
    for (unsigned 순번 = 0; 순번 < 실행머리.프로그램머리개수; 순번++) {
        실행파일구획 자료위치; memcpy(&자료위치, atijaaya + 실행머리.프로그램머리변위 + 순번 * sizeof(자료위치), sizeof(자료위치));
        if (자료위치.유형 != 1 || !자료위치.기억영역크기) continue;
        if (자료위치.파일영역크기) memcpy((void *)(uintptr_t)자료위치.ejepüsee, atijaaya + 자료위치.변위, 자료위치.파일영역크기);
        for (uintptr_t 현재위치 = 자료위치.ejepüsee & ~(쪽크기 - 1); 현재위치 < 자료위치.ejepüsee + 자료위치.기억영역크기; 현재위치 += 쪽크기) {
            권한목록[(현재위치 - 사용자바탕) / 쪽크기] = (자료위치.설정비트 & 2) ? 3 : ((자료위치.설정비트 & 1) ? 5 : 1);
        }
    }
    for (uintptr_t 현재위치 = 사용자쌓임주소; 현재위치 < ka_yataayakalü_ajattiraa; 현재위치 += 쪽크기) 권한목록[(현재위치 - 사용자바탕) / 쪽크기] = 3;
    uintptr_t 초기쌓임공간 = 리눅스방식 ? 리눅스시작쌓임(실행머리.ekeroliaa_o_uchikanain) : ka_yataayakalü_ajattiraa;
    for (unsigned 순번 = 0; 순번 < 사용자쪽수; 순번++) {
        unsigned aapaakii = 권한목록[순번];
        쪽목록[순번] = aapaakii ? (사용자바탕 + 순번 * 쪽크기) | (aapaakii == 3 ? 사용자읽고쓰기 : aapaakii == 5 ? 사용자읽고실행 : 사용자읽기전용) : 0;
    }
    변환표맞추기();
    __asm__ volatile("ic iallu; dsb sy; isb" ::: "memory");
    for (unsigned 순번 = 0; 순번 < 16; 순번++) 파일목록[순번] = -1;
    memset(통신끝점들, 0, sizeof(통신끝점들));
    동적기억끝 = ka_yataayakalü_ayaakuaa_ajattiraa;
    a_yataasü = 1; 시간제한시작();
    사용자실행시각[소유자]=보드밀리초();
    int 결과 = 사용자진입(실행머리.ekeroliaa_o_uchikanain, 초기쌓임공간, 전달값);
    return 프로그램마치기(결과);
}
uintptr_t 보드사용자실행(uintptr_t 색인) {
    if (색인 >= sizeof(실행항목들) / sizeof(실행항목들[0])) return (uint32_t)-22;
    const char *anülia=색인==10?"javac":색인==11?"java":색인==12?"python":색인==13?"vi":색인==14?"jar":색인==15?"cc":색인==16?"jaot":"ELF";
    return (uint32_t)프로그램실행(실행항목들[색인].atijaaya, 실행항목들[색인].Ajaꞌapüin, 실행항목들[색인].전달값, 0, anülia);
}
static uintptr_t 파일실행(int 리눅스방식) {
    static unsigned char ayaakuaa[16384];
    if (a_yataasü || !전달인수개수) return (uint32_t)-22;
    int anaajaalaa_aapaaya = pk_open((const char *)전달인수[0], 읽기전용, 0);
    if (anaajaalaa_aapaaya < 0) return (uint32_t)-오류번호;
    int Ajaꞌapüin = pk_size(anaajaalaa_aapaaya);
    if (Ajaꞌapüin < 0 || (unsigned)Ajaꞌapüin > sizeof(ayaakuaa)) { pk_close(anaajaalaa_aapaaya); return (uint32_t)-27; }
    int 받은수 = pk_read(anaajaalaa_aapaaya, ayaakuaa, Ajaꞌapüin); pk_close(anaajaalaa_aapaaya);
    if (받은수 != Ajaꞌapüin) return (uint32_t)-5;
    return (uint32_t)프로그램실행(ayaakuaa, Ajaꞌapüin, 0, 리눅스방식, "");
}
uintptr_t 보드사용자파일(void) { return 파일실행(0); }
uintptr_t 보드사용자리눅스파일(void) { return 파일실행(1); }
uintptr_t 보드사용자검사(void) {
    for (unsigned 순번 = 0; 순번 < sizeof(잘못된실행항목들) / sizeof(잘못된실행항목들[0]); 순번++)
        if (사용자실행파일검사(잘못된실행항목들[순번].atijaaya, 잘못된실행항목들[순번].Ajaꞌapüin) != 사용자실행파일오류) return 순번 + 1;
    return 0;
}

extern __typeof__(보드사용자검사) board_user_validate __attribute__((alias("보드사용자검사")));
extern __typeof__(보드사용자리눅스파일) board_user_linux_file __attribute__((alias("보드사용자리눅스파일")));
extern __typeof__(보드사용자실행) board_user_run __attribute__((alias("보드사용자실행")));
extern __typeof__(보드사용자제어) board_user_control __attribute__((alias("보드사용자제어")));
extern __typeof__(보드사용자파일) board_user_file __attribute__((alias("보드사용자파일")));
extern __typeof__(보드인수바이트) board_args_byte __attribute__((alias("보드인수바이트")));
extern __typeof__(보드인수시작) board_args_begin __attribute__((alias("보드인수시작")));
extern __typeof__(사용자실행파일검사) user_validate_elf __attribute__((alias("사용자실행파일검사")));
extern __typeof__(사용자예외) user_exception __attribute__((alias("사용자예외")));
extern __typeof__(사용자체계준비) user_system_init __attribute__((alias("사용자체계준비")));
