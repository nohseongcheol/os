// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 같은 RAM VFS와 표준 입출력을 쓰는 셸 내장 Fitaovana. */
public final class 셸도구 {
    static int[] 자료 = new int[16384];
    static int 입력파일 = -1;
    static int 파일열기(int 인수번호, int 처리방식) {
        int 처리값 = 명령해석기.LALANA(인수번호); return 처리값 < 0 ? 처리값 : 기억파일.Sokafy(처리방식);
    }
    static boolean 입력준비(int 인수번호) {
        입력파일 = -1;
        if (인수번호 < 명령해석기.토큰수) {
            입력파일 = 파일열기(인수번호, 0);
            if (입력파일 < 0) { 명령해석기.Tsy_fetezana(입력파일); return false; }
        }
        return true;
    }
    static int Mamaky() {
        if (입력파일 >= 3) return 기억파일.Mamaky(입력파일);
        while (true) {
            int 바이트값 = 보드.직렬읽기(); if (바이트값 == -2 || 바이트값 == 4) return 256;
            if (바이트값 == 3) { 명령해석기.vokatra = 130; return 256; }
            if (바이트값 >= 0) return 바이트값; 보드.양보();
        }
    }
    static void hidio() { if (입력파일 >= 3) 기억파일.hidio(입력파일); 입력파일 = -1; }
    static void 보기() {
        int 마지막자리 = 명령해석기.토큰수 == 1 ? 2 : 명령해석기.토큰수;
        for (int 인수번호 = 1; 인수번호 < 마지막자리; 인수번호++) {
            if (!입력준비(인수번호)) continue;
            int 바이트값; while ((바이트값 = Mamaky()) != 256 && 바이트값 >= 0) 보드.직렬쓰기(바이트값);
            if (바이트값 < 0) 명령해석기.Tsy_fetezana(바이트값); hidio();
        }
    }
    static void 파일일(String 동작번호) {
        if (명령해석기.토큰수 != 2) { 명령해석기.vokatra = 2; 단말.Manoratra("사용법: mkdir/rmdir/touch Rakitra\n"); return; }
        int 처리값 = 명령해석기.LALANA(1);
        if (처리값 >= 0) {
            if (동작번호.charAt(0) == 'm') 처리값 = 기억파일.폴더만들기();
            else if (동작번호.charAt(0) == 'r') 처리값 = 기억파일.폴더지우기();
            else { 처리값 = 기억파일.Sokafy(65); if (처리값 >= 3) 처리값 = 기억파일.hidio(처리값); }
        }
        if (처리값 < 0) 명령해석기.Tsy_fetezana(처리값);
    }
    static void 복사(boolean 이동여부) {
        if (명령해석기.토큰수 != 3) { 명령해석기.vokatra = 2; 단말.Manoratra("사용법: cp/mv 원본 목적지 (Rakitra)\n"); return; }
        int 처리값 = 명령해석기.LALANA(1); if (처리값 >= 0) 처리값 = 기억파일.정규화();
        if (처리값 < 0) { 명령해석기.Tsy_fetezana(처리값); return; }
        int 원본번호 = 기억파일.찾기(); if (원본번호 < 0) { 명령해석기.Tsy_fetezana(-2); return; }
        int 항목수 = 기억파일.halavana[원본번호]; for (int 반복자리 = 0; 반복자리 < 항목수; 반복자리++) 자료[반복자리] = 기억파일.자료읽기(원본번호, 반복자리);
        처리값 = 명령해석기.LALANA(2); if (처리값 >= 0) 처리값 = 기억파일.정규화();
        if (처리값 < 0) { 명령해석기.Tsy_fetezana(처리값); return; }
        if (기억파일.찾기() == 원본번호) { if (!이동여부) 명령해석기.Tsy_fetezana(-22); return; }
        if (이동여부) { 처리값 = 기억파일.이름바꾸기(원본번호); if (처리값 < 0) 명령해석기.Tsy_fetezana(처리값); return; }
        int 열린파일번호 = 기억파일.Sokafy(577); if (열린파일번호 < 0) { 명령해석기.Tsy_fetezana(열린파일번호); return; }
        for (int 반복자리 = 0; 반복자리 < 항목수; 반복자리++) { 처리값 = 기억파일.Manoratra(열린파일번호, 자료[반복자리]); if (처리값 < 0) { 명령해석기.Tsy_fetezana(처리값); break; } }
        기억파일.hidio(열린파일번호);
    }
    static int 숫자(int 인수번호) {
        if (인수번호 >= 명령해석기.토큰수) return -1;
        int 항목수 = 0; for (int 반복자리 = 0; 반복자리 < 명령해석기.halavana[인수번호]; 반복자리++) { int 문자값 = 명령해석기.토큰[명령해석기.시작점[인수번호] + 반복자리]; if (문자값 < '0' || 문자값 > '9' || 항목수 > 10000) return -1; 항목수 = 항목수 * 10 + 문자값 - '0'; } return 항목수;
    }
    static void 세기() {
        int 인수번호 = 1, 선택번호 = 0;
        if (명령해석기.같음(1, "-c") || 명령해석기.같음(1, "-l") || 명령해석기.같음(1, "-w")) { 선택번호 = 명령해석기.같음(1, "-c") ? 1 : 명령해석기.같음(1, "-l") ? 2 : 3; 인수번호++; }
        if (명령해석기.토큰수 > 인수번호 + 1) { 명령해석기.vokatra = 2; 단말.Manoratra("사용법: wc [-c|-l|-w] [Rakitra]\n"); return; }
        if (!입력준비(인수번호)) return;
        int 바이트수 = 0, 줄수 = 0, 낱말수 = 0, 바이트값; boolean 낱말 = false;
        while ((바이트값 = Mamaky()) >= 0 && 바이트값 != 256) { 바이트수++; if (바이트값 == 10) 줄수++; boolean 빈칸여부 = 바이트값 == 32 || 바이트값 >= 9 && 바이트값 <= 13; if (!빈칸여부 && !낱말) 낱말수++; 낱말 = !빈칸여부; }
        hidio(); if (바이트값 < 0) { 명령해석기.Tsy_fetezana(바이트값); return; }
        if (선택번호 != 0) 단말.nomerao(선택번호 == 1 ? 바이트수 : 선택번호 == 2 ? 줄수 : 낱말수);
        else { 단말.nomerao(줄수); 단말.문자(' '); 단말.nomerao(낱말수); 단말.문자(' '); 단말.nomerao(바이트수); } 단말.문자(10);
    }
    static void 찾기() {
        if (명령해석기.토큰수 < 2 || 명령해석기.토큰수 > 3) { 명령해석기.vokatra = 2; 단말.Manoratra("사용법: grep 찾을문구 [Rakitra]\n"); return; }
        if (!입력준비(2)) return;
        int 항목수 = 0, 바이트값, 일치수 = 0;
        while (true) {
            바이트값 = Mamaky();
            if (바이트값 == 10 || 바이트값 == 256 || 바이트값 < 0) {
                boolean 찾은여부 = false;
                for (int 반복자리 = 0; 반복자리 <= 항목수 - 명령해석기.halavana[1]; 반복자리++) {
                    boolean 같은여부 = true; for (int 안쪽자리 = 0; 안쪽자리 < 명령해석기.halavana[1]; 안쪽자리++) if (자료[반복자리 + 안쪽자리] != 명령해석기.토큰[명령해석기.시작점[1] + 안쪽자리]) 같은여부 = false;
                    if (같은여부) 찾은여부 = true;
                }
                if (찾은여부 && (항목수 > 0 || 바이트값 == 10)) { for (int 반복자리 = 0; 반복자리 < 항목수; 반복자리++) 보드.직렬쓰기(자료[반복자리]); 단말.문자(10); 일치수++; }
                항목수 = 0; if (바이트값 != 10) break;
            } else if (항목수 < 자료.length) 자료[항목수++] = 바이트값;
            else { 명령해석기.Tsy_fetezana(-28); hidio(); return; }
        }
        hidio(); if (바이트값 < 0) 명령해석기.Tsy_fetezana(바이트값); else if (명령해석기.vokatra == 0) 명령해석기.vokatra = 일치수 == 0 ? 1 : 0;
    }
    static void 머리(boolean 뒤쪽자리) {
        int 인수번호 = 1, 줄수 = 10;
        if (명령해석기.같음(1, "-n")) { 줄수 = 숫자(2); 인수번호 = 3; }
        if (줄수 < 0 || 명령해석기.토큰수 > 인수번호 + 1) { 명령해석기.vokatra = 2; 단말.Manoratra("사용법: head/tail [-n 줄수] [Rakitra]\n"); return; }
        if (!입력준비(인수번호)) return;
        int 항목수 = 0, 바이트값;
        while ((바이트값 = Mamaky()) != 256 && 바이트값 >= 0) { if (항목수 == 자료.length) { 명령해석기.Tsy_fetezana(-28); hidio(); return; } 자료[항목수++] = 바이트값; }
        hidio(); if (바이트값 < 0) { 명령해석기.Tsy_fetezana(바이트값); return; }
        int 지역시작점 = 0, 끝자리 = 항목수;
        if (줄수 == 0) return;
        if (뒤쪽자리) { int 총수 = 0; for (int 반복자리 = 항목수 - 2; 반복자리 >= 0; 반복자리--) if (자료[반복자리] == 10 && ++총수 == 줄수) { 지역시작점 = 반복자리 + 1; break; } }
        else { int 총수 = 0; for (int 반복자리 = 0; 반복자리 < 항목수; 반복자리++) if (자료[반복자리] == 10 && ++총수 == 줄수) { 끝자리 = 반복자리 + 1; break; } }
        for (int 반복자리 = 지역시작점; 반복자리 < 끝자리; 반복자리++) 보드.직렬쓰기(자료[반복자리]);
    }
    static void 함께쓰기() {
        boolean 덧붙임여부 = 명령해석기.같음(1, "-a"); int 인수번호 = 덧붙임여부 ? 2 : 1;
        if (명령해석기.토큰수 != 인수번호 + 1) { 명령해석기.vokatra = 2; 단말.Manoratra("사용법: tee [-a] Rakitra\n"); return; }
        int 열린파일번호 = 파일열기(인수번호, 덧붙임여부 ? 1089 : 577); if (열린파일번호 < 0) { 명령해석기.Tsy_fetezana(열린파일번호); return; }
        입력파일 = -1; int 바이트값;
        while ((바이트값 = Mamaky()) != 256 && 바이트값 >= 0) { int 처리값 = 기억파일.Manoratra(열린파일번호, 바이트값); if (처리값 < 0) { 명령해석기.Tsy_fetezana(처리값); break; } 보드.직렬쓰기(바이트값); }
        기억파일.hidio(열린파일번호);
    }
}
