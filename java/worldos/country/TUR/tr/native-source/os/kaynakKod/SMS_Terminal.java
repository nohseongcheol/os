// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** COM1 seriDeğer 출력과 VGA 80x25 Karakterler ekran. 한글은 seriDeğer 단말에 UTF-8로 출력한다. */
public final class SMS_Terminal {
    static int yuva_girdi = 0;
    static int renk = 7;

    static void Hazırlan() {
        cihaz_değer.girdiÇıktıBaytıYaz(0x3f9, 0);
        cihaz_değer.girdiÇıktıBaytıYaz(0x3fb, 0x80);
        cihaz_değer.girdiÇıktıBaytıYaz(0x3f8, 1);
        cihaz_değer.girdiÇıktıBaytıYaz(0x3f9, 0);
        cihaz_değer.girdiÇıktıBaytıYaz(0x3fb, 3);
        cihaz_değer.girdiÇıktıBaytıYaz(0x3fa, 0xc7);
        cihaz_değer.girdiÇıktıBaytıYaz(0x3fc, 0x0b);
        silmek_girdi();
    }

    static void seriBayt(int değer) {
        int yinelemeSayısı = 100000;
        while ((cihaz_değer.girdiÇıktıBaytıOku(0x3fd) & 0x20) == 0 && yinelemeSayısı > 0) yinelemeSayısı--;
        if (yinelemeSayısı > 0) cihaz_değer.girdiÇıktıBaytıYaz(0x3f8, değer);
    }

    static void silmek_girdi() {
        for (int Dizin = 0; Dizin < 2000; Dizin++) {
            cihaz_değer.yazma_Bellek(0xb8000 + Dizin * 2, 32);
            cihaz_değer.yazma_Bellek(0xb8001 + Dizin * 2, renk);
        }
        yuva_girdi = 0;
        imleç_değer();
    }

    static void imleç_değer() {
        cihaz_değer.girdiÇıktıBaytıYaz(0x3d4, 14);
        cihaz_değer.girdiÇıktıBaytıYaz(0x3d5, yuva_girdi >> 8);
        cihaz_değer.girdiÇıktıBaytıYaz(0x3d4, 15);
        cihaz_değer.girdiÇıktıBaytıYaz(0x3d5, yuva_girdi & 255);
    }

    static void ekranKarakteri(int değer) {
        if (değer == 13) return;
        if (değer == 10) {
            yuva_girdi = (yuva_girdi / 80 + 1) * 80;
        } else if (değer == 8) {
            if (yuva_girdi > 0) {
                yuva_girdi--;
                cihaz_değer.yazma_Bellek(0xb8000 + yuva_girdi * 2, 32);
            }
        } else {
            cihaz_değer.yazma_Bellek(0xb8000 + yuva_girdi * 2, değer < 128 ? değer : '?');
            cihaz_değer.yazma_Bellek(0xb8001 + yuva_girdi * 2, renk);
            yuva_girdi++;
        }
        if (yuva_girdi >= 2000) {
            for (int Dizin = 0; Dizin < 3840; Dizin++)
                cihaz_değer.yazma_Bellek(0xb8000 + Dizin, cihaz_değer.belleğiOku(0xb80a0 + Dizin));
            for (int Dizin = 1920; Dizin < 2000; Dizin++) {
                cihaz_değer.yazma_Bellek(0xb8000 + Dizin * 2, 32);
                cihaz_değer.yazma_Bellek(0xb8001 + Dizin * 2, renk);
            }
            yuva_girdi = 1920;
        }
        imleç_değer();
    }

    static void Karakterler(int değer) {
        if (değer < 128) {
            if (değer == 10) seriBayt(13);
            seriBayt(değer);
        } else if (değer < 2048) {
            seriBayt(0xc0 | (değer >> 6));
            seriBayt(0x80 | (değer & 63));
        } else {
            seriBayt(0xe0 | (değer >> 12));
            seriBayt(0x80 | ((değer >> 6) & 63));
            seriBayt(0x80 | (değer & 63));
        }
        ekranKarakteri(değer);
    }

    static void Yazma(String içerik_değer) {
        for (int Dizin = 0; Dizin < içerik_değer.length(); Dizin++) Karakterler(içerik_değer.charAt(Dizin));
    }

    static void sayıYaz(int değer) {
        // 양수로 바꾸지 않으므로 Integer.MIN_VALUE도 안전하다.
        if (değer < 0) Karakterler('-');
        else değer = -değer;
        int konum_dizini = 1000000000;
        boolean çalıştır = false;
        while (konum_dizini > 0) {
            int rakam_değer = -(değer / konum_dizini);
            if (rakam_değer != 0 || çalıştır || konum_dizini == 1) {
                Karakterler('0' + rakam_değer);
                çalıştır = true;
            }
            değer %= konum_dizini;
            konum_dizini /= 10;
        }
    }

    static int seriOku() {
        if ((cihaz_değer.girdiÇıktıBaytıOku(0x3fd) & 1) != 0) return cihaz_değer.girdiÇıktıBaytıOku(0x3f8);
        return -1;
    }
}
