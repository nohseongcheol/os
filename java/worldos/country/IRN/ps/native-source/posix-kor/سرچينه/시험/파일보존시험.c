#include <파일규약.h>
#include <stdio.h>
int main(int 개수, char **نوملړ) {
    (void)개수; (void)نوملړ;
    int دوتنه = 파일열기("stored.txt", 읽고쓰기 | 없으면만들기 | 내용비우기, 0600);
    if (دوتنه < 0 || ليکل_دوتنه_اومتوک(دوتنه, "saved-from-C", 12) != 12) return 1;
    if (파일저장확정(دوتنه) < 0) return 2;
    if (بندول_دوتنه(دوتنه) < 0) return 3;
    puts("POSIX FSYNC PASS");
    return 0;
}
