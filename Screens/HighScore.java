package Screens;
import AccountDetails.Account;
import AccountDetails.AccountManager;
import Saves.SaveManager;
import java.io.*;
import java.util.*;

/**
 * Highscore.java keeps track of each player's highscores
 * @author Roman, Matt
 * 
 */

public class HighScore{
    
    private ArrayList<Integer> highScores;
    private ArrayList<String> playerNames;
    private int currentPlayerScore;
    private int currentPlayerRank;
    private int maxEntries;
    private AccountManager accountManager;
    private Account currentAccount;
    private ScreenManager screenManager;

    /**
     * constructor
     * @param maxEntries
     * @param accountManager
     */
    public HighScore(int maxEntries,AccountManager accountManager){
        this.maxEntries = maxEntries;
        this.accountManager = accountManager;
        // this.screenManager = screenManager;
        this.highScores = new ArrayList<Integer>();
        this.playerNames = new ArrayList<String>();
        this.currentPlayerScore = 0;
        this.currentPlayerRank = 0;
        this.currentAccount = accountManager.getCurrentAccount();
        loadScores();
    }

    /**
     * function to load player scores.
     */
    public void loadScores(){
        highScores.clear();
        playerNames.clear();

        try{
            BufferedReader reader = new BufferedReader(new FileReader("Fishing Game\\AccountDetails\\data.csv"));
                String line;

                while((line = reader.readLine()) != null){
                    String[] parts = line.split(",");
                    if (parts.length > SaveManager.DataType.ALLTIMEHIGHSCORE.getLinePos()){
                        String username = parts[0];
                        int score = Integer.parseInt(parts[SaveManager.DataType.ALLTIMEHIGHSCORE.getLinePos()]);
                        playerNames.add(username);
                        highScores.add(score);
                    }
                    
                }
                reader.close();

                // sort highest to lowest, keeping names matched to scores
                for (int i = 0; i < highScores.size() - 1; i++){
                    for(int j = i+1; j < highScores.size(); j++){
                        if (highScores.get(j) > highScores.get(i)){
                            // swap scores
                            int tempScore = highScores.get(i);
                            highScores.set(i, highScores.get(j));
                            highScores.set(j, tempScore);

                            // swap names to match
                            String tempName = playerNames.get(i);
                            playerNames.set(i, playerNames.get(j));
                            playerNames.set(j, tempName);


                        }
                    }
                }

                while (highScores.size() > maxEntries){
                    highScores.remove(highScores.size() - 1);
                    playerNames.remove(playerNames.size() - 1);
                }

                if (currentAccount != null){
                    for (int i = 0; i < playerNames.size(); i++){
                        if (playerNames.get(i).equals(currentAccount.getUsername())){
                            currentPlayerScore = highScores.get(i);
                            currentPlayerRank = i + 1;
                            break;
                        }
                    }
                }

        }
        catch(Exception e){
            e.printStackTrace();
        }
    }

    /**
     * updates player scores
     * @param userName
     * @param newScore
     */
    public void updateScores(String userName, int newScore){

        try {
            SaveManager sm = new SaveManager(userName);
            int currentScore = sm.getAssociatedData(SaveManager.DataType.ALLTIMEHIGHSCORE);
            if (newScore > currentScore){
                sm.updateUserData(
                    new SaveManager.DataType[]{SaveManager.DataType.ALLTIMEHIGHSCORE}, 
                    new int[]{newScore}
                );
                System.out.println("High score updated for " + userName + ": " + newScore);
            }
            loadScores();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    
//     public void getScore(String userName){
//         try {
//             SaveManager sm = new SaveManager(userName);
//             int score = sm.getAssociatedData(SaveManager.DataType.ALLTIMEHIGHSCORE);
//             System.out.println("Score for " + userName + ": " + score);
//         } catch (Exception e) {
//             e.printStackTrace();
//         }
//     }


//     public void displayLeaderBoard(){
//         System.out.println("=== High Score LeaderBoard ===");
//         for (int i = 0; i < highScores.size(); i++){
//             String marker = ( currentAccount != null && playerNames.get(i).equals(currentAccount.getUsername()) ) ? " <-- You" : "";
//             System.out.println((i + 1) + ". " + playerNames.get(i) + " - " + highScores.get(i) + marker);
//         }

//         if (currentAccount != null){
//             System.out.println("Your rank: " + currentPlayerRank + " | Your score: " + currentPlayerScore);
//         }

//     }


//     public void exit(){
//         if (currentAccount != null){
//             updateScores(currentAccount.getUsername(), currentPlayerScore);

//         }
//         screenManager.goBack();
//     }



// Getters for HighScoreScreen to use

    /**
     * 
     * @return highscores
     */
    public ArrayList<Integer> getHighScores() {
        return highScores;
    }

    /**
     * 
     * @return player names
     */
    public ArrayList<String> getPlayerNames(){
        return playerNames;
    }
    
    /**
     * 
     * @return curr player score
     */
    public int getCurrentPlayerScore(){
        return currentPlayerScore;
    }

    /**
     * 
     * @return curr player rank
     */
    public int getCurrentPlayerRank(){
        return currentPlayerRank;
    }

    /**
     * 
     * @return curr account
     */
    public Account getCurrentAccount(){
        return currentAccount;
    }

}