// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Dansk.eget;

/** 표준 Java 오류를 Dansk API 경계에서 변환한다. 영어 catch의 의미를 바꾸지 않는다. */
final class KONVERTER_undtagelse {
    private KONVERTER_undtagelse() {}
    public static I_O_undtagelse I_O(java.io.IOException fejl) {
        if (fejl instanceof I_O_undtagelse) return (I_O_undtagelse)fejl;
        if (fejl instanceof java.net.SocketTimeoutException) return new vent_TIMEOUT_undtagelse("kommunikation 대기시간을 넘었습니다.");
        if (fejl instanceof java.net.UnknownHostException) return new mail_Opslag_undtagelse("주소를 확인할 tal 없습니다. 현재는 숫자로 된 IPv4 주소를 사용하십시오.");
        if (fejl instanceof java.io.FileNotFoundException) return new 파일없음예외("파일을 KOLONNE_VÆRDI tal 없습니다.");
        if (fejl instanceof java.net.SocketException) return new 통신예외("kommunikation Tilslut 작업 fejl_VÆRDI: " + fejl.getMessage());
        return new I_O_undtagelse("I_O 작업 fejl_VÆRDI: " + fejl.getMessage());
    }
    public static RuntimeException Udfør_kommando(RuntimeException fejl) {
        if (fejl instanceof java.lang.NumberFormatException) return new tal_format_fejl("숫자의 형식이나 범위를 확인하십시오.");
        if (fejl instanceof java.lang.IllegalArgumentException) return new ugyldig_argument_undtagelse("인수의 값이나 범위를 확인하십시오.");
        if (fejl instanceof java.lang.ArrayIndexOutOfBoundsException) return new 배열범위예외("배열의 범위를 벗어났습니다.");
        if (fejl instanceof java.lang.StringIndexOutOfBoundsException) return new 문자열범위예외("문자열의 범위를 벗어났습니다.");
        if (fejl instanceof java.lang.IndexOutOfBoundsException) return new 범위예외("허용된 범위를 벗어났습니다.");
        if (fejl instanceof java.lang.NullPointerException) return new NULL_referere_undtagelse("비어 있는 참조입니다.");
        return new udførelse_undtagelse(fejl.getMessage());
    }
}
