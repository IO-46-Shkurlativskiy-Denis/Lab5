package work5_task2;

/**
 * PasteAction - клас, що імплементує інтерфейс Action
 * та повідомляє про дію вставлення
 * У шаблоні Command виконує роль конкретної команди(ConcreteCommand)
 * @see work5_task2.Action Action - Інтерфейс, що імплементується
 */

public class PasteAction implements Action{
    /**
     * Повідомляє про дію вставлення
     */
    @Override
    public void execute() {
        System.out.println("Вставлення...");
    }
}
