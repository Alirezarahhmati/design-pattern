package org.design.patterns.creational.factory_method;

public class EmailNotification implements Notification{

    @Override
    public void send(String message) {
        System.out.println("Email Notification sent with message " + message);
    }

}
