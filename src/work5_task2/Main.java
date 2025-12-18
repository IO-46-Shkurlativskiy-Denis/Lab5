package work5_task2;

/**
 * Клас Main демонструє роботу програми
 * У шаблоні Command виконує роль клієнта(Client)
 * @see work5_task2.Action Action - Команда(Command)
 * @see work5_task2.CopyAction CopyAction - Конкретна команда(ConcreteCommand)
 * @see work5_task2.PasteAction PasteAction - Конкретна команда(ConcreteCommand)
 * @see work5_task2.OpenFileAction OpenFileAction - Конкретна команда(ConcreteCommand)
 * @see work5_task2.SaveFileAction SaveFileAction - Конкретна команда(ConcreteCommand)
 * @see work5_task2.MacroAction MacroAction - Конкретна команда(ConcreteCommand)
 * @see work5_task2.Invoker Invoker - Викликач(Invoker)
 */

public class Main {
    public static void main(String[] args) {
        Invoker invoker = new Invoker();

        Action open=new OpenFileAction();
        Action copy=new CopyAction();
        Action paste=new PasteAction();

        invoker.setAction(copy);
        invoker.execute();

        invoker.setAction(paste);
        invoker.execute();

        MacroAction macroAction=new MacroAction();
        macroAction.addAction(open);
        macroAction.addAction(copy);
        macroAction.addAction(paste);
        macroAction.addAction(new SaveFileAction());

        invoker.setAction(macroAction);
        invoker.execute();
    }
}
