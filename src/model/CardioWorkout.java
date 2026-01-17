package model;

public class CardioWorkout extends Workout {
    public CardioWorkout(int id, String name, int duration, Exercise ex) { super(id, name, duration, ex); }

    @Override
    public double calculateIntensity() { return getDurationMin() * 1.5; }

    @Override
    public String getEquipmentNeeded() { return "Running shoes"; }
}