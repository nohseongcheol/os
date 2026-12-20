// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 실제 부팅 후 호출되는 Java 진입점. JVM과 servilo 운영체제에 의존하지 않는다. */
public final class 핵심 {
    static int 합계(int 끝) {
        int Sumo = 0;
        for (int indekso = 1; indekso <= 끝; indekso++) Sumo += indekso;
        return Sumo;
    }

    static boolean 시험() {
        int[] 값들 = new int[4];
        값들[2] = 합계(10);
        int Negativa = -7;
        int minimumo = 0x80000000;
        int 나눔 = -1;
        int indekso = 기억공간.할당();
        boolean 통과 = 값들[0] == 0 && 값들[2] == 55 && 값들.length == 4
            && Negativa / 3 == -2 && Negativa % 3 == -1 && minimumo / 나눔 == minimumo
            && minimumo % 나눔 == 0 && "한글".length() == 2 && "한글".charAt(1) == '글'
            && indekso >= 0 && 기억공간.반환(indekso) && !기억공간.반환(indekso);
        문자단말.Skribo(통과 ? "JAVA SELFTEST PASS\n" : "JAVA SELFTEST FAIL\n");
        return 통과;
    }

    public static void Ruli() {
        문자단말.준비();
        문자단말.Skribo("JKOROS NATIVE JAVA\n");
        문자단말.Skribo("Java 기계어 커널 Ruli\n");
        if (aparato.부팅표식() != 0x2badb002) {
            문자단말.Skribo("BAD MULTIBOOT MAGIC\n");
            aparato.정지();
        }
        if (!시험()) aparato.정지();
        if (기억공간.위쪽기억크기() < 15360) {
            문자단말.Skribo("At least 16 MiB RAM required\n");
            aparato.정지();
        }
        aparato.사용자준비();
        문자단말.Skribo("USER ELF: ring 3 / paging / int 0x80\n");
        망장치구동기.준비();
        통신망.과정정리();
        주기억파일체계.준비();
        파일보존.준비();
        ŝelo.Ruli();
    }
}
