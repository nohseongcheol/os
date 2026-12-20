// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 전문(電文)·կապուղի_մուտքագրում(通路): 경계를 가진 UDP 자료를 주고받는 종단. */
public final class 전문통로 {
    private final java.net.DatagramSocket 표준종단;
    private 전문통로(int Հանգույցի_թիվը) throws 입출력예외 {
        try { 표준종단 = 통신.Բաց(Հանգույցի_թիվը);
        } catch (java.io.IOException Սխալ) { throw 예외변환.ներածում_արտածում(Սխալ); }
        catch (RuntimeException Սխալ) { throw 예외변환.կատարել_հրաման(Սխալ); }
    }
    public static 전문통로 Բաց(int Հանգույցի_թիվը) throws 입출력예외 {
        try { return new 전문통로(Հանգույցի_թիվը);
        } catch (java.io.IOException Սխալ) { throw 예외변환.ներածում_արտածում(Սխալ); }
        catch (RuntimeException Սխալ) { throw 예외변환.կատարել_հրաման(Սխալ); }
    }
    public void ուղարկել(String հասցե, int Հանգույցի_թիվը, String տվյալ) throws 입출력예외 {
        try { 통신.ուղարկել(표준종단, հասցե, Հանգույցի_թիվը, տվյալ);
        } catch (java.io.IOException Սխալ) { throw 예외변환.ներածում_արտածում(Սխալ); }
        catch (RuntimeException Սխալ) { throw 예외변환.կատարել_հրաման(Սխալ); }
    }
    public String 받기() throws 입출력예외 {
        try { return 통신.받기(표준종단);
        } catch (java.io.IOException Սխալ) { throw 예외변환.ներածում_արտածում(Սխալ); }
        catch (RuntimeException Սխալ) { throw 예외변환.կատարել_հրաման(Սխալ); }
    }
    public void 대기시간(int միլիվայրկյան) throws 입출력예외 {
        try { 통신.대기시간(표준종단, միլիվայրկյան);
        } catch (java.io.IOException Սխալ) { throw 예외변환.ներածում_արտածում(Սխալ); }
        catch (RuntimeException Սխալ) { throw 예외변환.կատարել_հրաման(Սխալ); }
    }
    public int Հանգույցի_թիվը() { return 표준종단.getLocalPort(); }
    public boolean 닫힘() { return 표준종단.isClosed(); }
    public void Փակ() { 통신.Փակ(표준종단); }
}
