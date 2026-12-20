#include <파일규약.h>
#if defined(__linux__) || !defined(__JKOROS__) || __STDC_HOSTED__
#error This sample must be compiled with the native guest cc command.
#endif

int main(int 인수개수, char **인수목록) {
    if (인수개수 < 1 || !인수목록[0]) return 2;
    const char 인사말[] = "자체 커널의 C와 한국어 POSIX\n";
    int dokumentaro = Malfermi_dosieron("인사.txt", 읽고쓰기 | 없으면만들기 | 내용비우기, 0600);
    if (dokumentaro < 0) return 1;
    입출력결과형 longo = 파일자료쓰기(dokumentaro, 인사말, sizeof(인사말) - 1);
    파일닫기(dokumentaro);
    파일자료쓰기(1, 인사말, sizeof(인사말) - 1);
    return longo == sizeof(인사말) - 1 ? 0 : 3;
}
