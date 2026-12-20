// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Birleşik_Krallık.JGbrOS.dosya_sistemi;

import java.util.HashMap;
import java.util.Map;

/** 과정마다 독립적인 서술자와 공유 가능한 열린 dosya 설명을 유지한다. */
public final class Dosya_tanımlayıcı_tablo {
    private static final int enBüyükTanımlayıcı = 32;

    private static final class tanımlayıcı_girdi {
        private final dosya_sistemi.açılanDosya açılanDosya;
        private boolean çalıştırmadaKapat;

        tanımlayıcı_girdi(dosya_sistemi.açılanDosya açılanDosya) {
            this.açılanDosya = açılanDosya;
        }
    }

    private final dosya_sistemi dosya_sistemi;
    private final Map<Integer, tanımlayıcı_girdi> tanımlayıcıGirdileri = new HashMap<Integer, tanımlayıcı_girdi>();

    public Dosya_tanımlayıcı_tablo(dosya_sistemi dosya_sistemi) {
        this.dosya_sistemi = dosya_sistemi;
    }

    public int Aç(String İsim) {
        dosya_sistemi.açılanDosya açılanDosya = dosya_sistemi.Aç(İsim);
        if (açılanDosya == null) {
            return -2;
        }
        int Dizin = boş_Dizin(3);
        if (Dizin < 0) {
            return -24;
        }
        tanımlayıcıGirdileri.put(Integer.valueOf(Dizin), new tanımlayıcı_girdi(açılanDosya));
        return Dizin;
    }

    public int Okuma(int Dizin, byte[] almak_hedef, int Boyut) {
        tanımlayıcı_girdi girdi_değer = tanımlayıcıGirdileri.get(Integer.valueOf(Dizin));
        if (girdi_değer == null) {
            return -9;
        }
        if (Boyut < 0 || Boyut > almak_hedef.length) {
            return -22;
        }
        int bölümdenKalanVeri = girdi_değer.açılanDosya.veri.length - girdi_değer.açılanDosya.konum;
        int okumaBoyutu = Math.min(Boyut, Math.max(bölümdenKalanVeri, 0));
        System.arraycopy(girdi_değer.açılanDosya.veri, girdi_değer.açılanDosya.konum, almak_hedef, 0, okumaBoyutu);
        girdi_değer.açılanDosya.konum += okumaBoyutu;
        return okumaBoyutu;
    }

    public int taşımak_konum(int Dizin, int ara, int işlem_kök) {
        tanımlayıcı_girdi girdi_değer = tanımlayıcıGirdileri.get(Integer.valueOf(Dizin));
        if (girdi_değer == null) {
            return -9;
        }
        int Arka_Plan_değer;
        if (işlem_kök == 0) {
            Arka_Plan_değer = 0;
        } else if (işlem_kök == 1) {
            Arka_Plan_değer = girdi_değer.açılanDosya.konum;
        } else if (işlem_kök == 2) {
            Arka_Plan_değer = girdi_değer.açılanDosya.veri.length;
        } else {
            return -22;
        }
        int yeniKonum = Arka_Plan_değer + ara;
        if (yeniKonum < 0) {
            return -22;
        }
        girdi_değer.açılanDosya.konum = yeniKonum;
        return yeniKonum;
    }

    public int Kapat(int Dizin) {
        tanımlayıcı_girdi girdi_değer = tanımlayıcıGirdileri.remove(Integer.valueOf(Dizin));
        if (girdi_değer == null) {
            return -9;
        }
        girdi_değer.açılanDosya.Başvuru_BAĞ_DEĞ_SAY--;
        return 0;
    }

    public int çoğaltılanTanımlayıcı(int Dizin, int enKüçükSayı) {
        tanımlayıcı_girdi girdi_değer = tanımlayıcıGirdileri.get(Integer.valueOf(Dizin));
        if (girdi_değer == null) {
            return -9;
        }
        int Yeni_Numara = boş_Dizin(enKüçükSayı);
        if (Yeni_Numara < 0) {
            return -24;
        }
        girdi_değer.açılanDosya.Başvuru_BAĞ_DEĞ_SAY++;
        tanımlayıcıGirdileri.put(Integer.valueOf(Yeni_Numara), new tanımlayıcı_girdi(girdi_değer.açılanDosya));
        return Yeni_Numara;
    }

