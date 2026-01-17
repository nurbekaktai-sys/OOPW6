package model;

public abstract class Workout {
    private int id;
    private String name;
    private int durationMin;
    private Exercise exercise; // Composition [cite: 25, 26]

    public Workout(int id, String name, int durationMin, Exercise exercise) {
        this.id = id;
        this.name = name;
        this.durationMin = durationMin;
        this.exercise = exercise;
    }

    public abstract double calculateIntensity(); // Abstract method 1 [cite: 17]
    public abstract String getEquipmentNeeded(); // Abstract method 2 [cite: 17]

    public void displayBaseInfo() { // Concrete method [cite: 18]
        System.out.println("Workout ID: " + id + ", Name: " + name);
    }

    // Getters and Setters (Encapsulation) [cite: 19]
    public int getId() { return id; }
    public String getName() { return name; }
    public int getDurationMin() { return durationMin; }
    public Exercise getExercise() { return exercise; }
}