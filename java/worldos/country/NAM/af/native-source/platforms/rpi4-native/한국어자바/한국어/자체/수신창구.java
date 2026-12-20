// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 수신(受信)·ombou_VALUE(窓口): 들어오는 TCP 연결을 받아들이는 곳. */
public final class 수신창구 {
    private final java.net.ServerSocket 표준창구;
    private 수신창구(int Poortnommer) throws I_O_uitsondering {
        try { 표준창구 = new java.net.ServerSocket(Poortnommer);
        } catch (java.io.IOException Fout) { throw CONVERT_uitsondering.I_O(Fout); }
        catch (RuntimeException Fout) { throw CONVERT_uitsondering.uitvoer_bevel(Fout); }
    }
    public static 수신창구 skep(int Poortnommer) throws I_O_uitsondering {
        try { return new 수신창구(Poortnommer);
        } catch (java.io.IOException Fout) { throw CONVERT_uitsondering.I_O(Fout); }
        catch (RuntimeException Fout) { throw CONVERT_uitsondering.uitvoer_bevel(Fout); }
    }
    public verbinding 받기() throws I_O_uitsondering {
        try { return new verbinding(표준창구.accept());
        } catch (java.io.IOException Fout) { throw CONVERT_uitsondering.I_O(Fout); }
        catch (RuntimeException Fout) { throw CONVERT_uitsondering.uitvoer_bevel(Fout); }
    }
    public int Poortnommer() { return 표준창구.getLocalPort(); }
    public void UITTELLING(int millisekonde) throws I_O_uitsondering {
        try { 표준창구.setSoTimeout(millisekonde);
        } catch (java.io.IOException Fout) { throw CONVERT_uitsondering.I_O(Fout); }
        catch (RuntimeException Fout) { throw CONVERT_uitsondering.uitvoer_bevel(Fout); }
    }
    public boolean 닫힘() { return 표준창구.isClosed(); }
    public void Sluit() throws I_O_uitsondering {
        try { 표준창구.close();
        } catch (java.io.IOException Fout) { throw CONVERT_uitsondering.I_O(Fout); }
        catch (RuntimeException Fout) { throw CONVERT_uitsondering.uitvoer_bevel(Fout); }
    }
}
