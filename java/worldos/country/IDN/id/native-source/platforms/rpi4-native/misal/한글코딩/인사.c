#include "파일규약.h"
int Mulai_pengguna_apl(int argumen) {
    (void)argumen;
    const char 인사말[] = "C에서 한글 이름과 posix-kor 호출\n";
    int Dokumentasi = buat_file("C인사.txt", baca_tulis | 없으면만들기 | 내용비우기, 0600);
    if (Dokumentasi < 0) return 1;
    입출력결과형 기록한수 = tulis_file_data(Dokumentasi, 인사말, sizeof(인사말) - 1);
    Tutup_file(Dokumentasi);
    tulis_file_data(1, 인사말, sizeof(인사말) - 1);
    return 기록한수 == sizeof(인사말) - 1 ? 0 : 2;
}
