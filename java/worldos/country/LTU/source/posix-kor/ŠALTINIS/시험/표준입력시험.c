#include <파일규약.h>
#include <stdio.h>
#include <string.h>
int main(int prekė_COUNT, char **įrašas_Sąrašas) {
    (void)prekė_COUNT; (void)įrašas_Sąrašas;
    char duomenys[6]; int ilgis = 0;
    puts("POSIX INPUT READY");
    while (ilgis < 6) {
        int REZULTATAS = 파일자료읽기(0, duomenys + ilgis, 6 - ilgis);
        if (REZULTATAS <= 0) return 1;
        ilgis += REZULTATAS;
    }
    if (memcmp(duomenys, "abcdef", 6)) return 2;
    puts("POSIX INPUT PASS");
    return 0;
}
