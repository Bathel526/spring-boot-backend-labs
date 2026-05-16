package com.capgemini.wsb.fitnesstracker.training.api;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TrainingProvider {

    /**
     * Retrieves a training based on their ID.
     * If the user with given ID is not found, then {@link Optional#empty()} will be returned.
     *
     * @param trainingId id of the training to be searched
     * @return An {@link Optional} containing the located Training, or {@link Optional#empty()} if not found
     */
    Optional<Training> getTraining(Long trainingId);

    /**
     * Retrieves all trainings.
     *
     * @return An {@link List} containing the all trainings,
     */
    List<Training> findAllTrainings();

    /**
     * Retrieves all trainings for dedicated user.
     *
     * @param userId User's id {@link Long}
     * @return An {@link List} containing the trainings matched required condition,
     */
    List<Training> findAllTrainingsForDedicatedUser(Long userId);

    /**
     * Retrieves all trainings that are finished after given date {@link LocalDate}.
     *
     * @param date {@link LocalDate} that is used for comparison
     * @return An {@link List} containing the all trainings matched required condition,
     */
    List<Training> findAllFinishedTrainingsAfterTime(LocalDate date);

    /**
     * Retrieves all trainings by activity type.
     *
     * @param activityType activity type {@link String}
     * @return An {@link List} containing the all trainings matched required condition,
     */
    List<Training> findAllTrainingByActivityType(String activityType);
}
