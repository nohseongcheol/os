// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package EMzantsi_Afrika.JZafOS.Inethiwekhi_fumba;

import java.util.HashMap;
import java.util.Map;

/** Ethernet, ARP, IPv4, ICMP, UDP, TCP 수신 분배를 한곳에서 관리한다. */
public final class Inethiwekhi_ileya {
    @FunctionalInterface
    public interface 자료처리기 {
        void Inkqubo_ixabiso_ufako_nkcukacha(byte[] iingcombolo, int Phumeza, int ubude_ixabiso);
    }

    private final Map<Integer, 자료처리기> 이더넷처리기 = new HashMap<Integer, 자료처리기>();
    private final Map<Integer, 자료처리기> 상호통신망처리기 = new HashMap<Integer, 자료처리기>();
    private final Map<Integer, 자료처리기> 사용자자료단위처리기 = new HashMap<Integer, 자료처리기>();
    private final Map<Integer, 자료처리기> 전송제어처리기 = new HashMap<Integer, 자료처리기>();

    public void bhalisa_i_Ithanethi(int udidi, 자료처리기 처리기) {
        이더넷처리기.put(Integer.valueOf(udidi & 0xffff), 처리기);
    }

    public void bhalisa_i_IP(int isiganeko_ixabiso, 자료처리기 처리기) {
        상호통신망처리기.put(Integer.valueOf(isiganeko_ixabiso & 0xff), 처리기);
    }

    public void bhalisa_umsebenzisi_iingcombolo_isifundo(int 포트, 자료처리기 처리기) {
        사용자자료단위처리기.put(Integer.valueOf(포트 & 0xffff), 처리기);
    }

    public void bhalisa_ukugqithiswa_kwengcaciso_isilawuli(int 포트, 자료처리기 처리기) {
        전송제어처리기.put(Integer.valueOf(포트 & 0xffff), 처리기);
    }

    public boolean 이더넷받기(byte[] ifreyim_indeksa) {
        if (!Inethiwekhi_Izixhobo.이더넷틀인가(ifreyim_indeksa)) {
            return false;
        }
        int udidi = Inethiwekhi_Izixhobo.이더넷상위규약(ifreyim_indeksa);
        자료처리기 직접처리기 = 이더넷처리기.get(Integer.valueOf(udidi));
        if (직접처리기 != null) {
            직접처리기.Inkqubo_ixabiso_ufako_nkcukacha(ifreyim_indeksa, 14, ifreyim_indeksa.length - 14);
            return true;
        }
        return udidi == 0x0800 && 상호통신망받기(ifreyim_indeksa, 14);
    }

    private boolean 상호통신망받기(byte[] iingcombolo, int Phumeza) {
        if (!Inethiwekhi_Izixhobo.상호통신망규약사판인가(iingcombolo, Phumeza)) {
            return false;
        }
        int Iheda_ubude = (iingcombolo[Phumeza] & 0x0f) * 4;
        int 전체길이 = Inethiwekhi_Izixhobo.큰순서짧은정수(iingcombolo, Phumeza + 2);
        if (전체길이 < Iheda_ubude || Phumeza + 전체길이 > iingcombolo.length) {
            return false;
        }
        int isiganeko_ixabiso = iingcombolo[Phumeza + 9] & 0xff;
        int Isiqulatho_qala = Phumeza + Iheda_ubude;
        int Isiqulatho_ubude = 전체길이 - Iheda_ubude;
        자료처리기 직접처리기 = 상호통신망처리기.get(Integer.valueOf(isiganeko_ixabiso));
        if (직접처리기 != null) {
            직접처리기.Inkqubo_ixabiso_ufako_nkcukacha(iingcombolo, Isiqulatho_qala, Isiqulatho_ubude);
            return true;
        }
        if (Isiqulatho_ubude < 4) {
            return false;
        }
        int 목적포트 = Inethiwekhi_Izixhobo.큰순서짧은정수(iingcombolo, Isiqulatho_qala + 2);
        Map<Integer, 자료처리기> iphothi_itheyibhile = isiganeko_ixabiso == 17 ? 사용자자료단위처리기 : isiganeko_ixabiso == 6 ? 전송제어처리기 : null;
        if (iphothi_itheyibhile == null) {
            return false;
        }
        자료처리기 포트처리기 = iphothi_itheyibhile.get(Integer.valueOf(목적포트));
        if (포트처리기 == null) {
            return false;
        }
        포트처리기.Inkqubo_ixabiso_ufako_nkcukacha(iingcombolo, Isiqulatho_qala, Isiqulatho_ubude);
        return true;
    }
}

