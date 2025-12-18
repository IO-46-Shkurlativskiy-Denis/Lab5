package work5_task2;

/**
 * Invoker - клас, що створює об'єкти команд та надсилає їх на виконання
 * У шаблоні Command виконує роль викликача(Invoker)
 */

public class Invoker {
    /**
     * Об'єкт дії:
     * @see work5_task2.Action Action
     */
    private Action action;

    /**
     * Встановлює дію як поточну для виконання
     * @param currentAction Об'єкт дії
     */
    public void setAction(Action currentAction){
        this.action = currentAction;
    }

    /**
     * Повідомляє про виконання поточної дії, або її відсутність
     */
    public void execute(){
        if (action != null){
            System.out.print("Виконується дія : ");
            action.execute();
        }else{
            System.out.println("Дія не призначена");
        }
    }
}
