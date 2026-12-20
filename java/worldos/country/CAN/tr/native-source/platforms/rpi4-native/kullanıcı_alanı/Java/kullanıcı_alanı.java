// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ARM64 EL0 Java araçlar 전용 SVC Bağlan. 기존 x86 araçlar 원문을 함께 빌드한다. */
public final class kullanıcı_alanı {
    public static native int açık_Dosya_tanımlayıcı(int[] İsim, int Ayarlar);
    public static native int dosyadanTekBaytOku(int tanımlayıcı_girdi);
    public static native int dosyayaTekBaytYaz(int tanımlayıcı_girdi, int değer);
    public static native int Kapat_Dosya_tanımlayıcı(int tanımlayıcı_girdi);
    public static native int dosyayıOku(int[] İsim, int[] veri);
    public static native int yazma_Dosya(int[] İsim, int[] veri, int süre_değer);
    public static native int Yazma(String metin);
    public static native int yazma_karakter_değer(int değer);
    public static native int argümanAdedi();
    public static native String bağımsız_değişkenler(int Dizin);
    public static native int araçNumarası();
    public static native int ekranBağlantısı(int Eylem, int Dizin, int birinciİşlenen, int SANİYE_işlenen, int üçüncüİşlenen, int dördüncüİşlenen);
    public static native int ekranMetni(int Dizin, int[] metin, int süre_değer);
    public static native int ekranGenişliği();
    public static native int ekranYüksekliği();
    public static native int akış_denetim(int Eylem, int tanımlayıcı_girdi, int değer);
    public static native int bağla_akış(int tanımlayıcı_girdi, int ADRES, int taşımak_değer);
    public static native int açık_ağ(int taşımak_değer);
    public static native int göndermek_ağ(int tanımlayıcı_girdi, int ADRES, int taşımak_değer, int[] veri, int süre_değer);
    public static native int almak_ağ(int tanımlayıcı_girdi, int[] veri, int süre_değer);
    public static native int ağ_taşımak(int tanımlayıcı_girdi);
    public static native int milisaniye();
    public static native int görüntüyüBekle();
    public static native int dikdörtgen(int yatayKonum, int Dikey_konum, int genişlikAralığı, int boyu, int renk);
}
