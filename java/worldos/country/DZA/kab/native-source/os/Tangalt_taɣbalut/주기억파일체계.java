// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Afaylu. 원본 Ẓreg/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] Isem = new int[64];
    static int[] Ẓreg = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] Asekkil, int Tanzagt) {
        if (Tanzagt < 1 || Tanzagt > 63) return false;
        for (int 수 = 0; 수 < Tanzagt; 수++) {
            int Azal = Asekkil[수];
            if (!(Azal >= 'a' && Azal <= 'z') && !(Azal >= 'A' && Azal <= 'Z')
                && !(Azal >= '0' && Azal <= '9') && Azal != '_' && Azal != '-' && Azal != '.') return false;
        }
        return Asekkil[0] != '.';
    }

    static int Nadi(int[] Asekkil, int Tanzagt) {
        if (!이름검사(Asekkil, Tanzagt)) return -22;
        for (int 수 = 0; 수 < 8; 수++) {
            boolean 같음 = 이름들[수 * 64 + Tanzagt] == 0;
            for (int 칸 = 0; 칸 < Tanzagt; 칸++) if (이름들[수 * 64 + 칸] != Asekkil[칸]) 같음 = false;
            if (같음) return 수;
        }
        return -2;
    }

    static int Sekles(int[] Asekkil, int Tanzagt, int[] 자료, int Teɣzi) {
        if (!이름검사(Asekkil, Tanzagt) || Teɣzi < 0 || Teɣzi > 자료.length) return -22;
        if (Teɣzi > 최대크기) return -90;
        int 번호 = Nadi(Asekkil, Tanzagt);
        if (번호 == -2) {
            for (int 수 = 0; 수 < 8 && 번호 < 0; 수++) if (이름들[수 * 64] == 0 && 열림수[수] == 0) 번호 = 수;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int Tansa = Ibenk.파일기억() + 번호 * 최대크기;
        for (int 수 = 0; 수 < Teɣzi; 수++) Ibenk.기억쓰기(Tansa + 수, 자료[수]);
        for (int 수 = 0; 수 < 64; 수++) 이름들[번호 * 64 + 수] = 수 < Tanzagt ? Asekkil[수] : 0;
        크기들[번호] = Teɣzi;
        return Teɣzi;
    }

    static void Tabdart() {
        for (int 수 = 0; 수 < 8; 수++) if (이름들[수 * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[수 * 64 + 칸] != 0; 칸++) 문자단말.asekkil(이름들[수 * 64 + 칸]);
            문자단말.쓰기("  "); 문자단말.수쓰기(크기들[수]); 문자단말.쓰기("aṭamdan\n");
        }
        문자단말.쓰기(저장장치접속.사용가능 ? "Afaylu 8칸, 파일당 16384바이트; sync로 Sekles 장치에 보존\n"
            : "임시 Afaylu 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void 명령(int[] Anekcam, int 시작, int Tanzagt, int Tigawt) {
        while (시작 < Tanzagt && Anekcam[시작] == ' ') 시작++;
        int 끝 = Tanzagt;
        while (끝 > 시작 && Anekcam[끝 - 1] == ' ') 끝--;
        int 수 = 끝 - 시작;
        if (수 < 1 || 수 > 63) { 문자단말.쓰기("올바르지 않은 Afaylu Isem\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) Isem[칸] = 칸 < 수 ? Anekcam[시작 + 칸] : 0;
        int 번호 = Nadi(Isem, 수);
        if (번호 == -22) { 문자단말.쓰기("올바르지 않은 Afaylu Isem\n"); return; }
        if (Tigawt == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.쓰기("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.쓰기("파일을 찾을 수 없습니다\n");
        else if (Tigawt == 1) {
            int Tansa = Ibenk.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.asekkil(Ibenk.기억읽기(Tansa + 칸));
            문자단말.asekkil(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.쓰기("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] Anekcam, int Tanzagt, String 문구) {
        if (Tanzagt != 문구.length()) return false;
        for (int 칸 = 0; 칸 < Tanzagt; 칸++) if (Anekcam[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] Anekcam, int Tanzagt, boolean 줄넘침) {
        if (정확(Anekcam, Tanzagt, ".cancel")) {
            편집중 = false; 문자단말.쓰기("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(Anekcam, Tanzagt, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.쓰기("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int 수 = 0;
            while (수 < 64 && Isem[수] != 0) 수++;
            int Agmuḍ = Sekles(Isem, 수, Ẓreg, 편집크기);
            문자단말.쓰기(Agmuḍ >= 0 ? "보존한 aṭamdan 수: " : "보존 실패: ");
            문자단말.수쓰기(Agmuḍ); 문자단말.asekkil(10);
        } else if (줄넘침 || Tanzagt + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int 수 = 0; 수 < Tanzagt; 수++) Ẓreg[편집크기++] = Anekcam[수];
            Ẓreg[편집크기++] = 10;
        }
    }

    static void Imedyaten(String Afaylu, String Agbur) {
        for (int 수 = 0; 수 < 64; 수++) Isem[수] = 수 < Afaylu.length() ? Afaylu.charAt(수) : 0;
        for (int 수 = 0; 수 < Agbur.length(); 수++) Ẓreg[수] = Agbur.charAt(수);
        Sekles(Isem, Afaylu.length(), Ẓreg, Agbur.length());
    }

    static void 준비() {
        Imedyaten("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = Ibenk.자바파일묶음(), Teɣzi = Ibenk.자바파일묶음크기();
        if (Teɣzi < 8 || 실행관리.수(묶음) != 0x464a4b4a) { 문자단말.쓰기("올바르지 않은 Java Afaylu 묶음\n"); return; }
        int 개수 = 실행관리.수(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Teɣzi - 8) / 72) { 문자단말.쓰기("올바르지 않은 Java Afaylu Tabdart\n"); return; }
        for (int 수 = 0; 수 < 개수; 수++) {
            int 항목 = 묶음 + 8 + 수 * 72, Tanzagt = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) Isem[칸] = Ibenk.기억읽기(항목 + 칸);
            while (Tanzagt < 64 && Isem[Tanzagt] != 0) Tanzagt++;
            int Adeg = 실행관리.수(항목 + 64), 파일크기 = 실행관리.수(항목 + 68);
            if (!이름검사(Isem, Tanzagt) || 파일크기 < 0 || 파일크기 > 최대크기 || Adeg < 8 + 개수 * 72 || Adeg > Teɣzi - 파일크기) {
                문자단말.쓰기("올바르지 않은 Java Afaylu 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) Ẓreg[칸] = Ibenk.기억읽기(묶음 + Adeg + 칸);
            if (Sekles(Isem, Tanzagt, Ẓreg, 파일크기) < 0) { 문자단말.쓰기("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
