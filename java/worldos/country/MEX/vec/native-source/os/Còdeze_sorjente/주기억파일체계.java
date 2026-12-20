// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 File. 원본 Muda/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] nome = new int[64];
    static int[] Muda = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int longhesa) {
        if (longhesa < 1 || longhesa > 63) return false;
        for (int nùmaro = 0; nùmaro < longhesa; nùmaro++) {
            int Vałore = 글자[nùmaro];
            if (!(Vałore >= 'a' && Vałore <= 'z') && !(Vałore >= 'A' && Vałore <= 'Z')
                && !(Vałore >= '0' && Vałore <= '9') && Vałore != '_' && Vałore != '-' && Vałore != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int 찾기(int[] 글자, int longhesa) {
        if (!이름검사(글자, longhesa)) return -22;
        for (int nùmaro = 0; nùmaro < 8; nùmaro++) {
            boolean 같음 = 이름들[nùmaro * 64 + longhesa] == 0;
            for (int 칸 = 0; 칸 < longhesa; 칸++) if (이름들[nùmaro * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return nùmaro;
        }
        return -2;
    }

    static int Salva(int[] 글자, int longhesa, int[] 자료, int Dimension_in_byte) {
        if (!이름검사(글자, longhesa) || Dimension_in_byte < 0 || Dimension_in_byte > 자료.length) return -22;
        if (Dimension_in_byte > 최대크기) return -90;
        int 번호 = 찾기(글자, longhesa);
        if (번호 == -2) {
            for (int nùmaro = 0; nùmaro < 8 && 번호 < 0; nùmaro++) if (이름들[nùmaro * 64] == 0 && 열림수[nùmaro] == 0) 번호 = nùmaro;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int Indariso = Dispozidivo.파일기억() + 번호 * 최대크기;
        for (int nùmaro = 0; nùmaro < Dimension_in_byte; nùmaro++) Dispozidivo.기억쓰기(Indariso + nùmaro, 자료[nùmaro]);
        for (int nùmaro = 0; nùmaro < 64; nùmaro++) 이름들[번호 * 64 + nùmaro] = nùmaro < longhesa ? 글자[nùmaro] : 0;
        크기들[번호] = Dimension_in_byte;
        return Dimension_in_byte;
    }

    static void Łista() {
        for (int nùmaro = 0; nùmaro < 8; nùmaro++) if (이름들[nùmaro * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[nùmaro * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[nùmaro * 64 + 칸]);
            문자단말.쓰기("  "); 문자단말.수쓰기(크기들[nùmaro]); 문자단말.쓰기("바이트\n");
        }
        문자단말.쓰기(저장장치접속.사용가능 ? "File 8칸, 파일당 16384바이트; sync로 Salva 장치에 보존\n"
            : "임시 File 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void 명령(int[] Dijitasion, int 시작, int longhesa, int Asion) {
        while (시작 < longhesa && Dijitasion[시작] == ' ') 시작++;
        int 끝 = longhesa;
        while (끝 > 시작 && Dijitasion[끝 - 1] == ' ') 끝--;
        int nùmaro = 끝 - 시작;
        if (nùmaro < 1 || nùmaro > 63) { 문자단말.쓰기("올바르지 않은 File nome\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) nome[칸] = 칸 < nùmaro ? Dijitasion[시작 + 칸] : 0;
        int 번호 = 찾기(nome, nùmaro);
        if (번호 == -22) { 문자단말.쓰기("올바르지 않은 File nome\n"); return; }
        if (Asion == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.쓰기("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.쓰기("파일을 찾을 nùmaro 없습니다\n");
        else if (Asion == 1) {
            int Indariso = Dispozidivo.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(Dispozidivo.기억읽기(Indariso + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.쓰기("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] Dijitasion, int longhesa, String 문구) {
        if (longhesa != 문구.length()) return false;
        for (int 칸 = 0; 칸 < longhesa; 칸++) if (Dijitasion[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] Dijitasion, int longhesa, boolean 줄넘침) {
        if (정확(Dijitasion, longhesa, ".cancel")) {
            편집중 = false; 문자단말.쓰기("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(Dijitasion, longhesa, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.쓰기("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int nùmaro = 0;
            while (nùmaro < 64 && nome[nùmaro] != 0) nùmaro++;
            int rexultà = Salva(nome, nùmaro, Muda, 편집크기);
            문자단말.쓰기(rexultà >= 0 ? "보존한 바이트 nùmaro: " : "보존 실패: ");
            문자단말.수쓰기(rexultà); 문자단말.문자(10);
        } else if (줄넘침 || longhesa + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int nùmaro = 0; nùmaro < longhesa; nùmaro++) Muda[편집크기++] = Dijitasion[nùmaro];
            Muda[편집크기++] = 10;
        }
    }

    static void exenpio(String File, String Contenjùo) {
        for (int nùmaro = 0; nùmaro < 64; nùmaro++) nome[nùmaro] = nùmaro < File.length() ? File.charAt(nùmaro) : 0;
        for (int nùmaro = 0; nùmaro < Contenjùo.length(); nùmaro++) Muda[nùmaro] = Contenjùo.charAt(nùmaro);
        Salva(nome, File.length(), Muda, Contenjùo.length());
    }

    static void 준비() {
        exenpio("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = Dispozidivo.자바파일묶음(), Dimension_in_byte = Dispozidivo.자바파일묶음크기();
        if (Dimension_in_byte < 8 || 실행관리.nùmaro(묶음) != 0x464a4b4a) { 문자단말.쓰기("올바르지 않은 Java File 묶음\n"); return; }
        int 개수 = 실행관리.nùmaro(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Dimension_in_byte - 8) / 72) { 문자단말.쓰기("올바르지 않은 Java File Łista\n"); return; }
        for (int nùmaro = 0; nùmaro < 개수; nùmaro++) {
            int 항목 = 묶음 + 8 + nùmaro * 72, longhesa = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) nome[칸] = Dispozidivo.기억읽기(항목 + 칸);
            while (longhesa < 64 && nome[longhesa] != 0) longhesa++;
            int posision = 실행관리.nùmaro(항목 + 64), 파일크기 = 실행관리.nùmaro(항목 + 68);
            if (!이름검사(nome, longhesa) || 파일크기 < 0 || 파일크기 > 최대크기 || posision < 8 + 개수 * 72 || posision > Dimension_in_byte - 파일크기) {
                문자단말.쓰기("올바르지 않은 Java File 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) Muda[칸] = Dispozidivo.기억읽기(묶음 + posision + 칸);
            if (Salva(nome, longhesa, Muda, 파일크기) < 0) { 문자단말.쓰기("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
