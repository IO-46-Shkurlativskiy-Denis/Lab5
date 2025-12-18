package work5_task2;

/**
 * OpenFileAction - клас, що імплементує інтерфейс Action
 * та повідомляє про дію відкриття файлу
 * У шаблоні Command виконує роль конкретної команди(ConcreteCommand)
 * @see work5_task2.Action Action - Інтерфейс, що імплементується
 */

public class OpenFileAction implements Action{
    /**
     * Повідомляє про дію відкриття файлу
     */
    @Override
    public void execute() {
        System.out.println("Відкриття...");
    }
}
