// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.net.*;
public final class 연결통신 {
    private 연결통신() {}
    public static 연결통로 Аартра(String Аҭыӡҭыԥ, int Апорт) throws 입출력예외 {
        try { return 연결통로.Аартра(Аҭыӡҭыԥ, Апорт);
        } catch (java.io.IOException Агха) { throw 예외변환.입출력(Агха); }
        catch (RuntimeException Агха) { throw 예외변환.실행(Агха); }
    }
    public static 수신창구 수신열기(int Апорт) throws 입출력예외 {
        try { return 수신창구.Аартра(Апорт);
        } catch (java.io.IOException Агха) { throw 예외변환.입출력(Агха); }
        catch (RuntimeException Агха) { throw 예외변환.실행(Агха); }
    }
    public static Socket Аҽаҿакра(String Аҭыӡҭыԥ, int 창구) throws 입출력예외 {
        try { return new Socket(Аҭыӡҭыԥ, 창구);
        } catch (java.io.IOException Агха) { throw 예외변환.입출력(Агха); }
        catch (RuntimeException Агха) { throw 예외변환.실행(Агха); }
    }
    public static ServerSocket 듣기(int 창구) throws 입출력예외 {
        try { return new ServerSocket(창구);
        } catch (java.io.IOException Агха) { throw 예외변환.입출력(Агха); }
        catch (RuntimeException Агха) { throw 예외변환.실행(Агха); }
    }
    public static Socket 받기(ServerSocket Асервер) throws 입출력예외 {
        try { return Асервер.accept();
        } catch (java.io.IOException Агха) { throw 예외변환.입출력(Агха); }
        catch (RuntimeException Агха) { throw 예외변환.실행(Агха); }
    }
}
