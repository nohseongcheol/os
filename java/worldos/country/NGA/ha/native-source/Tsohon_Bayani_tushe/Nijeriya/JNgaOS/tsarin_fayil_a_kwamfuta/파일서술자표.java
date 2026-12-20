// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nijeriya.JNgaOS.tsarin_fayil_a_kwamfuta;

import java.util.HashMap;
import java.util.Map;

/** 과정마다 독립적인 서술자와 공유 가능한 열린 Fayil 설명을 유지한다. */
public final class 파일서술자표 {
    private static final int 최대서술자 = 32;

    private static final class 서술자 {
        private final tsarin_fayil_a_kwamfuta.열린파일 열린파일;
        private boolean 실행시닫기;

        서술자(tsarin_fayil_a_kwamfuta.열린파일 열린파일) {
            this.열린파일 = 열린파일;
        }
    }

    private final tsarin_fayil_a_kwamfuta tsarin_fayil_a_kwamfuta;
    private final Map<Integer, 서술자> 서술자들 = new HashMap<Integer, 서술자>();

    public 파일서술자표(tsarin_fayil_a_kwamfuta tsarin_fayil_a_kwamfuta) {
        this.tsarin_fayil_a_kwamfuta = tsarin_fayil_a_kwamfuta;
    }

    public int Buɗe(String Suna) {
        tsarin_fayil_a_kwamfuta.열린파일 열린파일 = tsarin_fayil_a_kwamfuta.Buɗe(Suna);
        if (열린파일 == null) {
            return -2;
        }
        int Indes = holoko_Indes(3);
        if (Indes < 0) {
            return -24;
        }
        서술자들.put(Integer.valueOf(Indes), new 서술자(열린파일));
        return Indes;
    }

    public int Yi_Karatu(int Indes, byte[] 받을곳, int Girma) {
        서술자 Mashigar_bayanai_Daraja = 서술자들.get(Integer.valueOf(Indes));
        if (Mashigar_bayanai_Daraja == null) {
            return -9;
        }
        if (Girma < 0 || Girma > 받을곳.length) {
            return -22;
        }
        int 남음 = Mashigar_bayanai_Daraja.열린파일.Tarin_bayani.length - Mashigar_bayanai_Daraja.열린파일.위치;
        int 읽을크기 = Math.min(Girma, Math.max(남음, 0));
        System.arraycopy(Mashigar_bayanai_Daraja.열린파일.Tarin_bayani, Mashigar_bayanai_Daraja.열린파일.위치, 받을곳, 0, 읽을크기);
        Mashigar_bayanai_Daraja.열린파일.위치 += 읽을크기;
        return 읽을크기;
    }

    public int 위치옮기기(int Indes, int nisa, int 기준) {
        서술자 Mashigar_bayanai_Daraja = 서술자들.get(Integer.valueOf(Indes));
        if (Mashigar_bayanai_Daraja == null) {
            return -9;
        }
        int Bi_bango_Daraja;
        if (기준 == 0) {
            Bi_bango_Daraja = 0;
        } else if (기준 == 1) {
            Bi_bango_Daraja = Mashigar_bayanai_Daraja.열린파일.위치;
        } else if (기준 == 2) {
            Bi_bango_Daraja = Mashigar_bayanai_Daraja.열린파일.Tarin_bayani.length;
        } else {
            return -22;
        }
        int 새위치 = Bi_bango_Daraja + nisa;
        if (새위치 < 0) {
            return -22;
        }
        Mashigar_bayanai_Daraja.열린파일.위치 = 새위치;
        return 새위치;
    }

    public int Rufe(int Indes) {
        서술자 Mashigar_bayanai_Daraja = 서술자들.remove(Integer.valueOf(Indes));
        if (Mashigar_bayanai_Daraja == null) {
            return -9;
        }
        Mashigar_bayanai_Daraja.열린파일.참조수--;
        return 0;
    }

