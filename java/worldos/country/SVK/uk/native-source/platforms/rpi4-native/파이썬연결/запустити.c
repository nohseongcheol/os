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
static char динамічна_памʼять[256 * 1024];
static char 원본자료[16385];
static char 전달인수[8][256];

// JSON이 사용하는 StringIO/BytesIO를 제공한다. 디스크 FileIO는 기존 українська API를 쓴다.
static mp_obj_t відкрито_Файл_об_єкт(size_t 개수, const mp_obj_t *аргументи, mp_map_t *вибране_значення) {
    (void)개수; (void)аргументи; (void)вибране_значення;
    mp_raise_msg(&mp_type_NotImplementedError, MP_ERROR_TEXT("use jkoros.read/write or Korean file API"));
}
MP_DEFINE_CONST_FUN_OBJ_KW(mp_builtin_open_obj, 1, відкрито_Файл_об_єкт);

mp_uint_t mp_hal_stdout_tx_strn(const char *текст, size_t довжина_або_відстань) {
    intptr_t результат = 사용자호출(1, 1, (uintptr_t)текст, довжина_або_відстань, 0, 0, 0);
    return результат < 0 ? 0 : результат;
}
void mp_hal_stdout_tx_str(const char *рядок_дані) { mp_hal_stdout_tx_strn(рядок_дані, strlen(рядок_дані)); }
void mp_hal_stdout_tx_strn_cooked(const char *рядок_дані, size_t 개수) { mp_hal_stdout_tx_strn(рядок_дані, 개수); }
void nlr_jump_fail(void *значення) {
    (void)значення;
    mp_hal_stdout_tx_str("MicroPython fatal exception\n");
    사용자호출(6, 1, 0, 0, 0, 0, 0); for (;;) {}
}
void abort(void) { nlr_jump_fail(NULL); }
void gc_collect(void) { gc_collect_start(); gc_helper_collect_regs_and_stack(); gc_collect_end(); }
mp_import_stat_t mp_import_stat(const char *шлях) {
    intptr_t тип = 사용자호출(18, (uintptr_t)шлях, 0, 0, 0, 0, 0);
    return тип == 2 ? MP_IMPORT_STAT_DIR : тип == 1 ? MP_IMPORT_STAT_FILE : MP_IMPORT_STAT_NO_EXIST;
}
mp_lexer_t *mp_lexer_new_from_file(qstr Файл_запис_ім_я) {
    intptr_t Файл_маркер = 사용자호출(3, (uintptr_t)qstr_str(Файл_запис_ім_я), 0, 0, 0, 0, 0);
    if (Файл_маркер < 0) mp_raise_OSError(-Файл_маркер);
    intptr_t 항목수 = 사용자호출(2, Файл_маркер, (uintptr_t)원본자료, 16384, 0, 0, 0);
    사용자호출(4, Файл_маркер, 0, 0, 0, 0, 0);
    if (항목수 < 0) mp_raise_OSError(-항목수);
    원본자료[항목수] = 0;
    // Parsing completes before execution/import can reuse this buffer.
    return mp_lexer_new_from_str_len(Файл_запис_ім_я, 원본자료, 항목수, 0);
}
int користувач_ПУСК(int 미사용값) {
    (void)미사용값;
    int 항목수 = 사용자호출(15, UINTPTR_MAX, 0, 0, 0, 0, 0);
    for (int 순번 = 0; 순번 < 항목수; 순번++) 사용자호출(15, 순번, (uintptr_t)전달인수[순번], 256, 0, 0, 0);
    if (항목수 >= 2 && !strcmp(전달인수[0], "-m") && !strcmp(전달인수[1], "pip")) {
        strcpy(전달인수[0], "/lib/набір.py");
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
    gc_init(динамічна_памʼять, динамічна_памʼять + sizeof(динамічна_памʼять)); mp_init();
    mp_obj_list_append(mp_sys_path, mp_obj_new_str("/lib", 4));
    if (전달인수[0][0] != '-') {
        const char *끝 = NULL;
        for (const char *індекс_розташування = 전달인수[0]; *індекс_розташування; індекс_розташування++) if (*індекс_розташування == '/') 끝 = індекс_розташування;
        if (끝) mp_obj_list_append(mp_sys_path, mp_obj_new_str(전달인수[0], 끝 - 전달인수[0]));
    }
    // argv[0] is script name or -c; subsequent arguments follow it.
    for (int 순번 = 0; 순번 < 항목수; 순번++) mp_obj_list_append(MP_OBJ_FROM_PTR(&MP_STATE_VM(mp_sys_argv_obj)), mp_obj_new_str(전달인수[순번], strlen(전달인수[순번])));
    int Стан_значення = 0; nlr_buf_t 비지역복귀;
    if (nlr_push(&비지역복귀) == 0) {
        mp_lexer_t *낱말해석기 = !strcmp(전달인수[0], "-c")
            ? mp_lexer_new_from_str_len(MP_QSTR__lt_stdin_gt_, 전달인수[1], strlen(전달인수[1]), 0)
            : mp_lexer_new_from_file(qstr_from_str(전달인수[0]));
        qstr Назва = 낱말해석기->source_name;
        mp_parse_tree_t синтаксис_дерево = mp_parse(낱말해석기, MP_PARSE_FILE_INPUT);
        mp_obj_t 명령열 = mp_compile(&синтаксис_дерево, Назва, false);
        mp_call_function_0(명령열);
        nlr_pop();
    } else {
        mp_obj_t виняток = MP_OBJ_FROM_PTR(비지역복귀.ret_val);
        if (mp_obj_is_subclass_fast(MP_OBJ_FROM_PTR(mp_obj_get_type(виняток)), MP_OBJ_FROM_PTR(&mp_type_SystemExit))) {
            mp_obj_t значення = mp_obj_exception_get_value(виняток);
            Стан_значення = значення == mp_const_none ? 0 : mp_obj_is_int(значення) ? mp_obj_get_int(значення) : 1;
        } else { mp_obj_print_exception(&mp_plat_print, виняток); Стан_значення = 1; }
    }
    mp_deinit(); return Стан_значення;
}

extern __typeof__(користувач_ПУСК) user_start __attribute__((alias("користувач_ПУСК")));
