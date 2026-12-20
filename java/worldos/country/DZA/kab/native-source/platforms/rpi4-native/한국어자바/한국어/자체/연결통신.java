// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.net.*;
public final class 연결통신 {
    private 연결통신() {}
    public static 연결통로 Ldi(String Tansa, int Uṭṭun_n_tewwurt) throws 입출력예외 {
        try { return 연결통로.Ldi(Tansa, Uṭṭun_n_tewwurt);
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public static 수신창구 수신열기(int Uṭṭun_n_tewwurt) throws 입출력예외 {
        try { return 수신창구.Ldi(Uṭṭun_n_tewwurt);
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public static Socket Qqen(String Tansa, int 창구) throws 입출력예외 {
        try { return new Socket(Tansa, 창구);
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public static ServerSocket 듣기(int 창구) throws 입출력예외 {
        try { return new ServerSocket(창구);
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public static Socket 받기(ServerSocket Aqeddac) throws 입출력예외 {
        try { return Aqeddac.accept();
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
}
