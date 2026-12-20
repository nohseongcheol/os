/* COSL: native console adapter. SSH protocol/crypto is provided by LGPL libassh.
 * No POSIX process, filesystem or socket helpers from libassh are linked.
 */
#include "원격.h"
#include "암호기반.h"
#include "접속설정.h"
#include "../통신망/통신망.h"
/* The allocator/PRNG module descriptors are part of this pinned port's ABI. */
#define ASSH_PV
#include <assh/assh_session.h>
#include <assh/assh_context.h>
#include <assh/assh_service.h>
#include <assh/assh_transport.h>
#include <assh/assh_userauth_server.h>
#include <assh/assh_connection.h>
#include <assh/assh_kex.h>
#include <assh/assh_key.h>
#include <assh/assh_sign.h>
#include <assh/assh_cipher.h>
#include <assh/assh_mac.h>
#include <assh/assh_compress.h>
#include <assh/assh_alloc.h>
#include <assh/assh_prng.h>
#include <assh/mod_builtin.h>
#include <assh/assh_event.h>
#include <string.h>
extern uintptr_t 보드밀리초(void);
extern uintptr_t 보드글자쓰기(uintptr_t);
static struct assh_context_s *Kunteksto;
static struct assh_session_s *접속;
static struct assh_channel_s *통로;
static int 듣는곳=-1,상대=-1,인증됨,셸시작됨,명령형,끝상태=-1,닫을예정,시작오류,셸대기중;
static uintptr_t 접속시각,재접속시각,닫는시각;
static unsigned char Eniga_linio[8192],출력줄[65536];
static unsigned 입력앞,입력수,출력앞,출력수,이전출력;
static void 진단(const char *말,unsigned Valoro) {
    while(*말)보드글자쓰기(*말++);
    char 숫자[12];unsigned nombro=0;do{숫자[nombro++]='0'+Valoro%10;Valoro/=10;}while(Valoro);
    while(nombro)보드글자쓰기(숫자[--nombro]);보드글자쓰기(10);
}
static assh_status_t 기억마련(void *datumo,void **adreso,size_t Amplekso,enum assh_alloc_type_e 종류) {
    (void)datumo;(void)종류;
    if(!Amplekso){원격해제(*adreso);*adreso=0;return ASSH_OK;}
    void *새주소=원격재할당(*adreso,Amplekso);
    if(!새주소)return ASSH_ERR_MEM;*adreso=새주소;return ASSH_OK;
}
static assh_status_t 난수준비(struct assh_context_s *datumo,const struct assh_buffer_s *씨앗) {
    (void)datumo;(void)씨앗;unsigned char 시험[32];int rezulto=원격난수(시험,sizeof(시험));memset(시험,0,sizeof(시험));
    return rezulto?ASSH_ERR_CRYPTO:ASSH_OK;
}
static assh_status_t 난수받기(struct assh_context_s *datumo,uint8_t *rezulto,size_t longo,uint_fast8_t 종류) {
    (void)datumo;(void)종류;if(longo>65536)return ASSH_ERR_CRYPTO;
    return 원격난수(rezulto,longo)?ASSH_ERR_CRYPTO:ASSH_OK;
}
static void 난수끝(struct assh_context_s *datumo){(void)datumo;}
static const struct assh_prng_s 난수기={난수준비,난수받기,난수끝};
static void 연결닫기(void) {
    인증됨=셸시작됨=0;통로=0;
    if(접속)assh_session_release(접속);접속=0;
    if(상대>=0)통신닫기(상대);상대=-1;명령형=0;끝상태=-1;닫을예정=0;
    입력앞=입력수=출력앞=출력수=이전출력=0;재접속시각=보드밀리초()+250;
}
int 원격입력넣기(const unsigned char *datumo,unsigned nombro) {
    if(nombro>sizeof(Eniga_linio)-입력수)return -11;
    for(unsigned 순번=0;순번<nombro;순번++)Eniga_linio[(입력앞+입력수++)%sizeof(Eniga_linio)]=datumo[순번];return nombro;
}
int 원격입력(void) {
    if(!입력수)return -1;int signo=Eniga_linio[입력앞];입력앞=(입력앞+1)%sizeof(Eniga_linio);입력수--;return signo;
}
void 원격출력(unsigned char signo) {
    if(!셸시작됨||닫을예정)return;
    unsigned 덧붙임=signo==10&&이전출력!=13;
    if(출력수+1+덧붙임>sizeof(출력줄)){닫을예정=2;return;}
    if(덧붙임)출력줄[(출력앞+출력수++)%sizeof(출력줄)]=13;
    출력줄[(출력앞+출력수++)%sizeof(출력줄)]=signo;이전출력=signo;
}
uintptr_t 보드원격명령끝(uintptr_t Stato){if(셸시작됨&&명령형)끝상태=(int)Stato;return 0;}
uintptr_t 보드원격대기(uintptr_t Stato){셸대기중=Stato!=0;return 0;}
static int 셸준비(void) {
    if(듣는곳>=0)return 0;
    if(!Kunteksto){
        assh_status_t eraro=assh_context_create(&Kunteksto,ASSH_SERVER,기억마련,0,&난수기,0);
        if(eraro)return -5;
        /* Explicit allowlist: no CBC, chacha20-poly1305, SHA1 MAC or compression.
         * Classic AES-CTR + HMAC-SHA256 avoids the affected Terrapin modes.
         */
        const struct assh_algo_s *방식[]={
            &assh_kex_builtin_sha2_nistp256.algo_wk.algo,
            &assh_sign_builtin_nistp256.algo_wk.algo,
            &assh_cipher_builtin_aes128_ctr.algo,
            &assh_mac_builtin_sha256.algo,&assh_compress_none.algo,0};
        eraro=assh_algo_register(Kunteksto,ASSH_SAFETY_WEAK,방식);
        if(!eraro)eraro=assh_service_register_va(Kunteksto,&assh_service_userauth_server,&assh_service_connection,NULL);
        const uint8_t *열쇠=장치열쇠;
        if(!eraro)eraro=assh_key_load(Kunteksto,assh_context_keys(Kunteksto),&assh_key_builtin_ecdsa_nist,
            ASSH_ALGO_SIGN,ASSH_KEY_FMT_PV_PEM_ASN1,&열쇠,sizeof(장치열쇠));
        if(eraro){진단("SSH init error ",eraro);assh_context_release(Kunteksto);Kunteksto=0;return -5;}
    }
    int 창구=통신끝점만들기(1);if(창구<0)return 창구;통신주소재사용(창구);
    int rezulto=망주소묶기(창구,0,22);if(!rezulto)rezulto=연결기다리기(창구);
    if(rezulto<0){통신닫기(창구);return rezulto;}듣는곳=창구;return 0;
}
uintptr_t 보드원격제어(uintptr_t 종류,uintptr_t Ago) {
    if(종류==1)return(uint32_t)원격화면제어(Ago);
    if(Ago==0){연결닫기();if(듣는곳>=0)통신닫기(듣는곳);듣는곳=-1;return 0;}
    if(Ago==1){시작오류=셸준비();return(uint32_t)시작오류;}
    return(uint32_t)(듣는곳>=0?1:시작오류);
}
void 원격준비(void){시작오류=셸준비();원격화면제어(1);}
static int 같은말(const struct assh_cbuffer_s *datumo,const char *말) {
    size_t longo=strlen(말);return datumo->size==longo&&!memcmp(datumo->data,말,longo);
}
static int 터미널요청(const struct assh_cbuffer_s *datumo) {
    if(datumo->size<24)return 0;
    const unsigned char *자료위치=datumo->data;unsigned longo=assh_load_u32(자료위치);
    if(longo>128||datumo->size<longo+24)return 0;
    unsigned reĝimo=assh_load_u32(자료위치+4+longo+16);
    return reĝimo<=2048&&datumo->size==longo+24+reĝimo;
}
static void 요청처리(struct assh_event_request_s *사건) {
    if(!인증됨||사건->ch!=통로||!통로)return;
    if(같은말(&사건->type,"pty-req")) {
        if(!셸시작됨&&터미널요청(&사건->rq_data))사건->reply=ASSH_CONNECTION_REPLY_SUCCESS;
        return;
    }
    if(같은말(&사건->type,"window-change")) {
        if(셸시작됨&&사건->rq_data.size==16)사건->reply=ASSH_CONNECTION_REPLY_SUCCESS;
        return;
    }
    if(셸시작됨||!셸대기중)return;
    const unsigned char *Komando=0;unsigned longo=0;
    if(같은말(&사건->type,"exec")) {
        if(사건->rq_data.size<4)return;
        longo=assh_load_u32(사건->rq_data.data);
        if(!longo||longo>2048||사건->rq_data.size!=longo+4)return;
        Komando=사건->rq_data.data+4;
        for(unsigned 순번=0;순번<longo;순번++)if(!Komando[순번])return;
        명령형=1;
    }else if(!같은말(&사건->type,"shell")||사건->rq_data.size)return;
    if(sizeof(Eniga_linio)-입력수<longo+2)return;
    const unsigned char 지움=21,끝=13;
    원격입력넣기(&지움,1);if(longo)원격입력넣기(Komando,longo);원격입력넣기(&끝,1);
    셸시작됨=1;사건->reply=ASSH_CONNECTION_REPLY_SUCCESS;
    if(!명령형){const char *안내="\r\njkoros SSH: shared native console; Ctrl-D disconnects.\r\n";while(*안내)원격출력(*안내++);}
}
void 원격살피기(void) {
    원격화면살피기();
    if(듣는곳<0)return;
    uintptr_t Nun=보드밀리초();
    if(상대<0){if(Nun<재접속시각)return;상대=망연결받기(듣는곳);if(상대<0)return;
        접속시각=Nun;assh_status_t eraro=assh_session_create(Kunteksto,&접속);
        if(eraro){접속=0;진단("SSH session error ",eraro);연결닫기();return;}}
    if((!인증됨&&Nun-접속시각>30000)||닫을예정==2||(닫을예정&&Nun>=닫는시각)){연결닫기();return;}
    if(통로&&셸시작됨&&!닫을예정) {
        if(출력수){size_t nombro=sizeof(출력줄)-출력앞;if(nombro>출력수)nombro=출력수;if(nombro>2048)nombro=2048;
            assh_status_t eraro=assh_channel_data(통로,출력줄+출력앞,&nombro);
            if(!eraro){출력앞=(출력앞+nombro)%sizeof(출력줄);출력수-=nombro;}
            else if(eraro!=ASSH_NO_DATA){연결닫기();return;}
        }
        if(끝상태>=0&&!출력수){unsigned char Stato[4];assh_store_u32(Stato,(uint32_t)끝상태);
            if(assh_request(접속,통로,"exit-status",11,Stato,4,0)||assh_channel_eof(통로)||assh_channel_close(통로)) {연결닫기();return;}
            닫을예정=1;닫는시각=Nun+3000;
        }
    }
    for(unsigned 차례=0;차례<16;차례++) {
        struct assh_event_s 사건;
        if(!assh_event_get(접속,&사건,Nun/1000)){연결닫기();return;}
        assh_status_t eraro=ASSH_OK;int 쉬기=0,끊기=0;
        switch(사건.id) {
        case ASSH_EVENT_READ: {
            int nombro=통신읽기(상대,사건.transport.read.buf.data,사건.transport.read.buf.size);
            if(nombro>0)사건.transport.read.transferred=nombro;
            else if(nombro==-11)쉬기=1;else 끊기=1;
            break;
        }
        case ASSH_EVENT_WRITE: {
            int nombro=통신쓰기(상대,사건.transport.write.buf.data,사건.transport.write.buf.size);
            if(nombro>0)사건.transport.write.transferred=nombro;
            else if(nombro==-11)쉬기=1;else 끊기=1;
            break;
        }
        case ASSH_EVENT_USERAUTH_SERVER_METHODS:
            사건.userauth_server.methods.methods=ASSH_USERAUTH_METHOD_PASSWORD;
            if(사건.userauth_server.methods.retries>3)사건.userauth_server.methods.retries=3;
            break;
        case ASSH_EVENT_USERAUTH_SERVER_PASSWORD: {
            struct assh_event_userauth_server_password_s *datumo=&사건.userauth_server.password;
            if(같은말(&datumo->username,"user")&&datumo->password.size<=256&&!datumo->new_password.size) {
                unsigned char Resumo[32];원격요약(datumo->password.data,datumo->password.size,Resumo);
                unsigned diferenco=0;for(unsigned 순번=0;순번<32;순번++)diferenco|=Resumo[순번]^셸암호요약[순번];memset(Resumo,0,32);
                if(!diferenco)datumo->result=ASSH_SERVER_PWSTATUS_SUCCESS;
            }break;
        }
        case ASSH_EVENT_USERAUTH_SERVER_SUCCESS: 인증됨=1;break;
        case ASSH_EVENT_CHANNEL_OPEN: {
            struct assh_event_channel_open_s *datumo=&사건.connection.channel_open;
            if(인증됨&&!통로&&셸대기중&&같은말(&datumo->type,"session")&&!datumo->rq_data.size) {
                datumo->reply=ASSH_CONNECTION_REPLY_SUCCESS;datumo->pkt_size=4096;
                datumo->win_size=-1;통로=datumo->ch;
            }break;
        }
        case ASSH_EVENT_REQUEST: 요청처리(&사건.connection.request);break;
        case ASSH_EVENT_CHANNEL_DATA: {
            struct assh_event_channel_data_s *datumo=&사건.connection.channel_data;
            if(!셸시작됨||datumo->ch!=통로||datumo->ext){끊기=1;break;}
            unsigned nombro=datumo->data.size;if(nombro>sizeof(Eniga_linio)-입력수)nombro=sizeof(Eniga_linio)-입력수;
            for(unsigned 순번=0;순번<nombro;순번++)if(datumo->data.data[순번]==4){끝상태=0;nombro=순번;datumo->transferred=datumo->data.size;break;}
            원격입력넣기(datumo->data.data,nombro);if(!datumo->transferred)datumo->transferred=nombro;
            if(!nombro&&끝상태<0)쉬기=1;
            break;
        }
        case ASSH_EVENT_CHANNEL_EOF: break; /* stdin EOF does not close stdout. */
        case ASSH_EVENT_CHANNEL_CLOSE:
        case ASSH_EVENT_CHANNEL_ABORT: 통로=0;셸시작됨=0;닫을예정=1;닫는시각=Nun+1000;break;
        case ASSH_EVENT_SESSION_ERROR: 인증됨=셸시작됨=0;진단("SSH error ",사건.session.error.code);끊기=1;break;
        case ASSH_EVENT_DISCONNECT: 끊기=1;break;
        default: break;
        }
        assh_event_done(접속,&사건,eraro);
        if(끊기){연결닫기();return;}if(쉬기)return;
    }
}
