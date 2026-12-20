#include "../명명/기계연결이름.h"
#include "화면정보.h"
#include <stdint.h>
#include <stddef.h>
#include "korisnik.h"
#include "../Mreža_snop/Mreža_snop.h"
typedef uintptr_t mašina_Word;
#define mašina_registrirati(첫째값) (*(volatile uint32_t *)(uintptr_t)(첫째값))
#define 직렬장치 0xfe201000u
#define 범용입출력 0xfe200000u
#define poštanski_sandučić_adresa 0xfe00b880u
static inline void 기억장벽(void) { __asm__ volatile("dsb sy" ::: "memory"); }
static uint64_t Sat_COUNT(void) { uint64_t 임시값; __asm__ volatile("mrs %0, cntpct_el0" : "=r"(임시값)); return 임시값; }
static uint64_t FREQUENCY;
static volatile uint32_t poštanski_sandučić_podaci[64] __attribute__((aligned(16)));
static unsigned 화면준비됨;
static uint32_t 팔기억킬로바이트;

void *popuniBajtoveMemorije(void *odredišnaAdresa, int vrijednostPopune, size_t brojBajtova) {
    for (size_t indeksBajta = 0; indeksBajta < brojBajtova; ++indeksBajta) {
        ((unsigned char *)odredišnaAdresa)[indeksBajta] = (unsigned char)vrijednostPopune;
    }
    return odredišnaAdresa;
}
void *kopirajBajtoveMemorije(void *odredišnaAdresa, const void *izvornaAdresa, size_t brojBajtova) {
    for (size_t indeksBajta = 0; indeksBajta < brojBajtova; ++indeksBajta) {
        ((unsigned char *)odredišnaAdresa)[indeksBajta] = ((const unsigned char *)izvornaAdresa)[indeksBajta];
    }
    return odredišnaAdresa;
}

static int poštanski_sandučić(void) {
    uint32_t HTTP_zahtjev = (uint32_t)(uintptr_t)poštanski_sandučić_podaci | 8;
    uint64_t Pokreni = Sat_COUNT();
    기억장벽();
    while (mašina_registrirati(poštanski_sandučić_adresa + 0x38) & 0x80000000u)
        if (Sat_COUNT() - Pokreni > FREQUENCY) return 0;
    mašina_registrirati(poštanski_sandučić_adresa + 0x20) = HTTP_zahtjev;
    for (;;) {
        if (!(mašina_registrirati(poštanski_sandučić_adresa + 0x18) & 0x40000000u)) {
            uint32_t odgovoriti = mašina_registrirati(poštanski_sandučić_adresa);
            if (odgovoriti == HTTP_zahtjev) { 기억장벽(); return poštanski_sandučić_podaci[1] == 0x80000000u; }
        }
        if (Sat_COUNT() - Pokreni > FREQUENCY) return 0;
    }
}

