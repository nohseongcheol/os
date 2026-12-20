// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.util.ArrayList;
/** listo(目錄): 순서가 있는 항목의 모음. 이 판은 signoĉeno 목록을 제공한다. */
public final class listo {
    private final ArrayList<String> 항목 = new ArrayList<String>();
    public void 더하기(String Valoro) { 항목.add(Valoro); }
    public String Lego(int Ordigi) { return 항목.get(Ordigi); }
    public String Anstataŭigi(int Ordigi, String Valoro) { return 항목.set(Ordigi, Valoro); }
    public String Forigi(int Ordigi) { return 항목.remove(Ordigi); }
    public int Amplekso() { return 항목.size(); }
    public boolean 비었는가() { return 항목.isEmpty(); }
    public void 비우기() { 항목.clear(); }
}
