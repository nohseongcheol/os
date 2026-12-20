#include "파일규약.h"
int 사용자시작(int Ifukal) {
    (void)Ifukal;
    const char 인사말[] = "C에서 한글 이름과 posix-kor 호출\n";
    int Isemli = Ldi_afaylu("C인사.txt", 읽고쓰기 | 없으면만들기 | 내용비우기, 0600);
    if (Isemli < 0) return 1;
    입출력결과형 기록한수 = 파일자료쓰기(Isemli, 인사말, sizeof(인사말) - 1);
    파일닫기(Isemli);
    파일자료쓰기(1, 인사말, sizeof(인사말) - 1);
    return 기록한수 == sizeof(인사말) - 1 ? 0 : 2;
}
