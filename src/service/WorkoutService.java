package service;

import exception.InvalidInputException;
import model.Workout;
import model.StrengthWorkout;
import model.CardioWorkout;
import model.Exercise;
import repository.WorkoutRepository;

public class WorkoutService {
    private WorkoutRepository repo = new WorkoutRepository();

    public void addWorkout(Workout workout) throws InvalidInputException {
        if (workout.getName() == null || workout.getName().isEmpty()) { // Validation [cite: 33, 35]
            throw new InvalidInputException("Name cannot be empty");
        }
        if (workout.getDurationMin() <= 0) { // Numeric validation [cite: 36]
            throw new InvalidInputException("Duration must be > 0");
        }
        repo.create(workout);
    }
}