#include "파일규약.h"
int 사용자시작(int Argumentoj) {
    (void)Argumentoj;
    const char 인사말[] = "C에서 한글 이름과 posix-kor 호출\n";
    int dokumentaro = Malfermi_dosieron("C인사.txt", 읽고쓰기 | 없으면만들기 | 내용비우기, 0600);
    if (dokumentaro < 0) return 1;
    입출력결과형 기록한수 = 파일자료쓰기(dokumentaro, 인사말, sizeof(인사말) - 1);
    파일닫기(dokumentaro);
    파일자료쓰기(1, 인사말, sizeof(인사말) - 1);
    return 기록한수 == sizeof(인사말) - 1 ? 0 : 2;
}
