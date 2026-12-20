// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.*;
public class 한국어가닥시험 implements 실행할일 {
    private int 합계;
    public void Seveniñ() {
        for (int 차례 = 0; 차례 < 100; 차례++) { 합계++; 작업가닥.양보하기(); }
    }
    public static void Seveniñ_2() throws 대기중단예외 {
        한국어가닥시험 할일 = new 한국어가닥시험();
        작업가닥 가닥 = new 작업가닥(할일);
        검사.참인지(!가닥.살아있는가(), "Seveniñ_2 전 Stad");
        검사.참인지(!((Object)가닥 instanceof Thread), "표준 가닥과 독립된 형식");
        가닥.시작하기(); 가닥.기다리기();
        검사.참인지(할일.합계 == 100 && !가닥.살아있는가(), "한글 가닥 실행과 기다림");
        try { 가닥.시작하기(); 검사.참인지(false, "중복 Seveniñ_2 Nac_hañ"); }
        catch (가닥상태예외 Fazi) { Ec_hankad.줄쓰기("한국어 가닥 중복 Seveniñ_2 Nac_hañ"); }
        작업가닥 다음가닥 = 작업.Seveniñ_2(할일); 작업.기다리기(다음가닥);
        검사.참인지(할일.합계 == 200 && !작업.살아있는가(다음가닥), "한국어 작업 편의 Kevreizhenn");
        검사.참인지(실행인수.개수() == 0, "빈 실행 Arventennoù");
        try { 실행인수.Testenn(0); 검사.참인지(false, "Arventennoù 범위 검사"); }
        catch (범위예외 Fazi) { Ec_hankad.줄쓰기("한국어 Arventennoù 범위 Nac_hañ"); }
        Ec_hankad.줄쓰기("한국어 직접 가닥 통과");
    }
}
