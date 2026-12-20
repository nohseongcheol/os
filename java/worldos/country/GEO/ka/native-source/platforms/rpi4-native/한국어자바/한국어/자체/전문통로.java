// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 전문(電文)·არხი_შენატანი(通路): 경계를 가진 UDP 자료를 주고받는 종단. */
public final class 전문통로 {
    private final java.net.DatagramSocket 표준종단;
    private 전문통로(int პორტის_ნომერი) throws 입출력예외 {
        try { 표준종단 = კომუნიკაცია.გახსნა(პორტის_ნომერი);
        } catch (java.io.IOException შეცდომა) { throw 예외변환.შეტანა_გამოტანა(შეცდომა); }
        catch (RuntimeException შეცდომა) { throw 예외변환.შესრულება_ბრძანება(შეცდომა); }
    }
    public static 전문통로 გახსნა(int პორტის_ნომერი) throws 입출력예외 {
        try { return new 전문통로(პორტის_ნომერი);
        } catch (java.io.IOException შეცდომა) { throw 예외변환.შეტანა_გამოტანა(შეცდომა); }
        catch (RuntimeException შეცდომა) { throw 예외변환.შესრულება_ბრძანება(შეცდომა); }
    }
    public void გაგზავნა(String მისამართი, int პორტის_ნომერი, String მონაცემები) throws 입출력예외 {
        try { კომუნიკაცია.გაგზავნა(표준종단, მისამართი, პორტის_ნომერი, მონაცემები);
        } catch (java.io.IOException შეცდომა) { throw 예외변환.შეტანა_გამოტანა(შეცდომა); }
        catch (RuntimeException შეცდომა) { throw 예외변환.შესრულება_ბრძანება(შეცდომა); }
    }
    public String 받기() throws 입출력예외 {
        try { return კომუნიკაცია.받기(표준종단);
        } catch (java.io.IOException შეცდომა) { throw 예외변환.შეტანა_გამოტანა(შეცდომა); }
        catch (RuntimeException შეცდომა) { throw 예외변환.შესრულება_ბრძანება(შეცდომა); }
    }
    public void დრო_ამოიწურა(int მილიწამი) throws 입출력예외 {
        try { კომუნიკაცია.დრო_ამოიწურა(표준종단, მილიწამი);
        } catch (java.io.IOException შეცდომა) { throw 예외변환.შეტანა_გამოტანა(შეცდომა); }
        catch (RuntimeException შეცდომა) { throw 예외변환.შესრულება_ბრძანება(შეცდომა); }
    }
    public int პორტის_ნომერი() { return 표준종단.getLocalPort(); }
    public boolean 닫힘() { return 표준종단.isClosed(); }
    public void დახურვა() { კომუნიკაცია.დახურვა(표준종단); }
}
