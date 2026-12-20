#include "../Denominazione/NomiDiCollegamentoMacchina.h"
#include "File_ABI.h"
// 표준 C++ Catalogo 없는 freestanding C++11 app_f5044b9b. 커널에 statico_VALORE 링크한다.
extern "C" uintptr_t verificaProgrammiCpp(void) {
    const char Contenuto_VALORE[] = "C++ → Java kernel_VALORE · 한글 😀";
    unsigned char valoreLetto[sizeof(Contenuto_VALORE)] = {};
    int file = aperto_File("prove.txt", in_lettura_scrittura | CreaSeAssente | tagliare_Sommario, 0600);
    if (file < 0) return 1;
    if (scrivere_File_dati(file, Contenuto_VALORE, sizeof(Contenuto_VALORE)) != sizeof(Contenuto_VALORE)) return 2;
    if (cercare_File(file, 0, DallInizio) != 0) return 3;
    if (leggiDatiDelFile(file, valoreLetto, sizeof(valoreLetto)) != sizeof(valoreLetto)) return 4;
    for (size_t indiceOrdinale = 0; indiceOrdinale < sizeof(Contenuto_VALORE); indiceOrdinale++) if (valoreLetto[indiceOrdinale] != (unsigned char)Contenuto_VALORE[indiceOrdinale]) return 5;
    if (leggiDatiDelFile(file, valoreLetto, 1) != 0) return 6;
    if (commit_File(file) != -1 || numero_errore != 38) return 7;
    if (Chiudi_File(file) || Chiudi_File(file) != -1 || numero_errore != 9) return 8;
    file = aperto_File("prove.txt", di_sola_lettura_VALORE);
    if (file < 0 || scrivere_File_dati(file, Contenuto_VALORE, 1) != -1 || numero_errore != 9) return 9;
    if (Chiudi_File(file)) return 10;
    file = aperto_File("prove.txt", in_lettura_scrittura | aggiungiInFondo);
    if (file < 0 || cercare_File(file, 0, DallInizio) != 0 || scrivere_File_dati(file, "!", 1) != 1 || dimensioni_del_file(file) != sizeof(Contenuto_VALORE) + 1) return 11;
    if (set_File_durata(file, 2) || cercare_File(file, 4, DallInizio) != 4) return 12;
    // append는 매 write 때 EOF를 사용한다.
    if (scrivere_File_dati(file, "x", 1) != 1 || dimensioni_del_file(file) != 3 || Chiudi_File(file)) return 13;
    file = aperto_File("구멍.bin", in_lettura_scrittura | CreaSeAssente | tagliare_Sommario, 0600);
    if (file < 0 || cercare_File(file, 3, DallInizio) != 3 || scrivere_File_dati(file, "z", 1) != 1) return 14;
    if (cercare_File(file, 0, DallInizio) != 0 || leggiDatiDelFile(file, valoreLetto, 4) != 4 || valoreLetto[0] || valoreLetto[1] || valoreLetto[2] || valoreLetto[3] != 'z') return 15;
    if (rimuovere_File_voce_nome("구멍.bin") || dimensioni_del_file(file) != 4 || Chiudi_File(file)) return 16;
    if (aperto_File("구멍.bin", di_sola_lettura_VALORE) != -1 || numero_errore != 2) return 17;
    if (aperto_File("prove.txt", in_lettura_scrittura | creaNuovoFile, 0600) != -1 || numero_errore != 17) return 18;
    if (aperto_File("../valoreVietato", di_sola_lettura_VALORE) != -1) return 19;
    return 0;
}

extern "C" {
extern __typeof__(verificaProgrammiCpp) cpp_test __attribute__((alias("verificaProgrammiCpp")));
}
