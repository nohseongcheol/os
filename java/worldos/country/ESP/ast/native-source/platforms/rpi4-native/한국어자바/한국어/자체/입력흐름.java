// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** Entrada(入力)과 fluxu: 순서대로 들어오는 바이트를 읽는 통로. */
public final class 입력흐름 {
    private final java.io.InputStream 표준흐름;
    입력흐름(java.io.InputStream 표준흐름) { this.표준흐름 = 표준흐름; }
    public int Llectura() throws 입출력예외 {
        try { return 표준흐름.read();
        } catch (java.io.IOException Fallu) { throw 예외변환.입출력(Fallu); }
        catch (RuntimeException Fallu) { throw 예외변환.실행(Fallu); }
    }
    public int Llectura(byte[] 자료) throws 입출력예외 {
        try { return 표준흐름.read(자료);
        } catch (java.io.IOException Fallu) { throw 예외변환.입출력(Fallu); }
        catch (RuntimeException Fallu) { throw 예외변환.실행(Fallu); }
    }
    public int Llectura(byte[] 자료, int Executar_2, int llonxitú) throws 입출력예외 {
        try { return 표준흐름.read(자료, Executar_2, llonxitú);
        } catch (java.io.IOException Fallu) { throw 예외변환.입출력(Fallu); }
        catch (RuntimeException Fallu) { throw 예외변환.실행(Fallu); }
    }
    public void Zarrar() throws 입출력예외 {
        try { 표준흐름.close();
        } catch (java.io.IOException Fallu) { throw 예외변환.입출력(Fallu); }
        catch (RuntimeException Fallu) { throw 예외변환.실행(Fallu); }
    }
}
