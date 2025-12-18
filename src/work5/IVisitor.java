package work5;

/**
 * IVisitor - інтерфейс, що має методи visit(Для кнопок) та visit(для панелей)
 * У шаблоні Visitor виконує роль відвідувача(Visitor)
 */

public interface IVisitor {
    /**
     * "Відвідати" кнопку
     * @param button об'єкт кнопки
     */
    void visit(Button button);

    /**
     * "Відвідати" панель
     * @param panel об'єкт панелі
     */
    void visit(Panel panel);
}
