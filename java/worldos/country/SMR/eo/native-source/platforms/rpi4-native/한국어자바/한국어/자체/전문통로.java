// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 전문(電文)·통로(通路): 경계를 가진 UDP 자료를 주고받는 종단. */
public final class 전문통로 {
    private final java.net.DatagramSocket 표준종단;
    private 전문통로(int Porda_numero) throws 입출력예외 {
        try { 표준종단 = interkomunikiĝo.Malfermu(Porda_numero);
        } catch (java.io.IOException eraro) { throw 예외변환.입출력(eraro); }
        catch (RuntimeException eraro) { throw 예외변환.실행(eraro); }
    }
    public static 전문통로 Malfermu(int Porda_numero) throws 입출력예외 {
        try { return new 전문통로(Porda_numero);
        } catch (java.io.IOException eraro) { throw 예외변환.입출력(eraro); }
        catch (RuntimeException eraro) { throw 예외변환.실행(eraro); }
    }
    public void Sendi(String adreso, int Porda_numero, String datumo) throws 입출력예외 {
        try { interkomunikiĝo.Sendi(표준종단, adreso, Porda_numero, datumo);
        } catch (java.io.IOException eraro) { throw 예외변환.입출력(eraro); }
        catch (RuntimeException eraro) { throw 예외변환.실행(eraro); }
    }
    public String 받기() throws 입출력예외 {
        try { return interkomunikiĝo.받기(표준종단);
        } catch (java.io.IOException eraro) { throw 예외변환.입출력(eraro); }
        catch (RuntimeException eraro) { throw 예외변환.실행(eraro); }
    }
    public void 대기시간(int milisekundo) throws 입출력예외 {
        try { interkomunikiĝo.대기시간(표준종단, milisekundo);
        } catch (java.io.IOException eraro) { throw 예외변환.입출력(eraro); }
        catch (RuntimeException eraro) { throw 예외변환.실행(eraro); }
    }
    public int Porda_numero() { return 표준종단.getLocalPort(); }
    public boolean 닫힘() { return 표준종단.isClosed(); }
    public void Fermu() { interkomunikiĝo.Fermu(표준종단); }
}
