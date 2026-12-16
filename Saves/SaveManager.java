package Saves;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

import javax.security.auth.login.AccountNotFoundException;

/**
 * @author Brayden Nykamp
 * A class which controls and manages the saving of data relating to the game (such as usernames, passwords, ...)
 * 
 */
public class SaveManager 
{
    private String username;

    /**
     * Constructor for the save manager
     * @param name takes the name of the user
     * 
     */
    public SaveManager(String name) 
    {
        username=name;
    }
    /**
     * Creates a corresponding new account for our user given a password. Defaults all other data to 0
     * @param password takes the password of the new account
     * @throws Exception Has exceptions for if the user already exists or if there are issues with the filewriter
     */
    public void createNewAccount(String password) throws Exception
    {
        if(profileExists(username))
        {
            throw new UserExistsException("ERROR: Account with this name already exists");
        }
        if(username.equals(""))
        {
            throw new Exception("Invalid Username");
        }
        FileWriter fw = new FileWriter("Fishing Game/AccountDetails/data.csv",true);


        fw.write(username+","+password+",0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0\n");
        fw.close();
    }
    /**
     * Determines whether a profile with the given username exists. 
     * @param user takes the required username
     * @return returns true if the account already exists, false otherwise
     * @throws Exception if error reading the file
     */
    public boolean profileExists(String user) throws Exception
    {
        FileReader fr;
        fr = new FileReader("Fishing Game/AccountDetails/data.csv");
        BufferedReader reader = new BufferedReader(fr);
        String line;

        while((line=reader.readLine())!=null)
        {
            int firstComma = line.indexOf(",");
            String currName = line.substring(0, firstComma);
            if(currName.equals(user))
            {
                reader.close();
                return true;
            }
        }
        reader.close();
        return false;
    }
    /**
     * Gets the index of the line which the user's data is stored on in the file
     * @return The line in data.csv corresponding to this users data. So if our user is stored on line n of the file, then we return n
     * @throws Exception If there are issues with reading the file
     */
    private int getLineNum() throws Exception
    {
        FileReader fr = new FileReader("Fishing Game/AccountDetails/data.csv");
        BufferedReader reader = new BufferedReader(fr);
        String line;
        String currUser="";
        int lineNum = 1;
        
        while(((line=reader.readLine())!=null)&& (!currUser.equals(username)))
        {
            int firstComma = line.indexOf(",");

             currUser = line.substring(0, firstComma);
            if(currUser.equals(username))
            {
                reader.close();
                lineNum++;
                break;
            }
            lineNum++;
        }
        return lineNum-1;
    }
    /**
     * Gets the data corresponding to a line number 
     * @param lineNum the line number of our user (as found in getLineNum())
     * @return the entire line of the user data
     * @throws Exception if there are issues reading the file
     */
    private String getUserData(int lineNum) throws Exception
    {
        FileReader fr = new FileReader("Fishing Game/AccountDetails/data.csv");
        BufferedReader reader = new BufferedReader(fr);
        String line;
        int currLineNum = 1;
        line=reader.readLine();
        while(currLineNum<lineNum)
        {
            line=reader.readLine();
            currLineNum++;
        }
        reader.close();
        return line;
    }
    /**
     * Gets our users data, corresponding to a given data type
     * @param type 
     * @return
     * @throws Exception
     */
    public int getAssociatedData(DataType type) throws Exception {
        String userData = getUserData(getLineNum());
        String[] datapoints = userData.split(",");
        return Integer.parseInt(datapoints[type.getLinePos()]);
    }
    /**
     * Updates the user data of desired data types.
     * @param dataTypes an array of the types of data which should be changed
     * @param data a corresponding array to dataTypes of the data
     * @throws Exception
     */
    
