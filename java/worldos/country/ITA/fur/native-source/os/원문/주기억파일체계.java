// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Figure. 원본 Modifiche/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] Nom = new int[64];
    static int[] Modifiche = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int 길이) {
        if (길이 < 1 || 길이 > 63) return false;
        for (int numar = 0; numar < 길이; numar++) {
            int Valôr = 글자[numar];
            if (!(Valôr >= 'a' && Valôr <= 'z') && !(Valôr >= 'A' && Valôr <= 'Z')
                && !(Valôr >= '0' && Valôr <= '9') && Valôr != '_' && Valôr != '-' && Valôr != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int 찾기(int[] 글자, int 길이) {
        if (!이름검사(글자, 길이)) return -22;
        for (int numar = 0; numar < 8; numar++) {
            boolean 같음 = 이름들[numar * 64 + 길이] == 0;
            for (int 칸 = 0; 칸 < 길이; 칸++) if (이름들[numar * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return numar;
        }
        return -2;
    }

    static int 저장(int[] 글자, int 길이, int[] 자료, int Dimension) {
        if (!이름검사(글자, 길이) || Dimension < 0 || Dimension > 자료.length) return -22;
        if (Dimension > 최대크기) return -90;
        int 번호 = 찾기(글자, 길이);
        if (번호 == -2) {
            for (int numar = 0; numar < 8 && 번호 < 0; numar++) if (이름들[numar * 64] == 0 && 열림수[numar] == 0) 번호 = numar;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int 주소 = Dispositîf.파일기억() + 번호 * 최대크기;
        for (int numar = 0; numar < Dimension; numar++) Dispositîf.기억쓰기(주소 + numar, 자료[numar]);
        for (int numar = 0; numar < 64; numar++) 이름들[번호 * 64 + numar] = numar < 길이 ? 글자[numar] : 0;
        크기들[번호] = Dimension;
        return Dimension;
    }

    static void 목록() {
        for (int numar = 0; numar < 8; numar++) if (이름들[numar * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[numar * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[numar * 64 + 칸]);
            문자단말.Scrivi("  "); 문자단말.수쓰기(크기들[numar]); 문자단말.Scrivi("바이트\n");
        }
        문자단말.Scrivi(저장장치접속.사용가능 ? "Figure 8칸, 파일당 16384바이트; sync로 저장 장치에 보존\n"
            : "임시 Figure 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void Comant(int[] 입력, int Eseguis, int 길이, int Azion) {
        while (Eseguis < 길이 && 입력[Eseguis] == ' ') Eseguis++;
        int 끝 = 길이;
        while (끝 > Eseguis && 입력[끝 - 1] == ' ') 끝--;
        int numar = 끝 - Eseguis;
        if (numar < 1 || numar > 63) { 문자단말.Scrivi("올바르지 않은 Figure Nom\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) Nom[칸] = 칸 < numar ? 입력[Eseguis + 칸] : 0;
        int 번호 = 찾기(Nom, numar);
        if (번호 == -22) { 문자단말.Scrivi("올바르지 않은 Figure Nom\n"); return; }
        if (Azion == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.Scrivi("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.Scrivi("파일을 찾을 numar 없습니다\n");
        else if (Azion == 1) {
            int 주소 = Dispositîf.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(Dispositîf.기억읽기(주소 + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.Scrivi("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] 입력, int 길이, String 문구) {
        if (길이 != 문구.length()) return false;
        for (int 칸 = 0; 칸 < 길이; 칸++) if (입력[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] 입력, int 길이, boolean 줄넘침) {
        if (정확(입력, 길이, ".cancel")) {
            편집중 = false; 문자단말.Scrivi("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(입력, 길이, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.Scrivi("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int numar = 0;
            while (numar < 64 && Nom[numar] != 0) numar++;
            int ôfrin = 저장(Nom, numar, Modifiche, 편집크기);
            문자단말.Scrivi(ôfrin >= 0 ? "보존한 바이트 numar: " : "보존 실패: ");
            문자단말.수쓰기(ôfrin); 문자단말.문자(10);
        } else if (줄넘침 || 길이 + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int numar = 0; numar < 길이; numar++) Modifiche[편집크기++] = 입력[numar];
            Modifiche[편집크기++] = 10;
        }
    }

    static void Esemplis(String Figure, String 내용) {
        for (int numar = 0; numar < 64; numar++) Nom[numar] = numar < Figure.length() ? Figure.charAt(numar) : 0;
        for (int numar = 0; numar < 내용.length(); numar++) Modifiche[numar] = 내용.charAt(numar);
        저장(Nom, Figure.length(), Modifiche, 내용.length());
    }

    static void 준비() {
        Esemplis("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = Dispositîf.자바파일묶음(), Dimension = Dispositîf.자바파일묶음크기();
        if (Dimension < 8 || 실행관리.numar(묶음) != 0x464a4b4a) { 문자단말.Scrivi("올바르지 않은 Java Figure 묶음\n"); return; }
        int 개수 = 실행관리.numar(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Dimension - 8) / 72) { 문자단말.Scrivi("올바르지 않은 Java Figure 목록\n"); return; }
        for (int numar = 0; numar < 개수; numar++) {
            int 항목 = 묶음 + 8 + numar * 72, 길이 = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) Nom[칸] = Dispositîf.기억읽기(항목 + 칸);
            while (길이 < 64 && Nom[길이] != 0) 길이++;
            int Posizion = 실행관리.numar(항목 + 64), 파일크기 = 실행관리.numar(항목 + 68);
            if (!이름검사(Nom, 길이) || 파일크기 < 0 || 파일크기 > 최대크기 || Posizion < 8 + 개수 * 72 || Posizion > Dimension - 파일크기) {
                문자단말.Scrivi("올바르지 않은 Java Figure 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) Modifiche[칸] = Dispositîf.기억읽기(묶음 + Posizion + 칸);
            if (저장(Nom, 길이, Modifiche, 파일크기) < 0) { 문자단말.Scrivi("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
