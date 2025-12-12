package modules;

import event.EventManager;

public class AuthModule {

    public void loginUser() {
        System.out.println("AuthModule: Користувач авторизувався.");
        EventManager.getInstance().notify("user_logged_in");
    }

    public void logoutUser() {
        System.out.println("AuthModule: Користувач вийшов із системи.");
        EventManager.getInstance().notify("user_logged_out");
    }
}