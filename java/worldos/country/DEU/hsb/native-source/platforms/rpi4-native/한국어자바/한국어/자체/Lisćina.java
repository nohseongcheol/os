// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.util.ArrayList;
/** Lisćina(目錄): 순서가 있는 항목의 모음. 이 판은 문자열 목록을 제공한다. */
public final class Lisćina {
    private final ArrayList<String> 항목 = new ArrayList<String>();
    public void znamješko_plus(String Hódnota) { 항목.add(Hódnota); }
    public String Čitać(int Porjad) { return 항목.get(Porjad); }
    public String Wuměnić(int Porjad, String Hódnota) { return 항목.set(Porjad, Hódnota); }
    public String Zhašeć(int Porjad) { return 항목.remove(Porjad); }
    public int wulkosć_byte() { return 항목.size(); }
    public boolean 비었는가() { return 항목.isEmpty(); }
    public void 비우기() { 항목.clear(); }
}
