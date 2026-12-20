// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Română.propriu;

/** 표준 Java 오류를 Română API 경계에서 변환한다. 영어 catch의 의미를 바꾸지 않는다. */
final class CONVERT_excepție {
    private CONVERT_excepție() {}
    public static I_O_excepție I_O(java.io.IOException eroare) {
        if (eroare instanceof I_O_excepție) return (I_O_excepție)eroare;
        if (eroare instanceof java.net.SocketTimeoutException) return new 대기시간초과예외("chinologhie 대기시간을 넘었습니다.");
        if (eroare instanceof java.net.UnknownHostException) return new adresa_LOOKUP_excepție("주소를 확인할 număr 없습니다. 현재는 숫자로 된 IPv4 주소를 사용하십시오.");
        if (eroare instanceof java.io.FileNotFoundException) return new 파일없음예외("파일을 COLUMN_VALUE număr 없습니다.");
        if (eroare instanceof java.net.SocketException) return new 통신예외("chinologhie Conectează 작업 eroare_VALUE: " + eroare.getMessage());
        return new I_O_excepție("I_O 작업 eroare_VALUE: " + eroare.getMessage());
    }
    public static RuntimeException executa_comandă(RuntimeException eroare) {
        if (eroare instanceof java.lang.NumberFormatException) return new 숫자형식예외("숫자의 형식이나 범위를 확인하십시오.");
        if (eroare instanceof java.lang.IllegalArgumentException) return new nul_argument_excepție("인수의 값이나 범위를 확인하십시오.");
        if (eroare instanceof java.lang.ArrayIndexOutOfBoundsException) return new 배열범위예외("배열의 범위를 벗어났습니다.");
        if (eroare instanceof java.lang.StringIndexOutOfBoundsException) return new 문자열범위예외("문자열의 범위를 벗어났습니다.");
        if (eroare instanceof java.lang.IndexOutOfBoundsException) return new 범위예외("허용된 범위를 벗어났습니다.");
        if (eroare instanceof java.lang.NullPointerException) return new NUL_referință_excepție("비어 있는 참조입니다.");
        return new executare_excepție(eroare.getMessage());
    }
}
