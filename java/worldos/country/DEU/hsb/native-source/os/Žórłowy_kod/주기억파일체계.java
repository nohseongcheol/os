// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 Dataja. 원본 Wobdźěłać/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] Mjeno = new int[64];
    static int[] Wobdźěłać = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] Znamješko, int dołhota) {
        if (dołhota < 1 || dołhota > 63) return false;
        for (int čisło = 0; čisło < dołhota; čisło++) {
            int Hódnota = Znamješko[čisło];
            if (!(Hódnota >= 'a' && Hódnota <= 'z') && !(Hódnota >= 'A' && Hódnota <= 'Z')
                && !(Hódnota >= '0' && Hódnota <= '9') && Hódnota != '_' && Hódnota != '-' && Hódnota != '.') return false;
        }
        return Znamješko[0] != '.';
    }

    static int Pytać(int[] Znamješko, int dołhota) {
        if (!이름검사(Znamješko, dołhota)) return -22;
        for (int čisło = 0; čisło < 8; čisło++) {
            boolean 같음 = 이름들[čisło * 64 + dołhota] == 0;
            for (int 칸 = 0; 칸 < dołhota; 칸++) if (이름들[čisło * 64 + 칸] != Znamješko[칸]) 같음 = false;
            if (같음) return čisło;
        }
        return -2;
    }

    static int Składować(int[] Znamješko, int dołhota, int[] 자료, int wulkosć_byte) {
        if (!이름검사(Znamješko, dołhota) || wulkosć_byte < 0 || wulkosć_byte > 자료.length) return -22;
        if (wulkosć_byte > 최대크기) return -90;
        int 번호 = Pytać(Znamješko, dołhota);
        if (번호 == -2) {
            for (int čisło = 0; čisło < 8 && 번호 < 0; čisło++) if (이름들[čisło * 64] == 0 && 열림수[čisło] == 0) 번호 = čisło;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int Adresa = grat.파일기억() + 번호 * 최대크기;
        for (int čisło = 0; čisło < wulkosć_byte; čisło++) grat.기억쓰기(Adresa + čisło, 자료[čisło]);
        for (int čisło = 0; čisło < 64; čisło++) 이름들[번호 * 64 + čisło] = čisło < dołhota ? Znamješko[čisło] : 0;
        크기들[번호] = wulkosć_byte;
        return wulkosć_byte;
    }

    static void Lisćina() {
        for (int čisło = 0; čisło < 8; čisło++) if (이름들[čisło * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[čisło * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[čisło * 64 + 칸]);
            문자단말.Pisać("  "); 문자단말.수쓰기(크기들[čisło]); 문자단말.Pisać("byteow\n");
        }
        문자단말.Pisać(저장장치접속.사용가능 ? "Dataja 8칸, 파일당 16384바이트; sync로 Składować 장치에 보존\n"
            : "임시 Dataja 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void 명령(int[] Zapodaće, int 시작, int dołhota, int Akcija) {
        while (시작 < dołhota && Zapodaće[시작] == ' ') 시작++;
        int 끝 = dołhota;
        while (끝 > 시작 && Zapodaće[끝 - 1] == ' ') 끝--;
        int čisło = 끝 - 시작;
        if (čisło < 1 || čisło > 63) { 문자단말.Pisać("올바르지 않은 Dataja Mjeno\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) Mjeno[칸] = 칸 < čisło ? Zapodaće[시작 + 칸] : 0;
        int 번호 = Pytać(Mjeno, čisło);
        if (번호 == -22) { 문자단말.Pisać("올바르지 않은 Dataja Mjeno\n"); return; }
        if (Akcija == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.Pisać("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.Pisać("파일을 찾을 čisło 없습니다\n");
        else if (Akcija == 1) {
            int Adresa = grat.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(grat.기억읽기(Adresa + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.Pisać("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] Zapodaće, int dołhota, String 문구) {
        if (dołhota != 문구.length()) return false;
        for (int 칸 = 0; 칸 < dołhota; 칸++) if (Zapodaće[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] Zapodaće, int dołhota, boolean 줄넘침) {
        if (정확(Zapodaće, dołhota, ".cancel")) {
            편집중 = false; 문자단말.Pisać("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(Zapodaće, dołhota, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.Pisać("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int čisło = 0;
            while (čisło < 64 && Mjeno[čisło] != 0) čisło++;
            int Wuslědk = Składować(Mjeno, čisło, Wobdźěłać, 편집크기);
            문자단말.Pisać(Wuslědk >= 0 ? "보존한 byteow čisło: " : "보존 실패: ");
            문자단말.수쓰기(Wuslědk); 문자단말.문자(10);
        } else if (줄넘침 || dołhota + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int čisło = 0; čisło < dołhota; čisło++) Wobdźěłać[편집크기++] = Zapodaće[čisło];
            Wobdźěłać[편집크기++] = 10;
        }
    }

    static void Přikłady(String Dataja, String Wobsah) {
        for (int čisło = 0; čisło < 64; čisło++) Mjeno[čisło] = čisło < Dataja.length() ? Dataja.charAt(čisło) : 0;
        for (int čisło = 0; čisło < Wobsah.length(); čisło++) Wobdźěłać[čisło] = Wobsah.charAt(čisło);
        Składować(Mjeno, Dataja.length(), Wobdźěłać, Wobsah.length());
    }

    static void 준비() {
        Přikłady("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = grat.자바파일묶음(), wulkosć_byte = grat.자바파일묶음크기();
        if (wulkosć_byte < 8 || 실행관리.čisło(묶음) != 0x464a4b4a) { 문자단말.Pisać("올바르지 않은 Java Dataja 묶음\n"); return; }
        int 개수 = 실행관리.čisło(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (wulkosć_byte - 8) / 72) { 문자단말.Pisać("올바르지 않은 Java Dataja Lisćina\n"); return; }
        for (int čisło = 0; čisło < 개수; čisło++) {
            int 항목 = 묶음 + 8 + čisło * 72, dołhota = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) Mjeno[칸] = grat.기억읽기(항목 + 칸);
            while (dołhota < 64 && Mjeno[dołhota] != 0) dołhota++;
            int Pozicija = 실행관리.čisło(항목 + 64), 파일크기 = 실행관리.čisło(항목 + 68);
            if (!이름검사(Mjeno, dołhota) || 파일크기 < 0 || 파일크기 > 최대크기 || Pozicija < 8 + 개수 * 72 || Pozicija > wulkosć_byte - 파일크기) {
                문자단말.Pisać("올바르지 않은 Java Dataja 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) Wobdźěłać[칸] = grat.기억읽기(묶음 + Pozicija + 칸);
            if (Składować(Mjeno, dołhota, Wobdźěłać, 파일크기) < 0) { 문자단말.Pisać("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
