// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Ficheru. 원본 Editar/컴파일 fallu 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] Nome = new int[64];
    static int[] Editar = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int llonxitú) {
        if (llonxitú < 1 || llonxitú > 63) return false;
        for (int 수 = 0; 수 < llonxitú; 수++) {
            int Valor = 글자[수];
            if (!(Valor >= 'a' && Valor <= 'z') && !(Valor >= 'A' && Valor <= 'Z')
                && !(Valor >= '0' && Valor <= '9') && Valor != '_' && Valor != '-' && Valor != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int 찾기(int[] 글자, int llonxitú) {
        if (!이름검사(글자, llonxitú)) return -22;
        for (int 수 = 0; 수 < 8; 수++) {
            boolean 같음 = 이름들[수 * 64 + llonxitú] == 0;
            for (int 칸 = 0; 칸 < llonxitú; 칸++) if (이름들[수 * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return 수;
        }
        return -2;
    }

    static int 저장(int[] 글자, int llonxitú, int[] 자료, int Tamañu) {
        if (!이름검사(글자, llonxitú) || Tamañu < 0 || Tamañu > 자료.length) return -22;
        if (Tamañu > 최대크기) return -90;
        int 번호 = 찾기(글자, llonxitú);
        if (번호 == -2) {
            for (int 수 = 0; 수 < 8 && 번호 < 0; 수++) if (이름들[수 * 64] == 0 && 열림수[수] == 0) 번호 = 수;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int Señes = Preséu.파일기억() + 번호 * 최대크기;
        for (int 수 = 0; 수 < Tamañu; 수++) Preséu.기억쓰기(Señes + 수, 자료[수]);
        for (int 수 = 0; 수 < 64; 수++) 이름들[번호 * 64 + 수] = 수 < llonxitú ? 글자[수] : 0;
        크기들[번호] = Tamañu;
        return Tamañu;
    }

    static void llista() {
        for (int 수 = 0; 수 < 8; 수++) if (이름들[수 * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[수 * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[수 * 64 + 칸]);
            문자단말.Escritura("  "); 문자단말.수쓰기(크기들[수]); 문자단말.Escritura("바이트\n");
        }
        문자단말.Escritura(저장장치접속.사용가능 ? "Ficheru 8칸, 파일당 16384바이트; sync로 저장 장치에 보존\n"
            : "임시 Ficheru 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void Comandu(int[] Entrada, int Executar_2, int llonxitú, int Aición) {
        while (Executar_2 < llonxitú && Entrada[Executar_2] == ' ') Executar_2++;
        int 끝 = llonxitú;
        while (끝 > Executar_2 && Entrada[끝 - 1] == ' ') 끝--;
        int 수 = 끝 - Executar_2;
        if (수 < 1 || 수 > 63) { 문자단말.Escritura("올바르지 않은 Ficheru Nome\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) Nome[칸] = 칸 < 수 ? Entrada[Executar_2 + 칸] : 0;
        int 번호 = 찾기(Nome, 수);
        if (번호 == -22) { 문자단말.Escritura("올바르지 않은 Ficheru Nome\n"); return; }
        if (Aición == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.Escritura("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.Escritura("파일을 찾을 수 없습니다\n");
        else if (Aición == 1) {
            int Señes = Preséu.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(Preséu.기억읽기(Señes + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.Escritura("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] Entrada, int llonxitú, String 문구) {
        if (llonxitú != 문구.length()) return false;
        for (int 칸 = 0; 칸 < llonxitú; 칸++) if (Entrada[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] Entrada, int llonxitú, boolean 줄넘침) {
        if (정확(Entrada, llonxitú, ".cancel")) {
            편집중 = false; 문자단말.Escritura("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(Entrada, llonxitú, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.Escritura("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int 수 = 0;
            while (수 < 64 && Nome[수] != 0) 수++;
            int resultáu = 저장(Nome, 수, Editar, 편집크기);
            문자단말.Escritura(resultáu >= 0 ? "보존한 바이트 수: " : "보존 fallu: ");
            문자단말.수쓰기(resultáu); 문자단말.문자(10);
        } else if (줄넘침 || llonxitú + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int 수 = 0; 수 < llonxitú; 수++) Editar[편집크기++] = Entrada[수];
            Editar[편집크기++] = 10;
        }
    }

    static void exemplu(String Ficheru, String Conteníu) {
        for (int 수 = 0; 수 < 64; 수++) Nome[수] = 수 < Ficheru.length() ? Ficheru.charAt(수) : 0;
        for (int 수 = 0; 수 < Conteníu.length(); 수++) Editar[수] = Conteníu.charAt(수);
        저장(Nome, Ficheru.length(), Editar, Conteníu.length());
    }

    static void 준비() {
        exemplu("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = Preséu.자바파일묶음(), Tamañu = Preséu.자바파일묶음크기();
        if (Tamañu < 8 || 실행관리.수(묶음) != 0x464a4b4a) { 문자단말.Escritura("올바르지 않은 Java Ficheru 묶음\n"); return; }
        int 개수 = 실행관리.수(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Tamañu - 8) / 72) { 문자단말.Escritura("올바르지 않은 Java Ficheru llista\n"); return; }
        for (int 수 = 0; 수 < 개수; 수++) {
            int 항목 = 묶음 + 8 + 수 * 72, llonxitú = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) Nome[칸] = Preséu.기억읽기(항목 + 칸);
            while (llonxitú < 64 && Nome[llonxitú] != 0) llonxitú++;
            int Posición = 실행관리.수(항목 + 64), 파일크기 = 실행관리.수(항목 + 68);
            if (!이름검사(Nome, llonxitú) || 파일크기 < 0 || 파일크기 > 최대크기 || Posición < 8 + 개수 * 72 || Posición > Tamañu - 파일크기) {
                문자단말.Escritura("올바르지 않은 Java Ficheru 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) Editar[칸] = Preséu.기억읽기(묶음 + Posición + 칸);
            if (저장(Nome, llonxitú, Editar, 파일크기) < 0) { 문자단말.Escritura("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
