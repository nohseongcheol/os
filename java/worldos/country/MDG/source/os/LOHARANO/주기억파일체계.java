// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Rakitra. 원본 편집/컴파일 diso 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] Anarana = new int[64];
    static int[] 편집 = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int halavana) {
        if (halavana < 1 || halavana > 63) return false;
        for (int nomerao = 0; nomerao < halavana; nomerao++) {
            int Sanda = 글자[nomerao];
            if (!(Sanda >= 'a' && Sanda <= 'z') && !(Sanda >= 'A' && Sanda <= 'Z')
                && !(Sanda >= '0' && Sanda <= '9') && Sanda != '_' && Sanda != '-' && Sanda != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int 찾기(int[] 글자, int halavana) {
        if (!이름검사(글자, halavana)) return -22;
        for (int nomerao = 0; nomerao < 8; nomerao++) {
            boolean 같음 = 이름들[nomerao * 64 + halavana] == 0;
            for (int 칸 = 0; 칸 < halavana; 칸++) if (이름들[nomerao * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return nomerao;
        }
        return -2;
    }

    static int 저장(int[] 글자, int halavana, int[] 자료, int Habe) {
        if (!이름검사(글자, halavana) || Habe < 0 || Habe > 자료.length) return -22;
        if (Habe > 최대크기) return -90;
        int 번호 = 찾기(글자, halavana);
        if (번호 == -2) {
            for (int nomerao = 0; nomerao < 8 && 번호 < 0; nomerao++) if (이름들[nomerao * 64] == 0 && 열림수[nomerao] == 0) 번호 = nomerao;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int 주소 = 장치.파일기억() + 번호 * 최대크기;
        for (int nomerao = 0; nomerao < Habe; nomerao++) 장치.기억쓰기(주소 + nomerao, 자료[nomerao]);
        for (int nomerao = 0; nomerao < 64; nomerao++) 이름들[번호 * 64 + nomerao] = nomerao < halavana ? 글자[nomerao] : 0;
        크기들[번호] = Habe;
        return Habe;
    }

    static void 목록() {
        for (int nomerao = 0; nomerao < 8; nomerao++) if (이름들[nomerao * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[nomerao * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[nomerao * 64 + 칸]);
            문자단말.Manoratra("  "); 문자단말.수쓰기(크기들[nomerao]); 문자단말.Manoratra("바이트\n");
        }
        문자단말.Manoratra(저장장치접속.사용가능 ? "Rakitra 8칸, 파일당 16384바이트; sync로 저장 장치에 보존\n"
            : "임시 Rakitra 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void Baiko(int[] 입력, int Alefaso, int halavana, int Asa) {
        while (Alefaso < halavana && 입력[Alefaso] == ' ') Alefaso++;
        int 끝 = halavana;
        while (끝 > Alefaso && 입력[끝 - 1] == ' ') 끝--;
        int nomerao = 끝 - Alefaso;
        if (nomerao < 1 || nomerao > 63) { 문자단말.Manoratra("올바르지 않은 Rakitra Anarana\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) Anarana[칸] = 칸 < nomerao ? 입력[Alefaso + 칸] : 0;
        int 번호 = 찾기(Anarana, nomerao);
        if (번호 == -22) { 문자단말.Manoratra("올바르지 않은 Rakitra Anarana\n"); return; }
        if (Asa == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.Manoratra("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.Manoratra("파일을 찾을 nomerao 없습니다\n");
        else if (Asa == 1) {
            int 주소 = 장치.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(장치.기억읽기(주소 + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.Manoratra("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] 입력, int halavana, String 문구) {
        if (halavana != 문구.length()) return false;
        for (int 칸 = 0; 칸 < halavana; 칸++) if (입력[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] 입력, int halavana, boolean 줄넘침) {
        if (정확(입력, halavana, ".cancel")) {
            편집중 = false; 문자단말.Manoratra("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(입력, halavana, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.Manoratra("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int nomerao = 0;
            while (nomerao < 64 && Anarana[nomerao] != 0) nomerao++;
            int vokatra = 저장(Anarana, nomerao, 편집, 편집크기);
            문자단말.Manoratra(vokatra >= 0 ? "보존한 바이트 nomerao: " : "보존 diso: ");
            문자단말.수쓰기(vokatra); 문자단말.문자(10);
        } else if (줄넘침 || halavana + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int nomerao = 0; nomerao < halavana; nomerao++) 편집[편집크기++] = 입력[nomerao];
            편집[편집크기++] = 10;
        }
    }

    static void lamy(String Rakitra, String finaritra) {
        for (int nomerao = 0; nomerao < 64; nomerao++) Anarana[nomerao] = nomerao < Rakitra.length() ? Rakitra.charAt(nomerao) : 0;
        for (int nomerao = 0; nomerao < finaritra.length(); nomerao++) 편집[nomerao] = finaritra.charAt(nomerao);
        저장(Anarana, Rakitra.length(), 편집, finaritra.length());
    }

    static void 준비() {
        lamy("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = 장치.자바파일묶음(), Habe = 장치.자바파일묶음크기();
        if (Habe < 8 || 실행관리.nomerao(묶음) != 0x464a4b4a) { 문자단말.Manoratra("올바르지 않은 Java Rakitra 묶음\n"); return; }
        int 개수 = 실행관리.nomerao(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Habe - 8) / 72) { 문자단말.Manoratra("올바르지 않은 Java Rakitra 목록\n"); return; }
        for (int nomerao = 0; nomerao < 개수; nomerao++) {
            int 항목 = 묶음 + 8 + nomerao * 72, halavana = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) Anarana[칸] = 장치.기억읽기(항목 + 칸);
            while (halavana < 64 && Anarana[halavana] != 0) halavana++;
            int petraka = 실행관리.nomerao(항목 + 64), 파일크기 = 실행관리.nomerao(항목 + 68);
            if (!이름검사(Anarana, halavana) || 파일크기 < 0 || 파일크기 > 최대크기 || petraka < 8 + 개수 * 72 || petraka > Habe - 파일크기) {
                문자단말.Manoratra("올바르지 않은 Java Rakitra 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) 편집[칸] = 장치.기억읽기(묶음 + petraka + 칸);
            if (저장(Anarana, halavana, 편집, 파일크기) < 0) { 문자단말.Manoratra("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
