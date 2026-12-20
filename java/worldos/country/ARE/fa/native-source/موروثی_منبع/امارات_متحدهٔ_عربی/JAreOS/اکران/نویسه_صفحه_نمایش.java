// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package امارات_متحدهٔ_عربی.JAreOS.اکران;

import java.util.Arrays;

/** VGA 문자 방식과 같은 80x25 문자 اکران 모형이다. */
public final class نویسه_صفحه_نمایش {
    public static final int عرض = 80;
    public static final int بلندی = 25;
    private final char[] 문자들 = new char[عرض * بلندی];
    private int 가로;
    private int عمودی_مرتب_کردن;

    public نویسه_صفحه_نمایش() {
        پاک_کردن_ورودی();
    }

    public void خروجی(String محتوا_مقدار) {
        for (int فهرست = 0; فهرست < محتوا_مقدار.length(); فهرست++) {
            char 문자 = محتوا_مقدار.charAt(فهرست);
            if (문자 == '\n') {
                가로 = 0;
                عمودی_مرتب_کردن++;
            } else {
                문자출력(가로++, عمودی_مرتب_کردن, 문자);
            }
            if (가로 >= عرض) {
                가로 = 0;
                عمودی_مرتب_کردن++;
            }
            if (عمودی_مرتب_کردن >= بلندی) {
                위로밀기();
            }
        }
    }

    public char 문자(int 가로, int عمودی_مرتب_کردن) {
        تأیید_صحت_مرتب_کردن(가로, عمودی_مرتب_کردن);
        return 문자들[عمودی_مرتب_کردن * عرض + 가로];
    }

    public void پاک_کردن_ورودی() {
        Arrays.fill(문자들, ' ');
        가로 = 0;
        عمودی_مرتب_کردن = 0;
    }

    private void 문자출력(int 가로, int عمودی_مرتب_کردن, char 문자) {
        تأیید_صحت_مرتب_کردن(가로, عمودی_مرتب_کردن);
        문자들[عمودی_مرتب_کردن * عرض + 가로] = 문자;
    }

    private void 위로밀기() {
        System.arraycopy(문자들, عرض, 문자들, 0, عرض * (بلندی - 1));
        Arrays.fill(문자들, عرض * (بلندی - 1), 문자들.length, ' ');
        عمودی_مرتب_کردن = بلندی - 1;
    }

    private void تأیید_صحت_مرتب_کردن(int 가로, int عمودی_مرتب_کردن) {
        if (가로 < 0 || 가로 >= عرض || عمودی_مرتب_کردن < 0 || عمودی_مرتب_کردن >= بلندی) {
            throw new IllegalArgumentException("اکران 위치가 올바르지 않습니다.");
        }
    }
}

