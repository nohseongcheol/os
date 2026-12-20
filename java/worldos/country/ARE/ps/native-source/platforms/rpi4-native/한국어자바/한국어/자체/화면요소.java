// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 한국어 پرده 구성요소를 만드는 편의 함수. */
public final class 화면요소 {
    private 화면요소() {}
    public static void 나중에실행(실행할일 دنده_کړ) { پېښه_ليکه.나중에실행(دنده_کړ); }
    public static نښکه بچوۍ_ارزښت(String ليکنه, int 가로, int 세로, int 폭, int جگوالی) {
        return new نښکه(ليکنه, 가로, 세로, 폭, جگوالی);
    }
    public static تڼۍ تڼۍ(String ليکنه, int 가로, int 세로, int 폭, int جگوالی, 동작받이 받이) {
        return new تڼۍ(ليکنه, 가로, 세로, 폭, جگوالی, 받이);
    }
    public static 입력칸 입력칸(String ليکنه, int 가로, int 세로, int 폭, int جگوالی) {
        return new 입력칸(ليکنه, 가로, 세로, 폭, جگوالی);
    }
}