    public int 복제서술자(int Indes, int 최소번호) {
        서술자 Mashigar_bayanai_Daraja = 서술자들.get(Integer.valueOf(Indes));
        if (Mashigar_bayanai_Daraja == null) {
            return -9;
        }
        int 새번호 = holoko_Indes(최소번호);
        if (새번호 < 0) {
            return -24;
        }
        Mashigar_bayanai_Daraja.열린파일.참조수++;
        서술자들.put(Integer.valueOf(새번호), new 서술자(Mashigar_bayanai_Daraja.열린파일));
        return 새번호;
    }

    public int 지정복제(int Indes, int 새번호) {
        if (Indes == 새번호) {
            return 서술자들.containsKey(Integer.valueOf(Indes)) ? Indes : -9;
        }
        if (새번호 < 0 || 새번호 >= 최대서술자) {
            return -9;
        }
        서술자 원본 = 서술자들.get(Integer.valueOf(Indes));
        if (원본 == null) {
            return -9;
        }
        if (서술자들.containsKey(Integer.valueOf(새번호))) {
            Rufe(새번호);
        }
        원본.열린파일.참조수++;
        서술자들.put(Integer.valueOf(새번호), new 서술자(원본.열린파일));
        return 새번호;
    }

    public int 실행시닫기설정(int Indes, boolean Daraja) {
        서술자 Mashigar_bayanai_Daraja = 서술자들.get(Integer.valueOf(Indes));
        if (Mashigar_bayanai_Daraja == null) {
            return -9;
        }
        Mashigar_bayanai_Daraja.실행시닫기 = Daraja;
        return 0;
    }

    public int 실행시닫기값(int Indes) {
        서술자 Mashigar_bayanai_Daraja = 서술자들.get(Integer.valueOf(Indes));
        if (Mashigar_bayanai_Daraja == null) {
            return -9;
        }
        return Mashigar_bayanai_Daraja.실행시닫기 ? 1 : 0;
    }

    public Fayil_bayani msinfo32_exe(int Indes) {
        if (Indes >= 0 && Indes <= 2) {
            return new Fayil_bayani(0, 0020666);
        }
        서술자 Mashigar_bayanai_Daraja = 서술자들.get(Integer.valueOf(Indes));
        if (Mashigar_bayanai_Daraja == null) {
            return null;
        }
        return new Fayil_bayani(Mashigar_bayanai_Daraja.열린파일.Tarin_bayani.length, 0100444);
    }

    public void 실행시닫기() {
        Integer[] 번호들 = 서술자들.keySet().toArray(new Integer[0]);
        for (Integer Indes : 번호들) {
            서술자 Mashigar_bayanai_Daraja = 서술자들.get(Indes);
            if (Mashigar_bayanai_Daraja != null && Mashigar_bayanai_Daraja.실행시닫기) {
                Rufe(Indes.intValue());
            }
        }
    }

    public boolean kimiyar_bayanai_buɗe(int Indes) {
        return 서술자들.containsKey(Integer.valueOf(Indes));
    }

    public 파일서술자표 복제() {
        파일서술자표 결과 = new 파일서술자표(tsarin_fayil_a_kwamfuta);
        for (Map.Entry<Integer, 서술자> Mashigar_bayanai_Daraja : 서술자들.entrySet()) {
            Mashigar_bayanai_Daraja.getValue().열린파일.참조수++;
            서술자 새서술자 = new 서술자(Mashigar_bayanai_Daraja.getValue().열린파일);
            새서술자.실행시닫기 = Mashigar_bayanai_Daraja.getValue().실행시닫기;
            결과.서술자들.put(Mashigar_bayanai_Daraja.getKey(), 새서술자);
        }
        return 결과;
    }

    private int holoko_Indes(int 최소번호) {
        for (int Indes = Math.max(0, 최소번호); Indes < 최대서술자; Indes++) {
            if (!서술자들.containsKey(Integer.valueOf(Indes))) {
                return Indes;
            }
        }
        return -1;
    }
}
