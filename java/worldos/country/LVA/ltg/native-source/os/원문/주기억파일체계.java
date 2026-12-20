// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Fails. 원본 편집/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] vuords = new int[64];
    static int[] 편집 = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int garums) {
        if (garums < 1 || garums > 63) return false;
        for (int numers = 0; numers < garums; numers++) {
            int 값 = 글자[numers];
            if (!(값 >= 'a' && 값 <= 'z') && !(값 >= 'A' && 값 <= 'Z')
                && !(값 >= '0' && 값 <= '9') && 값 != '_' && 값 != '-' && 값 != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int 찾기(int[] 글자, int garums) {
        if (!이름검사(글자, garums)) return -22;
        for (int numers = 0; numers < 8; numers++) {
            boolean 같음 = 이름들[numers * 64 + garums] == 0;
            for (int 칸 = 0; 칸 < garums; 칸++) if (이름들[numers * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return numers;
        }
        return -2;
    }

    static int Saglobuot(int[] 글자, int garums, int[] 자료, int Mārs) {
        if (!이름검사(글자, garums) || Mārs < 0 || Mārs > 자료.length) return -22;
        if (Mārs > 최대크기) return -90;
        int 번호 = 찾기(글자, garums);
        if (번호 == -2) {
            for (int numers = 0; numers < 8 && 번호 < 0; numers++) if (이름들[numers * 64] == 0 && 열림수[numers] == 0) 번호 = numers;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int 주소 = 장치.파일기억() + 번호 * 최대크기;
        for (int numers = 0; numers < Mārs; numers++) 장치.기억쓰기(주소 + numers, 자료[numers]);
        for (int numers = 0; numers < 64; numers++) 이름들[번호 * 64 + numers] = numers < garums ? 글자[numers] : 0;
        크기들[번호] = Mārs;
        return Mārs;
    }

    static void 목록() {
        for (int numers = 0; numers < 8; numers++) if (이름들[numers * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[numers * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[numers * 64 + 칸]);
            문자단말.쓰기("  "); 문자단말.수쓰기(크기들[numers]); 문자단말.쓰기("바이트\n");
        }
        문자단말.쓰기(저장장치접속.사용가능 ? "Fails 8칸, 파일당 16384바이트; sync로 Saglobuot 장치에 보존\n"
            : "임시 Fails 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void 명령(int[] 입력, int 시작, int garums, int 동작) {
        while (시작 < garums && 입력[시작] == ' ') 시작++;
        int 끝 = garums;
        while (끝 > 시작 && 입력[끝 - 1] == ' ') 끝--;
        int numers = 끝 - 시작;
        if (numers < 1 || numers > 63) { 문자단말.쓰기("올바르지 않은 Fails vuords\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) vuords[칸] = 칸 < numers ? 입력[시작 + 칸] : 0;
        int 번호 = 찾기(vuords, numers);
        if (번호 == -22) { 문자단말.쓰기("올바르지 않은 Fails vuords\n"); return; }
        if (동작 == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.쓰기("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.쓰기("파일을 찾을 numers 없습니다\n");
        else if (동작 == 1) {
            int 주소 = 장치.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(장치.기억읽기(주소 + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.쓰기("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] 입력, int garums, String 문구) {
        if (garums != 문구.length()) return false;
        for (int 칸 = 0; 칸 < garums; 칸++) if (입력[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] 입력, int garums, boolean 줄넘침) {
        if (정확(입력, garums, ".cancel")) {
            편집중 = false; 문자단말.쓰기("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(입력, garums, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.쓰기("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int numers = 0;
            while (numers < 64 && vuords[numers] != 0) numers++;
            int 결과 = Saglobuot(vuords, numers, 편집, 편집크기);
            문자단말.쓰기(결과 >= 0 ? "보존한 바이트 numers: " : "보존 실패: ");
            문자단말.수쓰기(결과); 문자단말.문자(10);
        } else if (줄넘침 || garums + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int numers = 0; numers < garums; numers++) 편집[편집크기++] = 입력[numers];
            편집[편집크기++] = 10;
        }
    }

    static void 예제(String Fails, String 내용) {
        for (int numers = 0; numers < 64; numers++) vuords[numers] = numers < Fails.length() ? Fails.charAt(numers) : 0;
        for (int numers = 0; numers < 내용.length(); numers++) 편집[numers] = 내용.charAt(numers);
        Saglobuot(vuords, Fails.length(), 편집, 내용.length());
    }

    static void 준비() {
        예제("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = 장치.자바파일묶음(), Mārs = 장치.자바파일묶음크기();
        if (Mārs < 8 || 실행관리.numers(묶음) != 0x464a4b4a) { 문자단말.쓰기("올바르지 않은 Java Fails 묶음\n"); return; }
        int 개수 = 실행관리.numers(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Mārs - 8) / 72) { 문자단말.쓰기("올바르지 않은 Java Fails 목록\n"); return; }
        for (int numers = 0; numers < 개수; numers++) {
            int 항목 = 묶음 + 8 + numers * 72, garums = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) vuords[칸] = 장치.기억읽기(항목 + 칸);
            while (garums < 64 && vuords[garums] != 0) garums++;
            int 위치 = 실행관리.numers(항목 + 64), 파일크기 = 실행관리.numers(항목 + 68);
            if (!이름검사(vuords, garums) || 파일크기 < 0 || 파일크기 > 최대크기 || 위치 < 8 + 개수 * 72 || 위치 > Mārs - 파일크기) {
                문자단말.쓰기("올바르지 않은 Java Fails 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) 편집[칸] = 장치.기억읽기(묶음 + 위치 + 칸);
            if (Saglobuot(vuords, garums, 편집, 파일크기) < 0) { 문자단말.쓰기("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
