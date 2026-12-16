package Screens;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Properties;
import javax.sound.sampled.*;
import javax.swing.*;

/**
 * Class containing all the required tools for the settings screen
 * @author Adam
 */
public class SettingsScreen extends JPanel {
    // colours
    private static final Color background = new Color(18, 22, 30);
    private static final Color panelBG = new Color(28, 34, 46);
    private static final Color white = Color.WHITE;
    private static final Color mutedText = new Color(160, 170, 190);
    private static final Color borderCol = new Color(60, 70, 90);
    private static final String settingsFile = "settings.properties";

    // card dimentions
    private static final int cardWidth = 560;
    private static final int cardHeight = 350;
    private static final int btnWidth = 200;
    private static final int btnHeight = 100;

    private int masterVolume = 70;
    private int sfxVolume = 70;

    // for window resize
    private ScreenManager screenMan;

    private JLabel title;
    private JPanel card;
    private JButton backBtn;
    private JButton menuBtn;

    /**
     * constructor containing how the screen will look to the user
     * @param screenMan
     */
    public SettingsScreen(ScreenManager screenMan) {
        {
            this.screenMan = screenMan;

            
            this.setLayout(null);
            this.setBackground(background);

            loadSettings();

            // title
            ImageIcon bannerIcon = new ImageIcon("Fishing Game/Assets/Level_menu_assets/Level_Banner.png");
            Image bannerScaled = bannerIcon.getImage().getScaledInstance(575, 63, Image.SCALE_SMOOTH);
            ImageIcon finalBanner = new ImageIcon(bannerScaled);

            title = new JLabel(finalBanner);
            title.setText("Settings");
            title.setHorizontalTextPosition(JLabel.CENTER);
            title.setVerticalTextPosition(JLabel.CENTER);
            title.setForeground(white);
            title.setFont(new Font(Font.MONOSPACED, Font.BOLD, 32));
            this.add(title);

            // settings card
            card = new JPanel(null);
            card.setBackground(panelBG);
            card.setBorder(BorderFactory.createLineBorder(borderCol, 1));
            this.add(card);

            // Volume section header
            JLabel volSection = new JLabel("Volume");
            volSection.setBounds(20, 18, 200, 24);
            volSection.setForeground(white);
            volSection.setFont(new Font(Font.MONOSPACED, Font.BOLD, 16));
            card.add(volSection);

            JSeparator sep1 = new JSeparator();
            sep1.setBounds(20, 44, cardWidth - 40, 2);
            sep1.setForeground(borderCol);
            sep1.setBackground(borderCol);
            card.add(sep1);

            JLabel musicLabel = new JLabel("Game Music Volume");
            musicLabel.setBounds(20, 56, 220, 22);
            musicLabel.setForeground(mutedText);
            musicLabel.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
            card.add(musicLabel);

            // volume
            int barWidth = 460;
            int barHeight = 70;
            int barX = (cardWidth - barWidth) / 2;
            int barY = 78;

            JLabel volDisplay = new JLabel(masterVolume + "%", SwingConstants.CENTER);
            volDisplay.setBounds(barX + barWidth + 10, barY + 20, 45, 24);
            volDisplay.setForeground(white);
            volDisplay.setFont(new Font(Font.MONOSPACED, Font.BOLD, 14));
            card.add(volDisplay);

            FishVolumeBar fishBar = new FishVolumeBar(
                    "Fishing Game/settingsAssets/soundBar1.png", // it looks ugly with the actual soundbar PNG so having
                                                                 // a non-existant png somehow is better
                    "Fishing Game/settingsAssets/Common4.png", // fish dragging
                    masterVolume);
            fishBar.setBounds(barX, barY, barWidth, barHeight);
            fishBar.addChangeListener(newVolume -> {
                masterVolume = newVolume;
                volDisplay.setText(masterVolume + "%");
                AudioController.setVolume(masterVolume / 100f);
                saveSettings();
            });
            card.add(fishBar);

            // sound effect bar (sfx)
            JLabel sfxLabel = new JLabel("SFX Volume");
            sfxLabel.setBounds(20, 148, 220, 22);
            sfxLabel.setForeground(mutedText);
            sfxLabel.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
            card.add(sfxLabel);

            JLabel sfxDisplay = new JLabel(sfxVolume + "%", SwingConstants.CENTER);
            sfxDisplay.setBounds(barX + barWidth + 10, 188, 45, 24);
            sfxDisplay.setForeground(white);
            sfxDisplay.setFont(new Font(Font.MONOSPACED, Font.BOLD, 14));
            card.add(sfxDisplay);

            FishVolumeBar sfxBar = new FishVolumeBar(
                    "Fishing Game/settingsAssets/soundBar1.png",
                    "Fishing Game/settingsAssets/Common4.png", sfxVolume);
            sfxBar.setBounds(barX, 170, barWidth, barHeight);
            sfxBar.addChangeListener(v -> {
                sfxVolume = v;
                sfxDisplay.setText(v + "%");
                sfxController.setVolume(v / 100f);
                saveSettings();
            });
            card.add(sfxBar);

        //master volume bar
        JLabel masterLabel = new JLabel("Master Volume");
        masterLabel.setBounds(20, 240, 220, 22);
        masterLabel.setForeground(mutedText);
        masterLabel.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        card.add(masterLabel);

        int masterBarY = 262;

        JLabel masterDisplay = new JLabel(masterVolume + "%", SwingConstants.CENTER);
        masterDisplay.setBounds(barX + barWidth + 10, masterBarY + 18, 45, 24);
        masterDisplay.setForeground(white);
        masterDisplay.setFont(new Font(Font.MONOSPACED, Font.BOLD, 14));
        card.add(masterDisplay);

        FishVolumeBar masterBar = new FishVolumeBar(
                "Fishing Game/settingsAssets/soundBar1.png",
                "Fishing Game/settingsAssets/Common4.png",
                masterVolume);
        masterBar.setBounds(barX, masterBarY, barWidth, barHeight);
        masterBar.addChangeListener(v -> {
            masterVolume = v;
            masterDisplay.setText(v + "%");
            AudioController.setVolume(v / 100f);
            sfxController.setVolume(v / 100f);
            saveSettings();
        });
        card.add(masterBar);


            // the back / return buttons
            backBtn = craftButton("Back");
            backBtn.setFont(new Font(Font.MONOSPACED, Font.BOLD, 16));
            backBtn.addActionListener(e -> {
                //screenMan.setSize(1000, 640);
                System.out.println("test");
                screenMan.goBack();
            });
            this.add(backBtn);

            menuBtn = craftButton("Exit to Main Menu");
            menuBtn.addActionListener(e -> {
                //screenMan.setSize(1000, 640);
                screenMan.screenSwap(ScreenManager.ScreenType.MENUSCREEN);
            });
            this.add(menuBtn);

            // recentre when window changes size
            this.addComponentListener(new ComponentAdapter() {
                @Override
                public void componentResized(ComponentEvent e) {
                    int newW = getWidth();
                    int newH = getHeight();
                    reflow(newW, newH);
                }
            });

        }
    }

