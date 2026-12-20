// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.net.*;
public final class 연결통신 {
    private 연결통신() {}
    public static 연결통로 Verzi(String Indariso, int Nùmaro_porta) throws 입출력예외 {
        try { return 연결통로.Verzi(Indariso, Nùmaro_porta);
        } catch (java.io.IOException Erore) { throw 예외변환.입출력(Erore); }
        catch (RuntimeException Erore) { throw 예외변환.실행(Erore); }
    }
    public static 수신창구 수신열기(int Nùmaro_porta) throws 입출력예외 {
        try { return 수신창구.Verzi(Nùmaro_porta);
        } catch (java.io.IOException Erore) { throw 예외변환.입출력(Erore); }
        catch (RuntimeException Erore) { throw 예외변환.실행(Erore); }
    }
    public static Socket 연결(String Indariso, int 창구) throws 입출력예외 {
        try { return new Socket(Indariso, 창구);
        } catch (java.io.IOException Erore) { throw 예외변환.입출력(Erore); }
        catch (RuntimeException Erore) { throw 예외변환.실행(Erore); }
    }
    public static ServerSocket 듣기(int 창구) throws 입출력예외 {
        try { return new ServerSocket(창구);
        } catch (java.io.IOException Erore) { throw 예외변환.입출력(Erore); }
        catch (RuntimeException Erore) { throw 예외변환.실행(Erore); }
    }
    public static Socket 받기(ServerSocket Server) throws 입출력예외 {
        try { return Server.accept();
        } catch (java.io.IOException Erore) { throw 예외변환.입출력(Erore); }
        catch (RuntimeException Erore) { throw 예외변환.실행(Erore); }
    }
}
