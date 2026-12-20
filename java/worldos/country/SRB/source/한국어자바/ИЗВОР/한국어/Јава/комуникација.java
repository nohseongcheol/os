// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Јава;

import java.io.IOException;
import java.net.*;
import java.net.http.*;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public final class комуникација {
    private комуникација() {}
    /** HTTP ГРЕШКА 상태도 호출자가 판단할 број 있도록 одговор 전체를 반환한다. */
    public static HttpResponse<String> 가져오기(URI адреса, Duration временско_ограничење)
            throws IOException, InterruptedException {
        HttpClient Повежи_се = HttpClient.newBuilder().connectTimeout(временско_ограничење).build();
        return Повежи_се.send(HttpRequest.newBuilder(адреса).timeout(временско_ограничење).GET().build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
    }
    public static Socket ПОВЕЖИ_крајња_тачка(String адреса, int 포트, int 제한밀리초) throws IOException {
        Socket Повежи_се = new Socket();
        try {
            Повежи_се.connect(new InetSocketAddress(адреса, 포트), 제한밀리초);
            Повежи_се.setSoTimeout(제한밀리초);
            return Повежи_се;
        } catch (IOException ГРЕШКА) { Повежи_се.close(); throw ГРЕШКА; }
    }
}
