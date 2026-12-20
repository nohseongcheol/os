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

// JSON이 사용하는 StringIO/BytesIO를 제공한다. 디스크 FileIO는 기존 한국어 API를 쓴다.
static mp_obj_t ochmoq_fayl_obyekt(size_t element_COUNT, const mp_obj_t *인수, mp_map_t *tanlanma_VALUE) {
    (void)element_COUNT; (void)인수; (void)tanlanma_VALUE;
    mp_raise_msg(&mp_type_NotImplementedError, MP_ERROR_TEXT("use jkoros.read/write or Korean file API"));
}
MP_DEFINE_CONST_FUN_OBJ_KW(mp_builtin_open_obj, 1, ochmoq_fayl_obyekt);

mp_uint_t mp_hal_stdout_tx_strn(const char *Matn, size_t uzunlik_VALUE) {
    intptr_t o_lchov = 사용자호출(1, 1, (uintptr_t)Matn, uzunlik_VALUE, 0, 0, 0);
    return o_lchov < 0 ? 0 : o_lchov;
}
void mp_hal_stdout_tx_str(const char *satr_ma_lumotlar) { mp_hal_stdout_tx_strn(satr_ma_lumotlar, strlen(satr_ma_lumotlar)); }
void mp_hal_stdout_tx_strn_cooked(const char *satr_ma_lumotlar, size_t element_COUNT) { mp_hal_stdout_tx_strn(satr_ma_lumotlar, element_COUNT); }
void nlr_jump_fail(void *VALUE) {
    (void)VALUE;
    mp_hal_stdout_tx_str("MicroPython fatal exception\n");
    사용자호출(6, 1, 0, 0, 0, 0, 0); for (;;) {}
}
void abort(void) { nlr_jump_fail(NULL); }
void gc_collect(void) { gc_collect_start(); gc_helper_collect_regs_and_stack(); gc_collect_end(); }
mp_import_stat_t mp_import_stat(const char *yo_l) {
    intptr_t jins = 사용자호출(18, (uintptr_t)yo_l, 0, 0, 0, 0, 0);
    return jins == 2 ? MP_IMPORT_STAT_DIR : jins == 1 ? MP_IMPORT_STAT_FILE : MP_IMPORT_STAT_NO_EXIST;
}
mp_lexer_t *mp_lexer_new_from_file(qstr fayl_kiritish_nom) {
    intptr_t fayl_deskriptor = 사용자호출(3, (uintptr_t)qstr_str(fayl_kiritish_nom), 0, 0, 0, 0, 0);
    if (fayl_deskriptor < 0) mp_raise_OSError(-fayl_deskriptor);
    intptr_t kiritish_COUNT = 사용자호출(2, fayl_deskriptor, (uintptr_t)원본자료, 16384, 0, 0, 0);
    사용자호출(4, fayl_deskriptor, 0, 0, 0, 0, 0);
    if (kiritish_COUNT < 0) mp_raise_OSError(-kiritish_COUNT);
    원본자료[kiritish_COUNT] = 0;
    // Parsing completes before execution/import can reuse this buffer.
    return mp_lexer_new_from_str_len(fayl_kiritish_nom, 원본자료, kiritish_COUNT, 0);
}
int foydalanuvchi_Start(int 미사용값) {
    (void)미사용값;
    int kiritish_COUNT = 사용자호출(15, UINTPTR_MAX, 0, 0, 0, 0, 0);
    for (int 순번 = 0; 순번 < kiritish_COUNT; 순번++) 사용자호출(15, 순번, (uintptr_t)전달인수[순번], 256, 0, 0, 0);
    if (kiritish_COUNT >= 2 && !strcmp(전달인수[0], "-m") && !strcmp(전달인수[1], "pip")) {
        strcpy(전달인수[0], "/lib/to_plam.py");
        for (int 순번 = 1; 순번 < kiritish_COUNT - 1; 순번++) strcpy(전달인수[순번], 전달인수[순번 + 1]);
        kiritish_COUNT--;
    }
    if (!kiritish_COUNT || !strcmp(전달인수[0], "--version")) {
        mp_hal_stdout_tx_str("MicroPython 1.24.1 / jkoros AArch64 EL0 (not CPython; integer build)\n");
        if (!kiritish_COUNT) mp_hal_stdout_tx_str("Usage: python FILE.py [ARGS] | python -c 'CODE'\n");
        return 0;
    }
    if (!strcmp(전달인수[0], "-c") && kiritish_COUNT != 2) {
        mp_hal_stdout_tx_str("Usage: python -c 'CODE'\n"); return 2;
    }
    mp_stack_ctrl_init(); mp_stack_set_limit(48 * 1024);
    gc_init(동적기억공간, 동적기억공간 + sizeof(동적기억공간)); mp_init();
    mp_obj_list_append(mp_sys_path, mp_obj_new_str("/lib", 4));
    if (전달인수[0][0] != '-') {
        const char *끝 = NULL;
        for (const char *holat_INDEX = 전달인수[0]; *holat_INDEX; holat_INDEX++) if (*holat_INDEX == '/') 끝 = holat_INDEX;
        if (끝) mp_obj_list_append(mp_sys_path, mp_obj_new_str(전달인수[0], 끝 - 전달인수[0]));
    }
    // argv[0] is script name or -c; subsequent arguments follow it.
    for (int 순번 = 0; 순번 < kiritish_COUNT; 순번++) mp_obj_list_append(MP_OBJ_FROM_PTR(&MP_STATE_VM(mp_sys_argv_obj)), mp_obj_new_str(전달인수[순번], strlen(전달인수[순번])));
    int holat_VALUE_e10195a1 = 0; nlr_buf_t 비지역복귀;
    if (nlr_push(&비지역복귀) == 0) {
        mp_lexer_t *낱말해석기 = !strcmp(전달인수[0], "-c")
            ? mp_lexer_new_from_str_len(MP_QSTR__lt_stdin_gt_, 전달인수[1], strlen(전달인수[1]), 0)
            : mp_lexer_new_from_file(qstr_from_str(전달인수[0]));
        qstr Nomi = 낱말해석기->source_name;
        mp_parse_tree_t sintaksis_daraxt = mp_parse(낱말해석기, MP_PARSE_FILE_INPUT);
        mp_obj_t qo_llanma_SEQUENCE = mp_compile(&sintaksis_daraxt, Nomi, false);
        mp_call_function_0(qo_llanma_SEQUENCE);
        nlr_pop();
    } else {
        mp_obj_t istisno = MP_OBJ_FROM_PTR(비지역복귀.ret_val);
        if (mp_obj_is_subclass_fast(MP_OBJ_FROM_PTR(mp_obj_get_type(istisno)), MP_OBJ_FROM_PTR(&mp_type_SystemExit))) {
            mp_obj_t VALUE = mp_obj_exception_get_value(istisno);
            holat_VALUE_e10195a1 = VALUE == mp_const_none ? 0 : mp_obj_is_int(VALUE) ? mp_obj_get_int(VALUE) : 1;
        } else { mp_obj_print_exception(&mp_plat_print, istisno); holat_VALUE_e10195a1 = 1; }
    }
    mp_deinit(); return holat_VALUE_e10195a1;
}

extern __typeof__(foydalanuvchi_Start) user_start __attribute__((alias("foydalanuvchi_Start")));
