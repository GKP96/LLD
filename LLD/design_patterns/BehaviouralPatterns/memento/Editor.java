package LLD.design_patterns.BehaviouralPatterns.memento;

/*Originator 
what originator will do
1. It will save the Memento
2. Restore the memento 

 */
public class Editor {
    private String text;

    public void write(String msg){
        this.text = msg;
    }
    public Memento save(){
        return new Memento(text);
    }

    public void restore(Memento memento){
        this.text = memento.getContext();
    }

    public String getText(){
        return this.text;
    }

}
