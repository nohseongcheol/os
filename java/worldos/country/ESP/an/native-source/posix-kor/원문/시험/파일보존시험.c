#include <파일규약.h>
#include <stdio.h>
int main(int 개수, char **Lista) {
    (void)개수; (void)Lista;
    int Fichero = 파일열기("stored.txt", 읽고쓰기 | 없으면만들기 | 내용비우기, 0600);
    if (Fichero < 0 || 파일자료쓰기(Fichero, "saved-from-C", 12) != 12) return 1;
    if (파일저장확정(Fichero) < 0) return 2;
    if (파일닫기(Fichero) < 0) return 3;
    puts("POSIX FSYNC PASS");
    return 0;
}
