// Python -> SVC -> Java RAM files / loopback and external IPv4 UDP / framebuffer.
#include "py/runtime.h"
#include "py/objstr.h"
#include "py/mperrno.h"
#include "استدعاء.h"
#include "واجهة_الشبكة_الثنائية.h"
static intptr_t تم_فحصه(intptr_t نتيجة) { if (نتيجة < 0) mp_raise_OSError(-نتيجة); return نتيجة; }
static const char *مسار_وسيطة(mp_obj_t قيمة) {
    size_t عدد_العناصر; const char *مسار = mp_obj_str_get_data(قيمة, &عدد_العناصر);
    if (!عدد_العناصر || عدد_العناصر > 63) mp_raise_OSError(36 /* ENAMETOOLONG */);
    for (size_t الفهرس_الترتيبي = 0; الفهرس_الترتيبي < عدد_العناصر; الفهرس_الترتيبي++) if (!مسار[الفهرس_الترتيبي]) mp_raise_OSError(MP_EINVAL);
    return مسار;
}
static mp_obj_t يقرأ_ملف(mp_obj_t اسم) {
    intptr_t ملف_مؤشر = تم_فحصه(استدعاء_شفرة_المستخدم(3, (uintptr_t)مسار_وسيطة(اسم), 0, 0, 0, 0, 0));
    // Allocate before opening would need a maximum-sized buffer. Protect fd across allocation failure.
    nlr_buf_t عودة_غير_محلية;
    if (nlr_push(&عودة_غير_محلية) == 0) {
        size_t حجم = تم_فحصه(استدعاء_شفرة_المستخدم(9, ملف_مؤشر, 0, 0, 0, 0, 0));
        vstr_t بيانات; vstr_init_len(&بيانات, حجم);
        intptr_t نتيجة = استدعاء_شفرة_المستخدم(2, ملف_مؤشر, (uintptr_t)بيانات.buf, حجم, 0, 0, 0);
        تم_فحصه(نتيجة); بيانات.len = نتيجة;
        mp_obj_t قيمة = mp_obj_new_bytes_from_vstr(&بيانات);
        nlr_pop(); استدعاء_شفرة_المستخدم(4, ملف_مؤشر, 0, 0, 0, 0, 0); return قيمة;
    }
    استدعاء_شفرة_المستخدم(4, ملف_مؤشر, 0, 0, 0, 0, 0); nlr_jump(عودة_غير_محلية.ret_val);
}
static MP_DEFINE_CONST_FUN_OBJ_1(ملف_قارئ_عنصر, يقرأ_ملف);
static mp_obj_t يقرأ_إدخال_قياسي(mp_obj_t حد_السعة) {
    mp_int_t حجم=mp_obj_get_int(حد_السعة);
    if(حجم<0||حجم>16384) mp_raise_OSError(MP_EINVAL);
    vstr_t بيانات; vstr_init_len(&بيانات,حجم);
    intptr_t عدد_العناصر=استدعاء_شفرة_المستخدم(2,0,(uintptr_t)بيانات.buf,حجم,0,0,0);
    if(عدد_العناصر<0) { vstr_clear(&بيانات); تم_فحصه(عدد_العناصر); }
    بيانات.len=عدد_العناصر; return mp_obj_new_bytes_from_vstr(&بيانات);
}
static MP_DEFINE_CONST_FUN_OBJ_1(إدخال_قياسي_قارئ_عنصر, يقرأ_إدخال_قياسي);
static mp_obj_t كتابة_ملف(mp_obj_t اسم, mp_obj_t محتوى_قيمة) {
    const char *مسار = مسار_وسيطة(اسم);
    mp_buffer_info_t بيانات; mp_get_buffer_raise(محتوى_قيمة, &بيانات, MP_BUFFER_READ);
    if (بيانات.len > 16384) mp_raise_OSError(MP_EFBIG);
    intptr_t ملف_مؤشر = تم_فحصه(استدعاء_شفرة_المستخدم(3, (uintptr_t)مسار, 577, 0, 0, 0, 0));
    intptr_t عدد_المدخلات_المسجلة = استدعاء_شفرة_المستخدم(1, ملف_مؤشر, (uintptr_t)بيانات.buf, بيانات.len, 0, 0, 0);
    استدعاء_شفرة_المستخدم(4, ملف_مؤشر, 0, 0, 0, 0, 0); return mp_obj_new_int(تم_فحصه(عدد_المدخلات_المسجلة));
}
static MP_DEFINE_CONST_FUN_OBJ_2(كائن_كتابة_الملفات, كتابة_ملف);
static mp_obj_t يزيل_ملف(mp_obj_t اسم) { تم_فحصه(استدعاء_شفرة_المستخدم(11, (uintptr_t)مسار_وسيطة(اسم), 0, 0, 0, 0, 0)); return mp_const_none; }
static MP_DEFINE_CONST_FUN_OBJ_1(كائن_حذف_الملفات, يزيل_ملف);
static mp_obj_t الرسام_مستطيل(size_t عدد_العناصر, const mp_obj_t *وسيطة_صفيف) {
    (void)عدد_العناصر; unsigned القيمة_الأولى[5]; for (unsigned الفهرس_الترتيبي = 0; الفهرس_الترتيبي < 5; الفهرس_الترتيبي++) القيمة_الأولى[الفهرس_الترتيبي] = mp_obj_get_int(وسيطة_صفيف[الفهرس_الترتيبي]);
    تم_فحصه(مستطيل_الشاشة(القيمة_الأولى[0], القيمة_الأولى[1], القيمة_الأولى[2], القيمة_الأولى[3], القيمة_الأولى[4])); return mp_const_none;
}
static MP_DEFINE_CONST_FUN_OBJ_VAR_BETWEEN(مستطيل_عنصر, 5, 5, الرسام_مستطيل);
static mp_obj_t قراءة_حجم_الشاشة(void) {
    mp_obj_t حجم[2] = {mp_obj_new_int(تم_فحصه(قراءة_عرض_الشاشة())), mp_obj_new_int(تم_فحصه(قراءة_ارتفاع_الشاشة()))};
    return mp_obj_new_tuple(2, حجم);
}
static MP_DEFINE_CONST_FUN_OBJ_0(كائن_حجم_الشاشة, قراءة_حجم_الشاشة);
static mp_obj_t انتظار_دخل_الشاشة(void) { return mp_obj_new_int(تم_فحصه(انتظار_مفتاح_الشاشة())); }
static MP_DEFINE_CONST_FUN_OBJ_0(كائن_انتظار_الشاشة, انتظار_دخل_الشاشة);
static mp_obj_t ساعة_قيمة(void) { return mp_obj_new_int_from_uint(استدعاء_شفرة_المستخدم(7, 0, 0, 0, 0, 0, 0)); }
static MP_DEFINE_CONST_FUN_OBJ_0(ساعة_عنصر, ساعة_قيمة);
static mp_obj_t بروتوكول_مخطط_بيانات_المستخدم_فتح(mp_obj_t رقم_المنفذ) {
    int بيانات_منصب = mp_obj_get_int(رقم_المنفذ); if (بيانات_منصب < 0 || بيانات_منصب > 65535) mp_raise_OSError(MP_EINVAL);
    intptr_t ملف_مؤشر = تم_فحصه(استدعاء_شفرة_المستخدم(32, AF_INET, SOCK_DGRAM, 0, 0, 0, 0));
    struct pk_sockaddr_in القيمة_الأولى = {0}; القيمة_الأولى.sin_family = AF_INET; القيمة_الأولى.sin_port = pk_htons(بيانات_منصب); القيمة_الأولى.sin_addr.s_addr = 0;
    intptr_t نتيجة = استدعاء_شفرة_المستخدم(33, ملف_مؤشر, (uintptr_t)&القيمة_الأولى, sizeof(القيمة_الأولى), 0, 0, 0);
    if (نتيجة < 0) { استدعاء_شفرة_المستخدم(4, ملف_مؤشر, 0, 0, 0, 0, 0); تم_فحصه(نتيجة); }
    return mp_obj_new_int(ملف_مؤشر);
}
static MP_DEFINE_CONST_FUN_OBJ_1(كائن_فتح_مقبس_UDP, بروتوكول_مخطط_بيانات_المستخدم_فتح);
static mp_obj_t بروتوكول_مخطط_بيانات_المستخدم_يرسل(mp_obj_t ملف_مؤشر, mp_obj_t رقم_المنفذ, mp_obj_t محتوى_قيمة) {
    int بيانات_منصب = mp_obj_get_int(رقم_المنفذ); if (بيانات_منصب < 1 || بيانات_منصب > 65535) mp_raise_OSError(MP_EINVAL);
    mp_buffer_info_t بيانات; mp_get_buffer_raise(محتوى_قيمة, &بيانات, MP_BUFFER_READ);
    struct pk_sockaddr_in القيمة_الأولى = {0}; القيمة_الأولى.sin_family = AF_INET; القيمة_الأولى.sin_port = pk_htons(بيانات_منصب); القيمة_الأولى.sin_addr.s_addr = pk_htonl(0x7f000001);
    return mp_obj_new_int(تم_فحصه(استدعاء_شفرة_المستخدم(34, mp_obj_get_int(ملف_مؤشر), (uintptr_t)بيانات.buf, بيانات.len, 0, (uintptr_t)&القيمة_الأولى, sizeof(القيمة_الأولى))));
}
static MP_DEFINE_CONST_FUN_OBJ_3(كائن_إرسال_UDP, بروتوكول_مخطط_بيانات_المستخدم_يرسل);
static uint32_t يقرأ_عنوان_الإنترنت(mp_obj_t قيمة) {
    size_t الطُّول; const char *نص=mp_obj_str_get_data(قيمة,&الطُّول);
    unsigned حديث_منصب=0; uint32_t عنوان=0;
    for(unsigned قيمة_الجزء_الفرعي=0;قيمة_الجزء_الفرعي<4;قيمة_الجزء_الفرعي++) {
        unsigned قيمة=0,عدد_الأرقام=0;
        while(حديث_منصب<الطُّول&&نص[حديث_منصب]>='0'&&نص[حديث_منصب]<='9') {
            قيمة=قيمة*10+نص[حديث_منصب++]-'0'; if(++عدد_الأرقام>3||قيمة>255)mp_raise_OSError(MP_EINVAL);
        }
        if(!عدد_الأرقام)mp_raise_OSError(MP_EINVAL);
        عنوان=عنوان<<8|قيمة;
        if(قيمة_الجزء_الفرعي<3&&(حديث_منصب>=الطُّول||نص[حديث_منصب++]!='.'))mp_raise_OSError(MP_EINVAL);
    }
    if(حديث_منصب!=الطُّول)mp_raise_OSError(MP_EINVAL);
    return عنوان;
}
static mp_obj_t إرسال_UDP_إلى(size_t عدد_المدخلات_المسجلة, const mp_obj_t *وسيطة_صفيف) {
    (void)عدد_المدخلات_المسجلة; uint32_t عنوان=يقرأ_عنوان_الإنترنت(وسيطة_صفيف[1]);
    int رقم_المنفذ=mp_obj_get_int(وسيطة_صفيف[2]);if(رقم_المنفذ<1||رقم_المنفذ>65535)mp_raise_OSError(MP_EINVAL);
    mp_buffer_info_t بيانات;mp_get_buffer_raise(وسيطة_صفيف[3],&بيانات,MP_BUFFER_READ);
    struct pk_sockaddr_in الهدف={0};الهدف.sin_family=AF_INET;الهدف.sin_port=pk_htons(رقم_المنفذ);الهدف.sin_addr.s_addr=pk_htonl(عنوان);
    return mp_obj_new_int(تم_فحصه(استدعاء_شفرة_المستخدم(34,mp_obj_get_int(وسيطة_صفيف[0]),(uintptr_t)بيانات.buf,بيانات.len,0,(uintptr_t)&الهدف,sizeof(الهدف))));
}
static MP_DEFINE_CONST_FUN_OBJ_VAR_BETWEEN(كائن_إرسال_UDP_إلى_وجهة,4,4,إرسال_UDP_إلى);
static mp_obj_t استقبال_UDP(mp_obj_t ملف_مؤشر) {
    unsigned char بيانات[512]; struct pk_sockaddr_in نظير_قيمة; pk_socklen_t بيانات_الطول = sizeof(نظير_قيمة);
    intptr_t حجم = تم_فحصه(استدعاء_شفرة_المستخدم(35, mp_obj_get_int(ملف_مؤشر), (uintptr_t)بيانات, 512, 0, (uintptr_t)&نظير_قيمة, (uintptr_t)&بيانات_الطول));
    mp_obj_t مجموعة_القيم[2] = {mp_obj_new_bytes(بيانات, حجم), MP_OBJ_NEW_SMALL_INT(pk_htons(نظير_قيمة.sin_port))};
    return mp_obj_new_tuple(2, مجموعة_القيم);
}
static MP_DEFINE_CONST_FUN_OBJ_1(كائن_استقبال_UDP, استقبال_UDP);
static mp_obj_t بروتوكول_مخطط_بيانات_المستخدم_يغلق(mp_obj_t ملف_مؤشر) { تم_فحصه(استدعاء_شفرة_المستخدم(4, mp_obj_get_int(ملف_مؤشر), 0, 0, 0, 0, 0)); return mp_const_none; }
static MP_DEFINE_CONST_FUN_OBJ_1(كائن_إغلاق_مقبس_UDP, بروتوكول_مخطط_بيانات_المستخدم_يغلق);
static mp_obj_t فتح_بث(void) {
    return mp_obj_new_int(تم_فحصه(استدعاء_شفرة_المستخدم(32,سحابة_عائلة,بث_شبكة,بث_بروتوكول_النقل,0,0,0)));
}
static MP_DEFINE_CONST_FUN_OBJ_0(كائن_فتح_المجرى,فتح_بث);
static mp_obj_t يتصل_بث(mp_obj_t المشارك,mp_obj_t عنوان_نص,mp_obj_t فهرس) {
    int رقم_المنفذ=mp_obj_get_int(فهرس); if(رقم_المنفذ<1||رقم_المنفذ>65535)mp_raise_OSError(MP_EINVAL);
    struct سحابة_مأخذ_التوصيل_عنوان عنوان={0}; عنوان.عنوان_عائلة=سحابة_عائلة;
    عنوان.رقم_المنفذ=عدد_قصير_بترتيب_الشبكة(رقم_المنفذ); عنوان.عنوان_الإنترنت.عنوان_قيمة=شبكة_عدد_صحيح(يقرأ_عنوان_الإنترنت(عنوان_نص));
    تم_فحصه(استدعاء_شفرة_المستخدم(37,mp_obj_get_int(المشارك),(uintptr_t)&عنوان,sizeof(عنوان),0,0,0));
    return mp_const_none;
}
static MP_DEFINE_CONST_FUN_OBJ_3(بث_موصل_عنصر,يتصل_بث);
static mp_obj_t يقرأ_بث(mp_obj_t المشارك,mp_obj_t حد_السعة) {
    int الطُّول=mp_obj_get_int(حد_السعة); if(الطُّول<1||الطُّول>512)mp_raise_OSError(MP_EINVAL);
    unsigned char بيانات[512];
    intptr_t عدد_العناصر=تم_فحصه(استدعاء_شفرة_المستخدم(2,mp_obj_get_int(المشارك),(uintptr_t)بيانات,الطُّول,0,0,0));
    return mp_obj_new_bytes(بيانات,عدد_العناصر);
}
static MP_DEFINE_CONST_FUN_OBJ_2(بث_قارئ_عنصر,يقرأ_بث);
static mp_obj_t كتابة_بث(mp_obj_t المشارك,mp_obj_t محتوى_قيمة) {
    mp_buffer_info_t بيانات; mp_get_buffer_raise(محتوى_قيمة,&بيانات,MP_BUFFER_READ);
    return mp_obj_new_int(تم_فحصه(استدعاء_شفرة_المستخدم(1,mp_obj_get_int(المشارك),(uintptr_t)بيانات.buf,بيانات.len,0,0,0)));
}
static MP_DEFINE_CONST_FUN_OBJ_2(كائن_كتابة_المجرى,كتابة_بث);
static mp_obj_t انتظار_مؤقت(mp_obj_t قيمة_الوقت) {
    تم_فحصه(استدعاء_شفرة_المستخدم(17,mp_obj_get_int(قيمة_الوقت),0,0,0,0,0)); return mp_const_none;
}
static MP_DEFINE_CONST_FUN_OBJ_1(انتظر_عنصر,انتظار_مؤقت);
static mp_obj_t نوع_المدخل(mp_obj_t اسم) {
    return mp_obj_new_int(تم_فحصه(استدعاء_شفرة_المستخدم(18,(uintptr_t)مسار_وسيطة(اسم),0,0,0,0,0)));
}
static MP_DEFINE_CONST_FUN_OBJ_1(كائن_نوع_المدخل,نوع_المدخل);
static mp_obj_t فتح_دليل(mp_obj_t اسم) {
    تم_فحصه(استدعاء_شفرة_المستخدم(18,(uintptr_t)مسار_وسيطة(اسم),1,0,0,0,0)); return mp_const_none;
}
static MP_DEFINE_CONST_FUN_OBJ_1(دليل_مؤلف_عنصر,فتح_دليل);
static mp_obj_t يزيل_دليل(mp_obj_t اسم) {
    تم_فحصه(استدعاء_شفرة_المستخدم(18,(uintptr_t)مسار_وسيطة(اسم),2,0,0,0,0)); return mp_const_none;
}
static MP_DEFINE_CONST_FUN_OBJ_1(كائن_حذف_المجلدات,يزيل_دليل);
static const mp_rom_map_elem_t أسماء_الوحدات_البرمجية[] = {
    { MP_ROM_QSTR(MP_QSTR___name__), MP_ROM_QSTR(MP_QSTR_jkoros) },
    { MP_ROM_QSTR(MP_QSTR_tcp_open), MP_ROM_PTR(&كائن_فتح_المجرى) },
    { MP_ROM_QSTR(MP_QSTR_tcp_connect), MP_ROM_PTR(&بث_موصل_عنصر) },
    { MP_ROM_QSTR(MP_QSTR_tcp_read), MP_ROM_PTR(&بث_قارئ_عنصر) },
    { MP_ROM_QSTR(MP_QSTR_tcp_write), MP_ROM_PTR(&كائن_كتابة_المجرى) },
    { MP_ROM_QSTR(MP_QSTR_sleep_ms), MP_ROM_PTR(&انتظر_عنصر) },
    { MP_ROM_QSTR(MP_QSTR_path_kind), MP_ROM_PTR(&كائن_نوع_المدخل) },
    { MP_ROM_QSTR(MP_QSTR_mkdir), MP_ROM_PTR(&دليل_مؤلف_عنصر) },
    { MP_ROM_QSTR(MP_QSTR_rmdir), MP_ROM_PTR(&كائن_حذف_المجلدات) },
    { MP_ROM_QSTR(MP_QSTR_stdin), MP_ROM_PTR(&إدخال_قياسي_قارئ_عنصر) },
    { MP_ROM_QSTR(MP_QSTR_read), MP_ROM_PTR(&ملف_قارئ_عنصر) },
    { MP_ROM_QSTR(MP_QSTR_write), MP_ROM_PTR(&كائن_كتابة_الملفات) },
    { MP_ROM_QSTR(MP_QSTR_remove), MP_ROM_PTR(&كائن_حذف_الملفات) },
    { MP_ROM_QSTR(MP_QSTR_rect), MP_ROM_PTR(&مستطيل_عنصر) },
    { MP_ROM_QSTR(MP_QSTR_screen_size), MP_ROM_PTR(&كائن_حجم_الشاشة) },
    { MP_ROM_QSTR(MP_QSTR_wait_key), MP_ROM_PTR(&كائن_انتظار_الشاشة) },
    { MP_ROM_QSTR(MP_QSTR_ticks_ms), MP_ROM_PTR(&ساعة_عنصر) },
    { MP_ROM_QSTR(MP_QSTR_udp_open), MP_ROM_PTR(&كائن_فتح_مقبس_UDP) },
    { MP_ROM_QSTR(MP_QSTR_udp_send), MP_ROM_PTR(&كائن_إرسال_UDP) },
    { MP_ROM_QSTR(MP_QSTR_udp_sendto), MP_ROM_PTR(&كائن_إرسال_UDP_إلى_وجهة) },
    { MP_ROM_QSTR(MP_QSTR_udp_recv), MP_ROM_PTR(&كائن_استقبال_UDP) },
    { MP_ROM_QSTR(MP_QSTR_udp_close), MP_ROM_PTR(&كائن_إغلاق_مقبس_UDP) },
};
static MP_DEFINE_CONST_DICT(عموميات_الوحدة_البرمجية, أسماء_الوحدات_البرمجية);
const mp_obj_module_t jkoros_module = { .base = {&mp_type_module}, .globals = (mp_obj_dict_t *)&عموميات_الوحدة_البرمجية };
MP_REGISTER_MODULE(MP_QSTR_jkoros, jkoros_module);
