// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 세션 동안 유지되는 8개 File. 원본 Modificar/컴파일 실패 시 기존 파일을 보존한다. */
public final class 주기억파일체계 {
    static final int 최대크기 = 16384;
    static int[] 이름들 = new int[8 * 64];
    static int[] 크기들 = new int[8];
    static int[] 열림수 = new int[8], 허가들 = new int[8];
    static int[] Nomine = new int[64];
    static int[] Modificar = new int[최대크기];
    static boolean 편집중 = false;
    static boolean 넘침 = false;
    static int 편집크기 = 0;

    static boolean 이름검사(int[] 글자, int longitude) {
        if (longitude < 1 || longitude > 63) return false;
        for (int numero = 0; numero < longitude; numero++) {
            int Valor = 글자[numero];
            if (!(Valor >= 'a' && Valor <= 'z') && !(Valor >= 'A' && Valor <= 'Z')
                && !(Valor >= '0' && Valor <= '9') && Valor != '_' && Valor != '-' && Valor != '.') return false;
        }
        return 글자[0] != '.';
    }

    static int Cercar(int[] 글자, int longitude) {
        if (!이름검사(글자, longitude)) return -22;
        for (int numero = 0; numero < 8; numero++) {
            boolean 같음 = 이름들[numero * 64 + longitude] == 0;
            for (int 칸 = 0; 칸 < longitude; 칸++) if (이름들[numero * 64 + 칸] != 글자[칸]) 같음 = false;
            if (같음) return numero;
        }
        return -2;
    }

    static int Salvar(int[] 글자, int longitude, int[] 자료, int Grandor) {
        if (!이름검사(글자, longitude) || Grandor < 0 || Grandor > 자료.length) return -22;
        if (Grandor > 최대크기) return -90;
        int 번호 = Cercar(글자, longitude);
        if (번호 == -2) {
            for (int numero = 0; numero < 8 && 번호 < 0; numero++) if (이름들[numero * 64] == 0 && 열림수[numero] == 0) 번호 = numero;
            if (번호 >= 0) 허가들[번호] = 438;
        }
        if (번호 < 0) return -28;
        int 주소 = 장치.파일기억() + 번호 * 최대크기;
        for (int numero = 0; numero < Grandor; numero++) 장치.기억쓰기(주소 + numero, 자료[numero]);
        for (int numero = 0; numero < 64; numero++) 이름들[번호 * 64 + numero] = numero < longitude ? 글자[numero] : 0;
        크기들[번호] = Grandor;
        return Grandor;
    }

    static void 목록() {
        for (int numero = 0; numero < 8; numero++) if (이름들[numero * 64] != 0) {
            for (int 칸 = 0; 칸 < 64 && 이름들[numero * 64 + 칸] != 0; 칸++) 문자단말.문자(이름들[numero * 64 + 칸]);
            문자단말.Scribe("  "); 문자단말.수쓰기(크기들[numero]); 문자단말.Scribe("바이트\n");
        }
        문자단말.Scribe(저장장치접속.사용가능 ? "File 8칸, 파일당 16384바이트; sync로 Salvar 장치에 보존\n"
            : "임시 File 8칸, 파일당 16384바이트; 다시 시작하면 사라짐\n");
    }

    static void Commando(int[] 입력, int Exeque, int longitude, int action) {
        while (Exeque < longitude && 입력[Exeque] == ' ') Exeque++;
        int 끝 = longitude;
        while (끝 > Exeque && 입력[끝 - 1] == ' ') 끝--;
        int numero = 끝 - Exeque;
        if (numero < 1 || numero > 63) { 문자단말.Scribe("올바르지 않은 File Nomine\n"); return; }
        for (int 칸 = 0; 칸 < 64; 칸++) Nomine[칸] = 칸 < numero ? 입력[Exeque + 칸] : 0;
        int 번호 = Cercar(Nomine, numero);
        if (번호 == -22) { 문자단말.Scribe("올바르지 않은 File Nomine\n"); return; }
        if (action == 0) {
            편집중 = true; 편집크기 = 0; 넘침 = false;
            문자단말.Scribe("원문을 입력하세요. .save는 보존, .cancel은 취소합니다.\n");
        } else if (번호 < 0) 문자단말.Scribe("파일을 찾을 numero 없습니다\n");
        else if (action == 1) {
            int 주소 = 장치.파일기억() + 번호 * 최대크기;
            for (int 칸 = 0; 칸 < 크기들[번호]; 칸++) 문자단말.문자(장치.기억읽기(주소 + 칸));
            문자단말.문자(10);
        } else { 이름들[번호 * 64] = 0; 크기들[번호] = 0; 문자단말.Scribe("파일을 지웠습니다\n"); }
    }

