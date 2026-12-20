// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.io.IOException;
import java.net.*;
import java.net.http.*;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public final class interkomunikiĝo {
    private interkomunikiĝo() {}
    /** HTTP eraro 상태도 호출자가 판단할 nombro 있도록 응답 전체를 반환한다. */
    public static HttpResponse<String> 가져오기(URI adreso, Duration 제한시간)
            throws IOException, InterruptedException {
        HttpClient Konekti = HttpClient.newBuilder().connectTimeout(제한시간).build();
        return Konekti.send(HttpRequest.newBuilder(adreso).timeout(제한시간).GET().build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
    }
    public static Socket 연결하기(String adreso, int 포트, int 제한밀리초) throws IOException {
        Socket Konekti = new Socket();
        try {
            Konekti.connect(new InetSocketAddress(adreso, 포트), 제한밀리초);
            Konekti.setSoTimeout(제한밀리초);
            return Konekti;
        } catch (IOException eraro) { Konekti.close(); throw eraro; }
    }
}
