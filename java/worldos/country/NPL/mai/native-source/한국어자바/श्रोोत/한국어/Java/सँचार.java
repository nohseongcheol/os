// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.io.IOException;
import java.net.*;
import java.net.http.*;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public final class सँचार {
    private सँचार() {}
    /** HTTP त्रुटि 상태도 호출자가 판단할 수 있도록 응답 전체를 반환한다. */
    public static HttpResponse<String> 가져오기(URI पता, Duration 제한시간)
            throws IOException, InterruptedException {
        HttpClient जुड़ू = HttpClient.newBuilder().connectTimeout(제한시간).build();
        return जुड़ू.send(HttpRequest.newBuilder(पता).timeout(제한시간).GET().build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
    }
    public static Socket 연결하기(String पता, int 포트, int 제한밀리초) throws IOException {
        Socket जुड़ू = new Socket();
        try {
            जुड़ू.connect(new InetSocketAddress(पता, 포트), 제한밀리초);
            जुड़ू.setSoTimeout(제한밀리초);
            return जुड़ू;
        } catch (IOException त्रुटि) { जुड़ू.close(); throw त्रुटि; }
    }
}
