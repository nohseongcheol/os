// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** RAM Fichièr 64개, 파일당 16384바이트, 서술자 16개. 모든 자료/정책은 Java에 있다.
 * 호출 도중 양보하지 않으므로 현재의 단일 코어 협력식 작업 사이에서 원자적이다.
 * 디스크 저장이나 POSIX 전체 구현을 뜻하지 않는다. Negatiu 반환은 ERROR 번호다.
 */
public final class 기억파일 {
    static final int 파일수 = 64;
    static int[] Nom = new int[파일수 * 64];
    static int[] 이름길이 = new int[파일수];
    // Pack four bytes in each Java int, preserving the old content heap budget.
    static int[] Contengut = new int[파일수 * 4096];
    static int[] longor = new int[파일수];
    static int[] 참조수 = new int[파일수];
    static int[] 사용 = new int[16];
    static int[] Cibla = new int[16];
    static int[] Posicion = new int[16];
    static int[] 방식 = new int[16];
    static int[] CAMIN = new int[64];
    static int 경로길이;

    public static int 파일한도() { return 파일수; }
    static int 자료읽기(int Fichièr, int 자리) { return (Contengut[Fichièr * 4096 + 자리 / 4] >>> ((자리 & 3) * 8)) & 255; }
    static void 자료쓰기(int Fichièr, int 자리, int Valor) {
        int 칸 = Fichièr * 4096 + 자리 / 4, Desplaçar = (자리 & 3) * 8;
        Contengut[칸] = (Contengut[칸] & ~(255 << Desplaçar)) | ((Valor & 255) << Desplaçar);
    }

