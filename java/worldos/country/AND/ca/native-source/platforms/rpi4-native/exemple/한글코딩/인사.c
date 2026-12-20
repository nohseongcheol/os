#include "파일규약.h"
int Inici_usuari_programa(int argument) {
    (void)argument;
    const char 인사말[] = "C에서 한글 이름과 posix-kor 호출\n";
    int documentació = crear_arxiu("C인사.txt", lectura_escriptura | 없으면만들기 | 내용비우기, 0600);
    if (documentació < 0) return 1;
    입출력결과형 기록한수 = escriure_arxiu_dades(documentació, 인사말, sizeof(인사말) - 1);
    Tanca_arxiu(documentació);
    escriure_arxiu_dades(1, 인사말, sizeof(인사말) - 1);
    return 기록한수 == sizeof(인사말) - 1 ? 0 : 2;
}
