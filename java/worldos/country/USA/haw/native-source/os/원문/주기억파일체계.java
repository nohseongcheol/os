// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Waihona. 원본 편집/컴파일 hāʻule 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] inoa = new int[64];
    static int[] 편집 = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int lōʻihi) {
        if (lōʻihi < 1 || lōʻihi > 63) return false;
        for (int helu = 0; helu < lōʻihi; helu++) {
            int Helu = 글자[helu];
            if (!(Helu >= 'a' && Helu <= 'z') && !(Helu >= 'A' && Helu <= 'Z')
                && !(Helu >= '0' && Helu <= '9') && Helu != '_' && Helu != '-' && Helu != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int 찾기(int[] 글자, int lōʻihi) {
        if (!이름검사(글자, lōʻihi)) return -22;
        for (int helu = 0; helu < 8; helu++) {
            boolean 같음 = 이름들[helu * 64 + lōʻihi] == 0;
            for (int 칸 = 0; 칸 < lōʻihi; 칸++) if (이름들[helu * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return helu;
        }
        return -2;
    }

    static int 저장(int[] 글자, int lōʻihi, int[] 자료, int Nui) {
        if (!이름검사(글자, lōʻihi) || Nui < 0 || Nui > 자료.length) return -22;
        if (Nui > 최대크기) return -90;
        int 번호 = 찾기(글자, lōʻihi);
        if (번호 == -2) {
            for (int helu = 0; helu < 8 && 번호 < 0; helu++) if (이름들[helu * 64] == 0 && 열림수[helu] == 0) 번호 = helu;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int 주소 = 장치.파일기억() + 번호 * 최대크기;
        for (int helu = 0; helu < Nui; helu++) 장치.기억쓰기(주소 + helu, 자료[helu]);
        for (int helu = 0; helu < 64; helu++) 이름들[번호 * 64 + helu] = helu < lōʻihi ? 글자[helu] : 0;
        크기들[번호] = Nui;
        return Nui;
    }

    static void 목록() {
        for (int helu = 0; helu < 8; helu++) if (이름들[helu * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[helu * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[helu * 64 + 칸]);
            문자단말.쓰기("  "); 문자단말.수쓰기(크기들[helu]); 문자단말.쓰기("바이트\n");
        }
        문자단말.쓰기(저장장치접속.사용가능 ? "Waihona 8칸, 파일당 16384바이트; sync로 저장 장치에 보존\n"
            : "임시 Waihona 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void 명령(int[] 입력, int 시작, int lōʻihi, int 동작) {
        while (시작 < lōʻihi && 입력[시작] == ' ') 시작++;
        int 끝 = lōʻihi;
        while (끝 > 시작 && 입력[끝 - 1] == ' ') 끝--;
        int helu = 끝 - 시작;
        if (helu < 1 || helu > 63) { 문자단말.쓰기("올바르지 않은 Waihona inoa\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) inoa[칸] = 칸 < helu ? 입력[시작 + 칸] : 0;
        int 번호 = 찾기(inoa, helu);
        if (번호 == -22) { 문자단말.쓰기("올바르지 않은 Waihona inoa\n"); return; }
        if (동작 == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.쓰기("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.쓰기("파일을 찾을 helu 없습니다\n");
        else if (동작 == 1) {
            int 주소 = 장치.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(장치.기억읽기(주소 + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.쓰기("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] 입력, int lōʻihi, String 문구) {
        if (lōʻihi != 문구.length()) return false;
        for (int 칸 = 0; 칸 < lōʻihi; 칸++) if (입력[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] 입력, int lōʻihi, boolean 줄넘침) {
        if (정확(입력, lōʻihi, ".cancel")) {
            편집중 = false; 문자단말.쓰기("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(입력, lōʻihi, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.쓰기("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int helu = 0;
            while (helu < 64 && inoa[helu] != 0) helu++;
            int 결과 = 저장(inoa, helu, 편집, 편집크기);
            문자단말.쓰기(결과 >= 0 ? "보존한 바이트 helu: " : "보존 hāʻule: ");
            문자단말.수쓰기(결과); 문자단말.문자(10);
        } else if (줄넘침 || lōʻihi + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int helu = 0; helu < lōʻihi; helu++) 편집[편집크기++] = 입력[helu];
            편집[편집크기++] = 10;
        }
    }

    static void 예제(String Waihona, String 내용) {
        for (int helu = 0; helu < 64; helu++) inoa[helu] = helu < Waihona.length() ? Waihona.charAt(helu) : 0;
        for (int helu = 0; helu < 내용.length(); helu++) 편집[helu] = 내용.charAt(helu);
        저장(inoa, Waihona.length(), 편집, 내용.length());
    }

    static void 준비() {
        예제("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = 장치.자바파일묶음(), Nui = 장치.자바파일묶음크기();
        if (Nui < 8 || 실행관리.helu(묶음) != 0x464a4b4a) { 문자단말.쓰기("올바르지 않은 Java Waihona 묶음\n"); return; }
        int 개수 = 실행관리.helu(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Nui - 8) / 72) { 문자단말.쓰기("올바르지 않은 Java Waihona 목록\n"); return; }
        for (int helu = 0; helu < 개수; helu++) {
            int 항목 = 묶음 + 8 + helu * 72, lōʻihi = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) inoa[칸] = 장치.기억읽기(항목 + 칸);
            while (lōʻihi < 64 && inoa[lōʻihi] != 0) lōʻihi++;
            int 위치 = 실행관리.helu(항목 + 64), 파일크기 = 실행관리.helu(항목 + 68);
            if (!이름검사(inoa, lōʻihi) || 파일크기 < 0 || 파일크기 > 최대크기 || 위치 < 8 + 개수 * 72 || 위치 > Nui - 파일크기) {
                문자단말.쓰기("올바르지 않은 Java Waihona 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) 편집[칸] = 장치.기억읽기(묶음 + 위치 + 칸);
            if (저장(inoa, lōʻihi, 편집, 파일크기) < 0) { 문자단말.쓰기("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
