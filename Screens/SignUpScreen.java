package Screens;
import AccountDetails.AccountManager;
import java.awt.*;
import javax.swing.*;

public class SignUpScreen extends JPanel
{
    public SignUpScreen(ScreenManager screenMan, AccountManager accountMan)
    {
        // Colour palette
        Color bgDark = new Color(18, 22, 30); // outer background
        Color panelBg = new Color(28, 34, 46); // card background
        Color accent = new Color(30, 120, 220); // blue buttons / dividers
        Color accentHover = new Color(50, 150, 255);
        Color textPrimary = Color.WHITE;
        Color textMuted = new Color(160, 170, 190);
        Color fieldBg = new Color(38, 44, 58);
        Color fieldBorder = new Color(60, 70, 90);


        this.setLayout(null);
        this.setBackground(bgDark);

        // Cards
        JPanel signUpCard = new JPanel(null);
        signUpCard.setBounds(300, 100, 400, 360);
        signUpCard.setBackground(panelBg);
        signUpCard.setBorder(BorderFactory.createLineBorder(fieldBorder, 1));

        JLabel signUpTitle = new JLabel("Create Account");
        signUpTitle.setBounds(20, 20, 360, 30);
        signUpTitle.setForeground(textPrimary);
        signUpTitle.setFont(new Font(Font.MONOSPACED, Font.BOLD, 20));
        signUpCard.add(signUpTitle);

        JSeparator signUpSep = new JSeparator();
        signUpSep.setBounds(20, 54, 360, 2);
        signUpSep.setForeground(accent);
        signUpSep.setBackground(accent);
        signUpCard.add(signUpSep);

        // New username box
        JLabel newUserLabel = new JLabel("User Name:");
        newUserLabel.setBounds(40, 70, 200, 20);
        newUserLabel.setForeground(textMuted);
        newUserLabel.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 15));
        signUpCard.add(newUserLabel);

        JTextField newUserBox = new JTextField();
        newUserBox.setBounds(40, 92, 320, 34);
        newUserBox.setBackground(fieldBg);
        newUserBox.setForeground(textPrimary);
        newUserBox.setCaretColor(textPrimary);
        newUserBox.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(fieldBorder, 1), BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        newUserBox.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 15));
        signUpCard.add(newUserBox);

        // New password box
        JLabel newPassLabel = new JLabel("Password:");
        newPassLabel.setBounds(40, 138, 200, 20);
        newPassLabel.setForeground(textMuted);
        newPassLabel.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        signUpCard.add(newPassLabel);

        JPasswordField newPassBox = new JPasswordField();
        newPassBox.setBounds(40, 160, 320, 34);
        newPassBox.setBackground(fieldBg);
        newPassBox.setForeground(textPrimary);
        newPassBox.setCaretColor(textPrimary);
        newPassBox.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(fieldBorder, 1), BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        newPassBox.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 15));
        signUpCard.add(newPassBox);

        // Confirm password box
        JLabel confirmPassLabel = new JLabel("Confirm Password:");
        confirmPassLabel.setBounds(40, 206, 200, 20);
        confirmPassLabel.setForeground(textMuted);
        confirmPassLabel.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 15));
        signUpCard.add(confirmPassLabel);

        JPasswordField confirmPassBox = new JPasswordField();
        confirmPassBox.setBounds(40, 228, 320, 34);
        confirmPassBox.setBackground(fieldBg);
        confirmPassBox.setForeground(textPrimary);
        confirmPassBox.setCaretColor(textPrimary);
        confirmPassBox.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(fieldBorder, 1), BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        confirmPassBox.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 15));
        signUpCard.add(confirmPassBox);

        // If one of the fields is wrong, then signUpError
        JLabel signUpError = new JLabel("", SwingConstants.CENTER);
        signUpError.setBounds(20, 270, 360, 20);
        signUpError.setForeground(new Color(220, 60, 60));
        signUpError.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        signUpCard.add(signUpError);

        // Create account button. yay new account
        JButton createBtn = craftButton("CREATE ACCOUNT");
        createBtn.setBounds(40, 295, 320, 40);
        signUpCard.add(createBtn);
        this.add(signUpCard);

        // Back to Login button/link
        JButton backToLogin = new JButton("<- Back to Sign In");
        backToLogin.setBounds(390, 475, 220, 25);
        backToLogin.setBorderPainted(false);
        backToLogin.setContentAreaFilled(false);
        backToLogin.setForeground(Color.white);
        backToLogin.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        backToLogin.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        this.add(backToLogin);
        

                // Create new account
        createBtn.addActionListener(e -> {
            String newUser = newUserBox.getText().trim();
            String newPass = new String(newPassBox.getPassword());
            String confirmPass = new String(confirmPassBox.getPassword());

            if (newUser.isEmpty() || newPass.isEmpty() || confirmPass.isEmpty()) {
                signUpError.setText("All fields are required.");
                return;
            }
            if (!newPass.equals(confirmPass)) {
                signUpError.setText("Passwords do not match.");
                return;
            }
            if (accountMan.createAccount(newUser, newPass)) {
                signUpError.setForeground(new Color(60, 200, 100));
                signUpError.setText("Account created! Please sign in.");

                Timer timer = new Timer(1500, ev -> { // return to login after the message
                    signUpError.setForeground(new Color(220, 60, 60));
                    signUpError.setText("");
                    screenMan.screenSwap(ScreenManager.ScreenType.SIGNINSCREEN);
                });
                timer.setRepeats(false);
                timer.start();
            } else {
                signUpError.setText("Username already Taken. Try another.");
            }
        });

        // return to login
        backToLogin.addActionListener(e -> screenMan.screenSwap(ScreenManager.ScreenType.SIGNINSCREEN));


        for (JButton btn : new JButton[]{createBtn}) {
            btn.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent e) { btn.setBackground(accentHover); }
                public void mouseExited (java.awt.event.MouseEvent e) { btn.setBackground(accent);      }
            });
        }
    }
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        ImageIcon bg = new ImageIcon("Fishing_game_assets/mainmenubackground.png");
        g.drawImage(bg.getImage(), 0, 0, getWidth(), getHeight(), this);

    }

    private JButton craftButton(String text) {
        ImageIcon originalIcon = new ImageIcon("Fishing Game/Assets/Level_menu_assets/level_buttons.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(415, 40, Image.SCALE_SMOOTH); //minor adjustment to height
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
}
