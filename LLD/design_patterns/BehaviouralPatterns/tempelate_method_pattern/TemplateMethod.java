package LLD.design_patterns.BehaviouralPatterns.tempelate_method_pattern;

abstract class DataParser{
    public void dataParse(){
        openFile();
        parse();
        closeFile();
    }
    public void openFile(){
        System.out.println("Opening file...");
    }
    public void closeFile(){
        System.out.println("Closing file...");
    }
    abstract public void parse();
}

class CSVParser extends DataParser{

    @Override
    public void parse() {
        System.out.println("Parsing CSV data");
    }

}
class JSONParser extends DataParser{

    @Override
    public void parse() {
        
        System.out.println("Parsing JSON data");
    }
    
}
public class TemplateMethod {

    public static void main(String[] args) {
        CSVParser csvParser = new CSVParser();
        csvParser.parse();
        JSONParser jsonParser = new JSONParser();
        jsonParser.parse();
        
    }
    
}
