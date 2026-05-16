package com.capgemini.wsb.fitnesstracker.training.internal;

import com.capgemini.wsb.fitnesstracker.training.api.Training;
import com.capgemini.wsb.fitnesstracker.training.api.TrainingDto;
import com.capgemini.wsb.fitnesstracker.training.api.TrainingNotFoundException;
import com.capgemini.wsb.fitnesstracker.training.api.TrainingSimpleDto;
import com.capgemini.wsb.fitnesstracker.user.api.UserNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/v1/trainings")
@RequiredArgsConstructor
class TrainingController {

    private final TrainingServiceImpl trainingService;
    private final TrainingMapper trainingMapper;

    /**
     * Endpoint for getting all trainings using {@link TrainingDto}.
     *
     * @return {@link ResponseEntity} containing all {@link TrainingDto} in a {@link List}
     */
    @GetMapping
    public ResponseEntity<List<TrainingDto>> getAllTrainings() {
        return ResponseEntity.status(HttpStatus.OK).body(trainingService.findAllTrainings()
                .stream()
                .map(trainingMapper::toDto)
                .toList());
    }

    /**
     * Endpoint for getting all trainings for dedicated user using {@link TrainingDto}.
     *
     * @param userId {@link Long} being user's id,
     * @return {@link ResponseEntity} containing all {@link TrainingDto} for dedicated user in a {@link List}
     */
    @GetMapping("/{userId}")
    public ResponseEntity<List<TrainingDto>> getAllTrainingsForDedicatedUser(@PathVariable Long userId) {
        return ResponseEntity.status(HttpStatus.OK).body(trainingService.findAllTrainingsForDedicatedUser(userId)
                .stream()
                .map(trainingMapper::toDto)
                .toList());
    }

    /**
     * Endpoint for getting all trainings {@link TrainingDto} that are finished after given date {@link LocalDate}.
     *
     * @param date {@link LocalDate} used for conditional filtering of trainings,
     * @return {@link ResponseEntity} containing all {@link TrainingDto} matched required condition a {@link List}
     */
    @GetMapping("/finished/{date}")
    public ResponseEntity<List<TrainingDto>> getAllFinishedTrainingsAfterTime(@PathVariable LocalDate date) {
        return ResponseEntity.status(HttpStatus.OK).body(trainingService.findAllFinishedTrainingsAfterTime(date)
                .stream()
                .map(trainingMapper::toDto)
                .toList());
    }

    /**
     * Endpoint for getting all trainings {@link TrainingDto} by activity type {@link String}.
     *
     * @param activityType {@link String} used for conditional filtering of trainings,
     * @return {@link ResponseEntity} containing all {@link TrainingDto} matched required condition a {@link List}
     */
    @GetMapping("/activityType")
    public ResponseEntity<List<TrainingDto>> getAllTrainingByActivityType(@RequestParam("activityType") String activityType) {
        return ResponseEntity.status(HttpStatus.OK).body(trainingService.findAllTrainingByActivityType(activityType)
                .stream()
                .map(trainingMapper::toDto)
                .toList());
    }

    /**
     * Endpoint for creating {@link TrainingDto} using {@link TrainingSimpleDto}.
     *
     * @param trainingSimpleDto {@link TrainingSimpleDto} used for creation of a new training,
     * @return {@link ResponseEntity} containing created {@link TrainingDto}
     */
    @PostMapping
    public ResponseEntity<TrainingDto> createTraining(@RequestBody TrainingSimpleDto trainingSimpleDto) {
        try {
            Training training = trainingService.createTraining(trainingSimpleDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(trainingMapper.toDto(training));
        } catch (UserNotFoundException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    /**
     * Endpoint for modifying or creating if there is no such {@link TrainingDto} in database using {@link TrainingSimpleDto}.
     *
     * @param id                {@link Long} being training's id,
     * @param trainingSimpleDto Used for modifications that are provided using {@link TrainingSimpleDto},
     * @return {@link ResponseEntity} containing either found {@link TrainingDto} that has been modified or if there was no such training in DB it creates it
     */
    @PutMapping("/{id}")
    public ResponseEntity<TrainingDto> updateTraining(@PathVariable Long id, @RequestBody TrainingSimpleDto trainingSimpleDto) {
        try {
            Training training = trainingService.updateTraining(id, trainingSimpleDto);
            return ResponseEntity.status(HttpStatus.OK).body(trainingMapper.toDto(training));
        } catch (TrainingNotFoundException e) {
            return createTraining(trainingSimpleDto);
        }
    }

}
