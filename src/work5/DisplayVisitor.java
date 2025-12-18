package work5;

/**
 * DisplayVisitor - клас, що імплементує інтерфейс IVisitor
 * та виводить структуру графічного інтерфейсу
 * У шаблоні Visitor виконує роль конкретного відвідувача(ConcreteVisitor)
 * @see work5.IVisitor IVisitor - Інтерфейс, що імплементується
 */

public class DisplayVisitor implements IVisitor{
    /**
     * Використовується для покращення зрозумілості виводу
     */
    private int recursion;

    /**
     * Виводить назву кнопки
     * @param button об'єкт кнопки
     */
    @Override
    public void visit(Button button) {
        System.out.println("Button "+button.getName());
    }

    /**
     * Виводить назву панелі та передає запит її елементам
     * @param panel об'єкт панелі
     */
    @Override
    public void visit(Panel panel) {
        System.out.println("Panel "+panel.getName());
        recursion++;
        for (UIElement element : panel.getElements()) {
            recursionIndent();
            element.accept(this);
        }
        recursion--;
    }

    /**
     * Виділяє елементи панелі у декоративних цілях
     */
    private void recursionIndent(){
        for (int i=0;i<recursion;i++){
            System.out.print("  |  ");
        }
    }
}
