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

// JSON이 사용하는 StringIO/BytesIO를 제공한다. 디스크 FileIO는 기존 বাংলা API를 쓴다.
static mp_obj_t খোলা_ফাইল_বস্তু(size_t 개수, const mp_obj_t *আর্গুমেন্ট_তালিকা, mp_map_t *বাছাই_মান) {
    (void)개수; (void)আর্গুমেন্ট_তালিকা; (void)বাছাই_মান;
    mp_raise_msg(&mp_type_NotImplementedError, MP_ERROR_TEXT("use jkoros.read/write or Korean file API"));
}
MP_DEFINE_CONST_FUN_OBJ_KW(mp_builtin_open_obj, 1, খোলা_ফাইল_বস্তু);

mp_uint_t mp_hal_stdout_tx_strn(const char *পাঠ, size_t দৈর্ঘ্য_মান) {
    intptr_t পরিমাপ = 사용자호출(1, 1, (uintptr_t)পাঠ, দৈর্ঘ্য_মান, 0, 0, 0);
    return পরিমাপ < 0 ? 0 : পরিমাপ;
}
void mp_hal_stdout_tx_str(const char *স্ট্রিং_ডাটা) { mp_hal_stdout_tx_strn(স্ট্রিং_ডাটা, strlen(স্ট্রিং_ডাটা)); }
void mp_hal_stdout_tx_strn_cooked(const char *স্ট্রিং_ডাটা, size_t 개수) { mp_hal_stdout_tx_strn(স্ট্রিং_ডাটা, 개수); }
void nlr_jump_fail(void *মান) {
    (void)মান;
    mp_hal_stdout_tx_str("MicroPython fatal exception\n");
    사용자호출(6, 1, 0, 0, 0, 0, 0); for (;;) {}
}
void abort(void) { nlr_jump_fail(NULL); }
void gc_collect(void) { gc_collect_start(); gc_helper_collect_regs_and_stack(); gc_collect_end(); }
mp_import_stat_t mp_import_stat(const char *পথ_2) {
    intptr_t জিনিস = 사용자호출(18, (uintptr_t)পথ_2, 0, 0, 0, 0, 0);
    return জিনিস == 2 ? MP_IMPORT_STAT_DIR : জিনিস == 1 ? MP_IMPORT_STAT_FILE : MP_IMPORT_STAT_NO_EXIST;
}
mp_lexer_t *mp_lexer_new_from_file(qstr ফাইল_ভুক্তি_নাম) {
    intptr_t ফাইল_হাতল = 사용자호출(3, (uintptr_t)qstr_str(ফাইল_ভুক্তি_নাম), 0, 0, 0, 0, 0);
    if (ফাইল_হাতল < 0) mp_raise_OSError(-ফাইল_হাতল);
    intptr_t 항목수 = 사용자호출(2, ফাইল_হাতল, (uintptr_t)원본자료, 16384, 0, 0, 0);
    사용자호출(4, ফাইল_হাতল, 0, 0, 0, 0, 0);
    if (항목수 < 0) mp_raise_OSError(-항목수);
    원본자료[항목수] = 0;
    // Parsing completes before execution/import can reuse this buffer.
    return mp_lexer_new_from_str_len(ফাইল_ভুক্তি_নাম, 원본자료, 항목수, 0);
}
int ব্যবহারকারী_শুরু(int 미사용값) {
    (void)미사용값;
    int 항목수 = 사용자호출(15, UINTPTR_MAX, 0, 0, 0, 0, 0);
    for (int 순번 = 0; 순번 < 항목수; 순번++) 사용자호출(15, 순번, (uintptr_t)전달인수[순번], 256, 0, 0, 0);
    if (항목수 >= 2 && !strcmp(전달인수[0], "-m") && !strcmp(전달인수[1], "pip")) {
        strcpy(전달인수[0], "/lib/পাঁজা.py");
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
    gc_init(동적기억공간, 동적기억공간 + sizeof(동적기억공간)); mp_init();
    mp_obj_list_append(mp_sys_path, mp_obj_new_str("/lib", 4));
    if (전달인수[0][0] != '-') {
        const char *끝 = NULL;
        for (const char *পদ_সূচি = 전달인수[0]; *পদ_সূচি; পদ_সূচি++) if (*পদ_সূচি == '/') 끝 = পদ_সূচি;
        if (끝) mp_obj_list_append(mp_sys_path, mp_obj_new_str(전달인수[0], 끝 - 전달인수[0]));
    }
    // argv[0] is script name or -c; subsequent arguments follow it.
    for (int 순번 = 0; 순번 < 항목수; 순번++) mp_obj_list_append(MP_OBJ_FROM_PTR(&MP_STATE_VM(mp_sys_argv_obj)), mp_obj_new_str(전달인수[순번], strlen(전달인수[순번])));
    int অবস্হা_মান = 0; nlr_buf_t 비지역복귀;
    if (nlr_push(&비지역복귀) == 0) {
        mp_lexer_t *낱말해석기 = !strcmp(전달인수[0], "-c")
            ? mp_lexer_new_from_str_len(MP_QSTR__lt_stdin_gt_, 전달인수[1], strlen(전달인수[1]), 0)
            : mp_lexer_new_from_file(qstr_from_str(전달인수[0]));
        qstr নাম = 낱말해석기->source_name;
        mp_parse_tree_t বাক্যগঠন_ট্রী = mp_parse(낱말해석기, MP_PARSE_FILE_INPUT);
        mp_obj_t 명령열 = mp_compile(&বাক্যগঠন_ট্রী, নাম, false);
        mp_call_function_0(명령열);
        nlr_pop();
    } else {
        mp_obj_t ব্যতিক্রম = MP_OBJ_FROM_PTR(비지역복귀.ret_val);
        if (mp_obj_is_subclass_fast(MP_OBJ_FROM_PTR(mp_obj_get_type(ব্যতিক্রম)), MP_OBJ_FROM_PTR(&mp_type_SystemExit))) {
            mp_obj_t মান = mp_obj_exception_get_value(ব্যতিক্রম);
            অবস্হা_মান = মান == mp_const_none ? 0 : mp_obj_is_int(মান) ? mp_obj_get_int(মান) : 1;
        } else { mp_obj_print_exception(&mp_plat_print, ব্যতিক্রম); অবস্হা_মান = 1; }
    }
    mp_deinit(); return অবস্হা_মান;
}

extern __typeof__(ব্যবহারকারী_শুরু) user_start __attribute__((alias("ব্যবহারকারী_শুরু")));
