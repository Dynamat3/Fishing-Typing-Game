package AccountDetails;


/** 
 * Account.java contains any methods, getters, and setters that relate to a user's account
 * @author Adam, Brayden
 */

public class Account{
    
    private String username, password;
    private boolean isParent;
    private int levelReached, coins;
    private int playLimit;
    private int avgWPM, peakWPM, accuracy, totalErrors, allTimeHighscore, wordsTyped, timeUpg, hpUpg, lvl1HS, lvl2HS, lvl3HS, infHS, luckUpg;
    
    // private ArrayList<Upgrade> upgradesOwned;
    // private Stats stats;

    /**
     * 
     * @param username
     * @param password
     * @param isParent
     */
    public Account(String username, String password, boolean isParent) {
        this.username = username;
        this.password = password;
        this.isParent = isParent;
        this.playLimit = 0;    // 0 means no limit
        //you'll need to edit this when time comes. this is just constructor tho

    }

    //getters and setters

    /**
     * 
     * @return username
     */
    public String getUsername() {
        return username;
    }

    /**
     * 
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * 
     * @return coins
     */
    public int getCoins(){
        return coins;
    }

    /**
     * 
     * @return accuracy
     */
    public int getAccuracy() {
        return accuracy;
    }

    /**
     * 
     * @return Peak words per minute
     */
    public int getPeakWPM() {
        return peakWPM;
    }

    /**
     * 
     * @return average words per min
     */
    public int getAverageWPM() {
        return avgWPM;
    }

    /**
     * 
     * @return total errors
     */
    public int getTotalErrors() {
        return totalErrors;
    }

    /**
     * 
     * @return all time highscore
     */
    public int getAllTimeHS() {
        return allTimeHighscore;
    }

    /**
     * 
     * @return words typed
     */
    public int getWordsTyped() {
        return wordsTyped;
    }

    /**
     * 
     * @return time upgrades
     */
    public int getTimeUpgrades() {
        return timeUpg;
    }

    /**
     * 
     * @return hp upgrade
     */
    public int getHPUpgrades() {
        return hpUpg;
    }

    public int getLuckUpgrades() {
        return luckUpg;
    }

    /**
     * 
     * @return lvl 1 highscore
     */
    public int getLvl1HS() {
        return lvl1HS;
    }

    /**
     * 
     * @return lvl 2 highscore
     */
    public int getLvl2HS() {
        return lvl2HS;
    }

    /**
     * 
     * @return lvl 3 highscore
     */
    public int getLvl3HS() {
        return lvl3HS;
    }

    /**
     * 
     * @return infinite highscore
     */
    public int getInfHS() {
        return infHS;
    }

    /**
     * 
     * @return level reached
     */
    public int getHighestLevelReached(){
        return levelReached;
    }

    /**
     * 
     * @param newPassword
     */
    public void setPassword(String newPassword) {
        this.password = newPassword;
    }

    /**
     * 
     * @param level
     */
    public void setHighestLevelReached(int level){
        this.levelReached = level;
    }

    /**
     * 
     * @param newCoins
     */
    public void setCoins(int newCoins) {
        this.coins = newCoins;
    }

    /**
     * 
     * @param newAccuracy
     */
    public void setAccuracy(int newAccuracy) {
        this.accuracy = newAccuracy;
    }

    /**
     * 
     * @param newAvgWPM
     */
    public void setAverageWPM(int newAvgWPM) {
        this.avgWPM = newAvgWPM;
    }

    /**
     * 
     * @param newPeakWPM
     */
    public void setPeakWPM(int newPeakWPM) {
        this.peakWPM = newPeakWPM;
    }

    /**
     * 
     * @param newTotalErrors
     */
    public void setTotalErrors(int newTotalErrors) {
        this.totalErrors = newTotalErrors;
    }

    /**
     * 
     * @param newAllTimeHighscore
     */
    public void setAllTimeHS(int newAllTimeHighscore) {
        this.allTimeHighscore = newAllTimeHighscore;
    }

    /**
     * 
     * @param newWordsTyped
     */
    public void setWordsTyped(int newWordsTyped) {
        this.wordsTyped = newWordsTyped;
    }

    /**
     * 
     * @param newTimeUpg
     */
    public void setTimeUpgrades(int newTimeUpg) {
        this.timeUpg = newTimeUpg;
    }

    /**
     * 
     * @param newHpUpg
     */
    public void setHPUpgrades(int newHpUpg) {
        this.hpUpg = newHpUpg;
    }

    public void setLuckUpgrades(int newLuckUpg) {
        this.luckUpg = newLuckUpg;
    }

    /**
     * 
     * @param newLvl1HS
     */
    public void setLvl1HS(int newLvl1HS) {
        this.lvl1HS = newLvl1HS;
    }

    /**
     * 
     * @param newLvl2HS
     */
    public void setLvl2HS(int newLvl2HS) {
        this.lvl2HS = newLvl2HS;
    }

    /**
     * 
     * @param newLvl3HS
     */
    public void setLvl3HS(int newLvl3HS) {
        this.lvl3HS = newLvl3HS;
    }

    /**
     * 
     * @param newInfHS
     */
    public void setInfiniteHS(int newInfHS) {
        this.infHS = newInfHS;
    }

    /**
     * 
     * @param newLuck
     */
    public void setLuckUpg(int newLuck)
    {
        this.luckUpg = newLuck;
    }

    /**
     * 
     * @param newState
     */
    public void setIsParent(boolean newState){ // added this new method to switch Parental Control on and off and use it in ParentalControlScreen
        this.isParent = newState;
    }

    /**
     * 
     * @return is parent
     */
    public boolean isParent() { // checks if account is a parent account or not
        return isParent;
    }

    // public void addCoins(int addVal){   // adds coins to player's account when they earn coins in the game
    //     this.coins += addVal;
    // }
    // public void removeCoins(int subVal){  // subtracts coins from player's account when they spend or lose coins in the game
    //     this.coins -= subVal;
    // }

    /**
     * 
     * @return playtime
     */
    public int getPlayLimit() {
        return playLimit;
    } 

    /**
     * 
     * @param minutes
     */
    public void setPlayLimit(int minutes){
        this.playLimit = minutes;
    } 

    /**
     *  rest all stats to 0
     */
    public void resetStats(){
        this.levelReached = 0;
        this.coins = 0;
        this.avgWPM = 0;
        this.peakWPM = 0;
        this.accuracy = 0;
        this.totalErrors = 0;
        this.allTimeHighscore = 0;
        this.wordsTyped = 0;
        this.timeUpg = 0;
        this.hpUpg = 0;
        this.lvl1HS = 0;
        this.lvl2HS = 0;
        this.lvl3HS = 0;
        this.infHS = 0;
    }
    
}