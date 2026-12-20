/* Deliberate opt-in, limited Linux AArch64 syscall ABI. No Linux kernel/libc.
 * Included after native_system_call so the same pointer/FD checks are reused.
 */
static intptr_t chamadaDeSistemaLinux(usuário_quadro *Arquivo_entrada) {
    usuário_quadro foiTraduzido = *Arquivo_entrada;
    uintptr_t valorNumérico = Arquivo_entrada->registro_dados[8];
    switch (valorNumérico) {
    case 63: foiTraduzido.registro_dados[8] = 2; break;   /* read */
    case 64: foiTraduzido.registro_dados[8] = 1; break;   /* write */
    case 57: foiTraduzido.registro_dados[8] = 4; break;   /* close */
    case 62: foiTraduzido.registro_dados[8] = 5; break;   /* lseek */
    case 46: foiTraduzido.registro_dados[8] = 10; break;  /* ftruncate */
    case 82: foiTraduzido.registro_dados[8] = 12; break;  /* fsync */
    case 56:                              /* openat */
    case 35: {                            /* unlinkat, ordinary files */
        char caminho[65]; int valorDevolvido = copiar_caminho(Arquivo_entrada->registro_dados[1], caminho); if (valorDevolvido) return valorDevolvido;
        if ((int)Arquivo_entrada->registro_dados[0] != -100 && caminho[0] != '/') return -95;
        if (valorNumérico == 35 && Arquivo_entrada->registro_dados[2]) return -95;
        if (valorNumérico == 56 && (Arquivo_entrada->registro_dados[2] & ~(0x7fful | 0x80000ul))) return -95;
        foiTraduzido.registro_dados[8] = valorNumérico == 56 ? 3 : 11;
        foiTraduzido.registro_dados[0] = Arquivo_entrada->registro_dados[1];
        foiTraduzido.registro_dados[1] = Arquivo_entrada->registro_dados[2] & ~0x80000ul; /* O_CLOEXEC: no execve yet */
        foiTraduzido.registro_dados[2] = Arquivo_entrada->registro_dados[3];
        break;
    }
    case 214: {                           /* brk: failure returns old break */
        uintptr_t Anterior = heap_encerrar;
        foiTraduzido.registro_dados[8] = 8;
        intptr_t valorDevolvido = nativo_Sistema_Ligar(&foiTraduzido);
        return valorDevolvido < 0 ? (intptr_t)Anterior : valorDevolvido;
    }
    case 113: {                           /* clock_gettime, MONOTONIC only */
        if (Arquivo_entrada->registro_dados[0] != 1) return -22;
        if (!usuário_alcance(Arquivo_entrada->registro_dados[1], 16, 1)) return -14;
        uint64_t milissegundos = milissegundosDaPlaca(), VALOR[2] = {milissegundos / 1000, (milissegundos % 1000) * 1000000};
        memcpy((void *)Arquivo_entrada->registro_dados[1], VALOR, sizeof(VALOR)); return 0;
    }
    case 172:                             /* getpid */
    case 178: return proprietário_objeto + 1;            /* gettid: one native thread */
    default: return -38;                   /* ENOSYS; never use native numbers */
    }
    return nativo_Sistema_Ligar(&foiTraduzido);
}

static uintptr_t pilhaInicialDoLinux(uintptr_t ponto_de_entrada) {
    uintptr_t entradaDoTopo = usuário_encerrar, endereçosDaLista[8];
    for (unsigned índiceOrdinal = 0; índiceOrdinal < quantidadeDeArgumentosEncaminhados; índiceOrdinal++) {
        unsigned item_CONT_NÚM = comprimentoDoArgumentoEncaminhado[índiceOrdinal] + 1;
        entradaDoTopo -= item_CONT_NÚM; memcpy((void *)entradaDoTopo, argumentoEncaminhado[índiceOrdinal], item_CONT_NÚM); endereçosDaLista[índiceOrdinal] = entradaDoTopo;
    }
    /* argc, argv[], NULL, empty envp, AT_PAGESZ, AT_ENTRY, AT_NULL. */
    uintptr_t memória_de_pilha = (entradaDoTopo - (quantidadeDeArgumentosEncaminhados + 9) * sizeof(uint64_t)) & ~15ul;
    uint64_t *dados_cargo = (uint64_t *)memória_de_pilha;
    *dados_cargo++ = quantidadeDeArgumentosEncaminhados;
    for (unsigned índiceOrdinal = 0; índiceOrdinal < quantidadeDeArgumentosEncaminhados; índiceOrdinal++) *dados_cargo++ = endereçosDaLista[índiceOrdinal];
    *dados_cargo++ = 0; *dados_cargo++ = 0;
    *dados_cargo++ = 6; *dados_cargo++ = tamanho_da_página;
    *dados_cargo++ = 9; *dados_cargo++ = ponto_de_entrada;
    *dados_cargo++ = 0; *dados_cargo++ = 0;
    return memória_de_pilha;
}
