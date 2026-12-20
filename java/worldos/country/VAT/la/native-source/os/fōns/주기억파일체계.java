// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 tabularium_informaticum. 원본 편집/컴파일 dēliquium 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] Nomen = new int[64];
    static int[] 편집 = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int longitūdō) {
        if (longitūdō < 1 || longitūdō > 63) return false;
        for (int numerus = 0; numerus < longitūdō; numerus++) {
            int 값 = 글자[numerus];
            if (!(값 >= 'a' && 값 <= 'z') && !(값 >= 'A' && 값 <= 'Z')
                && !(값 >= '0' && 값 <= '9') && 값 != '_' && 값 != '-' && 값 != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int 찾기(int[] 글자, int longitūdō) {
        if (!이름검사(글자, longitūdō)) return -22;
        for (int numerus = 0; numerus < 8; numerus++) {
            boolean 같음 = 이름들[numerus * 64 + longitūdō] == 0;
            for (int 칸 = 0; 칸 < longitūdō; 칸++) if (이름들[numerus * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return numerus;
        }
        return -2;
    }

    static int 저장(int[] 글자, int longitūdō, int[] 자료, int Magnitudo) {
        if (!이름검사(글자, longitūdō) || Magnitudo < 0 || Magnitudo > 자료.length) return -22;
        if (Magnitudo > 최대크기) return -90;
        int 번호 = 찾기(글자, longitūdō);
        if (번호 == -2) {
            for (int numerus = 0; numerus < 8 && 번호 < 0; numerus++) if (이름들[numerus * 64] == 0 && 열림수[numerus] == 0) 번호 = numerus;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int 주소 = 장치.파일기억() + 번호 * 최대크기;
        for (int numerus = 0; numerus < Magnitudo; numerus++) 장치.기억쓰기(주소 + numerus, 자료[numerus]);
        for (int numerus = 0; numerus < 64; numerus++) 이름들[번호 * 64 + numerus] = numerus < longitūdō ? 글자[numerus] : 0;
        크기들[번호] = Magnitudo;
        return Magnitudo;
    }

    static void repertorium() {
        for (int numerus = 0; numerus < 8; numerus++) if (이름들[numerus * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[numerus * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[numerus * 64 + 칸]);
            문자단말.쓰기("  "); 문자단말.수쓰기(크기들[numerus]); 문자단말.쓰기("octetus\n");
        }
        문자단말.쓰기(저장장치접속.사용가능 ? "tabularium_informaticum 8칸, 파일당 16384바이트; sync로 저장 장치에 보존\n"
            : "임시 tabularium_informaticum 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void 명령(int[] 입력, int 시작, int longitūdō, int āctiō) {
        while (시작 < longitūdō && 입력[시작] == ' ') 시작++;
        int 끝 = longitūdō;
        while (끝 > 시작 && 입력[끝 - 1] == ' ') 끝--;
        int numerus = 끝 - 시작;
        if (numerus < 1 || numerus > 63) { 문자단말.쓰기("올바르지 않은 tabularium_informaticum Nomen\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) Nomen[칸] = 칸 < numerus ? 입력[시작 + 칸] : 0;
        int 번호 = 찾기(Nomen, numerus);
        if (번호 == -22) { 문자단말.쓰기("올바르지 않은 tabularium_informaticum Nomen\n"); return; }
        if (āctiō == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.쓰기("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.쓰기("파일을 찾을 numerus 없습니다\n");
        else if (āctiō == 1) {
            int 주소 = 장치.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(장치.기억읽기(주소 + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.쓰기("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] 입력, int longitūdō, String 문구) {
        if (longitūdō != 문구.length()) return false;
        for (int 칸 = 0; 칸 < longitūdō; 칸++) if (입력[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] 입력, int longitūdō, boolean 줄넘침) {
        if (정확(입력, longitūdō, ".cancel")) {
            편집중 = false; 문자단말.쓰기("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(입력, longitūdō, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.쓰기("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int numerus = 0;
            while (numerus < 64 && Nomen[numerus] != 0) numerus++;
            int frūctus = 저장(Nomen, numerus, 편집, 편집크기);
            문자단말.쓰기(frūctus >= 0 ? "보존한 octetus numerus: " : "보존 dēliquium: ");
            문자단말.수쓰기(frūctus); 문자단말.문자(10);
        } else if (줄넘침 || longitūdō + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int numerus = 0; numerus < longitūdō; numerus++) 편집[편집크기++] = 입력[numerus];
            편집[편집크기++] = 10;
        }
    }

    static void exemplar(String tabularium_informaticum, String 내용) {
        for (int numerus = 0; numerus < 64; numerus++) Nomen[numerus] = numerus < tabularium_informaticum.length() ? tabularium_informaticum.charAt(numerus) : 0;
        for (int numerus = 0; numerus < 내용.length(); numerus++) 편집[numerus] = 내용.charAt(numerus);
        저장(Nomen, tabularium_informaticum.length(), 편집, 내용.length());
    }

    static void 준비() {
        exemplar("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = 장치.자바파일묶음(), Magnitudo = 장치.자바파일묶음크기();
        if (Magnitudo < 8 || 실행관리.numerus(묶음) != 0x464a4b4a) { 문자단말.쓰기("올바르지 않은 Java tabularium_informaticum 묶음\n"); return; }
        int 개수 = 실행관리.numerus(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Magnitudo - 8) / 72) { 문자단말.쓰기("올바르지 않은 Java tabularium_informaticum repertorium\n"); return; }
        for (int numerus = 0; numerus < 개수; numerus++) {
            int 항목 = 묶음 + 8 + numerus * 72, longitūdō = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) Nomen[칸] = 장치.기억읽기(항목 + 칸);
            while (longitūdō < 64 && Nomen[longitūdō] != 0) longitūdō++;
            int positiō = 실행관리.numerus(항목 + 64), 파일크기 = 실행관리.numerus(항목 + 68);
            if (!이름검사(Nomen, longitūdō) || 파일크기 < 0 || 파일크기 > 최대크기 || positiō < 8 + 개수 * 72 || positiō > Magnitudo - 파일크기) {
                문자단말.쓰기("올바르지 않은 Java tabularium_informaticum 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) 편집[칸] = 장치.기억읽기(묶음 + positiō + 칸);
            if (저장(Nomen, longitūdō, 편집, 파일크기) < 0) { 문자단말.쓰기("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
