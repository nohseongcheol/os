#include "../Именование/ИменаСвязыванияМашинногоКода.h"
#include <string.h>
#include "py/builtin.h"
#include "py/compile.h"
#include "py/gc.h"
#include "py/mperrno.h"
#include "py/mphal.h"
#include "py/stackctrl.h"
#include "shared/runtime/gchelper.h"
#include "вызватьПодпрограмму.h"
static char динамическая_память[256 * 1024];
static char исходныеДанные[16385];
static char пересланныйАргумент[8][256];

// JSON이 사용하는 StringIO/BytesIO를 제공한다. 디스크 FileIO는 기존 русский API를 쓴다.
static mp_obj_t открыть_файл_объект(size_t товар_СЧЁТ, const mp_obj_t *аргументы, mp_map_t *выделение_ЗНАЧЕН) {
    (void)товар_СЧЁТ; (void)аргументы; (void)выделение_ЗНАЧЕН;
    mp_raise_msg(&mp_type_NotImplementedError, MP_ERROR_TEXT("use jkoros.read/write or Korean file API"));
}
MP_DEFINE_CONST_FUN_OBJ_KW(mp_builtin_open_obj, 1, открыть_файл_объект);

mp_uint_t mp_hal_stdout_tx_strn(const char *текст, size_t длина_ЗНАЧЕН) {
    intptr_t результат = вызватьПользовательскийКод(1, 1, (uintptr_t)текст, длина_ЗНАЧЕН, 0, 0, 0);
    return результат < 0 ? 0 : результат;
}
void mp_hal_stdout_tx_str(const char *строка_данные) { mp_hal_stdout_tx_strn(строка_данные, strlen(строка_данные)); }
void mp_hal_stdout_tx_strn_cooked(const char *строка_данные, size_t товар_СЧЁТ) { mp_hal_stdout_tx_strn(строка_данные, товар_СЧЁТ); }
void nlr_jump_fail(void *ЗНАЧЕН) {
    (void)ЗНАЧЕН;
    mp_hal_stdout_tx_str("MicroPython fatal exception\n");
    вызватьПользовательскийКод(6, 1, 0, 0, 0, 0, 0); for (;;) {}
}
void abort(void) { nlr_jump_fail(NULL); }
void gc_collect(void) { gc_collect_start(); gc_helper_collect_regs_and_stack(); gc_collect_end(); }
mp_import_stat_t mp_import_stat(const char *путь) {
    intptr_t Вид_ЗНАЧЕН = вызватьПользовательскийКод(18, (uintptr_t)путь, 0, 0, 0, 0, 0);
    return Вид_ЗНАЧЕН == 2 ? MP_IMPORT_STAT_DIR : Вид_ЗНАЧЕН == 1 ? MP_IMPORT_STAT_FILE : MP_IMPORT_STAT_NO_EXIST;
}
mp_lexer_t *mp_lexer_new_from_file(qstr файл_ввод_имя) {
    intptr_t дескриптор_файла = вызватьПользовательскийКод(3, (uintptr_t)qstr_str(файл_ввод_имя), 0, 0, 0, 0, 0);
    if (дескриптор_файла < 0) mp_raise_OSError(-дескриптор_файла);
    intptr_t ввод_СЧЁТ = вызватьПользовательскийКод(2, дескриптор_файла, (uintptr_t)исходныеДанные, 16384, 0, 0, 0);
    вызватьПользовательскийКод(4, дескриптор_файла, 0, 0, 0, 0, 0);
    if (ввод_СЧЁТ < 0) mp_raise_OSError(-ввод_СЧЁТ);
    исходныеДанные[ввод_СЧЁТ] = 0;
    // Parsing completes before execution/import can reuse this buffer.
    return mp_lexer_new_from_str_len(файл_ввод_имя, исходныеДанные, ввод_СЧЁТ, 0);
}
int пользователь_Пуск(int неИспользуется) {
    (void)неИспользуется;
    int ввод_СЧЁТ = вызватьПользовательскийКод(15, UINTPTR_MAX, 0, 0, 0, 0, 0);
    for (int порядковыйИндекс = 0; порядковыйИндекс < ввод_СЧЁТ; порядковыйИндекс++) вызватьПользовательскийКод(15, порядковыйИндекс, (uintptr_t)пересланныйАргумент[порядковыйИндекс], 256, 0, 0, 0);
    if (ввод_СЧЁТ >= 2 && !strcmp(пересланныйАргумент[0], "-m") && !strcmp(пересланныйАргумент[1], "pip")) {
        strcpy(пересланныйАргумент[0], "/lib/пакет.py");
        for (int порядковыйИндекс = 1; порядковыйИндекс < ввод_СЧЁТ - 1; порядковыйИндекс++) strcpy(пересланныйАргумент[порядковыйИндекс], пересланныйАргумент[порядковыйИндекс + 1]);
        ввод_СЧЁТ--;
    }
    if (!ввод_СЧЁТ || !strcmp(пересланныйАргумент[0], "--version")) {
        mp_hal_stdout_tx_str("MicroPython 1.24.1 / jkoros AArch64 EL0 (not CPython; integer build)\n");
        if (!ввод_СЧЁТ) mp_hal_stdout_tx_str("Usage: python FILE.py [ARGS] | python -c 'CODE'\n");
        return 0;
    }
    if (!strcmp(пересланныйАргумент[0], "-c") && ввод_СЧЁТ != 2) {
        mp_hal_stdout_tx_str("Usage: python -c 'CODE'\n"); return 2;
    }
    mp_stack_ctrl_init(); mp_stack_set_limit(48 * 1024);
    gc_init(динамическая_память, динамическая_память + sizeof(динамическая_память)); mp_init();
    mp_obj_list_append(mp_sys_path, mp_obj_new_str("/lib", 4));
    if (пересланныйАргумент[0][0] != '-') {
        const char *конец = NULL;
        for (const char *позиция_ИНДЕКС = пересланныйАргумент[0]; *позиция_ИНДЕКС; позиция_ИНДЕКС++) if (*позиция_ИНДЕКС == '/') конец = позиция_ИНДЕКС;
        if (конец) mp_obj_list_append(mp_sys_path, mp_obj_new_str(пересланныйАргумент[0], конец - пересланныйАргумент[0]));
    }
    // argv[0] is script name or -c; subsequent arguments follow it.
    for (int порядковыйИндекс = 0; порядковыйИндекс < ввод_СЧЁТ; порядковыйИндекс++) mp_obj_list_append(MP_OBJ_FROM_PTR(&MP_STATE_VM(mp_sys_argv_obj)), mp_obj_new_str(пересланныйАргумент[порядковыйИндекс], strlen(пересланныйАргумент[порядковыйИндекс])));
    int Состояние_ЗНАЧЕН = 0; nlr_buf_t нелокальныйВозврат;
    if (nlr_push(&нелокальныйВозврат) == 0) {
        mp_lexer_t *ЛексическийАнализатор = !strcmp(пересланныйАргумент[0], "-c")
            ? mp_lexer_new_from_str_len(MP_QSTR__lt_stdin_gt_, пересланныйАргумент[1], strlen(пересланныйАргумент[1]), 0)
            : mp_lexer_new_from_file(qstr_from_str(пересланныйАргумент[0]));
        qstr Название = ЛексическийАнализатор->source_name;
        mp_parse_tree_t синтаксис_дерево = mp_parse(ЛексическийАнализатор, MP_PARSE_FILE_INPUT);
        mp_obj_t последовательностьИнструкций = mp_compile(&синтаксис_дерево, Название, false);
        mp_call_function_0(последовательностьИнструкций);
        nlr_pop();
    } else {
        mp_obj_t исключение = MP_OBJ_FROM_PTR(нелокальныйВозврат.ret_val);
        if (mp_obj_is_subclass_fast(MP_OBJ_FROM_PTR(mp_obj_get_type(исключение)), MP_OBJ_FROM_PTR(&mp_type_SystemExit))) {
            mp_obj_t ЗНАЧЕН = mp_obj_exception_get_value(исключение);
            Состояние_ЗНАЧЕН = ЗНАЧЕН == mp_const_none ? 0 : mp_obj_is_int(ЗНАЧЕН) ? mp_obj_get_int(ЗНАЧЕН) : 1;
        } else { mp_obj_print_exception(&mp_plat_print, исключение); Состояние_ЗНАЧЕН = 1; }
    }
    mp_deinit(); return Состояние_ЗНАЧЕН;
}

extern __typeof__(пользователь_Пуск) user_start __attribute__((alias("пользователь_Пуск")));
