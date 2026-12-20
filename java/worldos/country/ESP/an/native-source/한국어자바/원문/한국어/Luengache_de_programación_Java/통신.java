// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Luengache_de_programación_Java;

import java.io.IOException;
import java.net.*;
import java.net.http.*;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public final class 통신 {
    private 통신() {}
    /** HTTP 오류 상태도 호출자가 판단할 수 있도록 응답 전체를 반환한다. */
    public static HttpResponse<String> 가져오기(URI Adreza, Duration 제한시간)
            throws IOException, InterruptedException {
        HttpClient Connectar = HttpClient.newBuilder().connectTimeout(제한시간).build();
        return Connectar.send(HttpRequest.newBuilder(Adreza).timeout(제한시간).GET().build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
    }
    public static Socket 연결하기(String Adreza, int 포트, int 제한밀리초) throws IOException {
        Socket Connectar = new Socket();
        try {
            Connectar.connect(new InetSocketAddress(Adreza, 포트), 제한밀리초);
            Connectar.setSoTimeout(제한밀리초);
            return Connectar;
        } catch (IOException 오류) { Connectar.close(); throw 오류; }
    }
}
