package com.example.demoemail.email;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import javax.mail.Session;
import javax.mail.internet.MimeMessage;

import org.junit.jupiter.api.Test;
import org.springframework.mail.javamail.JavaMailSender;

class EmailSenderServiceServiceImplTest {

    @Test
    void sendEmailSendsMessageThroughMailSender() {
        JavaMailSender sender = mock(JavaMailSender.class);
        when(sender.createMimeMessage()).thenReturn(new MimeMessage((Session) null));
        EmailSenderServiceServiceImpl service =
                new EmailSenderServiceServiceImpl(sender, "from@example.com", "reply@example.com");

        service.sendEmail("to@example.com", "temat", "<p>tresc</p>");

        verify(sender).send(any(MimeMessage.class));
    }
}
