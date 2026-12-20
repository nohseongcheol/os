// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** Wychōd(出力)과 흐름: 순서를 보존해 내보내는 바이트의 통로. */
public final class 출력흐름 {
    private final java.io.OutputStream 표준흐름;
    출력흐름(java.io.OutputStream 표준흐름) { this.표준흐름 = 표준흐름; }
    public void 쓰기(int Werta) throws 입출력예외 {
        try { 표준흐름.write(Werta);
        } catch (java.io.IOException Feler) { throw 예외변환.입출력(Feler); }
        catch (RuntimeException Feler) { throw 예외변환.실행(Feler); }
    }
    public void 쓰기(byte[] 자료) throws 입출력예외 {
        try { 표준흐름.write(자료);
        } catch (java.io.IOException Feler) { throw 예외변환.입출력(Feler); }
        catch (RuntimeException Feler) { throw 예외변환.실행(Feler); }
    }
    public void 쓰기(byte[] 자료, int 시작, int dugość) throws 입출력예외 {
        try { 표준흐름.write(자료, 시작, dugość);
        } catch (java.io.IOException Feler) { throw 예외변환.입출력(Feler); }
        catch (RuntimeException Feler) { throw 예외변환.실행(Feler); }
    }
    public void 내보내기() throws 입출력예외 {
        try { 표준흐름.flush();
        } catch (java.io.IOException Feler) { throw 예외변환.입출력(Feler); }
        catch (RuntimeException Feler) { throw 예외변환.실행(Feler); }
    }
    public void Zawrzij() throws 입출력예외 {
        try { 표준흐름.close();
        } catch (java.io.IOException Feler) { throw 예외변환.입출력(Feler); }
        catch (RuntimeException Feler) { throw 예외변환.실행(Feler); }
    }
}
