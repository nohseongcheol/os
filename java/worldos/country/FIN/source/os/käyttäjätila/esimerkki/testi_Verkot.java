// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class testi_Verkot {
    public static int Suorita_2() {
        int ensimmäinen = käyttäjätila.avata_verkko(45000);
        if (ensimmäinen < 0) { käyttäjätila.Kirjoitus("NETWORK UNAVAILABLE\n"); return 3; }
        int[] data = new int[8];
        boolean välittää_ARVO = käyttäjätila.avata_verkko(45000) == -98
            && käyttäjätila.saada_data(ensimmäinen, data, 0) == -11
            && käyttäjätila.saada_data(ensimmäinen, data, 50) == -110
            && käyttäjätila.saada_data(ensimmäinen, data, 3000) == -22
            && käyttäjätila.lähettää_data_5b5410b2(ensimmäinen, 0x0a000202, 9, data, 9) == -90
            && käyttäjätila.saada_data(ensimmäinen, null, 0) == -14
            && käyttäjätila.Sulje_verkko(ensimmäinen) == 0 && käyttäjätila.Sulje_verkko(ensimmäinen) == -9;
        käyttäjätila.Kirjoitus(välittää_ARVO ? "UDP API CHECK PASS\n" : "UDP API CHECK FAIL\n");
        return välittää_ARVO ? 0 : 1;
    }
}
