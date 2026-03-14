package LLD.design_patterns.SOLIDPrinciples.LSP.good_code;

public class Main {
    

    public static void readAnyFile(ReadOnlyFile readableFile){
        readableFile.read();
    }

    public static void main(String[] args) {

        ReadOnlyFile readableFile = new ReadOnlyFile();
        ReadOnlyFile writableFile = new WritableFile();
        readAnyFile(readableFile);
        readAnyFile(writableFile);
    }
}
