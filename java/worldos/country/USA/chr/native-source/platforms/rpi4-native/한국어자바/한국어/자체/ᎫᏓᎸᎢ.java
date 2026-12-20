// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** ᎫᏓᎳ(連結)·ᎦᎳᏅᏛ_Ꭵ_ᎧᏁᏉᎢᏍᏙᏗ(通路): 상대와 이어진 TCP byte_ᏧᎬᏩᎶᏗᏯ 흐름의 종단. */
public final class ᎫᏓᎸᎢ {
    private final java.net.Socket 표준연결;
    ᎫᏓᎸᎢ(java.net.Socket 표준연결) { this.표준연결 = 표준연결; }
    public static ᎫᏓᎸᎢ ᎯᏍᏚᎢ(String ᎪᏪᎵ_ᏫᏗᎦᏅᏗ, int 접속번호) throws 입출력예외 {
        try {
            return new ᎫᏓᎸᎢ(new java.net.Socket(ᎪᏪᎵ_ᏫᏗᎦᏅᏗ, 접속번호));
        } catch (java.io.IOException ᎦᎵᏓᏍᏔᏅ) { throw 예외변환.I_O(ᎦᎵᏓᏍᏔᏅ); }
        catch (RuntimeException ᎦᎵᏓᏍᏔᏅ) { throw 예외변환.ᎠᎴᏅᏗᏱ_ᎤᏁᏤᎸᎩ(ᎦᎵᏓᏍᏔᏅ); }
    }
    public 입력흐름 입력() throws 입출력예외 {
        try { return new 입력흐름(표준연결.getInputStream());
        } catch (java.io.IOException ᎦᎵᏓᏍᏔᏅ) { throw 예외변환.I_O(ᎦᎵᏓᏍᏔᏅ); }
        catch (RuntimeException ᎦᎵᏓᏍᏔᏅ) { throw 예외변환.ᎠᎴᏅᏗᏱ_ᎤᏁᏤᎸᎩ(ᎦᎵᏓᏍᏔᏅ); }
    }
    public 출력흐름 출력() throws 입출력예외 {
        try { return new 출력흐름(표준연결.getOutputStream());
        } catch (java.io.IOException ᎦᎵᏓᏍᏔᏅ) { throw 예외변환.I_O(ᎦᎵᏓᏍᏔᏅ); }
        catch (RuntimeException ᎦᎵᏓᏍᏔᏅ) { throw 예외변환.ᎠᎴᏅᏗᏱ_ᎤᏁᏤᎸᎩ(ᎦᎵᏓᏍᏔᏅ); }
    }
    public void 대기시간(int ᏌᏉ_ᎢᏯᎦᎨᎵᏁᎢ_ᎠᏎᏢ) throws 입출력예외 {
        try { 표준연결.setSoTimeout(ᏌᏉ_ᎢᏯᎦᎨᎵᏁᎢ_ᎠᏎᏢ);
        } catch (java.io.IOException ᎦᎵᏓᏍᏔᏅ) { throw 예외변환.I_O(ᎦᎵᏓᏍᏔᏅ); }
        catch (RuntimeException ᎦᎵᏓᏍᏔᏅ) { throw 예외변환.ᎠᎴᏅᏗᏱ_ᎤᏁᏤᎸᎩ(ᎦᎵᏓᏍᏔᏅ); }
    }
    public int 접속번호() { return 표준연결.getPort(); }
    public int 지역접속번호() { return 표준연결.getLocalPort(); }
    public boolean 닫힘() { return 표준연결.isClosed(); }
    public boolean 연결됨() { return 표준연결.isConnected(); }
    public void ᎯᏍᏚᎲᎦ() throws 입출력예외 {
        try { 표준연결.close();
        } catch (java.io.IOException ᎦᎵᏓᏍᏔᏅ) { throw 예외변환.I_O(ᎦᎵᏓᏍᏔᏅ); }
        catch (RuntimeException ᎦᎵᏓᏍᏔᏅ) { throw 예외변환.ᎠᎴᏅᏗᏱ_ᎤᏁᏤᎸᎩ(ᎦᎵᏓᏍᏔᏅ); }
    }
}
