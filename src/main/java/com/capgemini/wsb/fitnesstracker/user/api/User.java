package com.capgemini.wsb.fitnesstracker.user.api;

import com.capgemini.wsb.fitnesstracker.statistics.api.Statistics;
import com.capgemini.wsb.fitnesstracker.training.api.Training;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;
import java.util.Collection;
import java.util.HashSet;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@ToString
public class User {

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "user")
    private final Collection<Training> trainingCollection = new HashSet<>();
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "user")
    private final Collection<Statistics> statisticsCollection = new HashSet<>();

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Nullable
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "birthdate", nullable = false)
    private LocalDate birthdate;

    @Column(nullable = false, unique = true)
    private String email;

    public User(
            final String firstName,
            final String lastName,
            final LocalDate birthdate,
            final String email) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.birthdate = birthdate;
        this.email = email;
    }

    /**
     * Method for updating user using UserDto {@link UserDto}.
     *
     * @param userDto DTO with the user related data
     */
    public void updateUsingUserDto(UserDto userDto) {
        if (userDto.firstName() != null && !userDto.firstName().isEmpty()) {
            this.firstName = userDto.firstName();
        }
        if (userDto.lastName() != null && !userDto.lastName().isEmpty()) {
            this.lastName = userDto.lastName();
        }
        if (userDto.email() != null && !userDto.email().isEmpty()) {
            this.email = userDto.email();
        }
        if (userDto.birthdate() != null) {
            this.birthdate = userDto.birthdate();
        }
    }

}

