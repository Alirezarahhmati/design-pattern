package org.design.patterns.creational.factory_method;

public class PushNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Push Notification send with message " + message);
    }
}
