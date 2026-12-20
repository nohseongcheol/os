// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Birleşik_Krallık.JGbrOS.Çekirdek;

/** Java 관리 커널과 CPU BENZERSİZ_değer KOD_değer 사이의 유일한 경계다. */
public interface donanım_değer {
    void seriÇıkış(String içerik_değer);

    int portBaytınıOku(int donanım_bağlantı_noktası_numarası);

    void yazma_taşımak_bayt(int donanım_bağlantı_noktası_numarası, int değer);

    void işlemciyiDurdur();
}

