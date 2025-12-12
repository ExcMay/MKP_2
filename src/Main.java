import modules.AuthModule;
import modules.LogModule;
import modules.UserInterface;
import event.EventManager;

public class Main {
    public static void main(String[] args) {

        EventManager eventManager = EventManager.getInstance();

        //Модулі
        LogModule log = new LogModule();
        UserInterface ui = new UserInterface();
        AuthModule auth = new AuthModule();

        //Підписка
        eventManager.subscribe(log);
        eventManager.subscribe(ui);

        //Генерація подій
        auth.loginUser();
        System.out.println("-------------------------------------");
        auth.logoutUser();
    }
}