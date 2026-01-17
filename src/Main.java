

import model.Workout;
import model.StrengthWorkout;
import model.Exercise;
import model.CardioWorkout;
import service.WorkoutService;

// Main.java ішіндегі демонстрация бөлімі
public class Main {
    public static void main(String[] args) {
        WorkoutService service = new WorkoutService();
        Exercise pushups = new Exercise("Pushups");
        Exercise weights = new Exercise("Deadlift");

        // Түрлі нысандарды (Cardio және Strength) бір тізімде сақтау (Polymorphism)
        Workout[] myWorkouts = {
                new CardioWorkout(1, "Morning Run", 30, pushups),
                new StrengthWorkout(2, "Gym Session", 45, weights, 50)
        };

        for (Workout w : myWorkouts) {
            try {
                service.addWorkout(w); // Валидация және DB-ге сақтау [cite: 53]
                w.displayBaseInfo();
                System.out.println("Type: " + w.getClass().getSimpleName());
                System.out.println("Intensity: " + w.calculateIntensity());
                System.out.println("Equipment: " + w.getEquipmentNeeded());
                System.out.println("-------------------------");
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }
}