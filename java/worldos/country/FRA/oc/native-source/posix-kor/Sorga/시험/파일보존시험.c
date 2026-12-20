#include <파일규약.h>
#include <stdio.h>
int main(int 개수, char **Lista) {
    (void)개수; (void)Lista;
    int Fichièr = Dobrir_lo_fichièr("stored.txt", 읽고쓰기 | 없으면만들기 | 내용비우기, 0600);
    if (Fichièr < 0 || 파일자료쓰기(Fichièr, "saved-from-C", 12) != 12) return 1;
    if (파일저장확정(Fichièr) < 0) return 2;
    if (파일닫기(Fichièr) < 0) return 3;
    puts("POSIX FSYNC PASS");
    return 0;
}
