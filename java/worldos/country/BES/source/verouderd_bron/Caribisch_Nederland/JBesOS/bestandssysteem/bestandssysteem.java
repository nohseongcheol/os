// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Caribisch_Nederland.JBesOS.bestandssysteem;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** engos FAT Lezen 계층과 같은 Lezen 전용 bestand 저장소의 관리 모델이다. */
public final class bestandssysteem {
    static final class geopendBestand {
        final byte[] gegevens;
        int positie;
        int verwijzen_AANTAL = 1;

        geopendBestand(byte[] gegevens) {
            this.gegevens = gegevens;
        }
    }

    private final Map<String, byte[]> bestandsvermeldingen = new LinkedHashMap<String, byte[]>();

    public void toevoegen_Bestand(String Naam, byte[] gegevens) {
        bestandsvermeldingen.put(canonieke_naam(Naam), Arrays.copyOf(gegevens, gegevens.length));
    }

    geopendBestand Openen(String Naam) {
        byte[] gegevens = bestandsvermeldingen.get(canonieke_naam(Naam));
        if (gegevens == null) {
            return null;
        }
        return new geopendBestand(gegevens);
    }

    public boolean bestaanswaarde(String Naam) {
        return bestandsvermeldingen.containsKey(canonieke_naam(Naam));
    }

    public Bestand_info msinfo32_exe(String Naam) {
        byte[] gegevens = bestandsvermeldingen.get(canonieke_naam(Naam));
        if (gegevens == null) {
            return null;
        }
        return new Bestand_info(gegevens.length, 0100444);
    }

    private String canonieke_naam(String Naam) {
        if (Naam == null) {
            throw new NullPointerException("bestand 이름이 없습니다.");
        }
        String resultaat = Naam.startsWith("/") ? Naam.substring(1) : Naam;
        return resultaat.toUpperCase(Locale.ROOT);
    }
}
