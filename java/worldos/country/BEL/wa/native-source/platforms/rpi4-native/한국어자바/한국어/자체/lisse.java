// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.util.ArrayList;
/** lisse(目錄): 순서가 있는 항목의 모음. 이 판은 문자열 목록을 제공한다. */
public final class lisse {
    private final ArrayList<String> 항목 = new ArrayList<String>();
    public void 더하기(String Valixhance) { 항목.add(Valixhance); }
    public String Lére(int 순서) { return 항목.get(순서); }
    public String Replaecî(int 순서, String Valixhance) { return 항목.set(순서, Valixhance); }
    public String 지우기(int 순서) { return 항목.remove(순서); }
    public int Grandeu() { return 항목.size(); }
    public boolean 비었는가() { return 항목.isEmpty(); }
    public void 비우기() { 항목.clear(); }
}
