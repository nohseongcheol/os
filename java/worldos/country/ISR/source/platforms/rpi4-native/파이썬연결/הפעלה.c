#include "../명명/기계연결이름.h"
#include <string.h>
#include "py/builtin.h"
#include "py/compile.h"
#include "py/gc.h"
#include "py/mperrno.h"
#include "py/mphal.h"
#include "py/stackctrl.h"
#include "shared/runtime/gchelper.h"
#include "호출.h"
static char ערימה_אחסון[256 * 1024];
static char 원본자료[16385];
static char 전달인수[8][256];

// JSON이 사용하는 StringIO/BytesIO를 제공한다. 디스크 FileIO는 기존 עברית API를 쓴다.
static mp_obj_t פתח_קובץ_אובייקט(size_t 개수, const mp_obj_t *ארגומנטים, mp_map_t *קטע_נבחר_ערך) {
    (void)개수; (void)ארגומנטים; (void)קטע_נבחר_ערך;
    mp_raise_msg(&mp_type_NotImplementedError, MP_ERROR_TEXT("use jkoros.read/write or Korean file API"));
}
MP_DEFINE_CONST_FUN_OBJ_KW(mp_builtin_open_obj, 1, פתח_קובץ_אובייקט);

mp_uint_t mp_hal_stdout_tx_strn(const char *טקסט, size_t אורך) {
    intptr_t תוצאה = 사용자호출(1, 1, (uintptr_t)טקסט, אורך, 0, 0, 0);
    return תוצאה < 0 ? 0 : תוצאה;
}
void mp_hal_stdout_tx_str(const char *מחרוזת_נתונים) { mp_hal_stdout_tx_strn(מחרוזת_נתונים, strlen(מחרוזת_נתונים)); }
void mp_hal_stdout_tx_strn_cooked(const char *מחרוזת_נתונים, size_t 개수) { mp_hal_stdout_tx_strn(מחרוזת_נתונים, 개수); }
void nlr_jump_fail(void *ערך) {
    (void)ערך;
    mp_hal_stdout_tx_str("MicroPython fatal exception\n");
    사용자호출(6, 1, 0, 0, 0, 0, 0); for (;;) {}
}
void abort(void) { nlr_jump_fail(NULL); }
void gc_collect(void) { gc_collect_start(); gc_helper_collect_regs_and_stack(); gc_collect_end(); }
mp_import_stat_t mp_import_stat(const char *נתיב) {
    intptr_t מין = 사용자호출(18, (uintptr_t)נתיב, 0, 0, 0, 0, 0);
    return מין == 2 ? MP_IMPORT_STAT_DIR : מין == 1 ? MP_IMPORT_STAT_FILE : MP_IMPORT_STAT_NO_EXIST;
}
mp_lexer_t *mp_lexer_new_from_file(qstr קובץ_ערך_שם) {
    intptr_t קובץ_נקודת_אחיזה = 사용자호출(3, (uintptr_t)qstr_str(קובץ_ערך_שם), 0, 0, 0, 0, 0);
    if (קובץ_נקודת_אחיזה < 0) mp_raise_OSError(-קובץ_נקודת_אחיזה);
    intptr_t 항목수 = 사용자호출(2, קובץ_נקודת_אחיזה, (uintptr_t)원본자료, 16384, 0, 0, 0);
    사용자호출(4, קובץ_נקודת_אחיזה, 0, 0, 0, 0, 0);
    if (항목수 < 0) mp_raise_OSError(-항목수);
    원본자료[항목수] = 0;
    // Parsing completes before execution/import can reuse this buffer.
    return mp_lexer_new_from_str_len(קובץ_ערך_שם, 원본자료, 항목수, 0);
}
int משתמש_התחל(int 미사용값) {
    (void)미사용값;
    int 항목수 = 사용자호출(15, UINTPTR_MAX, 0, 0, 0, 0, 0);
    for (int 순번 = 0; 순번 < 항목수; 순번++) 사용자호출(15, 순번, (uintptr_t)전달인수[순번], 256, 0, 0, 0);
    if (항목수 >= 2 && !strcmp(전달인수[0], "-m") && !strcmp(전달인수[1], "pip")) {
        strcpy(전달인수[0], "/lib/חבילה.py");
        for (int 순번 = 1; 순번 < 항목수 - 1; 순번++) strcpy(전달인수[순번], 전달인수[순번 + 1]);
        항목수--;
    }
    if (!항목수 || !strcmp(전달인수[0], "--version")) {
        mp_hal_stdout_tx_str("MicroPython 1.24.1 / jkoros AArch64 EL0 (not CPython; integer build)\n");
        if (!항목수) mp_hal_stdout_tx_str("Usage: python FILE.py [ARGS] | python -c 'CODE'\n");
        return 0;
    }
    if (!strcmp(전달인수[0], "-c") && 항목수 != 2) {
        mp_hal_stdout_tx_str("Usage: python -c 'CODE'\n"); return 2;
    }
    mp_stack_ctrl_init(); mp_stack_set_limit(48 * 1024);
    gc_init(ערימה_אחסון, ערימה_אחסון + sizeof(ערימה_אחסון)); mp_init();
    mp_obj_list_append(mp_sys_path, mp_obj_new_str("/lib", 4));
    if (전달인수[0][0] != '-') {
        const char *끝 = NULL;
        for (const char *עמדה_מדד = 전달인수[0]; *עמדה_מדד; עמדה_מדד++) if (*עמדה_מדד == '/') 끝 = עמדה_מדד;
        if (끝) mp_obj_list_append(mp_sys_path, mp_obj_new_str(전달인수[0], 끝 - 전달인수[0]));
    }
    // argv[0] is script name or -c; subsequent arguments follow it.
    for (int 순번 = 0; 순번 < 항목수; 순번++) mp_obj_list_append(MP_OBJ_FROM_PTR(&MP_STATE_VM(mp_sys_argv_obj)), mp_obj_new_str(전달인수[순번], strlen(전달인수[순번])));
    int מצב_ערך = 0; nlr_buf_t 비지역복귀;
    if (nlr_push(&비지역복귀) == 0) {
        mp_lexer_t *낱말해석기 = !strcmp(전달인수[0], "-c")
            ? mp_lexer_new_from_str_len(MP_QSTR__lt_stdin_gt_, 전달인수[1], strlen(전달인수[1]), 0)
            : mp_lexer_new_from_file(qstr_from_str(전달인수[0]));
        qstr שם = 낱말해석기->source_name;
        mp_parse_tree_t תחביר_עץ = mp_parse(낱말해석기, MP_PARSE_FILE_INPUT);
        mp_obj_t הוראה_רצף = mp_compile(&תחביר_עץ, שם, false);
        mp_call_function_0(הוראה_רצף);
        nlr_pop();
    } else {
        mp_obj_t חריגה = MP_OBJ_FROM_PTR(비지역복귀.ret_val);
        if (mp_obj_is_subclass_fast(MP_OBJ_FROM_PTR(mp_obj_get_type(חריגה)), MP_OBJ_FROM_PTR(&mp_type_SystemExit))) {
            mp_obj_t ערך = mp_obj_exception_get_value(חריגה);
            מצב_ערך = ערך == mp_const_none ? 0 : mp_obj_is_int(ערך) ? mp_obj_get_int(ערך) : 1;
        } else { mp_obj_print_exception(&mp_plat_print, חריגה); מצב_ערך = 1; }
    }
    mp_deinit(); return מצב_ערך;
}

extern __typeof__(משתמש_התחל) user_start __attribute__((alias("משתמש_התחל")));
