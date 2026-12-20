// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.util.ArrayList;
/** Lisćina(目錄): 순서가 있는 항목의 모음. 이 판은 문자열 목록을 제공한다. */
public final class Lisćina {
    private final ArrayList<String> 항목 = new ArrayList<String>();
    public void znamuško_plus(String Gódnota) { 항목.add(Gódnota); }
    public String 읽기(int Pórěd) { return 항목.get(Pórěd); }
    public String Wuměniś(int Pórěd, String Gódnota) { return 항목.set(Pórěd, Gódnota); }
    public String Lašowaś(int Pórěd) { return 항목.remove(Pórěd); }
    public int Wjelikosć_byte() { return 항목.size(); }
    public boolean 비었는가() { return 항목.isEmpty(); }
    public void 비우기() { 항목.clear(); }
}
