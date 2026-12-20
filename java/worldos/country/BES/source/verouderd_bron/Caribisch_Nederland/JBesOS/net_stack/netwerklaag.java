// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Caribisch_Nederland.JBesOS.net_stack;

import java.util.HashMap;
import java.util.Map;

/** Ethernet, ARP, IPv4, ICMP, UDP, TCP ontvangen_WAARDE 분배를 한곳에서 관리한다. */
public final class netwerklaag {
    @FunctionalInterface
    public interface gegevensafhandelaar {
        void Proces_WAARDE_invoer(byte[] gegevens, int starten, int tijdsduur_WAARDE);
    }

    private final Map<Integer, gegevensafhandelaar> Ethernetafhandelaar = new HashMap<Integer, gegevensafhandelaar>();
    private final Map<Integer, gegevensafhandelaar> Internetprotocolafhandelaar = new HashMap<Integer, gegevensafhandelaar>();
    private final Map<Integer, gegevensafhandelaar> verwerkGebruikersdataeenheid = new HashMap<Integer, gegevensafhandelaar>();
    private final Map<Integer, gegevensafhandelaar> TCPAfhandelaar = new HashMap<Integer, gegevensafhandelaar>();

    public void register_Ethernet(int soort_WAARDE, gegevensafhandelaar Afhandelaar) {
        Ethernetafhandelaar.put(Integer.valueOf(soort_WAARDE & 0xffff), Afhandelaar);
    }

    public void register_IP(int contractwaarde, gegevensafhandelaar Afhandelaar) {
        Internetprotocolafhandelaar.put(Integer.valueOf(contractwaarde & 0xff), Afhandelaar);
    }

    public void register_gebruiker_gegevens_les(int hardware_poort, gegevensafhandelaar Afhandelaar) {
        verwerkGebruikersdataeenheid.put(Integer.valueOf(hardware_poort & 0xffff), Afhandelaar);
    }

    public void registreerTCPAfhandeling(int hardware_poort, gegevensafhandelaar Afhandelaar) {
        TCPAfhandelaar.put(Integer.valueOf(hardware_poort & 0xffff), Afhandelaar);
    }

    public boolean ontvangen_Ethernet(byte[] frame_INDEX) {
        if (!net_Hulpprogramma_s.informatie_Ethernet_frame(frame_INDEX)) {
            return false;
        }
        int soort_WAARDE = net_Hulpprogramma_s.Ethernet_HOOFDLETTERS_protocol(frame_INDEX);
        gegevensafhandelaar RechtstreekseAfhandelaar = Ethernetafhandelaar.get(Integer.valueOf(soort_WAARDE));
        if (RechtstreekseAfhandelaar != null) {
            RechtstreekseAfhandelaar.Proces_WAARDE_invoer(frame_INDEX, 14, frame_INDEX.length - 14);
            return true;
        }
        return soort_WAARDE == 0x0800 && ontvangen_mesh_pakket(frame_INDEX, 14);
    }

    private boolean ontvangen_mesh_pakket(byte[] gegevens, int starten) {
        if (!net_Hulpprogramma_s.informatie_FPA_4_protocol(gegevens, starten)) {
            return false;
        }
        int header_tijdsduur = (gegevens[starten] & 0x0f) * 4;
        int totaal_tijdsduur = net_Hulpprogramma_s.kortGetalInBigEndian(gegevens, starten + 2);
        if (totaal_tijdsduur < header_tijdsduur || starten + totaal_tijdsduur > gegevens.length) {
            return false;
        }
        int contractwaarde = gegevens[starten + 9] & 0xff;
        int Inhoud_START = starten + header_tijdsduur;
        int Inhoud_tijdsduur = totaal_tijdsduur - header_tijdsduur;
        gegevensafhandelaar RechtstreekseAfhandelaar = Internetprotocolafhandelaar.get(Integer.valueOf(contractwaarde));
        if (RechtstreekseAfhandelaar != null) {
            RechtstreekseAfhandelaar.Proces_WAARDE_invoer(gegevens, Inhoud_START, Inhoud_tijdsduur);
            return true;
        }
        if (Inhoud_tijdsduur < 4) {
            return false;
        }
        int doel_poortnummer = net_Hulpprogramma_s.kortGetalInBigEndian(gegevens, Inhoud_START + 2);
        Map<Integer, gegevensafhandelaar> poort_tabel = contractwaarde == 17 ? verwerkGebruikersdataeenheid : contractwaarde == 6 ? TCPAfhandelaar : null;
        if (poort_tabel == null) {
            return false;
        }
        gegevensafhandelaar poortafhandelaar = poort_tabel.get(Integer.valueOf(doel_poortnummer));
        if (poortafhandelaar == null) {
            return false;
        }
        poortafhandelaar.Proces_WAARDE_invoer(gegevens, Inhoud_START, Inhoud_tijdsduur);
        return true;
    }
}

