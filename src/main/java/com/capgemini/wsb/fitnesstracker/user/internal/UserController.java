package com.capgemini.wsb.fitnesstracker.user.internal;

import com.capgemini.wsb.fitnesstracker.user.api.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
class UserController {

    private final UserServiceImpl userService;
    private final UserMapper userMapper;

    /**
     * Endpoint for getting all users using {@link UserDto}.
     *
     * @return {@link ResponseEntity} containing all {@link UserDto} in a {@link List}
     */
    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers() {
        return ResponseEntity.status(HttpStatus.OK).body(userService.findAllUsers()
                .stream()
                .map(userMapper::toDto)
                .toList());
    }

    /**
     * Endpoint for getting {@link UserDto} by DB id.
     *
     * @param id {@link Long} being user's id,
     * @return {@link ResponseEntity} containing found {@link UserDto}
     */
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable("id") Long id) {
        Optional<User> user = userService.getUser(id);
        return user.map(value -> ResponseEntity.status(HttpStatus.OK).body(userMapper.toDto(value)))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    /**
     * Endpoint for getting {@link UserIdAndEmailDto} by given part of an email.
     *
     * @param email {@link String} being user's part of email,
     * @return {@link ResponseEntity} being {@link List} containing found {@link UserIdAndEmailDto}
     */
    @GetMapping("/email")
    public ResponseEntity<List<UserIdAndEmailDto>> getUsersByEmailPart(@RequestParam("email") String email) {
        List<UserIdAndEmailDto> users = userService.findByPartOfEmail(email)
                .stream()
                .map(userMapper::toIdAndEmailDto)
                .toList();
        return ResponseEntity.status(HttpStatus.OK).body(users);
    }

    /**
     * Endpoint for getting {@link UserDto} by DB id {@link UserDto}.
     *
     * @param date {@link LocalDate} being user's birthdate,
     * @return {@link ResponseEntity} being {@link List} containing found {@link UserDto}
     */
    @GetMapping("/older/{date}")
    public ResponseEntity<List<UserDto>> getUsersOlderThanGiven(@PathVariable LocalDate date) {
        List<UserDto> users = userService.findOlderThanGiven(date)
                .stream()
                .map(userMapper::toDto)
                .toList();
        return ResponseEntity.status(HttpStatus.OK).body(users);
    }

    /**
     * Endpoint for getting all users using {@link UserSimpleDto} (this object contains only basic information about user).
     *
     * @return {@link ResponseEntity} containing all {@link UserSimpleDto} in a {@link List}
     */
    @GetMapping("/simple")
    public ResponseEntity<List<UserSimpleDto>> getAllBasicInformationAboutUsers() {
        return ResponseEntity.status(HttpStatus.OK).body(userService.findAllUsers()
                .stream()
                .map(userMapper::toSimpleDto)
                .toList());
    }

    /**
     * Endpoint for creating {@link UserDto}.
     *
     * @param userDto DTO with the user related data,
     * @return {@link ResponseEntity} containing found {@link UserDto}
     */
    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {
        try {
            User user = userService.createUser(userDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(userMapper.toDto(user));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    /**
     * Endpoint for deleting user from DB.
     *
     * @param id DB id of a {@link User},
     * @return {@link ResponseEntity} containing found {@link UserDto}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (UserNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    /**
     * Endpoint for updating user in DB using {@link UserDto}.
     *
     * @param id      DB id of a {@link User},
     * @param userDto DTO with the user related data,
     * @return {@link ResponseEntity} containing either found {@link UserDto} that has been modified or if there was no such user in DB it creates it
     */
    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable Long id, @RequestBody UserDto userDto) {
        try {
            User user = userService.updateUser(id, userDto);
            return ResponseEntity.status(HttpStatus.OK).body(userMapper.toDto(user));
        } catch (UserNotFoundException e) {
            return createUser(userDto);
        }
    }

}