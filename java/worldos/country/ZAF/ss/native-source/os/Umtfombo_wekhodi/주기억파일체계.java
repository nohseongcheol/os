// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Lifayela. 원본 Editha/컴파일 senyusamfula 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] libito = new int[64];
    static int[] Editha = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int Budze) {
        if (Budze < 1 || Budze > 63) return false;
        for (int 수 = 0; 수 < Budze; 수++) {
            int Sisindvo = 글자[수];
            if (!(Sisindvo >= 'a' && Sisindvo <= 'z') && !(Sisindvo >= 'A' && Sisindvo <= 'Z')
                && !(Sisindvo >= '0' && Sisindvo <= '9') && Sisindvo != '_' && Sisindvo != '-' && Sisindvo != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int 찾기(int[] 글자, int Budze) {
        if (!이름검사(글자, Budze)) return -22;
        for (int 수 = 0; 수 < 8; 수++) {
            boolean 같음 = 이름들[수 * 64 + Budze] == 0;
            for (int 칸 = 0; 칸 < Budze; 칸++) if (이름들[수 * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return 수;
        }
        return -2;
    }

    static int Gcina(int[] 글자, int Budze, int[] 자료, int Isayizi) {
        if (!이름검사(글자, Budze) || Isayizi < 0 || Isayizi > 자료.length) return -22;
        if (Isayizi > 최대크기) return -90;
        int 번호 = 찾기(글자, Budze);
        if (번호 == -2) {
            for (int 수 = 0; 수 < 8 && 번호 < 0; 수++) if (이름들[수 * 64] == 0 && 열림수[수] == 0) 번호 = 수;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int 주소 = 장치.파일기억() + 번호 * 최대크기;
        for (int 수 = 0; 수 < Isayizi; 수++) 장치.기억쓰기(주소 + 수, 자료[수]);
        for (int 수 = 0; 수 < 64; 수++) 이름들[번호 * 64 + 수] = 수 < Budze ? 글자[수] : 0;
        크기들[번호] = Isayizi;
        return Isayizi;
    }

    static void Luhlu() {
        for (int 수 = 0; 수 < 8; 수++) if (이름들[수 * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[수 * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[수 * 64 + 칸]);
            문자단말.쓰기("  "); 문자단말.수쓰기(크기들[수]); 문자단말.쓰기("바이트\n");
        }
        문자단말.쓰기(저장장치접속.사용가능 ? "Lifayela 8칸, 파일당 16384바이트; sync로 Gcina 장치에 보존\n"
            : "임시 Lifayela 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void 명령(int[] Siphakamiso, int 시작, int Budze, int 동작) {
        while (시작 < Budze && Siphakamiso[시작] == ' ') 시작++;
        int 끝 = Budze;
        while (끝 > 시작 && Siphakamiso[끝 - 1] == ' ') 끝--;
        int 수 = 끝 - 시작;
        if (수 < 1 || 수 > 63) { 문자단말.쓰기("올바르지 않은 Lifayela libito\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) libito[칸] = 칸 < 수 ? Siphakamiso[시작 + 칸] : 0;
        int 번호 = 찾기(libito, 수);
        if (번호 == -22) { 문자단말.쓰기("올바르지 않은 Lifayela libito\n"); return; }
        if (동작 == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.쓰기("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.쓰기("파일을 찾을 수 없습니다\n");
        else if (동작 == 1) {
            int 주소 = 장치.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(장치.기억읽기(주소 + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.쓰기("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] Siphakamiso, int Budze, String 문구) {
        if (Budze != 문구.length()) return false;
        for (int 칸 = 0; 칸 < Budze; 칸++) if (Siphakamiso[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] Siphakamiso, int Budze, boolean 줄넘침) {
        if (정확(Siphakamiso, Budze, ".cancel")) {
            편집중 = false; 문자단말.쓰기("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(Siphakamiso, Budze, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.쓰기("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int 수 = 0;
            while (수 < 64 && libito[수] != 0) 수++;
            int 결과 = Gcina(libito, 수, Editha, 편집크기);
            문자단말.쓰기(결과 >= 0 ? "보존한 바이트 수: " : "보존 senyusamfula: ");
            문자단말.수쓰기(결과); 문자단말.문자(10);
        } else if (줄넘침 || Budze + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int 수 = 0; 수 < Budze; 수++) Editha[편집크기++] = Siphakamiso[수];
            Editha[편집크기++] = 10;
        }
    }

    static void sifanekiso(String Lifayela, String Lokucuketfwe) {
        for (int 수 = 0; 수 < 64; 수++) libito[수] = 수 < Lifayela.length() ? Lifayela.charAt(수) : 0;
        for (int 수 = 0; 수 < Lokucuketfwe.length(); 수++) Editha[수] = Lokucuketfwe.charAt(수);
        Gcina(libito, Lifayela.length(), Editha, Lokucuketfwe.length());
    }

    static void 준비() {
        sifanekiso("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = 장치.자바파일묶음(), Isayizi = 장치.자바파일묶음크기();
        if (Isayizi < 8 || 실행관리.수(묶음) != 0x464a4b4a) { 문자단말.쓰기("올바르지 않은 Java Lifayela 묶음\n"); return; }
        int 개수 = 실행관리.수(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Isayizi - 8) / 72) { 문자단말.쓰기("올바르지 않은 Java Lifayela Luhlu\n"); return; }
        for (int 수 = 0; 수 < 개수; 수++) {
            int 항목 = 묶음 + 8 + 수 * 72, Budze = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) libito[칸] = 장치.기억읽기(항목 + 칸);
            while (Budze < 64 && libito[Budze] != 0) Budze++;
            int Sikhundla = 실행관리.수(항목 + 64), 파일크기 = 실행관리.수(항목 + 68);
            if (!이름검사(libito, Budze) || 파일크기 < 0 || 파일크기 > 최대크기 || Sikhundla < 8 + 개수 * 72 || Sikhundla > Isayizi - 파일크기) {
                문자단말.쓰기("올바르지 않은 Java Lifayela 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) Editha[칸] = 장치.기억읽기(묶음 + Sikhundla + 칸);
            if (Gcina(libito, Budze, Editha, 파일크기) < 0) { 문자단말.쓰기("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
