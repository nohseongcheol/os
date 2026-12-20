// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 전문(電文)·통로(通路): 경계를 가진 UDP 자료를 주고받는 종단. */
public final class 전문통로 {
    private final java.net.DatagramSocket 표준종단;
    private 전문통로(int 접속번호) throws 입출력예외 {
        try { 표준종단 = फोनांजाब.खेव(접속번호);
        } catch (java.io.IOException गोरोनथि) { throw 예외변환.입출력(गोरोनथि); }
        catch (RuntimeException गोरोनथि) { throw 예외변환.실행(गोरोनथि); }
    }
    public static 전문통로 खेव(int 접속번호) throws 입출력예외 {
        try { return new 전문통로(접속번호);
        } catch (java.io.IOException गोरोनथि) { throw 예외변환.입출력(गोरोनथि); }
        catch (RuntimeException गोरोनथि) { throw 예외변환.실행(गोरोनथि); }
    }
    public void 보내기(String थं, int 접속번호, String 자료) throws 입출력예외 {
        try { फोनांजाब.보내기(표준종단, थं, 접속번호, 자료);
        } catch (java.io.IOException गोरोनथि) { throw 예외변환.입출력(गोरोनथि); }
        catch (RuntimeException गोरोनथि) { throw 예외변환.실행(गोरोनथि); }
    }
    public String 받기() throws 입출력예외 {
        try { return फोनांजाब.받기(표준종단);
        } catch (java.io.IOException गोरोनथि) { throw 예외변환.입출력(गोरोनथि); }
        catch (RuntimeException गोरोनथि) { throw 예외변환.실행(गोरोनथि); }
    }
    public void 대기시간(int 밀리초) throws 입출력예외 {
        try { फोनांजाब.대기시간(표준종단, 밀리초);
        } catch (java.io.IOException गोरोनथि) { throw 예외변환.입출력(गोरोनथि); }
        catch (RuntimeException गोरोनथि) { throw 예외변환.실행(गोरोनथि); }
    }
    public int 접속번호() { return 표준종단.getLocalPort(); }
    public boolean 닫힘() { return 표준종단.isClosed(); }
    public void बन्द_खालाम() { फोनांजाब.बन्द_खालाम(표준종단); }
}
