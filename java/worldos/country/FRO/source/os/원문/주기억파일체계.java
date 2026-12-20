// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Fíla. 원본 편집/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] Navn = new int[64];
    static int[] 편집 = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int longd) {
        if (longd < 1 || longd > 63) return false;
        for (int tal = 0; tal < longd; tal++) {
            int Virði = 글자[tal];
            if (!(Virði >= 'a' && Virði <= 'z') && !(Virði >= 'A' && Virði <= 'Z')
                && !(Virði >= '0' && Virði <= '9') && Virði != '_' && Virði != '-' && Virði != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int 찾기(int[] 글자, int longd) {
        if (!이름검사(글자, longd)) return -22;
        for (int tal = 0; tal < 8; tal++) {
            boolean 같음 = 이름들[tal * 64 + longd] == 0;
            for (int 칸 = 0; 칸 < longd; 칸++) if (이름들[tal * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return tal;
        }
        return -2;
    }

    static int Goym(int[] 글자, int longd, int[] dáta, int Stødd) {
        if (!이름검사(글자, longd) || Stødd < 0 || Stødd > dáta.length) return -22;
        if (Stødd > 최대크기) return -90;
        int 번호 = 찾기(글자, longd);
        if (번호 == -2) {
            for (int tal = 0; tal < 8 && 번호 < 0; tal++) if (이름들[tal * 64] == 0 && 열림수[tal] == 0) 번호 = tal;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int 주소 = 장치.파일기억() + 번호 * 최대크기;
        for (int tal = 0; tal < Stødd; tal++) 장치.기억쓰기(주소 + tal, dáta[tal]);
        for (int tal = 0; tal < 64; tal++) 이름들[번호 * 64 + tal] = tal < longd ? 글자[tal] : 0;
        크기들[번호] = Stødd;
        return Stødd;
    }

    static void 목록() {
        for (int tal = 0; tal < 8; tal++) if (이름들[tal * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[tal * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[tal * 64 + 칸]);
            문자단말.쓰기("  "); 문자단말.수쓰기(크기들[tal]); 문자단말.쓰기("바이트\n");
        }
        문자단말.쓰기(저장장치접속.사용가능 ? "Fíla 8칸, 파일당 16384바이트; sync로 Goym 장치에 보존\n"
            : "임시 Fíla 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void Stýriboð(int[] 입력, int Koyr, int longd, int 동작) {
        while (Koyr < longd && 입력[Koyr] == ' ') Koyr++;
        int 끝 = longd;
        while (끝 > Koyr && 입력[끝 - 1] == ' ') 끝--;
        int tal = 끝 - Koyr;
        if (tal < 1 || tal > 63) { 문자단말.쓰기("올바르지 않은 Fíla Navn\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) Navn[칸] = 칸 < tal ? 입력[Koyr + 칸] : 0;
        int 번호 = 찾기(Navn, tal);
        if (번호 == -22) { 문자단말.쓰기("올바르지 않은 Fíla Navn\n"); return; }
        if (동작 == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.쓰기("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.쓰기("파일을 찾을 tal 없습니다\n");
        else if (동작 == 1) {
            int 주소 = 장치.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(장치.기억읽기(주소 + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.쓰기("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] 입력, int longd, String 문구) {
        if (longd != 문구.length()) return false;
        for (int 칸 = 0; 칸 < longd; 칸++) if (입력[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] 입력, int longd, boolean 줄넘침) {
        if (정확(입력, longd, ".cancel")) {
            편집중 = false; 문자단말.쓰기("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(입력, longd, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.쓰기("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int tal = 0;
            while (tal < 64 && Navn[tal] != 0) tal++;
            int úrslit = Goym(Navn, tal, 편집, 편집크기);
            문자단말.쓰기(úrslit >= 0 ? "보존한 바이트 tal: " : "보존 실패: ");
            문자단말.수쓰기(úrslit); 문자단말.문자(10);
        } else if (줄넘침 || longd + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int tal = 0; tal < longd; tal++) 편집[편집크기++] = 입력[tal];
            편집[편집크기++] = 10;
        }
    }

    static void Dømi(String Fíla, String 내용) {
        for (int tal = 0; tal < 64; tal++) Navn[tal] = tal < Fíla.length() ? Fíla.charAt(tal) : 0;
        for (int tal = 0; tal < 내용.length(); tal++) 편집[tal] = 내용.charAt(tal);
        Goym(Navn, Fíla.length(), 편집, 내용.length());
    }

    static void 준비() {
        Dømi("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = 장치.자바파일묶음(), Stødd = 장치.자바파일묶음크기();
        if (Stødd < 8 || 실행관리.tal(묶음) != 0x464a4b4a) { 문자단말.쓰기("올바르지 않은 Java Fíla 묶음\n"); return; }
        int 개수 = 실행관리.tal(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Stødd - 8) / 72) { 문자단말.쓰기("올바르지 않은 Java Fíla 목록\n"); return; }
        for (int tal = 0; tal < 개수; tal++) {
            int 항목 = 묶음 + 8 + tal * 72, longd = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) Navn[칸] = 장치.기억읽기(항목 + 칸);
            while (longd < 64 && Navn[longd] != 0) longd++;
            int støða = 실행관리.tal(항목 + 64), 파일크기 = 실행관리.tal(항목 + 68);
            if (!이름검사(Navn, longd) || 파일크기 < 0 || 파일크기 > 최대크기 || støða < 8 + 개수 * 72 || støða > Stødd - 파일크기) {
                문자단말.쓰기("올바르지 않은 Java Fíla 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) 편집[칸] = 장치.기억읽기(묶음 + støða + 칸);
            if (Goym(Navn, longd, 편집, 파일크기) < 0) { 문자단말.쓰기("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
