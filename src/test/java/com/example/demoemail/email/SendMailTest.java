package com.example.demoemail.email;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class SendMailTest {

    /** Test nie laczy sie z prawdziwym SMTP - sprawdza tylko walidacje konfiguracji (brak zmiennych srodowiskowych). */
    @Test
    @org.junit.jupiter.api.condition.DisabledIfEnvironmentVariable(named = "MAIL_PASSWORD", matches = ".+")
    void sendWithoutCredentialsFails() {
        assertThrows(IllegalStateException.class, () -> new SendMail().send());
    }
}
