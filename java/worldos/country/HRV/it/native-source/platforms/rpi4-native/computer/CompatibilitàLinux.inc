/* Deliberate opt-in, limited Linux AArch64 syscall ABI. No Linux kernel/libc.
 * Included after native_system_call so the same pointer/FD checks are reused.
 */
static intptr_t chiamataDiSistemaLinux(USER_frame *File_voce) {
    USER_frame traduzioneCompletata = *File_voce;
    uintptr_t valoreNumerico = File_voce->registro_dati[8];
    switch (valoreNumerico) {
    case 63: traduzioneCompletata.registro_dati[8] = 2; break;   /* read */
    case 64: traduzioneCompletata.registro_dati[8] = 1; break;   /* write */
    case 57: traduzioneCompletata.registro_dati[8] = 4; break;   /* close */
    case 62: traduzioneCompletata.registro_dati[8] = 5; break;   /* lseek */
    case 46: traduzioneCompletata.registro_dati[8] = 10; break;  /* ftruncate */
    case 82: traduzioneCompletata.registro_dati[8] = 12; break;  /* fsync */
    case 56:                              /* openat */
    case 35: {                            /* unlinkat, ordinary files */
        char percorso[65]; int valoreRestituito = copiare_percorso(File_voce->registro_dati[1], percorso); if (valoreRestituito) return valoreRestituito;
        if ((int)File_voce->registro_dati[0] != -100 && percorso[0] != '/') return -95;
        if (valoreNumerico == 35 && File_voce->registro_dati[2]) return -95;
        if (valoreNumerico == 56 && (File_voce->registro_dati[2] & ~(0x7fful | 0x80000ul))) return -95;
        traduzioneCompletata.registro_dati[8] = valoreNumerico == 56 ? 3 : 11;
        traduzioneCompletata.registro_dati[0] = File_voce->registro_dati[1];
        traduzioneCompletata.registro_dati[1] = File_voce->registro_dati[2] & ~0x80000ul; /* O_CLOEXEC: no execve yet */
        traduzioneCompletata.registro_dati[2] = File_voce->registro_dati[3];
        break;
    }
    case 214: {                           /* brk: failure returns old break */
        uintptr_t Indietro = heap_chiudere;
        traduzioneCompletata.registro_dati[8] = 8;
        intptr_t valoreRestituito = nativo_Sistema_Chiama(&traduzioneCompletata);
        return valoreRestituito < 0 ? (intptr_t)Indietro : valoreRestituito;
    }
    case 113: {                           /* clock_gettime, MONOTONIC only */
        if (File_voce->registro_dati[0] != 1) return -22;
        if (!USER_intervallo(File_voce->registro_dati[1], 16, 1)) return -14;
        uint64_t millisecondo = millisecondiDellaScheda(), VALORE[2] = {millisecondo / 1000, (millisecondo % 1000) * 1000000};
        memcpy((void *)File_voce->registro_dati[1], VALORE, sizeof(VALORE)); return 0;
    }
    case 172:                             /* getpid */
    case 178: return proprietario_oggetto + 1;            /* gettid: one native thread */
    default: return -38;                   /* ENOSYS; never use native numbers */
    }
    return nativo_Sistema_Chiama(&traduzioneCompletata);
}

static uintptr_t pilaInizialeDiLinux(uintptr_t punto_di_ingresso) {
    uintptr_t voceInCima = USER_chiudere, indirizziDellElenco[8];
    for (unsigned indiceOrdinale = 0; indiceOrdinale < quantitàDiArgomentiInoltrati; indiceOrdinale++) {
        unsigned articolo_CONTA_NUMERI = lunghezzaDellArgomentoInoltrato[indiceOrdinale] + 1;
        voceInCima -= articolo_CONTA_NUMERI; memcpy((void *)voceInCima, argomentoInoltrato[indiceOrdinale], articolo_CONTA_NUMERI); indirizziDellElenco[indiceOrdinale] = voceInCima;
    }
    /* argc, argv[], NULL, empty envp, AT_PAGESZ, AT_ENTRY, AT_NULL. */
    uintptr_t memoria_a_pila = (voceInCima - (quantitàDiArgomentiInoltrati + 9) * sizeof(uint64_t)) & ~15ul;
    uint64_t *dati_funzione = (uint64_t *)memoria_a_pila;
    *dati_funzione++ = quantitàDiArgomentiInoltrati;
    for (unsigned indiceOrdinale = 0; indiceOrdinale < quantitàDiArgomentiInoltrati; indiceOrdinale++) *dati_funzione++ = indirizziDellElenco[indiceOrdinale];
    *dati_funzione++ = 0; *dati_funzione++ = 0;
    *dati_funzione++ = 6; *dati_funzione++ = dimensioni_della_pagina;
    *dati_funzione++ = 9; *dati_funzione++ = punto_di_ingresso;
    *dati_funzione++ = 0; *dati_funzione++ = 0;
    return memoria_a_pila;
}
