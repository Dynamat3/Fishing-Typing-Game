package Screens;

import Levels.*;
import Saves.SaveManager;
import Saves.SaveManager.DataType;

import java.awt.*;
import javax.swing.*;

/**
 * @author Roman Schembri
 * 
 * Stats screen acts as a way to visually see your 4 most important stats (Accuracy, average WPM, peak WPM, and highest score)
 */
public class StatsScreen extends JPanel {
    private SaveManager saveManager;
    private JLabel accuracyLabel;
    private JLabel avgWPMLabel;
    private JLabel peakWPMLabel;
    private JLabel scoreLabel;
    private JLabel errorLabel;
    private JLabel playTimeLabel;
    private JLabel wordLabel;
    private JLabel highestLvlLabel;

    /**
     * Constructor for the stats screen, it has everything for the visuals that the player sees
     * 
     * @param screenMan the screen manager import
     * @param username the users username
     * @throws Exception throws an account not found exception
     */
    public StatsScreen(ScreenManager screenMan, String username) throws Exception {

        int boardWidth = 1000;
        int boardHeight = 640;
        this.saveManager = new SaveManager(username); // create a new save manager based from the username
        int accuracy = saveManager.getAssociatedData(SaveManager.DataType.ACCURACY); // get the 4 stats
        int avgWPM = saveManager.getAssociatedData(SaveManager.DataType.AVGWPM);
        int peakWPM = saveManager.getAssociatedData(SaveManager.DataType.PEAKWPM);
        int score = saveManager.getAssociatedData(SaveManager.DataType.LEVEL1HIGHSCORE);
        int error = saveManager.getAssociatedData(SaveManager.DataType.ERRORCOUNT);
        int playtime = saveManager.getAssociatedData(SaveManager.DataType.TIMEPLAYED);
        int wordTyped = saveManager.getAssociatedData(SaveManager.DataType.WORDSTYPED);
        int highestLvl = saveManager.getAssociatedData(SaveManager.DataType.HIGHESTLEVELREACHED);


        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(null);
        menuPanel.setBackground(new Color(53, 34, 34));

        // -------------------------------------------------------------------------------------------------
        // Icons
        ImageIcon originalIcon = new ImageIcon("Fishing Game/Assets/Level_menu_assets/level_buttons.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH); // a lot is just copy from other screens
        ImageIcon buttonIcon = new ImageIcon(scaledImage);

        // -------------------------------------------------------------------------------------------------
        // Banner
        ImageIcon banner = new ImageIcon("Fishing Game/Assets/Level_menu_assets/Level_Banner.png");
        Image banner_Scaled = banner.getImage().getScaledInstance(575, 75, Image.SCALE_SMOOTH);
        ImageIcon final_Banner = new ImageIcon(banner_Scaled);
        JLabel level_Banner = new JLabel(final_Banner);
        level_Banner.setBounds(200, 10, final_Banner.getIconWidth(), final_Banner.getIconHeight()); // its all the same, scale bounds, text, position, add
        level_Banner.setText("Stats");
        level_Banner.setHorizontalTextPosition(JButton.CENTER);
        level_Banner.setVerticalTextPosition(JButton.CENTER);
        level_Banner.setForeground(Color.WHITE);
        level_Banner.setFont(new Font(Font.MONOSPACED, Font.BOLD, 50));
        menuPanel.add(level_Banner);
        // -------------------------------------------------------------------------------------------------
        // Stats
        accuracyLabel = new JLabel("Accuracy: " + accuracy + "%");
        accuracyLabel.setForeground(Color.WHITE);
        accuracyLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 24));
        accuracyLabel.setBounds(120, 180, 300, 40);

