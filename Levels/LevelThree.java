package Levels;

import AccountDetails.Account;
import Fishies.*;
import Saves.SaveManager;
import Screens.ScreenManager;
import Screens.ScreenManager.ScreenType;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.AffineTransform;
import javax.swing.*;

/**
 * LevelThree is the thrid playable stage of Moby Dictations.
 * This class handles the game loop, user input, typing statistics, fishing
 * spawning, score tracking, and lastly rendering the visuals of every level
 * 
 * @author vlad
 */
public class LevelThree extends JPanel implements ActionListener {

    // game value variables
    private int timer = 90;
    private int timerBonus = 0;
    private Timer gameLoop;
    private int coins = 0;
    private GameOverPanel goPanel;

    private boolean foundMatch = false;
    // values for making the starter text pulsate
    private double pulseValue = 0;
    private float baseFontSize = 25f;
    private float currentFontSize = 25f;
    private String playerText = "";
    private boolean start = false;
    private int frameCounter = 0;

    // game state variables
    private boolean gameOverDisplayed = false;
    private ScreenManager screenMan;

    // visual assets
    private Image boatImg;
    private Image bgImg;
    private Image cloudImg;
    private int cloudX = 0;
    private int cloudSpeed = 1;
    private int boardWidth = 1200;
    private Image timerBox;
    private Image scoreBox;
    private Image textBoxOutline;
    private Image textBoxInside;
    private Image gearIcon;
    private Image settingsBox;
    private Image gold;
    private Image nightBackground;

    // fish manager related
    private FishManager fishManager;
    private int spawnCounter = 0;
    private int spawnDelay = 20;
    private int maxFish = 15;
    private int score = 0;
    private boolean doublePointsActive = false;
    private boolean frozen = false;

    // Player Stats related
    private LevelStats stats;
    private SaveManager saveManager;
    private Account playerAccount;

    /**
     * Constructs a new LevelThree panel
     * Initializes the games assets and sets up the key listener for the players
     * typing input
     * Handles the game timer and all UI components of level one
     * 
     * @param screenMan
     * @param fishManager
     * @param username
     * @param account
     */
    public LevelThree(ScreenManager screenMan, FishManager fishManager, String username, Account account) {
        this.setLayout(null);
        this.setBackground(new Color(189, 246, 254));
        this.screenMan = screenMan;
        this.fishManager = fishManager;
        this.saveManager = new SaveManager(username);
        this.playerAccount = account;

        try {
            coins = saveManager.getAssociatedData(SaveManager.DataType.COINS);
        } catch (Exception e) {
            coins = 0;
            e.printStackTrace();
        }

        try {

            timerBonus = saveManager.getAssociatedData(SaveManager.DataType.TOTALTIMEUPGRADES);
        } catch (Exception e) {
            timerBonus = 0;
            e.printStackTrace();
        }

        timer = timer + 30 * timerBonus;

        ImageIcon originalClouds = new ImageIcon("Fishing_game_assets/cloud.png");
        cloudImg = originalClouds.getImage().getScaledInstance(1000, 300, Image.SCALE_SMOOTH);

        ImageIcon originalBoat = new ImageIcon("Fishing_game_assets/boat.png");
        boatImg = originalBoat.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);

        ImageIcon originalBackground = new ImageIcon("Fishing_game_assets/levelthreewater.png");
        bgImg = originalBackground.getImage().getScaledInstance(1200, 600, Image.SCALE_SMOOTH);

        ImageIcon originalTimerBox = new ImageIcon("Fishing_game_assets/textbox.png");
        timerBox = originalTimerBox.getImage().getScaledInstance(300, 50, Image.SCALE_SMOOTH);

        ImageIcon originalScoreBox = new ImageIcon("Fishing_game_assets/textbox.png");
        scoreBox = originalScoreBox.getImage().getScaledInstance(200, 35, Image.SCALE_SMOOTH);

        ImageIcon originaltextBoxOutline = new ImageIcon("Fishing_game_assets/textboxoutline.png");
        textBoxOutline = originaltextBoxOutline.getImage().getScaledInstance(375, 75, Image.SCALE_SMOOTH);

