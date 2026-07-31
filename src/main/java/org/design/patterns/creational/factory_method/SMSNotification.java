package org.design.patterns.creational.factory_method;

public class SMSNotification implements Notification {

    @Override
    public void send(String message) {
        System.out.println("SMS notification send with message: " + message);
    }

}
