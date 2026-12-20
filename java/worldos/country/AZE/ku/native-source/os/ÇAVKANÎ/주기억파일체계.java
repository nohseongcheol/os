// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Pel. 원본 Sererastkirin/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] Nav = new int[64];
    static int[] Sererastkirin = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int dirêjahî) {
        if (dirêjahî < 1 || dirêjahî > 63) return false;
        for (int 수 = 0; 수 < dirêjahî; 수++) {
            int Nirx = 글자[수];
            if (!(Nirx >= 'a' && Nirx <= 'z') && !(Nirx >= 'A' && Nirx <= 'Z')
                && !(Nirx >= '0' && Nirx <= '9') && Nirx != '_' && Nirx != '-' && Nirx != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int 찾기(int[] 글자, int dirêjahî) {
        if (!이름검사(글자, dirêjahî)) return -22;
        for (int 수 = 0; 수 < 8; 수++) {
            boolean 같음 = 이름들[수 * 64 + dirêjahî] == 0;
            for (int 칸 = 0; 칸 < dirêjahî; 칸++) if (이름들[수 * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return 수;
        }
        return -2;
    }

    static int 저장(int[] 글자, int dirêjahî, int[] 자료, int Mezinahî) {
        if (!이름검사(글자, dirêjahî) || Mezinahî < 0 || Mezinahî > 자료.length) return -22;
        if (Mezinahî > 최대크기) return -90;
        int 번호 = 찾기(글자, dirêjahî);
        if (번호 == -2) {
            for (int 수 = 0; 수 < 8 && 번호 < 0; 수++) if (이름들[수 * 64] == 0 && 열림수[수] == 0) 번호 = 수;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int 주소 = 장치.파일기억() + 번호 * 최대크기;
        for (int 수 = 0; 수 < Mezinahî; 수++) 장치.기억쓰기(주소 + 수, 자료[수]);
        for (int 수 = 0; 수 < 64; 수++) 이름들[번호 * 64 + 수] = 수 < dirêjahî ? 글자[수] : 0;
        크기들[번호] = Mezinahî;
        return Mezinahî;
    }

    static void 목록() {
        for (int 수 = 0; 수 < 8; 수++) if (이름들[수 * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[수 * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[수 * 64 + 칸]);
            문자단말.Binivîse("  "); 문자단말.수쓰기(크기들[수]); 문자단말.Binivîse("바이트\n");
        }
        문자단말.Binivîse(저장장치접속.사용가능 ? "Pel 8칸, 파일당 16384바이트; sync로 저장 장치에 보존\n"
            : "임시 Pel 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void Ferman(int[] 입력, int Bimeşîne, int dirêjahî, int Çalakî) {
        while (Bimeşîne < dirêjahî && 입력[Bimeşîne] == ' ') Bimeşîne++;
        int 끝 = dirêjahî;
        while (끝 > Bimeşîne && 입력[끝 - 1] == ' ') 끝--;
        int 수 = 끝 - Bimeşîne;
        if (수 < 1 || 수 > 63) { 문자단말.Binivîse("올바르지 않은 Pel Nav\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) Nav[칸] = 칸 < 수 ? 입력[Bimeşîne + 칸] : 0;
        int 번호 = 찾기(Nav, 수);
        if (번호 == -22) { 문자단말.Binivîse("올바르지 않은 Pel Nav\n"); return; }
        if (Çalakî == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.Binivîse("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.Binivîse("파일을 찾을 수 없습니다\n");
        else if (Çalakî == 1) {
            int 주소 = 장치.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(장치.기억읽기(주소 + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.Binivîse("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] 입력, int dirêjahî, String 문구) {
        if (dirêjahî != 문구.length()) return false;
        for (int 칸 = 0; 칸 < dirêjahî; 칸++) if (입력[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] 입력, int dirêjahî, boolean 줄넘침) {
        if (정확(입력, dirêjahî, ".cancel")) {
            편집중 = false; 문자단말.Binivîse("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(입력, dirêjahî, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.Binivîse("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int 수 = 0;
            while (수 < 64 && Nav[수] != 0) 수++;
            int 결과 = 저장(Nav, 수, Sererastkirin, 편집크기);
            문자단말.Binivîse(결과 >= 0 ? "보존한 바이트 수: " : "보존 실패: ");
            문자단말.수쓰기(결과); 문자단말.문자(10);
        } else if (줄넘침 || dirêjahî + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int 수 = 0; 수 < dirêjahî; 수++) Sererastkirin[편집크기++] = 입력[수];
            Sererastkirin[편집크기++] = 10;
        }
    }

    static void Mînak(String Pel, String 내용) {
        for (int 수 = 0; 수 < 64; 수++) Nav[수] = 수 < Pel.length() ? Pel.charAt(수) : 0;
        for (int 수 = 0; 수 < 내용.length(); 수++) Sererastkirin[수] = 내용.charAt(수);
        저장(Nav, Pel.length(), Sererastkirin, 내용.length());
    }

    static void 준비() {
        Mînak("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = 장치.자바파일묶음(), Mezinahî = 장치.자바파일묶음크기();
        if (Mezinahî < 8 || 실행관리.수(묶음) != 0x464a4b4a) { 문자단말.Binivîse("올바르지 않은 Java Pel 묶음\n"); return; }
        int 개수 = 실행관리.수(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Mezinahî - 8) / 72) { 문자단말.Binivîse("올바르지 않은 Java Pel 목록\n"); return; }
        for (int 수 = 0; 수 < 개수; 수++) {
            int 항목 = 묶음 + 8 + 수 * 72, dirêjahî = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) Nav[칸] = 장치.기억읽기(항목 + 칸);
            while (dirêjahî < 64 && Nav[dirêjahî] != 0) dirêjahî++;
            int Cih = 실행관리.수(항목 + 64), 파일크기 = 실행관리.수(항목 + 68);
            if (!이름검사(Nav, dirêjahî) || 파일크기 < 0 || 파일크기 > 최대크기 || Cih < 8 + 개수 * 72 || Cih > Mezinahî - 파일크기) {
                문자단말.Binivîse("올바르지 않은 Java Pel 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) Sererastkirin[칸] = 장치.기억읽기(묶음 + Cih + 칸);
            if (저장(Nav, dirêjahî, Sererastkirin, 파일크기) < 0) { 문자단말.Binivîse("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
