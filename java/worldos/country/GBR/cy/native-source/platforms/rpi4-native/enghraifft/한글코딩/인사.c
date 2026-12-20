#include "파일규약.h"
int START_defnyddiwr_Rhaglen(int 인수) {
    (void)인수;
    const char 인사말[] = "C에서 한글 이름과 posix-kor 호출\n";
    int dogfennaeth = agor_ffeil("C인사.txt", darllen_ysgrifennu | 없으면만들기 | 내용비우기, 0600);
    if (dogfennaeth < 0) return 1;
    입출력결과형 기록한수 = ysgrifennu_ffeil_data(dogfennaeth, 인사말, sizeof(인사말) - 1);
    cau_ffeil(dogfennaeth);
    ysgrifennu_ffeil_data(1, 인사말, sizeof(인사말) - 1);
    return 기록한수 == sizeof(인사말) - 1 ? 0 : 2;
}
