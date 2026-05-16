package com.capgemini.wsb.fitnesstracker.mail.internal;

import com.capgemini.wsb.fitnesstracker.mail.api.EmailDto;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.context.ApplicationEvent;

@Getter
@Setter
@ToString
public class MailEvent extends ApplicationEvent {

    private EmailDto email;

    public MailEvent(Object source, EmailDto email) {
        super(source);
        this.email = email;
    }

}
