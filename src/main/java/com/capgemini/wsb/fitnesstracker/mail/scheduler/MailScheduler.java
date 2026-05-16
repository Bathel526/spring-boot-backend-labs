package com.capgemini.wsb.fitnesstracker.mail.scheduler;

import com.capgemini.wsb.fitnesstracker.mail.api.EmailDto;
import com.capgemini.wsb.fitnesstracker.mail.internal.MailEventPublisher;
import com.capgemini.wsb.fitnesstracker.training.internal.TrainingServiceImpl;
import com.capgemini.wsb.fitnesstracker.user.internal.UserServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;

@EnableScheduling
@Component
@RequiredArgsConstructor
@Slf4j
public class MailScheduler {

    private final String MESSAGE = "This month you had this amount of training: ";
    private final String MESSAGE_SUBJECT = "Monthly recap of your trainings.";
    private final UserServiceImpl userService;
    private final TrainingServiceImpl trainingService;
    private final MailEventPublisher mailEventPublisher;

    @Scheduled(cron = "0 0 0 1 * *") //1st of every month at 0:00:00
    public void sendMail() {
        Instant monthAgo = LocalDate.now().minusMonths(1).atStartOfDay(ZoneId.systemDefault()).toInstant();
        userService.findAllUsers()
                .forEach(user -> {
                    long amountOfTrainings = trainingService.findAllTrainingsForDedicatedUser(user.getId())
                            .stream()
                            .filter(training -> training.getStartTime().toInstant().isAfter(monthAgo)).count();
                    String emailContent = MESSAGE + amountOfTrainings;
                    EmailDto emailDto = new EmailDto(user.getEmail(), MESSAGE_SUBJECT, emailContent);
                    log.info("MailScheduler: created mail with content: {} to user: {} {}", emailContent, user.getFirstName(), user.getLastName());
                    mailEventPublisher.publish(emailDto);
                });
        log.info("MailScheduler: all mails has been successfully published");
    }
}
