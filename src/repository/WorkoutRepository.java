package repository;

import exception.DatabaseOperationException;
import model.Workout;
import utils.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class WorkoutRepository {
    public void create(Workout workout) { // [cite: 48]
        String sql = "INSERT INTO workouts(name, duration_min, type) VALUES(?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) { // No Statement used [cite: 44]
            pstmt.setString(1, workout.getName());
            pstmt.setInt(2, workout.getDurationMin());
            pstmt.setString(3, workout.getClass().getSimpleName());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new DatabaseOperationException("Error creating workout: " + e.getMessage()); // [cite: 43, 61]
        }
    }

    public List<String> getAllNames() { // Simplified for demo [cite: 49]
        List<String> names = new ArrayList<>();
        String sql = "SELECT name FROM workouts";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) { names.add(rs.getString("name")); }
        } catch (SQLException e) { throw new DatabaseOperationException("Read error"); }
        return names;
    }
}