extern int32_t 자바셸출력(int32_t, int32_t), 자바셸입력(void);
extern void Terminal_bajt(unsigned);
extern int Terminal_na_čekanju(void);
extern void Terminal_pokazivač(unsigned,int,int),터미널바로가기키(unsigned);
extern void 터미널입력방식(unsigned);
#include "../udaljeno_VALUE/udaljeno_VALUE.h"
static int 흐름목록;
static unsigned 직렬이전글자;
mašina_Word 보드흐름설정(mašina_Word 사용여부) { 흐름목록=사용여부!=0; return 0; }
mašina_Word ploča_kanal(mašina_Word kanal, mašina_Word kôd_znaka) {
    if(흐름목록 && 자바셸출력((int32_t)kanal,(int32_t)(kôd_znaka&255))) return 0;
    Terminal_bajt(kôd_znaka&255);
    원격출력(kôd_znaka&255);
    if ((kôd_znaka&255)==10 && 직렬이전글자!=13) {
        while (mašina_registrirati(직렬장치 + 0x18) & 0x20) __asm__ volatile("yield");
        mašina_registrirati(직렬장치)=13;
    }
    직렬이전글자=kôd_znaka&255;
    while (mašina_registrirati(직렬장치 + 0x18) & 0x20) __asm__ volatile("yield");
    mašina_registrirati(직렬장치) = (uint32_t)kôd_znaka & 255;
    return 0;
}
mašina_Word 보드글자쓰기(mašina_Word kôd_znaka) { return ploča_kanal(1,kôd_znaka); }
mašina_Word 보드원시글자읽기(void) {
    int udaljeno_znak=원격입력();if(udaljeno_znak>=0)return udaljeno_znak;
    if (mašina_registrirati(직렬장치 + 0x18) & 0x10) return (uint32_t)-1;
    uint32_t VALUE = mašina_registrirati(직렬장치);
    if (VALUE & 0xf00) { mašina_registrirati(직렬장치 + 4) = 0; return (uint32_t)-1; }
    return VALUE & 255;
}
mašina_Word 보드글자읽기(void) {
    통신망살피기();
    static unsigned 꾸러미안쪽,사용량; static unsigned char paket_podaci[6];
    if(Terminal_na_čekanju())return (uint32_t)-4096;
    if(흐름목록){int32_t kôd_znaka=자바셸입력();if(kôd_znaka!=-3)return (uint32_t)kôd_znaka;}
    for(;;){
        int kôd_znaka=(int32_t)보드원시글자읽기();if(kôd_znaka<0)return (uint32_t)kôd_znaka;
        if(!꾸러미안쪽){if(kôd_znaka!=30)return kôd_znaka;꾸러미안쪽=1;사용량=0;continue;}
        paket_podaci[사용량++]=kôd_znaka;if(사용량<6)continue;꾸러미안쪽=0;
        if(paket_podaci[0]==1)Terminal_pokazivač(paket_podaci[1],paket_podaci[2]+paket_podaci[3]*256,paket_podaci[4]+paket_podaci[5]*256);
        if(paket_podaci[0]==2)터미널바로가기키(paket_podaci[1]);
        if(paket_podaci[0]==3)터미널입력방식(paket_podaci[1]);
        if(Terminal_na_čekanju())return (uint32_t)-4096;
    }
}
mašina_Word 보드밀리초(void) { return (uint32_t)(Sat_COUNT() / (FREQUENCY / 1000)); }
mašina_Word 보드예외수준(void) { uint64_t 임시값; __asm__ volatile("mrs %0, CurrentEL" : "=r"(임시값)); return 임시값 >> 2; }
static void 직렬글출력(const char *string_podaci) { while (*string_podaci) 보드글자쓰기((unsigned char)*string_podaci++); }
static void 직렬열여섯진출력(mašina_Word stavka_COUNT) { const char *열여섯진숫자 = "0123456789abcdef"; for (int string_podaci = 60; string_podaci >= 0; string_podaci -= 4) 보드글자쓰기(열여섯진숫자[(stavka_COUNT >> string_podaci) & 15]); }
mašina_Word ploča_stati(mašina_Word stanje_VALUE) {
    직렬글출력("\r\nHALTED "); 직렬열여섯진출력(stanje_VALUE); 직렬글출력("\r\n");
    for (;;) __asm__ volatile("wfe");
}
void 커널중단(const char *까닭) __attribute__((noreturn));
void 커널중단(const char *까닭) { 직렬글출력("\r\nPANIC: "); 직렬글출력(까닭); ploča_stati(1); __builtin_unreachable(); }
void ploča_izuzetak(mašina_Word izuzetak_stanje, mašina_Word komanda_položaj, mašina_Word nevažeće_adresa) {
    직렬글출력("\r\nEXCEPTION ESR="); 직렬열여섯진출력(izuzetak_stanje);
    직렬글출력(" PC="); 직렬열여섯진출력(komanda_položaj); 직렬글출력(" FAR="); 직렬열여섯진출력(nevažeće_adresa);
    ploča_stati(2);
}
int 보드실물(void) {
    /* QEMU의 GET_BOARD_SERIAL은 미구현(0). 존재하지 않는 GENET MMIO를 읽지 않는다. */
    poštanski_sandučić_podaci[0]=32;poštanski_sandučić_podaci[1]=0;poštanski_sandučić_podaci[2]=0x10004;poštanski_sandučić_podaci[3]=8;poštanski_sandučić_podaci[4]=0;
    poštanski_sandučić_podaci[5]=poštanski_sandučić_podaci[6]=poštanski_sandučić_podaci[7]=0;
    return poštanski_sandučić()&&poštanski_sandučić_podaci[4]==0x80000008u&&(poštanski_sandučić_podaci[5]||poštanski_sandučić_podaci[6]);
}
int ploča_mašina_adresa(unsigned char *adresa) {
    poštanski_sandučić_podaci[0]=32;poštanski_sandučić_podaci[1]=0;poštanski_sandučić_podaci[2]=0x10003;poštanski_sandučić_podaci[3]=8;poštanski_sandučić_podaci[4]=0;
    poštanski_sandučić_podaci[5]=poštanski_sandučić_podaci[6]=poštanski_sandučić_podaci[7]=0;
    if(!poštanski_sandučić()||(poštanski_sandučić_podaci[4]&0x80000000u)==0||(poštanski_sandučić_podaci[4]&0xffff)!=6)return 0;
    const unsigned char *podaci=(const unsigned char*)&poštanski_sandučić_podaci[5];unsigned SUM_VALUE=0;
    for(unsigned 순번=0;순번<6;순번++){adresa[순번]=podaci[순번];SUM_VALUE|=podaci[순번];}return SUM_VALUE&&!(adresa[0]&1);
}
void 보드준비(void) {
    __asm__ volatile("mrs %0, cntfrq_el0" : "=r"(FREQUENCY));
    mašina_registrirati(직렬장치 + 0x30) = 0;
    // GPIO14/15 ALT0: PL011 UART0, Pi4 전용 pull 레지스터.
    mašina_registrirati(범용입출력 + 4) = (mašina_registrirati(범용입출력 + 4) & ~((7u << 12) | (7u << 15))) | (4u << 12) | (4u << 15);
    mašina_registrirati(범용입출력 + 0xe4) &= ~((3u << 28) | (3u << 30));
    // 펌웨어의 UART 시계를 고정한다. neuspjeh_VALUE 시 config.txt의 48MHz를 사용한다.
    poštanski_sandučić_podaci[0] = 36; poštanski_sandučić_podaci[1] = 0; poštanski_sandučić_podaci[2] = 0x38002; poštanski_sandučić_podaci[3] = 12;
    poštanski_sandučić_podaci[4] = 0; poštanski_sandučić_podaci[5] = 2; poštanski_sandučić_podaci[6] = 48000000; poštanski_sandučić_podaci[7] = 0; poštanski_sandučić_podaci[8] = 0;
    int 시계정상 = poštanski_sandučić();
    uint32_t brzina = 시계정상 && poštanski_sandučić_podaci[6] >= 1843200 ? poštanski_sandučić_podaci[6] : 48000000;
    poštanski_sandučić_podaci[0]=32; poštanski_sandučić_podaci[1]=0; poštanski_sandučić_podaci[2]=0x10005; poštanski_sandučić_podaci[3]=8; poštanski_sandučić_podaci[4]=0;
    poštanski_sandučić_podaci[5]=poštanski_sandučić_podaci[6]=poštanski_sandučić_podaci[7]=0;
    if (poštanski_sandučić() && poštanski_sandučić_podaci[4]==0x80000008u) 팔기억킬로바이트=poštanski_sandučić_podaci[6]/1024;
    uint32_t 육십사배나눔수 = (uint32_t)(((uint64_t)brzina * 4 + 57600) / 115200);
    mašina_registrirati(직렬장치 + 0x44) = 0x7ff;
    mašina_registrirati(직렬장치 + 0x24) = 육십사배나눔수 / 64;
    mašina_registrirati(직렬장치 + 0x28) = 육십사배나눔수 % 64;
    mašina_registrirati(직렬장치 + 0x2c) = (3u << 5) | (1u << 4);
    mašina_registrirati(직렬장치 + 0x38) = 0;
    mašina_registrirati(직렬장치 + 0x30) = 0x301;
    기억장벽();
    직렬글출력("JKOROS AARCH64 BARE METAL\r\n");
    사용자체계준비();
    Pripremiti_Mreža();
}
mašina_Word ploča_FTP(mašina_Word radnja) { return (uint32_t)fajl_prijenos_kontrola((int)radnja); }
mašina_Word ploča_Mreža_stanje(mašina_Word unos_VALUE, mašina_Word INDEX) { return 망상태읽기(unos_VALUE, INDEX); }
mašina_Word ploča_Mreža_Postavke(mašina_Word radnja, mašina_Word adresa, mašina_Word maska_VALUE, mašina_Word pristupni_uređaj_VALUE) { return (uint32_t)konfigurirati_Mreža(radnja, adresa, maska_VALUE, pristupni_uređaj_VALUE); }
mašina_Word 보드응답보내기(mašina_Word adresa, mašina_Word redoslijed_VALUE) { return (uint32_t)응답시험시작(adresa, redoslijed_VALUE); }
mašina_Word 보드응답읽기(mašina_Word unos_VALUE) { return (uint32_t)응답시험읽기(unos_VALUE); }
mašina_Word 보드전원끄기(void) {
    fajl_prijenos_kontrola(0);
    for (unsigned INDEX=0; INDEX<32; INDEX++) zatvoriti_Mreža(INDEX);
    for (unsigned INDEX=0; INDEX<4; INDEX++) ploča_korisnička_kontrola(32+INDEX);
    __asm__ volatile("msr daifset, #15; dsb sy" ::: "memory");
    직렬글출력("\r\nPOWER OFF\r\n");
    while (mašina_registrirati(직렬장치+0x18)&8) __asm__ volatile("yield");
    /* BCM power manager: firmware halt partition, then watchdog reset. */
    mašina_registrirati(0xfe100020ul)=0x5a000000u | (mašina_registrirati(0xfe100020ul)&~0xfffu) | 0x555;
    mašina_registrirati(0xfe100024ul)=0x5a000000u | 10;
    mašina_registrirati(0xfe10001cul)=0x5a000000u | (mašina_registrirati(0xfe10001cul)&~0x30u) | 0x20;
    기억장벽();
    for (;;) __asm__ volatile("wfe");
}

