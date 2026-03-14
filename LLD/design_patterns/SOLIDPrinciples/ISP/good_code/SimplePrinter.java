package LLD.design_patterns.SOLIDPrinciples.ISP.good_code;

import LLD.design_patterns.SOLIDPrinciples.ISP.bad_code.Document;

public class SimplePrinter implements Printer {

    @Override
    public void print(Document doc) {
        System.out.println(" Printing the document...");
    }
    
}
