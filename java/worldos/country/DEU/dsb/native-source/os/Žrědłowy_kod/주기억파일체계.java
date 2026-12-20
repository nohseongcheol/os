// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Dataja. 원본 Wobbźěłaś/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] mě = new int[64];
    static int[] Wobbźěłaś = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] Znamuško, int dłujkosć) {
        if (dłujkosć < 1 || dłujkosć > 63) return false;
        for (int numer = 0; numer < dłujkosć; numer++) {
            int Gódnota = Znamuško[numer];
            if (!(Gódnota >= 'a' && Gódnota <= 'z') && !(Gódnota >= 'A' && Gódnota <= 'Z')
                && !(Gódnota >= '0' && Gódnota <= '9') && Gódnota != '_' && Gódnota != '-' && Gódnota != '.') return false;
        }
        return Znamuško[0] != '.';
    }

    static int Pytaś(int[] Znamuško, int dłujkosć) {
        if (!이름검사(Znamuško, dłujkosć)) return -22;
        for (int numer = 0; numer < 8; numer++) {
            boolean 같음 = 이름들[numer * 64 + dłujkosć] == 0;
            for (int 칸 = 0; 칸 < dłujkosć; 칸++) if (이름들[numer * 64 + 칸] != Znamuško[칸]) 같음 = false;
            if (같음) return numer;
        }
        return -2;
    }

    static int Składowaś(int[] Znamuško, int dłujkosć, int[] 자료, int Wjelikosć_byte) {
        if (!이름검사(Znamuško, dłujkosć) || Wjelikosć_byte < 0 || Wjelikosć_byte > 자료.length) return -22;
        if (Wjelikosć_byte > 최대크기) return -90;
        int 번호 = Pytaś(Znamuško, dłujkosć);
        if (번호 == -2) {
            for (int numer = 0; numer < 8 && 번호 < 0; numer++) if (이름들[numer * 64] == 0 && 열림수[numer] == 0) 번호 = numer;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int Adresa = rěd.파일기억() + 번호 * 최대크기;
        for (int numer = 0; numer < Wjelikosć_byte; numer++) rěd.기억쓰기(Adresa + numer, 자료[numer]);
        for (int numer = 0; numer < 64; numer++) 이름들[번호 * 64 + numer] = numer < dłujkosć ? Znamuško[numer] : 0;
        크기들[번호] = Wjelikosć_byte;
        return Wjelikosć_byte;
    }

    static void Lisćina() {
        for (int numer = 0; numer < 8; numer++) if (이름들[numer * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[numer * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[numer * 64 + 칸]);
            문자단말.쓰기("  "); 문자단말.수쓰기(크기들[numer]); 문자단말.쓰기("byteow\n");
        }
        문자단말.쓰기(저장장치접속.사용가능 ? "Dataja 8칸, 파일당 16384바이트; sync로 Składowaś 장치에 보존\n"
            : "임시 Dataja 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void 명령(int[] Zapódaśe, int 시작, int dłujkosć, int Akcija) {
        while (시작 < dłujkosć && Zapódaśe[시작] == ' ') 시작++;
        int 끝 = dłujkosć;
        while (끝 > 시작 && Zapódaśe[끝 - 1] == ' ') 끝--;
        int numer = 끝 - 시작;
        if (numer < 1 || numer > 63) { 문자단말.쓰기("올바르지 않은 Dataja mě\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) mě[칸] = 칸 < numer ? Zapódaśe[시작 + 칸] : 0;
        int 번호 = Pytaś(mě, numer);
        if (번호 == -22) { 문자단말.쓰기("올바르지 않은 Dataja mě\n"); return; }
        if (Akcija == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.쓰기("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.쓰기("파일을 찾을 numer 없습니다\n");
        else if (Akcija == 1) {
            int Adresa = rěd.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(rěd.기억읽기(Adresa + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.쓰기("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] Zapódaśe, int dłujkosć, String 문구) {
        if (dłujkosć != 문구.length()) return false;
        for (int 칸 = 0; 칸 < dłujkosć; 칸++) if (Zapódaśe[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] Zapódaśe, int dłujkosć, boolean 줄넘침) {
        if (정확(Zapódaśe, dłujkosć, ".cancel")) {
            편집중 = false; 문자단말.쓰기("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(Zapódaśe, dłujkosć, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.쓰기("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int numer = 0;
            while (numer < 64 && mě[numer] != 0) numer++;
            int wuslědk = Składowaś(mě, numer, Wobbźěłaś, 편집크기);
            문자단말.쓰기(wuslědk >= 0 ? "보존한 byteow numer: " : "보존 실패: ");
            문자단말.수쓰기(wuslědk); 문자단말.문자(10);
        } else if (줄넘침 || dłujkosć + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int numer = 0; numer < dłujkosć; numer++) Wobbźěłaś[편집크기++] = Zapódaśe[numer];
            Wobbźěłaś[편집크기++] = 10;
        }
    }

    static void pśikład(String Dataja, String Wopśimjeśe) {
        for (int numer = 0; numer < 64; numer++) mě[numer] = numer < Dataja.length() ? Dataja.charAt(numer) : 0;
        for (int numer = 0; numer < Wopśimjeśe.length(); numer++) Wobbźěłaś[numer] = Wopśimjeśe.charAt(numer);
        Składowaś(mě, Dataja.length(), Wobbźěłaś, Wopśimjeśe.length());
    }

    static void 준비() {
        pśikład("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = rěd.자바파일묶음(), Wjelikosć_byte = rěd.자바파일묶음크기();
        if (Wjelikosć_byte < 8 || 실행관리.numer(묶음) != 0x464a4b4a) { 문자단말.쓰기("올바르지 않은 Java Dataja 묶음\n"); return; }
        int 개수 = 실행관리.numer(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Wjelikosć_byte - 8) / 72) { 문자단말.쓰기("올바르지 않은 Java Dataja Lisćina\n"); return; }
        for (int numer = 0; numer < 개수; numer++) {
            int 항목 = 묶음 + 8 + numer * 72, dłujkosć = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) mě[칸] = rěd.기억읽기(항목 + 칸);
            while (dłujkosć < 64 && mě[dłujkosć] != 0) dłujkosć++;
            int Pozicija = 실행관리.numer(항목 + 64), 파일크기 = 실행관리.numer(항목 + 68);
            if (!이름검사(mě, dłujkosć) || 파일크기 < 0 || 파일크기 > 최대크기 || Pozicija < 8 + 개수 * 72 || Pozicija > Wjelikosć_byte - 파일크기) {
                문자단말.쓰기("올바르지 않은 Java Dataja 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) Wobbźěłaś[칸] = rěd.기억읽기(묶음 + Pozicija + 칸);
            if (Składowaś(mě, dłujkosć, Wobbźěłaś, 파일크기) < 0) { 문자단말.쓰기("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
