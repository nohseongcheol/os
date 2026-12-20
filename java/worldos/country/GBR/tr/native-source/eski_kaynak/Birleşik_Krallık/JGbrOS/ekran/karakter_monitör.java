// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Birleşik_Krallık.JGbrOS.ekran;

import java.util.Arrays;

/** VGA Karakterler 방식과 같은 80x25 Karakterler ekran 모형이다. */
public final class karakter_monitör {
    public static final int genişliği = 80;
    public static final int boyu = 25;
    private final char[] karakterDeğerleri = new char[genişliği * boyu];
    private int yatayKonum;
    private int Dikey_konum;

    public karakter_monitör() {
        silmek_girdi();
    }

    public void metinÇıktısı(String içerik_değer) {
        for (int Dizin = 0; Dizin < içerik_değer.length(); Dizin++) {
            char Karakterler = içerik_değer.charAt(Dizin);
            if (Karakterler == '\n') {
                yatayKonum = 0;
                Dikey_konum++;
            } else {
                karakterYazdır(yatayKonum++, Dikey_konum, Karakterler);
            }
            if (yatayKonum >= genişliği) {
                yatayKonum = 0;
                Dikey_konum++;
            }
            if (Dikey_konum >= boyu) {
                yukarıKaydır();
            }
        }
    }

    public char Karakterler(int yatayKonum, int Dikey_konum) {
        doğrulamak_konum(yatayKonum, Dikey_konum);
        return karakterDeğerleri[Dikey_konum * genişliği + yatayKonum];
    }

    public void silmek_girdi() {
        Arrays.fill(karakterDeğerleri, ' ');
        yatayKonum = 0;
        Dikey_konum = 0;
    }

    private void karakterYazdır(int yatayKonum, int Dikey_konum, char Karakterler) {
        doğrulamak_konum(yatayKonum, Dikey_konum);
        karakterDeğerleri[Dikey_konum * genişliği + yatayKonum] = Karakterler;
    }

    private void yukarıKaydır() {
        System.arraycopy(karakterDeğerleri, genişliği, karakterDeğerleri, 0, genişliği * (boyu - 1));
        Arrays.fill(karakterDeğerleri, genişliği * (boyu - 1), karakterDeğerleri.length, ' ');
        Dikey_konum = boyu - 1;
    }

    private void doğrulamak_konum(int yatayKonum, int Dikey_konum) {
        if (yatayKonum < 0 || yatayKonum >= genişliği || Dikey_konum < 0 || Dikey_konum >= boyu) {
            throw new IllegalArgumentException("ekran 위치가 올바르지 않습니다.");
        }
    }
}

