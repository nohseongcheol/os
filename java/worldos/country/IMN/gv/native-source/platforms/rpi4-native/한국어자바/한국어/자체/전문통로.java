// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 전문(電文)·통로(通路): 경계를 가진 UDP 자료를 주고받는 종단. */
public final class 전문통로 {
    private final java.net.DatagramSocket 표준종단;
    private 전문통로(int 접속번호) throws 입출력예외 {
        try { 표준종단 = coraa.Foashley(접속번호);
        } catch (java.io.IOException Doilleid) { throw 예외변환.입출력(Doilleid); }
        catch (RuntimeException Doilleid) { throw 예외변환.실행(Doilleid); }
    }
    public static 전문통로 Foashley(int 접속번호) throws 입출력예외 {
        try { return new 전문통로(접속번호);
        } catch (java.io.IOException Doilleid) { throw 예외변환.입출력(Doilleid); }
        catch (RuntimeException Doilleid) { throw 예외변환.실행(Doilleid); }
    }
    public void 보내기(String 주소, int 접속번호, String nheeghyn) throws 입출력예외 {
        try { coraa.보내기(표준종단, 주소, 접속번호, nheeghyn);
        } catch (java.io.IOException Doilleid) { throw 예외변환.입출력(Doilleid); }
        catch (RuntimeException Doilleid) { throw 예외변환.실행(Doilleid); }
    }
    public String 받기() throws 입출력예외 {
        try { return coraa.받기(표준종단);
        } catch (java.io.IOException Doilleid) { throw 예외변환.입출력(Doilleid); }
        catch (RuntimeException Doilleid) { throw 예외변환.실행(Doilleid); }
    }
    public void 대기시간(int 밀리초) throws 입출력예외 {
        try { coraa.대기시간(표준종단, 밀리초);
        } catch (java.io.IOException Doilleid) { throw 예외변환.입출력(Doilleid); }
        catch (RuntimeException Doilleid) { throw 예외변환.실행(Doilleid); }
    }
    public int 접속번호() { return 표준종단.getLocalPort(); }
    public boolean 닫힘() { return 표준종단.isClosed(); }
    public void Dooiney() { coraa.Dooiney(표준종단); }
}
