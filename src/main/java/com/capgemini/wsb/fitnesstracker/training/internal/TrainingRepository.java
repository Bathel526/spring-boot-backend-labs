package com.capgemini.wsb.fitnesstracker.training.internal;

import com.capgemini.wsb.fitnesstracker.training.api.Training;
import com.capgemini.wsb.fitnesstracker.training.api.TrainingSimpleDto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

interface TrainingRepository extends JpaRepository<Training, Long> {

    /**
     * Query searching trainings for dedicated user. It matches by exact match.
     *
     * @param id User's database id used for comparison {@link Long},
     * @return {@link List} containing found {@link Training}
     */
    default List<Training> findAllTrainingsForDedicatedUser(Long id) {
        return findAll().stream()
                .filter(training -> Objects.equals(training.getUser().getId(), id))
                .toList();
    }

    /**
     * Query searching trainings that are finished after given date {@link LocalDate}. It matches by exact match.
     *
     * @param date {@link LocalDate} that is used for comparison,
     * @return {@link List} containing found {@link Training}
     */
    default List<Training> findAllFinishedTrainingsAfterTime(LocalDate date) {
        Instant instantDate = date.atStartOfDay(ZoneId.systemDefault()).toInstant();
        return findAll().stream()
                .filter(training -> training.getEndTime().toInstant().isAfter(instantDate))
                .toList();
    }

    /**
     * Query searching trainings by activity type. It matches by exact match.
     *
     * @param activityType {@link String} that is used for comparison,
     * @return {@link List} containing found {@link Training}
     */
    default List<Training> findAllTrainingByActivityType(String activityType) {
        String activityTypeString = activityType.toLowerCase();
        return findAll().stream()
                .filter(training -> Objects.equals(training.getActivityType().getDisplayName().toLowerCase(), activityTypeString))
                .toList();
    }

    /**
     * Query for updating training using id {@link Long} and training {@link TrainingSimpleDto}.
     *
     * @param id                DB id of a {@link Training},
     * @param trainingSimpleDto DTO with the training related data,
     * @return {@link Optional} containing found {@link Training} or {@link Optional#empty()} if none matched
     */
    default Optional<Training> update(Long id, TrainingSimpleDto trainingSimpleDto) {
        return findById(id).map(training -> {
            training.updateUsingTrainingDto(trainingSimpleDto);
            save(training);
            return training;
        });
    }

}
