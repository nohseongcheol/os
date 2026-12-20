// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 전문(電文)·통로(通路): 경계를 가진 UDP 자료를 주고받는 종단. */
public final class 전문통로 {
    private final java.net.DatagramSocket 표준종단;
    private 전문통로(int Numèro_de_pòrt) throws 입출력예외 {
        try { 표준종단 = comunicacion.Dobrir(Numèro_de_pòrt);
        } catch (java.io.IOException ERROR) { throw 예외변환.입출력(ERROR); }
        catch (RuntimeException ERROR) { throw 예외변환.실행(ERROR); }
    }
    public static 전문통로 Dobrir(int Numèro_de_pòrt) throws 입출력예외 {
        try { return new 전문통로(Numèro_de_pòrt);
        } catch (java.io.IOException ERROR) { throw 예외변환.입출력(ERROR); }
        catch (RuntimeException ERROR) { throw 예외변환.실행(ERROR); }
    }
    public void Mandar(String Adreça, int Numèro_de_pòrt, String 자료) throws 입출력예외 {
        try { comunicacion.Mandar(표준종단, Adreça, Numèro_de_pòrt, 자료);
        } catch (java.io.IOException ERROR) { throw 예외변환.입출력(ERROR); }
        catch (RuntimeException ERROR) { throw 예외변환.실행(ERROR); }
    }
    public String 받기() throws 입출력예외 {
        try { return comunicacion.받기(표준종단);
        } catch (java.io.IOException ERROR) { throw 예외변환.입출력(ERROR); }
        catch (RuntimeException ERROR) { throw 예외변환.실행(ERROR); }
    }
    public void 대기시간(int 밀리초) throws 입출력예외 {
        try { comunicacion.대기시간(표준종단, 밀리초);
        } catch (java.io.IOException ERROR) { throw 예외변환.입출력(ERROR); }
        catch (RuntimeException ERROR) { throw 예외변환.실행(ERROR); }
    }
    public int Numèro_de_pòrt() { return 표준종단.getLocalPort(); }
    public boolean 닫힘() { return 표준종단.isClosed(); }
    public void Tampar() { comunicacion.Tampar(표준종단); }
}
