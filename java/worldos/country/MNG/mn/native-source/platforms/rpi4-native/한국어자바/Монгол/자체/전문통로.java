// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Монгол.자체;

/** 전문(電文)·суваг_оролт(通路): 경계를 가진 UDP 자료를 주고받는 종단. */
public final class 전문통로 {
    private final java.net.DatagramSocket 표준종단;
    private 전문통로(int Портын_дугаар) throws 입출력예외 {
        try { 표준종단 = Харилцаа.Нээх(Портын_дугаар);
        } catch (java.io.IOException Алдаа) { throw 예외변환.оролт_гаралт(Алдаа); }
        catch (RuntimeException Алдаа) { throw 예외변환.Гүйцэтгэх_команд(Алдаа); }
    }
    public static 전문통로 Нээх(int Портын_дугаар) throws 입출력예외 {
        try { return new 전문통로(Портын_дугаар);
        } catch (java.io.IOException Алдаа) { throw 예외변환.оролт_гаралт(Алдаа); }
        catch (RuntimeException Алдаа) { throw 예외변환.Гүйцэтгэх_команд(Алдаа); }
    }
    public void илгээх(String хаяг, int Портын_дугаар, String өгөгдөл) throws 입출력예외 {
        try { Харилцаа.илгээх(표준종단, хаяг, Портын_дугаар, өгөгдөл);
        } catch (java.io.IOException Алдаа) { throw 예외변환.оролт_гаралт(Алдаа); }
        catch (RuntimeException Алдаа) { throw 예외변환.Гүйцэтгэх_команд(Алдаа); }
    }
    public String 받기() throws 입출력예외 {
        try { return Харилцаа.받기(표준종단);
        } catch (java.io.IOException Алдаа) { throw 예외변환.оролт_гаралт(Алдаа); }
        catch (RuntimeException Алдаа) { throw 예외변환.Гүйцэтгэх_команд(Алдаа); }
    }
    public void 대기시간(int миллисекунд) throws 입출력예외 {
        try { Харилцаа.대기시간(표준종단, миллисекунд);
        } catch (java.io.IOException Алдаа) { throw 예외변환.оролт_гаралт(Алдаа); }
        catch (RuntimeException Алдаа) { throw 예외변환.Гүйцэтгэх_команд(Алдаа); }
    }
    public int Портын_дугаар() { return 표준종단.getLocalPort(); }
    public boolean 닫힘() { return 표준종단.isClosed(); }
    public void Хаах() { Харилцаа.Хаах(표준종단); }
}
