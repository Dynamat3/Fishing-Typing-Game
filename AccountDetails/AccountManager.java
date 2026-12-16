package AccountDetails;

import Saves.SaveManager;
import java.io.*;
import java.util.ArrayList;

/**
 * this class helps take care of any login / sign ups and manages accounts.
 * @author Adam, Roman
 * 
 */

public class AccountManager {

    private ArrayList<Account> accounts;
    private Account currentAccount;

    private static final String DATA_FILE = "Fishing Game/AccountDetails/data.csv";

    public AccountManager() {
        accounts = loadAccounts(); 
    }

    /**
     * if user doesn't already have an account, this will store/add a new account to file
     * @param userName
     * @param password
     * @return
    */
    public boolean createAccount(String userName, String password) { 
        if(accountExists(userName)) return false;

        try {
            SaveManager saveManager = new SaveManager(userName);
            saveManager.createNewAccount(password);

            Account newAccount = new Account(userName, password, false);
            accounts.add(newAccount);
            return true;
        } catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }


    /**
     * if the account exists, the user will be able to login
     * 
     * @param userName
     * @param password
     * @return
     */
    public boolean login(String userName, String password) {
        for (Account acc : accounts) {
            if (acc.getUsername().equals(userName) && acc.getPassword().equals(password)) {
                currentAccount = acc;
                return true;
            }
        }
        return false;
    }

    /**
     * Logout function which justs sets the current account to null
     */
    public void logout() {
        if (currentAccount != null) {
            saveAccountData(currentAccount);
        }
        currentAccount = null;
    }


