// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Dosiero. 원본 Redakti/컴파일 malsukceso 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] Nomo = new int[64];
    static int[] Redakti = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] signo, int longo) {
        if (longo < 1 || longo > 63) return false;
        for (int nombro = 0; nombro < longo; nombro++) {
            int Valoro = signo[nombro];
            if (!(Valoro >= 'a' && Valoro <= 'z') && !(Valoro >= 'A' && Valoro <= 'Z')
                && !(Valoro >= '0' && Valoro <= '9') && Valoro != '_' && Valoro != '-' && Valoro != '.') return false;
        }
        return signo[0] != '.';
    }

    static int 찾기(int[] signo, int longo) {
        if (!이름검사(signo, longo)) return -22;
        for (int nombro = 0; nombro < 8; nombro++) {
            boolean 같음 = 이름들[nombro * 64 + longo] == 0;
            for (int 칸 = 0; 칸 < longo; 칸++) if (이름들[nombro * 64 + 칸] != signo[칸]) 같음 = false;
            if (같음) return nombro;
        }
        return -2;
    }

    static int 저장(int[] signo, int longo, int[] datumo, int Amplekso) {
        if (!이름검사(signo, longo) || Amplekso < 0 || Amplekso > datumo.length) return -22;
        if (Amplekso > 최대크기) return -90;
        int indekso = 찾기(signo, longo);
        if (indekso == -2) {
            for (int nombro = 0; nombro < 8 && indekso < 0; nombro++) if (이름들[nombro * 64] == 0 && 열림수[nombro] == 0) indekso = nombro;
            if (indekso >= 0) 허가들[indekso] = 438;
        }
        if (indekso < 0) return -28;
        int adreso = aparato.파일기억() + indekso * 최대크기;
        for (int nombro = 0; nombro < Amplekso; nombro++) aparato.기억쓰기(adreso + nombro, datumo[nombro]);
        for (int nombro = 0; nombro < 64; nombro++) 이름들[indekso * 64 + nombro] = nombro < longo ? signo[nombro] : 0;
        크기들[indekso] = Amplekso;
        return Amplekso;
    }

    static void listo() {
        for (int nombro = 0; nombro < 8; nombro++) if (이름들[nombro * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[nombro * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[nombro * 64 + 칸]);
            문자단말.Skribo("  "); 문자단말.수쓰기(크기들[nombro]); 문자단말.Skribo("bitoko\n");
        }
        문자단말.Skribo(저장장치접속.사용가능 ? "Dosiero 8칸, 파일당 16384바이트; sync로 저장 장치에 보존\n"
            : "임시 Dosiero 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void Komando(int[] Enigo, int Ruli, int longo, int Ago) {
        while (Ruli < longo && Enigo[Ruli] == ' ') Ruli++;
        int 끝 = longo;
        while (끝 > Ruli && Enigo[끝 - 1] == ' ') 끝--;
        int nombro = 끝 - Ruli;
        if (nombro < 1 || nombro > 63) { 문자단말.Skribo("올바르지 않은 Dosiero Nomo\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) Nomo[칸] = 칸 < nombro ? Enigo[Ruli + 칸] : 0;
        int indekso = 찾기(Nomo, nombro);
        if (indekso == -22) { 문자단말.Skribo("올바르지 않은 Dosiero Nomo\n"); return; }
        if (Ago == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.Skribo("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (indekso < 0) 문자단말.Skribo("파일을 찾을 nombro 없습니다\n");
        else if (Ago == 1) {
            int adreso = aparato.파일기억() + indekso * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[indekso]; 칸++) 문자단말.문자(aparato.기억읽기(adreso + 칸));
            문자단말.문자(10);
        } else { 이름들[indekso * 64] = 0; 크기들[indekso] = 0; 문자단말.Skribo("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] Enigo, int longo, String 문구) {
        if (longo != 문구.length()) return false;
        for (int 칸 = 0; 칸 < longo; 칸++) if (Enigo[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] Enigo, int longo, boolean 줄넘침) {
        if (정확(Enigo, longo, ".cancel")) {
            편집중 = false; 문자단말.Skribo("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(Enigo, longo, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.Skribo("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int nombro = 0;
            while (nombro < 64 && Nomo[nombro] != 0) nombro++;
            int rezulto = 저장(Nomo, nombro, Redakti, 편집크기);
            문자단말.Skribo(rezulto >= 0 ? "보존한 bitoko nombro: " : "보존 malsukceso: ");
            문자단말.수쓰기(rezulto); 문자단말.문자(10);
        } else if (줄넘침 || longo + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int nombro = 0; nombro < longo; nombro++) Redakti[편집크기++] = Enigo[nombro];
            Redakti[편집크기++] = 10;
        }
    }

    static void ekzemplo(String Dosiero, String enhavo) {
        for (int nombro = 0; nombro < 64; nombro++) Nomo[nombro] = nombro < Dosiero.length() ? Dosiero.charAt(nombro) : 0;
        for (int nombro = 0; nombro < enhavo.length(); nombro++) Redakti[nombro] = enhavo.charAt(nombro);
        저장(Nomo, Dosiero.length(), Redakti, enhavo.length());
    }

    static void 준비() {
        ekzemplo("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = aparato.자바파일묶음(), Amplekso = aparato.자바파일묶음크기();
        if (Amplekso < 8 || 실행관리.nombro(묶음) != 0x464a4b4a) { 문자단말.Skribo("올바르지 않은 Java Dosiero 묶음\n"); return; }
        int 개수 = 실행관리.nombro(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Amplekso - 8) / 72) { 문자단말.Skribo("올바르지 않은 Java Dosiero listo\n"); return; }
        for (int nombro = 0; nombro < 개수; nombro++) {
            int 항목 = 묶음 + 8 + nombro * 72, longo = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) Nomo[칸] = aparato.기억읽기(항목 + 칸);
            while (longo < 64 && Nomo[longo] != 0) longo++;
            int pozicio = 실행관리.nombro(항목 + 64), 파일크기 = 실행관리.nombro(항목 + 68);
            if (!이름검사(Nomo, longo) || 파일크기 < 0 || 파일크기 > 최대크기 || pozicio < 8 + 개수 * 72 || pozicio > Amplekso - 파일크기) {
                문자단말.Skribo("올바르지 않은 Java Dosiero 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) Redakti[칸] = aparato.기억읽기(묶음 + pozicio + 칸);
            if (저장(Nomo, longo, Redakti, 파일크기) < 0) { 문자단말.Skribo("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
