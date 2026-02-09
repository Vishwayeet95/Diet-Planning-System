import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHandler {
    private Connection conn;

    public DatabaseHandler() {
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/RecipeDB", "root", "210905"); // Use your MySQL username and password
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addRecipe(String name, String ingredients, String instructions, String timeOfDay) {
        String query = "INSERT INTO recipes (name, ingredients, instructions, timeOfDay) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, name);
            pstmt.setString(2, ingredients);
            pstmt.setString(3, instructions);
            pstmt.setString(4, timeOfDay);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ResultSet getAllRecipes() {
        String query = "SELECT * FROM recipes";
        try {
            Statement stmt = conn.createStatement();
            return stmt.executeQuery(query);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void deleteRecipe(int id) {
        String query = "DELETE FROM recipes WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ResultSet getRecipeById(int id) {
        String query = "SELECT * FROM recipes WHERE id = ?";
        try {
            PreparedStatement pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, id);
            return pstmt.executeQuery();
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // New method to fetch random recipes by type (breakfast, lunch, dinner)
    public List<String> getRandomRecipes(String timeOfDay, int count) {
        String query = "SELECT name FROM recipes WHERE timeOfDay = ? ORDER BY RAND() LIMIT ?";
        List<String> recipes = new ArrayList<>();

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, timeOfDay);
            pstmt.setInt(2, count);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                recipes.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return recipes;
    }
    public Connection getConnection() {
        return conn;
    }
    
}
