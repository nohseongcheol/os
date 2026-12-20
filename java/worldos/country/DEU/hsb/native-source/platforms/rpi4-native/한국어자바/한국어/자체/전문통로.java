// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 전문(電文)·통로(通路): 경계를 가진 UDP 자료를 주고받는 종단. */
public final class 전문통로 {
    private final java.net.DatagramSocket 표준종단;
    private 전문통로(int Portowe_čisło) throws 입출력예외 {
        try { 표준종단 = Komunikacija.Wočinić(Portowe_čisło);
        } catch (java.io.IOException Zmylk) { throw 예외변환.입출력(Zmylk); }
        catch (RuntimeException Zmylk) { throw 예외변환.실행(Zmylk); }
    }
    public static 전문통로 Wočinić(int Portowe_čisło) throws 입출력예외 {
        try { return new 전문통로(Portowe_čisło);
        } catch (java.io.IOException Zmylk) { throw 예외변환.입출력(Zmylk); }
        catch (RuntimeException Zmylk) { throw 예외변환.실행(Zmylk); }
    }
    public void Pósłać(String Adresa, int Portowe_čisło, String 자료) throws 입출력예외 {
        try { Komunikacija.Pósłać(표준종단, Adresa, Portowe_čisło, 자료);
        } catch (java.io.IOException Zmylk) { throw 예외변환.입출력(Zmylk); }
        catch (RuntimeException Zmylk) { throw 예외변환.실행(Zmylk); }
    }
    public String 받기() throws 입출력예외 {
        try { return Komunikacija.받기(표준종단);
        } catch (java.io.IOException Zmylk) { throw 예외변환.입출력(Zmylk); }
        catch (RuntimeException Zmylk) { throw 예외변환.실행(Zmylk); }
    }
    public void 대기시간(int milisekunda) throws 입출력예외 {
        try { Komunikacija.대기시간(표준종단, milisekunda);
        } catch (java.io.IOException Zmylk) { throw 예외변환.입출력(Zmylk); }
        catch (RuntimeException Zmylk) { throw 예외변환.실행(Zmylk); }
    }
    public int Portowe_čisło() { return 표준종단.getLocalPort(); }
    public boolean 닫힘() { return 표준종단.isClosed(); }
    public void Začinić() { Komunikacija.Začinić(표준종단); }
}