    /**
     * reposition the title, card, and buttons to stay centered
     * 
     * @param W
     * @param H
     */
    private void reflow(int W, int H) {
        int cardX = (W - cardWidth) / 2;
        int cardY = (H - cardHeight) / 2;
        int titleY = cardY - 60;
        int btnY = H - 100;

        this.setBounds(0, 0, W, H);
        title.setBounds(0, titleY, W, 45);
        card.setBounds(cardX, cardY, cardWidth, cardHeight);
        backBtn.setBounds(cardX, btnY, btnWidth, btnHeight);
        menuBtn.setBounds(cardX + cardWidth - btnWidth, btnY, btnWidth, btnHeight);

        this.revalidate();
        this.repaint();
    }

    /**
     * button helper method for how the button will look + button size
     * @param text
     * @return
     */
    private JButton craftButton(String text) {
        ImageIcon originalIcon = new ImageIcon("Fishing Game/Assets/Level_menu_assets/level_buttons.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(200, 100, Image.SCALE_SMOOTH);
        ImageIcon buttonIcon = new ImageIcon(scaledImage);

        JButton btn = new JButton(buttonIcon);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setText(text);
        btn.setHorizontalTextPosition(JButton.CENTER);
        btn.setVerticalTextPosition(JButton.CENTER);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font(Font.MONOSPACED, Font.BOLD, 11));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    /**
     * saves volume settings
     */
    private void saveSettings() {

        Properties props = new Properties();
        props.setProperty("masterVolume", String.valueOf(masterVolume));
        props.setProperty("sfxVolume", String.valueOf(sfxVolume));
        try (FileOutputStream out = new FileOutputStream(settingsFile)) {
            props.store(out, "Moby Dictations Settings");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    /**
     * loads volume settings
     */
    private void loadSettings() {

        Properties props = new Properties();
        try (FileInputStream in = new FileInputStream(settingsFile)) {
            props.load(in);
            masterVolume = Integer.parseInt(props.getProperty("masterVolume", "50"));
            sfxVolume = Integer.parseInt(props.getProperty("sfxVolume", "50"));
        } catch (IOException e) {
        }
    }

    /**
     * volume listener
     */
    public interface VolumeChangeListener {
        void onVolumeChanged(int newVolume);
    }

    /**
     * class for the volume bars
     * @author Adam
     */
    public static class FishVolumeBar extends JPanel {
        private static final int leftPad = 28;
        private static final int rightPad = 28;
        private static final int fishWidth = 58;
        private static final int fishHeight = 58;
        private static final Color fillGreem = new Color(50, 200, 60, 160);
        private static final Color fillBright = new Color(120, 255, 80, 100);

        private final Image trackImage;
        private final Image fishImage;
        private int value;
        private VolumeChangeListener listener;

        /**
         * drag fish for bar
         * 
         * @param trackPath
         * @param fishPath
         * @param initialValue
         */
        public FishVolumeBar(String trackPath, String fishPath, int initialValue) {
            this.value = clamp(initialValue);
            this.setOpaque(false);
            this.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

            ImageIcon ti = new ImageIcon(trackPath);
            trackImage = ti.getIconWidth() > 0 ? ti.getImage() : null;

            ImageIcon fi = new ImageIcon(fishPath);
            fishImage = fi.getIconWidth() > 0 ? fi.getImage() : null;

            MouseAdapter ma = new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    updateFromMouse(e.getX());
                }

                @Override
                public void mouseDragged(MouseEvent e) {
                    updateFromMouse(e.getX());
                }
            };
            addMouseListener(ma);
            addMouseMotionListener(ma);
        }

        /**
         * 
         * @param l
         */
        public void addChangeListener(VolumeChangeListener l) {
            this.listener = l;
        }

        /**
         * 
         * @return value
         */
        public int getValue() {
            return value;
        }

        /**
         * sets value of volume to where fish is
         * @param v
         */
        public void setValue(int v) {
            value = clamp(v);
            repaint();
        }

        /**
         * follow mouse
         * 
         * @param mouseX
         */
        private void updateFromMouse(int mouseX) {

            int trackWidth = getWidth() - leftPad - rightPad;
            if (trackWidth <= 0)
                return;
            int newValue = clamp((int) Math.round((mouseX - leftPad) * 100.0 / trackWidth));
            if (newValue != value) {
                value = newValue;
                repaint();
                if (listener != null)
                    listener.onVolumeChanged(value);
            }
        }

        /**
         * background image
         */
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int W = getWidth(), H = getHeight(); // width and height

            if (trackImage != null)
                g2.drawImage(trackImage, 0, 0, W, H, this);
            else {
                g2.setColor(new Color(80, 50, 30));
                g2.fillRoundRect(0, H / 4, W, H / 2, 20, 20);
            }

            int trackLeft = leftPad;
            int trackWidth = W - leftPad - rightPad;
            int fillRight = trackLeft + (int) (trackWidth * value / 100.0);
            int fillTop = (int) (H * 0.30);
            int fillH = (int) (H * 0.42);

            g2.setColor(fillGreem);
            g2.fillRoundRect(trackLeft, fillTop, fillRight - trackLeft, fillH, 8, 8);
            g2.setColor(fillBright);
            g2.fillRoundRect(trackLeft, fillTop, fillRight - trackLeft, fillH / 3, 8, 8);

            int fishX = fillRight - fishWidth / 2;
            int fishY = (H - fishHeight) / 2;

            if (fishImage != null)
                g2.drawImage(fishImage, fishX, fishY, fishWidth, fishHeight, this);
            else {
                g2.setColor(new Color(255, 200, 0));
                g2.fillOval(fishX, fishY, fishWidth, fishHeight);
                g2.setColor(new Color(180, 130, 0));
                g2.setStroke(new BasicStroke(2f));
                g2.drawOval(fishX, fishY, fishWidth, fishHeight);
            }
            g2.dispose();
        }

        private static int clamp(int v) {
            return Math.max(0, Math.min(100, v));
        }
    }

