// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Fail. 원본 편집/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] Nimi = new int[64];
    static int[] 편집 = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int piduzʹ) {
        if (piduzʹ < 1 || piduzʹ > 63) return false;
        for (int nomer = 0; nomer < piduzʹ; nomer++) {
            int Znamoičend = 글자[nomer];
            if (!(Znamoičend >= 'a' && Znamoičend <= 'z') && !(Znamoičend >= 'A' && Znamoičend <= 'Z')
                && !(Znamoičend >= '0' && Znamoičend <= '9') && Znamoičend != '_' && Znamoičend != '-' && Znamoičend != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int 찾기(int[] 글자, int piduzʹ) {
        if (!이름검사(글자, piduzʹ)) return -22;
        for (int nomer = 0; nomer < 8; nomer++) {
            boolean 같음 = 이름들[nomer * 64 + piduzʹ] == 0;
            for (int 칸 = 0; 칸 < piduzʹ; 칸++) if (이름들[nomer * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return nomer;
        }
        return -2;
    }

    static int 저장(int[] 글자, int piduzʹ, int[] 자료, int Suruz) {
        if (!이름검사(글자, piduzʹ) || Suruz < 0 || Suruz > 자료.length) return -22;
        if (Suruz > 최대크기) return -90;
        int 번호 = 찾기(글자, piduzʹ);
        if (번호 == -2) {
            for (int nomer = 0; nomer < 8 && 번호 < 0; nomer++) if (이름들[nomer * 64] == 0 && 열림수[nomer] == 0) 번호 = nomer;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int 주소 = 장치.파일기억() + 번호 * 최대크기;
        for (int nomer = 0; nomer < Suruz; nomer++) 장치.기억쓰기(주소 + nomer, 자료[nomer]);
        for (int nomer = 0; nomer < 64; nomer++) 이름들[번호 * 64 + nomer] = nomer < piduzʹ ? 글자[nomer] : 0;
        크기들[번호] = Suruz;
        return Suruz;
    }

    static void 목록() {
        for (int nomer = 0; nomer < 8; nomer++) if (이름들[nomer * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[nomer * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[nomer * 64 + 칸]);
            문자단말.쓰기("  "); 문자단말.수쓰기(크기들[nomer]); 문자단말.쓰기("바이트\n");
        }
        문자단말.쓰기(저장장치접속.사용가능 ? "Fail 8칸, 파일당 16384바이트; sync로 저장 장치에 보존\n"
            : "임시 Fail 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void 명령(int[] 입력, int 시작, int piduzʹ, int tego) {
        while (시작 < piduzʹ && 입력[시작] == ' ') 시작++;
        int 끝 = piduzʹ;
        while (끝 > 시작 && 입력[끝 - 1] == ' ') 끝--;
        int nomer = 끝 - 시작;
        if (nomer < 1 || nomer > 63) { 문자단말.쓰기("올바르지 않은 Fail Nimi\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) Nimi[칸] = 칸 < nomer ? 입력[시작 + 칸] : 0;
        int 번호 = 찾기(Nimi, nomer);
        if (번호 == -22) { 문자단말.쓰기("올바르지 않은 Fail Nimi\n"); return; }
        if (tego == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.쓰기("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.쓰기("파일을 찾을 nomer 없습니다\n");
        else if (tego == 1) {
            int 주소 = 장치.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(장치.기억읽기(주소 + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.쓰기("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] 입력, int piduzʹ, String 문구) {
        if (piduzʹ != 문구.length()) return false;
        for (int 칸 = 0; 칸 < piduzʹ; 칸++) if (입력[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] 입력, int piduzʹ, boolean 줄넘침) {
        if (정확(입력, piduzʹ, ".cancel")) {
            편집중 = false; 문자단말.쓰기("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(입력, piduzʹ, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.쓰기("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int nomer = 0;
            while (nomer < 64 && Nimi[nomer] != 0) nomer++;
            int 결과 = 저장(Nimi, nomer, 편집, 편집크기);
            문자단말.쓰기(결과 >= 0 ? "보존한 바이트 nomer: " : "보존 실패: ");
            문자단말.수쓰기(결과); 문자단말.문자(10);
        } else if (줄넘침 || piduzʹ + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int nomer = 0; nomer < piduzʹ; nomer++) 편집[편집크기++] = 입력[nomer];
            편집[편집크기++] = 10;
        }
    }

    static void 예제(String Fail, String 내용) {
        for (int nomer = 0; nomer < 64; nomer++) Nimi[nomer] = nomer < Fail.length() ? Fail.charAt(nomer) : 0;
        for (int nomer = 0; nomer < 내용.length(); nomer++) 편집[nomer] = 내용.charAt(nomer);
        저장(Nimi, Fail.length(), 편집, 내용.length());
    }

    static void 준비() {
        예제("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = 장치.자바파일묶음(), Suruz = 장치.자바파일묶음크기();
        if (Suruz < 8 || 실행관리.nomer(묶음) != 0x464a4b4a) { 문자단말.쓰기("올바르지 않은 Java Fail 묶음\n"); return; }
        int 개수 = 실행관리.nomer(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Suruz - 8) / 72) { 문자단말.쓰기("올바르지 않은 Java Fail 목록\n"); return; }
        for (int nomer = 0; nomer < 개수; nomer++) {
            int 항목 = 묶음 + 8 + nomer * 72, piduzʹ = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) Nimi[칸] = 장치.기억읽기(항목 + 칸);
            while (piduzʹ < 64 && Nimi[piduzʹ] != 0) piduzʹ++;
            int 위치 = 실행관리.nomer(항목 + 64), 파일크기 = 실행관리.nomer(항목 + 68);
            if (!이름검사(Nimi, piduzʹ) || 파일크기 < 0 || 파일크기 > 최대크기 || 위치 < 8 + 개수 * 72 || 위치 > Suruz - 파일크기) {
                문자단말.쓰기("올바르지 않은 Java Fail 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) 편집[칸] = 장치.기억읽기(묶음 + 위치 + 칸);
            if (저장(Nimi, piduzʹ, 편집, 파일크기) < 0) { 문자단말.쓰기("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
