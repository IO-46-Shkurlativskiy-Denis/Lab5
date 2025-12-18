package work5;

/**
 * Клас Main створює кілька панелей та кнопок, об'єднує їх у деревоподібну структуру та відвідує її двома способами
 * @see work5.UIElement UIElement - Елемент(Element)
 * @see work5.Button Button - Конкретний елемент(ConcreteElement)
 * @see work5.Panel Panel - Конкретний елемент(ConcreteElement)
 * @see work5.IVisitor IVisitor - Відвідувач(Visitor)
 * @see work5.VisitorCounter VisitorCounter - Конкретний відвідувач(ConcreteVisitor)
 * @see work5.DisplayVisitor DisplayVisitor - Конкретний відвідувач(ConcreteVisitor)
 */

public class Main {
    public static void main(String[] args) {
        Panel mainPanel=new Panel("Main Panel");
        Panel toolbar=new Panel("Toolbar");
        Panel settingsPanel=new Panel("Settings");

        mainPanel.addElement(new Button("Close Main Panel"));
        mainPanel.addElement(toolbar);

        toolbar.addElement(new Button("Load"));
        toolbar.addElement(settingsPanel);
        toolbar.addElement(new Button("Save"));

        settingsPanel.addElement(new Button("Change theme"));
        settingsPanel.addElement(new Button("Change language"));

        VisitorCounter counter=new VisitorCounter();
        mainPanel.accept(counter);
        counter.print();

        System.out.println("-----------------");

        DisplayVisitor display=new DisplayVisitor();
        mainPanel.accept(display);
    }
}