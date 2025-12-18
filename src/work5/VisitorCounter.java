package work5;

/**
 * VisitorCounter - клас, що імплементує інтерфейс IVisitor
 * та виводить кількість елементів у графічному інтерфейсі
 * У шаблоні Visitor виконує роль конкретного відвідувача(ConcreteVisitor)
 * @see work5.IVisitor IVisitor - Інтерфейс, що імплементується
 */

public class VisitorCounter implements IVisitor{
    /**
     * Кількість кнопок та панелей
     */
    private int buttonCount=0;
    private int panelCount=0;

    /**
     * Додає 1 до кількості кнопок
     * @param button об'єкт кнопки
     */
    @Override
    public void visit(Button button) {
        buttonCount++;
    }

    /**
     * Додає 1 до кількості панелей та передає запит елементам панелі
     * @param panel об'єкт панелі
     */
    @Override
    public void visit(Panel panel) {
        panelCount++;
        for(UIElement element: panel.getElements()){
            element.accept(this);
        }
    }

    /**
     * Виводить кількість кнопок та панелей
     */
    public void print(){
        System.out.println("Кнопок : "+buttonCount);
        System.out.println("Панелей : "+panelCount);
    }
}
