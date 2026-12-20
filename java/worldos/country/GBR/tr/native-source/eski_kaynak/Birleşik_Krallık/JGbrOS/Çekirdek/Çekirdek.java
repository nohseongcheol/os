// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Birleşik_Krallık.JGbrOS.Çekirdek;

import Birleşik_Krallık.JGbrOS.Bellek_bölge.Bellek_yönetici;
import Birleşik_Krallık.JGbrOS.Bellek_bölge.sayfa_yönetici;
import Birleşik_Krallık.JGbrOS.artış_değer.artış_yönetici;
import Birleşik_Krallık.JGbrOS.göreviYap.işlem_değer;
import Birleşik_Krallık.JGbrOS.göreviYap.Scheduler;
import Birleşik_Krallık.JGbrOS.sistem_çağrısı.sistem_çağrısı;
import Birleşik_Krallık.JGbrOS.dosya_sistemi.Dosya_tanımlayıcı_tablo;
import Birleşik_Krallık.JGbrOS.dosya_sistemi.dosya_sistemi;

/** Java 관리 커널의 조립과 시작을 담당한다. */
public final class Çekirdek {
    private final donanım_değer cihaz_değer;
    private final Bellek_yönetici Bellek_bölge = new Bellek_yönetici(32 * 1024 * 1024);
    private final sayfa_yönetici sayfaYönetimi = new sayfa_yönetici();
    private final dosya_sistemi dosya_sistemi = new dosya_sistemi();
    private final Scheduler Scheduler = new Scheduler(sayfaYönetimi);
    private final artış_yönetici GirdiYönetimi = new artış_yönetici(256);
    private final işlem_değer ilkSüreç;
    private final sistem_çağrısı sistem_çağrısı;

    public Çekirdek(donanım_değer cihaz_değer) {
        this.cihaz_değer = cihaz_değer;
        ilkSüreç = Scheduler.ilkSüreç(new Dosya_tanımlayıcı_tablo(dosya_sistemi));
        sistem_çağrısı = new sistem_çağrısı(dosya_sistemi, sayfaYönetimi, Scheduler, cihaz_değer, GirdiYönetimi);
    }

    public void çalıştır() {
        cihaz_değer.seriÇıkış("=== JGbrOS 관리 çekirdek_değer ===\n");
    }

    public void yürütmek_adım() {
        cihaz_değer.işlemciyiDurdur();
    }

    public Bellek_yönetici Bellek_bölge() {
        return Bellek_bölge;
    }

    public sayfa_yönetici sayfaYönetimi() {
        return sayfaYönetimi;
    }

    public dosya_sistemi dosya_sistemi() {
        return dosya_sistemi;
    }

    public Scheduler Scheduler() {
        return Scheduler;
    }

    public artış_yönetici GirdiYönetimi() {
        return GirdiYönetimi;
    }

    public işlem_değer ilkSüreç() {
        return ilkSüreç;
    }

    public sistem_çağrısı sistem_çağrısı() {
        return sistem_çağrısı;
    }
}
