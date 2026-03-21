package LLD.design_patterns.BehaviouralPatterns.memento;

import java.util.Stack;

public class Caretaker {
    

    Stack<Memento> history = new Stack<>();
    
    public void saveState(Editor editor){
        history.push(editor.save());
    }

    public void undo(Editor editor){
        if(!history.isEmpty())history.pop();
        editor.restore(history.peek());
    }
}
