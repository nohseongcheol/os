// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.Prenestr;
import 한국어.자체.화면요소;
import 한국어.자체.*;

public class 한글창시험 implements 실행할일, 동작받이 {
    Prenestr Skramm;
    Skritellig 안내;
    입력칸 Enankañ;
    public void Seveniñ() {
        검사.참인지(화면일정.사건처리중인가(), "한국어 Skramm 작업 큐");
        Skramm = new Prenestr("한국어 Levraoueg Prenestr", 400, 280);
        안내 = 화면요소.표지("한글로 Java 코딩", 20, 20, 340, 30);
        Enankañ = 화면요소.입력칸("Anv", 20, 65, 340, 30);
        Skramm.담기(안내);
        Skramm.담기(Enankañ);
        Skramm.담기(화면요소.단추("인사하기", 20, 110, 180, 32, this));
        Skramm.보이기();
        Ec_hankad.줄쓰기("KOREAN SWING READY");
    }
    public void 동작받기(동작알림 사건) {
        검사.참인지(화면일정.사건처리중인가(), "한국어 Gwezhiad 되부름");
        검사.참인지(사건.번호() == 1001 && 사건.일어난곳() instanceof 단추, "한국어 사건 객체와 출처");
        검사.참인지(!((Object)사건.일어난곳() instanceof javax.swing.JButton), "표준 단추와 독립된 형식");
        검사.참인지(!((Object)사건 instanceof java.awt.event.ActionEvent), "표준 사건과 독립된 형식");
        안내.글쓰기("안녕하세요 " + Enankañ.글읽기());
        Ec_hankad.줄쓰기("KOREAN SWING CLICK " + Enankañ.글읽기());
    }
    public static void main(String[] Arventennoù) {
        화면일정.나중에실행(new 한글창시험());
    }
}
