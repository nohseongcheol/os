// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** Унос(入力)과 흐름: 순서대로 들어오는 바이트를 읽는 통로. */
public final class 입력흐름 {
    private final java.io.InputStream 표준흐름;
    입력흐름(java.io.InputStream 표준흐름) { this.표준흐름 = 표준흐름; }
    public int Чита() throws 입출력예외 {
        try { return 표준흐름.read();
        } catch (java.io.IOException ГРЕШКА) { throw 예외변환.입출력(ГРЕШКА); }
        catch (RuntimeException ГРЕШКА) { throw 예외변환.실행(ГРЕШКА); }
    }
    public int Чита(byte[] податак) throws 입출력예외 {
        try { return 표준흐름.read(податак);
        } catch (java.io.IOException ГРЕШКА) { throw 예외변환.입출력(ГРЕШКА); }
        catch (RuntimeException ГРЕШКА) { throw 예외변환.실행(ГРЕШКА); }
    }
    public int Чита(byte[] податак, int Покрени, int дужина) throws 입출력예외 {
        try { return 표준흐름.read(податак, Покрени, дужина);
        } catch (java.io.IOException ГРЕШКА) { throw 예외변환.입출력(ГРЕШКА); }
        catch (RuntimeException ГРЕШКА) { throw 예외변환.실행(ГРЕШКА); }
    }
    public void Затворен() throws 입출력예외 {
        try { 표준흐름.close();
        } catch (java.io.IOException ГРЕШКА) { throw 예외변환.입출력(ГРЕШКА); }
        catch (RuntimeException ГРЕШКА) { throw 예외변환.실행(ГРЕШКА); }
    }
}
