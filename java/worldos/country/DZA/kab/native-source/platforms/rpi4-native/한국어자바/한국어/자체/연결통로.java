// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** Qqen(連結)·통로(通路): 상대와 이어진 TCP aṭamdan 흐름의 종단. */
public final class 연결통로 {
    private final java.net.Socket 표준연결;
    연결통로(java.net.Socket 표준연결) { this.표준연결 = 표준연결; }
    public static 연결통로 Ldi(String Tansa, int Uṭṭun_n_tewwurt) throws 입출력예외 {
        try {
            return new 연결통로(new java.net.Socket(Tansa, Uṭṭun_n_tewwurt));
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public 입력흐름 Anekcam() throws 입출력예외 {
        try { return new 입력흐름(표준연결.getInputStream());
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public 출력흐름 tuffɣa() throws 입출력예외 {
        try { return new 출력흐름(표준연결.getOutputStream());
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public void 대기시간(int n_tmilisint) throws 입출력예외 {
        try { 표준연결.setSoTimeout(n_tmilisint);
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public int Uṭṭun_n_tewwurt() { return 표준연결.getPort(); }
    public int 지역접속번호() { return 표준연결.getLocalPort(); }
    public boolean 닫힘() { return 표준연결.isClosed(); }
    public boolean Iqqen() { return 표준연결.isConnected(); }
    public void Mdel() throws 입출력예외 {
        try { 표준연결.close();
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
}