mašina_Word 보드화면기억공간(void) {
    if (화면준비됨) return 1;
    /* QEMU xres/yres 또는 Pi 펌웨어의 HDMI 설정에서 trenutno_stavka 크기를 읽는다. */
    const uint32_t upit_VALUE[] = {8 * 4, 0, 0x40003, 8, 0, 0, 0, 0};
    uint32_t 요청너비 = 640, 요청높이 = 480;
    for (size_t 순번 = 0; 순번 < sizeof(upit_VALUE)/4; 순번++) poštanski_sandučić_podaci[순번] = upit_VALUE[순번];
    if (poštanski_sandučić() && poštanski_sandučić_podaci[4] == 0x80000008u &&
        poštanski_sandučić_podaci[5] >= 640 && poštanski_sandučić_podaci[5] <= 1920 &&
        poštanski_sandučić_podaci[6] >= 480 && poštanski_sandučić_podaci[6] <= 1080) {
        요청너비 = poštanski_sandučić_podaci[5]; 요청높이 = poštanski_sandučić_podaci[6];
    }
    const uint32_t HTTP_zahtjev[] = {
        35 * 4, 0,
        0x48003, 8, 0, 요청너비, 요청높이,
        0x48004, 8, 0, 요청너비, 요청높이,
        0x48005, 4, 0, 32,
        0x48006, 4, 0, 1,
        0x48009, 8, 0, 0, 0,
        0x40001, 8, 0, 4096, 0,
        0x40008, 4, 0, 0,
        0
    };
    for (size_t 순번 = 0; 순번 < sizeof(HTTP_zahtjev)/4; 순번++) poštanski_sandučić_podaci[순번] = HTTP_zahtjev[순번];
    // Vrh 메시지의 stvaran_podaci 길이를 사용: 태그 추가 시 dužina_VALUE 불일치를 방지한다.
    poštanski_sandučić_podaci[0] = sizeof(HTTP_zahtjev);
    if (!poštanski_sandučić()) return 0;
    const unsigned 응답들[] = {4, 9, 14, 18, 22, 27, 32};
    const unsigned 응답길이[] = {8, 8, 4, 4, 8, 8, 4};
    for (unsigned 순번 = 0; 순번 < sizeof(응답들)/sizeof(응답들[0]); 순번++)
        if (poštanski_sandučić_podaci[응답들[순번]] != (0x80000000u | 응답길이[순번])) return 0;
    uint32_t poster_VALUE = poštanski_sandučić_podaci[28] & 0x3fffffffu;
    uint32_t Veličina = poštanski_sandučić_podaci[29];
    uint32_t 받은너비 = poštanski_sandučić_podaci[5], 받은높이 = poštanski_sandučić_podaci[6], RECEIVED_prored = poštanski_sandučić_podaci[33];
    if (poštanski_sandučić_podaci[15] != 32 || poštanski_sandučić_podaci[19] != 1 ||
        받은너비 < 640 || 받은너비 > 1920 || 받은높이 < 480 || 받은높이 > 1080 ||
        poštanski_sandučić_podaci[10] < 받은너비 || poštanski_sandučić_podaci[11] < 받은높이 || poštanski_sandučić_podaci[23] || poštanski_sandučić_podaci[24] ||
        !poster_VALUE || poster_VALUE < 0x1000000 || (poster_VALUE & 3) || RECEIVED_prored < 받은너비 * 4 || (RECEIVED_prored & 3) ||
        (uint64_t)RECEIVED_prored * 받은높이 > Veličina || (uint64_t)poster_VALUE + Veličina > 0x40000000u)
        return 0;
    ploča_Pripremiti_ucrtavanje((volatile uint32_t *)(uintptr_t)poster_VALUE, 받은너비, 받은높이, RECEIVED_prored);
    화면준비됨 = 1;
    return 1;
}

