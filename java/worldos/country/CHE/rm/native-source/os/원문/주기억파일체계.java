// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Datoteca. 원본 편집/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] num = new int[64];
    static int[] 편집 = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int 길이) {
        if (길이 < 1 || 길이 > 63) return false;
        for (int numer = 0; numer < 길이; numer++) {
            int Valuta = 글자[numer];
            if (!(Valuta >= 'a' && Valuta <= 'z') && !(Valuta >= 'A' && Valuta <= 'Z')
                && !(Valuta >= '0' && Valuta <= '9') && Valuta != '_' && Valuta != '-' && Valuta != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int 찾기(int[] 글자, int 길이) {
        if (!이름검사(글자, 길이)) return -22;
        for (int numer = 0; numer < 8; numer++) {
            boolean 같음 = 이름들[numer * 64 + 길이] == 0;
            for (int 칸 = 0; 칸 < 길이; 칸++) if (이름들[numer * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return numer;
        }
        return -2;
    }

    static int 저장(int[] 글자, int 길이, int[] 자료, int Grondezza) {
        if (!이름검사(글자, 길이) || Grondezza < 0 || Grondezza > 자료.length) return -22;
        if (Grondezza > 최대크기) return -90;
        int 번호 = 찾기(글자, 길이);
        if (번호 == -2) {
            for (int numer = 0; numer < 8 && 번호 < 0; numer++) if (이름들[numer * 64] == 0 && 열림수[numer] == 0) 번호 = numer;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int 주소 = 장치.파일기억() + 번호 * 최대크기;
        for (int numer = 0; numer < Grondezza; numer++) 장치.기억쓰기(주소 + numer, 자료[numer]);
        for (int numer = 0; numer < 64; numer++) 이름들[번호 * 64 + numer] = numer < 길이 ? 글자[numer] : 0;
        크기들[번호] = Grondezza;
        return Grondezza;
    }

    static void 목록() {
        for (int numer = 0; numer < 8; numer++) if (이름들[numer * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[numer * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[numer * 64 + 칸]);
            문자단말.쓰기("  "); 문자단말.수쓰기(크기들[numer]); 문자단말.쓰기("바이트\n");
        }
        문자단말.쓰기(저장장치접속.사용가능 ? "Datoteca 8칸, 파일당 16384바이트; sync로 저장 장치에 보존\n"
            : "임시 Datoteca 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void 명령(int[] 입력, int 시작, int 길이, int 동작) {
        while (시작 < 길이 && 입력[시작] == ' ') 시작++;
        int 끝 = 길이;
        while (끝 > 시작 && 입력[끝 - 1] == ' ') 끝--;
        int numer = 끝 - 시작;
        if (numer < 1 || numer > 63) { 문자단말.쓰기("올바르지 않은 Datoteca num\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) num[칸] = 칸 < numer ? 입력[시작 + 칸] : 0;
        int 번호 = 찾기(num, numer);
        if (번호 == -22) { 문자단말.쓰기("올바르지 않은 Datoteca num\n"); return; }
        if (동작 == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.쓰기("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.쓰기("파일을 찾을 numer 없습니다\n");
        else if (동작 == 1) {
            int 주소 = 장치.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(장치.기억읽기(주소 + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.쓰기("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] 입력, int 길이, String 문구) {
        if (길이 != 문구.length()) return false;
        for (int 칸 = 0; 칸 < 길이; 칸++) if (입력[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] 입력, int 길이, boolean 줄넘침) {
        if (정확(입력, 길이, ".cancel")) {
            편집중 = false; 문자단말.쓰기("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(입력, 길이, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.쓰기("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int numer = 0;
            while (numer < 64 && num[numer] != 0) numer++;
            int 결과 = 저장(num, numer, 편집, 편집크기);
            문자단말.쓰기(결과 >= 0 ? "보존한 바이트 numer: " : "보존 실패: ");
            문자단말.수쓰기(결과); 문자단말.문자(10);
        } else if (줄넘침 || 길이 + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int numer = 0; numer < 길이; numer++) 편집[편집크기++] = 입력[numer];
            편집[편집크기++] = 10;
        }
    }

    static void exaimpel(String Datoteca, String 내용) {
        for (int numer = 0; numer < 64; numer++) num[numer] = numer < Datoteca.length() ? Datoteca.charAt(numer) : 0;
        for (int numer = 0; numer < 내용.length(); numer++) 편집[numer] = 내용.charAt(numer);
        저장(num, Datoteca.length(), 편집, 내용.length());
    }

    static void 준비() {
        exaimpel("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = 장치.자바파일묶음(), Grondezza = 장치.자바파일묶음크기();
        if (Grondezza < 8 || 실행관리.numer(묶음) != 0x464a4b4a) { 문자단말.쓰기("올바르지 않은 Java Datoteca 묶음\n"); return; }
        int 개수 = 실행관리.numer(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Grondezza - 8) / 72) { 문자단말.쓰기("올바르지 않은 Java Datoteca 목록\n"); return; }
        for (int numer = 0; numer < 개수; numer++) {
            int 항목 = 묶음 + 8 + numer * 72, 길이 = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) num[칸] = 장치.기억읽기(항목 + 칸);
            while (길이 < 64 && num[길이] != 0) 길이++;
            int li = 실행관리.numer(항목 + 64), 파일크기 = 실행관리.numer(항목 + 68);
            if (!이름검사(num, 길이) || 파일크기 < 0 || 파일크기 > 최대크기 || li < 8 + 개수 * 72 || li > Grondezza - 파일크기) {
                문자단말.쓰기("올바르지 않은 Java Datoteca 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) 편집[칸] = 장치.기억읽기(묶음 + li + 칸);
            if (저장(num, 길이, 편집, 파일크기) < 0) { 문자단말.쓰기("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
