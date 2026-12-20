// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 전문(電文)·통로(通路): 경계를 가진 UDP 자료를 주고받는 종단. */
public final class 전문통로 {
    private final java.net.DatagramSocket 표준종단;
    private 전문통로(int 접속번호) throws 입출력예외 {
        try { 표준종단 = gulahallan.Raba(접속번호);
        } catch (java.io.IOException Meattáhus) { throw 예외변환.입출력(Meattáhus); }
        catch (RuntimeException Meattáhus) { throw 예외변환.실행(Meattáhus); }
    }
    public static 전문통로 Raba(int 접속번호) throws 입출력예외 {
        try { return new 전문통로(접속번호);
        } catch (java.io.IOException Meattáhus) { throw 예외변환.입출력(Meattáhus); }
        catch (RuntimeException Meattáhus) { throw 예외변환.실행(Meattáhus); }
    }
    public void 보내기(String 주소, int 접속번호, String 자료) throws 입출력예외 {
        try { gulahallan.보내기(표준종단, 주소, 접속번호, 자료);
        } catch (java.io.IOException Meattáhus) { throw 예외변환.입출력(Meattáhus); }
        catch (RuntimeException Meattáhus) { throw 예외변환.실행(Meattáhus); }
    }
    public String 받기() throws 입출력예외 {
        try { return gulahallan.받기(표준종단);
        } catch (java.io.IOException Meattáhus) { throw 예외변환.입출력(Meattáhus); }
        catch (RuntimeException Meattáhus) { throw 예외변환.실행(Meattáhus); }
    }
    public void 대기시간(int millisekunda) throws 입출력예외 {
        try { gulahallan.대기시간(표준종단, millisekunda);
        } catch (java.io.IOException Meattáhus) { throw 예외변환.입출력(Meattáhus); }
        catch (RuntimeException Meattáhus) { throw 예외변환.실행(Meattáhus); }
    }
    public int 접속번호() { return 표준종단.getLocalPort(); }
    public boolean 닫힘() { return 표준종단.isClosed(); }
    public void Gidde() { gulahallan.Gidde(표준종단); }
}
