/* Deliberate opt-in, limited Linux AArch64 syscall ABI. No Linux kernel/libc.
 * Included after native_system_call so the same pointer/FD checks are reused.
 */
static intptr_t 리눅스체계호출(Benotzer_Rumm *Fichier_Agab) {
    Benotzer_Rumm 변환값 = *Fichier_Agab;
    uintptr_t 수치 = Fichier_Agab->registréieren_Daten[8];
    switch (수치) {
    case 63: 변환값.registréieren_Daten[8] = 2; break;   /* read */
    case 64: 변환값.registréieren_Daten[8] = 1; break;   /* write */
    case 57: 변환값.registréieren_Daten[8] = 4; break;   /* close */
    case 62: 변환값.registréieren_Daten[8] = 5; break;   /* lseek */
    case 46: 변환값.registréieren_Daten[8] = 10; break;  /* ftruncate */
    case 82: 변환값.registréieren_Daten[8] = 12; break;  /* fsync */
    case 56:                              /* openat */
    case 35: {                            /* unlinkat, ordinary files */
        char Wee[65]; int 반환값 = Instanz_Wee(Fichier_Agab->registréieren_Daten[1], Wee); if (반환값) return 반환값;
        if ((int)Fichier_Agab->registréieren_Daten[0] != -100 && Wee[0] != '/') return -95;
        if (수치 == 35 && Fichier_Agab->registréieren_Daten[2]) return -95;
        if (수치 == 56 && (Fichier_Agab->registréieren_Daten[2] & ~(0x7fful | 0x80000ul))) return -95;
        변환값.registréieren_Daten[8] = 수치 == 56 ? 3 : 11;
        변환값.registréieren_Daten[0] = Fichier_Agab->registréieren_Daten[1];
        변환값.registréieren_Daten[1] = Fichier_Agab->registréieren_Daten[2] & ~0x80000ul; /* O_CLOEXEC: no execve yet */
        변환값.registréieren_Daten[2] = Fichier_Agab->registréieren_Daten[3];
        break;
    }
    case 214: {                           /* brk: failure returns old break */
        uintptr_t 이전항목 = 동적기억끝;
        변환값.registréieren_Daten[8] = 8;
        intptr_t 반환값 = 자체체계호출(&변환값);
        return 반환값 < 0 ? (intptr_t)이전항목 : 반환값;
    }
    case 113: {                           /* clock_gettime, MONOTONIC only */
        if (Fichier_Agab->registréieren_Daten[0] != 1) return -22;
        if (!사용자범위(Fichier_Agab->registréieren_Daten[1], 16, 1)) return -14;
        uint64_t Millisekonn = 보드밀리초(), VALUE[2] = {Millisekonn / 1000, (Millisekonn % 1000) * 1000000};
        memcpy((void *)Fichier_Agab->registréieren_Daten[1], VALUE, sizeof(VALUE)); return 0;
    }
    case 172:                             /* getpid */
    case 178: return Besëtzer_Objet + 1;            /* gettid: one native thread */
    default: return -38;                   /* ENOSYS; never use native numbers */
    }
    return 자체체계호출(&변환값);
}

static uintptr_t 리눅스시작쌓임(uintptr_t Agab_Punkt) {
    uintptr_t 맨위 = Benotzer_bëennegen, 주소목록[8];
    for (unsigned 순번 = 0; 순번 < 전달인수개수; 순번++) {
        unsigned Element_COUNT = 전달인수길이[순번] + 1;
        맨위 -= Element_COUNT; memcpy((void *)맨위, 전달인수[순번], Element_COUNT); 주소목록[순번] = 맨위;
    }
    /* argc, argv[], NULL, empty envp, AT_PAGESZ, AT_ENTRY, AT_NULL. */
    uintptr_t Stapel_Späicher = (맨위 - (전달인수개수 + 9) * sizeof(uint64_t)) & ~15ul;
    uint64_t *Daten_positionéieren = (uint64_t *)Stapel_Späicher;
    *Daten_positionéieren++ = 전달인수개수;
    for (unsigned 순번 = 0; 순번 < 전달인수개수; 순번++) *Daten_positionéieren++ = 주소목록[순번];
    *Daten_positionéieren++ = 0; *Daten_positionéieren++ = 0;
    *Daten_positionéieren++ = 6; *Daten_positionéieren++ = Säitegréisst;
    *Daten_positionéieren++ = 9; *Daten_positionéieren++ = Agab_Punkt;
    *Daten_positionéieren++ = 0; *Daten_positionéieren++ = 0;
    return Stapel_Späicher;
}
