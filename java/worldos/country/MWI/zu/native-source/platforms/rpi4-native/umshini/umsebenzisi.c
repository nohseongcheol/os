#include "../명명/기계연결이름.h"
#include "화면정보.h"
// EL0 yenza_umyalo umshini ugqinsi_inani. Ihele imininingwane/정책은 기존 AOT Java 커널에 위임한다.
#include "umsebenzisi.h"
#include "파일규약.h"
#include "통신규약.h"
#include "../iNethiwekhi_Isitaki/iNethiwekhi_Isitaki.h"
extern int32_t 자바전문원격주소(int32_t), 자바흐름주소(int32_t);
#define umshini_bhalisa(첫째값) (*(volatile uint32_t *)(uintptr_t)(첫째값))
#define i_IRQ_umsabalalisi 0xff841000ul
#define i_IRQ_i_CPU_ukusebenzisana 0xff842000ul
#define ubungako_bekhasi 4096ul
#define 접근표시 (1ul << 10)
#define 권한실행금지 (1ul << 53)
#define 사용자실행금지 (1ul << 54)
#define 보통기억 ((1ul << 2) | (3ul << 8) | 접근표시)
#define ikhenela_ikhasi (3ul | 보통기억 | 권한실행금지 | 사용자실행금지)
#define umsebenzisi_fundeka_bhaleka (3ul | 보통기억 | (1ul << 6) | 권한실행금지 | 사용자실행금지)
#define umsebenzisi_fundwayo_kuphela (3ul | 보통기억 | (3ul << 6) | 권한실행금지 | 사용자실행금지)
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
extern int umsebenzisi_i_CV(umsebenzisi_uhlaka *,void *);
extern void 사용자실수보관(void *);
extern int umsebenzisi_faka(uintptr_t okufakwayo_iphoyinti, uintptr_t Isitaki_Indawo_yokugcina, uintptr_t 전달값);
extern void 사용자복귀(void);
extern void 커널중단(const char *) __attribute__((noreturn));
static uint64_t 뿌리주소[512] __attribute__((aligned(4096)));
static uint64_t phakathi[4][512] __attribute__((aligned(4096)));
static uint64_t ikhasi_Uhlu[사용자쪽수] __attribute__((aligned(4096)));
static uint8_t izimvume_Uhlu[사용자쪽수];
static int kuyasebenza, ifayela_Uhlu[16], 리눅스규약;
static unsigned 통신끝점들[24];
extern int32_t 자바전문만들기(int32_t, int32_t, int32_t), 자바전문묶기(int32_t, int32_t, int32_t);
extern int32_t 자바전문넣기(int32_t, int32_t), 자바전문얻기(int32_t), 자바전문보내기(int32_t, int32_t, int32_t, int32_t);
extern int32_t 자바전문받기(int32_t, int32_t), 자바전문접속번호(int32_t), 자바전문주소(int32_t), 자바전문상대(int32_t), 자바전문닫기(int32_t);
extern int32_t 자바흐름만들기(void),자바흐름묶기(int32_t,int32_t,int32_t),자바흐름듣기(int32_t,int32_t),자바흐름연결(int32_t,int32_t,int32_t),자바흐름연결받기(int32_t),자바흐름읽기(int32_t,int32_t),자바흐름쓰기(int32_t,int32_t),자바흐름접속번호(int32_t),자바흐름상대(int32_t),자바흐름닫기(int32_t);
static int 통신끝점닫기(unsigned ifayela_isibambo){return ifayela_isibambo<40?자바전문닫기(ifayela_isibambo):자바흐름닫기(ifayela_isibambo);}
static uint64_t 진동수, 마감시각;
static uintptr_t 동적기억끝;
// ikhenela_inani 셸이 준비한 UTF-8 인수. EL0에는 kopisha_inani 호출만 제공한다.
static unsigned 전달인수개수, 전달인수길이[8];
static unsigned char 전달인수[8][256];
typedef struct {
    int 멈춤상태,ingxoxo_nekhompiyutha,리눅스규약,ifayela_Uhlu[16]; unsigned 통신끝점들[24],인수개수,인수길이[8];
    unsigned char i_agumenti_AMALUNGU_AFANAYO[8][256],izimvume_Uhlu[사용자쪽수];
    uintptr_t 동적기억공간; umsebenzisi_uhlaka 실행틀;
    unsigned char 실수저장상태[528] __attribute__((aligned(16)));
} 저장된작업;
static 저장된작업 저장값[4];
static int umnikazi_into,ingxoxo_nekhompiyutha;
static uint32_t inombolo_yomsebenzisi[4], 사용자시작시각[4], 사용자누적시각[4], 사용자실행시각[4], 다음사용자번호=10;
static unsigned char umsebenzisi_umyalo_igama[4][288];
uint32_t 사용자상태읽기(unsigned okufakwayo_inani, unsigned thola_inkomba) {
    unsigned 자리=thola_inkomba&3;
    int isimo_inani=(kuyasebenza && umnikazi_into==(int)자리) ? 1 : 저장값[자리].멈춤상태 ? 2 : 0;
    if (okufakwayo_inani==0) return isimo_inani;
    if (!isimo_inani) return 0;
    if (okufakwayo_inani==1) return inombolo_yomsebenzisi[자리];
    if (okufakwayo_inani==2) {
        unsigned char *쪽들=isimo_inani==1?izimvume_Uhlu:저장값[자리].izimvume_Uhlu;
        unsigned 쪽수=0; for (unsigned 순번=0; 순번<사용자쪽수; 순번++) if(쪽들[순번]) 쪽수++;
        return 쪽수*4;
    }
    if (okufakwayo_inani==3) return (uint32_t)보드밀리초()-사용자시작시각[자리];
    if (okufakwayo_inani==4) return 사용자누적시각[자리]+(isimo_inani==1?(uint32_t)보드밀리초()-사용자실행시각[자리]:0);
    if (okufakwayo_inani==5) return thola_inkomba/4<sizeof(umsebenzisi_umyalo_igama[0])?umsebenzisi_umyalo_igama[자리][thola_inkomba/4]:0;
    return 0;
}
uintptr_t 보드인수시작(uintptr_t 항목수) {
    if (kuyasebenza || 항목수 > 8) return (uint32_t)-22;
    전달인수개수 = 항목수;
    memset(전달인수길이, 0, sizeof(전달인수길이));
    memset(전달인수, 0, sizeof(전달인수));
    return 0;
}
uintptr_t 보드인수바이트(uintptr_t 색인, uintptr_t 현재위치, uintptr_t ibhayithi_imininingwane) {
    if (kuyasebenza || 색인 >= 전달인수개수 || 현재위치 >= 255 || 현재위치 != 전달인수길이[색인] || !ibhayithi_imininingwane || ibhayithi_imininingwane > 255)
        return (uint32_t)-22;
    전달인수[색인][현재위치] = ibhayithi_imininingwane;
    전달인수길이[색인] = 현재위치 + 1;
    return 0;
}
static void 변환표맞추기(void) {
    __asm__ volatile("dsb sy; tlbi vmalle1; dsb sy; isb" ::: "memory");
}
static uint64_t iwashi_inani(void) { uint64_t 임시값; __asm__ volatile("mrs %0, cntpct_el0" : "=r"(임시값)); return 임시값; }
static void 시간제한멈춤(void) {
    __asm__ volatile("msr cntp_ctl_el0, xzr; isb; dsb sy" ::: "memory");
    umshini_bhalisa(i_IRQ_umsabalalisi + 0x280) = 1u << 30;
    __asm__ volatile("dsb sy" ::: "memory");
}
static void 시간제한시작(void) {
    uint64_t Isikhala = 진동수 * 2, vumela = 1;
    마감시각 = iwashi_inani() + Isikhala;
    __asm__ volatile("msr cntp_tval_el0, %0; msr cntp_ctl_el0, %1; isb" :: "r"(Isikhala), "r"(vumela) : "memory");
}
void 사용자체계준비(void) {
    for (unsigned imininingwane_vimbela = 0; imininingwane_vimbela < 4; imininingwane_vimbela++) {
        뿌리주소[imininingwane_vimbela] = (uintptr_t)phakathi[imininingwane_vimbela] | 3;
        for (unsigned 순번 = 0; 순번 < 512; 순번++) {
            uintptr_t ikheli = ((uintptr_t)imininingwane_vimbela << 30) | ((uintptr_t)순번 << 21);
            phakathi[imininingwane_vimbela][순번] = ikheli | 1 | 접근표시 | 사용자실행금지;
            if (ikheli >= 0xfc000000ul) phakathi[imininingwane_vimbela][순번] |= 권한실행금지; // Device-nGnRnE
            else phakathi[imininingwane_vimbela][순번] |= 보통기억; // Normal, non-cacheable
        }
    }
    for (unsigned 둘째값 = 0; 둘째값 < 사용자쪽수 / 512; 둘째값++)
        phakathi[0][(사용자바탕 >> 21) + 둘째값] = (uintptr_t)(ikhasi_Uhlu + 둘째값 * 512) | 3;
    for (unsigned 순번 = 0; 순번 < 사용자쪽수; 순번++) ikhasi_Uhlu[순번] = (사용자바탕 + 순번 * ubungako_bekhasi) | ikhenela_ikhasi;
    uint64_t inkumbulo_isibaluli_bhalisa = 0x4400, ikheli_Ukuhumusha_isilawuli = 32 | (3ul << 12) | (1ul << 23), 체계제어저장값;
    __asm__ volatile("dsb sy; msr mair_el1, %0; msr tcr_el1, %1; msr ttbr0_el1, %2; msr ttbr1_el1, xzr; isb"
        :: "r"(inkumbulo_isibaluli_bhalisa), "r"(ikheli_Ukuhumusha_isilawuli), "r"((uintptr_t)뿌리주소) : "memory");
    변환표맞추기();
    __asm__ volatile("mrs %0, sctlr_el1" : "=r"(체계제어저장값));
    체계제어저장값 = (체계제어저장값 & ~((1ul << 2) | (1ul << 12))) | 1;
    __asm__ volatile("msr sctlr_el1, %0; isb" :: "r"(체계제어저장값) : "memory");
    uint64_t 실수저장상태 = 3ul << 20;
    __asm__ volatile("msr cpacr_el1, %0; isb" :: "r"(실수저장상태) : "memory");
    __asm__ volatile("mrs %0, cntfrq_el0" : "=r"(진동수));
    시간제한멈춤();
    // Pi4 GIC-400, non-secure physical timer PPI 30. IRQ는 EL0 okufakwayo_iphoyinti_inani 때만 vumela_inani.
    umshini_bhalisa(i_IRQ_umsabalalisi) = 0;
    umshini_bhalisa(i_IRQ_umsabalalisi + 0x180) = 0xffffffff;
    umshini_bhalisa(i_IRQ_umsabalalisi + 0x80) = 0xffffffff;
    umshini_bhalisa(i_IRQ_umsabalalisi + 0x280) = 1u << 30;
    umshini_bhalisa(i_IRQ_umsabalalisi + 0x41c) = 0x80808080;
    umshini_bhalisa(i_IRQ_umsabalalisi + 0x100) = 1u << 30;
    umshini_bhalisa(i_IRQ_i_CPU_ukusebenzisana + 4) = 0xff;
    umshini_bhalisa(i_IRQ_i_CPU_ukusebenzisana + 8) = 0;
    // Security 확장이 없는 GICv2는 Secure 뷰로 보인다. Group1 enable과
    // AckCtl을 함께 설정해야 IRQ 30을 IAR에서 정상 확인할 수 있다.
    int ukuphepha = (umshini_bhalisa(i_IRQ_umsabalalisi + 4) & (1u << 10)) != 0;
    umshini_bhalisa(i_IRQ_umsabalalisi) = ukuphepha ? 1 : 3;
    umshini_bhalisa(i_IRQ_i_CPU_ukusebenzisana) = ukuphepha ? 1 : 7;
    __asm__ volatile("dsb sy; isb" ::: "memory");
}

