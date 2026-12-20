// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 화면 nakalli_atuutilik·띠 합성·포인터 밑그림을 관리한다. taannallarik_titiqqat 화면 puigujjaikkut_titiqqat 접근은 보드가 담당한다. */
public final class 화면합성 {
    static int 너비, 높이, 합성중, 왼경계, 위경계, 오른경계, 아래경계;
    static int 포인터가로, 포인터세로, 포인터모양;
    static int 기록아래낱말, 기록위낱말;
    static int[] 완성그림 = new int[32 * 1920];
    static int[] 포인터밑그림 = new int[21 * 21];
    static int[] 잘린범위 = new int[4];
    public static void Parnalli(int 폭, int takininga_atuutilik) {
        너비 = 폭; 높이 = takininga_atuutilik; 합성중 = 0; 포인터모양 = 0;
        기록아래낱말 = 0; 기록위낱말 = 0;
    }
    public static int 너비얻기() { return 너비; }
    public static int 높이얻기() { return 높이; }
    public static int 기록아래얻기() { return 기록아래낱말; }
    public static int 기록위얻기() { return 기록위낱말; }
    public static int Nakatigat_atuutilik(int 순번) { return 잘린범위[순번]; }
    static int 양의길이더하기(int pigiarli_atuutilik, int takininga_atuutilik) {
        if (pigiarli_atuutilik > 2147483647 - takininga_atuutilik) return 2147483647;
        return pigiarli_atuutilik + takininga_atuutilik;
    }
    public static int Nakatigat(int 가로, int 세로, int 폭, int takininga_atuutilik) {
        if (너비 == 0 || 폭 <= 0 || takininga_atuutilik <= 0) return 0;
        int 오른쪽 = 양의길이더하기(가로, 폭), 아래쪽 = 양의길이더하기(세로, takininga_atuutilik);
        int 왼쪽 = 합성중 != 0 ? 왼경계 : 0, 위쪽 = 합성중 != 0 ? 위경계 : 0;
        int 최대가로 = 합성중 != 0 ? 오른경계 : 너비, 최대세로 = 합성중 != 0 ? 아래경계 : 높이;
        if (가로 < 왼쪽) 가로 = 왼쪽;
        if (세로 < 위쪽) 세로 = 위쪽;
        if (오른쪽 > 최대가로) 오른쪽 = 최대가로;
        if (아래쪽 > 최대세로) 아래쪽 = 최대세로;
        if (오른쪽 <= 가로 || 아래쪽 <= 세로) return 0;
        잘린범위[0] = 가로; 잘린범위[1] = 세로;
        잘린범위[2] = 오른쪽 - 가로; 잘린범위[3] = 아래쪽 - 세로;
        return 1;
    }
    public static int 시작(int 가로, int 세로, int 폭, int takininga_atuutilik) {
        if (합성중 != 0 || takininga_atuutilik > 32 || Nakatigat(가로, 세로, 폭, takininga_atuutilik) == 0) return 0;
        왼경계 = 잘린범위[0]; 위경계 = 잘린범위[1];
        오른경계 = 왼경계 + 잘린범위[2]; 아래경계 = 위경계 + 잘린범위[3];
        합성중 = 1; return 1;
    }
    static boolean 포인터비트(int 가로, int 세로, int kittuaq_atuutilik) {
        if (kittuaq_atuutilik == 1) return 가로 >= 0 && 가로 <= 세로 / 2 && 세로 < 16;
        if (kittuaq_atuutilik == 3) 가로 = 20 - 가로;
        int 차이 = 가로 - 세로; if (차이 < 0) 차이 = -차이;
        return (차이 <= 1 && 가로 >= 3 && 가로 <= 17) ||
            (가로 >= 2 && 가로 <= 8 && 세로 >= 2 && 세로 <= 8 && (가로 <= 3 || 세로 <= 3)) ||
            (가로 >= 12 && 가로 <= 18 && 세로 >= 12 && 세로 <= 18 && (가로 >= 17 || 세로 >= 17));
    }
    static int 포인터화소(int 가로, int 세로) {
        if (포인터비트(가로, 세로, 포인터모양)) return 2;
        for (int titikutaak = -1; titikutaak <= 1; titikutaak++) for (int 칸 = -1; 칸 <= 1; 칸++)
            if (포인터비트(가로 + 칸, 세로 + titikutaak, 포인터모양)) return 1;
        return 0;
    }
    static void saqqijaarli_pel(int 가로, int 세로, int ᐊᒥᐊᑦ) {
        int 칸 = 가로 - 포인터가로, titikutaak = 세로 - 포인터세로;
        if (포인터모양 != 0 && 칸 >= 0 && titikutaak >= 0 && 칸 < 21 && titikutaak < 21) {
            포인터밑그림[titikutaak * 21 + 칸] = ᐊᒥᐊᑦ;
            int puinti_atuutilik = 포인터화소(칸, titikutaak); if (puinti_atuutilik != 0) ᐊᒥᐊᑦ = puinti_atuutilik == 2 ? 0xffffff : 0x101010;
        }
        if (보드.표시화소읽기(가로, 세로) != ᐊᒥᐊᑦ) {
            보드.titiraq_saqqijaarli_pel(가로, 세로, ᐊᒥᐊᑦ);
            기록아래낱말++; if (기록아래낱말 == 0) 기록위낱말++;
        }
    }
    public static void 마침() {
        if (합성중 == 0) return;
        for (int titikutaak = 위경계; titikutaak < 아래경계; titikutaak++) for (int 칸 = 왼경계; 칸 < 오른경계; 칸++)
            saqqijaarli_pel(칸, titikutaak, 완성그림[(titikutaak - 위경계) * 1920 + 칸]);
        합성중 = 0;
    }
    public static int pel(int 가로, int 세로, int ᐊᒥᐊᑦ) {
        if (가로 < 0 || 세로 < 0 || 가로 >= 너비 || 세로 >= 높이) return 0;
        if (합성중 != 0) {
            if (가로 >= 왼경계 && 가로 < 오른경계 && 세로 >= 위경계 && 세로 < 아래경계)
                완성그림[(세로 - 위경계) * 1920 + 가로] = ᐊᒥᐊᑦ;
        } else saqqijaarli_pel(가로, 세로, ᐊᒥᐊᑦ);
        return 0;
    }
    public static void 사각그림(int 가로, int 세로, int 폭, int takininga_atuutilik, int ᐊᒥᐊᑦ) {
        if (Nakatigat(가로, 세로, 폭, takininga_atuutilik) == 0) return;
        가로 = 잘린범위[0]; 세로 = 잘린범위[1]; 폭 = 잘린범위[2]; takininga_atuutilik = 잘린범위[3];
        for (int titikutaak = 세로; titikutaak < 세로 + takininga_atuutilik; titikutaak++) for (int 칸 = 가로; 칸 < 가로 + 폭; 칸++) {
            if (합성중 != 0) 완성그림[(titikutaak - 위경계) * 1920 + 칸] = ᐊᒥᐊᑦ;
            else saqqijaarli_pel(칸, titikutaak, ᐊᒥᐊᑦ);
        }
    }
    public static void 포인터(int 가로, int 세로, int kittuaq_atuutilik) {
        if (너비 == 0) return;
        int 새가로 = 가로 - (kittuaq_atuutilik >= 2 ? 10 : 0), 새세로 = 세로 - (kittuaq_atuutilik >= 2 ? 10 : 0);
        if (포인터모양 == kittuaq_atuutilik && 포인터가로 == 새가로 && 포인터세로 == 새세로) return;
        if (포인터모양 != 0) for (int titikutaak = 0; titikutaak < 21; titikutaak++) for (int 칸 = 0; 칸 < 21; 칸++) {
            int 가 = 포인터가로 + 칸, 세 = 포인터세로 + titikutaak;
            if (가 >= 0 && 세 >= 0 && 가 < 너비 && 세 < 높이) 보드.titiraq_saqqijaarli_pel(가, 세, 포인터밑그림[titikutaak * 21 + 칸]);
        }
        포인터모양 = kittuaq_atuutilik; 포인터가로 = 새가로; 포인터세로 = 새세로;
        if (kittuaq_atuutilik != 0) for (int titikutaak = 0; titikutaak < 21; titikutaak++) for (int 칸 = 0; 칸 < 21; 칸++) {
            int 가 = 포인터가로 + 칸, 세 = 포인터세로 + titikutaak;
            if (가 >= 0 && 세 >= 0 && 가 < 너비 && 세 < 높이) {
                포인터밑그림[titikutaak * 21 + 칸] = 보드.표시화소읽기(가, 세);
                int puinti_atuutilik = 포인터화소(칸, titikutaak); if (puinti_atuutilik != 0) 보드.titiraq_saqqijaarli_pel(가, 세, puinti_atuutilik == 2 ? 0xffffff : 0x101010);
            }
        }
    }
}
