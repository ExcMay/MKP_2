package modules;

import event.EventListener;

public class UserInterface implements EventListener {

    @Override
    public void update(String event) {
        switch (event) {
            case "user_logged_in":
                System.out.println("UserInterface: Ласкаво просимо!");
                break;
            case "user_logged_out":
                System.out.println("UserInterface: До побачення!");
                break;
            default:
                System.out.println("UserInterface: Невідома подія");
        }
    }
}