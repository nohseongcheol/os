// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Datei. 원본 Bewarken/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] Naam = new int[64];
    static int[] Bewarken = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int Längd) {
        if (Längd < 1 || Längd > 63) return false;
        for (int Nummer = 0; Nummer < Längd; Nummer++) {
            int Wert = 글자[Nummer];
            if (!(Wert >= 'a' && Wert <= 'z') && !(Wert >= 'A' && Wert <= 'Z')
                && !(Wert >= '0' && Wert <= '9') && Wert != '_' && Wert != '-' && Wert != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int 찾기(int[] 글자, int Längd) {
        if (!이름검사(글자, Längd)) return -22;
        for (int Nummer = 0; Nummer < 8; Nummer++) {
            boolean 같음 = 이름들[Nummer * 64 + Längd] == 0;
            for (int 칸 = 0; 칸 < Längd; 칸++) if (이름들[Nummer * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return Nummer;
        }
        return -2;
    }

    static int 저장(int[] 글자, int Längd, int[] 자료, int Gröte) {
        if (!이름검사(글자, Längd) || Gröte < 0 || Gröte > 자료.length) return -22;
        if (Gröte > 최대크기) return -90;
        int 번호 = 찾기(글자, Längd);
        if (번호 == -2) {
            for (int Nummer = 0; Nummer < 8 && 번호 < 0; Nummer++) if (이름들[Nummer * 64] == 0 && 열림수[Nummer] == 0) 번호 = Nummer;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int 주소 = 장치.파일기억() + 번호 * 최대크기;
        for (int Nummer = 0; Nummer < Gröte; Nummer++) 장치.기억쓰기(주소 + Nummer, 자료[Nummer]);
        for (int Nummer = 0; Nummer < 64; Nummer++) 이름들[번호 * 64 + Nummer] = Nummer < Längd ? 글자[Nummer] : 0;
        크기들[번호] = Gröte;
        return Gröte;
    }

    static void 목록() {
        for (int Nummer = 0; Nummer < 8; Nummer++) if (이름들[Nummer * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[Nummer * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[Nummer * 64 + 칸]);
            문자단말.Schrieven("  "); 문자단말.수쓰기(크기들[Nummer]); 문자단말.Schrieven("바이트\n");
        }
        문자단말.Schrieven(저장장치접속.사용가능 ? "Datei 8칸, 파일당 16384바이트; sync로 저장 장치에 보존\n"
            : "임시 Datei 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void Order(int[] 입력, int Starte, int Längd, int Akschoon) {
        while (Starte < Längd && 입력[Starte] == ' ') Starte++;
        int 끝 = Längd;
        while (끝 > Starte && 입력[끝 - 1] == ' ') 끝--;
        int Nummer = 끝 - Starte;
        if (Nummer < 1 || Nummer > 63) { 문자단말.Schrieven("올바르지 않은 Datei Naam\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) Naam[칸] = 칸 < Nummer ? 입력[Starte + 칸] : 0;
        int 번호 = 찾기(Naam, Nummer);
        if (번호 == -22) { 문자단말.Schrieven("올바르지 않은 Datei Naam\n"); return; }
        if (Akschoon == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.Schrieven("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.Schrieven("파일을 찾을 Nummer 없습니다\n");
        else if (Akschoon == 1) {
            int 주소 = 장치.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(장치.기억읽기(주소 + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.Schrieven("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] 입력, int Längd, String 문구) {
        if (Längd != 문구.length()) return false;
        for (int 칸 = 0; 칸 < Längd; 칸++) if (입력[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] 입력, int Längd, boolean 줄넘침) {
        if (정확(입력, Längd, ".cancel")) {
            편집중 = false; 문자단말.Schrieven("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(입력, Längd, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.Schrieven("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int Nummer = 0;
            while (Nummer < 64 && Naam[Nummer] != 0) Nummer++;
            int 결과 = 저장(Naam, Nummer, Bewarken, 편집크기);
            문자단말.Schrieven(결과 >= 0 ? "보존한 바이트 Nummer: " : "보존 실패: ");
            문자단말.수쓰기(결과); 문자단말.문자(10);
        } else if (줄넘침 || Längd + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int Nummer = 0; Nummer < Längd; Nummer++) Bewarken[편집크기++] = 입력[Nummer];
            Bewarken[편집크기++] = 10;
        }
    }

    static void Bispeel(String Datei, String 내용) {
        for (int Nummer = 0; Nummer < 64; Nummer++) Naam[Nummer] = Nummer < Datei.length() ? Datei.charAt(Nummer) : 0;
        for (int Nummer = 0; Nummer < 내용.length(); Nummer++) Bewarken[Nummer] = 내용.charAt(Nummer);
        저장(Naam, Datei.length(), Bewarken, 내용.length());
    }

    static void 준비() {
        Bispeel("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = 장치.자바파일묶음(), Gröte = 장치.자바파일묶음크기();
        if (Gröte < 8 || 실행관리.Nummer(묶음) != 0x464a4b4a) { 문자단말.Schrieven("올바르지 않은 Java Datei 묶음\n"); return; }
        int 개수 = 실행관리.Nummer(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Gröte - 8) / 72) { 문자단말.Schrieven("올바르지 않은 Java Datei 목록\n"); return; }
        for (int Nummer = 0; Nummer < 개수; Nummer++) {
            int 항목 = 묶음 + 8 + Nummer * 72, Längd = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) Naam[칸] = 장치.기억읽기(항목 + 칸);
            while (Längd < 64 && Naam[Längd] != 0) Längd++;
            int Positschoon = 실행관리.Nummer(항목 + 64), 파일크기 = 실행관리.Nummer(항목 + 68);
            if (!이름검사(Naam, Längd) || 파일크기 < 0 || 파일크기 > 최대크기 || Positschoon < 8 + 개수 * 72 || Positschoon > Gröte - 파일크기) {
                문자단말.Schrieven("올바르지 않은 Java Datei 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) Bewarken[칸] = 장치.기억읽기(묶음 + Positschoon + 칸);
            if (저장(Naam, Längd, Bewarken, 파일크기) < 0) { 문자단말.Schrieven("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
