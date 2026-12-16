package Screens;

import AccountDetails.*;
import Saves.SaveManager;
import java.awt.*;
import javax.swing.*;

/**
 * Class containing all required tools for the shop, lets players spend
 * coins in the shops and applies the upgrades to the levels.
 * @author Vlad
 */
public class Shop extends JPanel {
    private static Image gold;

    private int playerGold;
    private JLabel goldText;
    private JLabel luckText;
    private JLabel timerText;
    private JLabel healthText;

    private int totalLuckUpgrade;
    private int totalHealthUpgrade;
    private int totalTimerUpgrade;

    private SaveManager saveManager;
    private ScreenManager screenMan;
    private AccountManager accountManager;

    public Shop(ScreenManager screenMan, AccountManager accountManager, String username) {
        this.screenMan = screenMan;
        this.accountManager = accountManager;
        this.saveManager = new SaveManager(username);
        
        // Load the data initially
        loadPlayerData();
        
        this.setLayout(null);
        this.setBackground(new Color(53, 34, 34));

        //icons
        ImageIcon originalIcon = new ImageIcon("Fishing Game/Assets/Level_menu_assets/level_buttons.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon buttonIcon = new ImageIcon(scaledImage);

        //banner
        ImageIcon banner = new ImageIcon("Fishing Game/Assets/Level_menu_assets/Level_Banner.png");
        Image banner_Scaled = banner.getImage().getScaledInstance(575, 75, Image.SCALE_SMOOTH);
        ImageIcon final_Banner = new ImageIcon(banner_Scaled);
        JLabel level_Banner = new JLabel(final_Banner);
        level_Banner.setBounds(200, 10, final_Banner.getIconWidth(), final_Banner.getIconHeight());
        level_Banner.setText("Shop");
        level_Banner.setHorizontalTextPosition(JButton.CENTER);
        level_Banner.setVerticalTextPosition(JButton.CENTER);
        level_Banner.setForeground(Color.WHITE);
        level_Banner.setFont(new Font(Font.MONOSPACED, Font.BOLD, 50));
        this.add(level_Banner);

        //gold
        ImageIcon originalGold = new ImageIcon("Fishing_game_assets/gold.png");
        Image goldImg = originalGold.getImage().getScaledInstance(65, 65, Image.SCALE_SMOOTH);
        ImageIcon final_gold = new ImageIcon(goldImg);
        JLabel goldIcon = new JLabel(final_gold);
        goldIcon.setBounds(920, 15, final_gold.getIconWidth(), final_gold.getIconHeight());

        goldText = new JLabel("Gold: " + playerGold);
        goldText.setForeground(new Color(239, 191, 4));
        goldText.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        goldText.setBounds(810, 30, 250, 30);
        this.add(goldIcon);
        this.add(goldText);

        //timer
        JButton timerUpgrade = new JButton(buttonIcon);
        timerUpgrade.setBounds(50, 150, buttonIcon.getIconWidth(), buttonIcon.getIconHeight());
        timerUpgrade.setBorderPainted(false);
        timerUpgrade.setContentAreaFilled(false);
        timerUpgrade.setFocusPainted(false);

        ImageIcon timerImg = new ImageIcon("Fishing Game/Assets/Level_menu_assets/timerUpgrade.png");
        Image timer_Scaled = timerImg.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        JLabel shop_timer = new JLabel(new ImageIcon(timer_Scaled));
        shop_timer.setBounds(75, 175, 150, 150);

        JLabel timerCost1 = new JLabel("Cost per upgrade:");
        timerCost1.setForeground(new Color(239, 191, 4));
        timerCost1.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        timerCost1.setBounds(50, 90, 400, 30);

        JLabel timerCost2 = new JLabel("100 Gold");
        timerCost2.setForeground(new Color(239, 191, 4));
        timerCost2.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        timerCost2.setBounds(100, 120, 400, 30);

        timerText = new JLabel("Timer Increase: " + totalTimerUpgrade + "/2");
        timerText.setForeground(Color.WHITE);
        timerText.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        timerText.setBounds(45, 355, 250, 30);

        timerUpgrade.addActionListener(e -> {
            if (totalTimerUpgrade < 2 && playerGold >= 100) {
                totalTimerUpgrade++;
                playerGold -= 100;
                saveUpgrade(SaveManager.DataType.TOTALTIMEUPGRADES, totalTimerUpgrade);
                updateUIShop();
            }
        });

        //luck
        JButton luckUpgrade = new JButton(buttonIcon);
        luckUpgrade.setBounds(400, 150, buttonIcon.getIconWidth(), buttonIcon.getIconHeight());
        luckUpgrade.setBorderPainted(false);
        luckUpgrade.setContentAreaFilled(false);
        luckUpgrade.setFocusPainted(false);

        ImageIcon luckImg = new ImageIcon("Fishing Game/Assets/Level_menu_assets/luckUpgrade.png");
        Image luck_Scaled = luckImg.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        JLabel shop_luck = new JLabel(new ImageIcon(luck_Scaled));
        shop_luck.setBounds(450, 200, 100, 100);

        JLabel luckCost1 = new JLabel("Cost per upgrade:");
        luckCost1.setForeground(new Color(239, 191, 4));
        luckCost1.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        luckCost1.setBounds(400, 90, 400, 30);

        JLabel luckCost2 = new JLabel("150 Gold");
        luckCost2.setForeground(new Color(239, 191, 4));
        luckCost2.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        luckCost2.setBounds(450, 120, 400, 30);

        luckText = new JLabel("Luck Increase: " + totalLuckUpgrade + "/2");
        luckText.setForeground(Color.WHITE);
        luckText.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        luckText.setBounds(393, 355, 250, 30);

        luckUpgrade.addActionListener(e -> {
            if (totalLuckUpgrade < 2 && playerGold >= 150) {
                totalLuckUpgrade++;
                playerGold -= 150;
                saveUpgrade(SaveManager.DataType.LUCKUPGRADE, totalLuckUpgrade);
                updateUIShop();
            }
        });

        // health
        JButton healthUpgrade = new JButton(buttonIcon);
        healthUpgrade.setBounds(725, 150, buttonIcon.getIconWidth(), buttonIcon.getIconHeight());
        healthUpgrade.setBorderPainted(false);
        healthUpgrade.setContentAreaFilled(false);
        healthUpgrade.setFocusPainted(false);

        ImageIcon healthImg = new ImageIcon("Fishing Game/Assets/Level_menu_assets/healthUpgrade.png");
        Image health_Scaled = healthImg.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        JLabel shop_health = new JLabel(new ImageIcon(health_Scaled));
        shop_health.setBounds(750, 175, 150, 150);

        JLabel healthCost1 = new JLabel("Cost per upgrade:");
        healthCost1.setForeground(new Color(239, 191, 4));
        healthCost1.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        healthCost1.setBounds(730, 90, 400, 30);

        JLabel healthCost2 = new JLabel("100 Gold");
        healthCost2.setForeground(new Color(239, 191, 4));
        healthCost2.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        healthCost2.setBounds(780, 120, 400, 30);

        healthText = new JLabel("Health Increase: " + totalHealthUpgrade + "/2");
        healthText.setForeground(Color.WHITE);
        healthText.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        healthText.setBounds(715, 355, 250, 30);

        healthUpgrade.addActionListener(e -> {
            if (totalHealthUpgrade < 2 && playerGold >= 100) {
                totalHealthUpgrade++;
                playerGold -= 100;
                saveUpgrade(SaveManager.DataType.TOTALHPUPGRADES, totalHealthUpgrade);
                updateUIShop();
            }
        });

        // back button
        Image scaled_backbutton = originalIcon.getImage().getScaledInstance(200, 100, Image.SCALE_SMOOTH);
        JButton back = new JButton(new ImageIcon(scaled_backbutton));
        back.setBounds(50, 450, 200, 100);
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

        back.addActionListener(e -> screenMan.goBack());

        // Add everything to panel
        this.add(back);
        this.add(backText1);
        this.add(backText2);
        this.add(timerUpgrade);
        this.add(shop_timer);
        this.add(timerText);
        this.add(timerCost1);
        this.add(timerCost2);
        this.add(luckUpgrade);
        this.add(shop_luck);
        this.add(luckText);
        this.add(luckCost1);
        this.add(luckCost2);
        this.add(healthUpgrade);
        this.add(shop_health);
        this.add(healthText);
        this.add(healthCost1);
        this.add(healthCost2);

        this.setComponentZOrder(backText1, 0);
        this.setComponentZOrder(backText2, 0);
        this.setComponentZOrder(shop_timer, 0);
        this.setComponentZOrder(shop_luck, 0);
        this.setComponentZOrder(shop_health, 0);

    } 

    /**
     * Load the players data from the save manager into variables then sync the account
     */
    private void loadPlayerData() {
        try {
            playerGold = saveManager.getAssociatedData(SaveManager.DataType.COINS);
            totalTimerUpgrade = saveManager.getAssociatedData(SaveManager.DataType.TOTALTIMEUPGRADES);
            totalLuckUpgrade = saveManager.getAssociatedData(SaveManager.DataType.LUCKUPGRADE);
            totalHealthUpgrade = saveManager.getAssociatedData(SaveManager.DataType.TOTALHPUPGRADES);

            syncCurrentAccount();
        } catch (Exception e) {
            e.printStackTrace();
            playerGold = 0;
            totalTimerUpgrade = 0;
            totalLuckUpgrade = 0;
            totalHealthUpgrade = 0;
        }
    }

    /**
     * Saves the upgrade to file, then syncs the current account to match the upgrades the user has
     * 
     * @param type
     * @param newValue
     */
    private void saveUpgrade(SaveManager.DataType type, int newValue) {
        try {
            saveManager.updateUserData(
                new SaveManager.DataType[] { type, SaveManager.DataType.COINS }, // save both the upgrade type and the coins
                new int[] { newValue, playerGold } // the new upgrade value (either 1,2) and the gold
            );

            syncCurrentAccount(); // sync account 
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Updates the shops UI to match the curent values
     */
    private void updateUIShop() {
        if (goldText != null) goldText.setText("Gold: " + playerGold);
        if (timerText != null) timerText.setText("Timer Increase: " + totalTimerUpgrade + "/2");
        if (luckText != null) luckText.setText("Luck Increase: " + totalLuckUpgrade + "/2");
        if (healthText != null) healthText.setText("Health Increase: " + totalHealthUpgrade + "/2");
    }

    /**
     * Syncs the current accounts coins, and upgrades to what they are supposed to be
     * 
     * @see Shop()
     */
    private void syncCurrentAccount() {
        Account current = accountManager.getCurrentAccount();
        if (current != null) {
            current.setCoins(playerGold);
            current.setTimeUpgrades(totalTimerUpgrade);
            current.setLuckUpg(totalLuckUpgrade);
            current.setHPUpgrades(totalHealthUpgrade);
        }
    }
}