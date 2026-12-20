// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.util.ArrayList;
/** পরিং(目錄): 순서가 있는 항목의 모음. 이 판은 문자열 목록을 제공한다. */
public final class পরিং {
    private final ArrayList<String> 항목 = new ArrayList<String>();
    public void 더하기(String ভেল্যু) { 항목.add(ভেল্যু); }
    public String 읽기(int মথং_মনাও) { return 항목.get(মথং_মনাও); }
    public String শিনদোকপা(int মথং_মনাও, String ভেল্যু) { return 항목.set(মথং_মনাও, ভেল্যু); }
    public String 지우기(int মথং_মনাও) { return 항목.remove(মথং_মনাও); }
    public int ꯆꯥꯎꯕꯒꯤ_ꯆꯥꯡ() { return 항목.size(); }
    public boolean 비었는가() { return 항목.isEmpty(); }
    public void 비우기() { 항목.clear(); }
}