typedef struct {
    unsigned char 형식식별[16]; uint16_t thayipha_umunxa, umshini_thayipha; uint32_t Inguqulo;
    uint64_t okufakwayo_iphoyinti, i_app_Unhlokweni_I_ofisethi, isigaba_Unhlokweni_I_ofisethi; uint32_t 설정비트;
    uint16_t 실행머리크기, i_app_Unhlokweni_okufakwayo_linganisa, 프로그램머리개수, isigaba_Unhlokweni_okufakwayo_linganisa, 구역머리개수, isigaba_igama_ithebula_thola_inkomba;
} 실행파일머리;
typedef struct { uint32_t thayipha_umunxa, 설정비트; uint64_t I_ofisethi_inani, ikheli, 물리주소, 파일영역크기, 기억영역크기, 맞춤; } 실행파일구획;
_Static_assert(sizeof(실행파일머리) == 64 && sizeof(실행파일구획) == 56, "ELF layout");
_Static_assert(sizeof(umsebenzisi_uhlaka) == 272, "exception assembly layout");
static int 포함된범위(uint64_t I_ofisethi_inani, uint64_t Ubungako, uint64_t yekisa_I_ofisethi) {
    return I_ofisethi_inani <= yekisa_I_ofisethi && Ubungako <= yekisa_I_ofisethi - I_ofisethi_inani;
}
static int 부가정보검사(const unsigned char *자료위치, size_t Ubungako) {
    size_t 현재위치 = 0;
    while (포함된범위(현재위치, 12, Ubungako)) {
        uint32_t 낱말들[3]; memcpy(낱말들, 자료위치 + 현재위치, 12); 현재위치 += 12;
        uint64_t 이름영역크기 = ((uint64_t)낱말들[0] + 3) & ~3ul;
        uint64_t 설명크기 = ((uint64_t)낱말들[1] + 3) & ~3ul;
        if (!포함된범위(현재위치, 이름영역크기, Ubungako) || !포함된범위(현재위치 + 이름영역크기, 설명크기, Ubungako)) return 0;
        const unsigned char Igama[] = {'J','K','O','R','O','S',0};
        int 일치 = 낱말들[0] == sizeof(Igama) && 낱말들[1] == 4 && 낱말들[2] == 1;
        if (일치) for (unsigned 순번 = 0; 순번 < sizeof(Igama); 순번++) if (자료위치[현재위치 + 순번] != Igama[순번]) 일치 = 0;
        uint32_t Inguqulo = 0;
        if (일치) memcpy(&Inguqulo, 자료위치 + 현재위치 + 이름영역크기, 4);
        if (일치 && Inguqulo == 1) return 1;
        현재위치 += 이름영역크기 + 설명크기;
    }
    return 0;
}
static int 실행파일검사(const unsigned char *imininingwane, size_t Ubungako, int 리눅스방식) {
    if (Ubungako < sizeof(실행파일머리)) return 사용자실행파일오류;
    실행파일머리 실행머리; memcpy(&실행머리, imininingwane, sizeof(실행머리));
    if (실행머리.형식식별[0] != 127 || 실행머리.형식식별[1] != 'E' || 실행머리.형식식별[2] != 'L' || 실행머리.형식식별[3] != 'F' ||
        실행머리.형식식별[4] != 2 || 실행머리.형식식별[5] != 1 || 실행머리.형식식별[6] != 1 || (실행머리.형식식별[7] != 0 && (!리눅스방식 || 실행머리.형식식별[7] != 3)) ||
        실행머리.thayipha_umunxa != 2 || 실행머리.umshini_thayipha != 183 || 실행머리.Inguqulo != 1 || 실행머리.설정비트 || 실행머리.실행머리크기 != sizeof(실행머리) ||
        실행머리.i_app_Unhlokweni_okufakwayo_linganisa != sizeof(실행파일구획) || !실행머리.프로그램머리개수 || 실행머리.프로그램머리개수 > 16 ||
        실행머리.i_app_Unhlokweni_I_ofisethi < sizeof(실행머리) || !포함된범위(실행머리.i_app_Unhlokweni_I_ofisethi, (uint64_t)실행머리.프로그램머리개수 * sizeof(실행파일구획), Ubungako)) return 사용자실행파일오류;
    uint8_t 사용량[(umsebenzisi_isithombe_yekisa - 사용자바탕) / ubungako_bekhasi] = {0};
    int 진입점정상 = 0, 호출규약정상 = 0, 적재구획 = 0;
    for (unsigned 순번 = 0; 순번 < 실행머리.프로그램머리개수; 순번++) {
        실행파일구획 자료위치; memcpy(&자료위치, imininingwane + 실행머리.i_app_Unhlokweni_I_ofisethi + 순번 * sizeof(자료위치), sizeof(자료위치));
        if (자료위치.thayipha_umunxa == 4) {
            if (!포함된범위(자료위치.I_ofisethi_inani, 자료위치.파일영역크기, Ubungako)) return 사용자실행파일오류;
            if (부가정보검사(imininingwane + 자료위치.I_ofisethi_inani, 자료위치.파일영역크기)) 호출규약정상 = 1;
            continue;
        }
        if (자료위치.thayipha_umunxa == 0 || 자료위치.thayipha_umunxa == 6 || (자료위치.thayipha_umunxa == 0x6474e551 && !(자료위치.설정비트 & 1))) continue;
        if (자료위치.thayipha_umunxa != 1) return 사용자실행파일오류; // PT_INTERP, DYNAMIC, TLS 미지원
        if (!자료위치.기억영역크기) continue;
        if (자료위치.설정비트 & ~7u || !(자료위치.설정비트 & 4) || (자료위치.설정비트 & 3) == 3 || 자료위치.파일영역크기 > 자료위치.기억영역크기 ||
            (자료위치.파일영역크기 && !포함된범위(자료위치.I_ofisethi_inani, 자료위치.파일영역크기, Ubungako)) || 자료위치.ikheli < 사용자바탕 ||
            !포함된범위(자료위치.ikheli, 자료위치.기억영역크기, umsebenzisi_isithombe_yekisa) ||
            (!리눅스방식 && ((자료위치.ikheli & (ubungako_bekhasi - 1)) || (자료위치.I_ofisethi_inani & (ubungako_bekhasi - 1)) || 자료위치.맞춤 != ubungako_bekhasi)) ||
            (리눅스방식 && (((자료위치.ikheli ^ 자료위치.I_ofisethi_inani) & (ubungako_bekhasi - 1)) || !자료위치.맞춤 ||
                (자료위치.맞춤 & (자료위치.맞춤 - 1)) || 자료위치.맞춤 > 0x200000 || ((자료위치.ikheli ^ 자료위치.I_ofisethi_inani) & (자료위치.맞춤 - 1))))) return 사용자실행파일오류;
        unsigned 첫항목 = (자료위치.ikheli - 사용자바탕) / ubungako_bekhasi;
        unsigned 항목수 = ((자료위치.ikheli & (ubungako_bekhasi - 1)) + 자료위치.기억영역크기 + ubungako_bekhasi - 1) / ubungako_bekhasi;
        for (unsigned ikhasi_inani = 첫항목; ikhasi_inani < 첫항목 + 항목수; ikhasi_inani++) {
            if (사용량[ikhasi_inani]) return 사용자실행파일오류;
            사용량[ikhasi_inani] = 1;
        }
        if ((자료위치.설정비트 & 1) && 실행머리.okufakwayo_iphoyinti >= 자료위치.ikheli && 실행머리.okufakwayo_iphoyinti < 자료위치.ikheli + 자료위치.파일영역크기 && !(실행머리.okufakwayo_iphoyinti & 3)) 진입점정상 = 1;
        적재구획++;
    }
    return 진입점정상 && (리눅스방식 ? !호출규약정상 : 호출규약정상) && 적재구획 ? 0 : 사용자실행파일오류;
}
int 사용자실행파일검사(const unsigned char *imininingwane, size_t Ubungako) { return 실행파일검사(imininingwane, Ubungako, 0); }
static void ukuma_kwekhasi(uintptr_t ikheli, uint64_t 설정비트, unsigned izimvume) {
    unsigned 색인 = (ikheli - 사용자바탕) / ubungako_bekhasi;
    ikhasi_Uhlu[색인] = ikheli | 설정비트;
    izimvume_Uhlu[색인] = izimvume;
}
static int 사용자범위(uintptr_t ikheli, size_t 항목수, int 쓰는중) {
    if (ikheli < 사용자바탕 || !포함된범위(ikheli, 항목수, umsebenzisi_yekisa)) return 0;
    if (!항목수) return 1;
    unsigned 첫항목 = (ikheli - 사용자바탕) / ubungako_bekhasi, 마지막 = (ikheli + 항목수 - 1 - 사용자바탕) / ubungako_bekhasi;
    for (unsigned 순번 = 첫항목; 순번 <= 마지막; 순번++) if (!(izimvume_Uhlu[순번] & (쓰는중 ? 2 : 1))) return 0;
    return 1;
}
static int kopisha_umzila(uintptr_t ikheli, char *Indlela_2) {
    for (unsigned 순번 = 0; 순번 < 65; 순번++) {
        if (!사용자범위(ikheli, 1, 0)) return -14;
        Indlela_2[순번] = *(const char *)ikheli++;
        if (!Indlela_2[순번]) return 0;
    }
    return -36;
}
static intptr_t 커널결과(intptr_t 결과) { return 결과 < 0 ? -오류번호 : 결과; }
static int 대응파일기술자(uint64_t ifayela_isibambo) { return ifayela_isibambo >= 3 && ifayela_isibambo < 19 ? ifayela_Uhlu[ifayela_isibambo - 3] : -1; }
static int 통신끝점소유(uint64_t ifayela_isibambo) { return ifayela_isibambo >= 32 && ifayela_isibambo < 56 && 통신끝점들[ifayela_isibambo - 32]; }
static int 주소입력(uintptr_t 가리킴값, size_t ubude_inani, struct pk_sockaddr_in *ikheli) {
    if (ubude_inani != sizeof(*ikheli)) return -22;
    if (!사용자범위(가리킴값, ubude_inani, 0)) return -14;
    memcpy(ikheli, (const void *)가리킴값, sizeof(*ikheli));
    return ikheli->sin_family == AF_INET ? 0 : -97;
}
static int 주소출력검사(uintptr_t 가리킴값, uintptr_t ubude_isikhombi, pk_socklen_t *수용량) {
    if (!사용자범위(ubude_isikhombi, sizeof(*수용량), 1)) return -14;
    memcpy(수용량, (const void *)ubude_isikhombi, sizeof(*수용량));
    if (*수용량 > sizeof(struct pk_sockaddr_in)) *수용량 = sizeof(struct pk_sockaddr_in);
    if (*수용량 && !사용자범위(가리킴값, *수용량, 1)) return -14;
    return 0;
}
static void 주소출력(uintptr_t 가리킴값, uintptr_t ubude_isikhombi, pk_socklen_t 수용량, int ikheli, int 접속번호) {
    struct pk_sockaddr_in inani; memset(&inani, 0, sizeof(inani));
    inani.sin_family = AF_INET; inani.sin_port = pk_htons(접속번호); inani.sin_addr.s_addr = pk_htonl(ikheli);
    if (수용량) memcpy((void *)가리킴값, &inani, 수용량);
    pk_socklen_t ubude_inani = sizeof(inani); memcpy((void *)ubude_isikhombi, &ubude_inani, sizeof(ubude_inani));
}
extern uintptr_t 보드통로(uintptr_t, uintptr_t);
static intptr_t 자체체계호출(umsebenzisi_uhlaka *ifayela_okufakwayo) {
    uintptr_t 첫째값 = ifayela_okufakwayo->bhalisa_imininingwane[0], 둘째값 = ifayela_okufakwayo->bhalisa_imininingwane[1], ikhodi_yohlamvu = ifayela_okufakwayo->bhalisa_imininingwane[2];
    char Indlela_2[65];
    int ifayela_isibambo, 결과;
    switch (ifayela_okufakwayo->bhalisa_imininingwane[8]) {
    case 0: return 1; // 자체 ABI 버전
    case 1: // write: isikhombi 전체를 검사한 Impindamuva_inani 출력/Ihele guqula_inani
        if (ikhodi_yohlamvu > 65536) return -22;
        if (!사용자범위(둘째값, ikhodi_yohlamvu, 0)) return -14;
        if (첫째값 == 1 || 첫째값 == 2) {
            uint64_t 출력시작=iwashi_inani();
            for (size_t 순번 = 0; 순번 < ikhodi_yohlamvu; 순번++) 보드통로(첫째값, ((const unsigned char *)둘째값)[순번]);
            /* 큰 tty를 그린 ikhenela_inani 시간만 돌려준다. EL0 계산 기한은 늘리지 않는다. */
            if(ingxoxo_nekhompiyutha){
                마감시각+=iwashi_inani()-출력시작;
                __asm__ volatile("msr cntp_cval_el0, %0; isb" :: "r"(마감시각) : "memory");
            }
            return ikhodi_yohlamvu;
        }
        if(첫째값>=40&&통신끝점소유(첫째값)){
            size_t 개수=ikhodi_yohlamvu>512?512:ikhodi_yohlamvu;for(size_t 순번=0;순번<개수;순번++)자바전문넣기(순번,((const unsigned char *)둘째값)[순번]);return 자바흐름쓰기(첫째값,개수);
        }
        ifayela_isibambo = 대응파일기술자(첫째값); if (ifayela_isibambo < 0) return -9;
        return 커널결과(pk_write(ifayela_isibambo, (const void *)둘째값, ikhodi_yohlamvu));
    case 2:
        if (ikhodi_yohlamvu > 65536) return -22;
        if (!사용자범위(둘째값, ikhodi_yohlamvu, 1)) return -14;
        if (첫째값 == 0) {
            size_t 개수 = 0;
            while (개수 < ikhodi_yohlamvu) {
                int uhlamvusimo_inani = (int32_t)보드글자읽기(); if (uhlamvusimo_inani == -2) return 개수; if (uhlamvusimo_inani < 0) break;
                ((unsigned char *)둘째값)[개수++] = uhlamvusimo_inani;
            }
            return 개수 ? (intptr_t)개수 : (ikhodi_yohlamvu ? -11 : 0);
        }
        if(첫째값>=40&&통신끝점소유(첫째값)){
            결과=자바흐름읽기(첫째값,ikhodi_yohlamvu>512?512:ikhodi_yohlamvu);if(결과>0)for(int 순번=0;순번<결과;순번++)((unsigned char *)둘째값)[순번]=자바전문얻기(순번);return 결과;
        }
        ifayela_isibambo = 대응파일기술자(첫째값); if (ifayela_isibambo < 0) return -9;
        return 커널결과(pk_read(ifayela_isibambo, (void *)둘째값, ikhodi_yohlamvu));
    case 3:
        결과 = kopisha_umzila(첫째값, Indlela_2); if (결과) return 결과;
        if (둘째값 > 0x7ff) return -22;
        for (unsigned 순번 = 0; 순번 < 16; 순번++) if (ifayela_Uhlu[순번] < 0) {
            ifayela_isibambo = pk_open(Indlela_2, (int)둘째값, 0600);
            if (ifayela_isibambo < 0) return -오류번호;
            ifayela_Uhlu[순번] = ifayela_isibambo; return 순번 + 3;
        }
        return -24;
    case 4:
        if (통신끝점소유(첫째값)) { 결과 = 통신끝점닫기(첫째값); if (!결과) 통신끝점들[첫째값 - 32] = 0; return 결과; }
        ifayela_isibambo = 대응파일기술자(첫째값); if (ifayela_isibambo < 0) return -9;
        결과 = pk_close(ifayela_isibambo); if (!결과) ifayela_Uhlu[첫째값 - 3] = -1;
        return 커널결과(결과);
    case 5:
        ifayela_isibambo = 대응파일기술자(첫째값); if (ifayela_isibambo < 0) return -9;
        if (ikhodi_yohlamvu > 2) return -22;
        return 커널결과(pk_lseek(ifayela_isibambo, (int64_t)둘째값, ikhodi_yohlamvu));
    case 7: return 보드밀리초();
    case 8: { // brk: 별도 umsebenzisi RW/NX 힙, 새로 노출되는 페이지는 0으로 qalisa
        if (!첫째값) return 동적기억끝;
        if (첫째값 < umsebenzisi_isithombe_yekisa || 첫째값 > 사용자동적기억끝) return -12;
        uintptr_t 이전쪽들 = (동적기억끝 + ubungako_bekhasi - 1) & ~(ubungako_bekhasi - 1);
        uintptr_t 새쪽들 = (첫째값 + ubungako_bekhasi - 1) & ~(ubungako_bekhasi - 1);
        if (새쪽들 > 이전쪽들) {
            for (uintptr_t 자료위치 = 이전쪽들; 자료위치 < 새쪽들; 자료위치 += ubungako_bekhasi) ukuma_kwekhasi(자료위치, ikhenela_ikhasi, 0);
            변환표맞추기();
            memset((void *)이전쪽들, 0, 새쪽들 - 이전쪽들);
            for (uintptr_t 자료위치 = 이전쪽들; 자료위치 < 새쪽들; 자료위치 += ubungako_bekhasi) ukuma_kwekhasi(자료위치, umsebenzisi_fundeka_bhaleka, 3);
        } else {
            for (uintptr_t 자료위치 = 새쪽들; 자료위치 < 이전쪽들; 자료위치 += ubungako_bekhasi) {
                ikhasi_Uhlu[(자료위치 - 사용자바탕) / ubungako_bekhasi] = 0; izimvume_Uhlu[(자료위치 - 사용자바탕) / ubungako_bekhasi] = 0;
            }
        }
        동적기억끝 = 첫째값; 변환표맞추기(); return 첫째값;
    }
    case 9:
        ifayela_isibambo = 대응파일기술자(첫째값); return ifayela_isibambo < 0 ? -9 : 커널결과(pk_size(ifayela_isibambo));
    case 10:
        ifayela_isibambo = 대응파일기술자(첫째값); return ifayela_isibambo < 0 ? -9 : 커널결과(pk_ftruncate(ifayela_isibambo, (int64_t)둘째값));
    case 11:
        결과 = kopisha_umzila(첫째값, Indlela_2); return 결과 ? 결과 : 커널결과(pk_unlink(Indlela_2));
    case 12:
        ifayela_isibambo = 대응파일기술자(첫째값); return ifayela_isibambo < 0 ? -9 : 커널결과(pk_fsync(ifayela_isibambo));
    case 13: { // 그래픽 기초 API: umsebenzisi 포인터로 MMIO/framebuffer를 직접 노출하지 않음
        uintptr_t 너비값 = ifayela_okufakwayo->bhalisa_imininingwane[3], 높이값 = ifayela_okufakwayo->bhalisa_imininingwane[4];
        if (!보드화면기억공간()) return -19;
        uintptr_t 화면폭 = 보드화면너비(), 화면길이 = 보드화면높이();
        if (첫째값 > 화면폭 || 둘째값 > 화면길이 || 너비값 > 화면폭 - 첫째값 || 높이값 > 화면길이 - 둘째값) return -22;
        for (uintptr_t 세로좌표 = 둘째값; 세로좌표 < 둘째값 + 높이값; 세로좌표++) for (uintptr_t okuxhumanisa_u_x = 첫째값; okuxhumanisa_u_x < 첫째값 + 너비값; okuxhumanisa_u_x++) 보드화소(okuxhumanisa_u_x, 세로좌표, ikhodi_yohlamvu);
        return 0;
    }
    case 14: return (int32_t)보드글자읽기();
    case 15: // args(-1,0,0)=개수; args(index,buffer,capacity)=UTF-8 ubude_inani
        if (첫째값 == UINTPTR_MAX) return 전달인수개수;
        if (첫째값 >= 전달인수개수) return -22;
        if (ikhodi_yohlamvu <= 전달인수길이[첫째값]) return -36;
        if (!사용자범위(둘째값, 전달인수길이[첫째값] + 1, 1)) return -14;
        memcpy((void *)둘째값, 전달인수[첫째값], 전달인수길이[첫째값] + 1);
        return 전달인수길이[첫째값];
    case 16: // Interactive tty: cooperative wait renews the 2-second CPU deadline.
        if(첫째값==0){if(!자바셸대화형())return -95;ingxoxo_nekhompiyutha=1;return 보드터미널(13);}
        if(첫째값==2){ingxoxo_nekhompiyutha=0;return 0;}
        if(첫째값==3)return 보드터미널(13);
        if(첫째값!=1||!ingxoxo_nekhompiyutha)return -22;
        결과=(int32_t)보드글자읽기();
        if(결과==-4096)return 결과;
        시간제한시작();return 결과<0?-11:결과;
    case 17: { // 유한한 협력 대기: Ukuxoxisana 처리를 계속하며 CPU 독점 제한을 새로 시작한다.
        if (첫째값 > 100) return -22;
        uint64_t 끝시각 = iwashi_inani() + 진동수 * 첫째값 / 1000;
        do { 통신망살피기(); 파일전송살피기(); __asm__ volatile("yield"); } while (iwashi_inani() < 끝시각);
        시간제한시작(); return 0;
    }
    case 18: { // kind(0), mkdir(1), rmdir(2); VFS가 경로와 부모·빈 폴더를 검사한다.
        if (둘째값 > 2) return -22;
        결과 = kopisha_umzila(첫째값, Indlela_2); if (결과) return 결과;
        unsigned ubude_inani = 0; while (Indlela_2[ubude_inani]) ubude_inani++;
        결과 = 자바경로시작(ubude_inani); if (결과 < 0) return 결과;
        for (unsigned 순번 = 0; 순번 < ubude_inani; 순번++) 자바경로바이트(순번, (unsigned char)Indlela_2[순번]);
        return 둘째값 == 0 ? 자바항목종류() : 둘째값 == 1 ? 자바폴더만들기() : 자바폴더지우기();
    }
    case 20:
        if(첫째값==5){int uhlamvusimo_inani=(int32_t)보드글자읽기();if(uhlamvusimo_inani==-4096)return uhlamvusimo_inani;if(uhlamvusimo_inani>=0)화면누름(umnikazi_into,uhlamvusimo_inani);시간제한시작();}
        if(첫째값==3&&ikhodi_yohlamvu){if(!자바셸대화형())return -95;ingxoxo_nekhompiyutha=1;보드터미널(300);}
        return 화면호출(umnikazi_into,첫째값,둘째값,ikhodi_yohlamvu,ifayela_okufakwayo->bhalisa_imininingwane[3],ifayela_okufakwayo->bhalisa_imininingwane[4],ifayela_okufakwayo->bhalisa_imininingwane[5]);
    case 21:
        if(ikhodi_yohlamvu>127)return -22;if(!사용자범위(둘째값,ikhodi_yohlamvu*sizeof(uint32_t),0))return -14;
        return 화면글(umnikazi_into,첫째값,(const uint32_t *)둘째값,ikhodi_yohlamvu);
    case 22: // 화면 Ubungako umbuzo_inani: 0=Ububanzi, 1=ukuphakama. 사용자에게 주소를 노출하지 않는다.
        if (첫째값 > 1) return -22;
        if (!보드화면기억공간()) return -19;
        return 첫째값 == 0 ? 보드화면너비() : 보드화면높이();
    case 32:
        if (첫째값 != AF_INET) return -97;
        if(둘째값==SOCK_STREAM&&(ikhodi_yohlamvu==0||ikhodi_yohlamvu==6))결과=자바흐름만들기();
        else if(둘째값==SOCK_DGRAM&&(ikhodi_yohlamvu==0||ikhodi_yohlamvu==IPPROTO_UDP))결과=자바전문만들기(첫째값,둘째값,ikhodi_yohlamvu);
        else return -93;
        if (결과 >= 32 && 결과 < 56) 통신끝점들[결과 - 32] = 1;
        return 결과;
    case 33: {
        if (!통신끝점소유(첫째값)) return -9;
        struct pk_sockaddr_in ikheli;
        결과 = 주소입력(둘째값, ikhodi_yohlamvu, &ikheli); if (결과) return 결과;
        return 첫째값>=40?자바흐름묶기(첫째값,pk_htonl(ikheli.sin_addr.s_addr),pk_htons(ikheli.sin_port)):자바전문묶기(첫째값, pk_htonl(ikheli.sin_addr.s_addr), pk_htons(ikheli.sin_port));
    }
    case 34: {
        if (!통신끝점소유(첫째값)) return -9;
        if(첫째값>=40)return -95;
        if (ifayela_okufakwayo->bhalisa_imininingwane[3]) return -95;
        if (ikhodi_yohlamvu > 512) return -90;
        if (ikhodi_yohlamvu && !사용자범위(둘째값, ikhodi_yohlamvu, 0)) return -14;
        struct pk_sockaddr_in ikheli;
        결과 = 주소입력(ifayela_okufakwayo->bhalisa_imininingwane[4], ifayela_okufakwayo->bhalisa_imininingwane[5], &ikheli); if (결과) return 결과;
        for (unsigned 순번 = 0; 순번 < ikhodi_yohlamvu; 순번++) 자바전문넣기(순번, ((const unsigned char *)둘째값)[순번]);
        return 자바전문보내기(첫째값, pk_htonl(ikheli.sin_addr.s_addr), pk_htons(ikheli.sin_port), ikhodi_yohlamvu);
    }
    case 35: {
        if (!통신끝점소유(첫째값)) return -9;
        if(첫째값>=40)return -95;
        if (ifayela_okufakwayo->bhalisa_imininingwane[3]) return -95;
        if (ikhodi_yohlamvu > 512) return -90;
        if (ikhodi_yohlamvu && !사용자범위(둘째값, ikhodi_yohlamvu, 1)) return -14;
        pk_socklen_t 수용량 = 0;
        if (ifayela_okufakwayo->bhalisa_imininingwane[4]) { 결과 = 주소출력검사(ifayela_okufakwayo->bhalisa_imininingwane[4], ifayela_okufakwayo->bhalisa_imininingwane[5], &수용량); if (결과) return 결과; }
        결과 = 자바전문받기(첫째값, ikhodi_yohlamvu); if (결과 < 0) return 결과;
        for (int 순번 = 0; 순번 < 결과; 순번++) ((unsigned char *)둘째값)[순번] = 자바전문얻기(순번);
        if (ifayela_okufakwayo->bhalisa_imininingwane[4]) 주소출력(ifayela_okufakwayo->bhalisa_imininingwane[4], ifayela_okufakwayo->bhalisa_imininingwane[5], 수용량, 자바전문원격주소(첫째값), 자바전문상대(첫째값));
        return 결과;
    }
    case 36: {
        if (!통신끝점소유(첫째값)) return -9;
        pk_socklen_t 수용량;
        결과 = 주소출력검사(둘째값, ikhodi_yohlamvu, &수용량); if (결과) return 결과;
        주소출력(둘째값,ikhodi_yohlamvu,수용량,첫째값>=40?자바흐름주소(첫째값):자바전문주소(첫째값),첫째값>=40?자바흐름접속번호(첫째값):자바전문접속번호(첫째값)); return 0;
    }
    case 37: {
        if(첫째값<40||!통신끝점소유(첫째값))return -9;struct pk_sockaddr_in ikheli;
        결과=주소입력(둘째값,ikhodi_yohlamvu,&ikheli);if(결과)return 결과;
        return 자바흐름연결(첫째값,pk_htonl(ikheli.sin_addr.s_addr),pk_htons(ikheli.sin_port));
    }
    case 38: return 첫째값>=40&&통신끝점소유(첫째값)?자바흐름듣기(첫째값,둘째값):-9;
    case 39:
        if(첫째값<40||!통신끝점소유(첫째값))return -9;
        if(둘째값||ikhodi_yohlamvu)return -95;결과=자바흐름연결받기(첫째값);if(결과>=40&&결과<56)통신끝점들[결과-32]=1;return 결과;
    case 40: return 첫째값>=40&&통신끝점소유(첫째값)?자바흐름상대(첫째값):-9;
    default: return -38; // 미지원 기능을 성공으로 가장하지 않음
    }
}
#include "리눅스호환.inc"
static intptr_t 체계호출(umsebenzisi_uhlaka *ifayela_okufakwayo) {
    통신망살피기();
    return 리눅스규약 ? 리눅스체계호출(ifayela_okufakwayo) : 자체체계호출(ifayela_okufakwayo);
}
static void 커널돌아가기(umsebenzisi_uhlaka *ifayela_okufakwayo, int 결과) {
    시간제한멈춤();
    ifayela_okufakwayo->bhalisa_imininingwane[0] = (uint64_t)(int64_t)결과;
    ifayela_okufakwayo->명령위치 = (uintptr_t)사용자복귀;
    ifayela_okufakwayo->상태값 = 0x3c5; // EL1h, DAIF masked
}
int 사용자예외(umsebenzisi_uhlaka *ifayela_okufakwayo, unsigned 가로채기) {
    if (!kuyasebenza || (ifayela_okufakwayo->상태값 & 15) != 0) return 0;
    if (가로채기) {
        uint32_t 승인값 = umshini_bhalisa(i_IRQ_i_CPU_ukusebenzisana + 0xc), isivezi_inani = 승인값 & 1023;
        if (isivezi_inani == 30) { 커널돌아가기(ifayela_okufakwayo, 사용자시간초과); umshini_bhalisa(i_IRQ_i_CPU_ukusebenzisana + 0x10) = 승인값; return 1; }
        if (isivezi_inani < 1020) umshini_bhalisa(i_IRQ_i_CPU_ukusebenzisana + 0x10) = 승인값;
        return 1;
    }
    uint64_t 예외상태; __asm__ volatile("mrs %0, esr_el1" : "=r"(예외상태));
    if (iwashi_inani() >= 마감시각) { 커널돌아가기(ifayela_okufakwayo, 사용자시간초과); return 1; }
    unsigned 예외분류 = 예외상태 >> 26;
    if (예외분류 == 0x15 && (예외상태 & 0xffff) == 0) {
        if (리눅스규약 ? ifayela_okufakwayo->bhalisa_imininingwane[8] == 93 || ifayela_okufakwayo->bhalisa_imininingwane[8] == 94 : ifayela_okufakwayo->bhalisa_imininingwane[8] == 6) 커널돌아가기(ifayela_okufakwayo, (int)(ifayela_okufakwayo->bhalisa_imininingwane[0] & 255));
        else {
            intptr_t 결과=체계호출(ifayela_okufakwayo);
            if(결과==-4096&&ingxoxo_nekhompiyutha){
                저장값[umnikazi_into].실행틀=*ifayela_okufakwayo;저장값[umnikazi_into].실행틀.명령위치-=4;
                사용자실수보관(저장값[umnikazi_into].실수저장상태);커널돌아가기(ifayela_okufakwayo,사용자중단됨);
            }else ifayela_okufakwayo->bhalisa_imininingwane[0]=(uint64_t)결과;
        }
    } else 커널돌아가기(ifayela_okufakwayo, 예외분류 == 0x24 ? umsebenzisi_imininingwane_iphutha : 예외분류 == 0x20 ? 사용자실행오류 : umsebenzisi_akusikho_umyalelo);
    return 1;
}

