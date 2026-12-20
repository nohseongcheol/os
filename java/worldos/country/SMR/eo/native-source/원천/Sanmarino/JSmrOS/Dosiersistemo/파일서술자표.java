// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Sanmarino.JSmrOS.Dosiersistemo;

import java.util.HashMap;
import java.util.Map;

/** 과정마다 독립적인 서술자와 공유 가능한 열린 Dosiero 설명을 유지한다. */
public final class 파일서술자표 {
    private static final int 최대서술자 = 32;

    private static final class 서술자 {
        private final Dosiersistemo.열린파일 열린파일;
        private boolean 실행시닫기;

        서술자(Dosiersistemo.열린파일 열린파일) {
            this.열린파일 = 열린파일;
        }
    }

    private final Dosiersistemo Dosiersistemo;
    private final Map<Integer, 서술자> 서술자들 = new HashMap<Integer, 서술자>();

    public 파일서술자표(Dosiersistemo Dosiersistemo) {
        this.Dosiersistemo = Dosiersistemo;
    }

    public int Malfermu(String Nomo) {
        Dosiersistemo.열린파일 열린파일 = Dosiersistemo.Malfermu(Nomo);
        if (열린파일 == null) {
            return -2;
        }
        int indekso = 빈번호(3);
        if (indekso < 0) {
            return -24;
        }
        서술자들.put(Integer.valueOf(indekso), new 서술자(열린파일));
        return indekso;
    }

    public int Lego(int indekso, byte[] 받을곳, int Amplekso) {
        서술자 항목 = 서술자들.get(Integer.valueOf(indekso));
        if (항목 == null) {
            return -9;
        }
        if (Amplekso < 0 || Amplekso > 받을곳.length) {
            return -22;
        }
        int 남음 = 항목.열린파일.datumo.length - 항목.열린파일.pozicio;
        int 읽을크기 = Math.min(Amplekso, Math.max(남음, 0));
        System.arraycopy(항목.열린파일.datumo, 항목.열린파일.pozicio, 받을곳, 0, 읽을크기);
        항목.열린파일.pozicio += 읽을크기;
        return 읽을크기;
    }

    public int 위치옮기기(int indekso, int distanco, int 기준) {
        서술자 항목 = 서술자들.get(Integer.valueOf(indekso));
        if (항목 == null) {
            return -9;
        }
        int fono;
        if (기준 == 0) {
            fono = 0;
        } else if (기준 == 1) {
            fono = 항목.열린파일.pozicio;
        } else if (기준 == 2) {
            fono = 항목.열린파일.datumo.length;
        } else {
            return -22;
        }
        int 새위치 = fono + distanco;
        if (새위치 < 0) {
            return -22;
        }
        항목.열린파일.pozicio = 새위치;
        return 새위치;
    }

    public int Fermu(int indekso) {
        서술자 항목 = 서술자들.remove(Integer.valueOf(indekso));
        if (항목 == null) {
            return -9;
        }
        항목.열린파일.참조수--;
        return 0;
    }

    public int 복제서술자(int indekso, int 최소번호) {
        서술자 항목 = 서술자들.get(Integer.valueOf(indekso));
        if (항목 == null) {
            return -9;
        }
        int 새번호 = 빈번호(최소번호);
        if (새번호 < 0) {
            return -24;
        }
        항목.열린파일.참조수++;
        서술자들.put(Integer.valueOf(새번호), new 서술자(항목.열린파일));
        return 새번호;
    }

    public int 지정복제(int indekso, int 새번호) {
        if (indekso == 새번호) {
            return 서술자들.containsKey(Integer.valueOf(indekso)) ? indekso : -9;
        }
        if (새번호 < 0 || 새번호 >= 최대서술자) {
            return -9;
        }
        서술자 원본 = 서술자들.get(Integer.valueOf(indekso));
        if (원본 == null) {
            return -9;
        }
        if (서술자들.containsKey(Integer.valueOf(새번호))) {
            Fermu(새번호);
        }
        원본.열린파일.참조수++;
        서술자들.put(Integer.valueOf(새번호), new 서술자(원본.열린파일));
        return 새번호;
    }

    public int 실행시닫기설정(int indekso, boolean Valoro) {
        서술자 항목 = 서술자들.get(Integer.valueOf(indekso));
        if (항목 == null) {
            return -9;
        }
        항목.실행시닫기 = Valoro;
        return 0;
    }

    public int 실행시닫기값(int indekso) {
        서술자 항목 = 서술자들.get(Integer.valueOf(indekso));
        if (항목 == null) {
            return -9;
        }
        return 항목.실행시닫기 ? 1 : 0;
    }

    public 파일정보 정보(int indekso) {
        if (indekso >= 0 && indekso <= 2) {
            return new 파일정보(0, 0020666);
        }
        서술자 항목 = 서술자들.get(Integer.valueOf(indekso));
        if (항목 == null) {
            return null;
        }
        return new 파일정보(항목.열린파일.datumo.length, 0100444);
    }

    public void 실행시닫기() {
        Integer[] 번호들 = 서술자들.keySet().toArray(new Integer[0]);
        for (Integer indekso : 번호들) {
            서술자 항목 = 서술자들.get(indekso);
            if (항목 != null && 항목.실행시닫기) {
                Fermu(indekso.intValue());
            }
        }
    }

    public boolean 열려있음(int indekso) {
        return 서술자들.containsKey(Integer.valueOf(indekso));
    }

    public 파일서술자표 복제() {
        파일서술자표 rezulto = new 파일서술자표(Dosiersistemo);
        for (Map.Entry<Integer, 서술자> 항목 : 서술자들.entrySet()) {
            항목.getValue().열린파일.참조수++;
            서술자 새서술자 = new 서술자(항목.getValue().열린파일);
            새서술자.실행시닫기 = 항목.getValue().실행시닫기;
            rezulto.서술자들.put(항목.getKey(), 새서술자);
        }
        return rezulto;
    }

    private int 빈번호(int 최소번호) {
        for (int indekso = Math.max(0, 최소번호); indekso < 최대서술자; indekso++) {
            if (!서술자들.containsKey(Integer.valueOf(indekso))) {
                return indekso;
            }
        }
        return -1;
    }
}
