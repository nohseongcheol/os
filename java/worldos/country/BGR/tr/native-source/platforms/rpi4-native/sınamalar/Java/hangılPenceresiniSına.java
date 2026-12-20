// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Türkçe.Öz.Pencere;
import Türkçe.Öz.ekran_öğesi;
import Türkçe.Öz.*;

public class hangılPenceresiniSına implements ÇalıştırılabilirGörev, EylemAlıcısı {
    Pencere ekran;
    Etiket BeniOku;
    metin_alanı artış_değer;
    public void Çalıştır() {
        Denetimler.zorunluTut(olay_sıra.olayDağıtılıyorMu(), "Türkçe ekran göreviYap 큐");
        ekran = new Pencere("Türkçe kitaplık Pencere", 400, 280);
        BeniOku = ekran_öğesi.etiket_değer("한글로 Java 코딩", 20, 20, 340, 30);
        artış_değer = ekran_öğesi.metin_alanı("İsim", 20, 65, 340, 30);
        ekran.Ekle_öğe(BeniOku);
        ekran.Ekle_öğe(artış_değer);
        ekran.Ekle_öğe(ekran_öğesi.düğme("selamla", 20, 110, 180, 32, this));
        ekran.şov_pencere();
        metinÇıktısı.yazma_hat("KOREAN SWING READY");
    }
    public void almak_Eylem(Eylem_uyarı Olay) {
        Denetimler.zorunluTut(olay_sıra.olayDağıtılıyorMu(), "Türkçe Eylem 되부름");
        Denetimler.zorunluTut(Olay.Dizin() == 1001 && Olay.olay_kaynağı() instanceof düğme, "Türkçe Olay 객체와 origin_değer");
        Denetimler.zorunluTut(!((Object)Olay.olay_kaynağı() instanceof javax.swing.JButton), "표준 단추와 독립된 biçim_değer");
        Denetimler.zorunluTut(!((Object)Olay instanceof java.awt.event.ActionEvent), "표준 사건과 독립된 biçim_değer");
        BeniOku.yazma_SMS("안녕하세요 " + artış_değer.metniOku());
        metinÇıktısı.yazma_hat("KOREAN SWING CLICK " + artış_değer.metniOku());
    }
    public static void main(String[] bağımsız_değişkenler) {
        olay_sıra.sonraÇağır(new hangılPenceresiniSına());
    }
}