    public void updateUserData(DataType[] dataTypes, int[] data) throws Exception
    {
        if(!profileExists(username) || username.equals(""))
        {
            throw new UserNotFoundException(username+" not found in database!! Womp womp");
        }
        int lineNum = getLineNum();
        String userData = getUserData(lineNum);
        String[] splitData = userData.split(",");
        for (int i = 0; i < dataTypes.length; i++)
        {
            
            splitData[dataTypes[i].getLinePos()]= String.valueOf(data[i]);
        }

        String newData = String.join(",",splitData);
        //System.out.println(newData);
        FileReader fr = new FileReader("Fishing Game/AccountDetails/data.csv");
        BufferedReader reader = new BufferedReader(fr);
        String line;
        String newFileData="";
        while((line=reader.readLine())!=null)
        {
            //System.out.println(line);
            if(!line.equals(userData) )
            {
                newFileData+=line+'\n';
                //
            }
            else
            {
                newFileData+=newData+'\n';
                //System.out.println(line);
            }
        }
        reader.close();
        //System.out.println(newFileData);
        FileWriter fw = new FileWriter("Fishing Game/AccountDetails/data.csv",false);
        fw.write(newFileData);
        fw.close();
    }

    public void updatePassword(String newPassword) throws UserNotFoundException, Exception {
        if (!profileExists(username) || username.equals("")) {
            throw new UserNotFoundException(username + " not found in database");
        }
        
        int lineNum = getLineNum();
        String userData = getUserData(lineNum);
        String[] splitData = userData.split(",");
        splitData[1] = newPassword;

        String newData = String.join(",", splitData);

        FileReader fr = new FileReader("Fishing Game/AccountDetails/data.csv");
        BufferedReader reader = new BufferedReader(fr);

        String line;
        String newFileData = "";

        while ((line = reader.readLine()) != null) {
            if (!line.equals(userData)) {
                newFileData += line + '\n';
            } else {
                newFileData += newData + '\n';
            }
        }
        reader.close();

        FileWriter fw = new FileWriter("Fishing Game/AccountDetails/data.csv", false);
        fw.write(newFileData);
        fw.close();
    }

    public void deleteAccount() throws Exception {
        if(!profileExists(username) || username.equals("")) {
            throw new UserNotFoundException(username + " account doesnt exist");
        }

        FileReader fr = new FileReader("Fishing Game/AccountDetails/data.csv");
        BufferedReader reader = new BufferedReader(fr);

        String line;
        String newFileData = "";

        while((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            if(parts.length > 0 && !parts[0].equals(username)) {
                newFileData += line + '\n';
            }
        }

        reader.close();

        FileWriter fw = new FileWriter("Fishing Game/AccountDetails/data.csv", false);
        fw.write(newFileData);
        fw.close();
    }

    /**
     * The types of data that can be saved
     * each type has an associated int which says where this is stored
     */
    public enum DataType
    {
        AVGWPM(2),
        PEAKWPM(3),
        ACCURACY(4),
        ERRORCOUNT(5),
        TIMEPLAYED(6),
        ALLTIMEHIGHSCORE(7),
        WORDSTYPED(8),
        HIGHESTLEVELREACHED(9),
        COINS(10),
        TOTALTIMEUPGRADES(11),
        TOTALHPUPGRADES(12),
        LEVEL1HIGHSCORE(13),
        LEVEL2HIGHSCORE(14),
        LEVEL3HIGHSCORE(15),
        INFINITEHIGHSCORE(16),
        LUCKUPGRADE(17)
        ;

        private final int num;
        private DataType(int num)
        {
            this.num=num;
        }

        public int getLinePos()
        {
            return num;
        }
    }

}

/**
 * An exception for if a user doesn't exist but operations are attempted with the username's data
 */
class UserNotFoundException extends Exception
{
    public UserNotFoundException(String msg)
    {
        super(msg);

    }
}
/**
 * An exception for if a user account is attempted to be made for a username that already exists.
 */
class UserExistsException extends Exception
{
    public UserExistsException(String msg)
    {
        super(msg);

    }
}