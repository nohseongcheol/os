#include "파일규약.h"
int START_usuario_apl(int Argumentos) {
    (void)Argumentos;
    const char 인사말[] = "C에서 한글 이름과 posix-kor 호출\n";
    int documentación = abrir_Ficheiro("C인사.txt", de_lectura_e_escrita | 없으면만들기 | 내용비우기, 0600);
    if (documentación < 0) return 1;
    입출력결과형 기록한수 = escribir_Ficheiro_datos(documentación, 인사말, sizeof(인사말) - 1);
    peche_Ficheiro(documentación);
    escribir_Ficheiro_datos(1, 인사말, sizeof(인사말) - 1);
    return 기록한수 == sizeof(인사말) - 1 ? 0 : 2;
}
