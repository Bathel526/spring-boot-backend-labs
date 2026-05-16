package com.capgemini.wsb.fitnesstracker.user.api;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface UserProvider {

    /**
     * Retrieves a user based on their ID.
     * If the user with given ID is not found, then {@link Optional#empty()} will be returned.
     *
     * @param userId id of the user to be searched
     * @return An {@link Optional} containing the located user, or {@link Optional#empty()} if not found
     */
    Optional<User> getUser(Long userId);

    /**
     * Retrieves a user based on their email.
     * If the user with given email is not found, then {@link Optional#empty()} will be returned.
     *
     * @param email The email of the user to be searched
     * @return An {@link Optional} containing the located user, or {@link Optional#empty()} if not found
     */
    Optional<User> getUserByEmail(String email);

    /**
     * Retrieves all users.
     *
     * @return An {@link List} containing the all users,
     */
    List<User> findAllUsers();

    /**
     * Retrieves users based on part of their email.
     *
     * @param emailPart The part of an email of the user to be searched
     * @return An {@link List} containing the users that matched required condition
     */
    List<User> findByPartOfEmail(String emailPart);

    /**
     * Retrieves users based on their birthdate (only older than given will be retrieved).
     *
     * @param birthdate The birthdate of the user to be searched
     * @return An {@link List} containing the users that matched required condition
     */
    List<User> findOlderThanGiven(LocalDate birthdate);

}
