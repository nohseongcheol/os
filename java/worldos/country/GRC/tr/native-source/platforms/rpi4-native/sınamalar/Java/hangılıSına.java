// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Türkçe.Öz.Karakterler;
import Türkçe.Öz.dosya;
import Türkçe.Öz.girdi_Liste;
import Türkçe.Öz.sözlük;
import Türkçe.Öz.metinÇıktısı;
public class hangılıSına {
    public static void main(String[] a) throws Exception {
        String Selamlama = "안녕하세요 · 日本語 · العربية · 😀";
        metinÇıktısı.yazma_hat(Karakterler.şifre_çözmek_veri(Karakterler.kodlamak(Selamlama))); metinÇıktısı.sayıYaz(Karakterler.kod_öğesi_BAĞ_DEĞ_SAY("한글😀"));
        dosya.Yazma("한글자료.txt", Selamlama); metinÇıktısı.yazma_hat(dosya.Okuma("한글자료.txt"));
        girdi_Liste adListesi = new girdi_Liste(); adListesi.artı("가람"); adListesi.artı("누리"); metinÇıktısı.yazma_hat(adListesi.Okuma(1));
        sözlük anlam = new sözlük(); anlam.değerYaz("가람", "강"); System.gc(); metinÇıktısı.yazma_hat(anlam.BUL_girdi("가람"));
        try { Karakterler.şifre_çözmek_veri(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { metinÇıktısı.yazma_hat("UTF-8 hata reddetmek_değer"); }
        metinÇıktısı.yazma_hat("Türkçe kitaplık tamamMı");
    }
}
