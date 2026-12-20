// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.io.IOException;
import java.net.*;
import java.net.http.*;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public final class Poledišano {
    private Poledišano() {}
    /** HTTP Phošo 상태도 호출자가 판단할 수 있도록 fetola 전체를 반환한다. */
    public static HttpResponse<String> 가져오기(URI atrese, Duration 제한시간)
            throws IOException, InterruptedException {
        HttpClient Ikgokaganye = HttpClient.newBuilder().connectTimeout(제한시간).build();
        return Ikgokaganye.send(HttpRequest.newBuilder(atrese).timeout(제한시간).GET().build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
    }
    public static Socket 연결하기(String atrese, int 포트, int 제한밀리초) throws IOException {
        Socket Ikgokaganye = new Socket();
        try {
            Ikgokaganye.connect(new InetSocketAddress(atrese, 포트), 제한밀리초);
            Ikgokaganye.setSoTimeout(제한밀리초);
            return Ikgokaganye;
        } catch (IOException Phošo) { Ikgokaganye.close(); throw Phošo; }
    }
}
