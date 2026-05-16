package com.capgemini.wsb.fitnesstracker.training.internal;

import com.capgemini.wsb.fitnesstracker.training.api.*;
import com.capgemini.wsb.fitnesstracker.user.api.User;
import com.capgemini.wsb.fitnesstracker.user.api.UserNotFoundException;
import com.capgemini.wsb.fitnesstracker.user.internal.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class TrainingServiceImpl implements TrainingProvider, TrainingService {

    private final TrainingRepository trainingRepository;
    private final UserRepository userRepository;

    private final TrainingMapper trainingMapper;

    /**
     * Method that provides {@link Training} from DB using id {@link Long}.
     *
     * @param trainingId DB id of a {@link Training},
     * @return {@link Optional} containing found {@link Training} or {@link Optional#empty()} if none matched
     */
    @Override
    public Optional<Training> getTraining(final Long trainingId) {
        return trainingRepository.findById(trainingId);
    }

    /**
     * Method that provides all {@link Training} from DB.
     *
     * @return {@link List} containing all {@link Training}
     */
    @Override
    public List<Training> findAllTrainings() {
        return trainingRepository.findAll();
    }

    /**
     * Method that provides all {@link Training} from DB for given userId {@link Long}.
     *
     * @param userId User's DB id {@link Long},
     * @return {@link List} containing found {@link Training}
     */
    @Override
    public List<Training> findAllTrainingsForDedicatedUser(Long userId) {
        return trainingRepository.findAllTrainingsForDedicatedUser(userId);
    }

    /**
     * Method that provides all {@link Training} from DB that are finished after given date {@link LocalDate}.
     *
     * @param date {@link LocalDate} that is used for query comparison,
     * @return {@link List} containing found {@link Training}
     */
    @Override
    public List<Training> findAllFinishedTrainingsAfterTime(LocalDate date) {
        return trainingRepository.findAllFinishedTrainingsAfterTime(date);
    }

    /**
     * Method that provides all {@link Training} from DB for given activity type {@link String}.
     *
     * @param activityType {@link String} that is used for query comparison,
     * @return {@link List} containing found {@link Training}
     */
    @Override
    public List<Training> findAllTrainingByActivityType(String activityType) {
        return trainingRepository.findAllTrainingByActivityType(activityType);
    }

    /**
     * Method that creates {@link Training} from given {@link TrainingSimpleDto}.
     *
     * @param trainingSimpleDto DTO with the training related data,
     * @return Created {@link Training},
     * @throws UserNotFoundException when in DB there is no such user.
     */
    @Override
    public Training createTraining(TrainingSimpleDto trainingSimpleDto) throws UserNotFoundException {
        log.info("creating Training {}", trainingSimpleDto);
        Optional<User> user = userRepository.findById(trainingSimpleDto.getUserId());
        if (user.isEmpty()) {
            throw new UserNotFoundException(trainingSimpleDto.getUserId());
        }
        return trainingRepository.save(trainingMapper.toEntity(trainingSimpleDto, user.get()));
    }

    /**
     * Method that updates {@link Training} from given {@link TrainingSimpleDto}.
     *
     * @param id                DB id of a {@link Training}
     * @param trainingSimpleDto DTO with the training related data
     * @return Updated {@link Training}
     * @throws TrainingNotFoundException when there is no such {@link Training} in DB
     */
    @Override
    public Training updateTraining(Long id, TrainingSimpleDto trainingSimpleDto) throws TrainingNotFoundException {
        log.debug("updateTraining with id {}", id);
        Optional<Training> training = trainingRepository.update(id, trainingSimpleDto);
        if (training.isEmpty()) {
            throw new TrainingNotFoundException(id);
        }
        log.info("updating Training {}", trainingSimpleDto);
        return training.get();
    }
}
