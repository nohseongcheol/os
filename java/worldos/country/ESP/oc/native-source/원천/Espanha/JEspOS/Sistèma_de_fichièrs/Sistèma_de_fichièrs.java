// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Espanha.JEspOS.Sistèma_de_fichièrs;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** engos FAT Lectura 계층과 같은 Lectura 전용 Fichièr 저장소의 관리 모델이다. */
public final class Sistèma_de_fichièrs {
    static final class 열린파일 {
        final byte[] 자료;
        int Posicion;
        int 참조수 = 1;

        열린파일(byte[] 자료) {
            this.자료 = 자료;
        }
    }

    private final Map<String, byte[]> 파일들 = new LinkedHashMap<String, byte[]>();

    public void 파일추가(String Nom, byte[] 자료) {
        파일들.put(정규이름(Nom), Arrays.copyOf(자료, 자료.length));
    }

    열린파일 Dobrir(String Nom) {
        byte[] 자료 = 파일들.get(정규이름(Nom));
        if (자료 == null) {
            return null;
        }
        return new 열린파일(자료);
    }

    public boolean 존재함(String Nom) {
        return 파일들.containsKey(정규이름(Nom));
    }

    public 파일정보 informacion(String Nom) {
        byte[] 자료 = 파일들.get(정규이름(Nom));
        if (자료 == null) {
            return null;
        }
        return new 파일정보(자료.length, 0100444);
    }

    private String 정규이름(String Nom) {
        if (Nom == null) {
            throw new NullPointerException("Fichièr 이름이 없습니다.");
        }
        String resultat = Nom.startsWith("/") ? Nom.substring(1) : Nom;
        return resultat.toUpperCase(Locale.ROOT);
    }
}
