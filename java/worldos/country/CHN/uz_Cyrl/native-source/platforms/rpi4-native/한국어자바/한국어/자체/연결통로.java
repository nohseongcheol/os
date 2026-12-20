// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** Уланиш(連結)·통로(通路): 상대와 이어진 TCP 바이트 흐름의 종단. */
public final class 연결통로 {
    private final java.net.Socket 표준연결;
    연결통로(java.net.Socket 표준연결) { this.표준연결 = 표준연결; }
    public static 연결통로 Очиш(String 주소, int 접속번호) throws 입출력예외 {
        try {
            return new 연결통로(new java.net.Socket(주소, 접속번호));
        } catch (java.io.IOException Хатолик) { throw 예외변환.입출력(Хатолик); }
        catch (RuntimeException Хатолик) { throw 예외변환.실행(Хатолик); }
    }
    public 입력흐름 입력() throws 입출력예외 {
        try { return new 입력흐름(표준연결.getInputStream());
        } catch (java.io.IOException Хатолик) { throw 예외변환.입출력(Хатолик); }
        catch (RuntimeException Хатолик) { throw 예외변환.실행(Хатолик); }
    }
    public 출력흐름 출력() throws 입출력예외 {
        try { return new 출력흐름(표준연결.getOutputStream());
        } catch (java.io.IOException Хатолик) { throw 예외변환.입출력(Хатолик); }
        catch (RuntimeException Хатолик) { throw 예외변환.실행(Хатолик); }
    }
    public void 대기시간(int миллисония) throws 입출력예외 {
        try { 표준연결.setSoTimeout(миллисония);
        } catch (java.io.IOException Хатолик) { throw 예외변환.입출력(Хатолик); }
        catch (RuntimeException Хатолик) { throw 예외변환.실행(Хатолик); }
    }
    public int 접속번호() { return 표준연결.getPort(); }
    public int 지역접속번호() { return 표준연결.getLocalPort(); }
    public boolean 닫힘() { return 표준연결.isClosed(); }
    public boolean 연결됨() { return 표준연결.isConnected(); }
    public void Ёпиш() throws 입출력예외 {
        try { 표준연결.close();
        } catch (java.io.IOException Хатолик) { throw 예외변환.입출력(Хатолик); }
        catch (RuntimeException Хатолик) { throw 예외변환.실행(Хатолик); }
    }
}
