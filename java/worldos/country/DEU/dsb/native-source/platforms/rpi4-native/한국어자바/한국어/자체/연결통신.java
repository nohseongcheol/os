// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.net.*;
public final class 연결통신 {
    private 연결통신() {}
    public static 연결통로 Wócyniś(String Adresa, int Portowy_numer) throws 입출력예외 {
        try { return 연결통로.Wócyniś(Adresa, Portowy_numer);
        } catch (java.io.IOException Zmólka) { throw 예외변환.입출력(Zmólka); }
        catch (RuntimeException Zmólka) { throw 예외변환.실행(Zmólka); }
    }
    public static 수신창구 수신열기(int Portowy_numer) throws 입출력예외 {
        try { return 수신창구.Wócyniś(Portowy_numer);
        } catch (java.io.IOException Zmólka) { throw 예외변환.입출력(Zmólka); }
        catch (RuntimeException Zmólka) { throw 예외변환.실행(Zmólka); }
    }
    public static Socket 연결(String Adresa, int 창구) throws 입출력예외 {
        try { return new Socket(Adresa, 창구);
        } catch (java.io.IOException Zmólka) { throw 예외변환.입출력(Zmólka); }
        catch (RuntimeException Zmólka) { throw 예외변환.실행(Zmólka); }
    }
    public static ServerSocket 듣기(int 창구) throws 입출력예외 {
        try { return new ServerSocket(창구);
        } catch (java.io.IOException Zmólka) { throw 예외변환.입출력(Zmólka); }
        catch (RuntimeException Zmólka) { throw 예외변환.실행(Zmólka); }
    }
    public static Socket 받기(ServerSocket Serwer) throws 입출력예외 {
        try { return Serwer.accept();
        } catch (java.io.IOException Zmólka) { throw 예외변환.입출력(Zmólka); }
        catch (RuntimeException Zmólka) { throw 예외변환.실행(Zmólka); }
    }
}
