// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Germania.JDeuOS.Nucleo;

import Germania.JDeuOS.Memoria_area.Memoria_manager;
import Germania.JDeuOS.Memoria_area.Gestione_pagine;
import Germania.JDeuOS.input_VALORE.input_manager;
import Germania.JDeuOS.Attività.Processi_VALORE;
import Germania.JDeuOS.Attività.Pianificatore;
import Germania.JDeuOS.chiamata_di_sistema.chiamata_di_sistema;
import Germania.JDeuOS.file_system.File_descrittore_tabella;
import Germania.JDeuOS.file_system.file_system;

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
        cellulare_VALORE.seriale_output("=== JDeuOS 관리 kernel_VALORE ===\n");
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
