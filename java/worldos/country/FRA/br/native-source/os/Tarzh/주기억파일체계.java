// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Restr. 원본 Kemmañ/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] Anv = new int[64];
    static int[] Kemmañ = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] Arouezennoù, int hed) {
        if (hed < 1 || hed > 63) return false;
        for (int niver = 0; niver < hed; niver++) {
            int Talvoud = Arouezennoù[niver];
            if (!(Talvoud >= 'a' && Talvoud <= 'z') && !(Talvoud >= 'A' && Talvoud <= 'Z')
                && !(Talvoud >= '0' && Talvoud <= '9') && Talvoud != '_' && Talvoud != '-' && Talvoud != '.') return false;
        }
        return Arouezennoù[0] != '.';
    }

    static int 찾기(int[] Arouezennoù, int hed) {
        if (!이름검사(Arouezennoù, hed)) return -22;
        for (int niver = 0; niver < 8; niver++) {
            boolean 같음 = 이름들[niver * 64 + hed] == 0;
            for (int 칸 = 0; 칸 < hed; 칸++) if (이름들[niver * 64 + 칸] != Arouezennoù[칸]) 같음 = false;
            if (같음) return niver;
        }
        return -2;
    }

    static int 저장(int[] Arouezennoù, int hed, int[] 자료, int Ment) {
        if (!이름검사(Arouezennoù, hed) || Ment < 0 || Ment > 자료.length) return -22;
        if (Ment > 최대크기) return -90;
        int 번호 = 찾기(Arouezennoù, hed);
        if (번호 == -2) {
            for (int niver = 0; niver < 8 && 번호 < 0; niver++) if (이름들[niver * 64] == 0 && 열림수[niver] == 0) 번호 = niver;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int Chomlec_h = Trobarzhell.파일기억() + 번호 * 최대크기;
        for (int niver = 0; niver < Ment; niver++) Trobarzhell.기억쓰기(Chomlec_h + niver, 자료[niver]);
        for (int niver = 0; niver < 64; niver++) 이름들[번호 * 64 + niver] = niver < hed ? Arouezennoù[niver] : 0;
        크기들[번호] = Ment;
        return Ment;
    }

    static void Roll() {
        for (int niver = 0; niver < 8; niver++) if (이름들[niver * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[niver * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[niver * 64 + 칸]);
            문자단말.Skrivañ("  "); 문자단말.수쓰기(크기들[niver]); 문자단말.Skrivañ("okted\n");
        }
        문자단말.Skrivañ(저장장치접속.사용가능 ? "Restr 8칸, 파일당 16384바이트; sync로 저장 장치에 보존\n"
            : "임시 Restr 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void Arc_had(int[] Enankañ, int Seveniñ_2, int hed, int Gwezhiad) {
        while (Seveniñ_2 < hed && Enankañ[Seveniñ_2] == ' ') Seveniñ_2++;
        int 끝 = hed;
        while (끝 > Seveniñ_2 && Enankañ[끝 - 1] == ' ') 끝--;
        int niver = 끝 - Seveniñ_2;
        if (niver < 1 || niver > 63) { 문자단말.Skrivañ("올바르지 않은 Restr Anv\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) Anv[칸] = 칸 < niver ? Enankañ[Seveniñ_2 + 칸] : 0;
        int 번호 = 찾기(Anv, niver);
        if (번호 == -22) { 문자단말.Skrivañ("올바르지 않은 Restr Anv\n"); return; }
        if (Gwezhiad == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.Skrivañ("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.Skrivañ("파일을 찾을 niver 없습니다\n");
        else if (Gwezhiad == 1) {
            int Chomlec_h = Trobarzhell.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(Trobarzhell.기억읽기(Chomlec_h + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.Skrivañ("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] Enankañ, int hed, String 문구) {
        if (hed != 문구.length()) return false;
        for (int 칸 = 0; 칸 < hed; 칸++) if (Enankañ[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] Enankañ, int hed, boolean 줄넘침) {
        if (정확(Enankañ, hed, ".cancel")) {
            편집중 = false; 문자단말.Skrivañ("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(Enankañ, hed, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.Skrivañ("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int niver = 0;
            while (niver < 64 && Anv[niver] != 0) niver++;
            int disoc_h = 저장(Anv, niver, Kemmañ, 편집크기);
            문자단말.Skrivañ(disoc_h >= 0 ? "보존한 okted niver: " : "보존 실패: ");
            문자단말.수쓰기(disoc_h); 문자단말.문자(10);
        } else if (줄넘침 || hed + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int niver = 0; niver < hed; niver++) Kemmañ[편집크기++] = Enankañ[niver];
            Kemmañ[편집크기++] = 10;
        }
    }

    static void Skouerioù(String Restr, String Endalc_had) {
        for (int niver = 0; niver < 64; niver++) Anv[niver] = niver < Restr.length() ? Restr.charAt(niver) : 0;
        for (int niver = 0; niver < Endalc_had.length(); niver++) Kemmañ[niver] = Endalc_had.charAt(niver);
        저장(Anv, Restr.length(), Kemmañ, Endalc_had.length());
    }

    static void 준비() {
        Skouerioù("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = Trobarzhell.자바파일묶음(), Ment = Trobarzhell.자바파일묶음크기();
        if (Ment < 8 || 실행관리.niver(묶음) != 0x464a4b4a) { 문자단말.Skrivañ("올바르지 않은 Java Restr 묶음\n"); return; }
        int 개수 = 실행관리.niver(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Ment - 8) / 72) { 문자단말.Skrivañ("올바르지 않은 Java Restr Roll\n"); return; }
        for (int niver = 0; niver < 개수; niver++) {
            int 항목 = 묶음 + 8 + niver * 72, hed = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) Anv[칸] = Trobarzhell.기억읽기(항목 + 칸);
            while (hed < 64 && Anv[hed] != 0) hed++;
            int Lec_hiadur = 실행관리.niver(항목 + 64), 파일크기 = 실행관리.niver(항목 + 68);
            if (!이름검사(Anv, hed) || 파일크기 < 0 || 파일크기 > 최대크기 || Lec_hiadur < 8 + 개수 * 72 || Lec_hiadur > Ment - 파일크기) {
                문자단말.Skrivañ("올바르지 않은 Java Restr 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) Kemmañ[칸] = Trobarzhell.기억읽기(묶음 + Lec_hiadur + 칸);
            if (저장(Anv, hed, Kemmañ, 파일크기) < 0) { 문자단말.Skrivañ("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