    /**
     * control audio. loop the music
     */
    public static class AudioController {
        private static Clip clip = null;
        private static FloatControl volCtrl = null;

        /**
         * load audio file
         * 
         * @param filePath
         */
        public static void load(String filePath) {
            try {
                if (clip != null && clip.isRunning())
                    clip.stop();
                AudioInputStream ais = AudioSystem.getAudioInputStream(new File(filePath));
                clip = AudioSystem.getClip();
                clip.open(ais);
                if (clip.isControlSupported(FloatControl.Type.MASTER_GAIN))
                    volCtrl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
            } catch (Exception e) {
                System.err.println("AudioController: could not load " + filePath);
                e.printStackTrace();
            }
        }

        /**
         * play audio
         */
        public static void play() {
            if (clip != null)
                clip.setFramePosition(0);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        }

        /**
         * stop audio
         */
        public static void stop() {
            if (clip != null && clip.isRunning())
                clip.stop();
        }

        /**
         * set volume based on where the fish is on the bar
         * 
         * @param level
         */
        public static void setVolume(float level) {
            if (volCtrl == null)
                return;
            float min = volCtrl.getMinimum();
            float max = volCtrl.getMaximum();
            float dB;
            if (level == 0f)
                dB = min;
            else
                dB = (float) (Math.log10(level) * 50.0);
            volCtrl.setValue(Math.max(min, Math.min(max, dB)));
        }
    }

