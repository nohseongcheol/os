/* Deliberate opt-in, limited Linux AArch64 syscall ABI. No Linux kernel/libc.
 * Included after native_system_call so the same pointer/FD checks are reused.
 */
static intptr_t linuxSistemÇağrısı(kullanıcı_kare *Dosya_girdi) {
    kullanıcı_kare çevrilmiş = *Dosya_girdi;
    uintptr_t sayısalDeğer = Dosya_girdi->yazmaç_veri[8];
    switch (sayısalDeğer) {
    case 63: çevrilmiş.yazmaç_veri[8] = 2; break;   /* read */
    case 64: çevrilmiş.yazmaç_veri[8] = 1; break;   /* write */
    case 57: çevrilmiş.yazmaç_veri[8] = 4; break;   /* close */
    case 62: çevrilmiş.yazmaç_veri[8] = 5; break;   /* lseek */
    case 46: çevrilmiş.yazmaç_veri[8] = 10; break;  /* ftruncate */
    case 82: çevrilmiş.yazmaç_veri[8] = 12; break;  /* fsync */
    case 56:                              /* openat */
    case 35: {                            /* unlinkat, ordinary files */
        char yol[65]; int dönenDeğer = örnek_yol(Dosya_girdi->yazmaç_veri[1], yol); if (dönenDeğer) return dönenDeğer;
        if ((int)Dosya_girdi->yazmaç_veri[0] != -100 && yol[0] != '/') return -95;
        if (sayısalDeğer == 35 && Dosya_girdi->yazmaç_veri[2]) return -95;
        if (sayısalDeğer == 56 && (Dosya_girdi->yazmaç_veri[2] & ~(0x7fful | 0x80000ul))) return -95;
        çevrilmiş.yazmaç_veri[8] = sayısalDeğer == 56 ? 3 : 11;
        çevrilmiş.yazmaç_veri[0] = Dosya_girdi->yazmaç_veri[1];
        çevrilmiş.yazmaç_veri[1] = Dosya_girdi->yazmaç_veri[2] & ~0x80000ul; /* O_CLOEXEC: no execve yet */
        çevrilmiş.yazmaç_veri[2] = Dosya_girdi->yazmaç_veri[3];
        break;
    }
    case 214: {                           /* brk: failure returns old break */
        uintptr_t Önceki = yığın_Bitiş;
        çevrilmiş.yazmaç_veri[8] = 8;
        intptr_t dönenDeğer = yerel_Sistem_Ara(&çevrilmiş);
        return dönenDeğer < 0 ? (intptr_t)Önceki : dönenDeğer;
    }
    case 113: {                           /* clock_gettime, MONOTONIC only */
        if (Dosya_girdi->yazmaç_veri[0] != 1) return -22;
        if (!kullanıcı_aralık(Dosya_girdi->yazmaç_veri[1], 16, 1)) return -14;
        uint64_t milisaniye = kartMilisaniyesi(), değer[2] = {milisaniye / 1000, (milisaniye % 1000) * 1000000};
        memcpy((void *)Dosya_girdi->yazmaç_veri[1], değer, sizeof(değer)); return 0;
    }
    case 172:                             /* getpid */
    case 178: return sahip_nesne + 1;            /* gettid: one native thread */
    default: return -38;                   /* ENOSYS; never use native numbers */
    }
    return yerel_Sistem_Ara(&çevrilmiş);
}

static uintptr_t linuxBaşlangıçYığını(uintptr_t giriş_noktası) {
    uintptr_t tepeGirdisi = kullanıcı_Bitiş, adresler[8];
    for (unsigned sıraDizini = 0; sıraDizini < iletilenArgümanSayısı; sıraDizini++) {
        unsigned öğe_BAĞ_DEĞ_SAY = iletilenArgümanUzunluğu[sıraDizini] + 1;
        tepeGirdisi -= öğe_BAĞ_DEĞ_SAY; memcpy((void *)tepeGirdisi, iletilenArgüman[sıraDizini], öğe_BAĞ_DEĞ_SAY); adresler[sıraDizini] = tepeGirdisi;
    }
    /* argc, argv[], NULL, empty envp, AT_PAGESZ, AT_ENTRY, AT_NULL. */
    uintptr_t yığın_belleği = (tepeGirdisi - (iletilenArgümanSayısı + 9) * sizeof(uint64_t)) & ~15ul;
    uint64_t *veri_konum = (uint64_t *)yığın_belleği;
    *veri_konum++ = iletilenArgümanSayısı;
    for (unsigned sıraDizini = 0; sıraDizini < iletilenArgümanSayısı; sıraDizini++) *veri_konum++ = adresler[sıraDizini];
    *veri_konum++ = 0; *veri_konum++ = 0;
    *veri_konum++ = 6; *veri_konum++ = sayfa_boyutu;
    *veri_konum++ = 9; *veri_konum++ = giriş_noktası;
    *veri_konum++ = 0; *veri_konum++ = 0;
    return yığın_belleği;
}
