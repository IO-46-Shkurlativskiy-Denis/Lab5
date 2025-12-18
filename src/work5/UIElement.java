package work5;

/**
 * UIElement - інтерфейс, що має метод accept
 * У шаблоні Visitor виконує роль елемента(Element)
 */

public interface UIElement {
    /**
     * Прийняти запит від відвідувача(Visitor)
     * @param visitor об'єкт відвідувача
     */
    void accept(IVisitor visitor);
}
