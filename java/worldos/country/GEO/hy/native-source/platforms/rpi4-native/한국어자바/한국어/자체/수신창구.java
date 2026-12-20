// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 수신(受信)·միացք_արժեք(窓口): 들어오는 TCP 연결을 받아들이는 곳. */
public final class 수신창구 {
    private final java.net.ServerSocket 표준창구;
    private 수신창구(int Հանգույցի_թիվը) throws 입출력예외 {
        try { 표준창구 = new java.net.ServerSocket(Հանգույցի_թիվը);
        } catch (java.io.IOException Սխալ) { throw 예외변환.ներածում_արտածում(Սխալ); }
        catch (RuntimeException Սխալ) { throw 예외변환.կատարել_հրաման(Սխալ); }
    }
    public static 수신창구 Բաց(int Հանգույցի_թիվը) throws 입출력예외 {
        try { return new 수신창구(Հանգույցի_թիվը);
        } catch (java.io.IOException Սխալ) { throw 예외변환.ներածում_արտածում(Սխալ); }
        catch (RuntimeException Սխալ) { throw 예외변환.կատարել_հրաման(Սխալ); }
    }
    public կապ_d584d28a 받기() throws 입출력예외 {
        try { return new կապ_d584d28a(표준창구.accept());
        } catch (java.io.IOException Սխալ) { throw 예외변환.ներածում_արտածում(Սխալ); }
        catch (RuntimeException Սխալ) { throw 예외변환.կատարել_հրաման(Սխալ); }
    }
    public int Հանգույցի_թիվը() { return 표준창구.getLocalPort(); }
    public void 대기시간(int միլիվայրկյան) throws 입출력예외 {
        try { 표준창구.setSoTimeout(միլիվայրկյան);
        } catch (java.io.IOException Սխալ) { throw 예외변환.ներածում_արտածում(Սխալ); }
        catch (RuntimeException Սխալ) { throw 예외변환.կատարել_հրաման(Սխալ); }
    }
    public boolean 닫힘() { return 표준창구.isClosed(); }
    public void Փակ() throws 입출력예외 {
        try { 표준창구.close();
        } catch (java.io.IOException Սխալ) { throw 예외변환.ներածում_արտածում(Սխալ); }
        catch (RuntimeException Սխալ) { throw 예외변환.կատարել_հրաման(Սխալ); }
    }
}
