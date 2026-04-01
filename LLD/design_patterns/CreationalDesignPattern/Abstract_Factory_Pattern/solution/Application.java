package LLD.design_patterns.CreationalDesignPattern.Abstract_Factory_Pattern.solution;



 /*
     * Notes:
     * Create interface of product --> implement it to create concrete products
     * create interface of factory --> implement it to create concreate factory
     * Factory creates one object, Abstract Factory creates a family of related
     * objects.
     */

     interface Button {

        void click();
    }

     interface ScrollBar {

        void scroll();
    }

    // create the product.
     class WindowsButton implements Button {

        @Override
        public void click() {
            System.out.println("rendering windows button ...");
        }

    }

     class WindowsScrollBar implements ScrollBar {

        @Override
        public void scroll() {
            System.out.println("rendering windows scrollbar ...");
        }

    }

     class MacOSButton implements Button {

        @Override
        public void click() {
            System.out.println("rendering MacOS button ...");
        }

    }

     class MacOSScrollBar implements ScrollBar {

        @Override
        public void scroll() {
            System.out.println("rendering MacOS scrollbar ...");
        }

    }

     interface UIFactory {

        Button createButton();

        ScrollBar createScrollBar();
    }

    // Concrete Implementation
    class WindowsFactory implements UIFactory {

        @Override
        public Button createButton() {
            return new WindowsButton();
        }

        @Override
        public ScrollBar createScrollBar() {
            return new WindowsScrollBar();
        }
    }

    class MacOSFactory implements UIFactory {

        @Override
        public Button createButton() {
            return new MacOSButton();
        }

        @Override
        public ScrollBar createScrollBar() {
            return new MacOSScrollBar();
        }
    }
public class Application {

    private Button button;
    private ScrollBar scrollBar;

    public Application(UIFactory uiFactory){
        this.button = uiFactory.createButton();
        this.scrollBar = uiFactory.createScrollBar();
    }

    void renderUI(){
        button.click();
        scrollBar.scroll();
    }
    public static void main(String[] args) {
        Application application = new Application(new WindowsFactory());
        application.renderUI();
        application = new Application(new MacOSFactory());
        application.renderUI();
    }


   
}
