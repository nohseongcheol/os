// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Bestân. 원본 Bewurkje/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] Namme = new int[64];
    static int[] Bewurkje = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] Teken, int lingtemaat) {
        if (lingtemaat < 1 || lingtemaat > 63) return false;
        for (int nûmer = 0; nûmer < lingtemaat; nûmer++) {
            int Wearde = Teken[nûmer];
            if (!(Wearde >= 'a' && Wearde <= 'z') && !(Wearde >= 'A' && Wearde <= 'Z')
                && !(Wearde >= '0' && Wearde <= '9') && Wearde != '_' && Wearde != '-' && Wearde != '.') return false;
        }
        return Teken[0] != '.';
    }

    static int 찾기(int[] Teken, int lingtemaat) {
        if (!이름검사(Teken, lingtemaat)) return -22;
        for (int nûmer = 0; nûmer < 8; nûmer++) {
            boolean 같음 = 이름들[nûmer * 64 + lingtemaat] == 0;
            for (int 칸 = 0; 칸 < lingtemaat; 칸++) if (이름들[nûmer * 64 + 칸] != Teken[칸]) 같음 = false;
            if (같음) return nûmer;
        }
        return -2;
    }

    static int 저장(int[] Teken, int lingtemaat, int[] 자료, int Grutte) {
        if (!이름검사(Teken, lingtemaat) || Grutte < 0 || Grutte > 자료.length) return -22;
        if (Grutte > 최대크기) return -90;
        int 번호 = 찾기(Teken, lingtemaat);
        if (번호 == -2) {
            for (int nûmer = 0; nûmer < 8 && 번호 < 0; nûmer++) if (이름들[nûmer * 64] == 0 && 열림수[nûmer] == 0) 번호 = nûmer;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int Adres = Apparaat.파일기억() + 번호 * 최대크기;
        for (int nûmer = 0; nûmer < Grutte; nûmer++) Apparaat.기억쓰기(Adres + nûmer, 자료[nûmer]);
        for (int nûmer = 0; nûmer < 64; nûmer++) 이름들[번호 * 64 + nûmer] = nûmer < lingtemaat ? Teken[nûmer] : 0;
        크기들[번호] = Grutte;
        return Grutte;
    }

    static void List() {
        for (int nûmer = 0; nûmer < 8; nûmer++) if (이름들[nûmer * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[nûmer * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[nûmer * 64 + 칸]);
            문자단말.Skriuwe("  "); 문자단말.수쓰기(크기들[nûmer]); 문자단말.Skriuwe("바이트\n");
        }
        문자단말.Skriuwe(저장장치접속.사용가능 ? "Bestân 8칸, 파일당 16384바이트; sync로 저장 장치에 보존\n"
            : "임시 Bestân 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void Kommando(int[] Ynfier, int Start, int lingtemaat, int Aksje) {
        while (Start < lingtemaat && Ynfier[Start] == ' ') Start++;
        int 끝 = lingtemaat;
        while (끝 > Start && Ynfier[끝 - 1] == ' ') 끝--;
        int nûmer = 끝 - Start;
        if (nûmer < 1 || nûmer > 63) { 문자단말.Skriuwe("올바르지 않은 Bestân Namme\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) Namme[칸] = 칸 < nûmer ? Ynfier[Start + 칸] : 0;
        int 번호 = 찾기(Namme, nûmer);
        if (번호 == -22) { 문자단말.Skriuwe("올바르지 않은 Bestân Namme\n"); return; }
        if (Aksje == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.Skriuwe("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.Skriuwe("파일을 찾을 nûmer 없습니다\n");
        else if (Aksje == 1) {
            int Adres = Apparaat.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(Apparaat.기억읽기(Adres + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.Skriuwe("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] Ynfier, int lingtemaat, String 문구) {
        if (lingtemaat != 문구.length()) return false;
        for (int 칸 = 0; 칸 < lingtemaat; 칸++) if (Ynfier[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] Ynfier, int lingtemaat, boolean 줄넘침) {
        if (정확(Ynfier, lingtemaat, ".cancel")) {
            편집중 = false; 문자단말.Skriuwe("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(Ynfier, lingtemaat, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.Skriuwe("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int nûmer = 0;
            while (nûmer < 64 && Namme[nûmer] != 0) nûmer++;
            int ôfrin = 저장(Namme, nûmer, Bewurkje, 편집크기);
            문자단말.Skriuwe(ôfrin >= 0 ? "보존한 바이트 nûmer: " : "보존 실패: ");
            문자단말.수쓰기(ôfrin); 문자단말.문자(10);
        } else if (줄넘침 || lingtemaat + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int nûmer = 0; nûmer < lingtemaat; nûmer++) Bewurkje[편집크기++] = Ynfier[nûmer];
            Bewurkje[편집크기++] = 10;
        }
    }

    static void Foarbylden(String Bestân, String Ynhâld) {
        for (int nûmer = 0; nûmer < 64; nûmer++) Namme[nûmer] = nûmer < Bestân.length() ? Bestân.charAt(nûmer) : 0;
        for (int nûmer = 0; nûmer < Ynhâld.length(); nûmer++) Bewurkje[nûmer] = Ynhâld.charAt(nûmer);
        저장(Namme, Bestân.length(), Bewurkje, Ynhâld.length());
    }

    static void 준비() {
        Foarbylden("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = Apparaat.자바파일묶음(), Grutte = Apparaat.자바파일묶음크기();
        if (Grutte < 8 || 실행관리.nûmer(묶음) != 0x464a4b4a) { 문자단말.Skriuwe("올바르지 않은 Java Bestân 묶음\n"); return; }
        int 개수 = 실행관리.nûmer(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Grutte - 8) / 72) { 문자단말.Skriuwe("올바르지 않은 Java Bestân List\n"); return; }
        for (int nûmer = 0; nûmer < 개수; nûmer++) {
            int 항목 = 묶음 + 8 + nûmer * 72, lingtemaat = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) Namme[칸] = Apparaat.기억읽기(항목 + 칸);
            while (lingtemaat < 64 && Namme[lingtemaat] != 0) lingtemaat++;
            int plak = 실행관리.nûmer(항목 + 64), 파일크기 = 실행관리.nûmer(항목 + 68);
            if (!이름검사(Namme, lingtemaat) || 파일크기 < 0 || 파일크기 > 최대크기 || plak < 8 + 개수 * 72 || plak > Grutte - 파일크기) {
                문자단말.Skriuwe("올바르지 않은 Java Bestân 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) Bewurkje[칸] = Apparaat.기억읽기(묶음 + plak + 칸);
            if (저장(Namme, lingtemaat, Bewurkje, 파일크기) < 0) { 문자단말.Skriuwe("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
