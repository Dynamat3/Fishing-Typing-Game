package Screens;
import AccountDetails.AccountManager;
import java.awt.*;
import javax.swing.*;
/**
 * @author Adam Nasman, Brayden Nykamp
 */
public class SignInScreen extends JPanel
{
    public SignInScreen(ScreenManager screenMan, AccountManager accountMan)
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

        JPanel loginCard = new JPanel(null);
        loginCard.setBounds(300, 80, 400, 420);
        loginCard.setBackground(panelBg);
        loginCard.setBorder(BorderFactory.createLineBorder(fieldBorder, 1));

        // sign in title
        JLabel signInTitle = new JLabel("Sign In");
        signInTitle.setBounds(20, 20, 360, 28);
        signInTitle.setForeground(textPrimary);
        signInTitle.setFont(new Font(Font.MONOSPACED, Font.BOLD, 18));
        loginCard.add(signInTitle);

        JSeparator titleSep = new JSeparator();
        titleSep.setBounds(20, 50, 360, 2);
        titleSep.setForeground(accent);
        titleSep.setBackground(accent);
        loginCard.add(titleSep);

        // Username title
        JLabel userTitle = new JLabel("User Name:");
        userTitle.setBounds(40, 65, 200, 20);
        userTitle.setForeground(textMuted);
        userTitle.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 15));
        loginCard.add(userTitle);

        JTextField userBox = new JTextField();
        userBox.setBounds(40, 87, 320, 34);
        userBox.setBackground(fieldBg);
        userBox.setForeground(textPrimary);
        userBox.setCaretColor(textPrimary);
        userBox.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(fieldBorder, 1), BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        userBox.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        loginCard.add(userBox);

        // Password
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(40, 135, 200, 20);
        passLabel.setForeground(textMuted);
        passLabel.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        loginCard.add(passLabel);

        JPasswordField passBox = new JPasswordField();
        passBox.setBounds(40, 157, 320, 34);
        passBox.setBackground(fieldBg);
        passBox.setForeground(textPrimary);
        passBox.setCaretColor(textPrimary);
        passBox.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(fieldBorder, 1), BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        passBox.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        loginCard.add(passBox);

        // Error message for login (hidden until needed)
        JLabel loginError = new JLabel("", SwingConstants.CENTER);
        loginError.setBounds(20, 200, 360, 20);
        loginError.setForeground(new Color(220, 60, 60));
        loginError.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        loginCard.add(loginError);

        // Sign in button
        JButton signInBtn = craftButton("SIGN IN");
        signInBtn.setBounds(115, 215, 170, 80);
        loginCard.add(signInBtn);

        // Forgot Password button
        JButton forgotBtn = new JButton("Forgot Password?");
        forgotBtn.setBounds(120, 295, 160, 20);
        forgotBtn.setBorderPainted(false);
        forgotBtn.setContentAreaFilled(false);
        forgotBtn.setForeground(accent);
        forgotBtn.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        forgotBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        loginCard.add(forgotBtn);

        forgotBtn.addActionListener(e -> { //message for when user forgot password
            JOptionPane.showMessageDialog(
                this,  "Contact a Parent / Administrator to reset password", "Forgot Password",
                JOptionPane.INFORMATION_MESSAGE
            ); 
        });

        // Divider line
        JSeparator divider = new JSeparator();
        divider.setBounds(20, 320, 360, 2);
        divider.setForeground(fieldBorder);
        divider.setBackground(fieldBorder);
        loginCard.add(divider);

        // Create New Account label
        JLabel createAccLabel = new JLabel("Create New Account", SwingConstants.CENTER);
        createAccLabel.setBounds(20, 330, 360, 20);
        createAccLabel.setForeground(textMuted);
        createAccLabel.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        loginCard.add(createAccLabel);

        // sign up button
        JButton signUpBtn = craftSignUp("SIGN UP");
        signUpBtn.setBounds(40, 358, 320, 44);
        loginCard.add(signUpBtn);
        this.add(loginCard);

        // Sign in Action Listener
        signInBtn.addActionListener(e -> {
            String userName = userBox.getText().trim();
            String password = new String(passBox.getPassword());

            if (userName.isEmpty() || password.isEmpty()) {
                loginError.setText("Please enter your username and password.");
                return;
            }
            if (!accountMan.accountExists(userName)) {
                // Account doesn't exist, then tell them to sign up
                loginError.setText("No account found. Please press SIGN UP.");
                return;
            }
            if (accountMan.login(userName, password)) {
                /** HERE IS WHERE WE TRANSITION TO MENU SCREEN WOOOOOO
                * This is the line that moves the user from the login screen
                * to the MENU screen page after logging in.
                * 
                * sadly it doesn't look as clean as the other ways to do it 
                * but this is the only way I could figure it out
                */  

                loginError.setText("");
                userBox.setText("");
                passBox.setText("");
                
                // Close current window
                //SwingUtilities.getWindowAncestor(this).dispose();

                // Launch menu Screen
                screenMan.screenSwap(ScreenManager.ScreenType.MENUSCREEN);
            } else {
                loginError.setText("Incorrect password. Please try again.");
            }
        });

        // go to sign up page
        signUpBtn.addActionListener(e -> {
            loginError.setText("");
            userBox.setText("");
            passBox.setText("");
            screenMan.screenSwap(ScreenManager.ScreenType.SIGNUPSCREEN);
        });

        for (JButton btn : new JButton[]{signInBtn, signUpBtn}) {
            btn.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent e) { btn.setBackground(accentHover); }
                public void mouseExited (java.awt.event.MouseEvent e) { btn.setBackground(accent);      }
        });
        }
    }

    /**
     * image background
     */
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        ImageIcon bg = new ImageIcon("Fishing_game_assets/mainmenubackground.png");
        g.drawImage(bg.getImage(), 0, 0, getWidth(), getHeight(), this);
    }

    /**
     * copied button helper from settings
     * @param text
     * @return
     */
    private JButton craftButton(String text) {
        ImageIcon originalIcon = new ImageIcon("Fishing Game/Assets/Level_menu_assets/level_buttons.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(200, 70, Image.SCALE_SMOOTH); //minor adjustment to height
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
     * minor adjustment to craftButton for sign up button fix
     * @param text
     * @return
     */
    private JButton craftSignUp(String text) {
        ImageIcon originalIcon = new ImageIcon("Fishing Game/Assets/Level_menu_assets/level_buttons.png");
        Image scaledImage = originalIcon.getImage().getScaledInstance(360, 45, Image.SCALE_SMOOTH); //minor adjustment to height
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
