package com.capgemini.wsb.fitnesstracker.mail.internal;

import com.capgemini.wsb.fitnesstracker.mail.api.EmailDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class MailEventPublisher {

    private final ApplicationEventPublisher eventPublisher;

    public void publish(final EmailDto emailDto) {
        MailEvent mailEvent = new MailEvent(this, emailDto);
        log.info("MailEventPublisher: publishing MailEvent {}", mailEvent);
        eventPublisher.publishEvent(mailEvent);
    }

}
