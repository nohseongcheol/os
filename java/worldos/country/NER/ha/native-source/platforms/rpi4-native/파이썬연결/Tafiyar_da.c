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
static mp_obj_t buɗe_Fayil_abu(size_t 개수, const mp_obj_t *인수, mp_map_t *bangaren_zaɓi_Daraja) {
    (void)개수; (void)인수; (void)bangaren_zaɓi_Daraja;
    mp_raise_msg(&mp_type_NotImplementedError, MP_ERROR_TEXT("use jkoros.read/write or Korean file API"));
}
MP_DEFINE_CONST_FUN_OBJ_KW(mp_builtin_open_obj, 1, buɗe_Fayil_abu);

mp_uint_t mp_hal_stdout_tx_strn(const char *SMS, size_t Tsawo_Daraja) {
    intptr_t 결과 = 사용자호출(1, 1, (uintptr_t)SMS, Tsawo_Daraja, 0, 0, 0);
    return 결과 < 0 ? 0 : 결과;
}
void mp_hal_stdout_tx_str(const char *Zare_Tarin_bayani) { mp_hal_stdout_tx_strn(Zare_Tarin_bayani, strlen(Zare_Tarin_bayani)); }
void mp_hal_stdout_tx_strn_cooked(const char *Zare_Tarin_bayani, size_t 개수) { mp_hal_stdout_tx_strn(Zare_Tarin_bayani, 개수); }
void nlr_jump_fail(void *Daraja) {
    (void)Daraja;
    mp_hal_stdout_tx_str("MicroPython fatal exception\n");
    사용자호출(6, 1, 0, 0, 0, 0, 0); for (;;) {}
}
void abort(void) { nlr_jump_fail(NULL); }
void gc_collect(void) { gc_collect_start(); gc_helper_collect_regs_and_stack(); gc_collect_end(); }
mp_import_stat_t mp_import_stat(const char *Hanyar_shiga) {
    intptr_t 종류 = 사용자호출(18, (uintptr_t)Hanyar_shiga, 0, 0, 0, 0, 0);
    return 종류 == 2 ? MP_IMPORT_STAT_DIR : 종류 == 1 ? MP_IMPORT_STAT_FILE : MP_IMPORT_STAT_NO_EXIST;
}
mp_lexer_t *mp_lexer_new_from_file(qstr Fayil_Mashigar_bayanai_Suna) {
    intptr_t Fayil_Mariki = 사용자호출(3, (uintptr_t)qstr_str(Fayil_Mashigar_bayanai_Suna), 0, 0, 0, 0, 0);
    if (Fayil_Mariki < 0) mp_raise_OSError(-Fayil_Mariki);
    intptr_t 항목수 = 사용자호출(2, Fayil_Mariki, (uintptr_t)원본자료, 16384, 0, 0, 0);
    사용자호출(4, Fayil_Mariki, 0, 0, 0, 0, 0);
    if (항목수 < 0) mp_raise_OSError(-항목수);
    원본자료[항목수] = 0;
    // Parsing completes before execution/import can reuse this buffer.
    return mp_lexer_new_from_str_len(Fayil_Mashigar_bayanai_Suna, 원본자료, 항목수, 0);
}
int Mai_anfani_da_kwamfuta_Fara(int 미사용값) {
    (void)미사용값;
    int 항목수 = 사용자호출(15, UINTPTR_MAX, 0, 0, 0, 0, 0);
    for (int 순번 = 0; 순번 < 항목수; 순번++) 사용자호출(15, 순번, (uintptr_t)전달인수[순번], 256, 0, 0, 0);
    if (항목수 >= 2 && !strcmp(전달인수[0], "-m") && !strcmp(전달인수[1], "pip")) {
        strcpy(전달인수[0], "/lib/dami.py");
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
        for (const char *자리 = 전달인수[0]; *자리; 자리++) if (*자리 == '/') 끝 = 자리;
        if (끝) mp_obj_list_append(mp_sys_path, mp_obj_new_str(전달인수[0], 끝 - 전달인수[0]));
    }
    // argv[0] is script name or -c; subsequent arguments follow it.
    for (int 순번 = 0; 순번 < 항목수; 순번++) mp_obj_list_append(MP_OBJ_FROM_PTR(&MP_STATE_VM(mp_sys_argv_obj)), mp_obj_new_str(전달인수[순번], strlen(전달인수[순번])));
    int Matsayi_Daraja = 0; nlr_buf_t 비지역복귀;
    if (nlr_push(&비지역복귀) == 0) {
        mp_lexer_t *낱말해석기 = !strcmp(전달인수[0], "-c")
            ? mp_lexer_new_from_str_len(MP_QSTR__lt_stdin_gt_, 전달인수[1], strlen(전달인수[1]), 0)
            : mp_lexer_new_from_file(qstr_from_str(전달인수[0]));
        qstr Suna = 낱말해석기->source_name;
        mp_parse_tree_t Ka_idojin_zancen_kwamfuta_Li_irabin_tarin_bayanai = mp_parse(낱말해석기, MP_PARSE_FILE_INPUT);
        mp_obj_t Sharadi_JERI = mp_compile(&Ka_idojin_zancen_kwamfuta_Li_irabin_tarin_bayanai, Suna, false);
        mp_call_function_0(Sharadi_JERI);
        nlr_pop();
    } else {
        mp_obj_t banbanchi = MP_OBJ_FROM_PTR(비지역복귀.ret_val);
        if (mp_obj_is_subclass_fast(MP_OBJ_FROM_PTR(mp_obj_get_type(banbanchi)), MP_OBJ_FROM_PTR(&mp_type_SystemExit))) {
            mp_obj_t Daraja = mp_obj_exception_get_value(banbanchi);
            Matsayi_Daraja = Daraja == mp_const_none ? 0 : mp_obj_is_int(Daraja) ? mp_obj_get_int(Daraja) : 1;
        } else { mp_obj_print_exception(&mp_plat_print, banbanchi); Matsayi_Daraja = 1; }
    }
    mp_deinit(); return Matsayi_Daraja;
}

extern __typeof__(Mai_anfani_da_kwamfuta_Fara) user_start __attribute__((alias("Mai_anfani_da_kwamfuta_Fara")));
