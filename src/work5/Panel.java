package work5;

/**
 * Panel - клас, що імплементує інтерфейс UIElement
 * та представляє панель у графічному інтерфейсі
 * У шаблоні Visitor виконує роль конкретного елемента(ConcreteElement)
 * @see work5.UIElement UIElement - Інтерфейс, що імплементується
 * @see work5.Button Button - Кнопки можуть бути елементом панелі
 */

public class Panel implements UIElement{
    /**
     * Назва та список елементів панелі
     */
    private String name;
    private java.util.List<UIElement> elements = new java.util.ArrayList<>();

    /**
     * Створення панелі з вказаною назвою
     * @param name Назва панелі
     */
    public Panel(String name) {
        this.name = name;
    }

    /**
     * Додання елемента до панелі
     * @param element елемент, що додається
     */
    public void  addElement(UIElement element) {
        elements.add(element);
    }

    /**
     * @return Список елементів на панелі
     */
    public java.util.List<UIElement> getElements() {
        return elements;
    }

    /**
     * @return Назва панелі
     */
    public String getName() {
        return name;
    }

    /**
     * Приймає запит відвідувача
     * @param visitor об'єкт відвідувача
     */
    @Override
    public void accept(IVisitor visitor) {
        visitor.visit(this);
    }
}