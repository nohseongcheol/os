// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 연결(連結)·통로(通路): 상대와 이어진 TCP ပၢႆႉ 흐름의 종단. */
public final class 연결통로 {
    private final java.net.Socket 표준연결;
    연결통로(java.net.Socket 표준연결) { this.표준연결 = 표준연결; }
    public static 연결통로 열기(String 주소, int 접속번호) throws 입출력예외 {
        try {
            return new 연결통로(new java.net.Socket(주소, 접속번호));
        } catch (java.io.IOException ၽိတ်းပိူင်ႈ) { throw 예외변환.입출력(ၽိတ်းပိူင်ႈ); }
        catch (RuntimeException ၽိတ်းပိူင်ႈ) { throw 예외변환.실행(ၽိတ်းပိူင်ႈ); }
    }
    public 입력흐름 입력() throws 입출력예외 {
        try { return new 입력흐름(표준연결.getInputStream());
        } catch (java.io.IOException ၽိတ်းပိူင်ႈ) { throw 예외변환.입출력(ၽိတ်းပိူင်ႈ); }
        catch (RuntimeException ၽိတ်းပိူင်ႈ) { throw 예외변환.실행(ၽိတ်းပိူင်ႈ); }
    }
    public 출력흐름 출력() throws 입출력예외 {
        try { return new 출력흐름(표준연결.getOutputStream());
        } catch (java.io.IOException ၽိတ်းပိူင်ႈ) { throw 예외변환.입출력(ၽိတ်းပိူင်ႈ); }
        catch (RuntimeException ၽိတ်းပိူင်ႈ) { throw 예외변환.실행(ၽိတ်းပိူင်ႈ); }
    }
    public void 대기시간(int မီႇလီႇၸႅၵ်ႉၵၢၼ်ႉ) throws 입출력예외 {
        try { 표준연결.setSoTimeout(မီႇလီႇၸႅၵ်ႉၵၢၼ်ႉ);
        } catch (java.io.IOException ၽိတ်းပိူင်ႈ) { throw 예외변환.입출력(ၽိတ်းပိူင်ႈ); }
        catch (RuntimeException ၽိတ်းပိူင်ႈ) { throw 예외변환.실행(ၽိတ်းပိူင်ႈ); }
    }
    public int 접속번호() { return 표준연결.getPort(); }
    public int 지역접속번호() { return 표준연결.getLocalPort(); }
    public boolean 닫힘() { return 표준연결.isClosed(); }
    public boolean 연결됨() { return 표준연결.isConnected(); }
    public void ပိၵ်ႉ() throws 입출력예외 {
        try { 표준연결.close();
        } catch (java.io.IOException ၽိတ်းပိူင်ႈ) { throw 예외변환.입출력(ၽိတ်းပိူင်ႈ); }
        catch (RuntimeException ၽိတ်းပိူင်ႈ) { throw 예외변환.실행(ၽိတ်းပိူင်ႈ); }
    }
}
