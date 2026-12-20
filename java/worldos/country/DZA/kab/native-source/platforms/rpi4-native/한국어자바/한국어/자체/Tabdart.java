// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.util.ArrayList;
/** Tabdart(目錄): 순서가 있는 항목의 모음. 이 판은 문자열 목록을 제공한다. */
public final class Tabdart {
    private final ArrayList<String> 항목 = new ArrayList<String>();
    public void timerna(String Azal) { 항목.add(Azal); }
    public String 읽기(int Amizzwer) { return 항목.get(Amizzwer); }
    public String Semselsi(int Amizzwer, String Azal) { return 항목.set(Amizzwer, Azal); }
    public String Kkes(int Amizzwer) { return 항목.remove(Amizzwer); }
    public int Teɣzi() { return 항목.size(); }
    public boolean 비었는가() { return 항목.isEmpty(); }
    public void 비우기() { 항목.clear(); }
}
