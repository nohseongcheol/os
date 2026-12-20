#include <파일규약.h>
#include <stdio.h>
int main(int 개수, char **leet) {
    (void)개수; (void)leet;
    int Eemage = 파일열기("stored.txt", 읽고쓰기 | 없으면만들기 | 내용비우기, 0600);
    if (Eemage < 0 || 파일자료쓰기(Eemage, "saved-from-C", 12) != 12) return 1;
    if (파일저장확정(Eemage) < 0) return 2;
    if (파일닫기(Eemage) < 0) return 3;
    puts("POSIX FSYNC PASS");
    return 0;
}
