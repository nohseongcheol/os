/* Deliberate opt-in, limited Linux AArch64 syscall ABI. No Linux kernel/libc.
 * Included after native_system_call so the same pointer/FD checks are reused.
 */
static intptr_t linuxSysteemaanroep(gebruiker_frame *Bestand_invoer) {
    gebruiker_frame vertaald = *Bestand_invoer;
    uintptr_t numeriekeWaarde = Bestand_invoer->register_gegevens[8];
    switch (numeriekeWaarde) {
    case 63: vertaald.register_gegevens[8] = 2; break;   /* read */
    case 64: vertaald.register_gegevens[8] = 1; break;   /* write */
    case 57: vertaald.register_gegevens[8] = 4; break;   /* close */
    case 62: vertaald.register_gegevens[8] = 5; break;   /* lseek */
    case 46: vertaald.register_gegevens[8] = 10; break;  /* ftruncate */
    case 82: vertaald.register_gegevens[8] = 12; break;  /* fsync */
    case 56:                              /* openat */
    case 35: {                            /* unlinkat, ordinary files */
        char pad[65]; int teruggegevenWaarde = kopiëren_pad(Bestand_invoer->register_gegevens[1], pad); if (teruggegevenWaarde) return teruggegevenWaarde;
        if ((int)Bestand_invoer->register_gegevens[0] != -100 && pad[0] != '/') return -95;
        if (numeriekeWaarde == 35 && Bestand_invoer->register_gegevens[2]) return -95;
        if (numeriekeWaarde == 56 && (Bestand_invoer->register_gegevens[2] & ~(0x7fful | 0x80000ul))) return -95;
        vertaald.register_gegevens[8] = numeriekeWaarde == 56 ? 3 : 11;
        vertaald.register_gegevens[0] = Bestand_invoer->register_gegevens[1];
        vertaald.register_gegevens[1] = Bestand_invoer->register_gegevens[2] & ~0x80000ul; /* O_CLOEXEC: no execve yet */
        vertaald.register_gegevens[2] = Bestand_invoer->register_gegevens[3];
        break;
    }
    case 214: {                           /* brk: failure returns old break */
        uintptr_t Vorige = heap_beëindigen;
        vertaald.register_gegevens[8] = 8;
        intptr_t teruggegevenWaarde = systeemeigen_Systeem_Bellen(&vertaald);
        return teruggegevenWaarde < 0 ? (intptr_t)Vorige : teruggegevenWaarde;
    }
    case 113: {                           /* clock_gettime, MONOTONIC only */
        if (Bestand_invoer->register_gegevens[0] != 1) return -22;
        if (!gebruiker_bereik(Bestand_invoer->register_gegevens[1], 16, 1)) return -14;
        uint64_t milliseconde = leesBordmilliseconden(), WAARDE[2] = {milliseconde / 1000, (milliseconde % 1000) * 1000000};
        memcpy((void *)Bestand_invoer->register_gegevens[1], WAARDE, sizeof(WAARDE)); return 0;
    }
    case 172:                             /* getpid */
    case 178: return eigenaar_object + 1;            /* gettid: one native thread */
    default: return -38;                   /* ENOSYS; never use native numbers */
    }
    return systeemeigen_Systeem_Bellen(&vertaald);
}

static uintptr_t linuxOpstartstapel(uintptr_t beginpunt) {
    uintptr_t bovensteVermelding = gebruiker_beëindigen, adressen[8];
    for (unsigned rangindex = 0; rangindex < aantalDoorgestuurdeArgumenten; rangindex++) {
        unsigned item_AANTAL = lengteVanDoorgestuurdArgument[rangindex] + 1;
        bovensteVermelding -= item_AANTAL; memcpy((void *)bovensteVermelding, doorgestuurdArgument[rangindex], item_AANTAL); adressen[rangindex] = bovensteVermelding;
    }
    /* argc, argv[], NULL, empty envp, AT_PAGESZ, AT_ENTRY, AT_NULL. */
    uintptr_t stapelgeheugen = (bovensteVermelding - (aantalDoorgestuurdeArgumenten + 9) * sizeof(uint64_t)) & ~15ul;
    uint64_t *gegevens_functie = (uint64_t *)stapelgeheugen;
    *gegevens_functie++ = aantalDoorgestuurdeArgumenten;
    for (unsigned rangindex = 0; rangindex < aantalDoorgestuurdeArgumenten; rangindex++) *gegevens_functie++ = adressen[rangindex];
    *gegevens_functie++ = 0; *gegevens_functie++ = 0;
    *gegevens_functie++ = 6; *gegevens_functie++ = paginaformaat;
    *gegevens_functie++ = 9; *gegevens_functie++ = beginpunt;
    *gegevens_functie++ = 0; *gegevens_functie++ = 0;
    return stapelgeheugen;
}
