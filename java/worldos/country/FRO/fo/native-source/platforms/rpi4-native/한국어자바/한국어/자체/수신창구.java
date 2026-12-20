// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 수신(受信)·창구(窓口): 들어오는 TCP 연결을 받아들이는 곳. */
public final class 수신창구 {
    private final java.net.ServerSocket 표준창구;
    private 수신창구(int 접속번호) throws 입출력예외 {
        try { 표준창구 = new java.net.ServerSocket(접속번호);
        } catch (java.io.IOException Brek) { throw 예외변환.입출력(Brek); }
        catch (RuntimeException Brek) { throw 예외변환.실행(Brek); }
    }
    public static 수신창구 Opna(int 접속번호) throws 입출력예외 {
        try { return new 수신창구(접속번호);
        } catch (java.io.IOException Brek) { throw 예외변환.입출력(Brek); }
        catch (RuntimeException Brek) { throw 예외변환.실행(Brek); }
    }
    public 연결통로 받기() throws 입출력예외 {
        try { return new 연결통로(표준창구.accept());
        } catch (java.io.IOException Brek) { throw 예외변환.입출력(Brek); }
        catch (RuntimeException Brek) { throw 예외변환.실행(Brek); }
    }
    public int 접속번호() { return 표준창구.getLocalPort(); }
    public void 대기시간(int millisekund) throws 입출력예외 {
        try { 표준창구.setSoTimeout(millisekund);
        } catch (java.io.IOException Brek) { throw 예외변환.입출력(Brek); }
        catch (RuntimeException Brek) { throw 예외변환.실행(Brek); }
    }
    public boolean 닫힘() { return 표준창구.isClosed(); }
    public void Lat_aftur() throws 입출력예외 {
        try { 표준창구.close();
        } catch (java.io.IOException Brek) { throw 예외변환.입출력(Brek); }
        catch (RuntimeException Brek) { throw 예외변환.실행(Brek); }
    }
}
