// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Türkçe.Öz.Pencere;
import Türkçe.Öz.Etiket;
import Türkçe.Öz.metin_alanı;
import Türkçe.Öz.düğme;
import Türkçe.Öz.olay_sıra;
import Türkçe.Öz.metinÇıktısı;
import Türkçe.Öz.ÇalıştırılabilirGörev;
import Türkçe.Öz.EylemAlıcısı;
import Türkçe.Öz.Eylem_uyarı;

/** Öz 커널의 Swing Pencere: Türkçe artış_değer → düğme → BeniOku metin yenilemek. */
public class PencereÖrneği implements ÇalıştırılabilirGörev, EylemAlıcısı {
    private Pencere selamlamaPenceresi;
    private metin_alanı ad_Alan;
    private Etiket selamlamaMetni;
    private int selamlamaSayısı;

    public void açık_pencere() {
        selamlamaPenceresi = new Pencere("Türkçe Swing", 460, 300);
        selamlamaPenceresi.Ekle_öğe(new Etiket("Merhaba", 20, 20, 420, 28));
        ad_Alan = new metin_alanı("Türkçe", 20, 64, 420, 30);
        selamlamaMetni = new Etiket("Merhaba", 20, 152, 420, 28);
        selamlamaPenceresi.Ekle_öğe(ad_Alan);
        selamlamaPenceresi.Ekle_öğe(new düğme("selamla", 20, 108, 180, 32, this));
        selamlamaPenceresi.Ekle_öğe(selamlamaMetni);
        selamlamaPenceresi.Ekle_öğe(new Etiket("F9 / Shift+Space | X", 20, 204, 420, 28));
        selamlamaPenceresi.şov_pencere();
        metinÇıktısı.yazma_hat("GUI örnek Hazırlan: PencereÖrneği");
    }

    public void selamla() {
        selamlamaSayısı++;
        selamlamaMetni.yazma_SMS("Merhaba, " + ad_Alan.metniOku() + "님! (" + selamlamaSayısı + ")");
        metinÇıktısı.yazma_hat("GUI Selamlama: " + selamlamaMetni.metniOku());
    }

    public void Çalıştır() { açık_pencere(); }
    public void almak_Eylem(Eylem_uyarı uyarı) {
        metinÇıktısı.yazma_hat("Eylem uyarı: " + uyarı.komut_SMS());
        selamla();
    }
    public static void çalıştır() {
        olay_sıra.sonraÇağır(new PencereÖrneği());
    }
}
