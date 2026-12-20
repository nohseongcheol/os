// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Regno_Unito.JGbrOS.Nucleo;

import Regno_Unito.JGbrOS.Memoria_area.Memoria_manager;
import Regno_Unito.JGbrOS.Memoria_area.Gestione_pagine;
import Regno_Unito.JGbrOS.input_VALORE.input_manager;
import Regno_Unito.JGbrOS.Attività.Processi_VALORE;
import Regno_Unito.JGbrOS.Attività.Pianificatore;
import Regno_Unito.JGbrOS.chiamata_di_sistema.chiamata_di_sistema;
import Regno_Unito.JGbrOS.file_system.File_descrittore_tabella;
import Regno_Unito.JGbrOS.file_system.file_system;

/** Java 관리 커널의 조립과 시작을 담당한다. */
public final class Nucleo {
    private final hardware_VALORE cellulare_VALORE;
    private final Memoria_manager Memoria_area = new Memoria_manager(32 * 1024 * 1024);
    private final Gestione_pagine gestioneDellePagine = new Gestione_pagine();
    private final file_system file_system = new file_system();
    private final Pianificatore Pianificatore = new Pianificatore(gestioneDellePagine);
    private final input_manager GestioneDegliIngressi = new input_manager(256);
    private final Processi_VALORE primoProcesso;
    private final chiamata_di_sistema chiamata_di_sistema;

    public Nucleo(hardware_VALORE cellulare_VALORE) {
        this.cellulare_VALORE = cellulare_VALORE;
        primoProcesso = Pianificatore.primoProcesso(new File_descrittore_tabella(file_system));
        chiamata_di_sistema = new chiamata_di_sistema(file_system, gestioneDellePagine, Pianificatore, cellulare_VALORE, GestioneDegliIngressi);
    }

    public void avvia() {
        cellulare_VALORE.seriale_output("=== JGbrOS 관리 kernel_VALORE ===\n");
    }

    public void Esegui_passaggio() {
        cellulare_VALORE.arrestaProcessore();
    }

    public Memoria_manager Memoria_area() {
        return Memoria_area;
    }

    public Gestione_pagine gestioneDellePagine() {
        return gestioneDellePagine;
    }

    public file_system file_system() {
        return file_system;
    }

    public Pianificatore Pianificatore() {
        return Pianificatore;
    }

    public input_manager GestioneDegliIngressi() {
        return GestioneDegliIngressi;
    }

    public Processi_VALORE primoProcesso() {
        return primoProcesso;
    }

    public chiamata_di_sistema chiamata_di_sistema() {
        return chiamata_di_sistema;
    }
}
