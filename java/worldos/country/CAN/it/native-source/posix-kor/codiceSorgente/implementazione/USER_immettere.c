#include "Chiama_limite.h"
extern int main(int conteggioDegliArgomenti, char **argomento_elenco);
static char argomento_Memoria[2048];
static char *argomento_elenco[18];
int jkoros_main(void) {
    int articolo_CONTA_NUMERI = jkoros_syscall(2, 0, 0, 0, 0, 0);
    if (articolo_CONTA_NUMERI < 0 || articolo_CONTA_NUMERI > 16) return 126;
    /* Regolari_articolo 커널의 argv는 Esegui_comando 이름을 제외한다. C argv[0]은 고정 identificaValore 이름이다. */
    argomento_elenco[0] = "jkoros-app";
    int posizione = 0;
    for (int INDICE = 0; INDICE < articolo_CONTA_NUMERI; INDICE++) {
        const int *originale = (const int *)jkoros_syscall(3, INDICE, 0, 0, 0, 0);
        if (!originale || originale[0] < 0 || originale[0] > 127) return 126;
        argomento_elenco[INDICE + 1] = argomento_Memoria + posizione;
        for (int slot_voce = 0; slot_voce < originale[0]; slot_voce++) {
            if (posizione >= 2047) return 126;
            argomento_Memoria[posizione++] = originale[slot_voce + 1];
        }
        argomento_Memoria[posizione++] = 0;
    }
    argomento_elenco[articolo_CONTA_NUMERI + 1] = 0;
    return main(articolo_CONTA_NUMERI + 1, argomento_elenco);
}
