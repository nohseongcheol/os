// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 같은 RAM VFS와 표준 입출력을 쓰는 셸 내장 Iloj. */
public final class 셸도구 {
    static int[] datumo = new int[16384];
    static int 입력파일 = -1;
    static int Malfermi_dosieron(int 인수번호, int 처리방식) {
        int 처리값 = ŝelo.Vojo(인수번호); return 처리값 < 0 ? 처리값 : 기억파일.Malfermu(처리방식);
    }
    static boolean 입력준비(int 인수번호) {
        입력파일 = -1;
        if (인수번호 < ŝelo.토큰수) {
            입력파일 = Malfermi_dosieron(인수번호, 0);
            if (입력파일 < 0) { ŝelo.eraro(입력파일); return false; }
        }
        return true;
    }
    static int Lego() {
        if (입력파일 >= 3) return 기억파일.Lego(입력파일);
        while (true) {
            int 바이트값 = 보드.직렬읽기(); if (바이트값 == -2 || 바이트값 == 4) return 256;
            if (바이트값 == 3) { ŝelo.rezulto = 130; return 256; }
            if (바이트값 >= 0) return 바이트값; 보드.양보();
        }
    }
    static void Fermu() { if (입력파일 >= 3) 기억파일.Fermu(입력파일); 입력파일 = -1; }
    static void Vido() {
        int 마지막자리 = ŝelo.토큰수 == 1 ? 2 : ŝelo.토큰수;
        for (int 인수번호 = 1; 인수번호 < 마지막자리; 인수번호++) {
            if (!입력준비(인수번호)) continue;
            int 바이트값; while ((바이트값 = Lego()) != 256 && 바이트값 >= 0) 보드.직렬쓰기(바이트값);
            if (바이트값 < 0) ŝelo.eraro(바이트값); Fermu();
        }
    }
    static void 파일일(String 동작번호) {
        if (ŝelo.토큰수 != 2) { ŝelo.rezulto = 2; terminalo.Skribo("사용법: mkdir/rmdir/touch Dosiero\n"); return; }
        int 처리값 = ŝelo.Vojo(1);
        if (처리값 >= 0) {
            if (동작번호.charAt(0) == 'm') 처리값 = 기억파일.폴더만들기();
            else if (동작번호.charAt(0) == 'r') 처리값 = 기억파일.폴더지우기();
            else { 처리값 = 기억파일.Malfermu(65); if (처리값 >= 3) 처리값 = 기억파일.Fermu(처리값); }
        }
        if (처리값 < 0) ŝelo.eraro(처리값);
    }
    static void Kopii(boolean 이동여부) {
        if (ŝelo.토큰수 != 3) { ŝelo.rezulto = 2; terminalo.Skribo("사용법: cp/mv 원본 목적지 (Dosiero)\n"); return; }
        int 처리값 = ŝelo.Vojo(1); if (처리값 >= 0) 처리값 = 기억파일.정규화();
        if (처리값 < 0) { ŝelo.eraro(처리값); return; }
        int 원본번호 = 기억파일.찾기(); if (원본번호 < 0) { ŝelo.eraro(-2); return; }
        int 항목수 = 기억파일.longo[원본번호]; for (int 반복자리 = 0; 반복자리 < 항목수; 반복자리++) datumo[반복자리] = 기억파일.자료읽기(원본번호, 반복자리);
        처리값 = ŝelo.Vojo(2); if (처리값 >= 0) 처리값 = 기억파일.정규화();
        if (처리값 < 0) { ŝelo.eraro(처리값); return; }
        if (기억파일.찾기() == 원본번호) { if (!이동여부) ŝelo.eraro(-22); return; }
        if (이동여부) { 처리값 = 기억파일.이름바꾸기(원본번호); if (처리값 < 0) ŝelo.eraro(처리값); return; }
        int 열린파일번호 = 기억파일.Malfermu(577); if (열린파일번호 < 0) { ŝelo.eraro(열린파일번호); return; }
        for (int 반복자리 = 0; 반복자리 < 항목수; 반복자리++) { 처리값 = 기억파일.Skribo(열린파일번호, datumo[반복자리]); if (처리값 < 0) { ŝelo.eraro(처리값); break; } }
        기억파일.Fermu(열린파일번호);
    }
    static int 숫자(int 인수번호) {
        if (인수번호 >= ŝelo.토큰수) return -1;
        int 항목수 = 0; for (int 반복자리 = 0; 반복자리 < ŝelo.longo[인수번호]; 반복자리++) { int 문자값 = ŝelo.토큰[ŝelo.시작점[인수번호] + 반복자리]; if (문자값 < '0' || 문자값 > '9' || 항목수 > 10000) return -1; 항목수 = 항목수 * 10 + 문자값 - '0'; } return 항목수;
    }
    static void 세기() {
        int 인수번호 = 1, 선택번호 = 0;
        if (ŝelo.같음(1, "-c") || ŝelo.같음(1, "-l") || ŝelo.같음(1, "-w")) { 선택번호 = ŝelo.같음(1, "-c") ? 1 : ŝelo.같음(1, "-l") ? 2 : 3; 인수번호++; }
        if (ŝelo.토큰수 > 인수번호 + 1) { ŝelo.rezulto = 2; terminalo.Skribo("사용법: wc [-c|-l|-w] [Dosiero]\n"); return; }
        if (!입력준비(인수번호)) return;
        int 바이트수 = 0, 줄수 = 0, 낱말수 = 0, 바이트값; boolean 낱말 = false;
        while ((바이트값 = Lego()) >= 0 && 바이트값 != 256) { 바이트수++; if (바이트값 == 10) 줄수++; boolean 빈칸여부 = 바이트값 == 32 || 바이트값 >= 9 && 바이트값 <= 13; if (!빈칸여부 && !낱말) 낱말수++; 낱말 = !빈칸여부; }
        Fermu(); if (바이트값 < 0) { ŝelo.eraro(바이트값); return; }
        if (선택번호 != 0) terminalo.nombro(선택번호 == 1 ? 바이트수 : 선택번호 == 2 ? 줄수 : 낱말수);
        else { terminalo.nombro(줄수); terminalo.문자(' '); terminalo.nombro(낱말수); terminalo.문자(' '); terminalo.nombro(바이트수); } terminalo.문자(10);
    }
    static void 찾기() {
        if (ŝelo.토큰수 < 2 || ŝelo.토큰수 > 3) { ŝelo.rezulto = 2; terminalo.Skribo("사용법: grep 찾을문구 [Dosiero]\n"); return; }
        if (!입력준비(2)) return;
        int 항목수 = 0, 바이트값, 일치수 = 0;
        while (true) {
            바이트값 = Lego();
            if (바이트값 == 10 || 바이트값 == 256 || 바이트값 < 0) {
                boolean 찾은여부 = false;
                for (int 반복자리 = 0; 반복자리 <= 항목수 - ŝelo.longo[1]; 반복자리++) {
                    boolean 같은여부 = true; for (int 안쪽자리 = 0; 안쪽자리 < ŝelo.longo[1]; 안쪽자리++) if (datumo[반복자리 + 안쪽자리] != ŝelo.토큰[ŝelo.시작점[1] + 안쪽자리]) 같은여부 = false;
                    if (같은여부) 찾은여부 = true;
                }
                if (찾은여부 && (항목수 > 0 || 바이트값 == 10)) { for (int 반복자리 = 0; 반복자리 < 항목수; 반복자리++) 보드.직렬쓰기(datumo[반복자리]); terminalo.문자(10); 일치수++; }
                항목수 = 0; if (바이트값 != 10) break;
            } else if (항목수 < datumo.length) datumo[항목수++] = 바이트값;
            else { ŝelo.eraro(-28); Fermu(); return; }
        }
        Fermu(); if (바이트값 < 0) ŝelo.eraro(바이트값); else if (ŝelo.rezulto == 0) ŝelo.rezulto = 일치수 == 0 ? 1 : 0;
    }
    static void 머리(boolean 뒤쪽자리) {
        int 인수번호 = 1, 줄수 = 10;
        if (ŝelo.같음(1, "-n")) { 줄수 = 숫자(2); 인수번호 = 3; }
        if (줄수 < 0 || ŝelo.토큰수 > 인수번호 + 1) { ŝelo.rezulto = 2; terminalo.Skribo("사용법: head/tail [-n 줄수] [Dosiero]\n"); return; }
        if (!입력준비(인수번호)) return;
        int 항목수 = 0, 바이트값;
        while ((바이트값 = Lego()) != 256 && 바이트값 >= 0) { if (항목수 == datumo.length) { ŝelo.eraro(-28); Fermu(); return; } datumo[항목수++] = 바이트값; }
        Fermu(); if (바이트값 < 0) { ŝelo.eraro(바이트값); return; }
        int 지역시작점 = 0, 끝자리 = 항목수;
        if (줄수 == 0) return;
        if (뒤쪽자리) { int 총수 = 0; for (int 반복자리 = 항목수 - 2; 반복자리 >= 0; 반복자리--) if (datumo[반복자리] == 10 && ++총수 == 줄수) { 지역시작점 = 반복자리 + 1; break; } }
        else { int 총수 = 0; for (int 반복자리 = 0; 반복자리 < 항목수; 반복자리++) if (datumo[반복자리] == 10 && ++총수 == 줄수) { 끝자리 = 반복자리 + 1; break; } }
        for (int 반복자리 = 지역시작점; 반복자리 < 끝자리; 반복자리++) 보드.직렬쓰기(datumo[반복자리]);
    }
    static void 함께쓰기() {
        boolean 덧붙임여부 = ŝelo.같음(1, "-a"); int 인수번호 = 덧붙임여부 ? 2 : 1;
        if (ŝelo.토큰수 != 인수번호 + 1) { ŝelo.rezulto = 2; terminalo.Skribo("사용법: tee [-a] Dosiero\n"); return; }
        int 열린파일번호 = Malfermi_dosieron(인수번호, 덧붙임여부 ? 1089 : 577); if (열린파일번호 < 0) { ŝelo.eraro(열린파일번호); return; }
        입력파일 = -1; int 바이트값;
        while ((바이트값 = Lego()) != 256 && 바이트값 >= 0) { int 처리값 = 기억파일.Skribo(열린파일번호, 바이트값); if (처리값 < 0) { ŝelo.eraro(처리값); break; } 보드.직렬쓰기(바이트값); }
        기억파일.Fermu(열린파일번호);
    }
}
