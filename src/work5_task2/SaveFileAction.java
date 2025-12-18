package work5_task2;

/**
 * SaveFileAction - клас, що імплементує інтерфейс Action
 * та повідомляє про дію збереження файлу
 * У шаблоні Command виконує роль конкретної команди(ConcreteCommand)
 * @see work5_task2.Action Action - Інтерфейс, що імплементується
 */

public class SaveFileAction implements Action{
    /**
     * Повідомляє про дію збереження файлу
     */
    @Override
    public void execute(){
        System.out.println("Збереження...");
    }
}
