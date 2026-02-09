import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DietPlannerFrame extends JFrame {
    private JTextField heightField, weightField, daysField, allergiesField;
    private DatabaseHandler dbHandler;

    public DietPlannerFrame() {
        setTitle("Diet Planner");
        setSize(400, 450);
        setLayout(new GridBagLayout());
        getContentPane().setBackground(new Color(200, 255, 200)); // Light green background
        dbHandler = new DatabaseHandler();

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15); // Increased padding
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Height Input
        JLabel heightLabel = new JLabel("Height (cm):");
        heightLabel.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 0; // Position
        add(heightLabel, gbc);
        heightField = new JTextField(10);
        gbc.gridx = 1; // Position next to label
        add(heightField, gbc);

        // Weight Input
        JLabel weightLabel = new JLabel("Weight (kg):");
        weightLabel.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 1;
        add(weightLabel, gbc);
        weightField = new JTextField(10);
        gbc.gridx = 1;
        add(weightField, gbc);

        // Allergies Input
        JLabel allergiesLabel = new JLabel("Allergies:");
        allergiesLabel.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 2;
        add(allergiesLabel, gbc);
        allergiesField = new JTextField(10);
        gbc.gridx = 1;
        add(allergiesField, gbc);

        // Days Input
        JLabel daysLabel = new JLabel("Number of Days (1-7):");
        daysLabel.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 3;
        add(daysLabel, gbc);
        daysField = new JTextField(10);
        gbc.gridx = 1;
        add(daysField, gbc);

        // Generate Plan Button
        JButton generateButton = new JButton("Generate Plan");
        generateButton.setFont(new Font("Arial", Font.BOLD, 16));
        generateButton.setBackground(new Color(144, 238, 144)); // Lighter green for button
        generateButton.setOpaque(true);
        generateButton.setBorderPainted(false);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2; // Span both columns
        add(generateButton, gbc);

        // Action listener for Generate Plan button
        generateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int days;
                try {
                    days = Integer.parseInt(daysField.getText().trim());
                    if (days < 1 || days > 7) {
                        JOptionPane.showMessageDialog(DietPlannerFrame.this, "Enter a valid number of days (1-7).", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(DietPlannerFrame.this, "Please enter a valid number.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                displayMealPlan(days);
            }
        });

        setVisible(true);
        setLocationRelativeTo(null); // Center the frame
    }

    // Method to display meal plan based on user input
    private void displayMealPlan(int days) {
        StringBuilder plan = new StringBuilder("<html><body style='width: 300px; font-family: Arial;'>");

        for (int i = 1; i <= days; i++) {
            plan.append("<div style='border: 1px solid #A0D3A0; border-radius: 8px; padding: 10px; margin: 5px; background-color: #E0F7E0;'>")
                .append("<h3 style='color: darkgreen; margin: 0;'>Day ").append(i).append("</h3>") // Dark green for day header
                .append("<b>Breakfast:</b> ").append(getRandomMeal("Breakfast")).append("<br>")
                .append("<b>Lunch:</b> ").append(getRandomMeal("Lunch")).append("<br>")
                .append("<b>Dinner:</b> ").append(getRandomMeal("Dinner")).append("<br>")
                .append("</div>");
        }
        plan.append("</body></html>");

        JLabel planLabel = new JLabel(plan.toString());
        planLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        planLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Add padding around label

        // Show the plan in a dialog with a scroll pane
        JOptionPane.showMessageDialog(this, new JScrollPane(planLabel), "Diet Plan", JOptionPane.INFORMATION_MESSAGE);
    }

    // Helper method to fetch a random meal for a specific time of day
    private String getRandomMeal(String timeOfDay) {
        String query = "SELECT name FROM recipes WHERE timeOfDay = ? ORDER BY RAND() LIMIT 1";
        try (PreparedStatement pstmt = dbHandler.getConnection().prepareStatement(query)) {
            pstmt.setString(1, timeOfDay);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getString("name");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "No recipe found";
    }
}
