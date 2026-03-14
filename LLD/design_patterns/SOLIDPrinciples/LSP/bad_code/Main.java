package LLD.design_patterns.SOLIDPrinciples.LSP.bad_code;

public class Main {
    public static void main(String[] args) {
        File file = new ReadOnlyFile();
        file.write();// This is the voilation of LSP the read only file should not support write method.
    }
}
