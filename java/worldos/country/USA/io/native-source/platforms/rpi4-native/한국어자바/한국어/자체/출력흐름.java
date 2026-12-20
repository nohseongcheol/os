// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 출력(出力)과 흐름: 순서를 보존해 내보내는 바이트의 통로. */
public final class 출력흐름 {
    private final java.io.OutputStream 표준흐름;
    출력흐름(java.io.OutputStream 표준흐름) { this.표준흐름 = 표준흐름; }
    public void 쓰기(int Valoro) throws 입출력예외 {
        try { 표준흐름.write(Valoro);
        } catch (java.io.IOException Eroro) { throw 예외변환.입출력(Eroro); }
        catch (RuntimeException Eroro) { throw 예외변환.실행(Eroro); }
    }
    public void 쓰기(byte[] datumi) throws 입출력예외 {
        try { 표준흐름.write(datumi);
        } catch (java.io.IOException Eroro) { throw 예외변환.입출력(Eroro); }
        catch (RuntimeException Eroro) { throw 예외변환.실행(Eroro); }
    }
    public void 쓰기(byte[] datumi, int 시작, int longeso) throws 입출력예외 {
        try { 표준흐름.write(datumi, 시작, longeso);
        } catch (java.io.IOException Eroro) { throw 예외변환.입출력(Eroro); }
        catch (RuntimeException Eroro) { throw 예외변환.실행(Eroro); }
    }
    public void 내보내기() throws 입출력예외 {
        try { 표준흐름.flush();
        } catch (java.io.IOException Eroro) { throw 예외변환.입출력(Eroro); }
        catch (RuntimeException Eroro) { throw 예외변환.실행(Eroro); }
    }
    public void Klozez() throws 입출력예외 {
        try { 표준흐름.close();
        } catch (java.io.IOException Eroro) { throw 예외변환.입출력(Eroro); }
        catch (RuntimeException Eroro) { throw 예외변환.실행(Eroro); }
    }
}
