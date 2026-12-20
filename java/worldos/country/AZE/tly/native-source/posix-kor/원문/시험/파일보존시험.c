#include <파일규약.h>
#include <stdio.h>
int main(int 개수, char **목록) {
    (void)개수; (void)목록;
    int Fajl = 파일열기("stored.txt", 읽고쓰기 | 없으면만들기 | 내용비우기, 0600);
    if (Fajl < 0 || 파일자료쓰기(Fajl, "saved-from-C", 12) != 12) return 1;
    if (파일저장확정(Fajl) < 0) return 2;
    if (파일닫기(Fajl) < 0) return 3;
    puts("POSIX FSYNC PASS");
    return 0;
}
