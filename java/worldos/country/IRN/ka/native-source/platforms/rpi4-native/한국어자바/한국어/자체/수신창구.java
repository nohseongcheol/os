// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 수신(受信)·პორტი_მნიშვნელობა(窓口): 들어오는 TCP 연결을 받아들이는 곳. */
public final class 수신창구 {
    private final java.net.ServerSocket 표준창구;
    private 수신창구(int პორტის_ნომერი) throws 입출력예외 {
        try { 표준창구 = new java.net.ServerSocket(პორტის_ნომერი);
        } catch (java.io.IOException შეცდომა) { throw 예외변환.შეტანა_გამოტანა(შეცდომა); }
        catch (RuntimeException შეცდომა) { throw 예외변환.შესრულება_ბრძანება(შეცდომა); }
    }
    public static 수신창구 გახსნა(int პორტის_ნომერი) throws 입출력예외 {
        try { return new 수신창구(პორტის_ნომერი);
        } catch (java.io.IOException შეცდომა) { throw 예외변환.შეტანა_გამოტანა(შეცდომა); }
        catch (RuntimeException შეცდომა) { throw 예외변환.შესრულება_ბრძანება(შეცდომა); }
    }
    public კავშირი 받기() throws 입출력예외 {
        try { return new კავშირი(표준창구.accept());
        } catch (java.io.IOException შეცდომა) { throw 예외변환.შეტანა_გამოტანა(შეცდომა); }
        catch (RuntimeException შეცდომა) { throw 예외변환.შესრულება_ბრძანება(შეცდომა); }
    }
    public int პორტის_ნომერი() { return 표준창구.getLocalPort(); }
    public void დრო_ამოიწურა(int მილიწამი) throws 입출력예외 {
        try { 표준창구.setSoTimeout(მილიწამი);
        } catch (java.io.IOException შეცდომა) { throw 예외변환.შეტანა_გამოტანა(შეცდომა); }
        catch (RuntimeException შეცდომა) { throw 예외변환.შესრულება_ბრძანება(შეცდომა); }
    }
    public boolean 닫힘() { return 표준창구.isClosed(); }
    public void დახურვა() throws 입출력예외 {
        try { 표준창구.close();
        } catch (java.io.IOException შეცდომა) { throw 예외변환.შეტანა_გამოტანა(შეცდომა); }
        catch (RuntimeException შეცდომა) { throw 예외변환.შესრულება_ბრძანება(შეცდომა); }
    }
}
