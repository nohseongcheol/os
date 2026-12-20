#include "파일규약.h"
class 문서관리 {
    int 번호;
public:
    문서관리(const char *Isem) : 번호(Ldi_afaylu(Isem, 읽고쓰기 | 없으면만들기 | 내용비우기, 0600)) {}
    ~문서관리() { if (번호 >= 0) 파일닫기(번호); }
    입출력결과형 쓰기(const char *자료, 바이트수형 Teɣzi) { return 파일자료쓰기(번호, 자료, Teɣzi); }
};
extern "C" int 사용자시작(int Ifukal) {
    (void)Ifukal;
    const char 인사말[] = "C++에서 한글 클래스와 posix-kor 호출\n";
    문서관리 Isemli("C++인사.txt");
    파일자료쓰기(1, 인사말, sizeof(인사말) - 1);
    return Isemli.쓰기(인사말, sizeof(인사말) - 1) == sizeof(인사말) - 1 ? 0 : 1;
}
