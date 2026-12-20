// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Zbiōr. 원본 Edycyjo/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] miano = new int[64];
    static int[] Edycyjo = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] Znak, int dugość) {
        if (dugość < 1 || dugość > 63) return false;
        for (int ličba = 0; ličba < dugość; ličba++) {
            int Werta = Znak[ličba];
            if (!(Werta >= 'a' && Werta <= 'z') && !(Werta >= 'A' && Werta <= 'Z')
                && !(Werta >= '0' && Werta <= '9') && Werta != '_' && Werta != '-' && Werta != '.') return false;
        }
        return Znak[0] != '.';
    }

    static int 찾기(int[] Znak, int dugość) {
        if (!이름검사(Znak, dugość)) return -22;
        for (int ličba = 0; ličba < 8; ličba++) {
            boolean 같음 = 이름들[ličba * 64 + dugość] == 0;
            for (int 칸 = 0; 칸 < dugość; 칸++) if (이름들[ličba * 64 + 칸] != Znak[칸]) 같음 = false;
            if (같음) return ličba;
        }
        return -2;
    }

    static int 저장(int[] Znak, int dugość, int[] 자료, int Rozmior_bajty) {
        if (!이름검사(Znak, dugość) || Rozmior_bajty < 0 || Rozmior_bajty > 자료.length) return -22;
        if (Rozmior_bajty > 최대크기) return -90;
        int 번호 = 찾기(Znak, dugość);
        if (번호 == -2) {
            for (int ličba = 0; ličba < 8 && 번호 < 0; ličba++) if (이름들[ličba * 64] == 0 && 열림수[ličba] == 0) 번호 = ličba;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int Adresa = Maszina.파일기억() + 번호 * 최대크기;
        for (int ličba = 0; ličba < Rozmior_bajty; ličba++) Maszina.기억쓰기(Adresa + ličba, 자료[ličba]);
        for (int ličba = 0; ličba < 64; ličba++) 이름들[번호 * 64 + ličba] = ličba < dugość ? Znak[ličba] : 0;
        크기들[번호] = Rozmior_bajty;
        return Rozmior_bajty;
    }

    static void Wykoz() {
        for (int ličba = 0; ličba < 8; ličba++) if (이름들[ličba * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[ličba * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[ličba * 64 + 칸]);
            문자단말.쓰기("  "); 문자단말.수쓰기(크기들[ličba]); 문자단말.쓰기("bajta\n");
        }
        문자단말.쓰기(저장장치접속.사용가능 ? "Zbiōr 8칸, 파일당 16384바이트; sync로 저장 장치에 보존\n"
            : "임시 Zbiōr 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void 명령(int[] Wkludzanie, int 시작, int dugość, int akcyjŏ) {
        while (시작 < dugość && Wkludzanie[시작] == ' ') 시작++;
        int 끝 = dugość;
        while (끝 > 시작 && Wkludzanie[끝 - 1] == ' ') 끝--;
        int ličba = 끝 - 시작;
        if (ličba < 1 || ličba > 63) { 문자단말.쓰기("올바르지 않은 Zbiōr miano\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) miano[칸] = 칸 < ličba ? Wkludzanie[시작 + 칸] : 0;
        int 번호 = 찾기(miano, ličba);
        if (번호 == -22) { 문자단말.쓰기("올바르지 않은 Zbiōr miano\n"); return; }
        if (akcyjŏ == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.쓰기("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.쓰기("파일을 찾을 ličba 없습니다\n");
        else if (akcyjŏ == 1) {
            int Adresa = Maszina.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(Maszina.기억읽기(Adresa + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.쓰기("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] Wkludzanie, int dugość, String 문구) {
        if (dugość != 문구.length()) return false;
        for (int 칸 = 0; 칸 < dugość; 칸++) if (Wkludzanie[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] Wkludzanie, int dugość, boolean 줄넘침) {
        if (정확(Wkludzanie, dugość, ".cancel")) {
            편집중 = false; 문자단말.쓰기("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(Wkludzanie, dugość, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.쓰기("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int ličba = 0;
            while (ličba < 64 && miano[ličba] != 0) ličba++;
            int Wynik = 저장(miano, ličba, Edycyjo, 편집크기);
            문자단말.쓰기(Wynik >= 0 ? "보존한 bajta ličba: " : "보존 실패: ");
            문자단말.수쓰기(Wynik); 문자단말.문자(10);
        } else if (줄넘침 || dugość + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int ličba = 0; ličba < dugość; ličba++) Edycyjo[편집크기++] = Wkludzanie[ličba];
            Edycyjo[편집크기++] = 10;
        }
    }

    static void przikłŏd(String Zbiōr, String Zawartość) {
        for (int ličba = 0; ličba < 64; ličba++) miano[ličba] = ličba < Zbiōr.length() ? Zbiōr.charAt(ličba) : 0;
        for (int ličba = 0; ličba < Zawartość.length(); ličba++) Edycyjo[ličba] = Zawartość.charAt(ličba);
        저장(miano, Zbiōr.length(), Edycyjo, Zawartość.length());
    }

    static void 준비() {
        przikłŏd("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = Maszina.자바파일묶음(), Rozmior_bajty = Maszina.자바파일묶음크기();
        if (Rozmior_bajty < 8 || 실행관리.ličba(묶음) != 0x464a4b4a) { 문자단말.쓰기("올바르지 않은 Java Zbiōr 묶음\n"); return; }
        int 개수 = 실행관리.ličba(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Rozmior_bajty - 8) / 72) { 문자단말.쓰기("올바르지 않은 Java Zbiōr Wykoz\n"); return; }
        for (int ličba = 0; ličba < 개수; ličba++) {
            int 항목 = 묶음 + 8 + ličba * 72, dugość = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) miano[칸] = Maszina.기억읽기(항목 + 칸);
            while (dugość < 64 && miano[dugość] != 0) dugość++;
            int Położynie = 실행관리.ličba(항목 + 64), 파일크기 = 실행관리.ličba(항목 + 68);
            if (!이름검사(miano, dugość) || 파일크기 < 0 || 파일크기 > 최대크기 || Położynie < 8 + 개수 * 72 || Położynie > Rozmior_bajty - 파일크기) {
                문자단말.쓰기("올바르지 않은 Java Zbiōr 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) Edycyjo[칸] = Maszina.기억읽기(묶음 + Położynie + 칸);
            if (저장(miano, dugość, Edycyjo, 파일크기) < 0) { 문자단말.쓰기("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
