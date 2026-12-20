#include "파일규약.h"
class 문서관리 {
    int 번호;
public:
    문서관리(const char *Mjeno) : 번호(Dataju_wočinić(Mjeno, 읽고쓰기 | 없으면만들기 | 내용비우기, 0600)) {}
    ~문서관리() { if (번호 >= 0) 파일닫기(번호); }
    입출력결과형 Pisać(const char *자료, 바이트수형 wulkosć_byte) { return 파일자료쓰기(번호, 자료, wulkosć_byte); }
};
extern "C" int 사용자시작(int 인수) {
    (void)인수;
    const char 인사말[] = "C++에서 한글 클래스와 posix-kor 호출\n";
    문서관리 문서("C++인사.txt");
    파일자료쓰기(1, 인사말, sizeof(인사말) - 1);
    return 문서.Pisać(인사말, sizeof(인사말) - 1) == sizeof(인사말) - 1 ? 0 : 1;
}
