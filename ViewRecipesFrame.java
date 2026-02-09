import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;

public class ViewRecipesFrame extends JFrame {
    private DefaultListModel<String> recipeListModel;
    private JList<String> recipeList;
    private DatabaseHandler dbHandler;
    private Map<Integer, Integer> recipeIdMap; // Map for displayed index to actual ID

    public ViewRecipesFrame() {
        setTitle("View Recipes");
        setSize(500, 500);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(173, 216, 230)); // Light blue background color

        dbHandler = new DatabaseHandler();
        recipeListModel = new DefaultListModel<>();
        recipeList = new JList<>(recipeListModel);
        recipeList.setFont(new Font("Arial", Font.PLAIN, 16)); // Improved font for better readability
        recipeList.setBackground(Color.WHITE); // White background for list items
        recipeList.setSelectionBackground(new Color(135, 206, 250)); // Light blue selection color
        recipeList.setFixedCellHeight(30); // Increase cell height for spacing
        recipeList.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Padding around the list

        recipeIdMap = new HashMap<>();
        loadRecipes(); // Load recipes when window is opened

        JScrollPane listScrollPane = new JScrollPane(recipeList);
        listScrollPane.setBorder(BorderFactory.createTitledBorder("Recipes")); // Titled border
        listScrollPane.setBackground(new Color(173, 216, 230));

        // Buttons for view and delete actions
        JButton viewButton = new JButton("View Recipe");
        JButton deleteButton = new JButton("Delete Recipe");

        // Styling buttons
        viewButton.setFont(new Font("Arial", Font.BOLD, 14));
        deleteButton.setFont(new Font("Arial", Font.BOLD, 14));
        viewButton.setBackground(new Color(0, 123, 255));
        deleteButton.setBackground(new Color(255, 69, 58));
        viewButton.setForeground(Color.WHITE);
        deleteButton.setForeground(Color.WHITE);
        viewButton.setFocusPainted(false);
        deleteButton.setFocusPainted(false);
        viewButton.setPreferredSize(new Dimension(150, 40));
        deleteButton.setPreferredSize(new Dimension(150, 40));

        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10)); // Centered layout with spacing
        buttonPanel.setBackground(new Color(173, 216, 230)); // Same background color as the frame
        buttonPanel.add(viewButton);
        buttonPanel.add(deleteButton);

        add(listScrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // View Button Action
        viewButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = recipeList.getSelectedIndex();
                if (selectedIndex != -1) {
                    int actualId = recipeIdMap.get(selectedIndex + 1); // Retrieve actual ID from map
                    ResultSet rs = dbHandler.getRecipeById(actualId);
        
                    try {
                        if (rs.next()) {
                            String name = rs.getString("name");
                            String ingredients = rs.getString("ingredients");
                            String instructions = rs.getString("instructions");
                            String timeOfDay = rs.getString("timeOfDay");
        
                            // Format recipe details including Time of the Day
                            String recipeDetails = String.format(
                                "<html><body style='width:300px; font-family: Arial; padding: 10px;'>"
                                + "<h1 style='color: #4B0082;'>%s</h1>"
                                + "<h3 style='color: #4682B4;'>Time of the Day: %s</h3>"
                                + "<h3 style='color: #4682B4;'>Ingredients:</h3>"
                                + "<p style='color: #333333;'>%s</p>"
                                + "<h3 style='color: #4682B4;'>Instructions:</h3>"
                                + "<p style='color: #333333;'>%s</p>"
                                + "</body></html>",
                                name,
                                timeOfDay,
                                ingredients.replace("\n", "<br>"),
                                instructions.replace("\n", "<br>")
                            );
        
                            JLabel detailsLabel = new JLabel(recipeDetails);
                            detailsLabel.setFont(new Font("Arial", Font.PLAIN, 14));
                            JOptionPane.showMessageDialog(
                                ViewRecipesFrame.this,
                                detailsLabel,
                                "Recipe Details",
                                JOptionPane.INFORMATION_MESSAGE
                            );
                        } else {
                            JOptionPane.showMessageDialog(ViewRecipesFrame.this, "Recipe not found.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (SQLException ex) {
                        ex.printStackTrace();
                    }
                }
            }
        });
        

        // Delete Button Action
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedIndex = recipeList.getSelectedIndex();
                if (selectedIndex != -1) {
                    int actualId = recipeIdMap.get(selectedIndex + 1); // Retrieve actual ID from map
                    dbHandler.deleteRecipe(actualId); // Delete the recipe from database

                    loadRecipes(); // Refresh the list after deletion
                }
            }
        });

        setVisible(true);
    }

    // Method to load recipes into the list model with sequential numbering
    private void loadRecipes() {
        recipeListModel.clear(); // Clear the list before loading new data
        recipeIdMap.clear(); // Clear the map before loading new data
        ResultSet rs = dbHandler.getAllRecipes();
        int counter = 1; // Start a counter for sequential numbering

        try {
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");

                // Map the displayed counter to the actual recipe ID
                recipeIdMap.put(counter, id);

                // Display recipes with a sequential number instead of the actual database ID
                recipeListModel.addElement(counter + ". " + name);
                counter++;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