// 단일 코어의 협력식 nit_VALUE. MMU 격리, 선점, pthread ABI는 아직 없다.
typedef struct { uint64_t 저장값[13]; } Kontekst;
static Kontekst 작업문맥들[3];
static unsigned char 쌓임공간들[2][65536] __attribute__((aligned(16)));
static int 실행중[3] = {1, 0, 0};
static int trenutno_zadatak;
extern void Kontekst_SWITCH(Kontekst *, Kontekst *);
extern void 자바작업(int32_t);
mašina_Word ploča_YIELD(void) {
    통신망살피기();
    int 이전 = trenutno_zadatak, Dalje_stavka = (이전 + 1) % 3;
    while (Dalje_stavka != 이전 && !실행중[Dalje_stavka]) Dalje_stavka = (Dalje_stavka + 1) % 3;
    if (Dalje_stavka != 이전) {
        for (unsigned 순번 = 0; 순번 < 2; 순번++)
            if (실행중[순번 + 1] && *(uint64_t *)쌓임공간들[순번] != 0x6b6f726f7373746bull)
                커널중단("task stack guard");
        trenutno_zadatak = Dalje_stavka;
        Kontekst_SWITCH(&작업문맥들[이전], &작업문맥들[Dalje_stavka]);
    }
    return 0;
}
static void zadatak_pokretanje(void) {
    자바작업(trenutno_zadatak);
    실행중[trenutno_zadatak] = 0;
    ploča_YIELD();
    커널중단("finished task resumed");
}
mašina_Word ploča_zadatak_Create(mašina_Word identifikator_VALUE) {
    if (identifikator_VALUE < 1 || identifikator_VALUE > 2 || 실행중[identifikator_VALUE]) return (uint32_t)-1;
    popuniBajtoveMemorije(&작업문맥들[identifikator_VALUE], 0, sizeof(Kontekst));
    *(uint64_t *)쌓임공간들[identifikator_VALUE - 1] = 0x6b6f726f7373746bull;
    작업문맥들[identifikator_VALUE].저장값[11] = (uintptr_t)zadatak_pokretanje;
    작업문맥들[identifikator_VALUE].저장값[12] = (uintptr_t)(쌓임공간들[identifikator_VALUE - 1] + sizeof(쌓임공간들[0]));
    실행중[identifikator_VALUE] = 1;
    return 0;
}
mašina_Word ploča_zadatak_stanje(mašina_Word identifikator_VALUE) { return identifikator_VALUE < 3 ? 실행중[identifikator_VALUE] : (uint32_t)-1; }
extern mašina_Word 미리번역기억조회(mašina_Word);
extern uint32_t 사용자상태읽기(unsigned, unsigned);
extern unsigned char 커널쌓임공간끝[];
mašina_Word ploča_upit_sistem(mašina_Word unos_VALUE, mašina_Word INDEX) {
    if (unos_VALUE==0) return 팔기억킬로바이트;
    if (unos_VALUE==1) return ((uintptr_t)커널쌓임공간끝-0x80000+1023)/1024;
    if (unos_VALUE==2 || unos_VALUE==3) return 미리번역기억조회(unos_VALUE==3);
    if (unos_VALUE==4) return 화면준비됨 ? (보드화면너비()*보드화면높이()*4+1023)/1024 : 0;
    if (unos_VALUE==5) return 80*1024; /* Izvrši_komanda 공간 16 MiB + 네 세션 보관 공간. */
    if (unos_VALUE>=20) return 사용자상태읽기(unos_VALUE-20, INDEX);
    return 0;
}
int *pk_errno_location(void) { static int 오류들[3]; return &오류들[trenutno_zadatak]; }

