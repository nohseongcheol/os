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
static struct assh_context_s *Contèxte;
static struct assh_session_s *접속;
static struct assh_channel_s *통로;
static int 듣는곳=-1,상대=-1,인증됨,셸시작됨,명령형,끝상태=-1,닫을예정,시작오류,셸대기중;
static uintptr_t 접속시각,재접속시각,닫는시각;
static unsigned char Linha_de_picada[8192],출력줄[65536];
static unsigned 입력앞,입력수,출력앞,출력수,이전출력;
static void 진단(const char *말,unsigned Valor) {
    while(*말)보드글자쓰기(*말++);
    char 숫자[12];unsigned 수=0;do{숫자[수++]='0'+Valor%10;Valor/=10;}while(Valor);
    while(수)보드글자쓰기(숫자[--수]);보드글자쓰기(10);
}
static assh_status_t 기억마련(void *자료,void **Adreça,size_t Talha,enum assh_alloc_type_e 종류) {
    (void)자료;(void)종류;
    if(!Talha){원격해제(*Adreça);*Adreça=0;return ASSH_OK;}
    void *새주소=원격재할당(*Adreça,Talha);
    if(!새주소)return ASSH_ERR_MEM;*Adreça=새주소;return ASSH_OK;
}
static assh_status_t 난수준비(struct assh_context_s *자료,const struct assh_buffer_s *씨앗) {
    (void)자료;(void)씨앗;unsigned char 시험[32];int resultat=원격난수(시험,sizeof(시험));memset(시험,0,sizeof(시험));
    return resultat?ASSH_ERR_CRYPTO:ASSH_OK;
}
static assh_status_t 난수받기(struct assh_context_s *자료,uint8_t *resultat,size_t longor,uint_fast8_t 종류) {
    (void)자료;(void)종류;if(longor>65536)return ASSH_ERR_CRYPTO;
    return 원격난수(resultat,longor)?ASSH_ERR_CRYPTO:ASSH_OK;
}
static void 난수끝(struct assh_context_s *자료){(void)자료;}
static const struct assh_prng_s 난수기={난수준비,난수받기,난수끝};
static void 연결닫기(void) {
    인증됨=셸시작됨=0;통로=0;
    if(접속)assh_session_release(접속);접속=0;
    if(상대>=0)통신닫기(상대);상대=-1;명령형=0;끝상태=-1;닫을예정=0;
    입력앞=입력수=출력앞=출력수=이전출력=0;재접속시각=보드밀리초()+250;
}
int 원격입력넣기(const unsigned char *자료,unsigned 수) {
    if(수>sizeof(Linha_de_picada)-입력수)return -11;
    for(unsigned 순번=0;순번<수;순번++)Linha_de_picada[(입력앞+입력수++)%sizeof(Linha_de_picada)]=자료[순번];return 수;
}
int 원격입력(void) {
    if(!입력수)return -1;int Caractèr=Linha_de_picada[입력앞];입력앞=(입력앞+1)%sizeof(Linha_de_picada);입력수--;return Caractèr;
}
void 원격출력(unsigned char Caractèr) {
    if(!셸시작됨||닫을예정)return;
    unsigned 덧붙임=Caractèr==10&&이전출력!=13;
    if(출력수+1+덧붙임>sizeof(출력줄)){닫을예정=2;return;}
    if(덧붙임)출력줄[(출력앞+출력수++)%sizeof(출력줄)]=13;
    출력줄[(출력앞+출력수++)%sizeof(출력줄)]=Caractèr;이전출력=Caractèr;
}
uintptr_t 보드원격명령끝(uintptr_t Estat){if(셸시작됨&&명령형)끝상태=(int)Estat;return 0;}
uintptr_t 보드원격대기(uintptr_t Estat){셸대기중=Estat!=0;return 0;}
static int 셸준비(void) {
    if(듣는곳>=0)return 0;
    if(!Contèxte){
        assh_status_t ERROR=assh_context_create(&Contèxte,ASSH_SERVER,기억마련,0,&난수기,0);
        if(ERROR)return -5;
        /* Explicit allowlist: no CBC, chacha20-poly1305, SHA1 MAC or compression.
         * Classic AES-CTR + HMAC-SHA256 avoids the affected Terrapin modes.
         */
        const struct assh_algo_s *방식[]={
            &assh_kex_builtin_sha2_nistp256.algo_wk.algo,
            &assh_sign_builtin_nistp256.algo_wk.algo,
            &assh_cipher_builtin_aes128_ctr.algo,
            &assh_mac_builtin_sha256.algo,&assh_compress_none.algo,0};
        ERROR=assh_algo_register(Contèxte,ASSH_SAFETY_WEAK,방식);
        if(!ERROR)ERROR=assh_service_register_va(Contèxte,&assh_service_userauth_server,&assh_service_connection,NULL);
        const uint8_t *열쇠=장치열쇠;
        if(!ERROR)ERROR=assh_key_load(Contèxte,assh_context_keys(Contèxte),&assh_key_builtin_ecdsa_nist,
            ASSH_ALGO_SIGN,ASSH_KEY_FMT_PV_PEM_ASN1,&열쇠,sizeof(장치열쇠));
        if(ERROR){진단("SSH init error ",ERROR);assh_context_release(Contèxte);Contèxte=0;return -5;}
    }
    int 창구=통신끝점만들기(1);if(창구<0)return 창구;통신주소재사용(창구);
    int resultat=망주소묶기(창구,0,22);if(!resultat)resultat=연결기다리기(창구);
    if(resultat<0){통신닫기(창구);return resultat;}듣는곳=창구;return 0;
}
uintptr_t 보드원격제어(uintptr_t 종류,uintptr_t Accion) {
    if(종류==1)return(uint32_t)원격화면제어(Accion);
    if(Accion==0){연결닫기();if(듣는곳>=0)통신닫기(듣는곳);듣는곳=-1;return 0;}
    if(Accion==1){시작오류=셸준비();return(uint32_t)시작오류;}
    return(uint32_t)(듣는곳>=0?1:시작오류);
}
void 원격준비(void){시작오류=셸준비();원격화면제어(1);}
static int 같은말(const struct assh_cbuffer_s *자료,const char *말) {
    size_t longor=strlen(말);return 자료->size==longor&&!memcmp(자료->data,말,longor);
}
static int 터미널요청(const struct assh_cbuffer_s *자료) {
    if(자료->size<24)return 0;
    const unsigned char *자료위치=자료->data;unsigned longor=assh_load_u32(자료위치);
    if(longor>128||자료->size<longor+24)return 0;
    unsigned Mòde=assh_load_u32(자료위치+4+longor+16);
    return Mòde<=2048&&자료->size==longor+24+Mòde;
}
static void 요청처리(struct assh_event_request_s *Eveniment) {
    if(!인증됨||Eveniment->ch!=통로||!통로)return;
    if(같은말(&Eveniment->type,"pty-req")) {
        if(!셸시작됨&&터미널요청(&Eveniment->rq_data))Eveniment->reply=ASSH_CONNECTION_REPLY_SUCCESS;
        return;
    }
    if(같은말(&Eveniment->type,"window-change")) {
        if(셸시작됨&&Eveniment->rq_data.size==16)Eveniment->reply=ASSH_CONNECTION_REPLY_SUCCESS;
        return;
    }
    if(셸시작됨||!셸대기중)return;
    const unsigned char *Comanda=0;unsigned longor=0;
    if(같은말(&Eveniment->type,"exec")) {
        if(Eveniment->rq_data.size<4)return;
        longor=assh_load_u32(Eveniment->rq_data.data);
        if(!longor||longor>2048||Eveniment->rq_data.size!=longor+4)return;
        Comanda=Eveniment->rq_data.data+4;
        for(unsigned 순번=0;순번<longor;순번++)if(!Comanda[순번])return;
        명령형=1;
    }else if(!같은말(&Eveniment->type,"shell")||Eveniment->rq_data.size)return;
    if(sizeof(Linha_de_picada)-입력수<longor+2)return;
    const unsigned char 지움=21,끝=13;
    원격입력넣기(&지움,1);if(longor)원격입력넣기(Comanda,longor);원격입력넣기(&끝,1);
    셸시작됨=1;Eveniment->reply=ASSH_CONNECTION_REPLY_SUCCESS;
    if(!명령형){const char *안내="\r\njkoros SSH: shared native console; Ctrl-D disconnects.\r\n";while(*안내)원격출력(*안내++);}
}
void 원격살피기(void) {
    원격화면살피기();
    if(듣는곳<0)return;
    uintptr_t Ara=보드밀리초();
    if(상대<0){if(Ara<재접속시각)return;상대=망연결받기(듣는곳);if(상대<0)return;
        접속시각=Ara;assh_status_t ERROR=assh_session_create(Contèxte,&접속);
        if(ERROR){접속=0;진단("SSH session error ",ERROR);연결닫기();return;}}
    if((!인증됨&&Ara-접속시각>30000)||닫을예정==2||(닫을예정&&Ara>=닫는시각)){연결닫기();return;}
    if(통로&&셸시작됨&&!닫을예정) {
        if(출력수){size_t 수=sizeof(출력줄)-출력앞;if(수>출력수)수=출력수;if(수>2048)수=2048;
            assh_status_t ERROR=assh_channel_data(통로,출력줄+출력앞,&수);
            if(!ERROR){출력앞=(출력앞+수)%sizeof(출력줄);출력수-=수;}
            else if(ERROR!=ASSH_NO_DATA){연결닫기();return;}
        }
        if(끝상태>=0&&!출력수){unsigned char Estat[4];assh_store_u32(Estat,(uint32_t)끝상태);
            if(assh_request(접속,통로,"exit-status",11,Estat,4,0)||assh_channel_eof(통로)||assh_channel_close(통로)) {연결닫기();return;}
            닫을예정=1;닫는시각=Ara+3000;
        }
    }
    for(unsigned 차례=0;차례<16;차례++) {
        struct assh_event_s Eveniment;
        if(!assh_event_get(접속,&Eveniment,Ara/1000)){연결닫기();return;}
        assh_status_t ERROR=ASSH_OK;int 쉬기=0,끊기=0;
        switch(Eveniment.id) {
        case ASSH_EVENT_READ: {
            int 수=통신읽기(상대,Eveniment.transport.read.buf.data,Eveniment.transport.read.buf.size);
            if(수>0)Eveniment.transport.read.transferred=수;
            else if(수==-11)쉬기=1;else 끊기=1;
            break;
        }
        case ASSH_EVENT_WRITE: {
            int 수=통신쓰기(상대,Eveniment.transport.write.buf.data,Eveniment.transport.write.buf.size);
            if(수>0)Eveniment.transport.write.transferred=수;
            else if(수==-11)쉬기=1;else 끊기=1;
            break;
        }
        case ASSH_EVENT_USERAUTH_SERVER_METHODS:
            Eveniment.userauth_server.methods.methods=ASSH_USERAUTH_METHOD_PASSWORD;
            if(Eveniment.userauth_server.methods.retries>3)Eveniment.userauth_server.methods.retries=3;
            break;
        case ASSH_EVENT_USERAUTH_SERVER_PASSWORD: {
            struct assh_event_userauth_server_password_s *자료=&Eveniment.userauth_server.password;
            if(같은말(&자료->username,"user")&&자료->password.size<=256&&!자료->new_password.size) {
                unsigned char 요약[32];원격요약(자료->password.data,자료->password.size,요약);
                unsigned 차이=0;for(unsigned 순번=0;순번<32;순번++)차이|=요약[순번]^셸암호요약[순번];memset(요약,0,32);
                if(!차이)자료->result=ASSH_SERVER_PWSTATUS_SUCCESS;
            }break;
        }
        case ASSH_EVENT_USERAUTH_SERVER_SUCCESS: 인증됨=1;break;
        case ASSH_EVENT_CHANNEL_OPEN: {
            struct assh_event_channel_open_s *자료=&Eveniment.connection.channel_open;
            if(인증됨&&!통로&&셸대기중&&같은말(&자료->type,"session")&&!자료->rq_data.size) {
                자료->reply=ASSH_CONNECTION_REPLY_SUCCESS;자료->pkt_size=4096;
                자료->win_size=-1;통로=자료->ch;
            }break;
        }
        case ASSH_EVENT_REQUEST: 요청처리(&Eveniment.connection.request);break;
        case ASSH_EVENT_CHANNEL_DATA: {
            struct assh_event_channel_data_s *자료=&Eveniment.connection.channel_data;
            if(!셸시작됨||자료->ch!=통로||자료->ext){끊기=1;break;}
            unsigned 수=자료->data.size;if(수>sizeof(Linha_de_picada)-입력수)수=sizeof(Linha_de_picada)-입력수;
            for(unsigned 순번=0;순번<수;순번++)if(자료->data.data[순번]==4){끝상태=0;수=순번;자료->transferred=자료->data.size;break;}
            원격입력넣기(자료->data.data,수);if(!자료->transferred)자료->transferred=수;
            if(!수&&끝상태<0)쉬기=1;
            break;
        }
        case ASSH_EVENT_CHANNEL_EOF: break; /* stdin EOF does not close stdout. */
        case ASSH_EVENT_CHANNEL_CLOSE:
        case ASSH_EVENT_CHANNEL_ABORT: 통로=0;셸시작됨=0;닫을예정=1;닫는시각=Ara+1000;break;
        case ASSH_EVENT_SESSION_ERROR: 인증됨=셸시작됨=0;진단("SSH error ",Eveniment.session.error.code);끊기=1;break;
        case ASSH_EVENT_DISCONNECT: 끊기=1;break;
        default: break;
        }
        assh_event_done(접속,&Eveniment,ERROR);
        if(끊기){연결닫기();return;}if(쉬기)return;
    }
}
