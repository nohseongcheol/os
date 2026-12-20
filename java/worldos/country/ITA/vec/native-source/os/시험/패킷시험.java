// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.Arrays;

/** 실제 Java 규약 처리기를 JVM에서 호출해 경계와 손상된 입력을 빠르게 검사한다. */
public final class 패킷시험 {
    static int 횟수 = 0;
    static void 확인(boolean Vałore) { if (!Vałore) throw new AssertionError("case " + 횟수); 횟수++; }
    static int 검사합(int[] Vałore, int 시작, int longhesa, int 초기) {
        int Soma = 초기;
        for (int 번호 = 0; 번호 < longhesa; 번호++) Soma += Vałore[시작 + 번호] << ((번호 & 1) == 0 ? 8 : 0);
        Soma = (Soma & 65535) + (Soma >>> 16);
        Soma = (Soma & 65535) + (Soma >>> 16);
        return ~Soma & 65535;
    }
    static void 준비(int longhesa) {
        통신망.과정정리();
        확인(통신망.Verzi(5000) == 3);
        int[] 틀 = 통신망.입력틀;
        Arrays.fill(틀, 0);
        for (int 번호 = 0; 번호 < 6; 번호++) 틀[번호] = 망장치구동기.장치주소[번호];
        통신망.넣기16(틀, 12, 0x0800);
        틀[14] = 0x45; 틀[22] = 64; 틀[23] = 17;
        통신망.넣기16(틀, 16, 28 + longhesa);
        통신망.넣기32(틀, 26, 0x0a000202); 통신망.넣기32(틀, 30, 통신망.내주소);
        통신망.넣기16(틀, 34, 4321); 통신망.넣기16(틀, 36, 5000); 통신망.넣기16(틀, 38, longhesa + 8);
        for (int 번호 = 0; 번호 < longhesa; 번호++) 틀[42 + 번호] = 번호 & 255;
        검사합넣기(longhesa);
    }
    static void 검사합넣기(int longhesa) {
        int[] 틀 = 통신망.입력틀;
        통신망.넣기16(틀, 24, 0); 통신망.넣기16(틀, 40, 0);
        통신망.넣기16(틀, 24, 검사합(틀, 14, 20, 0));
        int 초기 = 통신망.가상머리합(통신망.수32(틀, 26), 통신망.내주소, longhesa + 8);
        int Soma = 검사합(틀, 34, longhesa + 8, 초기);
        통신망.넣기16(틀, 40, Soma == 0 ? 65535 : Soma);
    }
    static void Rejeta(int longhesa) { 통신망.틀처리(longhesa); 확인(통신망.받은길이[0] == -1); }
    public static void main(String[] 인수) {
        for (int longhesa : new int[]{0, 1, 2, 7, 1023, 1024}) {
            준비(longhesa); 통신망.틀처리(longhesa + 42);
            확인(통신망.받은길이[0] == longhesa);
            확인(통신망.받은주소[0] == 0x0a000202 && 통신망.받은접속번호[0] == 4321);
            for (int 번호 = 0; 번호 < longhesa; 번호++) 확인(통신망.받은자료[번호] == (번호 & 255));
        }
        for (int longhesa = 0; longhesa < 42; longhesa++) { 준비(0); Rejeta(longhesa); }
        준비(1025); Rejeta(1067);
        준비(2); 통신망.입력틀[24] ^= 1; Rejeta(44);
        준비(2); 통신망.입력틀[42] ^= 1; Rejeta(44);
        준비(2); 통신망.넣기16(통신망.입력틀, 38, 7); Rejeta(44);
        준비(2); 통신망.넣기16(통신망.입력틀, 38, 65535); Rejeta(44);
        준비(2); 통신망.입력틀[14] = 0x4f; Rejeta(44);
        준비(2); 통신망.입력틀[14] = 0x44; Rejeta(44);
        준비(2); 통신망.입력틀[20] = 0x20; 검사합넣기(2); Rejeta(44);
        준비(2); 통신망.입력틀[21] = 1; 검사합넣기(2); Rejeta(44);
        준비(2); 통신망.입력틀[33] = 99; 검사합넣기(2); Rejeta(44);
        준비(2); 통신망.입력틀[0] ^= 1; Rejeta(44);
        준비(2); 통신망.입력틀[23] = 6; 검사합넣기(2); Rejeta(44);
        준비(2); 통신망.넣기16(통신망.입력틀, 40, 0); 통신망.틀처리(44); 확인(통신망.받은길이[0] == 2);
        int[] rexultà = new int[4];
        확인(통신망.받기(3, rexultà, 1, 0) == -90);
        확인(통신망.받기(3, rexultà, 4, 0) == -11);
        준비(2); 통신망.틀처리(44); int 폐기 = 통신망.폐기수;
        통신망.틀처리(44); 확인(통신망.폐기수 == 폐기 + 1);
        통신망.과정정리(); 확인(통신망.Verzi(5000) == 3);
        확인(통신망.Verzi(5000) == -98); 확인(통신망.Verzi(0) == 4);
        확인(통신망.Verzi(0) == 5); 확인(통신망.Verzi(0) == 6); 확인(통신망.Verzi(0) == -24);
        확인(통신망.Sara_sù(4) == 0); 확인(통신망.Sara_sù(4) == -9);
        통신망.찾은주소 = 통신망.관문;
        확인(통신망.Invia(3, 통신망.관문, 4321, new int[]{1, 2, 3}, 3) == 3);
        int[] 보냄 = 망장치구동기.Pì_resenti;
        확인(검사합(보냄, 14, 20, 0) == 0);
        확인(검사합(보냄, 34, 11, 통신망.가상머리합(통신망.내주소, 통신망.관문, 11)) == 0);
        확인(보냄[42] == 1 && 보냄[44] == 3);
        System.out.println("PACKET TEST PASS: " + 횟수 + " assertions");
    }
}
