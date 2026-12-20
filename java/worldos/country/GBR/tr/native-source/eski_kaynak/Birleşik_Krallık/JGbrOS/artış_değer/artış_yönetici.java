// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Birleşik_Krallık.JGbrOS.artış_değer;

import java.util.ArrayDeque;
import java.util.Queue;

/** 인터럽트와 관리 KOD_değer 사이에서 artış_değer 사건을 안전하게 넘긴다. */
public final class artış_yönetici {
    private final Queue<artış_olay> Etkinlikler_Liste = new ArrayDeque<artış_olay>();
    private final int enÇokOlaySayısı;
    private int düşürülenOlaySayısı;

    public artış_yönetici(int enÇokOlaySayısı) {
        if (enÇokOlaySayısı <= 0) {
            throw new IllegalArgumentException("Olay 수가 올바르지 않습니다.");
        }
        this.enÇokOlaySayısı = enÇokOlaySayısı;
    }

    public synchronized void tuş_kapalı(int tuş_veri) {
        değerYaz(new artış_olay(artış_olay.Tip_değer.tuş_kapalı, tuş_veri & 0xff, 0));
    }

    public synchronized void tuşBırakıldı(int tuş_veri) {
        değerYaz(new artış_olay(artış_olay.Tip_değer.tuşBırakıldı, tuş_veri & 0xff, 0));
    }

    public synchronized void fareHareketi(int yatayKonum, int Dikey_konum) {
        değerYaz(new artış_olay(artış_olay.Tip_değer.fareHareketi, yatayKonum, Dikey_konum));
    }

    public synchronized artış_olay Sonraki_olay() {
        return Etkinlikler_Liste.poll();
    }

    public synchronized int düşürülenOlaySayısı() {
        return düşürülenOlaySayısı;
    }

    private void değerYaz(artış_olay Olay) {
        if (Etkinlikler_Liste.size() == enÇokOlaySayısı) {
            Etkinlikler_Liste.poll();
            düşürülenOlaySayısı++;
        }
        Etkinlikler_Liste.offer(Olay);
    }
}

