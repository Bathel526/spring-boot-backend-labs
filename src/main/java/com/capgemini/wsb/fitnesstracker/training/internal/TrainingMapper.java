package com.capgemini.wsb.fitnesstracker.training.internal;

import com.capgemini.wsb.fitnesstracker.training.api.Training;
import com.capgemini.wsb.fitnesstracker.training.api.TrainingDto;
import com.capgemini.wsb.fitnesstracker.training.api.TrainingSimpleDto;
import com.capgemini.wsb.fitnesstracker.user.api.User;
import com.capgemini.wsb.fitnesstracker.user.internal.UserMapper;
import org.springframework.stereotype.Component;

@Component
class TrainingMapper {

    private final UserMapper userMapper;

    TrainingMapper(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    /**
     * Mapping method to get {@link TrainingDto} from entity object {@link Training}.
     *
     * @param training Entity {@link Training} object,
     * @return Created {@link TrainingDto}
     */
    TrainingDto toDto(Training training) {
        return new TrainingDto(
                userMapper.toDto(training.getUser()),
                training.getStartTime(),
                training.getEndTime(),
                training.getActivityType(),
                training.getDistance(),
                training.getAverageSpeed()
        );
    }

    /**
     * Mapping method to get entity object {@link Training} from {@link TrainingDto} and {@link User} entity object.
     *
     * @param trainingSimpleDto Simpler version of trainingDTO,
     * @param user              Entity {@link User} object,
     * @return Created {@link Training}
     */
    Training toEntity(TrainingSimpleDto trainingSimpleDto, User user) {
        return new Training(
                user,
                trainingSimpleDto.getStartTime(),
                trainingSimpleDto.getEndTime(),
                trainingSimpleDto.getActivityType(),
                trainingSimpleDto.getDistance(),
                trainingSimpleDto.getAverageSpeed()
        );
    }

}
