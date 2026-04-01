package LLD.design_patterns.CreationalDesignPattern.Abstract_Factory_Pattern.problem;
//Windows UI Components
/*
Notes:
Problem in this code is tight coupling.
 */

class WindowsButton{
    public void render(){
        System.out.println("Rendering windows button");
    }
}
class WindowsScrollBar{
    public void render(){
        System.out.println("Rendering windows scrollbar");
    }
}

//Mac UI components
class MacOSButton{
    public void render(){
        System.out.println("Rendering MacOS button");
    }
}
class MacOSScrollBar{
    public void render(){
        System.out.println("Rendering MacOS scrollbar");
    }
}


public class Application {
    public static void main(String[] args) {
        //Windows UI
        WindowsButton button = new WindowsButton();
        WindowsScrollBar scrollBar = new WindowsScrollBar();
        //Mac UI
        button.render();
        scrollBar.render();
    }
}
