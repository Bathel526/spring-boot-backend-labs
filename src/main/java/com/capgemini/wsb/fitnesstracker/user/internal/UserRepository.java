package com.capgemini.wsb.fitnesstracker.user.internal;

import com.capgemini.wsb.fitnesstracker.user.api.User;
import com.capgemini.wsb.fitnesstracker.user.api.UserDto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Query searching users by email address. It matches by exact match.
     *
     * @param email email of the user to search
     * @return {@link Optional} containing found user or {@link Optional#empty()} if none matched
     */
    default Optional<User> findByEmail(String email) {
        return findAll().stream()
                .filter(user -> Objects.equals(user.getEmail(), email))
                .findFirst();
    }

    /**
     * Query searching users by email address. It matches by part of an email.
     *
     * @param emailPart part of an email of the user to search
     * @return {@link List} containing found {@link User}
     */
    default List<User> findByPartOfEmail(String emailPart) {
        return findAll().stream()
                .filter(user -> user.getEmail().toLowerCase().contains(emailPart.toLowerCase()))
                .toList();
    }

    /**
     * Query searching users by given date. It matches by date, that is before given one.
     *
     * @param birthdate birthdate of the user to search
     * @return {@link List} containing found {@link User}
     */
    default List<User> findOlderThanGiven(LocalDate birthdate) {
        return findAll().stream()
                .filter(user -> user.getBirthdate().isBefore(birthdate))
                .toList();
    }

    /**
     * Query for updating user using id {@link Long} and user {@link UserDto}.
     *
     * @param id      DB id of a {@link User}
     * @param userDto DTO with the user related data
     * @return {@link Optional} containing found {@link User} or {@link Optional#empty()} if none matched
     */
    default Optional<User> update(Long id, UserDto userDto) {
        return findById(id).map(user -> {
            user.updateUsingUserDto(userDto);
            save(user);
            return user;
        });
    }

}