        ImageIcon originaltextBoxInside = new ImageIcon("Fishing_game_assets/textboxinside.png");
        textBoxInside = originaltextBoxInside.getImage().getScaledInstance(359, 60, Image.SCALE_SMOOTH);

        ImageIcon originalGearIcon = new ImageIcon("Fishing_game_assets/gearicon.png");
        gearIcon = originalGearIcon.getImage().getScaledInstance(55, 55, Image.SCALE_SMOOTH);

        ImageIcon originalSettingsBox = new ImageIcon("Fishing_game_assets/settingsbox.png");
        settingsBox = originalSettingsBox.getImage().getScaledInstance(65, 65, Image.SCALE_SMOOTH);

        ImageIcon originalGold = new ImageIcon("Fishing_game_assets/gold.png");
        gold = originalGold.getImage().getScaledInstance(65, 65, Image.SCALE_SMOOTH);

        ImageIcon originalNightBackground = new ImageIcon("Fishing_game_assets/nightbackground.png");
        nightBackground = originalNightBackground.getImage().getScaledInstance(600, 400, Image.SCALE_SMOOTH);

        this.setFocusable(true);
        this.addKeyListener(new java.awt.event.KeyAdapter() {

            /**
             * Handles the key input for game mechanics such as handling fish
             * Has special cases such as Start Enter and Backspace with unique actions
             */
            public void keyPressed(java.awt.event.KeyEvent e) {

                if (gameOverDisplayed) {
                    return;
                }
                int keyCode = e.getKeyCode();
                if (keyCode == java.awt.event.KeyEvent.VK_ENTER) {

                    // Player starts the game
                    if (playerText.equalsIgnoreCase("start")) {
                        start = true;
                        stats = new LevelStats();
                    } else if (start && !playerText.isEmpty()) {
                        foundMatch = false;
                        for (String fishCheck : fishManager.activeWords) {
                            if (playerText.equals(fishCheck)) {
                                foundMatch = true;
                                break;
                            }
                        }
                        if (!foundMatch) {
                            timer -= 5;
                        }
                        Fish caughtFish = fishManager.catchFish(playerText);
                        if (caughtFish != null) {
                            stats.addWordTyped();
                            int earnedPoints = caughtFish.getType().getPoints();
                            int earnedCoins = earnedPoints / 10;
                            stats.addScore(earnedPoints);
                            stats.addFish();

                            if (doublePointsActive) {
                                earnedPoints *= 2;
                                earnedCoins *= 2;
                            }

                            score += earnedPoints;
                            coins += earnedCoins;

                            try {
                                saveManager.updateUserData(
                                        new SaveManager.DataType[] { SaveManager.DataType.COINS },
                                        new int[] { coins });
                            } catch (Exception ex) {
                                ex.printStackTrace();
                            }

                            if (caughtFish.getPowerUp() != PowerUpType.NONE) {
                                applyPowerUp(caughtFish.getPowerUp());
                            }

                        } else {
                            stats.addError();
                        }
                    }

                    playerText = "";
                } else if (keyCode == java.awt.event.KeyEvent.VK_BACK_SPACE) {
                    if (playerText.length() > 0) {
                        playerText = playerText.substring(0, playerText.length() - 1);
                    }
                } else if (keyCode == java.awt.event.KeyEvent.VK_ESCAPE) {
                    // Open settings via the ScreenManager
                    screenMan.screenSwap(ScreenManager.ScreenType.SETTINGSSCREEN);
                }

                else {
                    char character = e.getKeyChar();
                    if (playerText.length() < 15 && Character.isLetter(character)) {
                        playerText += character;

                    }
                }
                repaint();
            }
        });

        JButton settingsButton = new JButton();
        ImageIcon originalSettingsButton = new ImageIcon("Fishing_game_assets/settingsbox.png");
        Image scaledSettingsButton = originalSettingsButton.getImage().getScaledInstance(65, 65, Image.SCALE_SMOOTH);

