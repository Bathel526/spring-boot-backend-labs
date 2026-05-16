package com.capgemini.wsb.fitnesstracker.user.api;

/**
 * Interface (API) for modifying operations on {@link User} entities through the API.
 * Implementing classes are responsible for executing changes within a database transaction, whether by continuing an existing transaction or creating a new one if required.
 */
public interface UserService {

    /**
     * Creates user using {@link UserDto}.
     *
     * @param userDto New User that should be created {@link UserDto},
     * @return Created and saved to database {@link User},
     */
    User createUser(UserDto userDto);

    /**
     * Updates user using {@link UserDto}.
     *
     * @param id      User's id that should be modified {@link Long},
     * @param userDto all modifications that are provided using {@link UserDto},
     * @return Updated {@link User},
     */
    User updateUser(Long id, UserDto userDto);

    /**
     * Deletes user by id {@link Long}.
     *
     * @param id User's id {@link Long},
     */
    void deleteUser(Long id);

}
