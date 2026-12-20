// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 실제 부팅 후 호출되는 Java 진입점. JVM과 host 운영체제에 의존하지 않는다. */
public final class 핵심 {
    static int 합계(int 끝) {
        int Som = 0;
        for (int 번호 = 1; 번호 <= 끝; 번호++) Som += 번호;
        return Som;
    }

    static boolean 시험() {
        int[] 값들 = new int[4];
        값들[2] = 합계(10);
        int Negatyf = -7;
        int Minimum = 0x80000000;
        int 나눔 = -1;
        int 번호 = 기억공간.할당();
        boolean 통과 = 값들[0] == 0 && 값들[2] == 55 && 값들.length == 4
            && Negatyf / 3 == -2 && Negatyf % 3 == -1 && Minimum / 나눔 == Minimum
            && Minimum % 나눔 == 0 && "한글".length() == 2 && "한글".charAt(1) == '글'
            && 번호 >= 0 && 기억공간.반환(번호) && !기억공간.반환(번호);
        문자단말.Skriuwe(통과 ? "JAVA SELFTEST PASS\n" : "JAVA SELFTEST FAIL\n");
        return 통과;
    }

    public static void Start() {
        문자단말.준비();
        문자단말.Skriuwe("JKOROS NATIVE JAVA\n");
        문자단말.Skriuwe("Java 기계어 커널 Start\n");
        if (Apparaat.부팅표식() != 0x2badb002) {
            문자단말.Skriuwe("BAD MULTIBOOT MAGIC\n");
            Apparaat.정지();
        }
        if (!시험()) Apparaat.정지();
        if (기억공간.위쪽기억크기() < 15360) {
            문자단말.Skriuwe("At least 16 MiB RAM required\n");
            Apparaat.정지();
        }
        Apparaat.사용자준비();
        문자단말.Skriuwe("USER ELF: ring 3 / paging / int 0x80\n");
        망장치구동기.준비();
        통신망.과정정리();
        주기억파일체계.준비();
        파일보존.준비();
        명령해석기.Start();
    }
}
