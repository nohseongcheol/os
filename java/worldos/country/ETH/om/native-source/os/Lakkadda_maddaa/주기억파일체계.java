// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Faayila. 원본 Gulaali/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] maqaa = new int[64];
    static int[] Gulaali = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int dheerina) {
        if (dheerina < 1 || dheerina > 63) return false;
        for (int 수 = 0; 수 < dheerina; 수++) {
            int Duudhaa = 글자[수];
            if (!(Duudhaa >= 'a' && Duudhaa <= 'z') && !(Duudhaa >= 'A' && Duudhaa <= 'Z')
                && !(Duudhaa >= '0' && Duudhaa <= '9') && Duudhaa != '_' && Duudhaa != '-' && Duudhaa != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int Barbaadi(int[] 글자, int dheerina) {
        if (!이름검사(글자, dheerina)) return -22;
        for (int 수 = 0; 수 < 8; 수++) {
            boolean 같음 = 이름들[수 * 64 + dheerina] == 0;
            for (int 칸 = 0; 칸 < dheerina; 칸++) if (이름들[수 * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return 수;
        }
        return -2;
    }

    static int Olkaa_i(int[] 글자, int dheerina, int[] 자료, int hammamaa) {
        if (!이름검사(글자, dheerina) || hammamaa < 0 || hammamaa > 자료.length) return -22;
        if (hammamaa > 최대크기) return -90;
        int 번호 = Barbaadi(글자, dheerina);
        if (번호 == -2) {
            for (int 수 = 0; 수 < 8 && 번호 < 0; 수++) if (이름들[수 * 64] == 0 && 열림수[수] == 0) 번호 = 수;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int Teessoo = 장치.파일기억() + 번호 * 최대크기;
        for (int 수 = 0; 수 < hammamaa; 수++) 장치.기억쓰기(Teessoo + 수, 자료[수]);
        for (int 수 = 0; 수 < 64; 수++) 이름들[번호 * 64 + 수] = 수 < dheerina ? 글자[수] : 0;
        크기들[번호] = hammamaa;
        return hammamaa;
    }

    static void Tarree() {
        for (int 수 = 0; 수 < 8; 수++) if (이름들[수 * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[수 * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[수 * 64 + 칸]);
            문자단말.쓰기("  "); 문자단말.수쓰기(크기들[수]); 문자단말.쓰기("바이트\n");
        }
        문자단말.쓰기(저장장치접속.사용가능 ? "Faayila 8칸, 파일당 16384바이트; sync로 Olkaa_i 장치에 보존\n"
            : "임시 Faayila 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void 명령(int[] Naqa, int 시작, int dheerina, int 동작) {
        while (시작 < dheerina && Naqa[시작] == ' ') 시작++;
        int 끝 = dheerina;
        while (끝 > 시작 && Naqa[끝 - 1] == ' ') 끝--;
        int 수 = 끝 - 시작;
        if (수 < 1 || 수 > 63) { 문자단말.쓰기("올바르지 않은 Faayila maqaa\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) maqaa[칸] = 칸 < 수 ? Naqa[시작 + 칸] : 0;
        int 번호 = Barbaadi(maqaa, 수);
        if (번호 == -22) { 문자단말.쓰기("올바르지 않은 Faayila maqaa\n"); return; }
        if (동작 == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.쓰기("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.쓰기("파일을 찾을 수 없습니다\n");
        else if (동작 == 1) {
            int Teessoo = 장치.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(장치.기억읽기(Teessoo + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.쓰기("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] Naqa, int dheerina, String 문구) {
        if (dheerina != 문구.length()) return false;
        for (int 칸 = 0; 칸 < dheerina; 칸++) if (Naqa[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] Naqa, int dheerina, boolean 줄넘침) {
        if (정확(Naqa, dheerina, ".cancel")) {
            편집중 = false; 문자단말.쓰기("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(Naqa, dheerina, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.쓰기("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int 수 = 0;
            while (수 < 64 && maqaa[수] != 0) 수++;
            int Bu_aa = Olkaa_i(maqaa, 수, Gulaali, 편집크기);
            문자단말.쓰기(Bu_aa >= 0 ? "보존한 바이트 수: " : "보존 실패: ");
            문자단말.수쓰기(Bu_aa); 문자단말.문자(10);
        } else if (줄넘침 || dheerina + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int 수 = 0; 수 < dheerina; 수++) Gulaali[편집크기++] = Naqa[수];
            Gulaali[편집크기++] = 10;
        }
    }

    static void fakkeenya(String Faayila, String Qabeentaa) {
        for (int 수 = 0; 수 < 64; 수++) maqaa[수] = 수 < Faayila.length() ? Faayila.charAt(수) : 0;
        for (int 수 = 0; 수 < Qabeentaa.length(); 수++) Gulaali[수] = Qabeentaa.charAt(수);
        Olkaa_i(maqaa, Faayila.length(), Gulaali, Qabeentaa.length());
    }

    static void 준비() {
        fakkeenya("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = 장치.자바파일묶음(), hammamaa = 장치.자바파일묶음크기();
        if (hammamaa < 8 || 실행관리.수(묶음) != 0x464a4b4a) { 문자단말.쓰기("올바르지 않은 Java Faayila 묶음\n"); return; }
        int 개수 = 실행관리.수(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (hammamaa - 8) / 72) { 문자단말.쓰기("올바르지 않은 Java Faayila Tarree\n"); return; }
        for (int 수 = 0; 수 < 개수; 수++) {
            int 항목 = 묶음 + 8 + 수 * 72, dheerina = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) maqaa[칸] = 장치.기억읽기(항목 + 칸);
            while (dheerina < 64 && maqaa[dheerina] != 0) dheerina++;
            int Qubannoo = 실행관리.수(항목 + 64), 파일크기 = 실행관리.수(항목 + 68);
            if (!이름검사(maqaa, dheerina) || 파일크기 < 0 || 파일크기 > 최대크기 || Qubannoo < 8 + 개수 * 72 || Qubannoo > hammamaa - 파일크기) {
                문자단말.쓰기("올바르지 않은 Java Faayila 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) Gulaali[칸] = 장치.기억읽기(묶음 + Qubannoo + 칸);
            if (Olkaa_i(maqaa, dheerina, Gulaali, 파일크기) < 0) { 문자단말.쓰기("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
