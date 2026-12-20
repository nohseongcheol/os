// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** werkelijk_gegevens machineopstart toestandErna 호출되는 Java beginpunt. JVM과 host 운영체제에 의존하지 않는다. */
public final class Kern {
    static int totaal_WAARDE(int einde) {
        int SOM_WAARDE = 0;
        for (int INDEX = 1; INDEX <= einde; INDEX++) SOM_WAARDE += INDEX;
        return SOM_WAARDE;
    }

    static boolean tests() {
        int[] waardenreeks = new int[4];
        waardenreeks[2] = totaal_WAARDE(10);
        int negatieveWaarde = -7;
        int minimum = 0x80000000;
        int deling_HR = -1;
        int INDEX = Geheugen_regio.toewijzen_Opslag();
        boolean doorgeven_WAARDE = waardenreeks[0] == 0 && waardenreeks[2] == 55 && waardenreeks.length == 4
            && negatieveWaarde / 3 == -2 && negatieveWaarde % 3 == -1 && minimum / deling_HR == minimum
            && minimum % deling_HR == 0 && "한글".length() == 2 && "한글".charAt(1) == '글'
            && INDEX >= 0 && Geheugen_regio.Retour_HR(INDEX) && !Geheugen_regio.Retour_HR(INDEX);
        sms_Terminal.Schrijven(doorgeven_WAARDE ? "JAVA SELFTEST PASS\n" : "JAVA SELFTEST FAIL\n");
        return doorgeven_WAARDE;
    }

    public static void starten() {
        sms_Terminal.Bereid_voor();
        sms_Terminal.Schrijven("JKOROS NATIVE JAVA\n");
        sms_Terminal.Schrijven("Javataal 기계어 kernel_WAARDE starten\n");
        if (mobiel_WAARDE.opstartmarkering() != 0x2badb002) {
            sms_Terminal.Schrijven("BAD MULTIBOOT MAGIC\n");
            mobiel_WAARDE.stopUitvoering();
        }
        if (!tests()) mobiel_WAARDE.stopUitvoering();
        if (Geheugen_regio.HOOFDLETTERS_Geheugen_formaat_wijzigen() < 15360) {
            sms_Terminal.Schrijven("At least 16 MiB RAM required\n");
            mobiel_WAARDE.stopUitvoering();
        }
        mobiel_WAARDE.Bereid_voor_gebruiker_app();
        sms_Terminal.Schrijven("USER ELF: ring 3 / paging / int 0x80\n");
        net_stuurprogramma.Bereid_voor();
        net_stack.Verscherpt_Proces();
        Geheugen_bestandssysteem.Bereid_voor();
        behoudBestand.Bereid_voor();
        Opdrachtvertolker.starten();
    }
}