extern __typeof__(ploča_FTP) board_ftp __attribute__((alias("ploča_FTP")));
extern __typeof__(ploča_YIELD) board_yield __attribute__((alias("ploča_YIELD")));
extern __typeof__(ploča_izuzetak) board_exception __attribute__((alias("ploča_izuzetak")));
extern __typeof__(ploča_kanal) board_channel __attribute__((alias("ploča_kanal")));
extern __typeof__(ploča_stati) board_stop __attribute__((alias("ploča_stati")));
extern __typeof__(ploča_zadatak_Create) board_task_create __attribute__((alias("ploča_zadatak_Create")));
extern __typeof__(ploča_zadatak_stanje) board_task_state __attribute__((alias("ploča_zadatak_stanje")));
extern __typeof__(보드글자쓰기) board_putc __attribute__((alias("보드글자쓰기")));
extern __typeof__(보드글자읽기) board_getc __attribute__((alias("보드글자읽기")));
extern __typeof__(보드밀리초) board_millis __attribute__((alias("보드밀리초")));
extern __typeof__(보드예외수준) board_el __attribute__((alias("보드예외수준")));
extern __typeof__(보드원시글자읽기) board_raw_getc __attribute__((alias("보드원시글자읽기")));
extern __typeof__(보드준비) board_init __attribute__((alias("보드준비")));
extern __typeof__(보드화면기억공간) board_framebuffer __attribute__((alias("보드화면기억공간")));
extern __typeof__(보드흐름설정) board_streams __attribute__((alias("보드흐름설정")));
extern __typeof__(커널중단) kernel_panic __attribute__((alias("커널중단")));
extern __typeof__(popuniBajtoveMemorije) memset __attribute__((alias("popuniBajtoveMemorije")));
extern __typeof__(kopirajBajtoveMemorije) memcpy __attribute__((alias("kopirajBajtoveMemorije")));
