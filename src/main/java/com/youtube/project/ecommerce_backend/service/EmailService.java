package com.youtube.project.ecommerce_backend.service;

import com.auth0.jwt.interfaces.Verification;
import com.youtube.project.ecommerce_backend.exception.EmailFailureException;
import com.youtube.project.ecommerce_backend.model.LocalUser;
import com.youtube.project.ecommerce_backend.model.VerificationToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    @Value("${email.from}")
    private String fromAddress;

    @Value("${app.frontend.url}")
    private String frontendUrl;

    @Autowired
    private JavaMailSender javaMailSender;


    private SimpleMailMessage makeMailMessage() {
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setFrom(fromAddress);
        return simpleMailMessage;

    }
    public void sendVerificationEmail(VerificationToken verificationToken) throws EmailFailureException {
        SimpleMailMessage message = makeMailMessage();
        message.setTo(verificationToken.getUser().getEmail());
        message.setSubject("Verify your email to activate your account.");
        message.setText("Please follow the link below to verify your email to activate your account.\n"
        +frontendUrl+"auth/verify?token="+verificationToken.getToken());
        try {
            javaMailSender.send(message);
        }catch (MailException ex) {
            throw new EmailFailureException();
        }

    }
    public void sendPasswordResetEmail(LocalUser user,String token) throws EmailFailureException {
        SimpleMailMessage message = makeMailMessage();
        message.setTo(user.getEmail());
        message.setSubject("Your password reset link has been sent to your account.");
        message.setText("Your requestes password reset link has been sent to your account.\n"+frontendUrl+"auth/reset?token="+token);
        try {
            javaMailSender.send(message);
        }
        catch (MailException ex) {
            throw new EmailFailureException();
        }

    }
}
