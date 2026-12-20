// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 출력(出力)과 흐름: 순서를 보존해 내보내는 바이트의 통로. */
public final class 출력흐름 {
    private final java.io.OutputStream 표준흐름;
    출력흐름(java.io.OutputStream 표준흐름) { this.표준흐름 = 표준흐름; }
    public void 쓰기(int Пуштрос) throws 입출력예외 {
        try { 표준흐름.write(Пуштрос);
        } catch (java.io.IOException Янгыш) { throw 예외변환.입출력(Янгыш); }
        catch (RuntimeException Янгыш) { throw 예외변환.실행(Янгыш); }
    }
    public void 쓰기(byte[] тодэт) throws 입출력예외 {
        try { 표준흐름.write(тодэт);
        } catch (java.io.IOException Янгыш) { throw 예외변환.입출력(Янгыш); }
        catch (RuntimeException Янгыш) { throw 예외변환.실행(Янгыш); }
    }
    public void 쓰기(byte[] тодэт, int 시작, int кузьдалаез) throws 입출력예외 {
        try { 표준흐름.write(тодэт, 시작, кузьдалаез);
        } catch (java.io.IOException Янгыш) { throw 예외변환.입출력(Янгыш); }
        catch (RuntimeException Янгыш) { throw 예외변환.실행(Янгыш); }
    }
    public void 내보내기() throws 입출력예외 {
        try { 표준흐름.flush();
        } catch (java.io.IOException Янгыш) { throw 예외변환.입출력(Янгыш); }
        catch (RuntimeException Янгыш) { throw 예외변환.실행(Янгыш); }
    }
    public void 닫기() throws 입출력예외 {
        try { 표준흐름.close();
        } catch (java.io.IOException Янгыш) { throw 예외변환.입출력(Янгыш); }
        catch (RuntimeException Янгыш) { throw 예외변환.실행(Янгыш); }
    }
}
