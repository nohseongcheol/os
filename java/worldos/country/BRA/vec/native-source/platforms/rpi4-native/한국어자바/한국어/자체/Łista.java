// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.util.ArrayList;
/** Łista(目錄): 순서가 있는 항목의 모음. 이 판은 문자열 목록을 제공한다. */
public final class Łista {
    private final ArrayList<String> 항목 = new ArrayList<String>();
    public void 더하기(String Vałore) { 항목.add(Vałore); }
    public String 읽기(int Secuensa) { return 항목.get(Secuensa); }
    public String Renpiasa(int Secuensa, String Vałore) { return 항목.set(Secuensa, Vałore); }
    public String 지우기(int Secuensa) { return 항목.remove(Secuensa); }
    public int Dimension_in_byte() { return 항목.size(); }
    public boolean 비었는가() { return 항목.isEmpty(); }
    public void 비우기() { 항목.clear(); }
}
