// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** x86 명령과 물리 ADRES 접근만 담당하는 컴파일러의 제한된 native sınır_değer. */
public final class cihaz_değer {
    public static native int Dosya_Bellek();
    public static native int javaDosyaPaketi();
    public static native int javaDosyaPaketiBoyutu();
    public static native int girdiÇıktıBaytıOku(int Dizin);
    public static native void girdiÇıktıBaytıYaz(int Dizin, int değer);
    public static native int belleğiOku(int ADRES);
    public static native void yazma_Bellek(int ADRES, int değer);
    public static native int önyüklemeİşareti();
    public static native int önyüklemeBilgisi();
    public static native int DİZİ_kullanım();
    public static native void kısaSüreİşlemciyiBırak();
    public static native void yürütmeyiDurdur();
    public static native void Son_test(int değer);
    public static native int girdiÇıktıTamsayısıOku(int Dizin);
    public static native void girdiÇıktıTamsayısıYaz(int Dizin, int değer);
    public static native void girdiÇıktıKısaTamsayısıYaz(int Dizin, int değer);
    public static native int girdiÇıktıKısaTamsayısıOku(int Dizin);
    public static native void Hazırlan_kullanıcı_program();
    public static native void kullanıcı_takas_içindekiler();
    public static native int çalıştırma_kullanıcı_program(int girdi_ADRES, int işlenen_Yığın_ADRES);
    public static native int milisaniye();
    public static native int kullanıcınınKalanMilisaniyesi();
    public static native int yürütülebilir_paket_iş();
    public static native int yürütülebilir_paket_iş_boyutlandırmak();
    public static native int ağ_Bellek();
}