// 생성된 const ELF iqoqo_inani: 실행은 반드시 i_app_f5044b9b 헤더 검증을 통과해야 한다.
typedef struct { const unsigned char *imininingwane; size_t Ubungako; unsigned 전달값; } i_app;
#include "programs.h"
static void *isithombe_esimile(unsigned 자리){return (void *)(0x04000000ul+자리*(umsebenzisi_yekisa-사용자바탕));}
static int Qeda_i_app(int 결과){
    사용자누적시각[umnikazi_into]+=(uint32_t)보드밀리초()-사용자실행시각[umnikazi_into];
    시간제한멈춤();kuyasebenza=0;
    if(결과==사용자중단됨){
        저장된작업 *uchunge_imininingwane=&저장값[umnikazi_into];uchunge_imininingwane->멈춤상태=1;uchunge_imininingwane->ingxoxo_nekhompiyutha=ingxoxo_nekhompiyutha;uchunge_imininingwane->리눅스규약=리눅스규약;uchunge_imininingwane->동적기억공간=동적기억끝;uchunge_imininingwane->인수개수=전달인수개수;
        memcpy(uchunge_imininingwane->izimvume_Uhlu,izimvume_Uhlu,sizeof(izimvume_Uhlu));memcpy(uchunge_imininingwane->ifayela_Uhlu,ifayela_Uhlu,sizeof(ifayela_Uhlu));memcpy(uchunge_imininingwane->통신끝점들,통신끝점들,sizeof(통신끝점들));
        memcpy(uchunge_imininingwane->i_agumenti_AMALUNGU_AFANAYO,전달인수,sizeof(전달인수));memcpy(uchunge_imininingwane->인수길이,전달인수길이,sizeof(전달인수길이));
        for(unsigned 순번=0;순번<사용자쪽수;순번++)if(izimvume_Uhlu[순번])memcpy((unsigned char *)isithombe_esimile(umnikazi_into)+순번*ubungako_bekhasi,(void *)(사용자바탕+순번*ubungako_bekhasi),ubungako_bekhasi);
    }else{
        저장값[umnikazi_into].멈춤상태=0;화면초기화(umnikazi_into);
        for(unsigned 순번=0;순번<16;순번++)if(ifayela_Uhlu[순번]>=0)pk_close(ifayela_Uhlu[순번]);
        for(unsigned 순번=0;순번<24;순번++)if(통신끝점들[순번])통신끝점닫기(순번+32);
    }
    for(unsigned 순번=0;순번<사용자쪽수;순번++){ikhasi_Uhlu[순번]=0;izimvume_Uhlu[순번]=0;}변환표맞추기();return 결과;
}
uintptr_t 보드사용자제어(uintptr_t Isenzo){
    unsigned 자리=Isenzo&15;if(자리>=4||kuyasebenza)return (uint32_t)-22;
    저장된작업 *uchunge_imininingwane=&저장값[자리];
    if(Isenzo>=32){if(uchunge_imininingwane->멈춤상태){for(unsigned 순번=0;순번<16;순번++)if(uchunge_imininingwane->ifayela_Uhlu[순번]>=0)pk_close(uchunge_imininingwane->ifayela_Uhlu[순번]);for(unsigned 순번=0;순번<24;순번++)if(uchunge_imininingwane->통신끝점들[순번])통신끝점닫기(순번+32);}uchunge_imininingwane->멈춤상태=0;화면초기화(자리);return 0;}
    if(Isenzo>=16)return uchunge_imininingwane->멈춤상태;
    if(!uchunge_imininingwane->멈춤상태)return (uint32_t)-22;
    umnikazi_into=자리;ingxoxo_nekhompiyutha=uchunge_imininingwane->ingxoxo_nekhompiyutha;리눅스규약=uchunge_imininingwane->리눅스규약;동적기억끝=uchunge_imininingwane->동적기억공간;전달인수개수=uchunge_imininingwane->인수개수;
    memcpy(ifayela_Uhlu,uchunge_imininingwane->ifayela_Uhlu,sizeof(ifayela_Uhlu));memcpy(통신끝점들,uchunge_imininingwane->통신끝점들,sizeof(통신끝점들));memcpy(전달인수,uchunge_imininingwane->i_agumenti_AMALUNGU_AFANAYO,sizeof(전달인수));memcpy(전달인수길이,uchunge_imininingwane->인수길이,sizeof(전달인수길이));
    for(unsigned 순번=0;순번<사용자쪽수;순번++)ikhasi_Uhlu[순번]=(사용자바탕+순번*ubungako_bekhasi)|ikhenela_ikhasi;변환표맞추기();
    memset((void *)사용자바탕,0,umsebenzisi_yekisa-사용자바탕);
    for(unsigned 순번=0;순번<사용자쪽수;순번++)if(uchunge_imininingwane->izimvume_Uhlu[순번])memcpy((void *)(사용자바탕+순번*ubungako_bekhasi),(unsigned char *)isithombe_esimile(자리)+순번*ubungako_bekhasi,ubungako_bekhasi);
    memcpy(izimvume_Uhlu,uchunge_imininingwane->izimvume_Uhlu,sizeof(izimvume_Uhlu));
    for(unsigned 순번=0;순번<사용자쪽수;순번++){unsigned 자료위치=izimvume_Uhlu[순번];ikhasi_Uhlu[순번]=자료위치?(사용자바탕+순번*ubungako_bekhasi)|(자료위치==3?umsebenzisi_fundeka_bhaleka:자료위치==5?사용자읽고실행:umsebenzisi_fundwayo_kuphela):0;}
    변환표맞추기();__asm__ volatile("ic iallu; dsb sy; isb" ::: "memory");kuyasebenza=1;uchunge_imininingwane->멈춤상태=0;시간제한시작();
    사용자실행시각[umnikazi_into]=보드밀리초();
    return (uint32_t)Qeda_i_app(umsebenzisi_i_CV(&uchunge_imininingwane->실행틀,uchunge_imininingwane->실수저장상태));
}
static int sebenzisa_i_app(const unsigned char *imininingwane, size_t Ubungako, unsigned 전달값, int 리눅스방식, const char *Igama) {
    if (kuyasebenza) return -16;
    umnikazi_into=보드터미널(11);if(umnikazi_into<0||umnikazi_into>3||저장값[umnikazi_into].멈춤상태)return -16;ingxoxo_nekhompiyutha=0;
    int 유효함 = 실행파일검사(imininingwane, Ubungako, 리눅스방식); if (유효함) return 유효함;
    리눅스규약 = 리눅스방식;
    unsigned igama_thola_inkomba=0;
    while (*Igama && igama_thola_inkomba<31) umsebenzisi_umyalo_igama[umnikazi_into][igama_thola_inkomba++]=(unsigned char)*Igama++;
    if (전달인수개수 && 전달인수길이[0]) {
        if (igama_thola_inkomba) umsebenzisi_umyalo_igama[umnikazi_into][igama_thola_inkomba++]=' ';
        for (unsigned 자리=0; 자리<전달인수길이[0]; 자리++) umsebenzisi_umyalo_igama[umnikazi_into][igama_thola_inkomba++]=전달인수[0][자리];
    }
    umsebenzisi_umyalo_igama[umnikazi_into][igama_thola_inkomba]=0; inombolo_yomsebenzisi[umnikazi_into]=다음사용자번호++;
    if (다음사용자번호>0x7fffffffu) 다음사용자번호=10;
    사용자시작시각[umnikazi_into]=보드밀리초(); 사용자누적시각[umnikazi_into]=0;
    for (unsigned 순번 = 0; 순번 < 사용자쪽수; 순번++) ikhasi_Uhlu[순번] = (사용자바탕 + 순번 * ubungako_bekhasi) | ikhenela_ikhasi;
    변환표맞추기();
    memset((void *)사용자바탕, 0, umsebenzisi_yekisa - 사용자바탕);
    memset(izimvume_Uhlu, 0, sizeof(izimvume_Uhlu));
    실행파일머리 실행머리; memcpy(&실행머리, imininingwane, sizeof(실행머리));
    for (unsigned 순번 = 0; 순번 < 실행머리.프로그램머리개수; 순번++) {
        실행파일구획 자료위치; memcpy(&자료위치, imininingwane + 실행머리.i_app_Unhlokweni_I_ofisethi + 순번 * sizeof(자료위치), sizeof(자료위치));
        if (자료위치.thayipha_umunxa != 1 || !자료위치.기억영역크기) continue;
        if (자료위치.파일영역크기) memcpy((void *)(uintptr_t)자료위치.ikheli, imininingwane + 자료위치.I_ofisethi_inani, 자료위치.파일영역크기);
        for (uintptr_t 현재위치 = 자료위치.ikheli & ~(ubungako_bekhasi - 1); 현재위치 < 자료위치.ikheli + 자료위치.기억영역크기; 현재위치 += ubungako_bekhasi) {
            izimvume_Uhlu[(현재위치 - 사용자바탕) / ubungako_bekhasi] = (자료위치.설정비트 & 2) ? 3 : ((자료위치.설정비트 & 1) ? 5 : 1);
        }
    }
    for (uintptr_t 현재위치 = umsebenzisi_Isitaki_ikheli; 현재위치 < umsebenzisi_yekisa; 현재위치 += ubungako_bekhasi) izimvume_Uhlu[(현재위치 - 사용자바탕) / ubungako_bekhasi] = 3;
    uintptr_t 초기쌓임공간 = 리눅스방식 ? 리눅스시작쌓임(실행머리.okufakwayo_iphoyinti) : umsebenzisi_yekisa;
    for (unsigned 순번 = 0; 순번 < 사용자쪽수; 순번++) {
        unsigned izimvume = izimvume_Uhlu[순번];
        ikhasi_Uhlu[순번] = izimvume ? (사용자바탕 + 순번 * ubungako_bekhasi) | (izimvume == 3 ? umsebenzisi_fundeka_bhaleka : izimvume == 5 ? 사용자읽고실행 : umsebenzisi_fundwayo_kuphela) : 0;
    }
    변환표맞추기();
    __asm__ volatile("ic iallu; dsb sy; isb" ::: "memory");
    for (unsigned 순번 = 0; 순번 < 16; 순번++) ifayela_Uhlu[순번] = -1;
    memset(통신끝점들, 0, sizeof(통신끝점들));
    동적기억끝 = umsebenzisi_isithombe_yekisa;
    kuyasebenza = 1; 시간제한시작();
    사용자실행시각[umnikazi_into]=보드밀리초();
    int 결과 = umsebenzisi_faka(실행머리.okufakwayo_iphoyinti, 초기쌓임공간, 전달값);
    return Qeda_i_app(결과);
}
uintptr_t 보드사용자실행(uintptr_t 색인) {
    if (색인 >= sizeof(실행항목들) / sizeof(실행항목들[0])) return (uint32_t)-22;
    const char *Igama=색인==10?"javac":색인==11?"java":색인==12?"python":색인==13?"vi":색인==14?"jar":색인==15?"cc":색인==16?"jaot":"ELF";
    return (uint32_t)sebenzisa_i_app(실행항목들[색인].imininingwane, 실행항목들[색인].Ubungako, 실행항목들[색인].전달값, 0, Igama);
}
static uintptr_t yenza_ifayela(int 리눅스방식) {
    static unsigned char isithombe[16384];
    if (kuyasebenza || !전달인수개수) return (uint32_t)-22;
    int ifayela_isibambo = pk_open((const char *)전달인수[0], fundwayo_kuphela_inani, 0);
    if (ifayela_isibambo < 0) return (uint32_t)-오류번호;
    int Ubungako = pk_size(ifayela_isibambo);
    if (Ubungako < 0 || (unsigned)Ubungako > sizeof(isithombe)) { pk_close(ifayela_isibambo); return (uint32_t)-27; }
    int 받은수 = pk_read(ifayela_isibambo, isithombe, Ubungako); pk_close(ifayela_isibambo);
    if (받은수 != Ubungako) return (uint32_t)-5;
    return (uint32_t)sebenzisa_i_app(isithombe, Ubungako, 0, 리눅스방식, "");
}
uintptr_t 보드사용자파일(void) { return yenza_ifayela(0); }
uintptr_t 보드사용자리눅스파일(void) { return yenza_ifayela(1); }
uintptr_t 보드사용자검사(void) {
    for (unsigned 순번 = 0; 순번 < sizeof(잘못된실행항목들) / sizeof(잘못된실행항목들[0]); 순번++)
        if (사용자실행파일검사(잘못된실행항목들[순번].imininingwane, 잘못된실행항목들[순번].Ubungako) != 사용자실행파일오류) return 순번 + 1;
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
