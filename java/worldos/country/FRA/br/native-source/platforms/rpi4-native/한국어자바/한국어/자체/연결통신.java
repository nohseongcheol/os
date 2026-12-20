// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.net.*;
public final class 연결통신 {
    private 연결통신() {}
    public static 연결통로 Digeriñ(String Chomlec_h, int Niverenn_borzh) throws 입출력예외 {
        try { return 연결통로.Digeriñ(Chomlec_h, Niverenn_borzh);
        } catch (java.io.IOException Fazi) { throw 예외변환.입출력(Fazi); }
        catch (RuntimeException Fazi) { throw 예외변환.실행(Fazi); }
    }
    public static 수신창구 수신열기(int Niverenn_borzh) throws 입출력예외 {
        try { return 수신창구.Digeriñ(Niverenn_borzh);
        } catch (java.io.IOException Fazi) { throw 예외변환.입출력(Fazi); }
        catch (RuntimeException Fazi) { throw 예외변환.실행(Fazi); }
    }
    public static Socket Kennaskañ(String Chomlec_h, int 창구) throws 입출력예외 {
        try { return new Socket(Chomlec_h, 창구);
        } catch (java.io.IOException Fazi) { throw 예외변환.입출력(Fazi); }
        catch (RuntimeException Fazi) { throw 예외변환.실행(Fazi); }
    }
    public static ServerSocket 듣기(int 창구) throws 입출력예외 {
        try { return new ServerSocket(창구);
        } catch (java.io.IOException Fazi) { throw 예외변환.입출력(Fazi); }
        catch (RuntimeException Fazi) { throw 예외변환.실행(Fazi); }
    }
    public static Socket 받기(ServerSocket servijer) throws 입출력예외 {
        try { return servijer.accept();
        } catch (java.io.IOException Fazi) { throw 예외변환.입출력(Fazi); }
        catch (RuntimeException Fazi) { throw 예외변환.실행(Fazi); }
    }
}
