import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;

public class MainFrame extends JFrame {
    private Image backgroundImage;

    public MainFrame() {
        setTitle("Meal Planner System");
        setSize(600, 400); // Increased frame size
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Load the background image
        try {
            backgroundImage = ImageIO.read(new File("recipe.jpg")); // Change this to your image path
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Create a custom panel with the background image
        BackgroundPanel backgroundPanel = new BackgroundPanel();
        backgroundPanel.setLayout(new BoxLayout(backgroundPanel, BoxLayout.Y_AXIS)); // Use BoxLayout for vertical alignment

        // Title label
        JLabel titleLabel = new JLabel("Meal System");
        titleLabel.setFont(new Font("Algerian", Font.BOLD, 40)); // Large font size
        titleLabel.setForeground(Color.WHITE); // Set text color to white
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT); // Center align the label

        // Create buttons with increased size, font, and text color
        JButton dietPlannerButton = new JButton("Diet Planner"); // First button
        JButton viewRecipesButton = new JButton("View Recipes"); // Second button
        JButton addRecipeButton = new JButton("Add Recipe"); // Last button

        // Set button properties
        dietPlannerButton.setFont(new Font("Arial", Font.BOLD, 18)); // Increase font size
        viewRecipesButton.setFont(new Font("Arial", Font.BOLD, 18));
        addRecipeButton.setFont(new Font("Arial", Font.BOLD, 18));
        dietPlannerButton.setPreferredSize(new Dimension(250, 60)); // Increased button size
        viewRecipesButton.setPreferredSize(new Dimension(250, 60));
        addRecipeButton.setPreferredSize(new Dimension(250, 60));

        // Set button text color to black
        dietPlannerButton.setForeground(Color.BLACK);
        viewRecipesButton.setForeground(Color.BLACK);
        addRecipeButton.setForeground(Color.BLACK);

        // Center align buttons
        dietPlannerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        viewRecipesButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        addRecipeButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add action listeners to the buttons
        dietPlannerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new DietPlannerFrame(); // Action for Diet Planner button
            }
        });

        viewRecipesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ViewRecipesFrame(); // Action for View Recipes button
            }
        });

        addRecipeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new AddRecipeFrame(); // Action for Add Recipe button
            }
        });

        // Add title label and buttons to the background panel
        backgroundPanel.add(Box.createVerticalGlue()); // Add space above the title
        backgroundPanel.add(titleLabel);
        backgroundPanel.add(Box.createRigidArea(new Dimension(0, 20))); // Space between title and buttons
        backgroundPanel.add(dietPlannerButton); // Add Diet Planner button first
        backgroundPanel.add(Box.createRigidArea(new Dimension(0, 10))); // Space between buttons
        backgroundPanel.add(viewRecipesButton); // Add View Recipes button second
        backgroundPanel.add(Box.createRigidArea(new Dimension(0, 10))); // Space between buttons
        backgroundPanel.add(addRecipeButton); // Add Add Recipe button last
        backgroundPanel.add(Box.createVerticalGlue()); // Add space below the buttons

        // Add the background panel to the frame
        add(backgroundPanel);

        setVisible(true);
    }

    // Custom JPanel to paint the background image
    private class BackgroundPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    public static void main(String[] args) {
        new MainFrame();
    }
}
