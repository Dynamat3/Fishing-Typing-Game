package Screens;

import AccountDetails.*;
import Saves.SaveManager;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

/**
 * @author Roman
 */
public class ParentalControlScreen extends JPanel {
    private Color textColor = new Color(255, 255, 200);
    private Color backgroundColor = new Color(53, 34, 34);

    private JTextField passwordField;
    private JLabel resetPasLable;
    private JLabel statusLabel;
    private JComboBox<String> accountDropdown;

    private JLabel usernameText;
    private JLabel levelText;
    private JLabel coinsText;
    private JLabel avgWPMText;
    private JLabel peakWPMText;
    private JLabel accuracyText;
    private JLabel errorsText;
    private JLabel wordsTypedText;
    private JLabel allTimeHSText;
    private JLabel lvl1HSText;
    private JLabel lvl2HSText;
    private JLabel lvl3HSText;
    private JLabel infHSText;

    /**
     * constructor containing how the screen will look to user
     * @param screenMan
     * @param accountManager
     */
    public ParentalControlScreen(ScreenManager screenMan, AccountManager accountManager) {
        this.setLayout(null);
        this.setBackground(backgroundColor);

        ImageIcon banner = new ImageIcon("Fishing Game/Assets/Level_menu_assets/Level_Banner.png");
        Image bannerScaled = banner.getImage().getScaledInstance(520, 68, Image.SCALE_SMOOTH);
        ImageIcon finalBanner = new ImageIcon(bannerScaled);

        ArrayList<String> usernames = new ArrayList<>();
        for (Account acc : accountManager.getAllAccounts()) {
            usernames.add(acc.getUsername());
        }

        JLabel title = new JLabel(finalBanner);
        title.setText("Parental Controls");
        title.setFont(new Font(Font.MONOSPACED, Font.BOLD, 30));
        title.setForeground(textColor);
        title.setHorizontalTextPosition(JButton.CENTER);
        title.setVerticalTextPosition(JButton.CENTER);
        title.setBounds((screenMan.getWidth() - finalBanner.getIconWidth()) / 2, 8,
                finalBanner.getIconWidth(), finalBanner.getIconHeight());
        this.add(title);

        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(null);
        controlPanel.setBackground(new Color(40, 25, 25));
        controlPanel.setBounds(60, 92, 320, 470);
        this.add(controlPanel);

        accountDropdown = new JComboBox<>(usernames.toArray(new String[0]));
        accountDropdown.setBounds(20, 90, 190, 32);
        accountDropdown.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        accountDropdown.setSelectedIndex(-1);
        controlPanel.add(accountDropdown);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 17));
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setBounds(20, 18, 120, 28);
        controlPanel.add(usernameLabel);

        JLabel resetPasLabel = new JLabel("Enter New Password:");
        resetPasLabel.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        resetPasLabel.setForeground(Color.WHITE);
        resetPasLabel.setBounds(20, 310, 220, 28);
        controlPanel.add(resetPasLabel);

        passwordField = new JTextField();
        passwordField.setBounds(20, 340, 190, 32);
        passwordField.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 15));
        controlPanel.add(passwordField);

        // JButton loadPlayerButton = makeActionButton("Load Player", 20, 100, 135, 38);
        // controlPanel.add(loadPlayerButton);

        JButton resetAccountButton = makeActionButton("Reset Account", 20, 155, 135, 38);
        controlPanel.add(resetAccountButton);

        JButton resetWPMButton = makeActionButton("Reset WPM", 165, 155, 135, 38);
        controlPanel.add(resetWPMButton);

        JButton resetScoresButton = makeActionButton("Reset Scores", 20, 210, 135, 38);
        controlPanel.add(resetScoresButton);

        JButton resetPasswordButton = makeActionButton("Change Password", 165, 210, 135, 38);
        controlPanel.add(resetPasswordButton);

        resetPasLabel.setVisible(false);
        passwordField.setEnabled(false);
        passwordField.setVisible(false);
        resetPasswordButton.setEnabled(false);

        statusLabel = new JLabel("Enter a username to manage.");
        statusLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 12));
        statusLabel.setForeground(new Color(255, 230, 170));
        statusLabel.setBounds(20, 270, 280, 45);
        controlPanel.add(statusLabel);

        JButton backButton = makeActionButton("Back", 20, 405, 95, 36);
        controlPanel.add(backButton);

        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(null);
        statsPanel.setBackground(new Color(40, 25, 25));
        statsPanel.setBounds(410, 92, 470, 470);
        this.add(statsPanel);

        JLabel progressTitle = new JLabel("Player Progress");
        progressTitle.setFont(new Font(Font.MONOSPACED, Font.BOLD, 22));
        progressTitle.setForeground(textColor);
        progressTitle.setBounds(120, 12, 240, 28);
        statsPanel.add(progressTitle);

        usernameText = addStatRow(statsPanel, "Username:", "-", 20, 55);
        levelText = addStatRow(statsPanel, "Highest Level:", "-", 20, 86);
        coinsText = addStatRow(statsPanel, "Coins:", "-", 20, 117);
        avgWPMText = addStatRow(statsPanel, "Average WPM:", "-", 20, 148);
        peakWPMText = addStatRow(statsPanel, "Peak WPM:", "-", 20, 179);
        accuracyText = addStatRow(statsPanel, "Accuracy:", "-", 20, 210);
        errorsText = addStatRow(statsPanel, "Total Errors:", "-", 20, 241);
        wordsTypedText = addStatRow(statsPanel, "Words Typed:", "-", 20, 272);
        allTimeHSText = addStatRow(statsPanel, "All Time HS:", "-", 20, 303);
        lvl1HSText = addStatRow(statsPanel, "Level 1 HS:", "-", 20, 334);
        lvl2HSText = addStatRow(statsPanel, "Level 2 HS:", "-", 20, 365);
        lvl3HSText = addStatRow(statsPanel, "Level 3 HS:", "-", 20, 396);
        infHSText = addStatRow(statsPanel, "Infinite HS:", "-", 20, 427);

        backButton.addActionListener(e -> {
            screenMan.screenSwap(ScreenManager.ScreenType.MENUSCREEN);
        });

        accountDropdown.addActionListener(e -> {
            String selectedUsername = (String) accountDropdown.getSelectedItem();
            if (selectedUsername != null) {
                //usernameField.setText(selectedUsername);

                Account account = accountManager.loadAccount(selectedUsername);
                if (account != null) {
                    displayPlayerData(
                        account.getUsername(),
                        account.getHighestLevelReached(),
                        account.getCoins(),
                        account.getAverageWPM(),
                        account.getPeakWPM(),
                        account.getAccuracy(),
                        account.getTotalErrors(),
                        account.getWordsTyped(),
                        account.getAllTimeHS(),
                        account.getLvl1HS(),
                        account.getLvl2HS(),
                        account.getLvl3HS(),
                        account.getInfHS()
                    );
                    statusLabel.setText("Loaded player: " + selectedUsername);

                    resetPasLabel.setVisible(true);
                    passwordField.setVisible(true);
                    passwordField.setEnabled(true);
                    resetPasswordButton.setEnabled(true);
                }
            }
        });

        // loadPlayerButton.addActionListener(e -> {
        //     statusLabel.setText("Load player button pressed.");
        //     String username = usernameField.getText().trim();
        //     Account account = accountManager.loadAccount(username);
        //     if(account != null) {
        //         displayPlayerData(username, account.getHighestLevelReached(), account.getCoins(), 
        //         account.getAverageWPM(), account.getPeakWPM(), account.getAccuracy(), 
        //         account.getTotalErrors(), account.getWordsTyped(), account.getAllTimeHS(), account.getLvl1HS(), account.getLvl2HS(), 
        //         account.getLvl3HS(), account.getInfHS());
        //     }
        //     //if(account != null) displayPlayer(account);
        // });

        resetAccountButton.addActionListener(e -> {
            statusLabel.setText("Reset account button pressed.");
            String selectedUsername = (String) accountDropdown.getSelectedItem();
            if (selectedUsername != null) {
                //usernameField.setText(selectedUsername);

                Account account = accountManager.loadAccount(selectedUsername);
                account.resetStats();
                accountManager.saveAccountData(account);
                displayPlayerData(
                        account.getUsername(),
                        account.getHighestLevelReached(),
                        account.getCoins(),
                        account.getAverageWPM(),
                        account.getPeakWPM(),
                        account.getAccuracy(),
                        account.getTotalErrors(),
                        account.getWordsTyped(),
                        account.getAllTimeHS(),
                        account.getLvl1HS(),
                        account.getLvl2HS(),
                        account.getLvl3HS(),
                        account.getInfHS()
                    );
            }
            
        });

        resetWPMButton.addActionListener(e -> {
            statusLabel.setText("Reset WPM button pressed.");
            String selectedUsername = (String) accountDropdown.getSelectedItem();
            if (selectedUsername != null) {
                //usernameField.setText(selectedUsername);

                Account account = accountManager.loadAccount(selectedUsername);
                account.setPeakWPM(0);
                account.setAverageWPM(0);
                accountManager.saveAccountData(account);
                displayPlayerData(
                        account.getUsername(),
                        account.getHighestLevelReached(),
                        account.getCoins(),
                        account.getAverageWPM(),
                        account.getPeakWPM(),
                        account.getAccuracy(),
                        account.getTotalErrors(),
                        account.getWordsTyped(),
                        account.getAllTimeHS(),
                        account.getLvl1HS(),
                        account.getLvl2HS(),
                        account.getLvl3HS(),
                        account.getInfHS()
                    );
            }
        });

        resetScoresButton.addActionListener(e -> {
            statusLabel.setText("Reset scores button pressed.");
            statusLabel.setText("Reset WPM button pressed.");
            String selectedUsername = (String) accountDropdown.getSelectedItem();
            if (selectedUsername != null) {
                //usernameField.setText(selectedUsername);

                Account account = accountManager.loadAccount(selectedUsername);
                account.setAllTimeHS(0);
                account.setLvl1HS(0);
                account.setLvl2HS(0);
                account.setLvl3HS(0);
                accountManager.saveAccountData(account);
                displayPlayerData(
                        account.getUsername(),
                        account.getHighestLevelReached(),
                        account.getCoins(),
                        account.getAverageWPM(),
                        account.getPeakWPM(),
                        account.getAccuracy(),
                        account.getTotalErrors(),
                        account.getWordsTyped(),
                        account.getAllTimeHS(),
                        account.getLvl1HS(),
                        account.getLvl2HS(),
                        account.getLvl3HS(),
                        account.getInfHS()
                    );
            }
        });

        resetPasswordButton.addActionListener(e -> {
            statusLabel.setText("Reset password button pressed.");
            String newPass = passwordField.getText().trim();
            String selectedUsername = (String) accountDropdown.getSelectedItem();
            if (selectedUsername != null && newPass!=null) 
            {
                //usernameField.setText(selectedUsername);

                Account account = accountManager.loadAccount(selectedUsername);
                SaveManager saveMan = new SaveManager(selectedUsername);
                try{
                    saveMan.updatePassword(newPass);
                }
                catch(Exception ex){

                }
            }
        });
    }

    /**
     * creates an action button appearance
     * @param text
     * @param x
     * @param y
     * @param width
     * @param height
     * @return button
     */
    private JButton makeActionButton(String text, int x, int y, int width, int height) {
        JButton button = new JButton(text);
        button.setBounds(x, y, width, height);
        button.setFocusPainted(false);
        button.setFont(new Font(Font.MONOSPACED, Font.BOLD, 13));
        button.setBackground(new Color(110, 75, 45));
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createLineBorder(new Color(220, 200, 140), 2));
        return button;
    }

    /**
     * stats row creator
     * @param panel
     * @param labelText
     * @param valueText
     * @param x
     * @param y
     * @return value
     */
    private JLabel addStatRow(JPanel panel, String labelText, String valueText, int x, int y) {
        JLabel label = new JLabel(labelText);
        label.setFont(new Font(Font.MONOSPACED, Font.BOLD, 15));
        label.setForeground(Color.WHITE);
        label.setBounds(x, y, 205, 22);
        panel.add(label);

        JLabel value = new JLabel(valueText);
        value.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 15));
        value.setForeground(new Color(255, 240, 180));
        value.setBounds(x + 205, y, 200, 22);
        panel.add(value);

        return value;
    }

    /**
     * contains player data to display for parent
     * @param username
     * @param highestLevel
     * @param coins
     * @param avgWPM
     * @param peakWPM
     * @param accuracy
     * @param totalErrors
     * @param wordsTyped
     * @param allTimeHS
     * @param lvl1HS
     * @param lvl2HS
     * @param lvl3HS
     * @param infHS
     */
    public void displayPlayerData(
            String username,
            int highestLevel,
            int coins,
            int avgWPM,
            int peakWPM,
            int accuracy,
            int totalErrors,
            int wordsTyped,
            int allTimeHS,
            int lvl1HS,
            int lvl2HS,
            int lvl3HS,
            int infHS) {

        usernameText.setText(username);
        levelText.setText(String.valueOf(highestLevel));
        coinsText.setText(String.valueOf(coins));
        avgWPMText.setText(String.valueOf(avgWPM));
        peakWPMText.setText(String.valueOf(peakWPM));
        accuracyText.setText(String.valueOf(accuracy));
        errorsText.setText(String.valueOf(totalErrors));
        wordsTypedText.setText(String.valueOf(wordsTyped));
        allTimeHSText.setText(String.valueOf(allTimeHS));
        lvl1HSText.setText(String.valueOf(lvl1HS));
        lvl2HSText.setText(String.valueOf(lvl2HS));
        lvl3HSText.setText(String.valueOf(lvl3HS));
        infHSText.setText(String.valueOf(infHS));
    }

    /**
     * empty player data
     */
    public void clearPlayerData() {
        usernameText.setText("-");
        levelText.setText("-");
        coinsText.setText("-");
        avgWPMText.setText("-");
        peakWPMText.setText("-");
        accuracyText.setText("-");
        errorsText.setText("-");
        wordsTypedText.setText("-");
        allTimeHSText.setText("-");
        lvl1HSText.setText("-");
        lvl2HSText.setText("-");
        lvl3HSText.setText("-");
        infHSText.setText("-");
    }

    // public String getEnteredUsername() {
    //     return usernameField.getText().trim();
    // }

    /**
     * 
     * @param message
     */
    public void setStatusMessage(String message) {
        statusLabel.setText(message);
    }

    /**
     * background image
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        ImageIcon bg = new ImageIcon("Fishing_game_assets/mainmenubackground.png");
        g.drawImage(bg.getImage(), 0, 0, getWidth(), getHeight(), this);
    }
    
}
