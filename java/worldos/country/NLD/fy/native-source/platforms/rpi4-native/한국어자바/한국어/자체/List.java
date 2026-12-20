// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.util.ArrayList;
/** List(目錄): 순서가 있는 항목의 모음. 이 판은 문자열 목록을 제공한다. */
public final class List {
    private final ArrayList<String> 항목 = new ArrayList<String>();
    public void 더하기(String Wearde) { 항목.add(Wearde); }
    public String Lêze(int Oarder) { return 항목.get(Oarder); }
    public String Ferfange(int Oarder, String Wearde) { return 항목.set(Oarder, Wearde); }
    public String 지우기(int Oarder) { return 항목.remove(Oarder); }
    public int Grutte() { return 항목.size(); }
    public boolean 비었는가() { return 항목.isEmpty(); }
    public void 비우기() { 항목.clear(); }
}
