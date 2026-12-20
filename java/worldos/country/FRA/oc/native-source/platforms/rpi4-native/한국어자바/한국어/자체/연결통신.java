// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.net.*;
public final class 연결통신 {
    private 연결통신() {}
    public static 연결통로 Dobrir(String Adreça, int Numèro_de_pòrt) throws 입출력예외 {
        try { return 연결통로.Dobrir(Adreça, Numèro_de_pòrt);
        } catch (java.io.IOException ERROR) { throw 예외변환.입출력(ERROR); }
        catch (RuntimeException ERROR) { throw 예외변환.실행(ERROR); }
    }
    public static 수신창구 수신열기(int Numèro_de_pòrt) throws 입출력예외 {
        try { return 수신창구.Dobrir(Numèro_de_pòrt);
        } catch (java.io.IOException ERROR) { throw 예외변환.입출력(ERROR); }
        catch (RuntimeException ERROR) { throw 예외변환.실행(ERROR); }
    }
    public static Socket Se_connectar(String Adreça, int 창구) throws 입출력예외 {
        try { return new Socket(Adreça, 창구);
        } catch (java.io.IOException ERROR) { throw 예외변환.입출력(ERROR); }
        catch (RuntimeException ERROR) { throw 예외변환.실행(ERROR); }
    }
    public static ServerSocket 듣기(int 창구) throws 입출력예외 {
        try { return new ServerSocket(창구);
        } catch (java.io.IOException ERROR) { throw 예외변환.입출력(ERROR); }
        catch (RuntimeException ERROR) { throw 예외변환.실행(ERROR); }
    }
    public static Socket 받기(ServerSocket Servidor) throws 입출력예외 {
        try { return Servidor.accept();
        } catch (java.io.IOException ERROR) { throw 예외변환.입출력(ERROR); }
        catch (RuntimeException ERROR) { throw 예외변환.실행(ERROR); }
    }
}
