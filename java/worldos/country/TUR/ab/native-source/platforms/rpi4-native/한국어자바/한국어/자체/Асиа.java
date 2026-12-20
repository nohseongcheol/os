// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.util.ArrayList;
/** Асиа(目錄): 순서가 있는 항목의 모음. 이 판은 문자열 목록을 제공한다. */
public final class Асиа {
    private final ArrayList<String> 항목 = new ArrayList<String>();
    public void 더하기(String Аҵакы) { 항목.add(Аҵакы); }
    public String 읽기(int Аишьҭагылашьа) { return 항목.get(Аишьҭагылашьа); }
    public String Аҧсахра(int Аишьҭагылашьа, String Аҵакы) { return 항목.set(Аишьҭагылашьа, Аҵакы); }
    public String Аныхра(int Аишьҭагылашьа) { return 항목.remove(Аишьҭагылашьа); }
    public int Ашәага() { return 항목.size(); }
    public boolean 비었는가() { return 항목.isEmpty(); }
    public void 비우기() { 항목.clear(); }
}
