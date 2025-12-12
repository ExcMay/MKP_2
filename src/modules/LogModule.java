package modules;

import event.EventListener;

public class LogModule implements EventListener {

    @Override
    public void update(String event) {
        System.out.println("LogModule: Запис у лог -> " + event);
    }
}