package com.capgemini.wsb.fitnesstracker.user.internal;

import com.capgemini.wsb.fitnesstracker.user.api.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService, UserProvider {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    /**
     * Method that creates {@link User} from given {@link UserDto}.
     *
     * @param userDto DTO with the user related data
     * @return Created {@link User}
     * @throws IllegalArgumentException when in DB is a {@link User} with same email as {@link UserDto}
     */
    @Override
    public User createUser(final UserDto userDto) throws IllegalArgumentException {
        if (userRepository.findByEmail(userDto.email()).isPresent()) {
            throw new IllegalArgumentException("User with email " + userDto.email() + " already exists!");
        }
        log.info("creating User {}", userDto);
        return userRepository.save(userMapper.toEntity(userDto));
    }

    /**
     * Method that updates {@link User} from given {@link UserDto}.
     *
     * @param id      DB id of a {@link User}
     * @param userDto DTO with the user related data
     * @return Updated {@link User}
     * @throws UserNotFoundException when there is no such {@link User} in DB
     */
    @Override
    public User updateUser(Long id, UserDto userDto) throws UserNotFoundException {
        log.debug("updateUser with id {}", id);
        Optional<User> user = userRepository.update(id, userDto);
        if (user.isEmpty()) {
            throw new UserNotFoundException(id);
        }
        log.info("updating User {}", userDto);
        return user.get();
    }

    /**
     * Method that deletes {@link User} from DB using id {@link Long}.
     *
     * @param id DB id of a {@link User}
     * @throws UserNotFoundException when there is no such {@link User} in DB
     */
    @Override
    public void deleteUser(final Long id) throws UserNotFoundException {
        log.debug("deleteUser with id {}", id);
        Optional<User> user = userRepository.findById(id);
        if (user.isEmpty()) {
            throw new UserNotFoundException(id);
        }
        log.info("deleting User {}", userMapper.toDto(user.get()));
        userRepository.deleteById(id);
    }

    /**
     * Method that provides {@link User} from DB using id {@link Long}.
     *
     * @param userId DB id of a {@link User}
     * @return {@link Optional} containing found {@link User} or {@link Optional#empty()} if none matched
     */
    @Override
    public Optional<User> getUser(final Long userId) {
        return userRepository.findById(userId);
    }

    /**
     * Method that provides {@link User} from DB using email {@link String}.
     *
     * @param email DB email of a {@link User}
     * @return {@link Optional} containing found {@link User} or {@link Optional#empty()} if none matched
     */
    @Override
    public Optional<User> getUserByEmail(final String email) {
        return userRepository.findByEmail(email);
    }

    /**
     * Method that provides all {@link User} from DB.
     *
     * @return {@link List} containing all {@link User}
     */
    @Override
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    /**
     * Method that provides all {@link User} from DB using part of an email {@link String}.
     *
     * @param emailPart DB part of an email {@link String}
     * @return {@link List} containing found {@link User}
     */
    @Override
    public List<User> findByPartOfEmail(String emailPart) {
        return userRepository.findByPartOfEmail(emailPart);
    }

    /**
     * Method that provides all {@link User} from DB that are older than given birthdate {@link LocalDate}.
     *
     * @param birthdate DB birthdate {@link LocalDate}
     * @return {@link List} containing found {@link User}
     */
    @Override
    public List<User> findOlderThanGiven(LocalDate birthdate) {
        return userRepository.findOlderThanGiven(birthdate);
    }
}