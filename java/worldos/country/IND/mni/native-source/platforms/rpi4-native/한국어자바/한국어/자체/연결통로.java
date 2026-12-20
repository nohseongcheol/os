// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 연결(連結)·통로(通路): 상대와 이어진 TCP 바이트 흐름의 종단. */
public final class 연결통로 {
    private final java.net.Socket 표준연결;
    연결통로(java.net.Socket 표준연결) { this.표준연결 = 표준연결; }
    public static 연결통로 হাংদোকপা(String এদ্রেস, int 접속번호) throws 입출력예외 {
        try {
            return new 연결통로(new java.net.Socket(এদ্রেস, 접속번호));
        } catch (java.io.IOException ꯑꯔꯥꯟꯕ) { throw 예외변환.입출력(ꯑꯔꯥꯟꯕ); }
        catch (RuntimeException ꯑꯔꯥꯟꯕ) { throw 예외변환.실행(ꯑꯔꯥꯟꯕ); }
    }
    public 입력흐름 ইনপুত() throws 입출력예외 {
        try { return new 입력흐름(표준연결.getInputStream());
        } catch (java.io.IOException ꯑꯔꯥꯟꯕ) { throw 예외변환.입출력(ꯑꯔꯥꯟꯕ); }
        catch (RuntimeException ꯑꯔꯥꯟꯕ) { throw 예외변환.실행(ꯑꯔꯥꯟꯕ); }
    }
    public 출력흐름 আউতপুত() throws 입출력예외 {
        try { return new 출력흐름(표준연결.getOutputStream());
        } catch (java.io.IOException ꯑꯔꯥꯟꯕ) { throw 예외변환.입출력(ꯑꯔꯥꯟꯕ); }
        catch (RuntimeException ꯑꯔꯥꯟꯕ) { throw 예외변환.실행(ꯑꯔꯥꯟꯕ); }
    }
    public void 대기시간(int 밀리초) throws 입출력예외 {
        try { 표준연결.setSoTimeout(밀리초);
        } catch (java.io.IOException ꯑꯔꯥꯟꯕ) { throw 예외변환.입출력(ꯑꯔꯥꯟꯕ); }
        catch (RuntimeException ꯑꯔꯥꯟꯕ) { throw 예외변환.실행(ꯑꯔꯥꯟꯕ); }
    }
    public int 접속번호() { return 표준연결.getPort(); }
    public int 지역접속번호() { return 표준연결.getLocalPort(); }
    public boolean 닫힘() { return 표준연결.isClosed(); }
    public boolean 연결됨() { return 표준연결.isConnected(); }
    public void লোইশিনবা() throws 입출력예외 {
        try { 표준연결.close();
        } catch (java.io.IOException ꯑꯔꯥꯟꯕ) { throw 예외변환.입출력(ꯑꯔꯥꯟꯕ); }
        catch (RuntimeException ꯑꯔꯥꯟꯕ) { throw 예외변환.실행(ꯑꯔꯥꯟꯕ); }
    }
}
