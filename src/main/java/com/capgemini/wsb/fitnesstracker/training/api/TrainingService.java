package com.capgemini.wsb.fitnesstracker.training.api;

/**
 * Interface (API) for modifying operations on {@link Training} entities through the API.
 * Implementing classes are responsible for executing changes within a database transaction, whether by continuing an existing transaction or creating a new one if required.
 */
public interface TrainingService {

    /**
     * Creates training using {@link TrainingSimpleDto}.
     *
     * @param trainingDto New Training that should be created {@link TrainingSimpleDto},
     * @return Created and saved to database {@link Training},
     */
    Training createTraining(TrainingSimpleDto trainingDto);

    /**
     * Updates training using {@link TrainingSimpleDto}.
     *
     * @param id          Training's id that should be modified {@link Long},
     * @param trainingDto All modifications that are provided using {@link TrainingSimpleDto},
     * @return Updated {@link Training},
     */
    Training updateTraining(Long id, TrainingSimpleDto trainingDto);

}
