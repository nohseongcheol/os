// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Fayili. 원본 Hlela/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] vito = new int[64];
    static int[] Hlela = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int Ku_leha) {
        if (Ku_leha < 1 || Ku_leha > 63) return false;
        for (int 수 = 0; 수 < Ku_leha; 수++) {
            int Ntikelo = 글자[수];
            if (!(Ntikelo >= 'a' && Ntikelo <= 'z') && !(Ntikelo >= 'A' && Ntikelo <= 'Z')
                && !(Ntikelo >= '0' && Ntikelo <= '9') && Ntikelo != '_' && Ntikelo != '-' && Ntikelo != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int 찾기(int[] 글자, int Ku_leha) {
        if (!이름검사(글자, Ku_leha)) return -22;
        for (int 수 = 0; 수 < 8; 수++) {
            boolean 같음 = 이름들[수 * 64 + Ku_leha] == 0;
            for (int 칸 = 0; 칸 < Ku_leha; 칸++) if (이름들[수 * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return 수;
        }
        return -2;
    }

    static int Hlayisa(int[] 글자, int Ku_leha, int[] 자료, int Sayizi) {
        if (!이름검사(글자, Ku_leha) || Sayizi < 0 || Sayizi > 자료.length) return -22;
        if (Sayizi > 최대크기) return -90;
        int 번호 = 찾기(글자, Ku_leha);
        if (번호 == -2) {
            for (int 수 = 0; 수 < 8 && 번호 < 0; 수++) if (이름들[수 * 64] == 0 && 열림수[수] == 0) 번호 = 수;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int 주소 = 장치.파일기억() + 번호 * 최대크기;
        for (int 수 = 0; 수 < Sayizi; 수++) 장치.기억쓰기(주소 + 수, 자료[수]);
        for (int 수 = 0; 수 < 64; 수++) 이름들[번호 * 64 + 수] = 수 < Ku_leha ? 글자[수] : 0;
        크기들[번호] = Sayizi;
        return Sayizi;
    }

    static void Nongonoko() {
        for (int 수 = 0; 수 < 8; 수++) if (이름들[수 * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[수 * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[수 * 64 + 칸]);
            문자단말.쓰기("  "); 문자단말.수쓰기(크기들[수]); 문자단말.쓰기("바이트\n");
        }
        문자단말.쓰기(저장장치접속.사용가능 ? "Fayili 8칸, 파일당 16384바이트; sync로 Hlayisa 장치에 보존\n"
            : "임시 Fayili 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void 명령(int[] Xinghenisiwa, int 시작, int Ku_leha, int 동작) {
        while (시작 < Ku_leha && Xinghenisiwa[시작] == ' ') 시작++;
        int 끝 = Ku_leha;
        while (끝 > 시작 && Xinghenisiwa[끝 - 1] == ' ') 끝--;
        int 수 = 끝 - 시작;
        if (수 < 1 || 수 > 63) { 문자단말.쓰기("올바르지 않은 Fayili vito\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) vito[칸] = 칸 < 수 ? Xinghenisiwa[시작 + 칸] : 0;
        int 번호 = 찾기(vito, 수);
        if (번호 == -22) { 문자단말.쓰기("올바르지 않은 Fayili vito\n"); return; }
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

    static boolean 정확(int[] Xinghenisiwa, int Ku_leha, String 문구) {
        if (Ku_leha != 문구.length()) return false;
        for (int 칸 = 0; 칸 < Ku_leha; 칸++) if (Xinghenisiwa[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] Xinghenisiwa, int Ku_leha, boolean 줄넘침) {
        if (정확(Xinghenisiwa, Ku_leha, ".cancel")) {
            편집중 = false; 문자단말.쓰기("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(Xinghenisiwa, Ku_leha, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.쓰기("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int 수 = 0;
            while (수 < 64 && vito[수] != 0) 수++;
            int 결과 = Hlayisa(vito, 수, Hlela, 편집크기);
            문자단말.쓰기(결과 >= 0 ? "보존한 바이트 수: " : "보존 실패: ");
            문자단말.수쓰기(결과); 문자단말.문자(10);
        } else if (줄넘침 || Ku_leha + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int 수 = 0; 수 < Ku_leha; 수++) Hlela[편집크기++] = Xinghenisiwa[수];
            Hlela[편집크기++] = 10;
        }
    }

    static void Xikombiso(String Fayili, String Leswi_nga_endzeni) {
        for (int 수 = 0; 수 < 64; 수++) vito[수] = 수 < Fayili.length() ? Fayili.charAt(수) : 0;
        for (int 수 = 0; 수 < Leswi_nga_endzeni.length(); 수++) Hlela[수] = Leswi_nga_endzeni.charAt(수);
        Hlayisa(vito, Fayili.length(), Hlela, Leswi_nga_endzeni.length());
    }

    static void 준비() {
        Xikombiso("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = 장치.자바파일묶음(), Sayizi = 장치.자바파일묶음크기();
        if (Sayizi < 8 || 실행관리.수(묶음) != 0x464a4b4a) { 문자단말.쓰기("올바르지 않은 Java Fayili 묶음\n"); return; }
        int 개수 = 실행관리.수(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Sayizi - 8) / 72) { 문자단말.쓰기("올바르지 않은 Java Fayili Nongonoko\n"); return; }
        for (int 수 = 0; 수 < 개수; 수++) {
            int 항목 = 묶음 + 8 + 수 * 72, Ku_leha = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) vito[칸] = 장치.기억읽기(항목 + 칸);
            while (Ku_leha < 64 && vito[Ku_leha] != 0) Ku_leha++;
            int Xiyimo = 실행관리.수(항목 + 64), 파일크기 = 실행관리.수(항목 + 68);
            if (!이름검사(vito, Ku_leha) || 파일크기 < 0 || 파일크기 > 최대크기 || Xiyimo < 8 + 개수 * 72 || Xiyimo > Sayizi - 파일크기) {
                문자단말.쓰기("올바르지 않은 Java Fayili 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) Hlela[칸] = 장치.기억읽기(묶음 + Xiyimo + 칸);
            if (Hlayisa(vito, Ku_leha, Hlela, 파일크기) < 0) { 문자단말.쓰기("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
