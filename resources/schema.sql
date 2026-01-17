CREATE TABLE exercises (
                           id SERIAL PRIMARY KEY,
                           name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE workouts (
                          id SERIAL PRIMARY KEY,
                          name VARCHAR(100) NOT NULL,
                          duration_min INT CHECK (duration_min > 0),
                          type VARCHAR(50),
                          exercise_id INT,
                          FOREIGN KEY (exercise_id) REFERENCES exercises(id)
);

-- Тесттік деректер [cite: 67, 90]
INSERT INTO exercises (name) VALUES ('Pushups'), ('Running');