        // settings gear icon
        ImageIcon gearIconImage = new ImageIcon(gearIcon);
        JLabel settings_gear = new JLabel(gearIconImage);
        settings_gear.setBounds(15, 15, gearIconImage.getIconWidth(), gearIconImage.getIconHeight());
        settingsButton.setIcon(new ImageIcon(scaledSettingsButton));
        settingsButton.setBounds(10, 10, 65, 65);
        settingsButton.setBorderPainted(false);
        settingsButton.setContentAreaFilled(false);
        settingsButton.setFocusPainted(false);

        // settings action event
        settingsButton.addActionListener(e -> {
            this.screenMan.screenSwap(ScreenManager.ScreenType.SETTINGSSCREEN);
        });

        this.add(settingsButton);
        this.add(settings_gear);
        // This tells the Panel to move settings_gear to the very front (index 0)
        this.setComponentZOrder(settings_gear, 0);
        gameLoop = new Timer(16, this);
        gameLoop.start();
    }

    /**
     * This is the games main loop logic. The game runs at 60 frames per second and
     * this method handles the fish spawning, movement, timer, win and loss
     * conditions
     * 
     * @param e which is the action event caused by the timer
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        updateClouds();
        repaint();

        if (start) {
            spawnCounter++;

            if (spawnCounter >= spawnDelay && fishManager.getActiveFish().size() < maxFish && !frozen) {
                int y = (int) (Math.random() * 250) + 450; // adjust as needed
                int x;
                int direction;

                if (Math.random() < 0.5) {
                    x = -100;
                    direction = 1;
                } else {
                    x = 1300;
                    direction = -1;
                }

                fishManager.spawnFish(x, y, direction);
                if (spawnDelay >= 21) {
                    spawnDelay = spawnDelay - 1;
                }
                spawnCounter = 0;
            }

            int escaped = fishManager.updateFish();
            stats.missFish(escaped);

            frameCounter++;
            if (frameCounter >= 60) {
                if (timer > 0) {
                    timer--;
                }
                frameCounter = 0;
            }

            if (score >= 2000) {
                score = 2000;
                start = false;
                showGameOver("YOU WIN");

                this.playerAccount.setHighestLevelReached(Math.max(this.playerAccount.getHighestLevelReached(), 3));
                try {
                    saveManager.updateUserData(
                            new SaveManager.DataType[] { SaveManager.DataType.HIGHESTLEVELREACHED }, // <- add this enum
                            new int[] { this.playerAccount.getHighestLevelReached() });
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                stats.endLevel();

                try {
                    int allTimeHS = Math.max(
                            saveManager.getAssociatedData(SaveManager.DataType.ALLTIMEHIGHSCORE),
                            score);
                    int bestPeakWPM = Math.max(
                            saveManager.getAssociatedData(SaveManager.DataType.PEAKWPM),
                            stats.getPeakWPM());
                    int averageAcc = (saveManager.getAssociatedData(SaveManager.DataType.ACCURACY)
                            + stats.getAccuracy()) / 2;
                    int totalErrors = saveManager.getAssociatedData(SaveManager.DataType.ERRORCOUNT)
                            + stats.getErrors();
                    int totalTimeInSeconds = saveManager.getAssociatedData(SaveManager.DataType.TIMEPLAYED)
                            + stats.getTimePlayedSeconds();
                    int totalWordsTyped = saveManager.getAssociatedData(SaveManager.DataType.WORDSTYPED)
                            + stats.getWordsTyped();
                    double totAverageWPM = 0;
                    if (totalTimeInSeconds > 0) {
                        totAverageWPM = totalWordsTyped / (totalTimeInSeconds / 60.0);
                    }
                    saveManager.updateUserData(
                            new SaveManager.DataType[] {
                                    SaveManager.DataType.AVGWPM,
                                    SaveManager.DataType.PEAKWPM,
                                    SaveManager.DataType.ACCURACY,
                                    SaveManager.DataType.ERRORCOUNT,
                                    SaveManager.DataType.TIMEPLAYED,
                                    SaveManager.DataType.WORDSTYPED,
                                    SaveManager.DataType.LEVEL3HIGHSCORE,
                                    SaveManager.DataType.ALLTIMEHIGHSCORE
                            },
                            new int[] {
                                    (int)Math.round(totAverageWPM),
                                    bestPeakWPM,
                                    averageAcc,
                                    totalErrors,
                                    totalTimeInSeconds,
                                    totalWordsTyped,
                                    score,
                                    allTimeHS
                            });
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                showGameOver("YOU WIN");
            } else if (timer <= 0) {
                stats.endLevel();

                try {
                    int allTimeHS = Math.max(
                            saveManager.getAssociatedData(SaveManager.DataType.ALLTIMEHIGHSCORE),
                            score);
                    int bestPeakWPM = Math.max(
                            saveManager.getAssociatedData(SaveManager.DataType.PEAKWPM),
                            stats.getPeakWPM());
                    int averageAcc = (saveManager.getAssociatedData(SaveManager.DataType.ACCURACY)
                            + stats.getAccuracy()) / 2;
                    int totalErrors = saveManager.getAssociatedData(SaveManager.DataType.ERRORCOUNT)
                            + stats.getErrors();
                    int totalTimeInSeconds = saveManager.getAssociatedData(SaveManager.DataType.TIMEPLAYED)
                            + stats.getTimePlayedSeconds();
                    int totalWordsTyped = saveManager.getAssociatedData(SaveManager.DataType.WORDSTYPED)
                            + stats.getWordsTyped();
                    double totAverageWPM = 0;
                    if (totalTimeInSeconds > 0) {
                        totAverageWPM = totalWordsTyped / (totalTimeInSeconds / 60.0);
                    }
                    saveManager.updateUserData(
                            new SaveManager.DataType[] {
                                    SaveManager.DataType.AVGWPM,
                                    SaveManager.DataType.PEAKWPM,
                                    SaveManager.DataType.ACCURACY,
                                    SaveManager.DataType.ERRORCOUNT,
                                    SaveManager.DataType.TIMEPLAYED,
                                    SaveManager.DataType.WORDSTYPED,
                                    SaveManager.DataType.ALLTIMEHIGHSCORE
                            },
                            new int[] {
                                    (int)Math.round(totAverageWPM),
                                    bestPeakWPM,
                                    averageAcc,
                                    totalErrors,
                                    totalTimeInSeconds,
                                    totalWordsTyped,
                                    allTimeHS
                            });
                } catch (Exception ex) {
                    ex.printStackTrace();
                }

                showGameOver("YOU LOSE");
            }
        }

    }

    /**
     * Paints all the components of Level One using draw method
     * 
     * @param g This is the graphics object that is used for drawing all components
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    /**
     * Draw method handles the rendering of the visual aspects of the game such as
     * background, fish, all ui boxes, and the player text
     * 
     * @param g This is the graphics object used for the drawing
     */
    public void draw(Graphics g) {

        Graphics2D g2d = (Graphics2D) g;

        // background decorations

        g2d.drawImage(nightBackground, 0, 0, 1200, 600, this);
        g2d.drawImage(cloudImg, cloudX, 45, boardWidth, 300, this);
        g2d.drawImage(cloudImg, cloudX - boardWidth, 45, boardWidth, 300, this);
        g2d.drawImage(bgImg, 0, 370, this);
        g2d.drawImage(boatImg, 120, 250, this);

        if (!start) {
            // press "start" to start text
            AffineTransform oldConfig = g2d.getTransform();
            g2d.setColor(new Color(239, 191, 4));
            g2d.translate(330, 300);
            g2d.rotate(Math.toRadians(8));
            g2d.setFont(g2d.getFont().deriveFont(Font.BOLD, currentFontSize));
            g2d.drawString("Type \"Start\"", -40, -25);
            g2d.drawString("to start!", -40, 0);
            g2d.setTransform(oldConfig);
        }

        // ui
        g2d.drawImage(gold, 1120, 10, this);
        g2d.drawImage(timerBox, 450, 10, this);
        g2d.drawImage(scoreBox, 500, 65, this);
        fishManager.drawFish(g2d, playerText);

        // Typing Box
        g2d.drawImage(textBoxInside, 400, 640, this);
        g2d.drawImage(textBoxOutline, 390, 640, this);

        // strings
        g2d.setColor(new Color(239, 191, 4));
        g2d.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        // gold
        g2d.drawString("Gold: " + coins, 1010, 47);

        // timer
        g2d.setFont(new Font(Font.MONOSPACED, Font.BOLD, 25));
        g2d.drawString("Time left: " + timer, 500, 42);

        // score
        g2d.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        g2d.drawString("Score: " + score + "/2000", 520, 90);

        // player type text
        g2d.setFont(new Font(Font.MONOSPACED, Font.BOLD, 25));

        // this part makes sure that the text is always in the middle of the textbox
        FontMetrics metrics = g2d.getFontMetrics();
        int textCenterX = 400 + (359 / 2);
        int textWidth = metrics.stringWidth(playerText);
        int textX = textCenterX - (textWidth / 2);

        g2d.drawString(playerText, textX, 683); // 510 883
    }

    /**
     * This method updates the clouds location for the cloud movement that goes on
     * in the background of the game
     * This method also handles the pulsating font size for the "start" text when
     * the user isn't currently in a round
     */
    public void updateClouds() {
        cloudX += cloudSpeed;

        if (cloudX >= boardWidth) {
            cloudX = 0;
        }

        pulseValue += 0.03;
        currentFontSize = baseFontSize + (float) (Math.sin(pulseValue) * 3);
    }

    /**
     * This method pauses the game and displays either the win or loss screen
     * When this screen is displayed the user has options to retry, go to menu, or
     * visit the highscore screen
     * 
     * @param message this message will either be You Win or You Lose depending on
     *                game state variables such as timer, lives or score
     */
    private void showGameOver(String message) {
        if (gameOverDisplayed)
            return;

        start = false;
        gameOverDisplayed = true;

        this.goPanel = new GameOverPanel(
                message,
                score,
                e -> resetGame(),
                e -> screenMan.screenSwap(ScreenType.HIGHSCORESCREEN),
                e -> { // Action for level menu // Action for level menu
                    JFrame topFrame = (JFrame) SwingUtilities.getWindowAncestor(this);
                    if (topFrame != null) {
                        topFrame.setSize(1000, 640);
                        topFrame.setLocationRelativeTo(null);
                    }
                    this.screenMan.screenSwap(ScreenManager.ScreenType.LEVELSCREEN);
                    resetGame();
                });

        this.add(goPanel);
        this.revalidate();
        this.repaint();
    }

    /**
     * This method is used to reset all the game variables allowing the user to
     * retry the game without previous progress affecting their new run
     */
    private void resetGame() {
        // Reset all variables
        score = 0;
        timer = 90;
        start = false;
        gameOverDisplayed = false;
        playerText = "";
        fishManager.clearFish(); // Clear existing fish
        stats = new LevelStats();
        if (goPanel != null) {
            this.remove(goPanel);
            goPanel = null;
        }

        this.revalidate();
        this.repaint();
        this.requestFocusInWindow();
        this.requestFocusInWindow();
    }

    /**
     * ApplyPowerUp is the logic behind what happens when a user picks up a powerup,
     * there are 3 powerups which include x2 points, timefreeze, and extra timer
     * 
     * @param powerUp Powerup variable is the type of powerup the user picks up
     */
    private void applyPowerUp(PowerUpType powerUp) {
        switch (powerUp) {
            case TIME_BOOST:
                timer += 15; // Add 10 seconds
                break;
            case DOUBLE_POINT:
                doublePointsActive = true;
                // Deactivate after 10 seconds
                Timer doublePointsTimer = new Timer(10000, e -> doublePointsActive = false);
                doublePointsTimer.setRepeats(false);
                doublePointsTimer.start();

                break;
            case FREEZE:
                frozen = true;
                for (Fish fish : fishManager.getActiveFish()) {
                    fish.setSpeed(0);
                }
                maxFish = fishManager.getActiveFish().size(); // prevent new fish from spawning while frozen
                // Unfreeze after 5 seconds
                Timer freezeTimer = new Timer(5000, e -> {
                    for (Fish fish : fishManager.getActiveFish()) {
                        fish.resetSpeed();
                        maxFish = 15; // allow new fish to spawn again after frozen period
                        frozen = false;

                    }
                });
                freezeTimer.setRepeats(false);
                freezeTimer.start();
                break;
        }
    }

}
