package work5;

/**
 * Button - клас, що імплементує інтерфейс UIElement
 * та представляє кнопку у графічному інтерфейсі
 * У шаблоні Visitor виконує роль конкретного елемента(ConcreteElement)
 * @see work5.UIElement UIElement - Інтерфейс, що імплементується
 */

public class Button implements UIElement{
    /**
     * Назва кнопки
     */
    private String name;

    /**
     * Створення кнопки з вказаною назвою
     * @param name Назва кнопки
     */
    public Button(String name){
        this.name = name;
    }

    /**
     * @return Назва кнопки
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
