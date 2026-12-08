package com.example.demoemail.email;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Controller
public class EmailController {
    private final EmailSenderService emailSenderService;
    private final TemplateEngine templateEngine;
    private final String recipient;

    @Autowired
    public EmailController(EmailSenderService emailSenderService,
                           TemplateEngine templateEngine,
                           @Value("${app.mail.to}") String recipient){
        this.recipient = recipient;
        this.emailSenderService = emailSenderService;
        this.templateEngine = templateEngine;
    }
    @RequestMapping(value = "/", method = RequestMethod.POST)
    @ResponseBody
    public String send() {
        Context context = new Context();
        context.setVariable("header", "Blood App");
        context.setVariable("title", "Coś..........");
        context.setVariable("description", "Tutaj jakis opis...");
        String body = templateEngine.process("template", context);
        emailSenderService.sendEmail(recipient, "Newsletter", body);
        return "OK";
    }
}
