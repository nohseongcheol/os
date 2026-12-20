// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.창;
import 한국어.자체.글표지;
import 한국어.자체.입력칸;
import 한국어.자체.단추;
import 한국어.자체.화면일정;
import 한국어.자체.Exito;
import 한국어.자체.실행할일;
import 한국어.자체.동작받이;
import 한국어.자체.동작알림;

/** 자체 커널의 Swing 창: ia 입력 → 단추 → 안내 texto 갱신. */
public class 창예제 implements 실행할일, 동작받이 {
    private 창 인사창;
    private 입력칸 이름입력;
    private 글표지 인사말;
    private int 인사횟수;

    public void 창열기() {
        인사창 = new 창("ia Swing", 460, 300);
        인사창.담기(new 글표지("ia", 20, 20, 420, 28));
        이름입력 = new 입력칸("ia", 20, 64, 420, 30);
        인사말 = new 글표지("ia", 20, 152, 420, 28);
        인사창.담기(이름입력);
        인사창.담기(new 단추("인사하기", 20, 108, 180, 32, this));
        인사창.담기(인사말);
        인사창.담기(new 글표지("F9 / Shift+Space | X", 20, 204, 420, 28));
        인사창.보이기();
        Exito.줄쓰기("GUI exemplo 준비: 창예제");
    }

    public void 인사하기() {
        인사횟수++;
        인사말.글쓰기("ia, " + 이름입력.글읽기() + "님! (" + 인사횟수 + ")");
        Exito.줄쓰기("GUI 인사: " + 인사말.글읽기());
    }

    public void Executa() { 창열기(); }
    public void 동작받기(동작알림 알림) {
        Exito.줄쓰기("action 알림: " + 알림.명령글());
        인사하기();
    }
    public static void Exeque() {
        화면일정.나중에실행(new 창예제());
    }
}
