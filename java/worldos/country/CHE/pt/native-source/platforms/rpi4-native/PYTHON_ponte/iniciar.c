#include "../Nomenclatura/NomesDeLigaçãoMáquina.h"
#include <string.h>
#include "py/builtin.h"
#include "py/compile.h"
#include "py/gc.h"
#include "py/mperrno.h"
#include "py/mphal.h"
#include "py/stackctrl.h"
#include "shared/runtime/gchelper.h"
#include "invocarRotina.h"
static char memória_dinâmica[256 * 1024];
static char dadosDeOrigem[16385];
static char argumentoEncaminhado[8][256];

// JSON이 사용하는 StringIO/BytesIO를 제공한다. 디스크 FileIO는 기존 Português API를 쓴다.
static mp_obj_t abrir_Arquivo_objeto(size_t item_CONT_NÚM, const mp_obj_t *argumentos, mp_map_t *seleção_VALOR) {
    (void)item_CONT_NÚM; (void)argumentos; (void)seleção_VALOR;
    mp_raise_msg(&mp_type_NotImplementedError, MP_ERROR_TEXT("use jkoros.read/write or Korean file API"));
}
MP_DEFINE_CONST_FUN_OBJ_KW(mp_builtin_open_obj, 1, abrir_Arquivo_objeto);

