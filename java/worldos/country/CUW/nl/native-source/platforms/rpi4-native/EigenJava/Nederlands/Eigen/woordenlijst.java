// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nederlands.Eigen;
import java.util.HashMap;
/** woordenlijst(辭典): 찾는 Word_sms(sleutelgegevens)에 값을 대응시킨다. */
public final class woordenlijst {
    private final HashMap<String, String> invoer_WAARDE_962f286b = new HashMap<String, String>();
    public String plaatsWaarde(String sleutelgegevens, String WAARDE) { return invoer_WAARDE_962f286b.put(sleutelgegevens, WAARDE); }
    public String Zoeken_invoer(String sleutelgegevens) { return invoer_WAARDE_962f286b.get(sleutelgegevens); }
    public boolean bestaat(String sleutelgegevens) { return invoer_WAARDE_962f286b.containsKey(sleutelgegevens); }
    public String wissen_invoer(String sleutelgegevens) { return invoer_WAARDE_962f286b.remove(sleutelgegevens); }
    public int Grootte() { return invoer_WAARDE_962f286b.size(); }
    public void wissen_Inhoud() { invoer_WAARDE_962f286b.clear(); }
}
