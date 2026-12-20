// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 출력(出力)과 흐름: 순서를 보존해 내보내는 바이트의 통로. */
public final class 출력흐름 {
    private final java.io.OutputStream 표준흐름;
    출력흐름(java.io.OutputStream 표준흐름) { this.표준흐름 = 표준흐름; }
    public void Binivîse(int Nirx) throws 입출력예외 {
        try { 표준흐름.write(Nirx);
        } catch (java.io.IOException Çewtî) { throw 예외변환.입출력(Çewtî); }
        catch (RuntimeException Çewtî) { throw 예외변환.실행(Çewtî); }
    }
    public void Binivîse(byte[] 자료) throws 입출력예외 {
        try { 표준흐름.write(자료);
        } catch (java.io.IOException Çewtî) { throw 예외변환.입출력(Çewtî); }
        catch (RuntimeException Çewtî) { throw 예외변환.실행(Çewtî); }
    }
    public void Binivîse(byte[] 자료, int Bimeşîne, int dirêjahî) throws 입출력예외 {
        try { 표준흐름.write(자료, Bimeşîne, dirêjahî);
        } catch (java.io.IOException Çewtî) { throw 예외변환.입출력(Çewtî); }
        catch (RuntimeException Çewtî) { throw 예외변환.실행(Çewtî); }
    }
    public void 내보내기() throws 입출력예외 {
        try { 표준흐름.flush();
        } catch (java.io.IOException Çewtî) { throw 예외변환.입출력(Çewtî); }
        catch (RuntimeException Çewtî) { throw 예외변환.실행(Çewtî); }
    }
    public void Bigire() throws 입출력예외 {
        try { 표준흐름.close();
        } catch (java.io.IOException Çewtî) { throw 예외변환.입출력(Çewtî); }
        catch (RuntimeException Çewtî) { throw 예외변환.실행(Çewtî); }
    }
}
