// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package አማርኛ.자체;
/** እስክሪን(畫面): 부팅 때 선택한 크기의 자체 ዓንኳር_እሴት RGB32 프레임버퍼. */
public final class እስክሪን {
    private እስክሪን() {}
    public static int ስፋት() { int እሴት = ዓንኳር_እሴት.화면너비(); if (እሴት < 0) throw new ዞን_ልዩነት("프레임버퍼 없음"); return እሴት; }
    public static int ቁመት() { int እሴት = ዓንኳር_እሴት.화면높이(); if (እሴት < 0) throw new ዞን_ልዩነት("프레임버퍼 없음"); return እሴት; }
    public static void 사각형(int 가로, int ቋሚ_በቦታ_አስቀመጠ, int 폭, int ቁመት, int ቀለም) {
        if (가로 < 0 || ቋሚ_በቦታ_አስቀመጠ < 0 || 폭 < 0 || ቁመት < 0 || 가로 > ስፋት() || ቋሚ_በቦታ_አስቀመጠ > ቁመት() || 폭 > ስፋት() - 가로 || ቁመት > ቁመት() - ቋሚ_በቦታ_አስቀመጠ) throw new ልክ_ያልኾነ_ነጋሪ_እሴት_ልዩነት("እስክሪን ቅንጥብ");
        if (ዓንኳር_እሴት.사각형(가로, ቋሚ_በቦታ_አስቀመጠ, 폭, ቁመት, ቀለም) < 0) throw new ዞን_ልዩነት("프레임버퍼 없음");
    }
    public static void አስወግድ_ምዝግብ_c8dbc399(int ቀለም) { 사각형(0, 0, ስፋት(), ቁመት(), ቀለም); }
    public static void 기다리기() { if (ዓንኳር_እሴት.그림대기() < 0) throw new ዞን_ልዩነት("በይነተገናኝ ማስገቢያ 필요"); }
}
