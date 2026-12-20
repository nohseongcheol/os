// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Монгол.자체;

/** 수신(受信)·порт_утга(窓口): 들어오는 TCP 연결을 받아들이는 곳. */
public final class 수신창구 {
    private final java.net.ServerSocket 표준창구;
    private 수신창구(int Портын_дугаар) throws 입출력예외 {
        try { 표준창구 = new java.net.ServerSocket(Портын_дугаар);
        } catch (java.io.IOException Алдаа) { throw 예외변환.оролт_гаралт(Алдаа); }
        catch (RuntimeException Алдаа) { throw 예외변환.Гүйцэтгэх_команд(Алдаа); }
    }
    public static 수신창구 Нээх(int Портын_дугаар) throws 입출력예외 {
        try { return new 수신창구(Портын_дугаар);
        } catch (java.io.IOException Алдаа) { throw 예외변환.оролт_гаралт(Алдаа); }
        catch (RuntimeException Алдаа) { throw 예외변환.Гүйцэтгэх_команд(Алдаа); }
    }
    public холболт 받기() throws 입출력예외 {
        try { return new холболт(표준창구.accept());
        } catch (java.io.IOException Алдаа) { throw 예외변환.оролт_гаралт(Алдаа); }
        catch (RuntimeException Алдаа) { throw 예외변환.Гүйцэтгэх_команд(Алдаа); }
    }
    public int Портын_дугаар() { return 표준창구.getLocalPort(); }
    public void 대기시간(int миллисекунд) throws 입출력예외 {
        try { 표준창구.setSoTimeout(миллисекунд);
        } catch (java.io.IOException Алдаа) { throw 예외변환.оролт_гаралт(Алдаа); }
        catch (RuntimeException Алдаа) { throw 예외변환.Гүйцэтгэх_команд(Алдаа); }
    }
    public boolean 닫힘() { return 표준창구.isClosed(); }
    public void Хаах() throws 입출력예외 {
        try { 표준창구.close();
        } catch (java.io.IOException Алдаа) { throw 예외변환.оролт_гаралт(Алдаа); }
        catch (RuntimeException Алдаа) { throw 예외변환.Гүйцэтгэх_команд(Алдаа); }
    }
}
