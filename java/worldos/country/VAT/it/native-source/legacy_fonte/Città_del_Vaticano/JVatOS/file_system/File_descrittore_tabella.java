// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Città_del_Vaticano.JVatOS.file_system;

import java.util.HashMap;
import java.util.Map;

/** 과정마다 독립적인 서술자와 공유 가능한 열린 file 설명을 유지한다. */
public final class File_descrittore_tabella {
    private static final int descrittoreMassimo = 32;

    private static final class descrittore_voce {
        private final file_system.fileAperto fileAperto;
        private boolean chiudiAllaEsecuzione;

        descrittore_voce(file_system.fileAperto fileAperto) {
            this.fileAperto = fileAperto;
        }
    }

    private final file_system file_system;
    private final Map<Integer, descrittore_voce> vociDeiDescrittori = new HashMap<Integer, descrittore_voce>();

    public File_descrittore_tabella(file_system file_system) {
        this.file_system = file_system;
    }

    public int Apri(String Nome) {
        file_system.fileAperto fileAperto = file_system.Apri(Nome);
        if (fileAperto == null) {
            return -2;
        }
        int INDICE = vuota_INDICE(3);
        if (INDICE < 0) {
            return -24;
        }
        vociDeiDescrittori.put(Integer.valueOf(INDICE), new descrittore_voce(fileAperto));
        return INDICE;
    }

    public int Lettura(int INDICE, byte[] ricevere_meta, int Dimensione) {
        descrittore_voce voce_VALORE = vociDeiDescrittori.get(Integer.valueOf(INDICE));
        if (voce_VALORE == null) {
            return -9;
        }
        if (Dimensione < 0 || Dimensione > ricevere_meta.length) {
            return -22;
        }
        int datiResidui = voce_VALORE.fileAperto.dati.length - voce_VALORE.fileAperto.posizione;
        int dimensioneDaLeggere = Math.min(Dimensione, Math.max(datiResidui, 0));
        System.arraycopy(voce_VALORE.fileAperto.dati, voce_VALORE.fileAperto.posizione, ricevere_meta, 0, dimensioneDaLeggere);
        voce_VALORE.fileAperto.posizione += dimensioneDaLeggere;
        return dimensioneDaLeggere;
    }

    public int spostare_funzione(int INDICE, int distanza, int azione_radice) {
        descrittore_voce voce_VALORE = vociDeiDescrittori.get(Integer.valueOf(INDICE));
        if (voce_VALORE == null) {
            return -9;
        }
        int sfondo_VALORE;
        if (azione_radice == 0) {
            sfondo_VALORE = 0;
        } else if (azione_radice == 1) {
            sfondo_VALORE = voce_VALORE.fileAperto.posizione;
        } else if (azione_radice == 2) {
            sfondo_VALORE = voce_VALORE.fileAperto.dati.length;
        } else {
            return -22;
        }
        int nuovaPosizione = sfondo_VALORE + distanza;
        if (nuovaPosizione < 0) {
            return -22;
        }
        voce_VALORE.fileAperto.posizione = nuovaPosizione;
        return nuovaPosizione;
    }

    public int Chiudi(int INDICE) {
        descrittore_voce voce_VALORE = vociDeiDescrittori.remove(Integer.valueOf(INDICE));
        if (voce_VALORE == null) {
            return -9;
        }
        voce_VALORE.fileAperto.fonti_CONTA_NUMERI--;
        return 0;
    }

    public int descrittoreClonato(int INDICE, int numeroMinimo) {
        descrittore_voce voce_VALORE = vociDeiDescrittori.get(Integer.valueOf(INDICE));
        if (voce_VALORE == null) {
            return -9;
        }
        int Nuovo_numero = vuota_INDICE(numeroMinimo);
        if (Nuovo_numero < 0) {
            return -24;
        }
        voce_VALORE.fileAperto.fonti_CONTA_NUMERI++;
        vociDeiDescrittori.put(Integer.valueOf(Nuovo_numero), new descrittore_voce(voce_VALORE.fileAperto));
        return Nuovo_numero;
    }

