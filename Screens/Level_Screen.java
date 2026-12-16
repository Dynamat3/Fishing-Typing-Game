package Screens;
import Saves.SaveManager;
import java.awt.*;
import javax.swing.*;



/**
 * Level screen class represents the level selection menu for the game. It shows
 * the available levels and future levels that you have not unlocked yet
 * Level screen also provides buttons to access the player statistics, shop, and
 * return to main menu
 * 
 * @author Vlad
 */

public class Level_Screen extends JPanel {
    private ScreenManager screenMan;
    private SaveManager saveManager;
    private int highestlvl;

    /**
     * Constructs a new Level_Screen.
     * Initializes the background, loads the user's statistics and all interactive
     * components including buttons for level selection, the shop,
     * and stats.
     *
     * @param screenMan the ScreenManager used for swapping screens
     * @param username  the username of the currently logged-in account to load
     *                  progress
     */
    public Level_Screen(ScreenManager screenMan, String username) {
        this.screenMan = screenMan;
        this.setLayout(null);
        this.setBackground(new Color(53, 34, 34));

        this.saveManager = new SaveManager(username);

        try {
            highestlvl = saveManager.getAssociatedData(SaveManager.DataType.HIGHESTLEVELREACHED);
        } catch (Exception e) {
            highestlvl = 0;
            e.printStackTrace();
        }

        // Icons
        ImageIcon originalIcon = new ImageIcon("Fishing Game/Assets/Level_menu_assets/level_buttons.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        ImageIcon buttonIcon = new ImageIcon(scaledImage);

        // chains
        ImageIcon originalChains = new ImageIcon("Fishing Game/Assets/Level_menu_assets/chains.png");
        Image scaledChains = originalChains.getImage().getScaledInstance(115, 115, Image.SCALE_SMOOTH);
        ImageIcon chains = new ImageIcon(scaledChains);

        // Banner
        ImageIcon banner = new ImageIcon("Fishing Game/Assets/Level_menu_assets/Level_Banner.png");
        Image banner_Scaled = banner.getImage().getScaledInstance(575, 75, Image.SCALE_SMOOTH);
        ImageIcon final_Banner = new ImageIcon(banner_Scaled);
        JLabel level_Banner = new JLabel(final_Banner);
        level_Banner.setBounds(200, 20, final_Banner.getIconWidth(), final_Banner.getIconHeight());
        level_Banner.setText("Level Selection");
        level_Banner.setHorizontalTextPosition(JButton.CENTER);
        level_Banner.setVerticalTextPosition(JButton.CENTER);
        level_Banner.setForeground(Color.WHITE);
        level_Banner.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        this.add(level_Banner);
        // LEVEL 1

        JButton level_1 = new JButton(buttonIcon);
        level_1.setBounds(330, 150, buttonIcon.getIconWidth(), buttonIcon.getIconHeight());
        level_1.setBorderPainted(false);
        level_1.setContentAreaFilled(false);
        level_1.setFocusPainted(false);
        level_1.setText("1");
        level_1.setHorizontalTextPosition(JButton.CENTER);
        level_1.setVerticalTextPosition(JButton.CENTER);
        level_1.setForeground(Color.WHITE);
        level_1.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));

        level_1.addActionListener(e -> {

            // screenMan.setSize(1200, 800);
            screenMan.screenSwap(ScreenManager.ScreenType.LEVEL1SCREEN);
        });

        this.add(level_1);

        // -------------------------------------------------------------------------------------------------

        // LEVEL 2

