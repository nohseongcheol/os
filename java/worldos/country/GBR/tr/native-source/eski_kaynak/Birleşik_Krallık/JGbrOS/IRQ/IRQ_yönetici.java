// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Birleşik_Krallık.JGbrOS.IRQ;

import java.util.Arrays;

/** IDT의 Java 관리 측 işleyici 등록과 분배를 담당한다. */
public final class IRQ_yönetici {
    private final IRQ_işleyici[] işleyici_Liste = new IRQ_işleyici[256];
    private boolean Aktif;

    public void yazmaç_girdi(int Dizin, IRQ_işleyici işleyici) {
        sayıyıDoğrula(Dizin);
        işleyici_Liste[Dizin] = işleyici;
    }

    public void sürüm_Depolama(int Dizin) {
        sayıyıDoğrula(Dizin);
        işleyici_Liste[Dizin] = null;
    }

    public int dağıtmak_değer(int Dizin, int saklananYığınAdresi) {
        sayıyıDoğrula(Dizin);
        if (!Aktif) {
            return saklananYığınAdresi;
        }
        IRQ_işleyici işleyici = işleyici_Liste[Dizin];
        return işleyici == null ? saklananYığınAdresi : işleyici.işlem_değer_girdi(saklananYığınAdresi);
    }

    public void açmak() {
        Aktif = true;
    }

    public void devre_dışı_bırakmak() {
        Aktif = false;
    }

    public boolean bilgi_teknolojisi_Aktif() {
        return Aktif;
    }

    public void tümünüSerbestBırak() {
        Arrays.fill(işleyici_Liste, null);
    }

    private void sayıyıDoğrula(int Dizin) {
        if (Dizin < 0 || Dizin >= işleyici_Liste.length) {
            throw new IllegalArgumentException("IRQ 번호가 올바르지 않습니다.");
        }
    }
}

