// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Italiano.nativo.connessione;
import Italiano.nativo.ArgomentiDiEsecuzione;
import Italiano.nativo.datagramma_Canale;
import Italiano.nativo.Caratteri;
import Italiano.nativo.uscitaTesto;
import Italiano.nativo.Verifiche;
import Italiano.nativo.flusso_di_input;
import Italiano.nativo.I_O_eccezione;

public class EsempioRete {
    public static void avvia() throws I_O_eccezione {
        // host: python3 strumenti/예제되돌림.py --tcp-port 9000 --udp-port 9001
        connessione Connetti = connessione.Apri("10.0.2.2", Caratteri.analizzare_intero(ArgomentiDiEsecuzione.testo(0)));
        try {
            Connetti.TIMEOUT(700);
            byte[] documento = Caratteri.codificare("JAVA TCP Italiano\n");
            Connetti.uscitaTesto().Scrittura(documento);
            flusso_di_input input_VALORE = Connetti.input_VALORE();
            for (int numero = 0; numero < Caratteri.byte_CONTA_NUMERI(documento); numero++) {
                Verifiche.richiediCondizione(input_VALORE.Lettura() == (documento[numero] & 255), "TCP replica 불일치");
            }
        } finally { Connetti.Chiudi(); }
        datagramma_Canale endpoint = datagramma_Canale.Apri(0);
        try {
            endpoint.TIMEOUT(700);
            endpoint.inviare("10.0.2.2", Caratteri.analizzare_intero(ArgomentiDiEsecuzione.testo(1)), "JAVA UDP Italiano");
            Verifiche.richiediCondizione(Caratteri.testoDiUguaglianza(endpoint.ricevere(), "JAVA UDP Italiano"), "UDP replica 불일치");
        } finally { endpoint.Chiudi(); }
        uscitaTesto.scrivere_riga("JAVA rete_informatica verificare: TCP UDP Italiano");
    }
}
