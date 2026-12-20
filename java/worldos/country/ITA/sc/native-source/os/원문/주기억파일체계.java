// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 archìviu. 원본 편집/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] Nùmene = new int[64];
    static int[] 편집 = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int Longària) {
        if (Longària < 1 || Longària > 63) return false;
        for (int numeru = 0; numeru < Longària; numeru++) {
            int Valore = 글자[numeru];
            if (!(Valore >= 'a' && Valore <= 'z') && !(Valore >= 'A' && Valore <= 'Z')
                && !(Valore >= '0' && Valore <= '9') && Valore != '_' && Valore != '-' && Valore != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int 찾기(int[] 글자, int Longària) {
        if (!이름검사(글자, Longària)) return -22;
        for (int numeru = 0; numeru < 8; numeru++) {
            boolean 같음 = 이름들[numeru * 64 + Longària] == 0;
            for (int 칸 = 0; 칸 < Longària; 칸++) if (이름들[numeru * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return numeru;
        }
        return -2;
    }

    static int Sarva(int[] 글자, int Longària, int[] 자료, int Mannària) {
        if (!이름검사(글자, Longària) || Mannària < 0 || Mannària > 자료.length) return -22;
        if (Mannària > 최대크기) return -90;
        int 번호 = 찾기(글자, Longària);
        if (번호 == -2) {
            for (int numeru = 0; numeru < 8 && 번호 < 0; numeru++) if (이름들[numeru * 64] == 0 && 열림수[numeru] == 0) 번호 = numeru;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int 주소 = 장치.파일기억() + 번호 * 최대크기;
        for (int numeru = 0; numeru < Mannària; numeru++) 장치.기억쓰기(주소 + numeru, 자료[numeru]);
        for (int numeru = 0; numeru < 64; numeru++) 이름들[번호 * 64 + numeru] = numeru < Longària ? 글자[numeru] : 0;
        크기들[번호] = Mannària;
        return Mannària;
    }

    static void 목록() {
        for (int numeru = 0; numeru < 8; numeru++) if (이름들[numeru * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[numeru * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[numeru * 64 + 칸]);
            문자단말.쓰기("  "); 문자단말.수쓰기(크기들[numeru]); 문자단말.쓰기("바이트\n");
        }
        문자단말.쓰기(저장장치접속.사용가능 ? "archìviu 8칸, 파일당 16384바이트; sync로 Sarva 장치에 보존\n"
            : "임시 archìviu 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void 명령(int[] 입력, int 시작, int Longària, int 동작) {
        while (시작 < Longària && 입력[시작] == ' ') 시작++;
        int 끝 = Longària;
        while (끝 > 시작 && 입력[끝 - 1] == ' ') 끝--;
        int numeru = 끝 - 시작;
        if (numeru < 1 || numeru > 63) { 문자단말.쓰기("올바르지 않은 archìviu Nùmene\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) Nùmene[칸] = 칸 < numeru ? 입력[시작 + 칸] : 0;
        int 번호 = 찾기(Nùmene, numeru);
        if (번호 == -22) { 문자단말.쓰기("올바르지 않은 archìviu Nùmene\n"); return; }
        if (동작 == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.쓰기("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.쓰기("파일을 찾을 numeru 없습니다\n");
        else if (동작 == 1) {
            int 주소 = 장치.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(장치.기억읽기(주소 + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.쓰기("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] 입력, int Longària, String 문구) {
        if (Longària != 문구.length()) return false;
        for (int 칸 = 0; 칸 < Longària; 칸++) if (입력[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] 입력, int Longària, boolean 줄넘침) {
        if (정확(입력, Longària, ".cancel")) {
            편집중 = false; 문자단말.쓰기("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(입력, Longària, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.쓰기("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int numeru = 0;
            while (numeru < 64 && Nùmene[numeru] != 0) numeru++;
            int efetu = Sarva(Nùmene, numeru, 편집, 편집크기);
            문자단말.쓰기(efetu >= 0 ? "보존한 바이트 numeru: " : "보존 실패: ");
            문자단말.수쓰기(efetu); 문자단말.문자(10);
        } else if (줄넘침 || Longària + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int numeru = 0; numeru < Longària; numeru++) 편집[편집크기++] = 입력[numeru];
            편집[편집크기++] = 10;
        }
    }

    static void 예제(String archìviu, String 내용) {
        for (int numeru = 0; numeru < 64; numeru++) Nùmene[numeru] = numeru < archìviu.length() ? archìviu.charAt(numeru) : 0;
        for (int numeru = 0; numeru < 내용.length(); numeru++) 편집[numeru] = 내용.charAt(numeru);
        Sarva(Nùmene, archìviu.length(), 편집, 내용.length());
    }

    static void 준비() {
        예제("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = 장치.자바파일묶음(), Mannària = 장치.자바파일묶음크기();
        if (Mannària < 8 || 실행관리.numeru(묶음) != 0x464a4b4a) { 문자단말.쓰기("올바르지 않은 Java archìviu 묶음\n"); return; }
        int 개수 = 실행관리.numeru(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Mannària - 8) / 72) { 문자단말.쓰기("올바르지 않은 Java archìviu 목록\n"); return; }
        for (int numeru = 0; numeru < 개수; numeru++) {
            int 항목 = 묶음 + 8 + numeru * 72, Longària = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) Nùmene[칸] = 장치.기억읽기(항목 + 칸);
            while (Longària < 64 && Nùmene[Longària] != 0) Longària++;
            int logu = 실행관리.numeru(항목 + 64), 파일크기 = 실행관리.numeru(항목 + 68);
            if (!이름검사(Nùmene, Longària) || 파일크기 < 0 || 파일크기 > 최대크기 || logu < 8 + 개수 * 72 || logu > Mannària - 파일크기) {
                문자단말.쓰기("올바르지 않은 Java archìviu 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) 편집[칸] = 장치.기억읽기(묶음 + logu + 칸);
            if (Sarva(Nùmene, Longària, 편집, 파일크기) < 0) { 문자단말.쓰기("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