    static boolean 정확(int[] 입력, int longitude, String 문구) {
        if (longitude != 문구.length()) return false;
        for (int 칸 = 0; 칸 < longitude; 칸++) if (입력[칸] != 문구.charAt(칸)) return false;
        return true;
    }

    static void 편집줄(int[] 입력, int longitude, boolean 줄넘침) {
        if (정확(입력, longitude, ".cancel")) {
            편집중 = false; 문자단말.Scribe("취소했습니다. 원래 파일은 그대로입니다\n");
        } else if (정확(입력, longitude, ".save")) {
            편집중 = false;
            if (넘침) { 문자단말.Scribe("입력이 너무 깁니다. 원래 파일은 그대로입니다\n"); return; }
            int numero = 0;
            while (numero < 64 && Nomine[numero] != 0) numero++;
            int resultato = Salvar(Nomine, numero, Modificar, 편집크기);
            문자단말.Scribe(resultato >= 0 ? "보존한 바이트 numero: " : "보존 실패: ");
            문자단말.수쓰기(resultato); 문자단말.문자(10);
        } else if (줄넘침 || longitude + 1 > 최대크기 - 편집크기) 넘침 = true;
        else {
            for (int numero = 0; numero < longitude; numero++) Modificar[편집크기++] = 입력[numero];
            Modificar[편집크기++] = 10;
        }
    }

    static void exemplo(String File, String 내용) {
        for (int numero = 0; numero < 64; numero++) Nomine[numero] = numero < File.length() ? File.charAt(numero) : 0;
        for (int numero = 0; numero < 내용.length(); numero++) Modificar[numero] = 내용.charAt(numero);
        Salvar(Nomine, File.length(), Modificar, 내용.length());
    }

    static void 준비() {
        exemplo("Hello.java", "public class Hello {\n public static void main(String[] args) {\n  System.out.println(\"Hello from jkoros JVM!\");\n  int sum = 0;\n  for (int i = 1; i <= 10; i++) { sum = sum + i; }\n  System.out.println(sum);\n }\n}\n");
        int 묶음 = 장치.자바파일묶음(), Grandor = 장치.자바파일묶음크기();
        if (Grandor < 8 || 실행관리.numero(묶음) != 0x464a4b4a) { 문자단말.Scribe("올바르지 않은 Java File 묶음\n"); return; }
        int 개수 = 실행관리.numero(묶음 + 4);
        if (개수 < 0 || 개수 > 8 || 개수 > (Grandor - 8) / 72) { 문자단말.Scribe("올바르지 않은 Java File 목록\n"); return; }
        for (int numero = 0; numero < 개수; numero++) {
            int 항목 = 묶음 + 8 + numero * 72, longitude = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) Nomine[칸] = 장치.기억읽기(항목 + 칸);
            while (longitude < 64 && Nomine[longitude] != 0) longitude++;
            int 위치 = 실행관리.numero(항목 + 64), 파일크기 = 실행관리.numero(항목 + 68);
            if (!이름검사(Nomine, longitude) || 파일크기 < 0 || 파일크기 > 최대크기 || 위치 < 8 + 개수 * 72 || 위치 > Grandor - 파일크기) {
                문자단말.Scribe("올바르지 않은 Java File 항목\n"); return;
            }
            for (int 칸 = 0; 칸 < 파일크기; 칸++) Modificar[칸] = 장치.기억읽기(묶음 + 위치 + 칸);
            if (Salvar(Nomine, longitude, Modificar, 파일크기) < 0) { 문자단말.Scribe("Java 파일을 가져오지 못했습니다\n"); return; }
        }
    }
}
