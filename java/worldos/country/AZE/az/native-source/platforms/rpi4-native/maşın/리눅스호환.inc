/* Deliberate opt-in, limited Linux AArch64 syscall ABI. No Linux kernel/libc.
 * Included after native_system_call so the same pointer/FD checks are reused.
 */
static intptr_t 리눅스체계호출(istifadəçi_kadr *fayl_daxiletmə) {
    istifadəçi_kadr 변환값 = *fayl_daxiletmə;
    uintptr_t 수치 = fayl_daxiletmə->qeydiyyatdan_keçmək_verilənlər[8];
    switch (수치) {
    case 63: 변환값.qeydiyyatdan_keçmək_verilənlər[8] = 2; break;   /* read */
    case 64: 변환값.qeydiyyatdan_keçmək_verilənlər[8] = 1; break;   /* write */
    case 57: 변환값.qeydiyyatdan_keçmək_verilənlər[8] = 4; break;   /* close */
    case 62: 변환값.qeydiyyatdan_keçmək_verilənlər[8] = 5; break;   /* lseek */
    case 46: 변환값.qeydiyyatdan_keçmək_verilənlər[8] = 10; break;  /* ftruncate */
    case 82: 변환값.qeydiyyatdan_keçmək_verilənlər[8] = 12; break;  /* fsync */
    case 56:                              /* openat */
    case 35: {                            /* unlinkat, ordinary files */
        char Cığır[65]; int 반환값 = nümunə_yol(fayl_daxiletmə->qeydiyyatdan_keçmək_verilənlər[1], Cığır); if (반환값) return 반환값;
        if ((int)fayl_daxiletmə->qeydiyyatdan_keçmək_verilənlər[0] != -100 && Cığır[0] != '/') return -95;
        if (수치 == 35 && fayl_daxiletmə->qeydiyyatdan_keçmək_verilənlər[2]) return -95;
        if (수치 == 56 && (fayl_daxiletmə->qeydiyyatdan_keçmək_verilənlər[2] & ~(0x7fful | 0x80000ul))) return -95;
        변환값.qeydiyyatdan_keçmək_verilənlər[8] = 수치 == 56 ? 3 : 11;
        변환값.qeydiyyatdan_keçmək_verilənlər[0] = fayl_daxiletmə->qeydiyyatdan_keçmək_verilənlər[1];
        변환값.qeydiyyatdan_keçmək_verilənlər[1] = fayl_daxiletmə->qeydiyyatdan_keçmək_verilənlər[2] & ~0x80000ul; /* O_CLOEXEC: no execve yet */
        변환값.qeydiyyatdan_keçmək_verilənlər[2] = fayl_daxiletmə->qeydiyyatdan_keçmək_verilənlər[3];
        break;
    }
    case 214: {                           /* brk: failure returns old break */
        uintptr_t 이전항목 = 동적기억끝;
        변환값.qeydiyyatdan_keçmək_verilənlər[8] = 8;
        intptr_t 반환값 = 자체체계호출(&변환값);
        return 반환값 < 0 ? (intptr_t)이전항목 : 반환값;
    }
    case 113: {                           /* clock_gettime, MONOTONIC only */
        if (fayl_daxiletmə->qeydiyyatdan_keçmək_verilənlər[0] != 1) return -22;
        if (!사용자범위(fayl_daxiletmə->qeydiyyatdan_keçmək_verilənlər[1], 16, 1)) return -14;
        uint64_t millisaniyə = 보드밀리초(), VALUE[2] = {millisaniyə / 1000, (millisaniyə % 1000) * 1000000};
        memcpy((void *)fayl_daxiletmə->qeydiyyatdan_keçmək_verilənlər[1], VALUE, sizeof(VALUE)); return 0;
    }
    case 172:                             /* getpid */
    case 178: return sahib_obyekt + 1;            /* gettid: one native thread */
    default: return -38;                   /* ENOSYS; never use native numbers */
    }
    return 자체체계호출(&변환값);
}

static uintptr_t 리눅스시작쌓임(uintptr_t daxiletmə_p) {
    uintptr_t 맨위 = istifadəçi_bitirmək, 주소목록[8];
    for (unsigned 순번 = 0; 순번 < 전달인수개수; 순번++) {
        unsigned element_COUNT = 전달인수길이[순번] + 1;
        맨위 -= element_COUNT; memcpy((void *)맨위, 전달인수[순번], element_COUNT); 주소목록[순번] = 맨위;
    }
    /* argc, argv[], NULL, empty envp, AT_PAGESZ, AT_ENTRY, AT_NULL. */
    uintptr_t Yığın_Yaddaş = (맨위 - (전달인수개수 + 9) * sizeof(uint64_t)) & ~15ul;
    uint64_t *verilənlər_yerinə_qoymaq = (uint64_t *)Yığın_Yaddaş;
    *verilənlər_yerinə_qoymaq++ = 전달인수개수;
    for (unsigned 순번 = 0; 순번 < 전달인수개수; 순번++) *verilənlər_yerinə_qoymaq++ = 주소목록[순번];
    *verilənlər_yerinə_qoymaq++ = 0; *verilənlər_yerinə_qoymaq++ = 0;
    *verilənlər_yerinə_qoymaq++ = 6; *verilənlər_yerinə_qoymaq++ = səhifənin_ölçüsü;
    *verilənlər_yerinə_qoymaq++ = 9; *verilənlər_yerinə_qoymaq++ = daxiletmə_p;
    *verilənlər_yerinə_qoymaq++ = 0; *verilənlər_yerinə_qoymaq++ = 0;
    return Yığın_Yaddaş;
}
