// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.io.IOException;
import java.net.*;
import java.net.http.*;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public final class comunicacion {
    private comunicacion() {}
    /** HTTP ERROR 상태도 호출자가 판단할 수 있도록 응답 전체를 반환한다. */
    public static HttpResponse<String> 가져오기(URI Adreça, Duration 제한시간)
            throws IOException, InterruptedException {
        HttpClient Se_connectar = HttpClient.newBuilder().connectTimeout(제한시간).build();
        return Se_connectar.send(HttpRequest.newBuilder(Adreça).timeout(제한시간).GET().build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
    }
    public static Socket 연결하기(String Adreça, int 포트, int 제한밀리초) throws IOException {
        Socket Se_connectar = new Socket();
        try {
            Se_connectar.connect(new InetSocketAddress(Adreça, 포트), 제한밀리초);
            Se_connectar.setSoTimeout(제한밀리초);
            return Se_connectar;
        } catch (IOException ERROR) { Se_connectar.close(); throw ERROR; }
    }
}
