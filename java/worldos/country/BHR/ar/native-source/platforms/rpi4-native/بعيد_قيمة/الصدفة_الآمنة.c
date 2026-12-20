/* COSL: native console adapter. SSH protocol/crypto is provided by LGPL libassh.
 * No POSIX process, filesystem or socket helpers from libassh are linked.
 */
#include "بعيد_قيمة.h"
#include "تشفير_دعم.h"
#include "يحلل.h"
#include "../شبكة_رمز/شبكة_رمز.h"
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
extern uintptr_t ملي_ثانية_اللوحة(void);
extern uintptr_t كتابة_محرف_على_اللوحة(uintptr_t);
static struct assh_context_s *سياق_قيمة;
static struct assh_session_s *صديق_e05f319b;
static struct assh_channel_s *قناة_إدخال;
static int استماع_المشارك=-1,نظير_قيمة=-1,تم_التحقق_من_الهوية,بدأ_مفسر_الأوامر,أمر_نوع,إنهاء_مكالمة_حالة=-1,سيغلق,بدء_التشغيل_خطأ,انتظار_الصدفة;
static uintptr_t صديق_وقت,زمن_إعادة_الوصل,إقفال_وقت;
static unsigned char إدخال_خط[8192],الناتج_خط[65536];
static unsigned إدخال_رأس,عدد_المدخلات,الناتج_رأس,عدد_المخرجات,الخرج_السابق;
static void قيمة_تشخيصية(const char *الكلمات_نص,unsigned قيمة) {
    while(*الكلمات_نص)كتابة_محرف_على_اللوحة(*الكلمات_نص++);
    char رقم_قيمة[12];unsigned رقم=0;do{رقم_قيمة[رقم++]='0'+قيمة%10;قيمة/=10;}while(قيمة);
    while(رقم)كتابة_محرف_على_اللوحة(رقم_قيمة[--رقم]);كتابة_محرف_على_اللوحة(10);
}
static assh_status_t إعداد_ذاكرة(void *بيانات,void **عنوان,size_t حجم,enum assh_alloc_type_e قيمة_النوع) {
    (void)بيانات;(void)قيمة_النوع;
    if(!حجم){إصدار_بعيد(*عنوان);*عنوان=0;return ASSH_OK;}
    void *العنوان_الجديد=إعادة_التخصيص_عن_بعد(*عنوان,حجم);
    if(!العنوان_الجديد)return ASSH_ERR_MEM;*عنوان=العنوان_الجديد;return ASSH_OK;
}
static assh_status_t إعداد_عشوائي(struct assh_context_s *بيانات,const struct assh_buffer_s *القيمة_الأولية) {
    (void)بيانات;(void)القيمة_الأولية;unsigned char اختبارات[32];int نتيجة=بعيد_عشوائي(اختبارات,sizeof(اختبارات));memset(اختبارات,0,sizeof(اختبارات));
    return نتيجة?ASSH_ERR_CRYPTO:ASSH_OK;
}
static assh_status_t يقرأ_عشوائي(struct assh_context_s *بيانات,uint8_t *نتيجة,size_t الطُّول,uint_fast8_t قيمة_النوع) {
    (void)بيانات;(void)قيمة_النوع;if(الطُّول>65536)return ASSH_ERR_CRYPTO;
    return بعيد_عشوائي(نتيجة,الطُّول)?ASSH_ERR_CRYPTO:ASSH_OK;
}
static void عشوائي_إنهاء_مكالمة(struct assh_context_s *بيانات){(void)بيانات;}
static const struct assh_prng_s عشوائي_مُنشئ={إعداد_عشوائي,يقرأ_عشوائي,عشوائي_إنهاء_مكالمة};
static void يغلق_صديق(void) {
    تم_التحقق_من_الهوية=بدأ_مفسر_الأوامر=0;قناة_إدخال=0;
    if(صديق_e05f319b)assh_session_release(صديق_e05f319b);صديق_e05f319b=0;
    if(نظير_قيمة>=0)يغلق_شبكة(نظير_قيمة);نظير_قيمة=-1;أمر_نوع=0;إنهاء_مكالمة_حالة=-1;سيغلق=0;
    إدخال_رأس=عدد_المدخلات=الناتج_رأس=عدد_المخرجات=الخرج_السابق=0;زمن_إعادة_الوصل=ملي_ثانية_اللوحة()+250;
}
int موجز_بعيد_إدخال(const unsigned char *بيانات,unsigned رقم) {
    if(رقم>sizeof(إدخال_خط)-عدد_المدخلات)return -11;
    for(unsigned الفهرس_الترتيبي=0;الفهرس_الترتيبي<رقم;الفهرس_الترتيبي++)إدخال_خط[(إدخال_رأس+عدد_المدخلات++)%sizeof(إدخال_خط)]=بيانات[الفهرس_الترتيبي];return رقم;
}
int بعيد_إدخال(void) {
    if(!عدد_المدخلات)return -1;int حرف_قيمة=إدخال_خط[إدخال_رأس];إدخال_رأس=(إدخال_رأس+1)%sizeof(إدخال_خط);عدد_المدخلات--;return حرف_قيمة;
}
void بعيد_الناتج(unsigned char حرف_قيمة) {
    if(!بدأ_مفسر_الأوامر||سيغلق)return;
    unsigned إلحاق_الوضع=حرف_قيمة==10&&الخرج_السابق!=13;
    if(عدد_المخرجات+1+إلحاق_الوضع>sizeof(الناتج_خط)){سيغلق=2;return;}
    if(إلحاق_الوضع)الناتج_خط[(الناتج_رأس+عدد_المخرجات++)%sizeof(الناتج_خط)]=13;
    الناتج_خط[(الناتج_رأس+عدد_المخرجات++)%sizeof(الناتج_خط)]=حرف_قيمة;الخرج_السابق=حرف_قيمة;
}
uintptr_t لوحة_إنهاء_مكالمة_بعيد_أمر(uintptr_t حالة_قيمة){if(بدأ_مفسر_الأوامر&&أمر_نوع)إنهاء_مكالمة_حالة=(int)حالة_قيمة;return 0;}
uintptr_t لوحة_بعيد_انتظر(uintptr_t حالة_قيمة){انتظار_الصدفة=حالة_قيمة!=0;return 0;}
static int تهيئة_الصدفة(void) {
    if(استماع_المشارك>=0)return 0;
    if(!سياق_قيمة){
        assh_status_t خطأ=assh_context_create(&سياق_قيمة,ASSH_SERVER,إعداد_ذاكرة,0,&عشوائي_مُنشئ,0);
        if(خطأ)return -5;
        /* Explicit allowlist: no CBC, chacha20-poly1305, SHA1 MAC or compression.
         * Classic AES-CTR + HMAC-SHA256 avoids the affected Terrapin modes.
         */
        const struct assh_algo_s *أسلوب_الوضع[]={
            &assh_kex_builtin_sha2_nistp256.algo_wk.algo,
            &assh_sign_builtin_nistp256.algo_wk.algo,
            &assh_cipher_builtin_aes128_ctr.algo,
            &assh_mac_builtin_sha256.algo,&assh_compress_none.algo,0};
        خطأ=assh_algo_register(سياق_قيمة,ASSH_SAFETY_WEAK,أسلوب_الوضع);
        if(!خطأ)خطأ=assh_service_register_va(سياق_قيمة,&assh_service_userauth_server,&assh_service_connection,NULL);
        const uint8_t *مادة_المفتاح=جهاز_مفتاح;
        if(!خطأ)خطأ=assh_key_load(سياق_قيمة,assh_context_keys(سياق_قيمة),&assh_key_builtin_ecdsa_nist,
            ASSH_ALGO_SIGN,ASSH_KEY_FMT_PV_PEM_ASN1,&مادة_المفتاح,sizeof(جهاز_مفتاح));
        if(خطأ){قيمة_تشخيصية("SSH init error ",خطأ);assh_context_release(سياق_قيمة);سياق_قيمة=0;return -5;}
    }
    int منفذ_قيمة=فتح_مأخذ_التوصيل_المشارك(1);if(منفذ_قيمة<0)return منفذ_قيمة;إعادة_استعمال_عنوان_المقبس(منفذ_قيمة);
    int نتيجة=صافي_يربط(منفذ_قيمة,0,22);if(!نتيجة)نتيجة=صافي_انصات(منفذ_قيمة);
    if(نتيجة<0){يغلق_شبكة(منفذ_قيمة);return نتيجة;}استماع_المشارك=منفذ_قيمة;return 0;
}
uintptr_t لوحة_تحكم_عن_بعد(uintptr_t قيمة_النوع,uintptr_t إجراء) {
    if(قيمة_النوع==1)return(uint32_t)تحكم_بعيد_يعرض(إجراء);
    if(إجراء==0){يغلق_صديق();if(استماع_المشارك>=0)يغلق_شبكة(استماع_المشارك);استماع_المشارك=-1;return 0;}
    if(إجراء==1){بدء_التشغيل_خطأ=تهيئة_الصدفة();return(uint32_t)بدء_التشغيل_خطأ;}
    return(uint32_t)(استماع_المشارك>=0?1:بدء_التشغيل_خطأ);
}
void إعداد_بعيد(void){بدء_التشغيل_خطأ=تهيئة_الصدفة();تحكم_بعيد_يعرض(1);}
static int الكلمة_المطابقة(const struct assh_cbuffer_s *بيانات,const char *الكلمات_نص) {
    size_t الطُّول=strlen(الكلمات_نص);return بيانات->size==الطُّول&&!memcmp(بيانات->data,الكلمات_نص,الطُّول);
}
static int الوحدة_الطرفية_طلب(const struct assh_cbuffer_s *بيانات) {
    if(بيانات->size<24)return 0;
    const unsigned char *بيانات_منصب=بيانات->data;unsigned الطُّول=assh_load_u32(بيانات_منصب);
    if(الطُّول>128||بيانات->size<الطُّول+24)return 0;
    unsigned الوضع_قيمة=assh_load_u32(بيانات_منصب+4+الطُّول+16);
    return الوضع_قيمة<=2048&&بيانات->size==الطُّول+24+الوضع_قيمة;
}
static void مؤشر_طلب(struct assh_event_request_s *حدث) {
    if(!تم_التحقق_من_الهوية||حدث->ch!=قناة_إدخال||!قناة_إدخال)return;
    if(الكلمة_المطابقة(&حدث->type,"pty-req")) {
        if(!بدأ_مفسر_الأوامر&&الوحدة_الطرفية_طلب(&حدث->rq_data))حدث->reply=ASSH_CONNECTION_REPLY_SUCCESS;
        return;
    }
    if(الكلمة_المطابقة(&حدث->type,"window-change")) {
        if(بدأ_مفسر_الأوامر&&حدث->rq_data.size==16)حدث->reply=ASSH_CONNECTION_REPLY_SUCCESS;
        return;
    }
    if(بدأ_مفسر_الأوامر||!انتظار_الصدفة)return;
    const unsigned char *أمر=0;unsigned الطُّول=0;
    if(الكلمة_المطابقة(&حدث->type,"exec")) {
        if(حدث->rq_data.size<4)return;
        الطُّول=assh_load_u32(حدث->rq_data.data);
        if(!الطُّول||الطُّول>2048||حدث->rq_data.size!=الطُّول+4)return;
        أمر=حدث->rq_data.data+4;
        for(unsigned الفهرس_الترتيبي=0;الفهرس_الترتيبي<الطُّول;الفهرس_الترتيبي++)if(!أمر[الفهرس_الترتيبي])return;
        أمر_نوع=1;
    }else if(!الكلمة_المطابقة(&حدث->type,"shell")||حدث->rq_data.size)return;
    if(sizeof(إدخال_خط)-عدد_المدخلات<الطُّول+2)return;
    const unsigned char القيمة_الممحوة=21,النهاية=13;
    موجز_بعيد_إدخال(&القيمة_الممحوة,1);if(الطُّول)موجز_بعيد_إدخال(أمر,الطُّول);موجز_بعيد_إدخال(&النهاية,1);
    بدأ_مفسر_الأوامر=1;حدث->reply=ASSH_CONNECTION_REPLY_SUCCESS;
    if(!أمر_نوع){const char *دليل_القراءة="\r\njkoros SSH: shared native console; Ctrl-D disconnects.\r\n";while(*دليل_القراءة)بعيد_الناتج(*دليل_القراءة++);}
}
void فحص_الآلة_البعيدة(void) {
    فحص_الشاشة_البعيدة();
    if(استماع_المشارك<0)return;
    uintptr_t الآن_قيمة=ملي_ثانية_اللوحة();
    if(نظير_قيمة<0){if(الآن_قيمة<زمن_إعادة_الوصل)return;نظير_قيمة=صافي_قبول(استماع_المشارك);if(نظير_قيمة<0)return;
        صديق_وقت=الآن_قيمة;assh_status_t خطأ=assh_session_create(سياق_قيمة,&صديق_e05f319b);
        if(خطأ){صديق_e05f319b=0;قيمة_تشخيصية("SSH session error ",خطأ);يغلق_صديق();return;}}
    if((!تم_التحقق_من_الهوية&&الآن_قيمة-صديق_وقت>30000)||سيغلق==2||(سيغلق&&الآن_قيمة>=إقفال_وقت)){يغلق_صديق();return;}
    if(قناة_إدخال&&بدأ_مفسر_الأوامر&&!سيغلق) {
        if(عدد_المخرجات){size_t رقم=sizeof(الناتج_خط)-الناتج_رأس;if(رقم>عدد_المخرجات)رقم=عدد_المخرجات;if(رقم>2048)رقم=2048;
            assh_status_t خطأ=assh_channel_data(قناة_إدخال,الناتج_خط+الناتج_رأس,&رقم);
            if(!خطأ){الناتج_رأس=(الناتج_رأس+رقم)%sizeof(الناتج_خط);عدد_المخرجات-=رقم;}
            else if(خطأ!=ASSH_NO_DATA){يغلق_صديق();return;}
        }
        if(إنهاء_مكالمة_حالة>=0&&!عدد_المخرجات){unsigned char حالة_قيمة[4];assh_store_u32(حالة_قيمة,(uint32_t)إنهاء_مكالمة_حالة);
            if(assh_request(صديق_e05f319b,قناة_إدخال,"exit-status",11,حالة_قيمة,4,0)||assh_channel_eof(قناة_إدخال)||assh_channel_close(قناة_إدخال)) {يغلق_صديق();return;}
            سيغلق=1;إقفال_وقت=الآن_قيمة+3000;
        }
    }
    for(unsigned تسلسل_قيمة=0;تسلسل_قيمة<16;تسلسل_قيمة++) {
        struct assh_event_s حدث;
        if(!assh_event_get(صديق_e05f319b,&حدث,الآن_قيمة/1000)){يغلق_صديق();return;}
        assh_status_t خطأ=ASSH_OK;int استراحة_وجيزة=0,قطع_الاتصال_المشارك=0;
        switch(حدث.id) {
        case ASSH_EVENT_READ: {
            int رقم=صافي_يقرأ(نظير_قيمة,حدث.transport.read.buf.data,حدث.transport.read.buf.size);
            if(رقم>0)حدث.transport.read.transferred=رقم;
            else if(رقم==-11)استراحة_وجيزة=1;else قطع_الاتصال_المشارك=1;
            break;
        }
        case ASSH_EVENT_WRITE: {
            int رقم=صافي_كتابة(نظير_قيمة,حدث.transport.write.buf.data,حدث.transport.write.buf.size);
            if(رقم>0)حدث.transport.write.transferred=رقم;
            else if(رقم==-11)استراحة_وجيزة=1;else قطع_الاتصال_المشارك=1;
            break;
        }
        case ASSH_EVENT_USERAUTH_SERVER_METHODS:
            حدث.userauth_server.methods.methods=ASSH_USERAUTH_METHOD_PASSWORD;
            if(حدث.userauth_server.methods.retries>3)حدث.userauth_server.methods.retries=3;
            break;
        case ASSH_EVENT_USERAUTH_SERVER_PASSWORD: {
            struct assh_event_userauth_server_password_s *بيانات=&حدث.userauth_server.password;
            if(الكلمة_المطابقة(&بيانات->username,"user")&&بيانات->password.size<=256&&!بيانات->new_password.size) {
                unsigned char الملخص_قيمة[32];بعيد_الملخص(بيانات->password.data,بيانات->password.size,الملخص_قيمة);
                unsigned فَرْق=0;for(unsigned الفهرس_الترتيبي=0;الفهرس_الترتيبي<32;الفهرس_الترتيبي++)فَرْق|=الملخص_قيمة[الفهرس_الترتيبي]^بصمة_كلمة_مرور_الصدفة[الفهرس_الترتيبي];memset(الملخص_قيمة,0,32);
                if(!فَرْق)بيانات->result=ASSH_SERVER_PWSTATUS_SUCCESS;
            }break;
        }
        case ASSH_EVENT_USERAUTH_SERVER_SUCCESS: تم_التحقق_من_الهوية=1;break;
        case ASSH_EVENT_CHANNEL_OPEN: {
            struct assh_event_channel_open_s *بيانات=&حدث.connection.channel_open;
            if(تم_التحقق_من_الهوية&&!قناة_إدخال&&انتظار_الصدفة&&الكلمة_المطابقة(&بيانات->type,"session")&&!بيانات->rq_data.size) {
                بيانات->reply=ASSH_CONNECTION_REPLY_SUCCESS;بيانات->pkt_size=4096;
                بيانات->win_size=-1;قناة_إدخال=بيانات->ch;
            }break;
        }
        case ASSH_EVENT_REQUEST: مؤشر_طلب(&حدث.connection.request);break;
        case ASSH_EVENT_CHANNEL_DATA: {
            struct assh_event_channel_data_s *بيانات=&حدث.connection.channel_data;
            if(!بدأ_مفسر_الأوامر||بيانات->ch!=قناة_إدخال||بيانات->ext){قطع_الاتصال_المشارك=1;break;}
            unsigned رقم=بيانات->data.size;if(رقم>sizeof(إدخال_خط)-عدد_المدخلات)رقم=sizeof(إدخال_خط)-عدد_المدخلات;
            for(unsigned الفهرس_الترتيبي=0;الفهرس_الترتيبي<رقم;الفهرس_الترتيبي++)if(بيانات->data.data[الفهرس_الترتيبي]==4){إنهاء_مكالمة_حالة=0;رقم=الفهرس_الترتيبي;بيانات->transferred=بيانات->data.size;break;}
            موجز_بعيد_إدخال(بيانات->data.data,رقم);if(!بيانات->transferred)بيانات->transferred=رقم;
            if(!رقم&&إنهاء_مكالمة_حالة<0)استراحة_وجيزة=1;
            break;
        }
        case ASSH_EVENT_CHANNEL_EOF: break; /* stdin EOF does not close stdout. */
        case ASSH_EVENT_CHANNEL_CLOSE:
        case ASSH_EVENT_CHANNEL_ABORT: قناة_إدخال=0;بدأ_مفسر_الأوامر=0;سيغلق=1;إقفال_وقت=الآن_قيمة+1000;break;
        case ASSH_EVENT_SESSION_ERROR: تم_التحقق_من_الهوية=بدأ_مفسر_الأوامر=0;قيمة_تشخيصية("SSH error ",حدث.session.error.code);قطع_الاتصال_المشارك=1;break;
        case ASSH_EVENT_DISCONNECT: قطع_الاتصال_المشارك=1;break;
        default: break;
        }
        assh_event_done(صديق_e05f319b,&حدث,خطأ);
        if(قطع_الاتصال_المشارك){يغلق_صديق();return;}if(استراحة_وجيزة)return;
    }
}
