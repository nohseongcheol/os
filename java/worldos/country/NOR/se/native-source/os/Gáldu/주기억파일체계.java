// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Fiila. 원본 편집/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] Namma = new int[64];
    static int[] 편집 = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int guhkkodat) {
        if (guhkkodat < 1 || guhkkodat > 63) return false;
        for (int nummar = 0; nummar < guhkkodat; nummar++) {
            int Árvu = 글자[nummar];
            if (!(Árvu >= 'a' && Árvu <= 'z') && !(Árvu >= 'A' && Árvu <= 'Z')
                && !(Árvu >= '0' && Árvu <= '9') && Árvu != '_' && Árvu != '-' && Árvu != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int 찾기(int[] 글자, int guhkkodat) {
        if (!이름검사(글자, guhkkodat)) return -22;
        for (int nummar = 0; nummar < 8; nummar++) {
            boolean 같음 = 이름들[nummar * 64 + guhkkodat] == 0;
            for (int 칸 = 0; 칸 < guhkkodat; 칸++) if (이름들[nummar * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return nummar;
        }
        return -2;
    }

    static int 저장(int[] 글자, int guhkkodat, int[] 자료, int Sturrodat) {
        if (!이름검사(글자, guhkkodat) || Sturrodat < 0 || Sturrodat > 자료.length) return -22;
        if (Sturrodat > 최대크기) return -90;
        int 번호 = 찾기(글자, guhkkodat);
        if (번호 == -2) {
            for (int nummar = 0; nummar < 8 && 번호 < 0; nummar++) if (이름들[nummar * 64] == 0 && 열림수[nummar] == 0) 번호 = nummar;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int 주소 = 장치.파일기억() + 번호 * 최대크기;
        for (int nummar = 0; nummar < Sturrodat; nummar++) 장치.기억쓰기(주소 + nummar, 자료[nummar]);
        for (int nummar = 0; nummar < 64; nummar++) 이름들[번호 * 64 + nummar] = nummar < guhkkodat ? 글자[nummar] : 0;
        크기들[번호] = Sturrodat;
        return Sturrodat;
    }

    static void 목록() {
        for (int nummar = 0; nummar < 8; nummar++) if (이름들[nummar * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[nummar * 64 + 칸] != 0; 칸++) 문자단말.čálamearka(이름들[nummar * 64 + 칸]);
            문자단말.Čále("  "); 문자단말.수쓰기(크기들[nummar]); 문자단말.Čále("바이트\n");
        }
        문자단말.Čále(저장장치접속.사용가능 ? "Fiila 8칸, 파일당 16384바이트; sync로 저장 장치에 보존\n"
            : "임시 Fiila 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void Gohččun(int[] biebman, int 시작, int guhkkodat, int Doaibma) {
        while (시작 < guhkkodat && biebman[시작] == ' ') 시작++;
        int 끝 = guhkkodat;
        while (끝 > 시작 && biebman[끝 - 1] == ' ') 끝--;
        int nummar = 끝 - 시작;
        if (nummar < 1 || nummar > 63) { 문자단말.Čále("올바르지 않은 Fiila Namma\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) Namma[칸] = 칸 < nummar ? biebman[시작 + 칸] : 0;
        int 번호 = 찾기(Namma, nummar);
        if (번호 == -22) { 문자단말.Čále("올바르지 않은 Fiila Namma\n"); return; }
        if (Doaibma == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.Čále("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.Čále("파일을 찾을 nummar 없습니다\n");
        else if (Doaibma == 1) {
            int 주소 = 장치.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.čálamearka(장치.기억읽기(주소 + 칸));
            문자단말.čálamearka(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.Čále("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] biebman, int guhkkodat, String 문구) {
        if (guhkkodat != 문구.length()) return false;
        for (int 칸 = 0; 칸 < guhkkodat; 칸++) if (biebman[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] biebman, int guhkkodat, boolean 줄넘침) {
        if (정확(biebman, guhkkodat, ".cancel")) {
            편집중 = false; 문자단말.Čále("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(biebman, guhkkodat, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.Čále("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int nummar = 0;
            while (nummar < 64 && Namma[nummar] != 0) nummar++;
            int boađus = 저장(Namma, nummar, 편집, 편집크기);
            문자단말.Čále(boađus >= 0 ? "보존한 바이트 nummar: " : "보존 실패: ");
            문자단말.수쓰기(boađus); 문자단말.čálamearka(10);
        } else if (줄넘침 || guhkkodat + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int nummar = 0; nummar < guhkkodat; nummar++) 편집[편집크기++] = biebman[nummar];
            편집[편집크기++] = 10;
        }
    }

    static void ovdamearka(String Fiila, String sisdoallu) {
        for (int nummar = 0; nummar < 64; nummar++) Namma[nummar] = nummar < Fiila.length() ? Fiila.charAt(nummar) : 0;
        for (int nummar = 0; nummar < sisdoallu.length(); nummar++) 편집[nummar] = sisdoallu.charAt(nummar);
        저장(Namma, Fiila.length(), 편집, sisdoallu.length());
    }

    static void 준비() {
        ovdamearka("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = 장치.자바파일묶음(), Sturrodat = 장치.자바파일묶음크기();
        if (Sturrodat < 8 || 실행관리.nummar(묶음) != 0x464a4b4a) { 문자단말.Čále("올바르지 않은 Java Fiila 묶음\n"); return; }
        int 개수 = 실행관리.nummar(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Sturrodat - 8) / 72) { 문자단말.Čále("올바르지 않은 Java Fiila 목록\n"); return; }
        for (int nummar = 0; nummar < 개수; nummar++) {
            int 항목 = 묶음 + 8 + nummar * 72, guhkkodat = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) Namma[칸] = 장치.기억읽기(항목 + 칸);
            while (guhkkodat < 64 && Namma[guhkkodat] != 0) guhkkodat++;
            int 위치 = 실행관리.nummar(항목 + 64), 파일크기 = 실행관리.nummar(항목 + 68);
            if (!이름검사(Namma, guhkkodat) || 파일크기 < 0 || 파일크기 > 최대크기 || 위치 < 8 + 개수 * 72 || 위치 > Sturrodat - 파일크기) {
                문자단말.Čále("올바르지 않은 Java Fiila 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) 편집[칸] = 장치.기억읽기(묶음 + 위치 + 칸);
            if (저장(Namma, guhkkodat, 편집, 파일크기) < 0) { 문자단말.Čále("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
