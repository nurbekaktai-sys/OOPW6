package model;

public class StrengthWorkout extends Workout {
    private int weightsKg;

    public StrengthWorkout(int id, String name, int duration, Exercise exercise, int weightsKg) {
        super(id, name, duration, exercise); // BaseEntity өрістерін инициализациялау [cite: 15]
        this.weightsKg = weightsKg;
    }

    @Override
    public double calculateIntensity() {
        // Күштік жаттығудың қарқындылығын есептеу формуласы (Полиморфизм) [cite: 24]
        return getDurationMin() * (weightsKg / 10.0);
    }

    @Override
    public String getEquipmentNeeded() {
        return "Dumbbells or Barbell";
    }

    // Қосымша арнайы әдіс [cite: 22]
    public int getWeightsKg() {
        return weightsKg;
    }
}