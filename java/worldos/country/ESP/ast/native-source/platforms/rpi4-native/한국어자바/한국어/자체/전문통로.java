// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 전문(電文)·통로(通路): 경계를 가진 UDP 자료를 주고받는 종단. */
public final class 전문통로 {
    private final java.net.DatagramSocket 표준종단;
    private 전문통로(int Númberu_de_puertu) throws 입출력예외 {
        try { 표준종단 = Comunicación.Abrir(Númberu_de_puertu);
        } catch (java.io.IOException Fallu) { throw 예외변환.입출력(Fallu); }
        catch (RuntimeException Fallu) { throw 예외변환.실행(Fallu); }
    }
    public static 전문통로 Abrir(int Númberu_de_puertu) throws 입출력예외 {
        try { return new 전문통로(Númberu_de_puertu);
        } catch (java.io.IOException Fallu) { throw 예외변환.입출력(Fallu); }
        catch (RuntimeException Fallu) { throw 예외변환.실행(Fallu); }
    }
    public void Unviar(String Señes, int Númberu_de_puertu, String 자료) throws 입출력예외 {
        try { Comunicación.Unviar(표준종단, Señes, Númberu_de_puertu, 자료);
        } catch (java.io.IOException Fallu) { throw 예외변환.입출력(Fallu); }
        catch (RuntimeException Fallu) { throw 예외변환.실행(Fallu); }
    }
    public String 받기() throws 입출력예외 {
        try { return Comunicación.받기(표준종단);
        } catch (java.io.IOException Fallu) { throw 예외변환.입출력(Fallu); }
        catch (RuntimeException Fallu) { throw 예외변환.실행(Fallu); }
    }
    public void 대기시간(int milisegundu) throws 입출력예외 {
        try { Comunicación.대기시간(표준종단, milisegundu);
        } catch (java.io.IOException Fallu) { throw 예외변환.입출력(Fallu); }
        catch (RuntimeException Fallu) { throw 예외변환.실행(Fallu); }
    }
    public int Númberu_de_puertu() { return 표준종단.getLocalPort(); }
    public boolean 닫힘() { return 표준종단.isClosed(); }
    public void Zarrar() { Comunicación.Zarrar(표준종단); }
}
