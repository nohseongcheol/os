// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 수신(受信)·창구(窓口): 들어오는 TCP 연결을 받아들이는 곳. */
public final class 수신창구 {
    private final java.net.ServerSocket 표준창구;
    private 수신창구(int Numer_portu) throws 입출력예외 {
        try { 표준창구 = new java.net.ServerSocket(Numer_portu);
        } catch (java.io.IOException Feler) { throw 예외변환.입출력(Feler); }
        catch (RuntimeException Feler) { throw 예외변환.실행(Feler); }
    }
    public static 수신창구 Ôtwōrz(int Numer_portu) throws 입출력예외 {
        try { return new 수신창구(Numer_portu);
        } catch (java.io.IOException Feler) { throw 예외변환.입출력(Feler); }
        catch (RuntimeException Feler) { throw 예외변환.실행(Feler); }
    }
    public 연결통로 받기() throws 입출력예외 {
        try { return new 연결통로(표준창구.accept());
        } catch (java.io.IOException Feler) { throw 예외변환.입출력(Feler); }
        catch (RuntimeException Feler) { throw 예외변환.실행(Feler); }
    }
    public int Numer_portu() { return 표준창구.getLocalPort(); }
    public void 대기시간(int milisekundy) throws 입출력예외 {
        try { 표준창구.setSoTimeout(milisekundy);
        } catch (java.io.IOException Feler) { throw 예외변환.입출력(Feler); }
        catch (RuntimeException Feler) { throw 예외변환.실행(Feler); }
    }
    public boolean 닫힘() { return 표준창구.isClosed(); }
    public void Zawrzij() throws 입출력예외 {
        try { 표준창구.close();
        } catch (java.io.IOException Feler) { throw 예외변환.입출력(Feler); }
        catch (RuntimeException Feler) { throw 예외변환.실행(Feler); }
    }
}
