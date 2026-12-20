// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** Повежи_се(連結)·통로(通路): 상대와 이어진 TCP бајт 흐름의 종단. */
public final class 연결통로 {
    private final java.net.Socket 표준연결;
    연결통로(java.net.Socket 표준연결) { this.표준연결 = 표준연결; }
    public static 연결통로 Отвори(String Адреса, int 접속번호) throws 입출력예외 {
        try {
            return new 연결통로(new java.net.Socket(Адреса, 접속번호));
        } catch (java.io.IOException ГРЕШКА) { throw 예외변환.입출력(ГРЕШКА); }
        catch (RuntimeException ГРЕШКА) { throw 예외변환.실행(ГРЕШКА); }
    }
    public 입력흐름 Унос() throws 입출력예외 {
        try { return new 입력흐름(표준연결.getInputStream());
        } catch (java.io.IOException ГРЕШКА) { throw 예외변환.입출력(ГРЕШКА); }
        catch (RuntimeException ГРЕШКА) { throw 예외변환.실행(ГРЕШКА); }
    }
    public 출력흐름 Излаз() throws 입출력예외 {
        try { return new 출력흐름(표준연결.getOutputStream());
        } catch (java.io.IOException ГРЕШКА) { throw 예외변환.입출력(ГРЕШКА); }
        catch (RuntimeException ГРЕШКА) { throw 예외변환.실행(ГРЕШКА); }
    }
    public void 대기시간(int милисекунда) throws 입출력예외 {
        try { 표준연결.setSoTimeout(милисекунда);
        } catch (java.io.IOException ГРЕШКА) { throw 예외변환.입출력(ГРЕШКА); }
        catch (RuntimeException ГРЕШКА) { throw 예외변환.실행(ГРЕШКА); }
    }
    public int 접속번호() { return 표준연결.getPort(); }
    public int 지역접속번호() { return 표준연결.getLocalPort(); }
    public boolean 닫힘() { return 표준연결.isClosed(); }
    public boolean Повезан() { return 표준연결.isConnected(); }
    public void Затворен() throws 입출력예외 {
        try { 표준연결.close();
        } catch (java.io.IOException ГРЕШКА) { throw 예외변환.입출력(ГРЕШКА); }
        catch (RuntimeException ГРЕШКА) { throw 예외변환.실행(ГРЕШКА); }
    }
}
