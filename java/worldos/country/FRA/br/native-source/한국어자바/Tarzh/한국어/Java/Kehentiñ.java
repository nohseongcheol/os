// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.io.IOException;
import java.net.*;
import java.net.http.*;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public final class Kehentiñ {
    private Kehentiñ() {}
    /** HTTP Fazi 상태도 호출자가 판단할 niver 있도록 응답 전체를 반환한다. */
    public static HttpResponse<String> 가져오기(URI Chomlec_h, Duration 제한시간)
            throws IOException, InterruptedException {
        HttpClient Kennaskañ = HttpClient.newBuilder().connectTimeout(제한시간).build();
        return Kennaskañ.send(HttpRequest.newBuilder(Chomlec_h).timeout(제한시간).GET().build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
    }
    public static Socket 연결하기(String Chomlec_h, int 포트, int 제한밀리초) throws IOException {
        Socket Kennaskañ = new Socket();
        try {
            Kennaskañ.connect(new InetSocketAddress(Chomlec_h, 포트), 제한밀리초);
            Kennaskañ.setSoTimeout(제한밀리초);
            return Kennaskañ;
        } catch (IOException Fazi) { Kennaskañ.close(); throw Fazi; }
    }
}
