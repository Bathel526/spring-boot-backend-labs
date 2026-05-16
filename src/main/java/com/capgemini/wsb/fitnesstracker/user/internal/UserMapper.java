package com.capgemini.wsb.fitnesstracker.user.internal;

import com.capgemini.wsb.fitnesstracker.user.api.User;
import com.capgemini.wsb.fitnesstracker.user.api.UserDto;
import com.capgemini.wsb.fitnesstracker.user.api.UserIdAndEmailDto;
import com.capgemini.wsb.fitnesstracker.user.api.UserSimpleDto;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    /**
     * Mapping method to get {@link UserDto} from entity object {@link User}.
     *
     * @param user Entity {@link User} object,
     * @return Created {@link UserDto}
     */
    public UserDto toDto(User user) {
        return new UserDto(user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getBirthdate(),
                user.getEmail());
    }

    /**
     * Mapping method to get entity object {@link User} from {@link UserDto}.
     *
     * @param userDto DTO object of a user,
     * @return Created {@link User}
     */
    public User toEntity(UserDto userDto) {
        return new User(
                userDto.firstName(),
                userDto.lastName(),
                userDto.birthdate(),
                userDto.email());
    }

    /**
     * Mapping method to get {@link UserSimpleDto} from entity object {@link User}.
     *
     * @param user Entity {@link User} object,
     * @return Created {@link UserSimpleDto}
     */
    UserSimpleDto toSimpleDto(User user) {
        return new UserSimpleDto(
                user.getId(),
                user.getFirstName(),
                user.getLastName()
        );
    }

    /**
     * Mapping method to get {@link UserIdAndEmailDto} from entity object {@link User}.
     *
     * @param user Entity {@link User} object,
     * @return Created {@link UserIdAndEmailDto}
     */
    UserIdAndEmailDto toIdAndEmailDto(User user) {
        return new UserIdAndEmailDto(
                user.getId(),
                user.getEmail()
        );
    }
}
