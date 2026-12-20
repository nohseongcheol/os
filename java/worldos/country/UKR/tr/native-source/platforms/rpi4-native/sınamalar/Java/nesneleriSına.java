// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
interface hesaplanabilirMi { int değer(); }
class Arka_Plan_değer { static int Hazırlan = 7; int sayı; String İsim; Arka_Plan_değer(int sayı) { this.sayı = sayı; İsim = "Arka_Plan_değer"; } int değer() { return sayı; } }
class dal_değer extends Arka_Plan_değer implements hesaplanabilirMi { dal_değer(int sayı) { super(sayı); İsim = "dal_değer"; } public int değer() { return sayı * Hazırlan; } }
public class nesneleriSına {
    static int başlangıç_durumu = Arka_Plan_değer.Hazırlan + 2;
    static int dal(int sayı) { switch (sayı) { case 1: return 12; case 2: return 23; case 3: return 34; default: return -1; } }
    static int seyrekDeğer(int sayı) { switch (sayı) { case -1: return 91; case 100: return 92; default: return 90; } }
    public static void main(String[] bağımsız_değişkenler) {
        dal_değer SANİYE_işlenen = new dal_değer(6); Arka_Plan_değer üçüncüİşlenen = SANİYE_işlenen; hesaplanabilirMi dördüncüİşlenen = SANİYE_işlenen;
        System.out.println(başlangıç_durumu + ":" + SANİYE_işlenen.İsim + ":" + üçüncüİşlenen.değer() + ":" + dördüncüİşlenen.değer());
        System.out.println((üçüncüİşlenen instanceof dal_değer) + ":" + (üçüncüİşlenen instanceof hesaplanabilirMi) + ":" + dal(2) + ":" + seyrekDeğer(100));
        Object[] DİZİ_değer = new Object[3]; DİZİ_değer[0] = SANİYE_işlenen; DİZİ_değer[1] = "한글😀"; System.gc();
        System.out.println(((dal_değer)DİZİ_değer[0]).değer()); System.out.println((String)DİZİ_değer[1]);
        int[] BAĞ_DEĞ_SAY_Liste = {1, 2, 3, 4}; System.arraycopy(BAĞ_DEĞ_SAY_Liste, 0, BAĞ_DEĞ_SAY_Liste, 1, 3); System.out.println(BAĞ_DEĞ_SAY_Liste[3]);
        byte[] bayt_değer = new byte[1]; bayt_değer[0] = (byte)255; char[] Karakterler = {'한'}; short[] kısaMı = {(short)65535}; boolean[] Boole_değer = {true};
        System.out.println(bayt_değer[0] + ":" + Karakterler[0] + ":" + kısaMı[0] + ":" + Boole_değer[0]);
    }
}
