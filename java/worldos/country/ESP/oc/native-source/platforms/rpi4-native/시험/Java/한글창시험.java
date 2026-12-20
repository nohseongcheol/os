// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.Fenèstra;
import 한국어.자체.화면요소;
import 한국어.자체.*;

public class 한글창시험 implements 실행할일, 동작받이 {
    Fenèstra ecran;
    Etiqueta 안내;
    입력칸 Entrada;
    public void Executar() {
        검사.참인지(화면일정.사건처리중인가(), "한국어 ecran 작업 큐");
        ecran = new Fenèstra("한국어 Bibliotèca_partejada Fenèstra", 400, 280);
        안내 = 화면요소.표지("한글로 Java 코딩", 20, 20, 340, 30);
        Entrada = 화면요소.입력칸("Nom", 20, 65, 340, 30);
        ecran.담기(안내);
        ecran.담기(Entrada);
        ecran.담기(화면요소.Boton("인사하기", 20, 110, 180, 32, this));
        ecran.보이기();
        Sortida.줄쓰기("KOREAN SWING READY");
    }
    public void 동작받기(동작알림 Eveniment) {
        검사.참인지(화면일정.사건처리중인가(), "한국어 Accion 되부름");
        검사.참인지(Eveniment.번호() == 1001 && Eveniment.일어난곳() instanceof Boton, "한국어 Eveniment 객체와 출처");
        검사.참인지(!((Object)Eveniment.일어난곳() instanceof javax.swing.JButton), "표준 단추와 독립된 형식");
        검사.참인지(!((Object)Eveniment instanceof java.awt.event.ActionEvent), "표준 사건과 독립된 형식");
        안내.글쓰기("안녕하세요 " + Entrada.글읽기());
        Sortida.줄쓰기("KOREAN SWING CLICK " + Entrada.글읽기());
    }
    public static void main(String[] 인수) {
        화면일정.나중에실행(new 한글창시험());
    }
}
