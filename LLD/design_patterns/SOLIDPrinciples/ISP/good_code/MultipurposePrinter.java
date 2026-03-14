package LLD.design_patterns.SOLIDPrinciples.ISP.good_code;

import LLD.design_patterns.SOLIDPrinciples.ISP.bad_code.Document;

public class MultipurposePrinter implements Copier, Printer, Scanner{

    @Override
    public void print(Document doc) {
        System.out.println(" Printing the document...");
    }

    @Override
    public void scan(Document doc) {
        System.out.println(" Scanning the document...");
    }

    @Override
    public void copy(Document doc) {
        System.out.println(" Copying the document...");
    }

}
