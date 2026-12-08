package com.example.demoemail.email;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;

import javax.mail.MessagingException;

import static org.junit.jupiter.api.Assertions.*;

// Wysyła prawdziwego maila: uruchamia się tylko z ustawionym MAIL_PASSWORD.
@EnabledIfEnvironmentVariable(named = "MAIL_PASSWORD", matches = ".+")
class SendMailTest {

    @Test
    void main() throws MessagingException {
        new SendMail().send();
    }

    @Test
    void send() {

    }
}
