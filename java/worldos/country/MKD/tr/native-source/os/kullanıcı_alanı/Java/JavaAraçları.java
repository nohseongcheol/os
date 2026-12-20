// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트 araçlar ortakDeğer metinÇıktısı 및 ASCII dosya İsim işlem_değer_girdi. */
public final class JavaAraçları {
    /** UTF-8 bayt_değer 배열을 같은 배열의 UTF-16 단위로 바꾼다. 잘못된 입력은 reddetmek_değer. */
    static int kaynağıÇöz(int[] veri, int süre_değer) {
        int Okuma = 0, Yazma = 0;
        if (süre_değer >= 3 && veri[0] == 239 && veri[1] == 187 && veri[2] == 191) Okuma = 3;
        while (Okuma < süre_değer) {
            int değer = veri[Okuma++], sayı = 0, en_az = 0;
            if (değer >= 194 && değer <= 223) { sayı = 1; en_az = 128; değer &= 31; }
            else if (değer >= 224 && değer <= 239) { sayı = 2; en_az = 2048; değer &= 15; }
            else if (değer >= 240 && değer <= 244) { sayı = 3; en_az = 65536; değer &= 7; }
            else if (değer >= 128 || değer < 0) return -1;
            if (sayı > süre_değer - Okuma) return -1;
            for (int i = 0; i < sayı; i++) {
                int Sonraki_öğe = veri[Okuma++]; if ((Sonraki_öğe & 192) != 128) return -1;
                değer = (değer << 6) | (Sonraki_öğe & 63);
            }
            if (değer < en_az || değer > 0x10ffff || (değer >= 0xd800 && değer <= 0xdfff)) return -1;
            if (değer >= 65536) { değer -= 65536; veri[Yazma++] = 0xd800 | (değer >> 10); veri[Yazma++] = 0xdc00 | (değer & 1023); }
            else veri[Yazma++] = değer;
        }
        return Yazma;
    }
    static void sayıYaz(int değer) {
        if (değer < 0) kullanıcı_alanı.yazma_karakter_değer('-'); else değer = -değer;
        int konum_dizini = 1000000000;
        boolean çalıştır = false;
        while (konum_dizini != 0) {
            int sayı = -(değer / konum_dizini);
            if (sayı != 0 || çalıştır || konum_dizini == 1) { kullanıcı_alanı.yazma_karakter_değer('0' + sayı); çalıştır = true; }
            değer %= konum_dizini; konum_dizini /= 10;
        }
    }
    static int İsim(int[] hedef_değer, String asıl) {
        if (asıl.length() >= hedef_değer.length) return -1;
        for (int sayı = 0; sayı < hedef_değer.length; sayı++) hedef_değer[sayı] = sayı < asıl.length() ? asıl.charAt(sayı) : 0;
        return asıl.length();
    }
    static boolean eşitMetin(String birinciİşlenen, String SANİYE_işlenen) {
        if (birinciİşlenen.length() != SANİYE_işlenen.length()) return false;
        for (int sayı = 0; sayı < birinciİşlenen.length(); sayı++) if (birinciİşlenen.charAt(sayı) != SANİYE_işlenen.charAt(sayı)) return false;
        return true;
    }
}
