package Levels;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class GameOverPanel extends JPanel {
    private JButton retryButton;
    private Image bgImage;
    private JButton highscoreButton;
    private JButton levelScreenButton;

    public GameOverPanel(String message, int finalScore, ActionListener retryAction, ActionListener highscoreAction, ActionListener levelmenuAction) {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setOpaque(false);
        this.setBounds(200, -50, 800, 800);

        String path = "Fishing_game_assets/gameOver.png";
        ImageIcon icon = new ImageIcon(path);

        this.bgImage = icon.getImage();
        //--------------------------------------------------------------------------------------------------------------------
        // Wooden Button setup
        ImageIcon originalWoodIcon = new ImageIcon("Fishing_game_assets/gameOverButtons.png");
        Image scaledWoodenIcon = originalWoodIcon.getImage().getScaledInstance(400,100,Image.SCALE_SMOOTH);
        ImageIcon woodenIcon = new ImageIcon(scaledWoodenIcon);


        retryButton = new JButton(woodenIcon);
        retryButton.setText("RETRY?");
        retryButton.setFont(new Font("Monospaced", Font.BOLD, 40));
        retryButton.setForeground(Color.WHITE);
        retryButton.setHorizontalTextPosition(JButton.CENTER);
        retryButton.setVerticalTextPosition(JButton.CENTER);
        retryButton.setBorderPainted(false);
        retryButton.setContentAreaFilled(false);
        retryButton.setFocusPainted(false);
        retryButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        retryButton.addActionListener(retryAction);

        //-------------------------------------------------------------------------------------------------------------------
        //Highscore button

        highscoreButton = new JButton(woodenIcon);
        highscoreButton.setText("View Highscores");
        highscoreButton.setFont(new Font("Monospaced", Font.BOLD, 37));
        highscoreButton.setForeground(Color.WHITE);
        highscoreButton.setHorizontalTextPosition(JButton.CENTER);
        highscoreButton.setVerticalTextPosition(JButton.CENTER);
        highscoreButton.setBorderPainted(false);
        highscoreButton.setContentAreaFilled(false);
        highscoreButton.setFocusPainted(false);
        highscoreButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        highscoreButton.addActionListener(highscoreAction);

        //-------------------------------------------------------------------------------------------------------------------
        //Level screen button

        levelScreenButton = new JButton(woodenIcon);
        levelScreenButton.setText("Return to Level Menu");
        levelScreenButton.setFont(new Font("Monospaced", Font.BOLD, 28));
        levelScreenButton.setForeground(Color.WHITE);
        levelScreenButton.setHorizontalTextPosition(JButton.CENTER);
        levelScreenButton.setVerticalTextPosition(JButton.CENTER);
        levelScreenButton.setBorderPainted(false);
        levelScreenButton.setContentAreaFilled(false);
        levelScreenButton.setFocusPainted(false);
        levelScreenButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        levelScreenButton.addActionListener(levelmenuAction);




        JLabel statusLabel = new JLabel(message);
        statusLabel.setFont(new Font("Monospaced", Font.BOLD, 80));
        statusLabel.setForeground(message.contains("WIN") ? Color.GREEN : Color.RED);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel scoreLabel = new JLabel("Final Score: " + finalScore);
        scoreLabel.setFont(new Font("Monospaced", Font.BOLD, 35));
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);


        



        this.add(Box.createRigidArea(new Dimension(0, 150))); // 30 pixels from the top edge
        this.add(statusLabel);
        this.add(Box.createRigidArea(new Dimension(0, 20)));
        this.add(scoreLabel);
        this.add(Box.createRigidArea(new Dimension(0, 30)));
        this.add(retryButton);

        this.add(Box.createRigidArea(new Dimension(0, 20))); // Space between buttons
        this.add(highscoreButton);
        this.add(Box.createRigidArea(new Dimension(0, 20))); // Space between buttons
        this.add(levelScreenButton);
        this.add(Box.createVerticalGlue());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (bgImage != null) {
            g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}