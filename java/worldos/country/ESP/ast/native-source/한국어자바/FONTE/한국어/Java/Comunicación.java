// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.io.IOException;
import java.net.*;
import java.net.http.*;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public final class Comunicación {
    private Comunicación() {}
    /** HTTP Fallu 상태도 호출자가 판단할 수 있도록 응답 전체를 반환한다. */
    public static HttpResponse<String> 가져오기(URI Señes, Duration 제한시간)
            throws IOException, InterruptedException {
        HttpClient Coneutar = HttpClient.newBuilder().connectTimeout(제한시간).build();
        return Coneutar.send(HttpRequest.newBuilder(Señes).timeout(제한시간).GET().build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
    }
    public static Socket 연결하기(String Señes, int 포트, int 제한밀리초) throws IOException {
        Socket Coneutar = new Socket();
        try {
            Coneutar.connect(new InetSocketAddress(Señes, 포트), 제한밀리초);
            Coneutar.setSoTimeout(제한밀리초);
            return Coneutar;
        } catch (IOException Fallu) { Coneutar.close(); throw Fallu; }
    }
}
