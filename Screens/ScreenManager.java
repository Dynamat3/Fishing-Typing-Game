package Screens;

import AccountDetails.Account;
import AccountDetails.AccountManager;
import Fishies.FishManager;
import Levels.InfiniteGamemode;
import Levels.LevelOne;
import Levels.LevelThree;
import Levels.LevelTwo;
import java.awt.*;
import javax.swing.*;

/**
 * Screen manager to set up the actual screen + move between screens.
 * @author Brayden
 */
public class ScreenManager {
    private JFrame frame;
    private JPanel panel;
    private CardLayout cardLayout;
    private int screenWidth;
    private int screenHeight;
    private AccountManager accountManager;
    private ScreenType currScreen; // where we currently are tracker
    private ScreenType prevScreen; // for "back" button. where you were last.
    private StatsScreen statsScreen;
    private HighScoreScreen highScoreScreen; // added with HighScoreScreen
    private ParentalControls parentalControls;
    private ParentalControlScreen parentalControlsScreen;

    private LevelOne levelOne;
    private LevelTwo levelTwo;
    private LevelThree levelThree;
    private InfiniteGamemode infiniteGamemode;

    /**
     * Constructor
     * @param width
     * @param height
     * @throws Exception
     */
    public ScreenManager(int width, int height) throws Exception {
        screenHeight = height;
        screenWidth = width;
        frame = new JFrame("Moby Dictations");
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(screenWidth, screenHeight);
        frame.setLocationRelativeTo(null);
        ImageIcon logo = new ImageIcon("Fishing Game/Assets/Level_menu_assets/fishing-pole-emoji-clipart-xl.png");
        frame.setIconImage(logo.getImage());

        cardLayout = new CardLayout();
        panel = new JPanel(cardLayout);

        Menu_Screen menuScreen = new Menu_Screen(this);
        panel.add(menuScreen, ScreenType.MENUSCREEN.name());

        SettingsScreen settingsScreen = new SettingsScreen(this);
        panel.add(settingsScreen, ScreenType.SETTINGSSCREEN.name());

        Level_Screen levelScreen = new Level_Screen(this, getCurrentUsername());
        panel.add(levelScreen, ScreenType.LEVELSCREEN.name());

        currScreen = ScreenType.MENUSCREEN;
        prevScreen = ScreenType.MENUSCREEN;

        accountManager = new AccountManager();
        SignInScreen signInScreen = new SignInScreen(this, accountManager);
        panel.add(signInScreen, ScreenType.SIGNINSCREEN.name());
        SignUpScreen signUpScreen = new SignUpScreen(this, accountManager);
        panel.add(signUpScreen, ScreenType.SIGNUPSCREEN.name());

        // added with HighScoreScreen and HighScore
        HighScore highScore = new HighScore(10, accountManager);
        highScoreScreen = new HighScoreScreen(highScore, this);
        panel.add(highScoreScreen, ScreenType.HIGHSCORESCREEN.name());

        parentalControlsScreen = new ParentalControlScreen(this, accountManager);
        panel.add(parentalControlsScreen, ScreenType.PARENTALCONTROLSCREEN.name());

        Tutorial tutorialScreen = new Tutorial(this);
        panel.add(tutorialScreen, ScreenType.INSTRUCTIONSCREEN.name());
        setSize(1200, 800);

        // Shop shop = new Shop(this, accountManager, getCurrentUsername());
        // panel.add(shop, ScreenType.SHOPSCREEN.name());
        screenSwap(ScreenType.SIGNINSCREEN);
        frame.add(panel);
        frame.setVisible(true);

        // statsScreen = new StatsScreen(this,
        // accountManager.getCurrentAccount().getUsername());
        // panel.add(statsScreen, ScreenType.STATSSCREEN.name());
    }

    /**
     * 
     * @return screen width
     */
    public int getWidth() {
        return screenWidth;
    }

    /**
     * 
     * @return get height
     */
    public int getHeight() {
        return screenHeight;
    }

    /**
     * sets the size of the screen
     * @param width width of screen
     * @param height height of screen
     */
    private void setSize(int width, int height) {
        screenWidth = width;
        screenHeight = height;
        frame.setSize(screenWidth, screenHeight);
        frame.setLocationRelativeTo(null);

    }