    public int duplicaNellaPosizione(int INDICE, int Nuovo_numero) {
        if (INDICE == Nuovo_numero) {
            return vociDeiDescrittori.containsKey(Integer.valueOf(INDICE)) ? INDICE : -9;
        }
        if (Nuovo_numero < 0 || Nuovo_numero >= descrittoreMassimo) {
            return -9;
        }
        descrittore_voce originale = vociDeiDescrittori.get(Integer.valueOf(INDICE));
        if (originale == null) {
            return -9;
        }
        if (vociDeiDescrittori.containsKey(Integer.valueOf(Nuovo_numero))) {
            Chiudi(Nuovo_numero);
        }
        originale.fileAperto.fonti_CONTA_NUMERI++;
        vociDeiDescrittori.put(Integer.valueOf(Nuovo_numero), new descrittore_voce(originale.fileAperto));
        return Nuovo_numero;
    }

    public int attivaChiusuraAllaEsecuzione(int INDICE, boolean VALORE) {
        descrittore_voce voce_VALORE = vociDeiDescrittori.get(Integer.valueOf(INDICE));
        if (voce_VALORE == null) {
            return -9;
        }
        voce_VALORE.chiudiAllaEsecuzione = VALORE;
        return 0;
    }

    public int valoreDiChiusuraAllaEsecuzione(int INDICE) {
        descrittore_voce voce_VALORE = vociDeiDescrittori.get(Integer.valueOf(INDICE));
        if (voce_VALORE == null) {
            return -9;
        }
        return voce_VALORE.chiudiAllaEsecuzione ? 1 : 0;
    }

    public File_info msinfo32_exe(int INDICE) {
        if (INDICE >= 0 && INDICE <= 2) {
            return new File_info(0, 0020666);
        }
        descrittore_voce voce_VALORE = vociDeiDescrittori.get(Integer.valueOf(INDICE));
        if (voce_VALORE == null) {
            return null;
        }
        return new File_info(voce_VALORE.fileAperto.dati.length, 0100444);
    }

    public void chiudiAllaEsecuzione() {
        Integer[] numero_elenco = vociDeiDescrittori.keySet().toArray(new Integer[0]);
        for (Integer INDICE : numero_elenco) {
            descrittore_voce voce_VALORE = vociDeiDescrittori.get(INDICE);
            if (voce_VALORE != null && voce_VALORE.chiudiAllaEsecuzione) {
                Chiudi(INDICE.intValue());
            }
        }
    }

    public boolean reparto_IT_aperto(int INDICE) {
        return vociDeiDescrittori.containsKey(Integer.valueOf(INDICE));
    }

    public File_descrittore_tabella clone_VALORE() {
        File_descrittore_tabella risultato = new File_descrittore_tabella(file_system);
        for (Map.Entry<Integer, descrittore_voce> voce_VALORE : vociDeiDescrittori.entrySet()) {
            voce_VALORE.getValue().fileAperto.fonti_CONTA_NUMERI++;
            descrittore_voce nuovoDescrittore = new descrittore_voce(voce_VALORE.getValue().fileAperto);
            nuovoDescrittore.chiudiAllaEsecuzione = voce_VALORE.getValue().chiudiAllaEsecuzione;
            risultato.vociDeiDescrittori.put(voce_VALORE.getKey(), nuovoDescrittore);
        }
        return risultato;
    }

    private int vuota_INDICE(int numeroMinimo) {
        for (int INDICE = Math.max(0, numeroMinimo); INDICE < descrittoreMassimo; INDICE++) {
            if (!vociDeiDescrittori.containsKey(Integer.valueOf(INDICE))) {
                return INDICE;
            }
        }
        return -1;
    }
}