        wordLabel = new JLabel("Words: " + wordTyped);
        wordLabel.setForeground(Color.WHITE);
        wordLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 24));
        wordLabel.setBounds(500, 180, 300, 40);
        //--------------------------------------------------------
        avgWPMLabel = new JLabel("Avg WPM: " + avgWPM);
        avgWPMLabel.setForeground(Color.WHITE);
        avgWPMLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 24));
        avgWPMLabel.setBounds(120, 240, 300, 40);

        errorLabel = new JLabel("Errors: " + error);
        errorLabel.setForeground(Color.WHITE);
        errorLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 24));
        errorLabel.setBounds(500, 240, 300, 40);
        //--------------------------------------------------------
        peakWPMLabel = new JLabel("Peak WPM: " + peakWPM);
        peakWPMLabel.setForeground(Color.WHITE);
        peakWPMLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 24));
        peakWPMLabel.setBounds(120, 300, 300, 40);

        playTimeLabel = new JLabel("Playtime: " + playtime + " seconds");
        playTimeLabel.setForeground(Color.WHITE);
        playTimeLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 24));
        playTimeLabel.setBounds(500, 300, 300, 40);
        //--------------------------------------------------------
        scoreLabel = new JLabel("Highest Score: " + score);
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 24));
        scoreLabel.setBounds(120, 360, 300, 40);

        highestLvlLabel = new JLabel("Highest Level: " + highestLvl);
        highestLvlLabel.setForeground(Color.WHITE);
        highestLvlLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 24));
        highestLvlLabel.setBounds(500, 360, 300, 40);

            // -------------------------------------------------------------------------------------------------
            // BACK BUTTON
            Image scaled_backbutton = originalIcon.getImage().getScaledInstance(200, 100, Image.SCALE_SMOOTH);
            ImageIcon back_icon = new ImageIcon(scaled_backbutton);

            JButton back = new JButton(back_icon);
            back.setBounds(50, 450, back_icon.getIconWidth(), back_icon.getIconHeight());
            back.setBorderPainted(false);
            back.setContentAreaFilled(false);
            back.setFocusPainted(false);

            JLabel backText1 = new JLabel("Back to");
            backText1.setForeground(new Color(239, 191, 4));
            backText1.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
            backText1.setBounds(100, 470, 400, 30);

            JLabel backText2 = new JLabel("Levels");
            backText2.setForeground(new Color(239, 191, 4));
            backText2.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
            backText2.setBounds(100, 500, 400, 30);

            back.addActionListener(e -> {
                screenMan.screenSwap(ScreenManager.ScreenType.LEVELSCREEN);
            });
            this.add(back);

            // for back button
            menuPanel.add(back);
            menuPanel.add(backText1);
            menuPanel.add(backText2);
            menuPanel.setComponentZOrder(backText1, 0);
            menuPanel.setComponentZOrder(backText2, 0);

            // for stats labels
            menuPanel.add(accuracyLabel);
            menuPanel.add(avgWPMLabel);
            menuPanel.add(peakWPMLabel);
            menuPanel.add(scoreLabel);
            menuPanel.add(errorLabel);
            menuPanel.add(wordLabel);
            menuPanel.add(playTimeLabel);
            menuPanel.add(highestLvlLabel);




            // -------------------------------------------------------------------------------------------------

            // frame.add(mainContainer);

            // frame.setVisible(true);
            this.setLayout(new BorderLayout());
            this.add(menuPanel);
    }
    

    /**
     * Get the updated, current stats once the screen launches
     */
    public void refreshStats() {
        try {
            accuracyLabel.setText("Accuracy: " + saveManager.getAssociatedData(DataType.ACCURACY) + "%");
            avgWPMLabel.setText("Avg WPM: " + saveManager.getAssociatedData(DataType.AVGWPM));
            peakWPMLabel.setText("Peak WPM: " + saveManager.getAssociatedData(DataType.PEAKWPM));
            scoreLabel.setText("Highest Score: " + saveManager.getAssociatedData(DataType.LEVEL1HIGHSCORE));
            errorLabel.setText("Errors: " + saveManager.getAssociatedData(DataType.ERRORCOUNT));
            wordLabel.setText("Words: " + saveManager.getAssociatedData(DataType.WORDSTYPED));
            highestLvlLabel.setText("Highest Level: " + saveManager.getAssociatedData(DataType.HIGHESTLEVELREACHED));
            playTimeLabel.setText("Playtime: " + saveManager.getAssociatedData(DataType.TIMEPLAYED));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
