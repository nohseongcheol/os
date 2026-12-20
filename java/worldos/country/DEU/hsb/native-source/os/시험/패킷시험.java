// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.util.Arrays;

/** 실제 Java 규약 처리기를 JVM에서 호출해 경계와 손상된 입력을 빠르게 검사한다. */
public final class 패킷시험 {
    static int 횟수 = 0;
    static void 확인(boolean Hódnota) { if (!Hódnota) throw new AssertionError("case " + 횟수); 횟수++; }
    static int 검사합(int[] Hódnota, int 시작, int dołhota, int 초기) {
        int Suma = 초기;
        for (int 번호 = 0; 번호 < dołhota; 번호++) Suma += Hódnota[시작 + 번호] << ((번호 & 1) == 0 ? 8 : 0);
        Suma = (Suma & 65535) + (Suma >>> 16);
        Suma = (Suma & 65535) + (Suma >>> 16);
        return ~Suma & 65535;
    }
    static void 준비(int dołhota) {
        통신망.과정정리();
        확인(통신망.Wočinić(5000) == 3);
        int[] 틀 = 통신망.입력틀;
        Arrays.fill(틀, 0);
        for (int 번호 = 0; 번호 < 6; 번호++) 틀[번호] = 망장치구동기.장치주소[번호];
        통신망.넣기16(틀, 12, 0x0800);
        틀[14] = 0x45; 틀[22] = 64; 틀[23] = 17;
        통신망.넣기16(틀, 16, 28 + dołhota);
        통신망.넣기32(틀, 26, 0x0a000202); 통신망.넣기32(틀, 30, 통신망.내주소);
        통신망.넣기16(틀, 34, 4321); 통신망.넣기16(틀, 36, 5000); 통신망.넣기16(틀, 38, dołhota + 8);
        for (int 번호 = 0; 번호 < dołhota; 번호++) 틀[42 + 번호] = 번호 & 255;
        검사합넣기(dołhota);
    }
    static void 검사합넣기(int dołhota) {
        int[] 틀 = 통신망.입력틀;
        통신망.넣기16(틀, 24, 0); 통신망.넣기16(틀, 40, 0);
        통신망.넣기16(틀, 24, 검사합(틀, 14, 20, 0));
        int 초기 = 통신망.가상머리합(통신망.수32(틀, 26), 통신망.내주소, dołhota + 8);
        int Suma = 검사합(틀, 34, dołhota + 8, 초기);
        통신망.넣기16(틀, 40, Suma == 0 ? 65535 : Suma);
    }
    static void Wotpokazać(int dołhota) { 통신망.틀처리(dołhota); 확인(통신망.받은길이[0] == -1); }
    public static void main(String[] 인수) {
        for (int dołhota : new int[]{0, 1, 2, 7, 1023, 1024}) {
            준비(dołhota); 통신망.틀처리(dołhota + 42);
            확인(통신망.받은길이[0] == dołhota);
            확인(통신망.받은주소[0] == 0x0a000202 && 통신망.받은접속번호[0] == 4321);
            for (int 번호 = 0; 번호 < dołhota; 번호++) 확인(통신망.받은자료[번호] == (번호 & 255));
        }
        for (int dołhota = 0; dołhota < 42; dołhota++) { 준비(0); Wotpokazać(dołhota); }
        준비(1025); Wotpokazać(1067);
        준비(2); 통신망.입력틀[24] ^= 1; Wotpokazać(44);
        준비(2); 통신망.입력틀[42] ^= 1; Wotpokazać(44);
        준비(2); 통신망.넣기16(통신망.입력틀, 38, 7); Wotpokazać(44);
        준비(2); 통신망.넣기16(통신망.입력틀, 38, 65535); Wotpokazać(44);
        준비(2); 통신망.입력틀[14] = 0x4f; Wotpokazać(44);
        준비(2); 통신망.입력틀[14] = 0x44; Wotpokazać(44);
        준비(2); 통신망.입력틀[20] = 0x20; 검사합넣기(2); Wotpokazać(44);
        준비(2); 통신망.입력틀[21] = 1; 검사합넣기(2); Wotpokazać(44);
        준비(2); 통신망.입력틀[33] = 99; 검사합넣기(2); Wotpokazać(44);
        준비(2); 통신망.입력틀[0] ^= 1; Wotpokazać(44);
        준비(2); 통신망.입력틀[23] = 6; 검사합넣기(2); Wotpokazać(44);
        준비(2); 통신망.넣기16(통신망.입력틀, 40, 0); 통신망.틀처리(44); 확인(통신망.받은길이[0] == 2);
        int[] Wuslědk = new int[4];
        확인(통신망.받기(3, Wuslědk, 1, 0) == -90);
        확인(통신망.받기(3, Wuslědk, 4, 0) == -11);
        준비(2); 통신망.틀처리(44); int 폐기 = 통신망.폐기수;
        통신망.틀처리(44); 확인(통신망.폐기수 == 폐기 + 1);
        통신망.과정정리(); 확인(통신망.Wočinić(5000) == 3);
        확인(통신망.Wočinić(5000) == -98); 확인(통신망.Wočinić(0) == 4);
        확인(통신망.Wočinić(0) == 5); 확인(통신망.Wočinić(0) == 6); 확인(통신망.Wočinić(0) == -24);
        확인(통신망.Začinić(4) == 0); 확인(통신망.Začinić(4) == -9);
        통신망.찾은주소 = 통신망.관문;
        확인(통신망.Pósłać(3, 통신망.관문, 4321, new int[]{1, 2, 3}, 3) == 3);
        int[] 보냄 = 망장치구동기.Najnowše;
        확인(검사합(보냄, 14, 20, 0) == 0);
        확인(검사합(보냄, 34, 11, 통신망.가상머리합(통신망.내주소, 통신망.관문, 11)) == 0);
        확인(보냄[42] == 1 && 보냄[44] == 3);
        System.out.println("PACKET TEST PASS: " + 횟수 + " assertions");
    }
}
