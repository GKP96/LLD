package LLD.design_patterns.BehaviouralPatterns.memento;
/*This class will capture the snapshot of current state of editor */
public class Memento {
    
    private String message;

    public Memento(String message){
        this.message = message;
    }
    public String getContext(){
        return message;
    }
}
