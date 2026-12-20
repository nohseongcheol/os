// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 antañiqiq_khipu. 원본 편집/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] Suti = new int[64];
    static int[] 편집 = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int karu_kay) {
        if (karu_kay < 1 || karu_kay > 63) return false;
        for (int yupana = 0; yupana < karu_kay; yupana++) {
            int Chani = 글자[yupana];
            if (!(Chani >= 'a' && Chani <= 'z') && !(Chani >= 'A' && Chani <= 'Z')
                && !(Chani >= '0' && Chani <= '9') && Chani != '_' && Chani != '-' && Chani != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int 찾기(int[] 글자, int karu_kay) {
        if (!이름검사(글자, karu_kay)) return -22;
        for (int yupana = 0; yupana < 8; yupana++) {
            boolean 같음 = 이름들[yupana * 64 + karu_kay] == 0;
            for (int 칸 = 0; 칸 < karu_kay; 칸++) if (이름들[yupana * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return yupana;
        }
        return -2;
    }

    static int 저장(int[] 글자, int karu_kay, int[] 자료, int Hatun_kay) {
        if (!이름검사(글자, karu_kay) || Hatun_kay < 0 || Hatun_kay > 자료.length) return -22;
        if (Hatun_kay > 최대크기) return -90;
        int 번호 = 찾기(글자, karu_kay);
        if (번호 == -2) {
            for (int yupana = 0; yupana < 8 && 번호 < 0; yupana++) if (이름들[yupana * 64] == 0 && 열림수[yupana] == 0) 번호 = yupana;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int 주소 = 장치.파일기억() + 번호 * 최대크기;
        for (int yupana = 0; yupana < Hatun_kay; yupana++) 장치.기억쓰기(주소 + yupana, 자료[yupana]);
        for (int yupana = 0; yupana < 64; yupana++) 이름들[번호 * 64 + yupana] = yupana < karu_kay ? 글자[yupana] : 0;
        크기들[번호] = Hatun_kay;
        return Hatun_kay;
    }

    static void 목록() {
        for (int yupana = 0; yupana < 8; yupana++) if (이름들[yupana * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[yupana * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[yupana * 64 + 칸]);
            문자단말.쓰기("  "); 문자단말.수쓰기(크기들[yupana]); 문자단말.쓰기("바이트\n");
        }
        문자단말.쓰기(저장장치접속.사용가능 ? "antañiqiq_khipu 8칸, 파일당 16384바이트; sync로 저장 장치에 보존\n"
            : "임시 antañiqiq_khipu 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void 명령(int[] 입력, int 시작, int karu_kay, int 동작) {
        while (시작 < karu_kay && 입력[시작] == ' ') 시작++;
        int 끝 = karu_kay;
        while (끝 > 시작 && 입력[끝 - 1] == ' ') 끝--;
        int yupana = 끝 - 시작;
        if (yupana < 1 || yupana > 63) { 문자단말.쓰기("올바르지 않은 antañiqiq_khipu Suti\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) Suti[칸] = 칸 < yupana ? 입력[시작 + 칸] : 0;
        int 번호 = 찾기(Suti, yupana);
        if (번호 == -22) { 문자단말.쓰기("올바르지 않은 antañiqiq_khipu Suti\n"); return; }
        if (동작 == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.쓰기("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.쓰기("파일을 찾을 yupana 없습니다\n");
        else if (동작 == 1) {
            int 주소 = 장치.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(장치.기억읽기(주소 + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.쓰기("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] 입력, int karu_kay, String 문구) {
        if (karu_kay != 문구.length()) return false;
        for (int 칸 = 0; 칸 < karu_kay; 칸++) if (입력[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] 입력, int karu_kay, boolean 줄넘침) {
        if (정확(입력, karu_kay, ".cancel")) {
            편집중 = false; 문자단말.쓰기("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(입력, karu_kay, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.쓰기("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int yupana = 0;
            while (yupana < 64 && Suti[yupana] != 0) yupana++;
            int 결과 = 저장(Suti, yupana, 편집, 편집크기);
            문자단말.쓰기(결과 >= 0 ? "보존한 바이트 yupana: " : "보존 실패: ");
            문자단말.수쓰기(결과); 문자단말.문자(10);
        } else if (줄넘침 || karu_kay + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int yupana = 0; yupana < karu_kay; yupana++) 편집[편집크기++] = 입력[yupana];
            편집[편집크기++] = 10;
        }
    }

    static void hina(String antañiqiq_khipu, String 내용) {
        for (int yupana = 0; yupana < 64; yupana++) Suti[yupana] = yupana < antañiqiq_khipu.length() ? antañiqiq_khipu.charAt(yupana) : 0;
        for (int yupana = 0; yupana < 내용.length(); yupana++) 편집[yupana] = 내용.charAt(yupana);
        저장(Suti, antañiqiq_khipu.length(), 편집, 내용.length());
    }

    static void 준비() {
        hina("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = 장치.자바파일묶음(), Hatun_kay = 장치.자바파일묶음크기();
        if (Hatun_kay < 8 || 실행관리.yupana(묶음) != 0x464a4b4a) { 문자단말.쓰기("올바르지 않은 Java antañiqiq_khipu 묶음\n"); return; }
        int 개수 = 실행관리.yupana(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Hatun_kay - 8) / 72) { 문자단말.쓰기("올바르지 않은 Java antañiqiq_khipu 목록\n"); return; }
        for (int yupana = 0; yupana < 개수; yupana++) {
            int 항목 = 묶음 + 8 + yupana * 72, karu_kay = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) Suti[칸] = 장치.기억읽기(항목 + 칸);
            while (karu_kay < 64 && Suti[karu_kay] != 0) karu_kay++;
            int 위치 = 실행관리.yupana(항목 + 64), 파일크기 = 실행관리.yupana(항목 + 68);
            if (!이름검사(Suti, karu_kay) || 파일크기 < 0 || 파일크기 > 최대크기 || 위치 < 8 + 개수 * 72 || 위치 > Hatun_kay - 파일크기) {
                문자단말.쓰기("올바르지 않은 Java antañiqiq_khipu 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) 편집[칸] = 장치.기억읽기(묶음 + 위치 + 칸);
            if (저장(Suti, karu_kay, 편집, 파일크기) < 0) { 문자단말.쓰기("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
