// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 전문(電文)·통로(通路): 경계를 가진 UDP 자료를 주고받는 종단. */
public final class 전문통로 {
    private final java.net.DatagramSocket 표준종단;
    private 전문통로(int Апорт) throws 입출력예외 {
        try { 표준종단 = Аимадара.Аартра(Апорт);
        } catch (java.io.IOException Агха) { throw 예외변환.입출력(Агха); }
        catch (RuntimeException Агха) { throw 예외변환.실행(Агха); }
    }
    public static 전문통로 Аартра(int Апорт) throws 입출력예외 {
        try { return new 전문통로(Апорт);
        } catch (java.io.IOException Агха) { throw 예외변환.입출력(Агха); }
        catch (RuntimeException Агха) { throw 예외변환.실행(Агха); }
    }
    public void Идәықәҵатәуп(String Аҭыӡҭыԥ, int Апорт, String 자료) throws 입출력예외 {
        try { Аимадара.Идәықәҵатәуп(표준종단, Аҭыӡҭыԥ, Апорт, 자료);
        } catch (java.io.IOException Агха) { throw 예외변환.입출력(Агха); }
        catch (RuntimeException Агха) { throw 예외변환.실행(Агха); }
    }
    public String 받기() throws 입출력예외 {
        try { return Аимадара.받기(표준종단);
        } catch (java.io.IOException Агха) { throw 예외변환.입출력(Агха); }
        catch (RuntimeException Агха) { throw 예외변환.실행(Агха); }
    }
    public void 대기시간(int 밀리초) throws 입출력예외 {
        try { Аимадара.대기시간(표준종단, 밀리초);
        } catch (java.io.IOException Агха) { throw 예외변환.입출력(Агха); }
        catch (RuntimeException Агха) { throw 예외변환.실행(Агха); }
    }
    public int Апорт() { return 표준종단.getLocalPort(); }
    public boolean 닫힘() { return 표준종단.isClosed(); }
    public void Аркра() { Аимадара.Аркра(표준종단); }
}
