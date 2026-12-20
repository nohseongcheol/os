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
static char 동적기억공간[256 * 1024];
static char 원본자료[16385];
static char 전달인수[8][256];

// JSON이 사용하는 StringIO/BytesIO를 제공한다. 디스크 FileIO는 기존 Татарча API를 쓴다.
static mp_obj_t ачу_файл_объект(size_t элемент_COUNT, const mp_obj_t *인수, mp_map_t *тамгаланган_өлеш_VALUE) {
    (void)элемент_COUNT; (void)인수; (void)тамгаланган_өлеш_VALUE;
    mp_raise_msg(&mp_type_NotImplementedError, MP_ERROR_TEXT("use jkoros.read/write or Korean file API"));
}
MP_DEFINE_CONST_FUN_OBJ_KW(mp_builtin_open_obj, 1, ачу_файл_объект);

mp_uint_t mp_hal_stdout_tx_strn(const char *Mäten, size_t озынлык_VALUE) {
    intptr_t үлчәм = 사용자호출(1, 1, (uintptr_t)Mäten, озынлык_VALUE, 0, 0, 0);
    return үлчәм < 0 ? 0 : үлчәм;
}
void mp_hal_stdout_tx_str(const char *юл_мәгълүмат) { mp_hal_stdout_tx_strn(юл_мәгълүмат, strlen(юл_мәгълүмат)); }
void mp_hal_stdout_tx_strn_cooked(const char *юл_мәгълүмат, size_t элемент_COUNT) { mp_hal_stdout_tx_strn(юл_мәгълүмат, элемент_COUNT); }
void nlr_jump_fail(void *VALUE) {
    (void)VALUE;
    mp_hal_stdout_tx_str("MicroPython fatal exception\n");
    사용자호출(6, 1, 0, 0, 0, 0, 0); for (;;) {}
}
void abort(void) { nlr_jump_fail(NULL); }
void gc_collect(void) { gc_collect_start(); gc_helper_collect_regs_and_stack(); gc_collect_end(); }
mp_import_stat_t mp_import_stat(const char *Yul) {
    intptr_t 종류 = 사용자호출(18, (uintptr_t)Yul, 0, 0, 0, 0, 0);
    return 종류 == 2 ? MP_IMPORT_STAT_DIR : 종류 == 1 ? MP_IMPORT_STAT_FILE : MP_IMPORT_STAT_NO_EXIST;
}
mp_lexer_t *mp_lexer_new_from_file(qstr файл_кертү_исем) {
    intptr_t файл_дескриптор = 사용자호출(3, (uintptr_t)qstr_str(файл_кертү_исем), 0, 0, 0, 0, 0);
    if (файл_дескриптор < 0) mp_raise_OSError(-файл_дескриптор);
    intptr_t кертү_COUNT = 사용자호출(2, файл_дескриптор, (uintptr_t)원본자료, 16384, 0, 0, 0);
    사용자호출(4, файл_дескриптор, 0, 0, 0, 0, 0);
    if (кертү_COUNT < 0) mp_raise_OSError(-кертү_COUNT);
    원본자료[кертү_COUNT] = 0;
    // Parsing completes before execution/import can reuse this buffer.
    return mp_lexer_new_from_str_len(файл_кертү_исем, 원본자료, кертү_COUNT, 0);
}
int кулланучы_Start(int 미사용값) {
    (void)미사용값;
    int кертү_COUNT = 사용자호출(15, UINTPTR_MAX, 0, 0, 0, 0, 0);
    for (int 순번 = 0; 순번 < кертү_COUNT; 순번++) 사용자호출(15, 순번, (uintptr_t)전달인수[순번], 256, 0, 0, 0);
    if (кертү_COUNT >= 2 && !strcmp(전달인수[0], "-m") && !strcmp(전달인수[1], "pip")) {
        strcpy(전달인수[0], "/lib/пакет.py");
        for (int 순번 = 1; 순번 < кертү_COUNT - 1; 순번++) strcpy(전달인수[순번], 전달인수[순번 + 1]);
        кертү_COUNT--;
    }
    if (!кертү_COUNT || !strcmp(전달인수[0], "--version")) {
        mp_hal_stdout_tx_str("MicroPython 1.24.1 / jkoros AArch64 EL0 (not CPython; integer build)\n");
        if (!кертү_COUNT) mp_hal_stdout_tx_str("Usage: python FILE.py [ARGS] | python -c 'CODE'\n");
        return 0;
    }
    if (!strcmp(전달인수[0], "-c") && кертү_COUNT != 2) {
        mp_hal_stdout_tx_str("Usage: python -c 'CODE'\n"); return 2;
    }
    mp_stack_ctrl_init(); mp_stack_set_limit(48 * 1024);
    gc_init(동적기억공간, 동적기억공간 + sizeof(동적기억공간)); mp_init();
    mp_obj_list_append(mp_sys_path, mp_obj_new_str("/lib", 4));
    if (전달인수[0][0] != '-') {
        const char *끝 = NULL;
        for (const char *урнаштыру_INDEX = 전달인수[0]; *урнаштыру_INDEX; урнаштыру_INDEX++) if (*урнаштыру_INDEX == '/') 끝 = урнаштыру_INDEX;
        if (끝) mp_obj_list_append(mp_sys_path, mp_obj_new_str(전달인수[0], 끝 - 전달인수[0]));
    }
    // argv[0] is script name or -c; subsequent arguments follow it.
    for (int 순번 = 0; 순번 < кертү_COUNT; 순번++) mp_obj_list_append(MP_OBJ_FROM_PTR(&MP_STATE_VM(mp_sys_argv_obj)), mp_obj_new_str(전달인수[순번], strlen(전달인수[순번])));
    int халәт_VALUE = 0; nlr_buf_t 비지역복귀;
    if (nlr_push(&비지역복귀) == 0) {
        mp_lexer_t *낱말해석기 = !strcmp(전달인수[0], "-c")
            ? mp_lexer_new_from_str_len(MP_QSTR__lt_stdin_gt_, 전달인수[1], strlen(전달인수[1]), 0)
            : mp_lexer_new_from_file(qstr_from_str(전달인수[0]));
        qstr исем = 낱말해석기->source_name;
        mp_parse_tree_t синтаксис_агач = mp_parse(낱말해석기, MP_PARSE_FILE_INPUT);
        mp_obj_t инструкция_SEQUENCE = mp_compile(&синтаксис_агач, исем, false);
        mp_call_function_0(инструкция_SEQUENCE);
        nlr_pop();
    } else {
        mp_obj_t 예외 = MP_OBJ_FROM_PTR(비지역복귀.ret_val);
        if (mp_obj_is_subclass_fast(MP_OBJ_FROM_PTR(mp_obj_get_type(예외)), MP_OBJ_FROM_PTR(&mp_type_SystemExit))) {
            mp_obj_t VALUE = mp_obj_exception_get_value(예외);
            халәт_VALUE = VALUE == mp_const_none ? 0 : mp_obj_is_int(VALUE) ? mp_obj_get_int(VALUE) : 1;
        } else { mp_obj_print_exception(&mp_plat_print, 예외); халәт_VALUE = 1; }
    }
    mp_deinit(); return халәт_VALUE;
}

extern __typeof__(кулланучы_Start) user_start __attribute__((alias("кулланучы_Start")));
