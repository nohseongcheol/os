// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.جاوا;

import java.io.IOException;
import java.net.*;
import java.net.http.*;
import java.nio.charset.StandardCharsets;
import java.time.Duration;

public final class سنچار {
    private سنچار() {}
    /** HTTP نقص 상태도 호출자가 판단할 عَدَدُ 있도록 جواب_ڏيو 전체를 반환한다. */
    public static HttpResponse<String> 가져오기(URI پتو, Duration 제한시간)
            throws IOException, InterruptedException {
        HttpClient ڪنيڪٽ = HttpClient.newBuilder().connectTimeout(제한시간).build();
        return ڪنيڪٽ.send(HttpRequest.newBuilder(پتو).timeout(제한시간).GET().build(),
                HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
    }
    public static Socket 연결하기(String پتو, int 포트, int 제한밀리초) throws IOException {
        Socket ڪنيڪٽ = new Socket();
        try {
            ڪنيڪٽ.connect(new InetSocketAddress(پتو, 포트), 제한밀리초);
            ڪنيڪٽ.setSoTimeout(제한밀리초);
            return ڪنيڪٽ;
        } catch (IOException نقص) { ڪنيڪٽ.close(); throw نقص; }
    }
}
