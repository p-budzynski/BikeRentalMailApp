package pl.kurs.listener;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import pl.kurs.model.EmailNotification;
import pl.kurs.service.EmailService;

@Component
@RequiredArgsConstructor
public class EmailListener {

    private final EmailService emailService;

    @KafkaListener(topics = "email-notification", groupId = "pl.kurs")
    public void receiveNotification(EmailNotification message) {
        emailService.sendEmail(message);
        System.out.println(STR."Receive message: \{message.getSubject()}");
    }

}
