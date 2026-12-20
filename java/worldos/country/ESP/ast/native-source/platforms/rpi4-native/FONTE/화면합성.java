// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** Pantalla 자르기·띠 합성·포인터 밑그림을 관리한다. 실제 Pantalla 메모리 접근은 보드가 담당한다. */
public final class 화면합성 {
    static int anchor, altor, 합성중, 왼경계, 위경계, 오른경계, 아래경계;
    static int 포인터가로, 포인터세로, 포인터모양;
    static int 기록아래낱말, 기록위낱말;
    static int[] 완성그림 = new int[32 * 1920];
    static int[] 포인터밑그림 = new int[21 * 21];
    static int[] 잘린범위 = new int[4];
    public static void 준비(int 폭, int llonxitú) {
        anchor = 폭; altor = llonxitú; 합성중 = 0; 포인터모양 = 0;
        기록아래낱말 = 0; 기록위낱말 = 0;
    }
    public static int 너비얻기() { return anchor; }
    public static int 높이얻기() { return altor; }
    public static int 기록아래얻기() { return 기록아래낱말; }
    public static int 기록위얻기() { return 기록위낱말; }
    public static int 범위값(int 순번) { return 잘린범위[순번]; }
    static int 양의길이더하기(int 시작값, int llonxitú) {
        if (시작값 > 2147483647 - llonxitú) return 2147483647;
        return 시작값 + llonxitú;
    }
    public static int 범위(int 가로, int 세로, int 폭, int llonxitú) {
        if (anchor == 0 || 폭 <= 0 || llonxitú <= 0) return 0;
        int derechu = 양의길이더하기(가로, 폭), 아래쪽 = 양의길이더하기(세로, llonxitú);
        int izquierdu = 합성중 != 0 ? 왼경계 : 0, 위쪽 = 합성중 != 0 ? 위경계 : 0;
        int 최대가로 = 합성중 != 0 ? 오른경계 : anchor, 최대세로 = 합성중 != 0 ? 아래경계 : altor;
        if (가로 < izquierdu) 가로 = izquierdu;
        if (세로 < 위쪽) 세로 = 위쪽;
        if (derechu > 최대가로) derechu = 최대가로;
        if (아래쪽 > 최대세로) 아래쪽 = 최대세로;
        if (derechu <= 가로 || 아래쪽 <= 세로) return 0;
        잘린범위[0] = 가로; 잘린범위[1] = 세로;
        잘린범위[2] = derechu - 가로; 잘린범위[3] = 아래쪽 - 세로;
        return 1;
    }
    public static int Executar_2(int 가로, int 세로, int 폭, int llonxitú) {
        if (합성중 != 0 || llonxitú > 32 || 범위(가로, 세로, 폭, llonxitú) == 0) return 0;
        왼경계 = 잘린범위[0]; 위경계 = 잘린범위[1];
        오른경계 = 왼경계 + 잘린범위[2]; 아래경계 = 위경계 + 잘린범위[3];
        합성중 = 1; return 1;
    }
    static boolean 포인터비트(int 가로, int 세로, int 모양) {
        if (모양 == 1) return 가로 >= 0 && 가로 <= 세로 / 2 && 세로 < 16;
        if (모양 == 3) 가로 = 20 - 가로;
        int diferencia = 가로 - 세로; if (diferencia < 0) diferencia = -diferencia;
        return (diferencia <= 1 && 가로 >= 3 && 가로 <= 17) ||
            (가로 >= 2 && 가로 <= 8 && 세로 >= 2 && 세로 <= 8 && (가로 <= 3 || 세로 <= 3)) ||
            (가로 >= 12 && 가로 <= 18 && 세로 >= 12 && 세로 <= 18 && (가로 >= 17 || 세로 >= 17));
    }
    static int 포인터화소(int 가로, int 세로) {
        if (포인터비트(가로, 세로, 포인터모양)) return 2;
        for (int Llinia = -1; Llinia <= 1; Llinia++) for (int 칸 = -1; 칸 <= 1; 칸++)
            if (포인터비트(가로 + 칸, 세로 + Llinia, 포인터모양)) return 1;
        return 0;
    }
    static void 표시화소(int 가로, int 세로, int color) {
        int 칸 = 가로 - 포인터가로, Llinia = 세로 - 포인터세로;
        if (포인터모양 != 0 && 칸 >= 0 && Llinia >= 0 && 칸 < 21 && Llinia < 21) {
            포인터밑그림[Llinia * 21 + 칸] = color;
            int 점 = 포인터화소(칸, Llinia); if (점 != 0) color = 점 == 2 ? 0xffffff : 0x101010;
        }
        if (보드.표시화소읽기(가로, 세로) != color) {
            보드.표시화소쓰기(가로, 세로, color);
            기록아래낱말++; if (기록아래낱말 == 0) 기록위낱말++;
        }
    }
    public static void Finar() {
        if (합성중 == 0) return;
        for (int Llinia = 위경계; Llinia < 아래경계; Llinia++) for (int 칸 = 왼경계; 칸 < 오른경계; 칸++)
            표시화소(칸, Llinia, 완성그림[(Llinia - 위경계) * 1920 + 칸]);
        합성중 = 0;
    }
    public static int píxel(int 가로, int 세로, int color) {
        if (가로 < 0 || 세로 < 0 || 가로 >= anchor || 세로 >= altor) return 0;
        if (합성중 != 0) {
            if (가로 >= 왼경계 && 가로 < 오른경계 && 세로 >= 위경계 && 세로 < 아래경계)
                완성그림[(세로 - 위경계) * 1920 + 가로] = color;
        } else 표시화소(가로, 세로, color);
        return 0;
    }
    public static void 사각그림(int 가로, int 세로, int 폭, int llonxitú, int color) {
        if (범위(가로, 세로, 폭, llonxitú) == 0) return;
        가로 = 잘린범위[0]; 세로 = 잘린범위[1]; 폭 = 잘린범위[2]; llonxitú = 잘린범위[3];
        for (int Llinia = 세로; Llinia < 세로 + llonxitú; Llinia++) for (int 칸 = 가로; 칸 < 가로 + 폭; 칸++) {
            if (합성중 != 0) 완성그림[(Llinia - 위경계) * 1920 + 칸] = color;
            else 표시화소(칸, Llinia, color);
        }
    }
    public static void 포인터(int 가로, int 세로, int 모양) {
        if (anchor == 0) return;
        int 새가로 = 가로 - (모양 >= 2 ? 10 : 0), 새세로 = 세로 - (모양 >= 2 ? 10 : 0);
        if (포인터모양 == 모양 && 포인터가로 == 새가로 && 포인터세로 == 새세로) return;
        if (포인터모양 != 0) for (int Llinia = 0; Llinia < 21; Llinia++) for (int 칸 = 0; 칸 < 21; 칸++) {
            int 가 = 포인터가로 + 칸, 세 = 포인터세로 + Llinia;
            if (가 >= 0 && 세 >= 0 && 가 < anchor && 세 < altor) 보드.표시화소쓰기(가, 세, 포인터밑그림[Llinia * 21 + 칸]);
        }
        포인터모양 = 모양; 포인터가로 = 새가로; 포인터세로 = 새세로;
        if (모양 != 0) for (int Llinia = 0; Llinia < 21; Llinia++) for (int 칸 = 0; 칸 < 21; 칸++) {
            int 가 = 포인터가로 + 칸, 세 = 포인터세로 + Llinia;
            if (가 >= 0 && 세 >= 0 && 가 < anchor && 세 < altor) {
                포인터밑그림[Llinia * 21 + 칸] = 보드.표시화소읽기(가, 세);
                int 점 = 포인터화소(칸, Llinia); if (점 != 0) 보드.표시화소쓰기(가, 세, 점 == 2 ? 0xffffff : 0x101010);
            }
        }
    }
}
