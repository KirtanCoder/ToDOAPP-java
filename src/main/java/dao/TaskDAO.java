package dao;

import model.Task;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// TaskDAO class - Database mein Task operations ke liye
// DAO = Data Access Object (database se data fetch/update/delete karte hain)
public class TaskDAO {

    // Naya task database mein add karne ka method
    public void addTask(Task task) {

        try (Connection con =
                     DBConnection.getConnection()) {

            // SQL INSERT query - naya task insert karte hain
            String sql =
                    "INSERT INTO tasks(title,status) VALUES(?,?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            // Values set karte hain - title aur default status "Pending"
            ps.setString(1, task.getTitle());
            ps.setString(2, "Pending");

            // Query execute karte hain
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Saare tasks database se fetch karne ka method
    public List<Task> getAllTasks() {

        // Empty list banate hain jisme tasks store hongi
        List<Task> tasks = new ArrayList<>();

        try (Connection con =
                     DBConnection.getConnection()) {

            // SELECT query - saare tasks select karte hain
            String sql = "SELECT * FROM tasks";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            // Query execute karte hain
            ResultSet rs =
                    ps.executeQuery();

            // Har task ko loop mein process karte hain
            while (rs.next()) {

                // Naya Task object banate hain
                Task task = new Task();

                // Database result set se values nikaal kar set karte hain
                task.setId(rs.getInt("id"));
                task.setTitle(rs.getString("title"));
                task.setStatus(rs.getString("status"));

                // Task ko list mein add karte hain
                tasks.add(task);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        // Saare tasks return karte hain
        return tasks;
    }

    // Task ko ID se delete karne ka method
    public void deleteTask(int id) {

        try (Connection con =
                     DBConnection.getConnection()) {

            // DELETE query - specific ID wala task delete karte hain
            String sql =
                    "DELETE FROM tasks WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            // Delete karne wale task ki ID set karte hain
            ps.setInt(1, id);

            // Query execute karte hain
            ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // ID se specific task ko fetch karne ka method
    public Task getTaskById(int id) {

        // Initially null set karte hain
        Task task = null;

        try (Connection con =
                     DBConnection.getConnection()) {

            // SELECT query - specific ID wala task select karte hain
            String sql = "SELECT * FROM tasks WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            // Jo ID chahiye uska query mein value set karte hain
            ps.setInt(1, id);

            // Query execute karte hain
            ResultSet rs = ps.executeQuery();

            // Agar result mein data hai to task object banate hain
            if (rs.next()) {

                task = new Task();

                // Database result set se values nikaal kar set karte hain
                task.setId(rs.getInt("id"));
                task.setTitle(rs.getString("title"));
                task.setStatus(rs.getString("status"));
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        // Task object return karte hain
        return task;
    }

    // Task ko database mein update karne ka method
    public void updateTask(Task task) {

        try (Connection con =
                     DBConnection.getConnection()) {

            // UPDATE query - title aur status ko update karte hain
            String sql =
                    "UPDATE tasks SET title=?, status=? WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            // Updated values set karte hain - new title, new status, aur task ID
            ps.setString(1, task.getTitle());
            ps.setString(2, task.getStatus());
            ps.setInt(3, task.getId());

            // Query execute karte hain
            ps.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}