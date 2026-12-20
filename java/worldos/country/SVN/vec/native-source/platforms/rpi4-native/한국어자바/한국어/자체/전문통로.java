// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 전문(電文)·통로(通路): 경계를 가진 UDP 자료를 주고받는 종단. */
public final class 전문통로 {
    private final java.net.DatagramSocket 표준종단;
    private 전문통로(int Nùmaro_porta) throws 입출력예외 {
        try { 표준종단 = Comunicasion.Verzi(Nùmaro_porta);
        } catch (java.io.IOException Erore) { throw 예외변환.입출력(Erore); }
        catch (RuntimeException Erore) { throw 예외변환.실행(Erore); }
    }
    public static 전문통로 Verzi(int Nùmaro_porta) throws 입출력예외 {
        try { return new 전문통로(Nùmaro_porta);
        } catch (java.io.IOException Erore) { throw 예외변환.입출력(Erore); }
        catch (RuntimeException Erore) { throw 예외변환.실행(Erore); }
    }
    public void Invia(String Indariso, int Nùmaro_porta, String 자료) throws 입출력예외 {
        try { Comunicasion.Invia(표준종단, Indariso, Nùmaro_porta, 자료);
        } catch (java.io.IOException Erore) { throw 예외변환.입출력(Erore); }
        catch (RuntimeException Erore) { throw 예외변환.실행(Erore); }
    }
    public String 받기() throws 입출력예외 {
        try { return Comunicasion.받기(표준종단);
        } catch (java.io.IOException Erore) { throw 예외변환.입출력(Erore); }
        catch (RuntimeException Erore) { throw 예외변환.실행(Erore); }
    }
    public void 대기시간(int milisegondo) throws 입출력예외 {
        try { Comunicasion.대기시간(표준종단, milisegondo);
        } catch (java.io.IOException Erore) { throw 예외변환.입출력(Erore); }
        catch (RuntimeException Erore) { throw 예외변환.실행(Erore); }
    }
    public int Nùmaro_porta() { return 표준종단.getLocalPort(); }
    public boolean 닫힘() { return 표준종단.isClosed(); }
    public void Sara_sù() { Comunicasion.Sara_sù(표준종단); }
}
