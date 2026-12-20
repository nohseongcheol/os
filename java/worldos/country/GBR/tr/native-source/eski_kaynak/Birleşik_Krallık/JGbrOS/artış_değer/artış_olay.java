// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Birleşik_Krallık.JGbrOS.artış_değer;

public final class artış_olay {
    public enum Tip_değer {
        tuş_kapalı,
        tuşBırakıldı,
        fareHareketi,
        fareDüğmesineBasıldı,
        fareDüğmesiBırakıldı
    }

    private final Tip_değer olay_türü;
    private final int ilkDeğer;
    private final int SANİYE_değer;

    public artış_olay(Tip_değer olay_türü, int ilkDeğer, int SANİYE_değer) {
        this.olay_türü = olay_türü;
        this.ilkDeğer = ilkDeğer;
        this.SANİYE_değer = SANİYE_değer;
    }

    public Tip_değer olay_türü() {
        return olay_türü;
    }

    public int ilkDeğer() {
        return ilkDeğer;
    }

    public int SANİYE_değer() {
        return SANİYE_değer;
    }
}

