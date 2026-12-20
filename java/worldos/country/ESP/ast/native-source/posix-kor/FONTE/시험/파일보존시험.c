#include <파일규약.h>
#include <stdio.h>
int main(int 개수, char **llista) {
    (void)개수; (void)llista;
    int Ficheru = Abrir_un_ficheru("stored.txt", 읽고쓰기 | 없으면만들기 | 내용비우기, 0600);
    if (Ficheru < 0 || 파일자료쓰기(Ficheru, "saved-from-C", 12) != 12) return 1;
    if (파일저장확정(Ficheru) < 0) return 2;
    if (파일닫기(Ficheru) < 0) return 3;
    puts("POSIX FSYNC PASS");
    return 0;
}
