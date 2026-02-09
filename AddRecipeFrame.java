import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AddRecipeFrame extends JFrame {
    private JComboBox<String> timeOfDayComboBox;

    public AddRecipeFrame() {
        setTitle("Add Recipe");
        setSize(500, 500);
        setLayout(new GridBagLayout());
        getContentPane().setBackground(new Color(173, 216, 230));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Recipe Name
        JLabel nameLabel = new JLabel("Recipe Name:");
        gbc.gridx = 0; gbc.gridy = 0;
        add(nameLabel, gbc);
        JTextField nameField = new JTextField(20);
        gbc.gridx = 1;
        add(nameField, gbc);

        // Ingredients
        JLabel ingredientsLabel = new JLabel("Ingredients:");
        gbc.gridx = 0; gbc.gridy = 1;
        add(ingredientsLabel, gbc);
        JTextArea ingredientsArea = new JTextArea(5, 20);
        ingredientsArea.setLineWrap(true);
        ingredientsArea.setWrapStyleWord(true);
        JScrollPane ingredientsScrollPane = new JScrollPane(ingredientsArea);
        gbc.gridx = 1;
        add(ingredientsScrollPane, gbc);

        // Instructions
        JLabel instructionsLabel = new JLabel("Instructions:");
        gbc.gridx = 0; gbc.gridy = 2;
        add(instructionsLabel, gbc);
        JTextArea instructionsArea = new JTextArea(5, 20);
        instructionsArea.setLineWrap(true);
        instructionsArea.setWrapStyleWord(true);
        JScrollPane instructionsScrollPane = new JScrollPane(instructionsArea);
        gbc.gridx = 1;
        add(instructionsScrollPane, gbc);

        // Time of Day
        JLabel timeOfDayLabel = new JLabel("Time of the Day:");
        gbc.gridx = 0; gbc.gridy = 3;
        add(timeOfDayLabel, gbc);
        timeOfDayComboBox = new JComboBox<>(new String[]{"Breakfast", "Lunch", "Dinner"});
        gbc.gridx = 1;
        add(timeOfDayComboBox, gbc);

        // Save Button
        JButton saveButton = new JButton("Save Recipe");
        saveButton.setBackground(new Color(0, 123, 255));
        saveButton.setForeground(Color.WHITE);
        saveButton.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        add(saveButton, gbc);

        // Save Button Action
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();
                String ingredients = ingredientsArea.getText().trim();
                String instructions = instructionsArea.getText().trim();
                String timeOfDay = (String) timeOfDayComboBox.getSelectedItem();

                if (name.isEmpty() || ingredients.isEmpty() || instructions.isEmpty()) {
                    JOptionPane.showMessageDialog(
                        AddRecipeFrame.this,
                        "Please fill out all fields.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }

                DatabaseHandler dbHandler = new DatabaseHandler();
                dbHandler.addRecipe(name, ingredients, instructions, timeOfDay); // Pass timeOfDay
                JOptionPane.showMessageDialog(
                    AddRecipeFrame.this,
                    "Recipe added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );
                dispose(); // Close frame
            }
        });

        setVisible(true);
    }
}
