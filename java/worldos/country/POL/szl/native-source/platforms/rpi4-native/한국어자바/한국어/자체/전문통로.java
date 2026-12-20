// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 전문(電文)·통로(通路): 경계를 가진 UDP 자료를 주고받는 종단. */
public final class 전문통로 {
    private final java.net.DatagramSocket 표준종단;
    private 전문통로(int Numer_portu) throws 입출력예외 {
        try { 표준종단 = Kōmunikacyjo.Ôtwōrz(Numer_portu);
        } catch (java.io.IOException Feler) { throw 예외변환.입출력(Feler); }
        catch (RuntimeException Feler) { throw 예외변환.실행(Feler); }
    }
    public static 전문통로 Ôtwōrz(int Numer_portu) throws 입출력예외 {
        try { return new 전문통로(Numer_portu);
        } catch (java.io.IOException Feler) { throw 예외변환.입출력(Feler); }
        catch (RuntimeException Feler) { throw 예외변환.실행(Feler); }
    }
    public void Wyślij(String Adresa, int Numer_portu, String 자료) throws 입출력예외 {
        try { Kōmunikacyjo.Wyślij(표준종단, Adresa, Numer_portu, 자료);
        } catch (java.io.IOException Feler) { throw 예외변환.입출력(Feler); }
        catch (RuntimeException Feler) { throw 예외변환.실행(Feler); }
    }
    public String 받기() throws 입출력예외 {
        try { return Kōmunikacyjo.받기(표준종단);
        } catch (java.io.IOException Feler) { throw 예외변환.입출력(Feler); }
        catch (RuntimeException Feler) { throw 예외변환.실행(Feler); }
    }
    public void 대기시간(int milisekundy) throws 입출력예외 {
        try { Kōmunikacyjo.대기시간(표준종단, milisekundy);
        } catch (java.io.IOException Feler) { throw 예외변환.입출력(Feler); }
        catch (RuntimeException Feler) { throw 예외변환.실행(Feler); }
    }
    public int Numer_portu() { return 표준종단.getLocalPort(); }
    public boolean 닫힘() { return 표준종단.isClosed(); }
    public void Zawrzij() { Kōmunikacyjo.Zawrzij(표준종단); }
}
