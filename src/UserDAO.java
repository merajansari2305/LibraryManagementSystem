package LibraryManagementSystem.src;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    private Connection conn;

    public UserDAO() {
        conn = DBConnection.getConnection();
    }

    // ==========================
    // Add User
    // ==========================
    public void addUser(User user) {

        String sql = "INSERT INTO users(name, email) VALUES (?, ?)";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nUser Registered Successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ==========================
    // View All Users
    // ==========================
    public void viewUsers() {

        String sql = "SELECT * FROM users";

        try {

            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\n========== USER LIST ==========");

            while (rs.next()) {

                System.out.println("---------------------------");
                System.out.println("User ID : " + rs.getInt("id"));
                System.out.println("Name    : " + rs.getString("name"));
                System.out.println("Email   : " + rs.getString("email"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ==========================
    // Search User
    // ==========================
    public User searchUser(int id) {

        String sql = "SELECT * FROM users WHERE id=?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                User user = new User();

                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));

                return user;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // ==========================
    // Update User
    // ==========================
    public void updateUser(User user) {

        String sql = "UPDATE users SET name=?, email=? WHERE id=?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setInt(3, user.getId());

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("User Updated Successfully!");

            } else {

                System.out.println("User Not Found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ==========================
    // Delete User
    // ==========================
    public void deleteUser(int id) {

        String sql = "DELETE FROM users WHERE id=?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("User Deleted Successfully!");

            } else {

                System.out.println("User Not Found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ==========================
    // Get All Users
    // ==========================
    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        String sql = "SELECT * FROM users";

        try {

            Statement stmt = conn.createStatement();

            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {

                User user = new User();

                user.setId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));

                users.add(user);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return users;
    }

  
    public boolean userExists(int id) {

        String sql = "SELECT id FROM users WHERE id=?";

        try {

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
