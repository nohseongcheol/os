#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int 개수, char **फारिलाइ) {
    (void)개수; (void)फारिलाइ;
    char 자료[6]; int गोलावथि = 0;
    puts("POSIX INPUT READY");
    while (गोलावथि < 6) {
        int फिथाय = 파일자료읽기(0, 자료 + गोलावथि, 6 - गोलावथि);
        if (फिथाय <= 0) return 1;
        गोलावथि += फिथाय;
    }
    if (memcmp(자료, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
