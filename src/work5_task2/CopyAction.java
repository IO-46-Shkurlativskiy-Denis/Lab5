package work5_task2;

/**
 * CopyAction - клас, що імплементує інтерфейс Action
 * та повідомляє про дію копіювання
 * У шаблоні Command виконує роль конкретної команди(ConcreteCommand)
 * @see work5_task2.Action Action - Інтерфейс, що імплементується
 */

public class CopyAction implements Action{
    /**
     * Повідомляє про дію копіювання
     */
    @Override
    public void execute() {
        System.out.println("Копіювання...");
    }
}
