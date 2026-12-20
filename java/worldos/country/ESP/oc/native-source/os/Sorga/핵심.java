// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 실제 부팅 후 호출되는 Java 진입점. JVM과 òste 운영체제에 의존하지 않는다. */
public final class 핵심 {
    static int 합계(int 끝) {
        int Soma = 0;
        for (int 번호 = 1; 번호 <= 끝; 번호++) Soma += 번호;
        return Soma;
    }

    static boolean 시험() {
        int[] 값들 = new int[4];
        값들[2] = 합계(10);
        int Negatiu = -7;
        int Minimum = 0x80000000;
        int 나눔 = -1;
        int 번호 = 기억공간.할당();
        boolean 통과 = 값들[0] == 0 && 값들[2] == 55 && 값들.length == 4
            && Negatiu / 3 == -2 && Negatiu % 3 == -1 && Minimum / 나눔 == Minimum
            && Minimum % 나눔 == 0 && "한글".length() == 2 && "한글".charAt(1) == '글'
            && 번호 >= 0 && 기억공간.반환(번호) && !기억공간.반환(번호);
        문자단말.Escritura(통과 ? "JAVA SELFTEST PASS\n" : "JAVA SELFTEST FAIL\n");
        return 통과;
    }

    public static void Executar_2() {
        문자단말.준비();
        문자단말.Escritura("JKOROS NATIVE JAVA\n");
        문자단말.Escritura("Java 기계어 커널 Executar_2\n");
        if (Aparelh.부팅표식() != 0x2badb002) {
            문자단말.Escritura("BAD MULTIBOOT MAGIC\n");
            Aparelh.정지();
        }
        if (!시험()) Aparelh.정지();
        if (기억공간.위쪽기억크기() < 15360) {
            문자단말.Escritura("At least 16 MiB RAM required\n");
            Aparelh.정지();
        }
        Aparelh.사용자준비();
        문자단말.Escritura("USER ELF: ring 3 / paging / int 0x80\n");
        망장치구동기.준비();
        통신망.과정정리();
        주기억파일체계.준비();
        파일보존.준비();
        명령해석기.Executar_2();
    }
}
