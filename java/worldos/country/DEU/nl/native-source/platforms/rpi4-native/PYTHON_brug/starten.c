#include "../naamgeving/koppelnamenVanMachinecode.h"
#include <string.h>
#include "py/builtin.h"
#include "py/compile.h"
#include "py/gc.h"
#include "py/mperrno.h"
#include "py/mphal.h"
#include "py/stackctrl.h"
#include "shared/runtime/gchelper.h"
#include "roepAan.h"
static char dynamisch_geheugen[256 * 1024];
static char oorspronkelijkeGegevens[16385];
static char doorgestuurdArgument[8][256];

// JSON이 사용하는 StringIO/BytesIO를 제공한다. 디스크 FileIO는 기존 Nederlands API를 쓴다.
static mp_obj_t open_Bestand_object(size_t item_AANTAL, const mp_obj_t *argumenten, mp_map_t *selectie_WAARDE) {
    (void)item_AANTAL; (void)argumenten; (void)selectie_WAARDE;
    mp_raise_msg(&mp_type_NotImplementedError, MP_ERROR_TEXT("use jkoros.read/write or Korean file API"));
}
MP_DEFINE_CONST_FUN_OBJ_KW(mp_builtin_open_obj, 1, open_Bestand_object);

mp_uint_t mp_hal_stdout_tx_strn(const char *tekst, size_t tijdsduur_WAARDE) {
    intptr_t resultaat = doeGebruikersaanroep(1, 1, (uintptr_t)tekst, tijdsduur_WAARDE, 0, 0, 0);
    return resultaat < 0 ? 0 : resultaat;
}
void mp_hal_stdout_tx_str(const char *tekenreeks_gegevens) { mp_hal_stdout_tx_strn(tekenreeks_gegevens, strlen(tekenreeks_gegevens)); }
void mp_hal_stdout_tx_strn_cooked(const char *tekenreeks_gegevens, size_t item_AANTAL) { mp_hal_stdout_tx_strn(tekenreeks_gegevens, item_AANTAL); }
void nlr_jump_fail(void *WAARDE) {
    (void)WAARDE;
    mp_hal_stdout_tx_str("MicroPython fatal exception\n");
    doeGebruikersaanroep(6, 1, 0, 0, 0, 0, 0); for (;;) {}
}
void abort(void) { nlr_jump_fail(NULL); }
void gc_collect(void) { gc_collect_start(); gc_helper_collect_regs_and_stack(); gc_collect_end(); }
mp_import_stat_t mp_import_stat(const char *pad) {
    intptr_t soort_WAARDE = doeGebruikersaanroep(18, (uintptr_t)pad, 0, 0, 0, 0, 0);
    return soort_WAARDE == 2 ? MP_IMPORT_STAT_DIR : soort_WAARDE == 1 ? MP_IMPORT_STAT_FILE : MP_IMPORT_STAT_NO_EXIST;
}
mp_lexer_t *mp_lexer_new_from_file(qstr Bestand_invoer_naam) {
    intptr_t bestandsingang = doeGebruikersaanroep(3, (uintptr_t)qstr_str(Bestand_invoer_naam), 0, 0, 0, 0, 0);
    if (bestandsingang < 0) mp_raise_OSError(-bestandsingang);
    intptr_t invoer_AANTAL_8f7753a1 = doeGebruikersaanroep(2, bestandsingang, (uintptr_t)oorspronkelijkeGegevens, 16384, 0, 0, 0);
    doeGebruikersaanroep(4, bestandsingang, 0, 0, 0, 0, 0);
    if (invoer_AANTAL_8f7753a1 < 0) mp_raise_OSError(-invoer_AANTAL_8f7753a1);
    oorspronkelijkeGegevens[invoer_AANTAL_8f7753a1] = 0;
    // Parsing completes before execution/import can reuse this buffer.
    return mp_lexer_new_from_str_len(Bestand_invoer_naam, oorspronkelijkeGegevens, invoer_AANTAL_8f7753a1, 0);
}
int gebruiker_START(int ongebruikt) {
    (void)ongebruikt;
    int invoer_AANTAL_8f7753a1 = doeGebruikersaanroep(15, UINTPTR_MAX, 0, 0, 0, 0, 0);
    for (int rangindex = 0; rangindex < invoer_AANTAL_8f7753a1; rangindex++) doeGebruikersaanroep(15, rangindex, (uintptr_t)doorgestuurdArgument[rangindex], 256, 0, 0, 0);
    if (invoer_AANTAL_8f7753a1 >= 2 && !strcmp(doorgestuurdArgument[0], "-m") && !strcmp(doorgestuurdArgument[1], "pip")) {
        strcpy(doorgestuurdArgument[0], "/lib/bundel.py");
        for (int rangindex = 1; rangindex < invoer_AANTAL_8f7753a1 - 1; rangindex++) strcpy(doorgestuurdArgument[rangindex], doorgestuurdArgument[rangindex + 1]);
        invoer_AANTAL_8f7753a1--;
    }
    if (!invoer_AANTAL_8f7753a1 || !strcmp(doorgestuurdArgument[0], "--version")) {
        mp_hal_stdout_tx_str("MicroPython 1.24.1 / jkoros AArch64 EL0 (not CPython; integer build)\n");
        if (!invoer_AANTAL_8f7753a1) mp_hal_stdout_tx_str("Usage: python FILE.py [ARGS] | python -c 'CODE'\n");
        return 0;
    }
    if (!strcmp(doorgestuurdArgument[0], "-c") && invoer_AANTAL_8f7753a1 != 2) {
        mp_hal_stdout_tx_str("Usage: python -c 'CODE'\n"); return 2;
    }
    mp_stack_ctrl_init(); mp_stack_set_limit(48 * 1024);
    gc_init(dynamisch_geheugen, dynamisch_geheugen + sizeof(dynamisch_geheugen)); mp_init();
    mp_obj_list_append(mp_sys_path, mp_obj_new_str("/lib", 4));
    if (doorgestuurdArgument[0][0] != '-') {
        const char *einde = NULL;
        for (const char *plaatsingsindex = doorgestuurdArgument[0]; *plaatsingsindex; plaatsingsindex++) if (*plaatsingsindex == '/') einde = plaatsingsindex;
        if (einde) mp_obj_list_append(mp_sys_path, mp_obj_new_str(doorgestuurdArgument[0], einde - doorgestuurdArgument[0]));
    }
    // argv[0] is script name or -c; subsequent arguments follow it.
    for (int rangindex = 0; rangindex < invoer_AANTAL_8f7753a1; rangindex++) mp_obj_list_append(MP_OBJ_FROM_PTR(&MP_STATE_VM(mp_sys_argv_obj)), mp_obj_new_str(doorgestuurdArgument[rangindex], strlen(doorgestuurdArgument[rangindex])));
    int Status_WAARDE = 0; nlr_buf_t nietLokaleTerugkeer;
    if (nlr_push(&nietLokaleTerugkeer) == 0) {
        mp_lexer_t *LexicaleOntleder = !strcmp(doorgestuurdArgument[0], "-c")
            ? mp_lexer_new_from_str_len(MP_QSTR__lt_stdin_gt_, doorgestuurdArgument[1], strlen(doorgestuurdArgument[1]), 0)
            : mp_lexer_new_from_file(qstr_from_str(doorgestuurdArgument[0]));
        qstr Naam = LexicaleOntleder->source_name;
        mp_parse_tree_t syntaxis_structuur = mp_parse(LexicaleOntleder, MP_PARSE_FILE_INPUT);
        mp_obj_t instructie_REEKS = mp_compile(&syntaxis_structuur, Naam, false);
        mp_call_function_0(instructie_REEKS);
        nlr_pop();
    } else {
        mp_obj_t uitzondering = MP_OBJ_FROM_PTR(nietLokaleTerugkeer.ret_val);
        if (mp_obj_is_subclass_fast(MP_OBJ_FROM_PTR(mp_obj_get_type(uitzondering)), MP_OBJ_FROM_PTR(&mp_type_SystemExit))) {
            mp_obj_t WAARDE = mp_obj_exception_get_value(uitzondering);
            Status_WAARDE = WAARDE == mp_const_none ? 0 : mp_obj_is_int(WAARDE) ? mp_obj_get_int(WAARDE) : 1;
        } else { mp_obj_print_exception(&mp_plat_print, uitzondering); Status_WAARDE = 1; }
    }
    mp_deinit(); return Status_WAARDE;
}

extern __typeof__(gebruiker_START) user_start __attribute__((alias("gebruiker_START")));
