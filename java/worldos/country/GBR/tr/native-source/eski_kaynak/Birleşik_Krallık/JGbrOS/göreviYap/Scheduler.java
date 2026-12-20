// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Birleşik_Krallık.JGbrOS.göreviYap;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import Birleşik_Krallık.JGbrOS.Bellek_bölge.sayfa_yönetici;
import Birleşik_Krallık.JGbrOS.dosya_sistemi.Dosya_tanımlayıcı_tablo;

/** işlem_değer 식별자와 라운드로빈 Hazırlan 대기열을 관리한다. */
public final class Scheduler {
    private final sayfa_yönetici sayfaYönetimi;
    private final Map<Integer, işlem_değer> İşlem_Listesi = new HashMap<Integer, işlem_değer>();
    private final Queue<işlem_değer> hazırKuyruğu = new ArrayDeque<işlem_değer>();
    private int Sonraki_tanımlayıcı = 1;

    public Scheduler(sayfa_yönetici sayfaYönetimi) {
        this.sayfaYönetimi = sayfaYönetimi;
    }

    public işlem_değer ilkSüreç(Dosya_tanımlayıcı_tablo Dosya_tanımlayıcı) {
        işlem_değer yeniSüreç = new işlem_değer(ayırmak_tanımlayıcı(), 0, sayfaYönetimi.yeniAdresAlanı(), Dosya_tanımlayıcı);
        İşlem_Listesi.put(Integer.valueOf(yeniSüreç.tanımlayıcı_değer()), yeniSüreç);
        hazırKuyruğu.offer(yeniSüreç);
        return yeniSüreç;
    }

    public işlem_değer kopya_değer(işlem_değer ana_değer) {
        işlem_değer alt_değer = new işlem_değer(
                ayırmak_tanımlayıcı(),
                ana_değer.tanımlayıcı_değer(),
                sayfaYönetimi.yazarkenKopyalamaİleÇoğalt(ana_değer.adres_alanı()),
                ana_değer.Dosya_tanımlayıcı().kopya_değer());
        alt_değer.küme_program_mola(ana_değer.program_mola());
        İşlem_Listesi.put(Integer.valueOf(alt_değer.tanımlayıcı_değer()), alt_değer);
        hazırKuyruğu.offer(alt_değer);
        return alt_değer;
    }

    public işlem_değer Sonraki_işlem() {
        int çek_BAĞ_DEĞ_SAY = hazırKuyruğu.size();
        for (int Dizin = 0; Dizin < çek_BAĞ_DEĞ_SAY; Dizin++) {
            işlem_değer Sonraki_öğe = hazırKuyruğu.poll();
            if (Sonraki_öğe != null && (Sonraki_öğe.Durum_değer() == işlem_Durum.Hazırlan || Sonraki_öğe.Durum_değer() == işlem_Durum.yürütmek_komut)) {
                Sonraki_öğe.küme_Durum(işlem_Durum.yürütmek_komut);
                hazırKuyruğu.offer(Sonraki_öğe);
                return Sonraki_öğe;
            }
        }
        return null;
    }

    public int altSüreciBekle(işlem_değer ana_değer, int alt_tanımlayıcı, boolean engellemesiz) {
        for (işlem_değer aday : İşlem_Listesi.values()) {
            if (aday.ana_tanımlayıcı() != ana_değer.tanımlayıcı_değer()) {
                continue;
            }
            if (alt_tanımlayıcı > 0 && aday.tanımlayıcı_değer() != alt_tanımlayıcı) {
                continue;
            }
            if (aday.Durum_değer() == işlem_Durum.Çıkış_program) {
                int sonuç = (aday.çıkış_kodu() & 0xff) << 8;
                İşlem_Listesi.remove(Integer.valueOf(aday.tanımlayıcı_değer()));
                return sonuç;
            }
            return engellemesiz ? 0 : -11;
        }
        return -10;
    }

    public işlem_değer BUL_işlem(int tanımlayıcı_değer) {
        return İşlem_Listesi.get(Integer.valueOf(tanımlayıcı_değer));
    }

    private int ayırmak_tanımlayıcı() {
        return Sonraki_tanımlayıcı++;
    }
}