    public static int 경로시작(int Talha) {
        경로길이 = 0;
        if (Talha < 1 || Talha > 63) return -36;
        경로길이 = Talha;
        for (int 반복자리 = 0; 반복자리 < Talha; 반복자리++) CAMIN[반복자리] = 0;
        return 0;
    }
    public static int 경로바이트(int 번호, int Valor) {
        if (번호 < 0 || 번호 >= 경로길이 || Valor < 1 || Valor > 255) return -22;
        CAMIN[번호] = Valor; return 0;
    }
    static int 찾기() {
        for (int 파일번호 = 0; 파일번호 < 파일수; 파일번호++) if (이름길이[파일번호] > 0 && 이름길이[파일번호] == 정규길이 && Prefix(Nom, 파일번호 * 64, 이름길이[파일번호], 정규, 정규길이)) return 파일번호;
        return -1;
    }
    public static int Dobrir(int Marcadors) {
        if (경로길이 == 0 || (Marcadors & ~0x6c3) != 0 || (Marcadors & 3) == 3) return -22;
        for (int 반복자리 = 0; 반복자리 < 경로길이; 반복자리++) if (CAMIN[반복자리] == 0) return -22;
        if ((Marcadors & 0x200) != 0 && (Marcadors & 3) == 0) return -22;
        int resultat = 정규화(); if (resultat < 0) return resultat;
        if (폴더찾기(정규길이) >= 0) return -21;
        resultat = 부모확인(); if (resultat < 0) return resultat;
        int Fichièr = 찾기();
        if (Fichièr >= 0 && (Marcadors & 0xc0) == 0xc0) return -17;
        if (Fichièr < 0 && (Marcadors & 0x40) == 0) return -2;
        int 서술자 = -1;
        for (int 반복자리 = 0; 반복자리 < 16; 반복자리++) if (사용[반복자리] == 0) { 서술자 = 반복자리; break; }
        if (서술자 < 0) return -24;
        if (Fichièr < 0) {
            for (int 반복자리 = 0; 반복자리 < 파일수; 반복자리++) if (이름길이[반복자리] == 0 && 참조수[반복자리] == 0) { Fichièr = 반복자리; break; }
            if (Fichièr < 0) return -28;
            이름길이[Fichièr] = 정규길이;
            for (int 반복자리 = 0; 반복자리 < 정규길이; 반복자리++) Nom[Fichièr * 64 + 반복자리] = 정규[반복자리];
            longor[Fichièr] = 0;
        }
        if ((Marcadors & 0x200) != 0) longor[Fichièr] = 0;
        사용[서술자] = 1; Cibla[서술자] = Fichièr; Posicion[서술자] = 0; 방식[서술자] = Marcadors;
        참조수[Fichièr]++;
        return 서술자 + 3;
    }
    static int 확인(int 서술자) {
        return 서술자 >= 3 && 서술자 < 19 && 사용[서술자 - 3] != 0 ? 서술자 - 3 : -1;
    }
    public static int Lectura(int 서술자) {
        int 칸 = 확인(서술자);
        if (칸 < 0 || (방식[칸] & 3) == 1) return -9;
        int Fichièr = Cibla[칸];
        if (Posicion[칸] >= longor[Fichièr]) return 256; // EOF와 실제 0x00..0xff 구별
        return 자료읽기(Fichièr, Posicion[칸]++);
    }
    public static int Escritura(int 서술자, int Valor) {
        int 칸 = 확인(서술자);
        if (칸 < 0 || (방식[칸] & 3) == 0) return -9;
        int Fichièr = Cibla[칸];
        if ((방식[칸] & 0x400) != 0) Posicion[칸] = longor[Fichièr];
        if (Posicion[칸] >= 16384) return -28;
        while (longor[Fichièr] < Posicion[칸]) 자료쓰기(Fichièr, longor[Fichièr]++, 0);
        자료쓰기(Fichièr, Posicion[칸]++, Valor);
        if (longor[Fichièr] < Posicion[칸]) longor[Fichièr] = Posicion[칸];
        return 1;
    }
    public static int 옮기기(int 서술자, int distància, int 기준) {
        int 칸 = 확인(서술자);
        if (칸 < 0) return -9;
        if (기준 < 0 || 기준 > 2 || distància < -16384 || distància > 16384) return -22;
        int 새위치 = distància + (기준 == 0 ? 0 : 기준 == 1 ? Posicion[칸] : longor[Cibla[칸]]);
        if (새위치 < 0 || 새위치 > 16384) return -22;
        Posicion[칸] = 새위치; return 새위치;
    }
    public static int Tampar(int 서술자) {
        int 칸 = 확인(서술자);
        if (칸 < 0) return -9;
        참조수[Cibla[칸]]--; 사용[칸] = 0; return 0;
    }
    public static int Talha(int 서술자) {
        int 칸 = 확인(서술자); return 칸 < 0 ? -9 : longor[Cibla[칸]];
    }
    public static int 길이정하기(int 서술자, int Talha) {
        int 칸 = 확인(서술자);
        if (칸 < 0 || (방식[칸] & 3) == 0) return -9;
        if (Talha < 0 || Talha > 16384) return -22;
        int Fichièr = Cibla[칸];
        while (longor[Fichièr] < Talha) 자료쓰기(Fichièr, longor[Fichièr]++, 0);
        longor[Fichièr] = Talha; return 0;
    }
    public static int 지우기() {
        if (경로길이 == 0) return -22;
        int resultat = 정규화(); if (resultat < 0) return resultat;
        if (폴더찾기(정규길이) >= 0) return -21;
        resultat = 부모확인(); if (resultat < 0) return resultat;
        int Fichièr = 찾기();
        if (Fichièr < 0) return -2;
        이름길이[Fichièr] = 0; return 0; // 열려 있는 파일은 마지막 close까지 유지
    }
    static void Lista() {
        경로시작(1); 경로바이트(0, '.'); 경로목록();
    }
    public static int 공개이름길이(int 번호) {
        if (번호 < 0 || 번호 >= 파일수 || 이름길이[번호] == 0) return 0;
        for (int 반복자리 = 0; 반복자리 < 이름길이[번호]; 반복자리++) if (Nom[번호 * 64 + 반복자리] == '/') return 0;
        return 이름길이[번호];
    }
    public static int 공개이름바이트(int 번호, int 자리) {
        return 번호 >= 0 && 번호 < 파일수 && 자리 >= 0 && 자리 < 이름길이[번호] ? Nom[번호 * 64 + 자리] : -22;
    }
    public static int 공개파일크기(int 번호) { return 번호 >= 0 && 번호 < 파일수 ? longor[번호] : -22; }
    static int[] 정규 = new int[64], 현재 = new int[64], 폴더이름 = new int[16 * 64], 폴더길이 = new int[16];
    static int 정규길이, 현재길이;
    static boolean Prefix(int[] 이름들, int Executar_2, int 길, int[] 앞, int 앞길) {
        if (길 < 앞길) return false;
        for (int 반복자리 = 0; 반복자리 < 앞길; 반복자리++) if (이름들[Executar_2 + 반복자리] != 앞[반복자리]) return false;
        return true;
    }
    static int 정규화() {
        if (경로길이 == 0) return -22;
        정규길이 = CAMIN[0] == '/' ? 0 : 현재길이;
        for (int 반복자리 = 0; 반복자리 < 정규길이; 반복자리++) 정규[반복자리] = 현재[반복자리];
        int 읽는자리 = 0;
        while (읽는자리 < 경로길이) {
            while (읽는자리 < 경로길이 && CAMIN[읽는자리] == '/') 읽는자리++;
            int 시작자리 = 읽는자리; while (읽는자리 < 경로길이 && CAMIN[읽는자리] != '/') { if (CAMIN[읽는자리] == 0) return -22; 읽는자리++; }
            int 항목수 = 읽는자리 - 시작자리; if (항목수 == 0 || 항목수 == 1 && CAMIN[시작자리] == '.') continue;
            if (항목수 == 2 && CAMIN[시작자리] == '.' && CAMIN[시작자리 + 1] == '.') {
                while (정규길이 > 0 && 정규[정규길이 - 1] != '/') 정규길이--;
                if (정규길이 > 0) 정규길이--;
                continue;
            }
            if (정규길이 + 항목수 + (정규길이 == 0 ? 0 : 1) > 63) return -36;
            if (정규길이 > 0) 정규[정규길이++] = '/';
            for (int 반복자리 = 시작자리; 반복자리 < 읽는자리; 반복자리++) 정규[정규길이++] = CAMIN[반복자리];
        }
        return 0;
    }
    static int 폴더찾기(int 항목수) {
        if (항목수 == 0) return 0;
        for (int 반복자리 = 1; 반복자리 < 16; 반복자리++) if (폴더길이[반복자리] == 항목수 && Prefix(폴더이름, 반복자리 * 64, 항목수, 정규, 항목수)) return 반복자리;
        return -1;
    }
    static int 부모확인() {
        int 항목수 = 정규길이; while (항목수 > 0 && 정규[항목수 - 1] != '/') 항목수--;
        return 폴더찾기(항목수 == 0 ? 0 : 항목수 - 1) < 0 ? -2 : 0;
    }
    public static int 폴더만들기() {
        int 처리값 = 정규화(); if (처리값 < 0) return 처리값;
        if (폴더찾기(정규길이) >= 0 || 찾기() >= 0) return -17;
        처리값 = 부모확인(); if (처리값 < 0) return 처리값;
        for (int 반복자리 = 1; 반복자리 < 16; 반복자리++) if (폴더길이[반복자리] == 0) {
            폴더길이[반복자리] = 정규길이; for (int 안쪽자리 = 0; 안쪽자리 < 정규길이; 안쪽자리++) 폴더이름[반복자리 * 64 + 안쪽자리] = 정규[안쪽자리]; return 0;
        }
        return -28;
    }
    public static int 항목종류() {
        int 처리값 = 정규화(); if (처리값 < 0) return 처리값;
        if (폴더찾기(정규길이) >= 0) return 2;
        return 찾기() >= 0 ? 1 : 0;
    }
    public static int 폴더이동() {
        int 처리값 = 정규화(); if (처리값 < 0) return 처리값;
        if (폴더찾기(정규길이) < 0) return -2;
        현재길이 = 정규길이; for (int 반복자리 = 0; 반복자리 < 현재길이; 반복자리++) 현재[반복자리] = 정규[반복자리]; return 0;
    }
    public static int 폴더지우기() {
        int 처리값 = 정규화(); if (처리값 < 0) return 처리값;
        int 폴더번호 = 폴더찾기(정규길이); if (폴더번호 < 0) return -2; if (폴더번호 == 0) return -16;
        if (현재길이 == 정규길이 && Prefix(현재, 0, 현재길이, 정규, 정규길이)) return -16;
        for (int 반복자리 = 0; 반복자리 < 파일수; 반복자리++) {
            if (이름길이[반복자리] > 정규길이 && Prefix(Nom, 반복자리 * 64, 이름길이[반복자리], 정규, 정규길이) && Nom[반복자리 * 64 + 정규길이] == '/') return -39;
        }
        for (int 반복자리 = 0; 반복자리 < 16; 반복자리++) {
            if (폴더길이[반복자리] > 정규길이 && Prefix(폴더이름, 반복자리 * 64, 폴더길이[반복자리], 정규, 정규길이) && 폴더이름[반복자리 * 64 + 정규길이] == '/') return -39;
        }
        폴더길이[폴더번호] = 0; return 0;
    }
    public static int 이름바꾸기(int 원본번호) {
        if (원본번호 < 0 || 원본번호 >= 파일수 || 이름길이[원본번호] == 0) return -2;
        int 처리값 = 정규화(); if (처리값 < 0) return 처리값;
        if (폴더찾기(정규길이) >= 0) return -21;
        처리값 = 부모확인(); if (처리값 < 0) return 처리값;
        int 이전값 = 찾기(); if (이전값 == 원본번호) return 0;
        if (이전값 >= 0) 이름길이[이전값] = 0;
        이름길이[원본번호] = 정규길이; for (int 반복자리 = 0; 반복자리 < 정규길이; 반복자리++) Nom[원본번호 * 64 + 반복자리] = 정규[반복자리]; return 0;
    }
    static int 항목시작(int[] 자료배열, int 시작점, int 항목수) {
        if (!Prefix(자료배열, 시작점, 항목수, 정규, 정규길이)) return -1;
        int 시작자리 = 정규길이;
        if (시작자리 > 0) { if (항목수 <= 시작자리 || 자료배열[시작점 + 시작자리] != '/') return -1; 시작자리++; }
        if (항목수 <= 시작자리) return -1;
        for (int 반복자리 = 시작자리; 반복자리 < 항목수; 반복자리++) if (자료배열[시작점 + 반복자리] == '/') return -1;
        return 시작자리;
    }
    static void 현재쓰기() { 단말.문자('/'); for (int 반복자리 = 0; 반복자리 < 현재길이; 반복자리++) 보드.직렬쓰기(현재[반복자리]); }
    static int 경로목록() {
        int 처리값 = 정규화(); if (처리값 < 0) return 처리값;
        int 파일대상 = 찾기();
        if (파일대상 >= 0) { for (int 반복자리 = 0; 반복자리 < 정규길이; 반복자리++) 보드.직렬쓰기(정규[반복자리]); 단말.Escritura("  "); 단말.수(longor[파일대상]); 단말.Escritura("octets(주기억 Fichièr)\n"); return 0; }
        if (폴더찾기(정규길이) < 0) return -2;
        for (int 뒷값 = 1; 뒷값 < 16; 뒷값++) if (폴더길이[뒷값] > 0) {
            int 시작자리 = 항목시작(폴더이름, 뒷값 * 64, 폴더길이[뒷값]); if (시작자리 < 0) continue;
            for (int 반복자리 = 시작자리; 반복자리 < 폴더길이[뒷값]; 반복자리++) 보드.직렬쓰기(폴더이름[뒷값 * 64 + 반복자리]); 단말.Escritura("/\n");
        }
        for (int 파일번호 = 0; 파일번호 < 파일수; 파일번호++) if (이름길이[파일번호] > 0) {
            int 시작자리 = 항목시작(Nom, 파일번호 * 64, 이름길이[파일번호]); if (시작자리 < 0) continue;
            for (int 반복자리 = 시작자리; 반복자리 < 이름길이[파일번호]; 반복자리++) 보드.직렬쓰기(Nom[파일번호 * 64 + 반복자리]);
            단말.Escritura("  "); 단말.수(longor[파일번호]); 단말.Escritura("octets(주기억 Fichièr)\n");
        }
        return 0;
    }
}