    /**
     * class for sound effects
     * @author Adam
     */
    public static class sfxController {
        private static Clip clip;
        private static FloatControl volume;

        /**
         * load audio file
         */
        public static void load(String filePath) {
            try {
                AudioInputStream ais = AudioSystem.getAudioInputStream(new File(filePath));
                clip = AudioSystem.getClip();
                clip.open(ais);
                if (clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
                    volume = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
                }
            } catch (Exception e) {
                System.err.println("soundEffectController: couldn't load " + filePath);
                e.printStackTrace();
            }
        }

        /**
         * call when a fish is caught
         */
        public static void whenCaught() {
            if (clip == null)
                return;
            clip.stop();
            float start = clip.getFormat().getFrameRate();
            int starter = (int)(start * 0.4f);
            clip.setFramePosition(starter); // this makes it so the video starts at 0.4 seconds
            clip.start();
        }

        /**
         * sets volume for sfx
         * @param level
         */
        public static void setVolume(float level) {
            if (volume == null)
                return;
            float min = volume.getMinimum();
            float max = volume.getMaximum();
            float dB;
            if (level == 0f)
                dB = min;
            else
                dB = (float) (Math.log10(level) * 50.0);
            volume.setValue(Math.max(min, Math.min(max, dB)));
        }

    }

    // main to run and test

    /**
     * background image
     */
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        ImageIcon bg = new ImageIcon("Fishing_game_assets/mainmenubackground.png");
        g.drawImage(bg.getImage(), 0, 0, getWidth(), getHeight(), this);

    }
}
