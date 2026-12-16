package Screens;

import AccountDetails.Account;
import java.awt.*;
import javax.swing.*;



public class HighScoreScreen extends JPanel{

    private HighScore highScore;
    private ScreenManager screenManager;

    public HighScoreScreen(HighScore highScore, ScreenManager screenManager){

        this.highScore = highScore;
        this.screenManager = screenManager;
        highScore.loadScores();
        buildUI();
    }

    private void buildUI(){

        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(null);
        menuPanel.setBackground(new Color(53, 34, 34));

        //---------------------------------------------------------------
        //Banner

        ImageIcon banner = new ImageIcon("Fishing Game/Assets/Level_menu_assets/Level_Banner.png");
        Image banner_Scaled = banner.getImage().getScaledInstance(575, 75, Image.SCALE_SMOOTH);
        ImageIcon final_Banner = new ImageIcon(banner_Scaled);
        JLabel level_Banner = new JLabel(final_Banner);
        level_Banner.setBounds(200,10,final_Banner.getIconWidth(),final_Banner.getIconHeight());
        level_Banner.setText("High Scores");
        level_Banner.setHorizontalTextPosition(JLabel.CENTER);
        level_Banner.setVerticalTextPosition(JLabel.CENTER);
        level_Banner.setForeground(Color.WHITE);
        level_Banner.setFont(new Font(Font.MONOSPACED, Font.BOLD, 40));
        menuPanel.add(level_Banner);


        //---------------------------------------------------------------
        // Current player info

        Account currentAccount =  highScore.getCurrentAccount();
        if(currentAccount != null){
            JLabel playerLabel = new JLabel("Player: " + currentAccount.getUsername()
                + " | Your Score: " + highScore.getCurrentPlayerScore()
                + " | Your Rank: " + highScore.getCurrentPlayerRank());

            playerLabel.setForeground(new Color(239, 191, 4));
            playerLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 16));
            playerLabel.setBounds(50, 90, 900, 30);
            menuPanel.add(playerLabel);
        }

        //---------------------------------------------------------------
        // Leaderboard headers

        JLabel rankHeader = new JLabel("Rank");
        rankHeader.setForeground(Color.WHITE);
        rankHeader.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        rankHeader.setBounds(150, 135, 100, 30);
        menuPanel.add(rankHeader);

        JLabel nameHeader = new JLabel("Player");
        nameHeader.setForeground(Color.WHITE);
        nameHeader.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        nameHeader.setBounds(350, 135, 200, 30);
        menuPanel.add(nameHeader);

        JLabel scoreHeader = new JLabel("Score");
        scoreHeader.setForeground(Color.WHITE);
        scoreHeader.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        scoreHeader.setBounds(600, 135, 200, 30);
        menuPanel.add(scoreHeader);

        //---------------------------------------------------------------
        // Leaderboard rows

        int yStart = 175;
        int rowHeight = 35;

        for (int i = 0; i < highScore.getHighScores().size(); i++){
            boolean isCurrentPlayer = ( currentAccount != null && highScore.getPlayerNames().get(i).equals(currentAccount.getUsername()) );
            Color rowColor = isCurrentPlayer ? new Color(239, 191, 4) : Color.WHITE;
            
            JLabel rankLabel = new JLabel((i + 1) + ".");
            rankLabel.setForeground(rowColor);
            rankLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 18));
            rankLabel.setBounds(150, yStart + (i * rowHeight), 100, 30);
            menuPanel.add(rankLabel);

            JLabel nameLabel = new JLabel(highScore.getPlayerNames().get(i) + (isCurrentPlayer ? " <-- You" : ""));
            nameLabel.setForeground(rowColor);
            nameLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 18));
            nameLabel.setBounds(350, yStart + (i * rowHeight), 250, 30);
            menuPanel.add(nameLabel);

            JLabel scoreLabel = new JLabel(String.valueOf(highScore.getHighScores().get(i)));
            scoreLabel.setForeground(rowColor);
            scoreLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 18));
            scoreLabel.setBounds(600, yStart + (i * rowHeight), 200, 30);
            menuPanel.add(scoreLabel);         
        }

        //---------------------------------------------------------------
        // Back button
        
        ImageIcon originalIcon = new ImageIcon("Fishing Game/Assets/Level_menu_assets/level_buttons.png");
        Image scaled_backbutton = originalIcon.getImage().getScaledInstance(200, 100, Image.SCALE_SMOOTH);
        ImageIcon back_icon = new ImageIcon(scaled_backbutton);

        JButton back = new JButton(back_icon);
        back.setBounds(700, 450, back_icon.getIconWidth(), back_icon.getIconHeight());
        back.setBorderPainted(false);
        back.setContentAreaFilled(false);
        back.setFocusPainted(false);

        JLabel backText1 = new JLabel("Back to");
        backText1.setForeground(new Color(239, 191, 4));
        backText1.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        backText1.setBounds(750, 470, 400, 30);

        JLabel backText2 = new JLabel("Menu");
        backText2.setForeground(new Color(239, 191, 4));
        backText2.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        backText2.setBounds(750, 500, 400, 30);

        back.addActionListener(e -> exit());

        menuPanel.add(back);
        menuPanel.add(backText1);
        menuPanel.add(backText2);
        menuPanel.setComponentZOrder(backText1, 0);
        menuPanel.setComponentZOrder(backText2, 0);

        this.setLayout(new BorderLayout());
        this.add(menuPanel);

    }

    /**
     * exit function to call what the highscore screen should do once
     * exiting the screen.
     */
    public void exit(){
        Account currentAccount = highScore.getCurrentAccount();

        if (currentAccount != null) {
            highScore.updateScores(currentAccount.getUsername(), highScore.getCurrentPlayerScore());
        }

        refreshScreen();
        screenManager.goBack();

    }

    /**
     * Refreshes the highscore screen to update the values
     */
    public void refreshScreen() {
        this.removeAll();
        highScore.loadScores();
        buildUI();
        revalidate();
        repaint();
    }

}