package pl.kurs.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import pl.kurs.model.EmailNotification;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService {
    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromMail;

    public void sendEmail(EmailNotification emailNotification) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();

            message.setFrom(fromMail);
            message.setTo(emailNotification.getTo().toArray(new String[0]));
            message.setSubject(emailNotification.getSubject());
            message.setText(emailNotification.getBody());

            mailSender.send(message);
            log.info("Email sent successfully to: {} at: {}",
                    emailNotification.getTo(), emailNotification.getTimestamp());
        } catch (Exception ex) {
            throw new RuntimeException("Failed to send email", ex);
        }
    }
}
