package work5_task2;

/**
 * MacroAction - клас, що імплементує інтерфейс Action
 * та виконує декілька дій у заданому порядку
 * У шаблоні Command виконує роль конкретної команди(ConcreteCommand)
 * @see work5_task2.Action Action - Інтерфейс, що імплементується
 */

public class MacroAction implements Action{
    /**
     * Список дій, що виконуватимуться
     */
    private java.util.List<Action> actions = new java.util.ArrayList<>();

    /**
     * Додання дії до списку
     * @param action Дія, що додається
     */
    public void addAction(Action action) {
        actions.add(action);
    }

    /**
     * Повідомляє про початок та кінець виконання списку дій, а також про самі дії у порядку виконання
     */
    @Override
    public void execute(){
        System.out.println("Виконання декількох дій...");
        for(Action action : actions){
            System.out.print("    ");
            action.execute();
        }
        System.out.println("Виконання завершене");
    }
}
