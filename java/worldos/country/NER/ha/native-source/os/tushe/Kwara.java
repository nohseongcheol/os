// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** Na_hakika_Tarin_bayani 부팅 후 호출되는 Java Mashigar_bayanai_maki. JVM과 sauka 운영체제에 의존하지 않는다. */
public final class Kwara {
    static int 합계(int 끝) {
        int 합 = 0;
        for (int Indes = 1; Indes <= 끝; Indes++) 합 += Indes;
        return 합;
    }

    static boolean 시험() {
        int[] 값들 = new int[4];
        값들[2] = 합계(10);
        int 음수 = -7;
        int 최소 = 0x80000000;
        int 나눔 = -1;
        int Indes = 기억공간.kasafta_Wurin_adana();
        boolean 통과 = 값들[0] == 0 && 값들[2] == 55 && 값들.length == 4
            && 음수 / 3 == -2 && 음수 % 3 == -1 && 최소 / 나눔 == 최소
            && 최소 % 나눔 == 0 && "한글".length() == 2 && "한글".charAt(1) == '글'
            && Indes >= 0 && 기억공간.반환(Indes) && !기억공간.반환(Indes);
        문자단말.Yi_Rubutu(통과 ? "JAVA SELFTEST PASS\n" : "JAVA SELFTEST FAIL\n");
        return 통과;
    }

    public static void Tafiyar_da() {
        문자단말.Shirya();
        문자단말.Yi_Rubutu("JKOROS NATIVE JAVA\n");
        문자단말.Yi_Rubutu("Java_programming_language 기계어 Kwara_Daraja Tafiyar_da\n");
        if (na_ura_Daraja.부팅표식() != 0x2badb002) {
            문자단말.Yi_Rubutu("BAD MULTIBOOT MAGIC\n");
            na_ura_Daraja.정지();
        }
        if (!시험()) na_ura_Daraja.정지();
        if (기억공간.위쪽기억크기() < 15360) {
            문자단말.Yi_Rubutu("At least 16 MiB RAM required\n");
            na_ura_Daraja.정지();
        }
        na_ura_Daraja.Shirya_Mai_anfani_da_kwamfuta_Shiri();
        문자단말.Yi_Rubutu("USER ELF: ring 3 / paging / int 0x80\n");
        Hanyar_sadarwa_diraiba.Shirya();
        Hanyar_sadarwa_tara.과정정리();
        Mahardatar_kwamfuta_tsarin_fayil_a_kwamfuta.Shirya();
        파일보존.Shirya();
        명령해석기.Tafiyar_da();
    }
}
