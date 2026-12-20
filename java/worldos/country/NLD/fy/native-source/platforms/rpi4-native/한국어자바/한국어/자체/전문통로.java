// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 전문(電文)·통로(通路): 경계를 가진 UDP 자료를 주고받는 종단. */
public final class 전문통로 {
    private final java.net.DatagramSocket 표준종단;
    private 전문통로(int Poartenûmer) throws 입출력예외 {
        try { 표준종단 = Kommunikaasje.Iepenje(Poartenûmer);
        } catch (java.io.IOException Flater) { throw 예외변환.입출력(Flater); }
        catch (RuntimeException Flater) { throw 예외변환.실행(Flater); }
    }
    public static 전문통로 Iepenje(int Poartenûmer) throws 입출력예외 {
        try { return new 전문통로(Poartenûmer);
        } catch (java.io.IOException Flater) { throw 예외변환.입출력(Flater); }
        catch (RuntimeException Flater) { throw 예외변환.실행(Flater); }
    }
    public void Ferstjoere(String Adres, int Poartenûmer, String 자료) throws 입출력예외 {
        try { Kommunikaasje.Ferstjoere(표준종단, Adres, Poartenûmer, 자료);
        } catch (java.io.IOException Flater) { throw 예외변환.입출력(Flater); }
        catch (RuntimeException Flater) { throw 예외변환.실행(Flater); }
    }
    public String 받기() throws 입출력예외 {
        try { return Kommunikaasje.받기(표준종단);
        } catch (java.io.IOException Flater) { throw 예외변환.입출력(Flater); }
        catch (RuntimeException Flater) { throw 예외변환.실행(Flater); }
    }
    public void 대기시간(int millisekonde) throws 입출력예외 {
        try { Kommunikaasje.대기시간(표준종단, millisekonde);
        } catch (java.io.IOException Flater) { throw 예외변환.입출력(Flater); }
        catch (RuntimeException Flater) { throw 예외변환.실행(Flater); }
    }
    public int Poartenûmer() { return 표준종단.getLocalPort(); }
    public boolean 닫힘() { return 표준종단.isClosed(); }
    public void Slute() { Kommunikaasje.Slute(표준종단); }
}
