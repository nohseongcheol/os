/* COSL: native console adapter. SSH protocol/crypto is provided by LGPL libassh.
 * No POSIX process, filesystem or socket helpers from libassh are linked.
 */
#include "원격.h"
#include "암호기반.h"
#include "کارن_پېژنيال.h"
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
static struct assh_context_s *문맥;
static struct assh_session_s *پيوستون_e05f319b;
static struct assh_channel_s *چینل_ننوت;
static int 듣는곳=-1,جوړه_ارزښت=-1,인증됨,셸시작됨,명령형,پاى_انکړ=-1,닫을예정,پيلون_تېروتنه,셸대기중;
static uintptr_t 접속시각,재접속시각,닫는시각;
static unsigned char 입력줄[8192],출력줄[65536];
static unsigned 입력앞,입력수,출력앞,출력수,이전출력;
static void 진단(const char *말,unsigned ارزښت) {
    while(*말)보드글자쓰기(*말++);
    char 숫자[12];unsigned 수=0;do{숫자[수++]='0'+ارزښت%10;ارزښت/=10;}while(ارزښت);
    while(수)보드글자쓰기(숫자[--수]);보드글자쓰기(10);
}
static assh_status_t 기억마련(void *اومتوک,void **پته,size_t کچ,enum assh_alloc_type_e 종류) {
    (void)اومتوک;(void)종류;
    if(!کچ){원격해제(*پته);*پته=0;return ASSH_OK;}
    void *새주소=원격재할당(*پته,کچ);
    if(!새주소)return ASSH_ERR_MEM;*پته=새주소;return ASSH_OK;
}
static assh_status_t 난수준비(struct assh_context_s *اومتوک,const struct assh_buffer_s *씨앗) {
    (void)اومتوک;(void)씨앗;unsigned char 시험[32];int نتيجه=원격난수(시험,sizeof(시험));memset(시험,0,sizeof(시험));
    return نتيجه?ASSH_ERR_CRYPTO:ASSH_OK;
}
static assh_status_t 난수받기(struct assh_context_s *اومتوک,uint8_t *نتيجه,size_t اوږدوالى_ارزښت,uint_fast8_t 종류) {
    (void)اومتوک;(void)종류;if(اوږدوالى_ارزښت>65536)return ASSH_ERR_CRYPTO;
    return 원격난수(نتيجه,اوږدوالى_ارزښت)?ASSH_ERR_CRYPTO:ASSH_OK;
}
static void 난수끝(struct assh_context_s *اومتوک){(void)اومتوک;}
static const struct assh_prng_s 난수기={난수준비,난수받기,난수끝};
static void بندول_پيوستون(void) {
    인증됨=셸시작됨=0;چینل_ننوت=0;
    if(پيوستون_e05f319b)assh_session_release(پيوستون_e05f319b);پيوستون_e05f319b=0;
    if(جوړه_ارزښت>=0)بندول_جال(جوړه_ارزښت);جوړه_ارزښت=-1;명령형=0;پاى_انکړ=-1;닫을예정=0;
    입력앞=입력수=출력앞=출력수=이전출력=0;재접속시각=보드밀리초()+250;
}
int 원격입력넣기(const unsigned char *اومتوک,unsigned 수) {
    if(수>sizeof(입력줄)-입력수)return -11;
    for(unsigned 순번=0;순번<수;순번++)입력줄[(입력앞+입력수++)%sizeof(입력줄)]=اومتوک[순번];return 수;
}
int 원격입력(void) {
    if(!입력수)return -1;int لوښه_ارزښت=입력줄[입력앞];입력앞=(입력앞+1)%sizeof(입력줄);입력수--;return لوښه_ارزښت;
}
void 원격출력(unsigned char لوښه_ارزښت) {
    if(!셸시작됨||닫을예정)return;
    unsigned 덧붙임=لوښه_ارزښت==10&&이전출력!=13;
    if(출력수+1+덧붙임>sizeof(출력줄)){닫을예정=2;return;}
    if(덧붙임)출력줄[(출력앞+출력수++)%sizeof(출력줄)]=13;
    출력줄[(출력앞+출력수++)%sizeof(출력줄)]=لوښه_ارزښت;이전출력=لوښه_ارزښت;
}
uintptr_t 보드원격명령끝(uintptr_t انکړ_ارزښت){if(셸시작됨&&명령형)پاى_انکړ=(int)انکړ_ارزښت;return 0;}
uintptr_t 보드원격대기(uintptr_t انکړ_ارزښت){셸대기중=انکړ_ارزښت!=0;return 0;}
static int 셸준비(void) {
    if(듣는곳>=0)return 0;
    if(!문맥){
        assh_status_t تېروتنه=assh_context_create(&문맥,ASSH_SERVER,기억마련,0,&난수기,0);
        if(تېروتنه)return -5;
        /* Explicit allowlist: no CBC, chacha20-poly1305, SHA1 MAC or compression.
         * Classic AES-CTR + HMAC-SHA256 avoids the affected Terrapin modes.
         */
        const struct assh_algo_s *방식[]={
            &assh_kex_builtin_sha2_nistp256.algo_wk.algo,
            &assh_sign_builtin_nistp256.algo_wk.algo,
            &assh_cipher_builtin_aes128_ctr.algo,
            &assh_mac_builtin_sha256.algo,&assh_compress_none.algo,0};
        تېروتنه=assh_algo_register(문맥,ASSH_SAFETY_WEAK,방식);
        if(!تېروتنه)تېروتنه=assh_service_register_va(문맥,&assh_service_userauth_server,&assh_service_connection,NULL);
        const uint8_t *열쇠=وزله_کيلي;
        if(!تېروتنه)تېروتنه=assh_key_load(문맥,assh_context_keys(문맥),&assh_key_builtin_ecdsa_nist,
            ASSH_ALGO_SIGN,ASSH_KEY_FMT_PV_PEM_ASN1,&열쇠,sizeof(وزله_کيلي));
        if(تېروتنه){진단("SSH init error ",تېروتنه);assh_context_release(문맥);문맥=0;return -5;}
    }
    int درشل_ارزښت=통신끝점만들기(1);if(درشل_ارزښت<0)return درشل_ارزښت;통신주소재사용(درشل_ارزښت);
    int نتيجه=망주소묶기(درشل_ارزښت,0,22);if(!نتيجه)نتيجه=연결기다리기(درشل_ارزښت);
    if(نتيجه<0){بندول_جال(درشل_ارزښت);return نتيجه;}듣는곳=درشل_ارزښت;return 0;
}
uintptr_t 보드원격제어(uintptr_t 종류,uintptr_t چار) {
    if(종류==1)return(uint32_t)원격화면제어(چار);
    if(چار==0){بندول_پيوستون();if(듣는곳>=0)بندول_جال(듣는곳);듣는곳=-1;return 0;}
    if(چار==1){پيلون_تېروتنه=셸준비();return(uint32_t)پيلون_تېروتنه;}
    return(uint32_t)(듣는곳>=0?1:پيلون_تېروتنه);
}
void 원격준비(void){پيلون_تېروتنه=셸준비();원격화면제어(1);}
static int 같은말(const struct assh_cbuffer_s *اومتوک,const char *말) {
    size_t اوږدوالى_ارزښت=strlen(말);return اومتوک->size==اوږدوالى_ارزښت&&!memcmp(اومتوک->data,말,اوږدوالى_ارزښت);
}
static int 터미널요청(const struct assh_cbuffer_s *اومتوک) {
    if(اومتوک->size<24)return 0;
    const unsigned char *자료위치=اومتوک->data;unsigned اوږدوالى_ارزښت=assh_load_u32(자료위치);
    if(اوږدوالى_ارزښت>128||اومتوک->size<اوږدوالى_ارزښت+24)return 0;
    unsigned اکر_ارزښت=assh_load_u32(자료위치+4+اوږدوالى_ارزښت+16);
    return اکر_ارزښت<=2048&&اومتوک->size==اوږدوالى_ارزښت+24+اکر_ارزښت;
}
static void 요청처리(struct assh_event_request_s *پېښه) {
    if(!인증됨||پېښه->ch!=چینل_ننوت||!چینل_ننوت)return;
    if(같은말(&پېښه->type,"pty-req")) {
        if(!셸시작됨&&터미널요청(&پېښه->rq_data))پېښه->reply=ASSH_CONNECTION_REPLY_SUCCESS;
        return;
    }
    if(같은말(&پېښه->type,"window-change")) {
        if(셸시작됨&&پېښه->rq_data.size==16)پېښه->reply=ASSH_CONNECTION_REPLY_SUCCESS;
        return;
    }
    if(셸시작됨||!셸대기중)return;
    const unsigned char *بولۍ=0;unsigned اوږدوالى_ارزښت=0;
    if(같은말(&پېښه->type,"exec")) {
        if(پېښه->rq_data.size<4)return;
        اوږدوالى_ارزښت=assh_load_u32(پېښه->rq_data.data);
        if(!اوږدوالى_ارزښت||اوږدوالى_ارزښت>2048||پېښه->rq_data.size!=اوږدوالى_ارزښت+4)return;
        بولۍ=پېښه->rq_data.data+4;
        for(unsigned 순번=0;순번<اوږدوالى_ارزښت;순번++)if(!بولۍ[순번])return;
        명령형=1;
    }else if(!같은말(&پېښه->type,"shell")||پېښه->rq_data.size)return;
    if(sizeof(입력줄)-입력수<اوږدوالى_ارزښت+2)return;
    const unsigned char 지움=21,끝=13;
    원격입력넣기(&지움,1);if(اوږدوالى_ارزښت)원격입력넣기(بولۍ,اوږدوالى_ارزښت);원격입력넣기(&끝,1);
    셸시작됨=1;پېښه->reply=ASSH_CONNECTION_REPLY_SUCCESS;
    if(!명령형){const char *ماولوله_eb81d7d9="\r\njkoros SSH: shared native console; Ctrl-D disconnects.\r\n";while(*ماولوله_eb81d7d9)원격출력(*ماولوله_eb81d7d9++);}
}
void 원격살피기(void) {
    원격화면살피기();
    if(듣는곳<0)return;
    uintptr_t اوس=보드밀리초();
    if(جوړه_ارزښت<0){if(اوس<재접속시각)return;جوړه_ارزښت=망연결받기(듣는곳);if(جوړه_ارزښت<0)return;
        접속시각=اوس;assh_status_t تېروتنه=assh_session_create(문맥,&پيوستون_e05f319b);
        if(تېروتنه){پيوستون_e05f319b=0;진단("SSH session error ",تېروتنه);بندول_پيوستون();return;}}
    if((!인증됨&&اوس-접속시각>30000)||닫을예정==2||(닫을예정&&اوس>=닫는시각)){بندول_پيوستون();return;}
    if(چینل_ننوت&&셸시작됨&&!닫을예정) {
        if(출력수){size_t 수=sizeof(출력줄)-출력앞;if(수>출력수)수=출력수;if(수>2048)수=2048;
            assh_status_t تېروتنه=assh_channel_data(چینل_ننوت,출력줄+출력앞,&수);
            if(!تېروتنه){출력앞=(출력앞+수)%sizeof(출력줄);출력수-=수;}
            else if(تېروتنه!=ASSH_NO_DATA){بندول_پيوستون();return;}
        }
        if(پاى_انکړ>=0&&!출력수){unsigned char انکړ_ارزښت[4];assh_store_u32(انکړ_ارزښت,(uint32_t)پاى_انکړ);
            if(assh_request(پيوستون_e05f319b,چینل_ننوت,"exit-status",11,انکړ_ارزښت,4,0)||assh_channel_eof(چینل_ننوت)||assh_channel_close(چینل_ننوت)) {بندول_پيوستون();return;}
            닫을예정=1;닫는시각=اوس+3000;
        }
    }
    for(unsigned 차례=0;차례<16;차례++) {
        struct assh_event_s پېښه;
        if(!assh_event_get(پيوستون_e05f319b,&پېښه,اوس/1000)){بندول_پيوستون();return;}
        assh_status_t تېروتنه=ASSH_OK;int 쉬기=0,끊기=0;
        switch(پېښه.id) {
        case ASSH_EVENT_READ: {
            int 수=통신읽기(جوړه_ارزښت,پېښه.transport.read.buf.data,پېښه.transport.read.buf.size);
            if(수>0)پېښه.transport.read.transferred=수;
            else if(수==-11)쉬기=1;else 끊기=1;
            break;
        }
        case ASSH_EVENT_WRITE: {
            int 수=통신쓰기(جوړه_ارزښت,پېښه.transport.write.buf.data,پېښه.transport.write.buf.size);
            if(수>0)پېښه.transport.write.transferred=수;
            else if(수==-11)쉬기=1;else 끊기=1;
            break;
        }
        case ASSH_EVENT_USERAUTH_SERVER_METHODS:
            پېښه.userauth_server.methods.methods=ASSH_USERAUTH_METHOD_PASSWORD;
            if(پېښه.userauth_server.methods.retries>3)پېښه.userauth_server.methods.retries=3;
            break;
        case ASSH_EVENT_USERAUTH_SERVER_PASSWORD: {
            struct assh_event_userauth_server_password_s *اومتوک=&پېښه.userauth_server.password;
            if(같은말(&اومتوک->username,"user")&&اومتوک->password.size<=256&&!اومتوک->new_password.size) {
                unsigned char 요약[32];원격요약(اومتوک->password.data,اومتوک->password.size,요약);
                unsigned 차이=0;for(unsigned 순번=0;순번<32;순번++)차이|=요약[순번]^셸암호요약[순번];memset(요약,0,32);
                if(!차이)اومتوک->result=ASSH_SERVER_PWSTATUS_SUCCESS;
            }break;
        }
        case ASSH_EVENT_USERAUTH_SERVER_SUCCESS: 인증됨=1;break;
        case ASSH_EVENT_CHANNEL_OPEN: {
            struct assh_event_channel_open_s *اومتوک=&پېښه.connection.channel_open;
            if(인증됨&&!چینل_ننوت&&셸대기중&&같은말(&اومتوک->type,"session")&&!اومتوک->rq_data.size) {
                اومتوک->reply=ASSH_CONNECTION_REPLY_SUCCESS;اومتوک->pkt_size=4096;
                اومتوک->win_size=-1;چینل_ننوت=اومتوک->ch;
            }break;
        }
        case ASSH_EVENT_REQUEST: 요청처리(&پېښه.connection.request);break;
        case ASSH_EVENT_CHANNEL_DATA: {
            struct assh_event_channel_data_s *اومتوک=&پېښه.connection.channel_data;
            if(!셸시작됨||اومتوک->ch!=چینل_ننوت||اومتوک->ext){끊기=1;break;}
            unsigned 수=اومتوک->data.size;if(수>sizeof(입력줄)-입력수)수=sizeof(입력줄)-입력수;
            for(unsigned 순번=0;순번<수;순번++)if(اومتوک->data.data[순번]==4){پاى_انکړ=0;수=순번;اومتوک->transferred=اومتوک->data.size;break;}
            원격입력넣기(اومتوک->data.data,수);if(!اومتوک->transferred)اومتوک->transferred=수;
            if(!수&&پاى_انکړ<0)쉬기=1;
            break;
        }
        case ASSH_EVENT_CHANNEL_EOF: break; /* stdin EOF does not close stdout. */
        case ASSH_EVENT_CHANNEL_CLOSE:
        case ASSH_EVENT_CHANNEL_ABORT: چینل_ننوت=0;셸시작됨=0;닫을예정=1;닫는시각=اوس+1000;break;
        case ASSH_EVENT_SESSION_ERROR: 인증됨=셸시작됨=0;진단("SSH error ",پېښه.session.error.code);끊기=1;break;
        case ASSH_EVENT_DISCONNECT: 끊기=1;break;
        default: break;
        }
        assh_event_done(پيوستون_e05f319b,&پېښه,تېروتنه);
        if(끊기){بندول_پيوستون();return;}if(쉬기)return;
    }
}
