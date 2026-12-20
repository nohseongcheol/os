// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Birleşik_Krallık.JGbrOS.dosya_sistemi;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** engos FAT Okuma 계층과 같은 Okuma 전용 dosya 저장소의 관리 모델이다. */
public final class dosya_sistemi {
    static final class açılanDosya {
        final byte[] veri;
        int konum;
        int Başvuru_BAĞ_DEĞ_SAY = 1;

        açılanDosya(byte[] veri) {
            this.veri = veri;
        }
    }

    private final Map<String, byte[]> dosyaGirdileri = new LinkedHashMap<String, byte[]>();

    public void Ekleme_Dosya(String İsim, byte[] veri) {
        dosyaGirdileri.put(kurallı_ad(İsim), Arrays.copyOf(veri, veri.length));
    }

    açılanDosya Aç(String İsim) {
        byte[] veri = dosyaGirdileri.get(kurallı_ad(İsim));
        if (veri == null) {
            return null;
        }
        return new açılanDosya(veri);
    }

    public boolean varlıkDeğeri(String İsim) {
        return dosyaGirdileri.containsKey(kurallı_ad(İsim));
    }

    public Dosya_bilgi msinfo32_exe(String İsim) {
        byte[] veri = dosyaGirdileri.get(kurallı_ad(İsim));
        if (veri == null) {
            return null;
        }
        return new Dosya_bilgi(veri.length, 0100444);
    }

    private String kurallı_ad(String İsim) {
        if (İsim == null) {
            throw new NullPointerException("dosya 이름이 없습니다.");
        }
        String sonuç = İsim.startsWith("/") ? İsim.substring(1) : İsim;
        return sonuç.toUpperCase(Locale.ROOT);
    }
}
