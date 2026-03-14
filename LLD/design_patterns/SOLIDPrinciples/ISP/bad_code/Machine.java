package LLD.design_patterns.SOLIDPrinciples.ISP.bad_code;

public interface Machine {
    void print(Document doc);
    void scan(Document doc);
    void copy(Document doc);
}
