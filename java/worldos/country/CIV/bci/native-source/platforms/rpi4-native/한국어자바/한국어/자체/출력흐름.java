// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 출력(出力)과 흐름: 순서를 보존해 내보내는 바이트의 통로. */
public final class 출력흐름 {
    private final java.io.OutputStream 표준흐름;
    출력흐름(java.io.OutputStream 표준흐름) { this.표준흐름 = 표준흐름; }
    public void 쓰기(int I_noun_ndè) throws 입출력예외 {
        try { 표준흐름.write(I_noun_ndè);
        } catch (java.io.IOException Sa_to_fouanlè) { throw 예외변환.입출력(Sa_to_fouanlè); }
        catch (RuntimeException Sa_to_fouanlè) { throw 예외변환.실행(Sa_to_fouanlè); }
    }
    public void 쓰기(byte[] 자료) throws 입출력예외 {
        try { 표준흐름.write(자료);
        } catch (java.io.IOException Sa_to_fouanlè) { throw 예외변환.입출력(Sa_to_fouanlè); }
        catch (RuntimeException Sa_to_fouanlè) { throw 예외변환.실행(Sa_to_fouanlè); }
    }
    public void 쓰기(byte[] 자료, int 시작, int 길이) throws 입출력예외 {
        try { 표준흐름.write(자료, 시작, 길이);
        } catch (java.io.IOException Sa_to_fouanlè) { throw 예외변환.입출력(Sa_to_fouanlè); }
        catch (RuntimeException Sa_to_fouanlè) { throw 예외변환.실행(Sa_to_fouanlè); }
    }
    public void 내보내기() throws 입출력예외 {
        try { 표준흐름.flush();
        } catch (java.io.IOException Sa_to_fouanlè) { throw 예외변환.입출력(Sa_to_fouanlè); }
        catch (RuntimeException Sa_to_fouanlè) { throw 예외변환.실행(Sa_to_fouanlè); }
    }
    public void 닫기() throws 입출력예외 {
        try { 표준흐름.close();
        } catch (java.io.IOException Sa_to_fouanlè) { throw 예외변환.입출력(Sa_to_fouanlè); }
        catch (RuntimeException Sa_to_fouanlè) { throw 예외변환.실행(Sa_to_fouanlè); }
    }
}
