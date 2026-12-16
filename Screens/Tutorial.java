package Screens;

import java.awt.*;
import javax.swing.*;

/**
 * 
 * Tutorial screen providing users with game details
 * @author Vlad
 */
public class Tutorial extends JPanel {

    private ScreenManager screenMan;

    public Tutorial(ScreenManager screenMan) {

        this.screenMan = screenMan;

        // changing the size of the button png since it was very small originally

        this.setLayout(null);
        this.setBackground(new Color(53, 34, 34));

        // -------------------------------------------------------------------------------------------------
        // Icons
        ImageIcon originalIcon = new ImageIcon("Fishing Game/Assets/Level_menu_assets/level_buttons.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH);
        ImageIcon buttonIcon = new ImageIcon(scaledImage);

        // -------------------------------------------------------------------------------------------------
        // Banner
        ImageIcon banner = new ImageIcon("Fishing Game/Assets/Level_menu_assets/Level_Banner.png");
        Image banner_Scaled = banner.getImage().getScaledInstance(575, 75, Image.SCALE_SMOOTH);
        ImageIcon final_Banner = new ImageIcon(banner_Scaled);
        JLabel level_Banner = new JLabel(final_Banner);
        level_Banner.setBounds(315, 10, final_Banner.getIconWidth(), final_Banner.getIconHeight());
        level_Banner.setText("Tutorial");
        level_Banner.setHorizontalTextPosition(JButton.CENTER);
        level_Banner.setVerticalTextPosition(JButton.CENTER);
        level_Banner.setForeground(Color.WHITE);
        level_Banner.setFont(new Font(Font.MONOSPACED, Font.BOLD, 50));
        this.add(level_Banner);
        // -------------------------------------------------------------------------------------------------
        //
        ImageIcon tutorialButtonImge = new ImageIcon("Fishing Game/Assets/Level_menu_assets/tutorial1.png");
        Image tutorialButtonImge_Scaled = tutorialButtonImge.getImage().getScaledInstance(200, 150, Image.SCALE_SMOOTH);
        ImageIcon final_tutorialButtonImge = new ImageIcon(tutorialButtonImge_Scaled);
        JLabel tutorialButtonImg = new JLabel(final_tutorialButtonImge);
        tutorialButtonImg.setBounds(370, 125, final_tutorialButtonImge.getIconWidth(),final_tutorialButtonImge.getIconHeight());

        JLabel tutorialText1 = new JLabel("<html>1.Once you click 'Play Game,'<br>you will see the level menu.<br>Beat the previous level to unlock<br>the next!</html>");
        tutorialText1.setForeground(new Color(239, 191, 4));
        tutorialText1.setFont(new Font(Font.MONOSPACED, Font.BOLD, 16));
        tutorialText1.setBounds(25, 75, 500, 200);

        this.add(tutorialButtonImg);
        this.add(tutorialText1);
        this.setComponentZOrder(tutorialButtonImg, 0);

        // -------------------------------------------------------------------------------------------------
        //TUTORIAL TIMER
        ImageIcon tutorialTimerImge = new ImageIcon("Fishing Game/Assets/Level_menu_assets/tutorial2.png");
        Image tutorialTimerImge_Scaled = tutorialTimerImge.getImage().getScaledInstance(150, 75, Image.SCALE_SMOOTH);
        ImageIcon final_tutorialTimerImge = new ImageIcon(tutorialTimerImge_Scaled);
        JLabel tutorialTimerImg = new JLabel(final_tutorialTimerImge);
        tutorialTimerImg.setBounds(25, 300, final_tutorialTimerImge.getIconWidth(),final_tutorialTimerImge.getIconHeight());

        JLabel tutorialText2 = new JLabel("<html>2.Levels 1-3 have a timer,'<br>once your timer reaches 0 seconds you will lose.<br>Misspelling fish names will deduct 5 seconds<br>from your timer!</html>");
        tutorialText2.setForeground(new Color(239, 191, 4));
        tutorialText2.setFont(new Font(Font.MONOSPACED, Font.BOLD, 16));
        tutorialText2.setBounds(215, 235, 500, 200);

        this.add(tutorialTimerImg);
        this.add(tutorialText2);
        this.setComponentZOrder(tutorialTimerImg, 0);

        // -------------------------------------------------------------------------------------------------
        //TUTORIAL FISH POWERUP
        ImageIcon tutorialFish = new ImageIcon("Fishing Game/Assets/Level_menu_assets/tutorial3.png");
        Image tutorialFish_Scaled = tutorialFish.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        ImageIcon final_tutorialFish = new ImageIcon(tutorialFish_Scaled);
        JLabel tutorialFish_power = new JLabel(final_tutorialFish);
        tutorialFish_power.setBounds(500, 400, final_tutorialFish.getIconWidth(),final_tutorialFish.getIconHeight());

        ImageIcon tutorialpower = new ImageIcon("Fishing Game/Assets/Level_menu_assets/tutorial4.png");
        Image tutorialpower_Scaled = tutorialpower.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        ImageIcon final_tutorialpower = new ImageIcon(tutorialpower_Scaled);
        JLabel tutorial_powerup = new JLabel(final_tutorialpower);
        tutorial_powerup.setBounds(500, 515, final_tutorialpower.getIconWidth(),final_tutorialpower.getIconHeight());

        JLabel tutorialText3 = new JLabel("<html>3.When the round starts fish and powerups will spawn,'to claim the fish or powerup you must fully type the word above their heads.<br> There are many powerups with different effects!</html>");
        tutorialText3.setForeground(new Color(239, 191, 4));
        tutorialText3.setFont(new Font(Font.MONOSPACED, Font.BOLD, 16));
        tutorialText3.setBounds(25, 400, 500, 200);


        this.add(tutorialFish_power);
        this.add(tutorial_powerup);
        this.add(tutorialText3);
        this.setComponentZOrder(tutorialFish_power, 0);

        // -------------------------------------------------------------------------------------------------
        //TUTORIAL SHOP
        ImageIcon tutorialGold = new ImageIcon("Fishing Game/Assets/Level_menu_assets/tutorial5.png");
        Image tutorialGold_Scaled = tutorialGold.getImage().getScaledInstance(150, 50, Image.SCALE_SMOOTH);
        ImageIcon final_tutorialgold = new ImageIcon(tutorialGold_Scaled);
        JLabel tut_gold = new JLabel(final_tutorialgold);
        tut_gold.setBounds(625, 100, final_tutorialgold.getIconWidth(),final_tutorialgold.getIconHeight());

        ImageIcon tutorialshop = new ImageIcon("Fishing Game/Assets/Level_menu_assets/tutorial6.png");
        Image tutorialshop_Scaled = tutorialshop.getImage().getScaledInstance(250, 125, Image.SCALE_SMOOTH);
        ImageIcon final_tutorialshop = new ImageIcon(tutorialshop_Scaled);
        JLabel tut_shop = new JLabel(final_tutorialshop);
        tut_shop.setBounds(625, 150, final_tutorialshop.getIconWidth(),final_tutorialshop.getIconHeight());

        JLabel tutorialText4 = new JLabel("<html>4.As you continue to claim fish they will give you gold coins.<br>You can spend your gold in the shop to purchase permanent upgrades!.</html>");
        tutorialText4.setForeground(new Color(239, 191, 4));
        tutorialText4.setFont(new Font(Font.MONOSPACED, Font.BOLD, 16));
        tutorialText4.setBounds(900, 50, 250, 300);


        this.add(tut_gold);
        this.add(tut_shop);
        this.add(tutorialText4);
        this.setComponentZOrder(tut_shop, 0);

        // -------------------------------------------------------------------------------------------------
        //TUTORIAL STATS
        ImageIcon tutorialStats = new ImageIcon("Fishing Game/Assets/Level_menu_assets/tutorial7.png");
        Image tutorialStats_Scaled = tutorialStats.getImage().getScaledInstance(250, 200, Image.SCALE_SMOOTH);
        ImageIcon final_tutorialStats = new ImageIcon(tutorialStats_Scaled);
        JLabel tut_stats = new JLabel(final_tutorialStats);
        tut_stats.setBounds(625, 400, final_tutorialStats.getIconWidth(),final_tutorialStats.getIconHeight());

        

        JLabel tutorialText5 = new JLabel("<html>5.Even if you win or loss levels your stats will be kept track of<br>You can visit the statistics page through the level menu!</html>");
        tutorialText5.setForeground(new Color(239, 191, 4));
        tutorialText5.setFont(new Font(Font.MONOSPACED, Font.BOLD, 16));
        tutorialText5.setBounds(900, 400, 250, 300);


        this.add(tut_stats);
        this.add(tutorialText5);



        // -------------------------------------------------------------------------------------------------

        // BACK BUTTON
        Image scaled_backbutton = originalIcon.getImage().getScaledInstance(200, 100, Image.SCALE_SMOOTH);
        ImageIcon back_icon = new ImageIcon(scaled_backbutton);

        JButton back = new JButton(back_icon);
        back.setBounds(15, 650, back_icon.getIconWidth(), back_icon.getIconHeight());
        back.setBorderPainted(false);
        back.setContentAreaFilled(false);
        back.setFocusPainted(false);

        JLabel backText1 = new JLabel("Back to");
        backText1.setForeground(new Color(239, 191, 4));
        backText1.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        backText1.setBounds(55, 670, 400, 30);

        JLabel backText2 = new JLabel("Main Menu");
        backText2.setForeground(new Color(239, 191, 4));
        backText2.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        backText2.setBounds(55, 700, 400, 30);

        back.addActionListener(e -> {
            screenMan.goBack();

        });
        // for back button
        this.add(back);
        this.add(backText1);
        this.add(backText2);
        this.setComponentZOrder(backText1, 0);
        this.setComponentZOrder(backText2, 0);

        // -------------------------------------------------------------------------------------------------

    }

}