    /**
     * if the account exists, it can be deleted/removed
     * @param userName
     * @return 
     */ 
    public boolean deleteAccount(String userName) {
        try {
            SaveManager saveManager = new SaveManager(userName);
            saveManager.deleteAccount();

            for (int i = 0; i < accounts.size(); i++) {
                if (accounts.get(i).getUsername().equals(userName)) {
                    accounts.remove(i);
                    break;
                }
            }

            if(currentAccount != null && currentAccount.getUsername().equals(userName)) {
                currentAccount = null;
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * resets password
     * @param userName
     * @param newPassword
     */
    public void resetPassword(String userName, String newPassword) {
        try {
            SaveManager saveManager = new SaveManager(userName);
            saveManager.updatePassword(newPassword);

            for(Account acc : accounts){
                if(acc.getUsername().equals(userName)) {
                    acc.setPassword(newPassword);
                    break;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    /**
     * checks if the account exists in the list
     * 
     * @param userName
     * @return
     */
    public boolean accountExists(String userName) {
        for (Account acc : accounts) {
            if (acc.getUsername().equals(userName)) return true;
        }
        return false;
    }

    /**
     * 
     * @return currentAccount
     */
    public Account getCurrentAccount() {
        return currentAccount;
    }

   
    /**
     * Finds and returns a specific account from memory using the username
     * @param userName
     * @return null
     */
    public Account loadAccount(String userName) {
        for (Account acc : accounts) {
            if (acc.getUsername().equals(userName)) {
                return acc;
            }
        }
        return null;
    }

    /**
     * <p>
     * problem for when user forgets password.
     * 
     * @param account
     * @param email
     * @return true if user forgot pass
     */

    public boolean forgotPassword(Account account, String email) { 
        if (account != null) return true;
        return false;
    }

    /**
     * small private method to save the accounts into the file.
     * Without this, the accounts would pretty much be deleted when
     * the game is done running.
     */
    // private void saveAccounts() {
    //     try (PrintWriter writer = new PrintWriter(new FileWriter(DATA_FILE))) {
    //         for (Account acc : accounts) { 
    //             writer.println(
    //                 acc.getUsername() + "," +
    //                 acc.getPassword() + "," +
    //                 0 + "," +                         // AVGWPM
    //                 0 + "," +                         // PEAKWPM
    //                 0 + "," +                         // ACCURACY
    //                 0 + "," +                         // ERRORCOUNT
    //                 0 + "," +                         // TIMEPLAYED
    //                 0 + "," +                         // ALLTIMEHIGHSCORE
    //                 0 + "," +                         // WORDSTYPED
    //                 acc.getHighestLevelReached() + "," +
    //                 acc.getCoins() + "," +
    //                 0 + "," +                         // TOTALTIMEUPGRADES
    //                 0 + "," +                         // TOTALHPUPGRADES
    //                 0 + "," +                         // LEVEL1HIGHSCORE
    //                 0 + "," +                         // LEVEL2HIGHSCORE
    //                 0 + "," +                         // LEVEL3HIGHSCORE
    //                 0                                // INFINITEHIGHSCORE
    //             );
    //         }
    //     } catch (IOException e) {
    //         e.printStackTrace();
    //     }
    // }

    /**
     * <p>
     * this helper method reads all saved accounts from the file
     * then it puts them into memory
     * 
     * @return list
     */

    private ArrayList<Account> loadAccounts() {
        ArrayList<Account> list = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if(parts.length >= 18) {
                    Account acc = new Account(parts[0], parts[1], false);
                    acc.setAverageWPM(Integer.parseInt(parts[2]));
                    acc.setPeakWPM(Integer.parseInt(parts[3]));
                    acc.setAccuracy(Integer.parseInt(parts[4]));
                    acc.setTotalErrors(Integer.parseInt(parts[5]));
                    // parts[6] = TIMEPLAYED
                    acc.setAllTimeHS(Integer.parseInt(parts[7]));
                    acc.setWordsTyped(Integer.parseInt(parts[8]));
                    acc.setHighestLevelReached(Integer.parseInt(parts[9]));
                    acc.setCoins(Integer.parseInt(parts[10]));
                    acc.setTimeUpgrades(Integer.parseInt(parts[11]));
                    acc.setHPUpgrades(Integer.parseInt(parts[12]));
                    acc.setLvl1HS(Integer.parseInt(parts[13]));
                    acc.setLvl2HS(Integer.parseInt(parts[14]));
                    acc.setLvl3HS(Integer.parseInt(parts[15]));
                    acc.setInfiniteHS(Integer.parseInt(parts[16]));
                    acc.setLuckUpg(Integer.parseInt(parts[17]));

                    list.add(acc);
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }

        return list;
    }

    /**
     * this method is to keep track of all account data. Including average WPM, highscore, coins, etc.
     * @param account
     */
    public void saveAccountData(Account account) {
        try {
            SaveManager saveManager = new SaveManager(account.getUsername());

            SaveManager.DataType[] dataTypes = {
                SaveManager.DataType.AVGWPM,
                SaveManager.DataType.PEAKWPM,
                SaveManager.DataType.ACCURACY,
                SaveManager.DataType.ERRORCOUNT,
                SaveManager.DataType.ALLTIMEHIGHSCORE,
                SaveManager.DataType.WORDSTYPED,
                SaveManager.DataType.HIGHESTLEVELREACHED,
                SaveManager.DataType.COINS,
                SaveManager.DataType.TOTALTIMEUPGRADES,
                SaveManager.DataType.TOTALHPUPGRADES,
                SaveManager.DataType.LEVEL1HIGHSCORE,
                SaveManager.DataType.LEVEL2HIGHSCORE,
                SaveManager.DataType.LEVEL3HIGHSCORE,
                SaveManager.DataType.INFINITEHIGHSCORE,
                SaveManager.DataType.LUCKUPGRADE
            };

            int[] data = {
                account.getAverageWPM(),
                account.getPeakWPM(),
                account.getAccuracy(),
                account.getTotalErrors(),
                account.getAllTimeHS(),
                account.getWordsTyped(),
                account.getHighestLevelReached(),
                account.getCoins(),
                account.getTimeUpgrades(),
                account.getHPUpgrades(),
                account.getLvl1HS(),
                account.getLvl2HS(),
                account.getLvl3HS(),
                account.getInfHS(),
                account.getLuckUpgrades()
            };

            saveManager.updateUserData(dataTypes, data);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 
     * @return accounts
     */
    public ArrayList<Account> getAllAccounts() {
        return accounts;
    }
}