mp_uint_t mp_hal_stdout_tx_strn(const char *texto, size_t duração_VALOR) {
    intptr_t resultado = invocarCódigoDoUtilizador(1, 1, (uintptr_t)texto, duração_VALOR, 0, 0, 0);
    return resultado < 0 ? 0 : resultado;
}
void mp_hal_stdout_tx_str(const char *cadeia_dados) { mp_hal_stdout_tx_strn(cadeia_dados, strlen(cadeia_dados)); }
void mp_hal_stdout_tx_strn_cooked(const char *cadeia_dados, size_t item_CONT_NÚM) { mp_hal_stdout_tx_strn(cadeia_dados, item_CONT_NÚM); }
void nlr_jump_fail(void *VALOR) {
    (void)VALOR;
    mp_hal_stdout_tx_str("MicroPython fatal exception\n");
    invocarCódigoDoUtilizador(6, 1, 0, 0, 0, 0, 0); for (;;) {}
}
void abort(void) { nlr_jump_fail(NULL); }
void gc_collect(void) { gc_collect_start(); gc_helper_collect_regs_and_stack(); gc_collect_end(); }
mp_import_stat_t mp_import_stat(const char *caminho) {
    intptr_t Tipo_VALOR = invocarCódigoDoUtilizador(18, (uintptr_t)caminho, 0, 0, 0, 0, 0);
    return Tipo_VALOR == 2 ? MP_IMPORT_STAT_DIR : Tipo_VALOR == 1 ? MP_IMPORT_STAT_FILE : MP_IMPORT_STAT_NO_EXIST;
}
mp_lexer_t *mp_lexer_new_from_file(qstr Arquivo_entrada_nome) {
    intptr_t identificador_de_arquivo = invocarCódigoDoUtilizador(3, (uintptr_t)qstr_str(Arquivo_entrada_nome), 0, 0, 0, 0, 0);
    if (identificador_de_arquivo < 0) mp_raise_OSError(-identificador_de_arquivo);
    intptr_t entrada_CONT_NÚM_8f7753a1 = invocarCódigoDoUtilizador(2, identificador_de_arquivo, (uintptr_t)dadosDeOrigem, 16384, 0, 0, 0);
    invocarCódigoDoUtilizador(4, identificador_de_arquivo, 0, 0, 0, 0, 0);
    if (entrada_CONT_NÚM_8f7753a1 < 0) mp_raise_OSError(-entrada_CONT_NÚM_8f7753a1);
    dadosDeOrigem[entrada_CONT_NÚM_8f7753a1] = 0;
    // Parsing completes before execution/import can reuse this buffer.
    return mp_lexer_new_from_str_len(Arquivo_entrada_nome, dadosDeOrigem, entrada_CONT_NÚM_8f7753a1, 0);
}
int usuário_START(int semUtilização) {
    (void)semUtilização;
    int entrada_CONT_NÚM_8f7753a1 = invocarCódigoDoUtilizador(15, UINTPTR_MAX, 0, 0, 0, 0, 0);
    for (int índiceOrdinal = 0; índiceOrdinal < entrada_CONT_NÚM_8f7753a1; índiceOrdinal++) invocarCódigoDoUtilizador(15, índiceOrdinal, (uintptr_t)argumentoEncaminhado[índiceOrdinal], 256, 0, 0, 0);
    if (entrada_CONT_NÚM_8f7753a1 >= 2 && !strcmp(argumentoEncaminhado[0], "-m") && !strcmp(argumentoEncaminhado[1], "pip")) {
        strcpy(argumentoEncaminhado[0], "/lib/grupo.py");
        for (int índiceOrdinal = 1; índiceOrdinal < entrada_CONT_NÚM_8f7753a1 - 1; índiceOrdinal++) strcpy(argumentoEncaminhado[índiceOrdinal], argumentoEncaminhado[índiceOrdinal + 1]);
        entrada_CONT_NÚM_8f7753a1--;
    }
    if (!entrada_CONT_NÚM_8f7753a1 || !strcmp(argumentoEncaminhado[0], "--version")) {
        mp_hal_stdout_tx_str("MicroPython 1.24.1 / jkoros AArch64 EL0 (not CPython; integer build)\n");
        if (!entrada_CONT_NÚM_8f7753a1) mp_hal_stdout_tx_str("Usage: python FILE.py [ARGS] | python -c 'CODE'\n");
        return 0;
    }
    if (!strcmp(argumentoEncaminhado[0], "-c") && entrada_CONT_NÚM_8f7753a1 != 2) {
        mp_hal_stdout_tx_str("Usage: python -c 'CODE'\n"); return 2;
    }
    mp_stack_ctrl_init(); mp_stack_set_limit(48 * 1024);
    gc_init(memória_dinâmica, memória_dinâmica + sizeof(memória_dinâmica)); mp_init();
    mp_obj_list_append(mp_sys_path, mp_obj_new_str("/lib", 4));
    if (argumentoEncaminhado[0][0] != '-') {
        const char *extremoFinal = NULL;
        for (const char *cargo_ÍNDICE = argumentoEncaminhado[0]; *cargo_ÍNDICE; cargo_ÍNDICE++) if (*cargo_ÍNDICE == '/') extremoFinal = cargo_ÍNDICE;
        if (extremoFinal) mp_obj_list_append(mp_sys_path, mp_obj_new_str(argumentoEncaminhado[0], extremoFinal - argumentoEncaminhado[0]));
    }
    // argv[0] is script name or -c; subsequent arguments follow it.
    for (int índiceOrdinal = 0; índiceOrdinal < entrada_CONT_NÚM_8f7753a1; índiceOrdinal++) mp_obj_list_append(MP_OBJ_FROM_PTR(&MP_STATE_VM(mp_sys_argv_obj)), mp_obj_new_str(argumentoEncaminhado[índiceOrdinal], strlen(argumentoEncaminhado[índiceOrdinal])));
    int Estado_VALOR = 0; nlr_buf_t retornoNãoLocal;
    if (nlr_push(&retornoNãoLocal) == 0) {
        mp_lexer_t *AnalisadorDePalavras = !strcmp(argumentoEncaminhado[0], "-c")
            ? mp_lexer_new_from_str_len(MP_QSTR__lt_stdin_gt_, argumentoEncaminhado[1], strlen(argumentoEncaminhado[1]), 0)
            : mp_lexer_new_from_file(qstr_from_str(argumentoEncaminhado[0]));
        qstr Nome = AnalisadorDePalavras->source_name;
        mp_parse_tree_t sintaxe_árvore = mp_parse(AnalisadorDePalavras, MP_PARSE_FILE_INPUT);
        mp_obj_t instrução_SEQUÊNCIA = mp_compile(&sintaxe_árvore, Nome, false);
        mp_call_function_0(instrução_SEQUÊNCIA);
        nlr_pop();
    } else {
        mp_obj_t exceção = MP_OBJ_FROM_PTR(retornoNãoLocal.ret_val);
        if (mp_obj_is_subclass_fast(MP_OBJ_FROM_PTR(mp_obj_get_type(exceção)), MP_OBJ_FROM_PTR(&mp_type_SystemExit))) {
            mp_obj_t VALOR = mp_obj_exception_get_value(exceção);
            Estado_VALOR = VALOR == mp_const_none ? 0 : mp_obj_is_int(VALOR) ? mp_obj_get_int(VALOR) : 1;
        } else { mp_obj_print_exception(&mp_plat_print, exceção); Estado_VALOR = 1; }
    }
    mp_deinit(); return Estado_VALOR;
}

extern __typeof__(usuário_START) user_start __attribute__((alias("usuário_START")));