        JButton level_2 = new JButton(buttonIcon);
        level_2.setBounds(450, 150, buttonIcon.getIconWidth(), buttonIcon.getIconHeight());
        level_2.setBorderPainted(false);
        level_2.setContentAreaFilled(false);
        level_2.setFocusPainted(false);
        level_2.setText("2");
        level_2.setHorizontalTextPosition(JButton.CENTER);
        level_2.setVerticalTextPosition(JButton.CENTER);
        level_2.setForeground(Color.WHITE);
        level_2.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));

        if (highestlvl < 2) {
            JLabel lvl2chain = new JLabel(chains);
            lvl2chain.setBounds(449, 143, chains.getIconWidth(), chains.getIconHeight());
            lvl2chain.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
            lvl2chain.setText("<html>2&nbsp;</html>");
            lvl2chain.setHorizontalTextPosition(JButton.CENTER);
            lvl2chain.setVerticalTextPosition(JButton.CENTER);
            lvl2chain.setForeground(Color.WHITE);

            this.add(lvl2chain);
            this.setComponentZOrder(lvl2chain, 0);
        }

        level_2.addActionListener(e -> {
            if (highestlvl >= 2) {
                // screenMan.setSize(1200, 800);
                screenMan.screenSwap(ScreenManager.ScreenType.LEVEL2SCREEN);
            }
        });

        this.add(level_2);
        // -------------------------------------------------------------------------------------------------

        // LEVEL 3

        JButton level_3 = new JButton(buttonIcon);
        level_3.setBounds(570, 150, buttonIcon.getIconWidth(), buttonIcon.getIconHeight());
        level_3.setBorderPainted(false);
        level_3.setContentAreaFilled(false);
        level_3.setFocusPainted(false);
        level_3.setText("3");
        level_3.setHorizontalTextPosition(JButton.CENTER);
        level_3.setVerticalTextPosition(JButton.CENTER);
        level_3.setForeground(Color.WHITE);
        level_3.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));

        if (highestlvl < 3) {
            JLabel lvl3chain = new JLabel(chains);
            lvl3chain.setBounds(569, 143, chains.getIconWidth(), chains.getIconHeight());
            lvl3chain.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
            lvl3chain.setText("<html>3&nbsp;</html>");
            lvl3chain.setHorizontalTextPosition(JButton.CENTER);
            lvl3chain.setVerticalTextPosition(JButton.CENTER);
            lvl3chain.setForeground(Color.WHITE);

            this.add(lvl3chain);
            this.setComponentZOrder(lvl3chain, 0);
        }

        level_3.addActionListener(e -> {
            if (highestlvl >= 3) {
                // screenMan.setSize(1200, 800);
                screenMan.screenSwap(ScreenManager.ScreenType.LEVEL3SCREEN);
            }
        });
        this.add(level_3);

        // -------------------------------------------------------------------------------------------------

        // INFINITE GAMEMODE
        Image scaled_Infinite_Image = originalIcon.getImage().getScaledInstance(200, 100, Image.SCALE_SMOOTH);
        ImageIcon infinite_Icon = new ImageIcon(scaled_Infinite_Image);

        JButton infinite = new JButton(infinite_Icon);
        infinite.setBounds(400, 300, infinite_Icon.getIconWidth(), infinite_Icon.getIconHeight());
        infinite.setBorderPainted(false);
        infinite.setContentAreaFilled(false);
        infinite.setFocusPainted(false);
        infinite.setText("Infinite");
        infinite.setHorizontalTextPosition(JButton.CENTER);
        infinite.setVerticalTextPosition(JButton.CENTER);
        infinite.setForeground(Color.WHITE);
        infinite.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));

        infinite.addActionListener(e -> {

            // screenMan.setSize(1200, 800);
            screenMan.screenSwap(ScreenManager.ScreenType.INFINITESCREEN);
        });
        this.add(infinite);

        // -------------------------------------------------------------------------------------------------

        // BACK BUTTON
        JButton backButton = new JButton(buttonIcon);
        backButton.setBounds(10, 490, buttonIcon.getIconWidth(), buttonIcon.getIconHeight());
        backButton.setBorderPainted(false);
        backButton.setContentAreaFilled(false);
        backButton.setFocusPainted(false);
        backButton.setText("Back");
        backButton.setHorizontalTextPosition(JButton.CENTER);
        backButton.setVerticalTextPosition(JButton.CENTER);
        backButton.setForeground(Color.WHITE);
        backButton.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        this.add(backButton);
        backButton.addActionListener(e -> {
            screenMan.screenSwap(ScreenManager.ScreenType.MENUSCREEN);
        });

        // -------------------------------------------------------------------------------------------------
        // Shop Button

        Image scaled_Shop_button = originalIcon.getImage().getScaledInstance(200, 100, Image.SCALE_SMOOTH);
        ImageIcon shop_button = new ImageIcon(scaled_Shop_button);

        JButton openShop = new JButton(shop_button);
        openShop.setBorderPainted(false);
        openShop.setFocusPainted(false);
        openShop.setContentAreaFilled(false);

        JLabel shopText = new JLabel("Go to Shop");
        shopText.setForeground(Color.WHITE);
        shopText.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        shopText.setBounds(820, 480, shop_button.getIconWidth(), shop_button.getIconHeight());

        openShop.setBounds(780, 490, 200, 90);
        openShop.addActionListener(e -> {
            screenMan.screenSwap(ScreenManager.ScreenType.SHOPSCREEN);
        });
        this.add(openShop);
        this.add(shopText);
        this.setComponentZOrder(shopText, 0);

        // --------------------------------------------------------------------------------------------------
        // Stats Screen Button
        ImageIcon statsIcon = new ImageIcon("Fishing_game_assets\\StatsSign.png");
        Image statsScaled = statsIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon finalStatslIcon = new ImageIcon(statsScaled);
        JButton statsButton = new JButton(finalStatslIcon);

        statsButton.setBounds(800, 130, 200, 200);
        statsButton.setBorderPainted(false);
        statsButton.setContentAreaFilled(false);
        statsButton.setFocusPainted(false);

        JLabel statsLabel = new JLabel("<html><center>View<br>Stats</center></html>");
        statsLabel.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        statsLabel.setForeground(Color.BLACK);
        statsLabel.setBounds(870, 205, 100, 80);
        this.add(statsLabel);
        this.setComponentZOrder(statsLabel, 0);

        statsButton.addActionListener(e -> {
            screenMan.screenSwap(ScreenManager.ScreenType.STATSSCREEN);
        });
        this.add(statsButton);

    }
}
