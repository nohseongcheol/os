#include "파일규약.h"
int Start_kaiwhakamahi_kaupapa(int 인수) {
    (void)인수;
    const char 인사말[] = "C에서 한글 이름과 posix-kor 호출\n";
    int mauhanga = tiwhikete_kōnae("C인사.txt", 읽고쓰기 | 없으면만들기 | 내용비우기, 0600);
    if (mauhanga < 0) return 1;
    입출력결과형 기록한수 = tuhi_kōnae_raraunga(mauhanga, 인사말, sizeof(인사말) - 1);
    kati_kōnae(mauhanga);
    tuhi_kōnae_raraunga(1, 인사말, sizeof(인사말) - 1);
    return 기록한수 == sizeof(인사말) - 1 ? 0 : 2;
}
