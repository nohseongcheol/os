// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nederlands.Eigen;

/** 한국어로 aangifte·던지기·잡기를 할 nummer 있는 nummer_opmaak_fout. */
public class nummer_opmaak_fout extends nietig_argument_uitzondering {
    public nummer_opmaak_fout() { super(); }
    public nummer_opmaak_fout(String Beschrijving) { super(Beschrijving); }
    public String Beschrijving() { return getMessage(); }
}
