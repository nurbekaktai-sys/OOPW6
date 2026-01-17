A. Project Overview
The Fitness Tracker API is a Java-based application designed to manage different types of physical workouts. The system allows users to track cardio and strength exercises, storing data in a relational database (PostgreSQL) using JDBC.




Key Entities:


Workout (Abstract): The base entity representing a generic physical activity.




CardioWorkout: A specific type of workout focused on endurance (e.g., Running).





StrengthWorkout: A type of workout focused on muscle building (e.g., Weightlifting).





Exercise: A component representing a specific movement or task within a workout (Composition).



B. OOP Design Documentation
This project strictly follows the core Object-Oriented Programming principles:


Abstraction: The Workout class is abstract and cannot be instantiated directly. It defines two abstract methods: calculateIntensity() and getEquipmentNeeded().



Inheritance: CardioWorkout and StrengthWorkout extend Workout, inheriting common fields like id, name, and durationMin.



Polymorphism: Demonstrated by calling calculateIntensity() on a list of Workout references, where each object responds based on its specific type.



Encapsulation: All fields in model classes are private, accessed only via public getters and setters.



Composition: Each Workout object contains an Exercise object, representing a "has-a" relationship.


Interfaces:


Validatable: Ensures all entities implement a validate() method.


PricedItem: (Optional/Implemented) Defines a method to get the cost if the workout is part of a paid program.

C. Database Description
The API uses a relational schema with constraints and relationships:


Tables: exercises (parent) and workouts (child).


Primary Keys: Both tables have SERIAL PRIMARY KEY for unique identification.


Foreign Key: workouts.exercise_id references exercises.id.


Unique Constraint: exercises.name is unique to prevent duplicate exercise definitions.

D. Architecture & CRUD Operations
The project is organized into a multi-layer architecture:



Controller (Main): Handles user input and displays CLI output.



Service: Applies validation rules (e.g., duration must be > 0) before calling the repository.



Repository: Performs CRUD operations using PreparedStatement to prevent SQL injection.



Exception: Custom hierarchy handles InvalidInputException, ResourceNotFoundException, etc.



E. Instructions to Compile and Run

Prerequisites: Install JDK 8+ and PostgreSQL.


Database Setup: Execute the schema.sql located in src/resources/.

JDBC Driver: Add the postgresql-42.x.x.jar to the project libraries.


Run: Execute the Main.java file.

F. UML Diagram

(Place your UML diagram image in docs/uml.png as per requirements )

G. Reflection
Through this project, I learned the importance of Layered Architecture in isolating business logic from database operations. The primary challenge was managing JDBC exceptions and ensuring that resources like Connection and PreparedStatement are properly closed. Implementing Custom Exceptions made the API much more robust and easier to debug.