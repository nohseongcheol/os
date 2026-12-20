// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package An_Rìoghachd_Aonaichte.JGbrOS.siostam_fhaidhlichean;

import java.util.HashMap;
import java.util.Map;

/** 과정마다 독립적인 서술자와 공유 가능한 열린 faidhle 설명을 유지한다. */
public final class 파일서술자표 {
    private static final int 최대서술자 = 32;

    private static final class 서술자 {
        private final siostam_fhaidhlichean.열린파일 열린파일;
        private boolean 실행시닫기;

        서술자(siostam_fhaidhlichean.열린파일 열린파일) {
            this.열린파일 = 열린파일;
        }
    }

    private final siostam_fhaidhlichean siostam_fhaidhlichean;
    private final Map<Integer, 서술자> 서술자들 = new HashMap<Integer, 서술자>();

    public 파일서술자표(siostam_fhaidhlichean siostam_fhaidhlichean) {
        this.siostam_fhaidhlichean = siostam_fhaidhlichean;
    }

    public int fosgail(String Ainm) {
        siostam_fhaidhlichean.열린파일 열린파일 = siostam_fhaidhlichean.fosgail(Ainm);
        if (열린파일 == null) {
            return -2;
        }
        int INDEX = falamh_INDEX(3);
        if (INDEX < 0) {
            return -24;
        }
        서술자들.put(Integer.valueOf(INDEX), new 서술자(열린파일));
        return INDEX;
    }

    public int 읽기(int INDEX, byte[] 받을곳, int atharraich_am_meud) {
        서술자 cur_a_steach_VALUE = 서술자들.get(Integer.valueOf(INDEX));
        if (cur_a_steach_VALUE == null) {
            return -9;
        }
        if (atharraich_am_meud < 0 || atharraich_am_meud > 받을곳.length) {
            return -22;
        }
        int 남음 = cur_a_steach_VALUE.열린파일.dàta.length - cur_a_steach_VALUE.열린파일.suidhich;
        int 읽을크기 = Math.min(atharraich_am_meud, Math.max(남음, 0));
        System.arraycopy(cur_a_steach_VALUE.열린파일.dàta, cur_a_steach_VALUE.열린파일.suidhich, 받을곳, 0, 읽을크기);
        cur_a_steach_VALUE.열린파일.suidhich += 읽을크기;
        return 읽을크기;
    }

    public int gluais_suidhich(int INDEX, int eadar_dhealachadh, int tilg_freumh) {
        서술자 cur_a_steach_VALUE = 서술자들.get(Integer.valueOf(INDEX));
        if (cur_a_steach_VALUE == null) {
            return -9;
        }
        int cùlaibh_VALUE;
        if (tilg_freumh == 0) {
            cùlaibh_VALUE = 0;
        } else if (tilg_freumh == 1) {
            cùlaibh_VALUE = cur_a_steach_VALUE.열린파일.suidhich;
        } else if (tilg_freumh == 2) {
            cùlaibh_VALUE = cur_a_steach_VALUE.열린파일.dàta.length;
        } else {
            return -22;
        }
        int 새위치 = cùlaibh_VALUE + eadar_dhealachadh;
        if (새위치 < 0) {
            return -22;
        }
        cur_a_steach_VALUE.열린파일.suidhich = 새위치;
        return 새위치;
    }

    public int dùin(int INDEX) {
        서술자 cur_a_steach_VALUE = 서술자들.remove(Integer.valueOf(INDEX));
        if (cur_a_steach_VALUE == null) {
            return -9;
        }
        cur_a_steach_VALUE.열린파일.fiosrachadh_COUNT--;
        return 0;
    }

    public int 복제서술자(int INDEX, int 최소번호) {
        서술자 cur_a_steach_VALUE = 서술자들.get(Integer.valueOf(INDEX));
        if (cur_a_steach_VALUE == null) {
            return -9;
        }
        int 새번호 = falamh_INDEX(최소번호);
        if (새번호 < 0) {
            return -24;
        }
        cur_a_steach_VALUE.열린파일.fiosrachadh_COUNT++;
        서술자들.put(Integer.valueOf(새번호), new 서술자(cur_a_steach_VALUE.열린파일));
        return 새번호;
    }

    public int 지정복제(int INDEX, int 새번호) {
        if (INDEX == 새번호) {
            return 서술자들.containsKey(Integer.valueOf(INDEX)) ? INDEX : -9;
        }
        if (새번호 < 0 || 새번호 >= 최대서술자) {
            return -9;
        }
        서술자 원본 = 서술자들.get(Integer.valueOf(INDEX));
        if (원본 == null) {
            return -9;
        }
        if (서술자들.containsKey(Integer.valueOf(새번호))) {
            dùin(새번호);
        }
        원본.열린파일.fiosrachadh_COUNT++;
        서술자들.put(Integer.valueOf(새번호), new 서술자(원본.열린파일));
        return 새번호;
    }

    public int 실행시닫기설정(int INDEX, boolean VALUE) {
        서술자 cur_a_steach_VALUE = 서술자들.get(Integer.valueOf(INDEX));
        if (cur_a_steach_VALUE == null) {
            return -9;
        }
        cur_a_steach_VALUE.실행시닫기 = VALUE;
        return 0;
    }

    public int 실행시닫기값(int INDEX) {
        서술자 cur_a_steach_VALUE = 서술자들.get(Integer.valueOf(INDEX));
        if (cur_a_steach_VALUE == null) {
            return -9;
        }
        return cur_a_steach_VALUE.실행시닫기 ? 1 : 0;
    }

    public faidhle_fios msinfo32_exe(int INDEX) {
        if (INDEX >= 0 && INDEX <= 2) {
            return new faidhle_fios(0, 0020666);
        }
        서술자 cur_a_steach_VALUE = 서술자들.get(Integer.valueOf(INDEX));
        if (cur_a_steach_VALUE == null) {
            return null;
        }
        return new faidhle_fios(cur_a_steach_VALUE.열린파일.dàta.length, 0100444);
    }

    public void 실행시닫기() {
        Integer[] 번호들 = 서술자들.keySet().toArray(new Integer[0]);
        for (Integer INDEX : 번호들) {
            서술자 cur_a_steach_VALUE = 서술자들.get(INDEX);
            if (cur_a_steach_VALUE != null && cur_a_steach_VALUE.실행시닫기) {
                dùin(INDEX.intValue());
            }
        }
    }

    public boolean 열려있음(int INDEX) {
        return 서술자들.containsKey(Integer.valueOf(INDEX));
    }

    public 파일서술자표 복제() {
        파일서술자표 tomhas = new 파일서술자표(siostam_fhaidhlichean);
        for (Map.Entry<Integer, 서술자> cur_a_steach_VALUE : 서술자들.entrySet()) {
            cur_a_steach_VALUE.getValue().열린파일.fiosrachadh_COUNT++;
            서술자 새서술자 = new 서술자(cur_a_steach_VALUE.getValue().열린파일);
            새서술자.실행시닫기 = cur_a_steach_VALUE.getValue().실행시닫기;
            tomhas.서술자들.put(cur_a_steach_VALUE.getKey(), 새서술자);
        }
        return tomhas;
    }

    private int falamh_INDEX(int 최소번호) {
        for (int INDEX = Math.max(0, 최소번호); INDEX < 최대서술자; INDEX++) {
            if (!서술자들.containsKey(Integer.valueOf(INDEX))) {
                return INDEX;
            }
        }
        return -1;
    }
}
