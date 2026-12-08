package com.example.demoemail.email;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;


@Service
@Async
public class EmailSenderServiceServiceImpl implements EmailSenderService {


    private final JavaMailSender javaMailSender;
    private final String from;
    private final String replyTo;

    public EmailSenderServiceServiceImpl(JavaMailSender javaMailSender,
                                         @Value("${app.mail.from}") String from,
                                         @Value("${app.mail.reply-to}") String replyTo) {
        this.javaMailSender = javaMailSender;
        this.from = from;
        this.replyTo = replyTo;
    }


    @Override
    public void sendEmail(String to, String title, String content) {
        MimeMessage mail = javaMailSender.createMimeMessage();
        String[] recipients = {to};
        try {
            MimeMessageHelper helper = new MimeMessageHelper(mail, true);
            helper.setTo(recipients);
            helper.setReplyTo(replyTo);
            helper.setFrom(from);
            helper.setSubject(title);
            helper.setText(content, true);
        } catch (MessagingException e) {
            throw new IllegalStateException("Nie udalo sie zbudowac wiadomosci e-mail", e);
        }
        javaMailSender.send(mail);
    }
}
