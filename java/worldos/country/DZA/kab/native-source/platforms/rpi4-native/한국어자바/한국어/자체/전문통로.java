// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 전문(電文)·통로(通路): 경계를 가진 UDP 자료를 주고받는 종단. */
public final class 전문통로 {
    private final java.net.DatagramSocket 표준종단;
    private 전문통로(int Uṭṭun_n_tewwurt) throws 입출력예외 {
        try { 표준종단 = Taɣwalt.Ldi(Uṭṭun_n_tewwurt);
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public static 전문통로 Ldi(int Uṭṭun_n_tewwurt) throws 입출력예외 {
        try { return new 전문통로(Uṭṭun_n_tewwurt);
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public void Azen(String Tansa, int Uṭṭun_n_tewwurt, String 자료) throws 입출력예외 {
        try { Taɣwalt.Azen(표준종단, Tansa, Uṭṭun_n_tewwurt, 자료);
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public String 받기() throws 입출력예외 {
        try { return Taɣwalt.받기(표준종단);
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public void 대기시간(int n_tmilisint) throws 입출력예외 {
        try { Taɣwalt.대기시간(표준종단, n_tmilisint);
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public int Uṭṭun_n_tewwurt() { return 표준종단.getLocalPort(); }
    public boolean 닫힘() { return 표준종단.isClosed(); }
    public void Mdel() { Taɣwalt.Mdel(표준종단); }
}
