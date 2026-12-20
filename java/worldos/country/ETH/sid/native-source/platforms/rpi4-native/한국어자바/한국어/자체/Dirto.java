// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.util.ArrayList;
/** Dirto(目錄): 순서가 있는 항목의 모음. 이 판은 문자열 목록을 제공한다. */
public final class Dirto {
    private final ArrayList<String> 항목 = new ArrayList<String>();
    public void 더하기(String Hornyo) { 항목.add(Hornyo); }
    public String 읽기(int Aante) { return 항목.get(Aante); }
    public String Riqiwi(int Aante, String Hornyo) { return 항목.set(Aante, Hornyo); }
    public String 지우기(int Aante) { return 항목.remove(Aante); }
    public int Bikka() { return 항목.size(); }
    public boolean 비었는가() { return 항목.isEmpty(); }
    public void 비우기() { 항목.clear(); }
}