    /**
     * function to move between screens smoothly
     * @param screen
     */
    public void screenSwap(ScreenType screen) {

        if (screen == ScreenType.INSTRUCTIONSCREEN) {

            setSize(1200, 800);
        }

        if (screen == ScreenType.STATSSCREEN) {
            if (!isLoggedIn()) {
                System.out.println("Not logged in");
                return;
            }

            try {
                if (statsScreen == null) {
                    statsScreen = new StatsScreen(this, getCurrentUsername());
                    panel.add(statsScreen, ScreenType.STATSSCREEN.name());
                } else {
                    statsScreen.refreshStats();
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }

        if (screen == ScreenType.LEVELSCREEN) {

            // Remove old Level_Screen if it exists
            for (Component comp : panel.getComponents()) {
                if (comp instanceof Level_Screen) {
                    panel.remove(comp);
                    break;
                }
            }

            // Recreate with updated data
            Level_Screen levelScreen = new Level_Screen(this, getCurrentUsername());
            panel.add(levelScreen, ScreenType.LEVELSCREEN.name());
        }

        if (screen == ScreenType.SHOPSCREEN) {
            if (!isLoggedIn()) {
                System.out.println("Not logged in");
                return;
            }

            for (Component comp : panel.getComponents()) {
                if (comp instanceof Shop) {
                    panel.remove(comp);
                    break;
                }
            }

            Shop shop = new Shop(this, accountManager, getCurrentUsername());
            panel.add(shop, ScreenType.SHOPSCREEN.name());
        }

        if (screen == ScreenType.LEVEL1SCREEN) {
            if (levelOne != null) {
                panel.remove(levelOne);
            }
            Account playerAccount = accountManager.getCurrentAccount();
            levelOne = new LevelOne(this, new FishManager(), getCurrentUsername(), playerAccount);
            setSize(1200, 800);
            // levelOne = new LevelOne(this, new FishManager(), getCurrentUsername());
            panel.add(levelOne, ScreenType.LEVEL1SCREEN.name());

        } else if (screen == ScreenType.LEVEL2SCREEN) {
            if (levelTwo != null) {
                panel.remove(levelTwo);
            }
            Account playerAccount = accountManager.getCurrentAccount();
            levelTwo = new LevelTwo(this, new FishManager(), getCurrentUsername(), playerAccount);
            setSize(1200, 800);
            // levelTwo = new LevelTwo(this, new FishManager(), getCurrentUsername());
            panel.add(levelTwo, ScreenType.LEVEL2SCREEN.name());

        } else if (screen == ScreenType.LEVEL3SCREEN) {
            if (levelThree != null) {
                panel.remove(levelThree);
            }
            Account playerAccount = accountManager.getCurrentAccount();
            setSize(1200, 800);
            levelThree = new LevelThree(this, new FishManager(), getCurrentUsername(), playerAccount);
            panel.add(levelThree, ScreenType.LEVEL3SCREEN.name());
        } else if (screen == ScreenType.INFINITESCREEN) {
            if (infiniteGamemode != null) {
                panel.remove(infiniteGamemode);
            }
            Account playerAccount = accountManager.getCurrentAccount();
            setSize(1200, 800);
            infiniteGamemode = new InfiniteGamemode(this, new FishManager(), getCurrentUsername(), playerAccount);
            panel.add(infiniteGamemode, ScreenType.INFINITESCREEN.name());
        }
        if (screen != ScreenType.LEVEL1SCREEN && screen != ScreenType.LEVEL2SCREEN && screen != ScreenType.LEVEL3SCREEN
                && screen != ScreenType.INFINITESCREEN && screen != ScreenType.INSTRUCTIONSCREEN) {
            setSize(1000, 640);
        }
        prevScreen = currScreen;
        currScreen = screen;
        cardLayout.show(panel, screen.name());
        panel.revalidate();
        panel.repaint();

        if (screen == ScreenType.LEVEL1SCREEN) {
            levelOne.requestFocusInWindow();
        } else if (screen == ScreenType.LEVEL2SCREEN) {
            levelTwo.requestFocusInWindow();
        } else if (screen == ScreenType.LEVEL3SCREEN) {
            levelThree.requestFocusInWindow();
        } else if (screen == ScreenType.INFINITESCREEN) {
            infiniteGamemode.requestFocusInWindow();
        }
    }

    /**
     * return to prev screen
     */
    public void goBack() {
        screenSwap(prevScreen);
    }

    /**
     * Check if the user is logged in
     * 
     * @return if user is logged in
     */
    public boolean isLoggedIn() {
        return accountManager != null && accountManager.getCurrentAccount() != null;
    }

    /**
     * Get the current username for the player
     * 
     * @return player username
     */
    public String getCurrentUsername() {
        if (!isLoggedIn()) {
            return null;
        }
        return accountManager.getCurrentAccount().getUsername();
    }

    /**
     * logout from account and switch to sign in screen.
     */
    public void logout(){
        accountManager.logout();
        screenSwap(ScreenType.SIGNINSCREEN);
    }
    
    /**
     * contains all screentypes/names
     */
    public enum ScreenType {
        SIGNINSCREEN,
        SIGNUPSCREEN,
        MENUSCREEN,
        SETTINGSSCREEN,
        PARENTALCONTROLSCREEN,
        LEVELSCREEN,
        HIGHSCORESCREEN,
        INSTRUCTIONSCREEN,
        STATSSCREEN,
        SHOPSCREEN,
        LEVEL1SCREEN,
        LEVEL2SCREEN,
        LEVEL3SCREEN,
        INFINITESCREEN
    }
}
