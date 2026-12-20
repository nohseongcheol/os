/* Deliberate opt-in, limited Linux AArch64 syscall ABI. No Linux kernel/libc.
 * Included after native_system_call so the same pointer/FD checks are reused.
 */
static intptr_t 리눅스체계호출(korisnik_kadar *fajl_unos) {
    korisnik_kadar 변환값 = *fajl_unos;
    uintptr_t 수치 = fajl_unos->registrirati_podaci[8];
    switch (수치) {
    case 63: 변환값.registrirati_podaci[8] = 2; break;   /* read */
    case 64: 변환값.registrirati_podaci[8] = 1; break;   /* write */
    case 57: 변환값.registrirati_podaci[8] = 4; break;   /* close */
    case 62: 변환값.registrirati_podaci[8] = 5; break;   /* lseek */
    case 46: 변환값.registrirati_podaci[8] = 10; break;  /* ftruncate */
    case 82: 변환값.registrirati_podaci[8] = 12; break;  /* fsync */
    case 56:                              /* openat */
    case 35: {                            /* unlinkat, ordinary files */
        char Putanja[65]; int 반환값 = instanca_put(fajl_unos->registrirati_podaci[1], Putanja); if (반환값) return 반환값;
        if ((int)fajl_unos->registrirati_podaci[0] != -100 && Putanja[0] != '/') return -95;
        if (수치 == 35 && fajl_unos->registrirati_podaci[2]) return -95;
        if (수치 == 56 && (fajl_unos->registrirati_podaci[2] & ~(0x7fful | 0x80000ul))) return -95;
        변환값.registrirati_podaci[8] = 수치 == 56 ? 3 : 11;
        변환값.registrirati_podaci[0] = fajl_unos->registrirati_podaci[1];
        변환값.registrirati_podaci[1] = fajl_unos->registrirati_podaci[2] & ~0x80000ul; /* O_CLOEXEC: no execve yet */
        변환값.registrirati_podaci[2] = fajl_unos->registrirati_podaci[3];
        break;
    }
    case 214: {                           /* brk: failure returns old break */
        uintptr_t 이전항목 = 동적기억끝;
        변환값.registrirati_podaci[8] = 8;
        intptr_t 반환값 = 자체체계호출(&변환값);
        return 반환값 < 0 ? (intptr_t)이전항목 : 반환값;
    }
    case 113: {                           /* clock_gettime, MONOTONIC only */
        if (fajl_unos->registrirati_podaci[0] != 1) return -22;
        if (!사용자범위(fajl_unos->registrirati_podaci[1], 16, 1)) return -14;
        uint64_t milisekunda = 보드밀리초(), VALUE[2] = {milisekunda / 1000, (milisekunda % 1000) * 1000000};
        memcpy((void *)fajl_unos->registrirati_podaci[1], VALUE, sizeof(VALUE)); return 0;
    }
    case 172:                             /* getpid */
    case 178: return vlasnik_objekt + 1;            /* gettid: one native thread */
    default: return -38;                   /* ENOSYS; never use native numbers */
    }
    return 자체체계호출(&변환값);
}

static uintptr_t 리눅스시작쌓임(uintptr_t unos_p) {
    uintptr_t 맨위 = korisnik_završiti, 주소목록[8];
    for (unsigned 순번 = 0; 순번 < 전달인수개수; 순번++) {
        unsigned stavka_COUNT = 전달인수길이[순번] + 1;
        맨위 -= stavka_COUNT; memcpy((void *)맨위, 전달인수[순번], stavka_COUNT); 주소목록[순번] = 맨위;
    }
    /* argc, argv[], NULL, empty envp, AT_PAGESZ, AT_ENTRY, AT_NULL. */
    uintptr_t snop_Pohrana = (맨위 - (전달인수개수 + 9) * sizeof(uint64_t)) & ~15ul;
    uint64_t *podaci_položaj = (uint64_t *)snop_Pohrana;
    *podaci_položaj++ = 전달인수개수;
    for (unsigned 순번 = 0; 순번 < 전달인수개수; 순번++) *podaci_položaj++ = 주소목록[순번];
    *podaci_položaj++ = 0; *podaci_položaj++ = 0;
    *podaci_položaj++ = 6; *podaci_položaj++ = veličina_stranice;
    *podaci_položaj++ = 9; *podaci_položaj++ = unos_p;
    *podaci_položaj++ = 0; *podaci_položaj++ = 0;
    return snop_Pohrana;
}
