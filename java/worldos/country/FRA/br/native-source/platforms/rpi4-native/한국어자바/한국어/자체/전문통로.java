// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 전문(電文)·통로(通路): 경계를 가진 UDP 자료를 주고받는 종단. */
public final class 전문통로 {
    private final java.net.DatagramSocket 표준종단;
    private 전문통로(int Niverenn_borzh) throws 입출력예외 {
        try { 표준종단 = Kehentiñ.Digeriñ(Niverenn_borzh);
        } catch (java.io.IOException Fazi) { throw 예외변환.입출력(Fazi); }
        catch (RuntimeException Fazi) { throw 예외변환.실행(Fazi); }
    }
    public static 전문통로 Digeriñ(int Niverenn_borzh) throws 입출력예외 {
        try { return new 전문통로(Niverenn_borzh);
        } catch (java.io.IOException Fazi) { throw 예외변환.입출력(Fazi); }
        catch (RuntimeException Fazi) { throw 예외변환.실행(Fazi); }
    }
    public void Kas(String Chomlec_h, int Niverenn_borzh, String 자료) throws 입출력예외 {
        try { Kehentiñ.Kas(표준종단, Chomlec_h, Niverenn_borzh, 자료);
        } catch (java.io.IOException Fazi) { throw 예외변환.입출력(Fazi); }
        catch (RuntimeException Fazi) { throw 예외변환.실행(Fazi); }
    }
    public String 받기() throws 입출력예외 {
        try { return Kehentiñ.받기(표준종단);
        } catch (java.io.IOException Fazi) { throw 예외변환.입출력(Fazi); }
        catch (RuntimeException Fazi) { throw 예외변환.실행(Fazi); }
    }
    public void 대기시간(int milieilenn) throws 입출력예외 {
        try { Kehentiñ.대기시간(표준종단, milieilenn);
        } catch (java.io.IOException Fazi) { throw 예외변환.입출력(Fazi); }
        catch (RuntimeException Fazi) { throw 예외변환.실행(Fazi); }
    }
    public int Niverenn_borzh() { return 표준종단.getLocalPort(); }
    public boolean 닫힘() { return 표준종단.isClosed(); }
    public void Serriñ() { Kehentiñ.Serriñ(표준종단); }
}
