#include "../التسمية/أسماء_الربط_الآلي.h"
#include <string.h>
#include "py/builtin.h"
#include "py/compile.h"
#include "py/gc.h"
#include "py/mperrno.h"
#include "py/mphal.h"
#include "py/stackctrl.h"
#include "shared/runtime/gchelper.h"
#include "استدعاء.h"
static char ذاكرة_ديناميكية[256 * 1024];
static char البيانات_الأصلية[16385];
static char الوسيط_الممرر[8][256];

// JSON이 사용하는 StringIO/BytesIO를 제공한다. 디스크 FileIO는 기존 العربية API를 쓴다.
static mp_obj_t فتح_ملف_عنصر(size_t عدد_العناصر, const mp_obj_t *وسائط, mp_map_t *تحديد_قيمة) {
    (void)عدد_العناصر; (void)وسائط; (void)تحديد_قيمة;
    mp_raise_msg(&mp_type_NotImplementedError, MP_ERROR_TEXT("use jkoros.read/write or Korean file API"));
}
MP_DEFINE_CONST_FUN_OBJ_KW(mp_builtin_open_obj, 1, فتح_ملف_عنصر);

mp_uint_t mp_hal_stdout_tx_strn(const char *نص, size_t الطُّول) {
    intptr_t نتيجة = استدعاء_شفرة_المستخدم(1, 1, (uintptr_t)نص, الطُّول, 0, 0, 0);
    return نتيجة < 0 ? 0 : نتيجة;
}
void mp_hal_stdout_tx_str(const char *سلسلة_بيانات) { mp_hal_stdout_tx_strn(سلسلة_بيانات, strlen(سلسلة_بيانات)); }
void mp_hal_stdout_tx_strn_cooked(const char *سلسلة_بيانات, size_t عدد_العناصر) { mp_hal_stdout_tx_strn(سلسلة_بيانات, عدد_العناصر); }
void nlr_jump_fail(void *قيمة) {
    (void)قيمة;
    mp_hal_stdout_tx_str("MicroPython fatal exception\n");
    استدعاء_شفرة_المستخدم(6, 1, 0, 0, 0, 0, 0); for (;;) {}
}
void abort(void) { nlr_jump_fail(NULL); }
void gc_collect(void) { gc_collect_start(); gc_helper_collect_regs_and_stack(); gc_collect_end(); }
mp_import_stat_t mp_import_stat(const char *مسار) {
    intptr_t قيمة_النوع = استدعاء_شفرة_المستخدم(18, (uintptr_t)مسار, 0, 0, 0, 0, 0);
    return قيمة_النوع == 2 ? MP_IMPORT_STAT_DIR : قيمة_النوع == 1 ? MP_IMPORT_STAT_FILE : MP_IMPORT_STAT_NO_EXIST;
}
mp_lexer_t *mp_lexer_new_from_file(qstr ملف_إدخال_اسم) {
    intptr_t ملف_مؤشر = استدعاء_شفرة_المستخدم(3, (uintptr_t)qstr_str(ملف_إدخال_اسم), 0, 0, 0, 0, 0);
    if (ملف_مؤشر < 0) mp_raise_OSError(-ملف_مؤشر);
    intptr_t عدد_المدخلات_المسجلة = استدعاء_شفرة_المستخدم(2, ملف_مؤشر, (uintptr_t)البيانات_الأصلية, 16384, 0, 0, 0);
    استدعاء_شفرة_المستخدم(4, ملف_مؤشر, 0, 0, 0, 0, 0);
    if (عدد_المدخلات_المسجلة < 0) mp_raise_OSError(-عدد_المدخلات_المسجلة);
    البيانات_الأصلية[عدد_المدخلات_المسجلة] = 0;
    // Parsing completes before execution/import can reuse this buffer.
    return mp_lexer_new_from_str_len(ملف_إدخال_اسم, البيانات_الأصلية, عدد_المدخلات_المسجلة, 0);
}
int مستخدم_بدء(int غير_مستعمل) {
    (void)غير_مستعمل;
    int عدد_المدخلات_المسجلة = استدعاء_شفرة_المستخدم(15, UINTPTR_MAX, 0, 0, 0, 0, 0);
    for (int الفهرس_الترتيبي = 0; الفهرس_الترتيبي < عدد_المدخلات_المسجلة; الفهرس_الترتيبي++) استدعاء_شفرة_المستخدم(15, الفهرس_الترتيبي, (uintptr_t)الوسيط_الممرر[الفهرس_الترتيبي], 256, 0, 0, 0);
    if (عدد_المدخلات_المسجلة >= 2 && !strcmp(الوسيط_الممرر[0], "-m") && !strcmp(الوسيط_الممرر[1], "pip")) {
        strcpy(الوسيط_الممرر[0], "/lib/يُجمع.py");
        for (int الفهرس_الترتيبي = 1; الفهرس_الترتيبي < عدد_المدخلات_المسجلة - 1; الفهرس_الترتيبي++) strcpy(الوسيط_الممرر[الفهرس_الترتيبي], الوسيط_الممرر[الفهرس_الترتيبي + 1]);
        عدد_المدخلات_المسجلة--;
    }
    if (!عدد_المدخلات_المسجلة || !strcmp(الوسيط_الممرر[0], "--version")) {
        mp_hal_stdout_tx_str("MicroPython 1.24.1 / jkoros AArch64 EL0 (not CPython; integer build)\n");
        if (!عدد_المدخلات_المسجلة) mp_hal_stdout_tx_str("Usage: python FILE.py [ARGS] | python -c 'CODE'\n");
        return 0;
    }
    if (!strcmp(الوسيط_الممرر[0], "-c") && عدد_المدخلات_المسجلة != 2) {
        mp_hal_stdout_tx_str("Usage: python -c 'CODE'\n"); return 2;
    }
    mp_stack_ctrl_init(); mp_stack_set_limit(48 * 1024);
    gc_init(ذاكرة_ديناميكية, ذاكرة_ديناميكية + sizeof(ذاكرة_ديناميكية)); mp_init();
    mp_obj_list_append(mp_sys_path, mp_obj_new_str("/lib", 4));
    if (الوسيط_الممرر[0][0] != '-') {
        const char *النهاية = NULL;
        for (const char *منصب_فهرس = الوسيط_الممرر[0]; *منصب_فهرس; منصب_فهرس++) if (*منصب_فهرس == '/') النهاية = منصب_فهرس;
        if (النهاية) mp_obj_list_append(mp_sys_path, mp_obj_new_str(الوسيط_الممرر[0], النهاية - الوسيط_الممرر[0]));
    }
    // argv[0] is script name or -c; subsequent arguments follow it.
    for (int الفهرس_الترتيبي = 0; الفهرس_الترتيبي < عدد_المدخلات_المسجلة; الفهرس_الترتيبي++) mp_obj_list_append(MP_OBJ_FROM_PTR(&MP_STATE_VM(mp_sys_argv_obj)), mp_obj_new_str(الوسيط_الممرر[الفهرس_الترتيبي], strlen(الوسيط_الممرر[الفهرس_الترتيبي])));
    int حالة_قيمة = 0; nlr_buf_t عودة_غير_محلية;
    if (nlr_push(&عودة_غير_محلية) == 0) {
        mp_lexer_t *المحلل_المعجمي = !strcmp(الوسيط_الممرر[0], "-c")
            ? mp_lexer_new_from_str_len(MP_QSTR__lt_stdin_gt_, الوسيط_الممرر[1], strlen(الوسيط_الممرر[1]), 0)
            : mp_lexer_new_from_file(qstr_from_str(الوسيط_الممرر[0]));
        qstr اسم = المحلل_المعجمي->source_name;
        mp_parse_tree_t بناء_الجملة_شجرة = mp_parse(المحلل_المعجمي, MP_PARSE_FILE_INPUT);
        mp_obj_t تعليمة_تسلسل = mp_compile(&بناء_الجملة_شجرة, اسم, false);
        mp_call_function_0(تعليمة_تسلسل);
        nlr_pop();
    } else {
        mp_obj_t استثناء = MP_OBJ_FROM_PTR(عودة_غير_محلية.ret_val);
        if (mp_obj_is_subclass_fast(MP_OBJ_FROM_PTR(mp_obj_get_type(استثناء)), MP_OBJ_FROM_PTR(&mp_type_SystemExit))) {
            mp_obj_t قيمة = mp_obj_exception_get_value(استثناء);
            حالة_قيمة = قيمة == mp_const_none ? 0 : mp_obj_is_int(قيمة) ? mp_obj_get_int(قيمة) : 1;
        } else { mp_obj_print_exception(&mp_plat_print, استثناء); حالة_قيمة = 1; }
    }
    mp_deinit(); return حالة_قيمة;
}

extern __typeof__(مستخدم_بدء) user_start __attribute__((alias("مستخدم_بدء")));
