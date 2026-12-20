// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** scherm knippen_WAARDE·띠 합성·wijzer 밑그림을 관리한다. werkelijk_gegevens scherm Geheugen_gegevens 접근은 보드가 담당한다. */
public final class Beeldbuffersamensteller {
    static int breedte, hoogte_WAARDE, bezigMetSamenstellen, LINKS_grens_WAARDE, HOOFDLETTERS_grens, recht_grens_WAARDE, KLEINE_LETTERS_grens_WAARDE;
    static int wijzer_X, wijzer_Y, wijzer_vorm;
    static int laagTellerwoord, hoogTellerwoord;
    static int[] samengesteldePixels = new int[32 * 1920];
    static int[] wijzer_Achtergrond = new int[21 * 21];
    static int[] begrensdGebied = new int[4];
    public static void Bereid_voor(int breedtebereik, int tijdsduur_WAARDE) {
        breedte = breedtebereik; hoogte_WAARDE = tijdsduur_WAARDE; bezigMetSamenstellen = 0; wijzer_vorm = 0;
        laagTellerwoord = 0; hoogTellerwoord = 0;
    }
    public static int leesBreedte() { return breedte; }
    public static int ophalen_hoogte() { return hoogte_WAARDE; }
    public static int leesLaagTellerwoord() { return laagTellerwoord; }
    public static int leesHoogTellerwoord() { return hoogTellerwoord; }
    public static int clip_WAARDE(int rangindex) { return begrensdGebied[rangindex]; }
    static int telPositieveLengteOp(int START_WAARDE, int tijdsduur_WAARDE) {
        if (START_WAARDE > 2147483647 - tijdsduur_WAARDE) return 2147483647;
        return START_WAARDE + tijdsduur_WAARDE;
    }
    public static int clip(int horizontalePositie, int Verticaal_functie, int breedtebereik, int tijdsduur_WAARDE) {
        if (breedte == 0 || breedtebereik <= 0 || tijdsduur_WAARDE <= 0) return 0;
        int recht = telPositieveLengteOp(horizontalePositie, breedtebereik), onderzijde = telPositieveLengteOp(Verticaal_functie, tijdsduur_WAARDE);
        int links = bezigMetSamenstellen != 0 ? LINKS_grens_WAARDE : 0, bovenzijde = bezigMetSamenstellen != 0 ? HOOFDLETTERS_grens : 0;
        int maximaleHorizontalePositie = bezigMetSamenstellen != 0 ? recht_grens_WAARDE : breedte, maximaleVerticalePositie = bezigMetSamenstellen != 0 ? KLEINE_LETTERS_grens_WAARDE : hoogte_WAARDE;
        if (horizontalePositie < links) horizontalePositie = links;
        if (Verticaal_functie < bovenzijde) Verticaal_functie = bovenzijde;
        if (recht > maximaleHorizontalePositie) recht = maximaleHorizontalePositie;
        if (onderzijde > maximaleVerticalePositie) onderzijde = maximaleVerticalePositie;
        if (recht <= horizontalePositie || onderzijde <= Verticaal_functie) return 0;
        begrensdGebied[0] = horizontalePositie; begrensdGebied[1] = Verticaal_functie;
        begrensdGebied[2] = recht - horizontalePositie; begrensdGebied[3] = onderzijde - Verticaal_functie;
        return 1;
    }
    public static int starten(int horizontalePositie, int Verticaal_functie, int breedtebereik, int tijdsduur_WAARDE) {
        if (bezigMetSamenstellen != 0 || tijdsduur_WAARDE > 32 || clip(horizontalePositie, Verticaal_functie, breedtebereik, tijdsduur_WAARDE) == 0) return 0;
        LINKS_grens_WAARDE = begrensdGebied[0]; HOOFDLETTERS_grens = begrensdGebied[1];
        recht_grens_WAARDE = LINKS_grens_WAARDE + begrensdGebied[2]; KLEINE_LETTERS_grens_WAARDE = HOOFDLETTERS_grens + begrensdGebied[3];
        bezigMetSamenstellen = 1; return 1;
    }
    static boolean wijzer_bit(int horizontalePositie, int Verticaal_functie, int vorm_WAARDE) {
        if (vorm_WAARDE == 1) return horizontalePositie >= 0 && horizontalePositie <= Verticaal_functie / 2 && Verticaal_functie < 16;
        if (vorm_WAARDE == 3) horizontalePositie = 20 - horizontalePositie;
        int verschil = horizontalePositie - Verticaal_functie; if (verschil < 0) verschil = -verschil;
        return (verschil <= 1 && horizontalePositie >= 3 && horizontalePositie <= 17) ||
            (horizontalePositie >= 2 && horizontalePositie <= 8 && Verticaal_functie >= 2 && Verticaal_functie <= 8 && (horizontalePositie <= 3 || Verticaal_functie <= 3)) ||
            (horizontalePositie >= 12 && horizontalePositie <= 18 && Verticaal_functie >= 12 && Verticaal_functie <= 18 && (horizontalePositie >= 17 || Verticaal_functie >= 17));
    }
    static int wijzer_pixel(int horizontalePositie, int Verticaal_functie) {
        if (wijzer_bit(horizontalePositie, Verticaal_functie, wijzer_vorm)) return 2;
        for (int invoerregel = -1; invoerregel <= 1; invoerregel++) for (int sleuf_invoer = -1; sleuf_invoer <= 1; sleuf_invoer++)
            if (wijzer_bit(horizontalePositie + sleuf_invoer, Verticaal_functie + invoerregel, wijzer_vorm)) return 1;
        return 0;
    }
    static void weergeven_pixel(int horizontalePositie, int Verticaal_functie, int kleur) {
        int sleuf_invoer = horizontalePositie - wijzer_X, invoerregel = Verticaal_functie - wijzer_Y;
        if (wijzer_vorm != 0 && sleuf_invoer >= 0 && invoerregel >= 0 && sleuf_invoer < 21 && invoerregel < 21) {
            wijzer_Achtergrond[invoerregel * 21 + sleuf_invoer] = kleur;
            int punt_WAARDE = wijzer_pixel(sleuf_invoer, invoerregel); if (punt_WAARDE != 0) kleur = punt_WAARDE == 2 ? 0xffffff : 0x101010;
        }
        if (Bord.leesWeergavepixel(horizontalePositie, Verticaal_functie) != kleur) {
            Bord.schrijven_weergeven_pixel(horizontalePositie, Verticaal_functie, kleur);
            laagTellerwoord++; if (laagTellerwoord == 0) hoogTellerwoord++;
        }
    }
    public static void Voltooien() {
        if (bezigMetSamenstellen == 0) return;
        for (int invoerregel = HOOFDLETTERS_grens; invoerregel < KLEINE_LETTERS_grens_WAARDE; invoerregel++) for (int sleuf_invoer = LINKS_grens_WAARDE; sleuf_invoer < recht_grens_WAARDE; sleuf_invoer++)
            weergeven_pixel(sleuf_invoer, invoerregel, samengesteldePixels[(invoerregel - HOOFDLETTERS_grens) * 1920 + sleuf_invoer]);
        bezigMetSamenstellen = 0;
    }
    public static int pixel(int horizontalePositie, int Verticaal_functie, int kleur) {
        if (horizontalePositie < 0 || Verticaal_functie < 0 || horizontalePositie >= breedte || Verticaal_functie >= hoogte_WAARDE) return 0;
        if (bezigMetSamenstellen != 0) {
            if (horizontalePositie >= LINKS_grens_WAARDE && horizontalePositie < recht_grens_WAARDE && Verticaal_functie >= HOOFDLETTERS_grens && Verticaal_functie < KLEINE_LETTERS_grens_WAARDE)
                samengesteldePixels[(Verticaal_functie - HOOFDLETTERS_grens) * 1920 + horizontalePositie] = kleur;
        } else weergeven_pixel(horizontalePositie, Verticaal_functie, kleur);
        return 0;
    }
    public static void rechthoek_vullen(int horizontalePositie, int Verticaal_functie, int breedtebereik, int tijdsduur_WAARDE, int kleur) {
        if (clip(horizontalePositie, Verticaal_functie, breedtebereik, tijdsduur_WAARDE) == 0) return;
        horizontalePositie = begrensdGebied[0]; Verticaal_functie = begrensdGebied[1]; breedtebereik = begrensdGebied[2]; tijdsduur_WAARDE = begrensdGebied[3];
        for (int invoerregel = Verticaal_functie; invoerregel < Verticaal_functie + tijdsduur_WAARDE; invoerregel++) for (int sleuf_invoer = horizontalePositie; sleuf_invoer < horizontalePositie + breedtebereik; sleuf_invoer++) {
            if (bezigMetSamenstellen != 0) samengesteldePixels[(invoerregel - HOOFDLETTERS_grens) * 1920 + sleuf_invoer] = kleur;
            else weergeven_pixel(sleuf_invoer, invoerregel, kleur);
        }
    }
    public static void wijzer(int horizontalePositie, int Verticaal_functie, int vorm_WAARDE) {
        if (breedte == 0) return;
        int nieuweHorizontalePositie = horizontalePositie - (vorm_WAARDE >= 2 ? 10 : 0), nieuweVerticalePositie = Verticaal_functie - (vorm_WAARDE >= 2 ? 10 : 0);
        if (wijzer_vorm == vorm_WAARDE && wijzer_X == nieuweHorizontalePositie && wijzer_Y == nieuweVerticalePositie) return;
        if (wijzer_vorm != 0) for (int invoerregel = 0; invoerregel < 21; invoerregel++) for (int sleuf_invoer = 0; sleuf_invoer < 21; sleuf_invoer++) {
            int eersteOperand = wijzer_X + sleuf_invoer, waardeDrie = wijzer_Y + invoerregel;
            if (eersteOperand >= 0 && waardeDrie >= 0 && eersteOperand < breedte && waardeDrie < hoogte_WAARDE) Bord.schrijven_weergeven_pixel(eersteOperand, waardeDrie, wijzer_Achtergrond[invoerregel * 21 + sleuf_invoer]);
        }
        wijzer_vorm = vorm_WAARDE; wijzer_X = nieuweHorizontalePositie; wijzer_Y = nieuweVerticalePositie;
        if (vorm_WAARDE != 0) for (int invoerregel = 0; invoerregel < 21; invoerregel++) for (int sleuf_invoer = 0; sleuf_invoer < 21; sleuf_invoer++) {
            int eersteOperand = wijzer_X + sleuf_invoer, waardeDrie = wijzer_Y + invoerregel;
            if (eersteOperand >= 0 && waardeDrie >= 0 && eersteOperand < breedte && waardeDrie < hoogte_WAARDE) {
                wijzer_Achtergrond[invoerregel * 21 + sleuf_invoer] = Bord.leesWeergavepixel(eersteOperand, waardeDrie);
                int punt_WAARDE = wijzer_pixel(sleuf_invoer, invoerregel); if (punt_WAARDE != 0) Bord.schrijven_weergeven_pixel(eersteOperand, waardeDrie, punt_WAARDE == 2 ? 0xffffff : 0x101010);
            }
        }
    }
}
