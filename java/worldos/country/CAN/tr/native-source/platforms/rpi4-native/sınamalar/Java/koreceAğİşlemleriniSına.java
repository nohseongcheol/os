// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Türkçe.Öz.*;

/** 동일 바이트코드를 OpenJDK와 Öz JVM에서 실행하는 iletişim 계약 sınamalar. */
public class koreceAğİşlemleriniSına {
    public static void main(String[] bağımsız_değişkenler) throws G_Ç_özel_durum {
        almak_taşımak taşımak_değer = cxn_taşıma.alıcıyıAç(0);
        cxn konuk_değer = cxn_taşıma.Aç("127.0.0.1", taşımak_değer.bağlantı_noktası_numarası());
        cxn sahip_tanımlayıcı = taşımak_değer.almak();
        konuk_değer.ZAMANAŞIMI(200); sahip_tanımlayıcı.ZAMANAŞIMI(200);
        Denetimler.zorunluTut(konuk_değer.Bağlı() && !konuk_değer.bilgi_teknolojisi_kapalı(), "Bağlan Durum_değer");
        Denetimler.zorunluTut(sahip_tanımlayıcı.bağlantı_noktası_numarası() == konuk_değer.yerel_bağlantı_noktası_numarası(), "eş_değer bağlantı_noktası_numarası");
        Denetimler.zorunluTut(konuk_değer.bağlantı_noktası_numarası() == sahip_tanımlayıcı.yerel_bağlantı_noktası_numarası(), "yerel_Scope bağlantı_noktası_numarası");
        giriş_akışı artış_değer = sahip_tanımlayıcı.artış_değer(); çıkış_akışı çıktı_sayfa = konuk_değer.metinÇıktısı();
        byte[] belge = Karakterler.kodlamak("한글 akış_değer");
        çıktı_sayfa.Yazma(belge, 0, belge.length); çıktı_sayfa.değerÜret();
        byte[] GETİRİ_SMS = new byte[belge.length];
        int okumaSayısı = 0;
        while (okumaSayısı < GETİRİ_SMS.length) {
            int ekOkuma = artış_değer.Okuma(GETİRİ_SMS, okumaSayısı, GETİRİ_SMS.length - okumaSayısı);
            Denetimler.zorunluTut(ekOkuma > 0, "예상하지 않은 dosya sonlanış"); okumaSayısı += ekOkuma;
        }
        Denetimler.zorunluTut(Karakterler.eşitMetin(Karakterler.şifre_çözmek_veri(GETİRİ_SMS), "한글 akış_değer"), "altParçaDeğeri 읽기와 Yazma");
        çıktı_sayfa.Yazma(new byte[] {17, 18});
        byte[] kısaTamsayıOku = new byte[2];
        int ilkOkuma = artış_değer.Okuma(kısaTamsayıOku);
        Denetimler.zorunluTut(ilkOkuma > 0 && kısaTamsayıOku[0] == 17, "DİZİ_değer Okuma");
        if (ilkOkuma == 1) kısaTamsayıOku[1] = (byte)artış_değer.Okuma();
        Denetimler.zorunluTut(kısaTamsayıOku[1] == 18, "kalanDeğeri Okuma");
        sahip_tanımlayıcı.metinÇıktısı().Yazma(255);
        Denetimler.zorunluTut(konuk_değer.artış_değer().Okuma() == 255, "kodlama_değer 없는 한 bayt_değer");
        çıktı_sayfa.Kapat();
        Denetimler.zorunluTut(konuk_değer.bilgi_teknolojisi_kapalı() && artış_değer.Okuma() == -1, "닫기와 dosya sonlanış");
        artış_değer.Kapat(); Denetimler.zorunluTut(sahip_tanımlayıcı.bilgi_teknolojisi_kapalı(), "artış_değer akış_değer Kapat");
        konuk_değer.Kapat(); sahip_tanımlayıcı.Kapat();
        taşımak_değer.ZAMANAŞIMI(15);
        boolean yürütme_ZAMANAŞIMI = false;
        try { taşımak_değer.almak(); } catch (bekle_ZAMANAŞIMI_özel_durum beklenenHata) { yürütme_ZAMANAŞIMI = true; }
        Denetimler.zorunluTut(yürütme_ZAMANAŞIMI, "almak_değer ZAMANAŞIMI");
        taşımak_değer.Kapat(); Denetimler.zorunluTut(taşımak_değer.bilgi_teknolojisi_kapalı(), "almak_taşımak Kapat");
        veri_birimi_Kanal alıcıUçNokta = veri_birimi_Kanal.Aç(0), göndericiUçNokta = veri_birimi_Kanal.Aç(0);
        alıcıUçNokta.ZAMANAŞIMI(200);
        göndericiUçNokta.göndermek("127.0.0.1", alıcıUçNokta.bağlantı_noktası_numarası(), "veri_birimi 한글");
        Denetimler.zorunluTut(Karakterler.eşitMetin(alıcıUçNokta.almak(), "veri_birimi 한글"), "veri_birimi 송수신");
        göndericiUçNokta.Kapat(); alıcıUçNokta.Kapat();
        Denetimler.zorunluTut(göndericiUçNokta.bilgi_teknolojisi_kapalı() && alıcıUçNokta.bilgi_teknolojisi_kapalı(), "veri_birimi Kapat");
        metinÇıktısı.yazma_hat("Türkçe iletişim doğrulamak: Bağlan veri_birimi akış_değer yürütme_ZAMANAŞIMI Kapat");
    }
}
