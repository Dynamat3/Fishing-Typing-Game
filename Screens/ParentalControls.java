package Screens;

import javax.swing.JPanel;

import AccountDetails.Account;
import AccountDetails.AccountManager;

/**
 * @author Matt and Roman
 * 
 * This is the logical layer for the parental control screen 
 */
public class ParentalControls extends JPanel
{

    // private String password;
    private AccountManager accountManager;
    private ScreenManager screenMan;

    /**
     * Constructor for the parental controls, it just creates a new account manager
     */
    public ParentalControls() {
        // this.password = password;
        this.accountManager = new AccountManager();
    }

    /**
     * Toggle parental controls is unused but it would be to toggle parental controls on accounts but we decided to use a password instead
     * 
     * @param account the account that wouldve become a parent
     * @return if they are a parent or not
     */
    public boolean toggleParentalControl(Account account){
        boolean newState = !account.isParent();
        account.setIsParent(newState);
        //accountManager.updateAccount(account); // updates the account with the new parental control state
        return newState;
    }

    /**
     * Useless function to load stats but it just prints from the account we ended up switching to something else
     * 
     * @param account the account we load stats from
     */
    public void loadStats(Account account){
        System.out.println("Stats for: " + account.getUsername());
        System.out.println("Coins: " + account.getCoins());
        System.out.println("Highest Level Reached: " + account.getHighestLevelReached());
        System.out.println("High Scores: " + account.getAllTimeHS());
        System.out.println("Play Limit: " + account.getPlayLimit() + " minutes");
        // add print for levelHighScores once getter is implemented
    }

    // public boolean setPlayLimit(String username, int minutes) {
    //     Account account = findAccount(username);
    //     if (account == null) return false;

    //     account.setPlayLimit(minutes);
    //     accountManager.saveAccountData(account);
    //     return true;
    // }

    // public void resetStatistics(Account account){
    //     // // Need to implement this once Account has resetStats method or setter for levelReached, coins, etc.
    //     // account.setHighestLevelReached(0);
    //     // account.removeCoins(account.getCoins()); // sets coins to 0
    //     // accountManager.updateAccount(account); // updates the account with the reset stats
    //     account.resetStats();
    //     //accountManager.updateAccount(account);
    //     System.out.println("Statistics reset for: " + account.getUsername());
    // }

    /**
     * Reset the scoreboard, used to set all the all time highscore to 0 for the selected account
     * 
     * @param account account to be reset
     */
    public void resetScoreboard(Account account){
        account.setAllTimeHS(0);
        accountManager.saveAccountData(account);
        //accountManager.updateAccount(account);
        System.out.println("Scoreboard reset for: " + account.getUsername());
    }

    /**
     * Create an account from a username and password by calling account managers create account 
     * 
     * @param userName the username of the user
     * @param password the users wanted password
     */
    public void createAccount(String userName, String password){
        accountManager.createAccount(userName, password);   
    }

    /**
     * Reset password calls the reset password function from account manager for the parental control screen
     * 
     * @param username the username for the player
     * @param newPassword their new password
     * @return true if the password changed otherwise false
     */
    public boolean resetPassword(String username, String newPassword) {
        Account account = findAccount(username);
        if(account == null) { return false; }

        accountManager.resetPassword(username, newPassword);
        return true;
    }

    /**
     * Find an account based on the username, returns the account
     * 
     * @param username username tied to the account
     * @return the account
     */
    public Account findAccount(String username) {
        return accountManager.loadAccount(username);
    }

    /**
     * Reset an account to the base stats by calling the reset stats in account
     * 
     * @param username username for the account to be reset
     * @return true if it reset otherwise false
     */
    public boolean resetAccount(String username) {
        Account account = findAccount(username);
        if (account == null) return false;

        account.resetStats();
        accountManager.saveAccountData(account); // reset then save
        return true;
    }

    /**
     * Reset usernames accounts words per minute to 0
     * 
     * @param username the username for the account to be reset
     * @return true if reset works false if account is null
     */
    public boolean resetWPM(String username) {
        Account account = findAccount(username); // find the account and check if its valid
        if (account == null) return false;

        account.setAverageWPM(0); // set the average and peak wpm
        account.setPeakWPM(0);
        accountManager.saveAccountData(account); // save the account data
        return true;
    }

    /**
     * Reset all the scores to 0
     * 
     * @param username username for the account to be reset
     * @return false if the account doesnt exist, otherwise true when stats are reset
     */
    public boolean resetAllScores(String username) {
        Account account = findAccount(username);
        if (account == null) return false; // check if account is valid

        account.setAllTimeHS(0); // reset all the level scores
        account.setLvl1HS(0);
        account.setLvl2HS(0);
        account.setLvl3HS(0);
        account.setInfiniteHS(0);

        accountManager.saveAccountData(account); // save the data
        return true;
    } 

    /**
     * view the player with the entered usernames progress, it just prints out the progress into terminal this wasnt used
     * 
     * @param username the username of the user
     * @return true once done, false if account wasnt found
     */
    public boolean viewPlayerProgress(String username) {
        Account account = accountManager.loadAccount(username);
        if(account == null) { return false; }

        // Need to implement this once Account has getters for levelReached, coins, levelHighScores
        System.out.println("Player Progress for: " + account.getUsername());
        System.out.println("Highest Level Reached: " + account.getHighestLevelReached());
        System.out.println("Coins: " + account.getCoins());
        System.out.println("Average WPM: " + account.getAverageWPM());
        System.out.println("Peak WPM: " + account.getPeakWPM());
        System.out.println("Accuracy: " + account.getAccuracy());
        System.out.println("Total Errors: " + account.getTotalErrors());
        System.out.println("Words Typed: " + account.getWordsTyped());
        System.out.println("All Time High Score: " + account.getAllTimeHS());
        System.out.println("Level 1 HS: " + account.getLvl1HS());
        System.out.println("Level 2 HS: " + account.getLvl2HS());
        System.out.println("Level 3 HS: " + account.getLvl3HS());
        System.out.println("Infinite HS: " + account.getInfHS());


        return true;

    }
}