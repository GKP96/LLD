package LLD.design_patterns.BehaviouralPatterns.memento;

public class Main {
    
    public static void main(String[] args) {
        // create a text
        Editor editor = new Editor();
        Caretaker caretaker = new Caretaker();
        editor.write("Gautam");
        caretaker.saveState(editor);
        editor.write("Pandey");
        caretaker.saveState(editor);

        System.out.println(editor.getText());

        caretaker.undo(editor);
        editor.write("Kumar");
        caretaker.saveState(editor);
        System.out.println(editor.getText());
        caretaker.undo(editor);

        System.out.println(editor.getText());

    }
}
