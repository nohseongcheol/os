// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** ئۇلا(連結)·قانال_كىرگۈزۈش(通路): 상대와 이어진 TCP بايت_قىممىتى 흐름의 종단. */
public final class ئۇلىنىش {
    private final java.net.Socket 표준연결;
    ئۇلىنىش(java.net.Socket 표준연결) { this.표준연결 = 표준연결; }
    public static ئۇلىنىش ئاچ(String ئادرېس, int 접속번호) throws 입출력예외 {
        try {
            return new ئۇلىنىش(new java.net.Socket(ئادرېس, 접속번호));
        } catch (java.io.IOException خاتالىق) { throw 예외변환.입출력(خاتالىق); }
        catch (RuntimeException خاتالىق) { throw 예외변환.ئىجرا_قىلىش_بۇيرۇق(خاتالىق); }
    }
    public 입력흐름 كىرگۈز() throws 입출력예외 {
        try { return new 입력흐름(표준연결.getInputStream());
        } catch (java.io.IOException خاتالىق) { throw 예외변환.입출력(خاتالىق); }
        catch (RuntimeException خاتالىق) { throw 예외변환.ئىجرا_قىلىش_بۇيرۇق(خاتالىق); }
    }
    public 출력흐름 چىقار() throws 입출력예외 {
        try { return new 출력흐름(표준연결.getOutputStream());
        } catch (java.io.IOException خاتالىق) { throw 예외변환.입출력(خاتالىق); }
        catch (RuntimeException خاتالىق) { throw 예외변환.ئىجرا_قىلىش_بۇيرۇق(خاتالىق); }
    }
    public void ۋاقىت_ئاشتى(int مىللى_سېكۇنت) throws 입출력예외 {
        try { 표준연결.setSoTimeout(مىللى_سېكۇنت);
        } catch (java.io.IOException خاتالىق) { throw 예외변환.입출력(خاتالىق); }
        catch (RuntimeException خاتالىق) { throw 예외변환.ئىجرا_قىلىش_بۇيرۇق(خاتالىق); }
    }
    public int 접속번호() { return 표준연결.getPort(); }
    public int 지역접속번호() { return 표준연결.getLocalPort(); }
    public boolean 닫힘() { return 표준연결.isClosed(); }
    public boolean 연결됨() { return 표준연결.isConnected(); }
    public void ياپ() throws 입출력예외 {
        try { 표준연결.close();
        } catch (java.io.IOException خاتالىق) { throw 예외변환.입출력(خاتالىق); }
        catch (RuntimeException خاتالىق) { throw 예외변환.ئىجرا_قىلىش_بۇيرۇق(خاتالىق); }
    }
}
