#include "파일규약.h"
class 문서관리 {
    int indekso;
public:
    문서관리(const char *Nomo) : indekso(Malfermi_dosieron(Nomo, 읽고쓰기 | 없으면만들기 | 내용비우기, 0600)) {}
    ~문서관리() { if (indekso >= 0) 파일닫기(indekso); }
    입출력결과형 Skribo(const char *datumo, 바이트수형 Amplekso) { return 파일자료쓰기(indekso, datumo, Amplekso); }
};
extern "C" int 사용자시작(int Argumentoj) {
    (void)Argumentoj;
    const char 인사말[] = "C++에서 한글 클래스와 posix-kor 호출\n";
    문서관리 dokumentaro("C++인사.txt");
    파일자료쓰기(1, 인사말, sizeof(인사말) - 1);
    return dokumentaro.Skribo(인사말, sizeof(인사말) - 1) == sizeof(인사말) - 1 ? 0 : 1;
}