    public int belirtilenKonumaÇoğalt(int Dizin, int Yeni_Numara) {
        if (Dizin == Yeni_Numara) {
            return tanımlayıcıGirdileri.containsKey(Integer.valueOf(Dizin)) ? Dizin : -9;
        }
        if (Yeni_Numara < 0 || Yeni_Numara >= enBüyükTanımlayıcı) {
            return -9;
        }
        tanımlayıcı_girdi asıl = tanımlayıcıGirdileri.get(Integer.valueOf(Dizin));
        if (asıl == null) {
            return -9;
        }
        if (tanımlayıcıGirdileri.containsKey(Integer.valueOf(Yeni_Numara))) {
            Kapat(Yeni_Numara);
        }
        asıl.açılanDosya.Başvuru_BAĞ_DEĞ_SAY++;
        tanımlayıcıGirdileri.put(Integer.valueOf(Yeni_Numara), new tanımlayıcı_girdi(asıl.açılanDosya));
        return Yeni_Numara;
    }

    public int çalıştırmadaKapatmayıAyarla(int Dizin, boolean değer) {
        tanımlayıcı_girdi girdi_değer = tanımlayıcıGirdileri.get(Integer.valueOf(Dizin));
        if (girdi_değer == null) {
            return -9;
        }
        girdi_değer.çalıştırmadaKapat = değer;
        return 0;
    }

    public int çalıştırmadaKapatDeğeri(int Dizin) {
        tanımlayıcı_girdi girdi_değer = tanımlayıcıGirdileri.get(Integer.valueOf(Dizin));
        if (girdi_değer == null) {
            return -9;
        }
        return girdi_değer.çalıştırmadaKapat ? 1 : 0;
    }

    public Dosya_bilgi msinfo32_exe(int Dizin) {
        if (Dizin >= 0 && Dizin <= 2) {
            return new Dosya_bilgi(0, 0020666);
        }
        tanımlayıcı_girdi girdi_değer = tanımlayıcıGirdileri.get(Integer.valueOf(Dizin));
        if (girdi_değer == null) {
            return null;
        }
        return new Dosya_bilgi(girdi_değer.açılanDosya.veri.length, 0100444);
    }

    public void çalıştırmadaKapat() {
        Integer[] sayıListesi = tanımlayıcıGirdileri.keySet().toArray(new Integer[0]);
        for (Integer Dizin : sayıListesi) {
            tanımlayıcı_girdi girdi_değer = tanımlayıcıGirdileri.get(Dizin);
            if (girdi_değer != null && girdi_değer.çalıştırmadaKapat) {
                Kapat(Dizin.intValue());
            }
        }
    }

    public boolean bilgi_teknolojisi_açık(int Dizin) {
        return tanımlayıcıGirdileri.containsKey(Integer.valueOf(Dizin));
    }

    public Dosya_tanımlayıcı_tablo kopya_değer() {
        Dosya_tanımlayıcı_tablo sonuç = new Dosya_tanımlayıcı_tablo(dosya_sistemi);
        for (Map.Entry<Integer, tanımlayıcı_girdi> girdi_değer : tanımlayıcıGirdileri.entrySet()) {
            girdi_değer.getValue().açılanDosya.Başvuru_BAĞ_DEĞ_SAY++;
            tanımlayıcı_girdi yeniTanımlayıcı = new tanımlayıcı_girdi(girdi_değer.getValue().açılanDosya);
            yeniTanımlayıcı.çalıştırmadaKapat = girdi_değer.getValue().çalıştırmadaKapat;
            sonuç.tanımlayıcıGirdileri.put(girdi_değer.getKey(), yeniTanımlayıcı);
        }
        return sonuç;
    }

    private int boş_Dizin(int enKüçükSayı) {
        for (int Dizin = Math.max(0, enKüçükSayı); Dizin < enBüyükTanımlayıcı; Dizin++) {
            if (!tanımlayıcıGirdileri.containsKey(Integer.valueOf(Dizin))) {
                return Dizin;
            }
        }
        return -1;
    }
}
