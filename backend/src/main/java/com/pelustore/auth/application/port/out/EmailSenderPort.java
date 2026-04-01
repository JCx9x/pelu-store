package com.pelustore.auth.application.port.out;

public interface EmailSenderPort {

    void sendHtml(String to, String subject, String html);
}
