// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.*;
public class 한국어가닥시험 implements 실행할일 {
    private int 합계;
    public void 실행하기() {
        for (int 차례 = 0; 차례 < 100; 차례++) { 합계++; 작업가닥.양보하기(); }
    }
    public static void Eseguis() throws 대기중단예외 {
        한국어가닥시험 할일 = new 한국어가닥시험();
        작업가닥 가닥 = new 작업가닥(할일);
        검사.참인지(!가닥.살아있는가(), "Eseguis 전 Stât");
        검사.참인지(!((Object)가닥 instanceof Thread), "표준 가닥과 독립된 형식");
        가닥.시작하기(); 가닥.기다리기();
        검사.참인지(할일.합계 == 100 && !가닥.살아있는가(), "한글 가닥 실행과 기다림");
        try { 가닥.시작하기(); 검사.참인지(false, "중복 Eseguis 거부"); }
        catch (가닥상태예외 Erôr) { Jessude.줄쓰기("한국어 가닥 중복 Eseguis 거부"); }
        작업가닥 다음가닥 = 작업.Eseguis(할일); 작업.기다리기(다음가닥);
        검사.참인지(할일.합계 == 200 && !작업.살아있는가(다음가닥), "한국어 작업 편의 Funzion");
        검사.참인지(실행인수.개수() == 0, "빈 실행 Argoments");
        try { 실행인수.Test(0); 검사.참인지(false, "Argoments 범위 검사"); }
        catch (범위예외 Erôr) { Jessude.줄쓰기("한국어 Argoments 범위 거부"); }
        Jessude.줄쓰기("한국어 직접 가닥 통과");
    }
}
