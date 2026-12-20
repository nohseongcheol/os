// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package საქართველო.JGeoOS.서술자;

/** x86 작업 გადართვა_რეჟიმი 때 특권 쌓임공간을 제공하는 TSS 관리 표현이다. */
public final class დავალება_სტატუსი_სეგმენტი {
    private int 영번쌓임조각;
    private int 영번쌓임주소;
    private int 입출력허용표위치 = 104;

    public void 특권쌓임공간설정(int ფარჩა, int მისამართი) {
        영번쌓임조각 = ფარჩა;
        영번쌓임주소 = მისამართი;
    }

    public int 영번쌓임조각() { return 영번쌓임조각; }
    public int 영번쌓임주소() { return 영번쌓임주소; }
    public int 입출력허용표위치() { return 입출력허용표위치; }
}

