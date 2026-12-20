#include "파일규약.h"
int Mula_pengguna_aplikasi(int Argumen) {
    (void)Argumen;
    const char 인사말[] = "C에서 한글 이름과 posix-kor 호출\n";
    int dokumentasi = buka_fail("C인사.txt", baca_tulis | 없으면만들기 | potong_TOC, 0600);
    if (dokumentasi < 0) return 1;
    입출력결과형 기록한수 = tulis_fail_data(dokumentasi, 인사말, sizeof(인사말) - 1);
    Tutup_fail(dokumentasi);
    tulis_fail_data(1, 인사말, sizeof(인사말) - 1);
    return 기록한수 == sizeof(인사말) - 1 ? 0 : 2;
}
