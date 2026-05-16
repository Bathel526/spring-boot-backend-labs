package com.capgemini.wsb.fitnesstracker.mail.internal;

import com.capgemini.wsb.fitnesstracker.mail.api.JavaMailEmailSender;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
@Profile("listener")
public class MailEventListener implements ApplicationListener<MailEvent> {

    private final JavaMailEmailSender javaMailEmailSender;

    @Override
    public void onApplicationEvent(final MailEvent event) {
        log.info("MailEventListener: MailEvent received: {}", event);
        javaMailEmailSender.send(event.getEmail());
    }
}
