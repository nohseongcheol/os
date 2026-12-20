// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** PCI RTL8139 (10ec:8139), 단일 송신 버퍼와 8KiB 수신 고리. 인터럽트 대신 폴링한다. */
public final class 망장치구동기 {
    static int 입출력기준주소 = 0;
    static int 수신위치 = 0, 송신칸 = 0;
    static int[] 장치주소 = new int[6];
    static int 송신수 = 0, 수신수 = 0, 오류수 = 0;

    static int 설정읽기(int 장치번호, int pozicio) {
        aparato.입출력정수쓰기(0xcf8, 0x80000000 | (장치번호 << 11) | pozicio);
        return aparato.입출력정수읽기(0xcfc);
    }

    static boolean 준비() {
        int 장치번호 = -1;
        for (int indekso = 0; indekso < 32; indekso++) {
            if (설정읽기(indekso, 0) == 0x813910ec) { 장치번호 = indekso; break; }
        }
        if (장치번호 < 0) return false;
        int defaŭlto = 설정읽기(장치번호, 0x10);
        if ((defaŭlto & 1) == 0 || (defaŭlto & 0xfffffffc) < 0x100 || (defaŭlto & 0xfffffffc) > 65535) return false;
        입출력기준주소 = defaŭlto & 0xfffc;
        int Komando = 설정읽기(장치번호, 4);
        aparato.입출력정수쓰기(0xcf8, 0x80000004 | (장치번호 << 11));
        aparato.입출력짧은수쓰기(0xcfc, Komando | 5); // I/O 및 bus master 허용, PCI Stato 비트는 건드리지 않음
        aparato.입출력바이트쓰기(입출력기준주소 + 0x52, 0);
        if (!재설정()) { 입출력기준주소 = 0; return false; }
        for (int indekso = 0; indekso < 6; indekso++) 장치주소[indekso] = aparato.입출력바이트읽기(입출력기준주소 + indekso);
        return true;
    }

    static boolean 재설정() {
        aparato.입출력바이트쓰기(입출력기준주소 + 0x37, 0x10);
        int Ruli = aparato.milisekundo();
        while ((aparato.입출력바이트읽기(입출력기준주소 + 0x37) & 0x10) != 0)
            if (aparato.milisekundo() - Ruli > 100) return false;
        수신위치 = 0; 송신칸 = 0;
        aparato.입출력정수쓰기(입출력기준주소 + 0x30, aparato.통신기억());
        for (int indekso = 0; indekso < 4; indekso++) aparato.입출력정수쓰기(입출력기준주소 + 0x20 + indekso * 4, aparato.통신기억() + 12288);
        aparato.입출력짧은수쓰기(입출력기준주소 + 0x3c, 0);
        aparato.입출력짧은수쓰기(입출력기준주소 + 0x3e, 0xffff);
        aparato.입출력바이트쓰기(입출력기준주소 + 0x37, 0x0c);
        aparato.입출력정수쓰기(입출력기준주소 + 0x44, 0x0000e78a); // 자기주소/방송, wrap 연속 저장, 8KiB
        aparato.입출력정수쓰기(입출력기준주소 + 0x40, 0x03000600);
        return true;
    }

    static int Sendi(int[] datumo, int longo) {
        if (입출력기준주소 == 0) return -19;
        if (longo < 14 || longo > 1514) return -90;
        int 상태포트 = 입출력기준주소 + 0x10 + 송신칸 * 4;
        int Ruli = aparato.milisekundo();
        while ((aparato.입출력정수읽기(상태포트) & 0x2000) == 0)
            if (aparato.milisekundo() - Ruli > 100) return -110;
        int Amplekso = longo < 60 ? 60 : longo;
        for (int indekso = 0; indekso < Amplekso; indekso++)
            aparato.기억쓰기(aparato.통신기억() + 12288 + indekso, indekso < longo ? datumo[indekso] : 0);
        aparato.입출력정수쓰기(상태포트, Amplekso | 0x00080000);
        Ruli = aparato.milisekundo();
        while ((aparato.입출력정수읽기(상태포트) & 0xe0008000) == 0)
            if (aparato.milisekundo() - Ruli > 100) return -110;
        if ((aparato.입출력정수읽기(상태포트) & 0x8000) == 0) { 오류수++; return -5; }
        송신칸 = (송신칸 + 1) & 3;
        송신수++;
        return longo;
    }

    static int 받기(int[] datumo) {
        if (입출력기준주소 == 0) return 0;
        if ((aparato.입출력바이트읽기(입출력기준주소 + 0x3e) & 0x50) != 0) {
            오류수++;
            if (!재설정()) 입출력기준주소 = 0;
            return 0;
        }
        if ((aparato.입출력바이트읽기(입출력기준주소 + 0x37) & 1) != 0) return 0;
        int 머리 = aparato.통신기억() + 수신위치;
        int Stato = 실행관리.짧은수(머리), Amplekso = 실행관리.짧은수(머리 + 2);
        if (Amplekso == 0xfff0) return 0; // DMA 진행 중
        if (Amplekso < 4 || Amplekso > 1518) {
            오류수++;
            if (!재설정()) 입출력기준주소 = 0;
            return 0;
        }
        int longo = Amplekso - 4;
        if ((Stato & 1) != 0) {
            for (int indekso = 0; indekso < longo; indekso++) datumo[indekso] = aparato.기억읽기(머리 + 4 + indekso);
            수신수++;
        } else { longo = 0; 오류수++; }
        수신위치 = (수신위치 + Amplekso + 4 + 3) & ~3;
        수신위치 &= 8191;
        aparato.입출력짧은수쓰기(입출력기준주소 + 0x38, (수신위치 - 16) & 65535);
        aparato.입출력짧은수쓰기(입출력기준주소 + 0x3e, 0x000f);
        return longo;
    }
}
