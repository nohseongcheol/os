// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Italiano.nativo.*;

/** 동일 바이트코드를 OpenJDK와 nativo JVM에서 실행하는 comunicazione 계약 prove. */
public class VerificaComunicazioneInCoreano {
    public static void main(String[] argomenti) throws I_O_eccezione {
        porta_di_ricezione porta_VALORE = connessione_trasporto.apriRicevitore(0);
        connessione guest_VALORE = connessione_trasporto.Apri("127.0.0.1", porta_VALORE.numero_di_porta());
        connessione proprietario_identificatore = porta_VALORE.ricevere();
        guest_VALORE.TIMEOUT(200); proprietario_identificatore.TIMEOUT(200);
        Verifiche.richiediCondizione(guest_VALORE.connessioneStabilita() && !guest_VALORE.reparto_IT_chiusa(), "Connetti Stato_VALORE");
        Verifiche.richiediCondizione(proprietario_identificatore.numero_di_porta() == guest_VALORE.locale_numero_di_porta(), "peer_VALORE numero_di_porta");
        Verifiche.richiediCondizione(guest_VALORE.numero_di_porta() == proprietario_identificatore.locale_numero_di_porta(), "locale_Scope numero_di_porta");
        flusso_di_input input_VALORE = proprietario_identificatore.input_VALORE(); flusso_di_output output_pagina = guest_VALORE.uscitaTesto();
        byte[] documento = Caratteri.codificare("한글 Stream_VALORE");
        output_pagina.Scrittura(documento, 0, documento.length); output_pagina.emettiValore();
        byte[] RICEV_SCAD_SMS = new byte[documento.length];
        int numeroLetto = 0;
        while (numeroLetto < RICEV_SCAD_SMS.length) {
            int letturaSupplementare = input_VALORE.Lettura(RICEV_SCAD_SMS, numeroLetto, RICEV_SCAD_SMS.length - numeroLetto);
            Verifiche.richiediCondizione(letturaSupplementare > 0, "예상하지 않은 file estremoFinale"); numeroLetto += letturaSupplementare;
        }
        Verifiche.richiediCondizione(Caratteri.testoDiUguaglianza(Caratteri.decifrare_dati(RICEV_SCAD_SMS), "한글 Stream_VALORE"), "sottoparte 읽기와 Scrittura");
        output_pagina.Scrittura(new byte[] {17, 18});
        byte[] leggiInteroA16Bit = new byte[2];
        int primaLettura = input_VALORE.Lettura(leggiInteroA16Bit);
        Verifiche.richiediCondizione(primaLettura > 0 && leggiInteroA16Bit[0] == 17, "array_VALORE Lettura");
        if (primaLettura == 1) leggiInteroA16Bit[1] = (byte)input_VALORE.Lettura();
        Verifiche.richiediCondizione(leggiInteroA16Bit[1] == 18, "valoreDelResto Lettura");
        proprietario_identificatore.uscitaTesto().Scrittura(255);
        Verifiche.richiediCondizione(guest_VALORE.input_VALORE().Lettura() == 255, "Codifica_VALORE 없는 한 byte_VALORE");
        output_pagina.Chiudi();
        Verifiche.richiediCondizione(guest_VALORE.reparto_IT_chiusa() && input_VALORE.Lettura() == -1, "닫기와 file estremoFinale");
        input_VALORE.Chiudi(); Verifiche.richiediCondizione(proprietario_identificatore.reparto_IT_chiusa(), "input_VALORE Stream_VALORE Chiudi");
        guest_VALORE.Chiudi(); proprietario_identificatore.Chiudi();
        porta_VALORE.TIMEOUT(15);
        boolean esecuzione_TIMEOUT = false;
        try { porta_VALORE.ricevere(); } catch (aspetta_TIMEOUT_eccezione erroreAtteso) { esecuzione_TIMEOUT = true; }
        Verifiche.richiediCondizione(esecuzione_TIMEOUT, "ricevere_VALORE TIMEOUT");
        porta_VALORE.Chiudi(); Verifiche.richiediCondizione(porta_VALORE.reparto_IT_chiusa(), "porta_di_ricezione Chiudi");
        datagramma_Canale estremoRicevente = datagramma_Canale.Apri(0), estremoTrasmittente = datagramma_Canale.Apri(0);
        estremoRicevente.TIMEOUT(200);
        estremoTrasmittente.inviare("127.0.0.1", estremoRicevente.numero_di_porta(), "datagramma 한글");
        Verifiche.richiediCondizione(Caratteri.testoDiUguaglianza(estremoRicevente.ricevere(), "datagramma 한글"), "datagramma 송수신");
        estremoTrasmittente.Chiudi(); estremoRicevente.Chiudi();
        Verifiche.richiediCondizione(estremoTrasmittente.reparto_IT_chiusa() && estremoRicevente.reparto_IT_chiusa(), "datagramma Chiudi");
        uscitaTesto.scrivere_riga("Italiano comunicazione verificare: Connetti datagramma Stream_VALORE esecuzione_TIMEOUT Chiudi");
    }
}
