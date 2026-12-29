package com.bank.notification;

public interface MessageSender {

    void send(String customerId, String text);
}
