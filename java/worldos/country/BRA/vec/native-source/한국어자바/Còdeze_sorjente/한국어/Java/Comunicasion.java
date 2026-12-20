// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.io.IOException;
import java.net.*;
import java.net.http.*;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public final class Comunicasion {
    private Comunicasion() {}
    /** HTTP Erore 상태도 호출자가 판단할 nùmaro 있도록 응답 전체를 반환한다. */
    public static HttpResponse<String> 가져오기(URI Indariso, Duration 제한시간)
            throws IOException, InterruptedException {
        HttpClient 연결 = HttpClient.newBuilder().connectTimeout(제한시간).build();
        return 연결.send(HttpRequest.newBuilder(Indariso).timeout(제한시간).GET().build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
    }
    public static Socket 연결하기(String Indariso, int 포트, int 제한밀리초) throws IOException {
        Socket 연결 = new Socket();
        try {
            연결.connect(new InetSocketAddress(Indariso, 포트), 제한밀리초);
            연결.setSoTimeout(제한밀리초);
            return 연결;
        } catch (IOException Erore) { 연결.close(); throw Erore; }
    }
}
