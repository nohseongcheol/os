// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Schedariu. 원본 편집/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] nomu = new int[64];
    static int[] 편집 = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int 길이) {
        if (길이 < 1 || 길이 > 63) return false;
        for (int numeru = 0; numeru < 길이; numeru++) {
            int Valore = 글자[numeru];
            if (!(Valore >= 'a' && Valore <= 'z') && !(Valore >= 'A' && Valore <= 'Z')
                && !(Valore >= '0' && Valore <= '9') && Valore != '_' && Valore != '-' && Valore != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int 찾기(int[] 글자, int 길이) {
        if (!이름검사(글자, 길이)) return -22;
        for (int numeru = 0; numeru < 8; numeru++) {
            boolean 같음 = 이름들[numeru * 64 + 길이] == 0;
            for (int 칸 = 0; 칸 < 길이; 칸++) if (이름들[numeru * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return numeru;
        }
        return -2;
    }

    static int Arrighjistrà(int[] 글자, int 길이, int[] 자료, int grussezza) {
        if (!이름검사(글자, 길이) || grussezza < 0 || grussezza > 자료.length) return -22;
        if (grussezza > 최대크기) return -90;
        int 번호 = 찾기(글자, 길이);
        if (번호 == -2) {
            for (int numeru = 0; numeru < 8 && 번호 < 0; numeru++) if (이름들[numeru * 64] == 0 && 열림수[numeru] == 0) 번호 = numeru;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int 주소 = 장치.파일기억() + 번호 * 최대크기;
        for (int numeru = 0; numeru < grussezza; numeru++) 장치.기억쓰기(주소 + numeru, 자료[numeru]);
        for (int numeru = 0; numeru < 64; numeru++) 이름들[번호 * 64 + numeru] = numeru < 길이 ? 글자[numeru] : 0;
        크기들[번호] = grussezza;
        return grussezza;
    }

    static void 목록() {
        for (int numeru = 0; numeru < 8; numeru++) if (이름들[numeru * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[numeru * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[numeru * 64 + 칸]);
            문자단말.쓰기("  "); 문자단말.수쓰기(크기들[numeru]); 문자단말.쓰기("바이트\n");
        }
        문자단말.쓰기(저장장치접속.사용가능 ? "Schedariu 8칸, 파일당 16384바이트; sync로 Arrighjistrà 장치에 보존\n"
            : "임시 Schedariu 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void 명령(int[] 입력, int 시작, int 길이, int azzione) {
        while (시작 < 길이 && 입력[시작] == ' ') 시작++;
        int 끝 = 길이;
        while (끝 > 시작 && 입력[끝 - 1] == ' ') 끝--;
        int numeru = 끝 - 시작;
        if (numeru < 1 || numeru > 63) { 문자단말.쓰기("올바르지 않은 Schedariu nomu\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) nomu[칸] = 칸 < numeru ? 입력[시작 + 칸] : 0;
        int 번호 = 찾기(nomu, numeru);
        if (번호 == -22) { 문자단말.쓰기("올바르지 않은 Schedariu nomu\n"); return; }
        if (azzione == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.쓰기("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.쓰기("파일을 찾을 numeru 없습니다\n");
        else if (azzione == 1) {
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
            int numeru = 0;
            while (numeru < 64 && nomu[numeru] != 0) numeru++;
            int risultatu = Arrighjistrà(nomu, numeru, 편집, 편집크기);
            문자단말.쓰기(risultatu >= 0 ? "보존한 바이트 numeru: " : "보존 실패: ");
            문자단말.수쓰기(risultatu); 문자단말.문자(10);
        } else if (줄넘침 || 길이 + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int numeru = 0; numeru < 길이; numeru++) 편집[편집크기++] = 입력[numeru];
            편집[편집크기++] = 10;
        }
    }

    static void 예제(String Schedariu, String 내용) {
        for (int numeru = 0; numeru < 64; numeru++) nomu[numeru] = numeru < Schedariu.length() ? Schedariu.charAt(numeru) : 0;
        for (int numeru = 0; numeru < 내용.length(); numeru++) 편집[numeru] = 내용.charAt(numeru);
        Arrighjistrà(nomu, Schedariu.length(), 편집, 내용.length());
    }

    static void 준비() {
        예제("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = 장치.자바파일묶음(), grussezza = 장치.자바파일묶음크기();
        if (grussezza < 8 || 실행관리.numeru(묶음) != 0x464a4b4a) { 문자단말.쓰기("올바르지 않은 Java Schedariu 묶음\n"); return; }
        int 개수 = 실행관리.numeru(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (grussezza - 8) / 72) { 문자단말.쓰기("올바르지 않은 Java Schedariu 목록\n"); return; }
        for (int numeru = 0; numeru < 개수; numeru++) {
            int 항목 = 묶음 + 8 + numeru * 72, 길이 = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) nomu[칸] = 장치.기억읽기(항목 + 칸);
            while (길이 < 64 && nomu[길이] != 0) 길이++;
            int 위치 = 실행관리.numeru(항목 + 64), 파일크기 = 실행관리.numeru(항목 + 68);
            if (!이름검사(nomu, 길이) || 파일크기 < 0 || 파일크기 > 최대크기 || 위치 < 8 + 개수 * 72 || 위치 > grussezza - 파일크기) {
                문자단말.쓰기("올바르지 않은 Java Schedariu 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) 편집[칸] = 장치.기억읽기(묶음 + 위치 + 칸);
            if (Arrighjistrà(nomu, 길이, 편집, 파일크기) < 0) { 문자단말.쓰기("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
