package Screens;

import java.awt.*;
import javax.swing.*;

/**
 * @author Brayden Nykamp
 *         A class for the main menu screen of Moby Dictations. This will the
 *         the first screen that players see after logging into the game
 */
public class Menu_Screen extends JPanel {
    private Color textColor = new Color(255, 255, 200);
    private Color backgroundColor = new Color(53, 34, 34);
    private ImageIcon buttonIcon;

    public Menu_Screen(ScreenManager screenMan) {
        this.setLayout(null);
        ImageIcon originalIcon = new ImageIcon("Fishing Game/Assets/Level_menu_assets/mainmenubutton.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(115, 115, Image.SCALE_SMOOTH);
        buttonIcon = new ImageIcon(scaledImage);
        this.setBackground(backgroundColor);
        ImageIcon banner = new ImageIcon("Fishing Game/Assets/Level_menu_assets/Level_Banner.png");
        Image banner_Scaled = banner.getImage().getScaledInstance(575, 75, Image.SCALE_SMOOTH);
        ImageIcon final_Banner = new ImageIcon(banner_Scaled);

        ImageIcon background = new ImageIcon("Fishing_game_assets/mainmenubackground.png");
        Image scaled_background = background.getImage().getScaledInstance(575, 75, Image.SCALE_SMOOTH);
        ImageIcon final_background = new ImageIcon(scaled_background);

        // JLabel menu_background = new JLabel(final_background);
        // this.add(menu_background);
        // this.setComponentZOrder(menu_background, this.getComponentCount() - 1);
        // System.out.println("Background Width: " + final_background.getIconWidth());

        JLabel menuTitle = new JLabel(final_Banner);
        menuTitle.setText("Moby Dictations");
        menuTitle.setFont(new Font(Font.MONOSPACED, Font.BOLD, 40));
        menuTitle.setForeground(textColor);
        menuTitle.setHorizontalTextPosition(JButton.CENTER);
        menuTitle.setVerticalTextPosition(JButton.CENTER);
        menuTitle.setBounds((screenMan.getWidth() - final_Banner.getIconWidth()) / 2, 10, final_Banner.getIconWidth(),
                final_Banner.getIconHeight());
        this.add(menuTitle);

        ImageIcon parentalIcon = new ImageIcon("Fishing Game/Assets/Level_menu_assets/parentalcontrolsbutton.png");
        Image parentalScaled = parentalIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon finalParentalIcon = new ImageIcon(parentalScaled);
        JButton parentalControlButton = new JButton(finalParentalIcon);

        parentalControlButton.setBounds(750, screenMan.getHeight() - 221, 200, 200);
        parentalControlButton.setBorderPainted(false);
        parentalControlButton.setContentAreaFilled(false);
        parentalControlButton.setFocusPainted(false);

        JLabel groupText = new JLabel(
                "<html><center>Group 13!<br>Vlad<br>Roman<br>Matt<br>Brayden<br>Adam</center></html>");
        groupText.setFont(new Font(Font.MONOSPACED, Font.BOLD, 30));
        groupText.setForeground(Color.BLACK);
        groupText.setBounds(700, 40, 200, 400);
        this.add(groupText);
        this.setComponentZOrder(groupText, 0);

        JLabel parentalLabel = new JLabel("<html><center>Parental<br>Controls</center></html>");
        parentalLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        parentalLabel.setForeground(Color.WHITE);
        parentalLabel.setBounds(800, 465, 100, 60);
        this.add(parentalLabel);
        this.setComponentZOrder(parentalLabel, 0);

        parentalControlButton.addActionListener(e -> {
            JPasswordField passwordField = new JPasswordField();

            int option = JOptionPane.showConfirmDialog(this,
                    passwordField,
                    "Enter Parent Password",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);

            if (option == JOptionPane.OK_OPTION) {
                String enteredPassword = new String(passwordField.getPassword());
                String correctPassword = "cs2212";
                if (enteredPassword.equals(correctPassword)) {
                    screenMan.screenSwap(ScreenManager.ScreenType.PARENTALCONTROLSCREEN);
                } else {
                    JOptionPane.showMessageDialog(
                            this,
                            "Incorrect password.",
                            "Access Denied",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        this.add(parentalControlButton);

        // added logout button
        ImageIcon logoutIcon = new ImageIcon("Fishing Game/Assets/Level_menu_assets/parentalcontrolsbutton.png");
        Image logoutScaled = logoutIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon finalLogoutIcon = new ImageIcon(logoutScaled);
        JButton logoutButton = new JButton(finalLogoutIcon);

        logoutButton.setBounds(40, screenMan.getHeight() - 221, 200, 200);
        logoutButton.setBorderPainted(false);
        logoutButton.setContentAreaFilled(false);
        logoutButton.setFocusPainted(false);

        JLabel logoutLabel = new JLabel("<html><center>Log<br>Out</center></html>");
        logoutLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        logoutLabel.setForeground(Color.WHITE);
        logoutLabel.setBounds(120, 465, 100, 60);

        logoutButton.addActionListener(e -> screenMan.logout());
        this.add(logoutButton);
        this.add(logoutLabel);
        this.setComponentZOrder(logoutLabel, 0);

        JButton playButton = craftButton(435, screenMan.getHeight() - 555, "<html><br>Play<br>Game</html>", 20);

        playButton.addActionListener(e -> {
            screenMan.screenSwap(ScreenManager.ScreenType.LEVELSCREEN);
        });
        this.add(playButton);

        JButton highScoreButton = craftButton(435, screenMan.getHeight() - 440, "<html><br>High<br>Scores</html>", 20);

        highScoreButton.addActionListener(e -> {
            screenMan.screenSwap(ScreenManager.ScreenType.HIGHSCORESCREEN);
        });
        this.add(highScoreButton);

        JButton instructionButton = craftButton(435, screenMan.getHeight() - 325, "<html><br>How to<br>Play</html>",
                20);

        instructionButton.addActionListener(e -> {
            screenMan.screenSwap(ScreenManager.ScreenType.INSTRUCTIONSCREEN);
        });
        this.add(instructionButton);

        JButton settingsButton = craftButton(435, screenMan.getHeight() - 210, "<html><br>Settings</html>", 19);

        settingsButton.addActionListener(e -> {
            screenMan.screenSwap(ScreenManager.ScreenType.SETTINGSSCREEN);
        });
        this.add(settingsButton);

    }

    /**
     * function to create buttons outline. which I'm now realizing we should've made a
     * public thing for the other classes to use
     * 
     * @param x
     * @param y
     * @param text
     * @param fontSize
     * @return button
     */
    private JButton craftButton(int x, int y, String text, int fontSize) {
        JButton button = new JButton(buttonIcon);

        button.setBounds(x, y, buttonIcon.getIconWidth(), buttonIcon.getIconHeight());
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setText(text);
        button.setHorizontalTextPosition(JButton.CENTER);
        button.setVerticalTextPosition(JButton.CENTER);
        button.setForeground(Color.WHITE);
        button.setFont(new Font(Font.MONOSPACED, Font.BOLD, fontSize));
        return button;
    }

    /**
     * image background
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        ImageIcon bg = new ImageIcon("Fishing_game_assets/mainmenubackground.png");
        g.drawImage(bg.getImage(), 0, 0, getWidth(), getHeight(), this);

    }
}
