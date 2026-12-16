package Fishies;
import java.awt.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import javax.swing.*;

/**
 * @author Roman Schembri
 * 
 * Fish Manager class used to spawn fish, control the fish, keep track of important fish related data,
 * and choosing which word each fish will spawn with. This class helps organize all the ENUM classes and use everything
 * Fish related together.
 */

public class FishManager {
    private ArrayList<Fish> activeFish; // arraylist for all active fish in the game
    public ArrayList<String> activeWords; // arraylist for all active words in the game
    private ArrayList<String> commonWords; // arraylist for all common words that can be used for common fish
    private ArrayList<String> rareWords; // arraylist for all rare words that can be used for rare fish
    private ArrayList<String> epicWords; // arraylist for all epic words that can be used for epic fish
    private ArrayList<String> legendaryWords; // arraylist for all legendary words that can be used for legendary fish

    private Random random; // random object for generating random numbers
    private int width;
    private int height;

    // Load the image paths into arrays
    private String[] commonFish = { "Common1.png", "Common2.png", "Common3.png", "Common4.png" }; // array of image paths for common fish
    private String[] rareFish = { "Rare1.png", "Rare2.png", "Rare3.png", "Rare4.png", "Rare5.png" }; // array of image paths for rare fish
    private String[] epicFish = { "Epic1.png", "Epic2.png" }; // array of image paths for epic fish
    private String[] legendaryFish = { "Legendary1.png", "Legendary2.png" }; // array of image paths for legendary fish
    private String[] powerAsset = { "DoubleCoinPower.png", "TimeIncreasePower.png", "TimeStopPower.png" };

    /**
     * Constructor for the FishManager class, this initializes all the arraylists and loads the words from the txt files into their arraylists.
     * It also initializes the random object for use.
     * 
     * @see loadWordsFromFile()
     */
    public FishManager() {
        activeFish = new ArrayList<>(); // initialize the activefish and activewords arraylist
        activeWords = new ArrayList<>(); 
        commonWords = new ArrayList<>(); // initialize the word arraylists for each rarity
        rareWords = new ArrayList<>();
        epicWords = new ArrayList<>();
        legendaryWords = new ArrayList<>();
        random = new Random(); // initialize the random object

        loadWordsFromFile("Fishing Game/Assets/FishAndWords/FishWords/commonWords.txt", commonWords); // load the words from the txt files into their arraylists
        loadWordsFromFile("Fishing Game/Assets/FishAndWords/FishWords/rareWords.txt", rareWords);
        loadWordsFromFile("Fishing Game/Assets/FishAndWords/FishWords/epicWords.txt", epicWords);
        loadWordsFromFile("Fishing Game/Assets/FishAndWords/FishWords/legendaryWords.txt", legendaryWords);

    }

    /**
     * Spawn fish will get a random type, word, speed, an image based on the type of fish, and behaviour based on the rarity/image
     * and using this data it will create a new fish object and add it to an arraylist, alongside its word in a seperate arraylist to
     * make it more simple.
     * 
     * @see Fish
     * @see getRandomType()
     * @see getBehavior()
     */
    public void spawnFish(int xPos, int yPos, int direction) {
        FishType type = getRandomType(); // gets a random type
        String word; // initialize the word variable
        PowerUpType powerUp = PowerUpType.NONE;
        String imagePath = getRandomFishImage(type);
        FishBehavior behavior = getBehavior(imagePath);
        int speed = random.nextInt(2) + 2; // choose a random speed from 2-3
        Image image = new ImageIcon("Fishing Game/Assets/FishAndWords/FishAssets/" + imagePath).getImage(); // choose an image based on what type of fish is chosen
        // System.out.println(imagePath);
        // System.out.println(behavior);

        if(type == FishType.POWER) { // if the fish is actually a powerup then get the powerup based from othe image
            powerUp = getPowerUp(imagePath);
            behavior = FishBehavior.STRAIGHT; // change its behavior to the default straight swim
        }

        int x = xPos;
        int y = yPos;
        int dir = (direction == -1) ? -1 : 1;

        switch (type){ // switch case for figuring out what words to get from the different word documents
            case COMMON:
                width = 80;
                height = 40;
                word = getRandomWord(commonWords); // each rarity will have different difficulty words
                break;
            case RARE:
                width = 100;
                height = 80;
                word = getRandomWord(rareWords); // the rarer the rarity the harder and longer the words
                break;
            case EPIC:
            case POWER:
                width = 130;
                height = 80;
                word = getRandomWord(epicWords);
                break;
            case LEGENDARY:
                width = 140;
                height = 100;
                word = getRandomWord(legendaryWords);
                break;
            default:
                word = getRandomWord(commonWords);
                break;
        }

        if(word == null){
            return;
        }

        Fish fish = new Fish(word, type, FishState.SWIMMING, speed, image, x, y, dir, behavior, width, height, powerUp); // create a fish object using all the data
        activeFish.add(fish); // add that fish to the arraylist
        activeWords.add(fish.getWord()); // add the fishs word to a seperate arraylist
    }

    /**
     * Remove fish will remove the fish from both the active fish arraylist and
     * removes the fishes word from the active words arraylist
     * 
     * @param fish the fish to be removed
     * @see updateFish()
     */
    public void removeFish(Fish fish) {
        activeFish.remove(fish); // remove the fish from the active fish array list
        activeWords.remove(fish.getWord()); // remove the word from the words arraylist
    }

    /**
     * Update fish will loop through all fish in active fish, it will call the swim function in the fish and update their sprite position.
     * After updating it will check to see if the fish are out of bounds and will change their state to escaped
     * 
     * It will check if any fish have escaped or been caught and add them to a fishToDie array list which will then collect them all and remvoe them
     * from the active fish and active words arralists at one time at the end.
     * 
     * @see removeFish()
     */
    public int updateFish() {
        ArrayList<Fish> fishToDie = new ArrayList<>(); // new arraylist for the fish that must be removed
        int escapedFish = 0;

        for (Fish fish : activeFish) { // loop through active fish 
            fish.swim(); // make the fish move based on its movement pattern
            fish.updateFish(); // update the sprite

            if (fish.getX() > 1300 || fish.getX() < -200) { // if the fish is out of bounds make it escape
                fish.changeState(FishState.ESCAPED);
            }

            if (fish.getState() == FishState.CAUGHT || fish.getState() == FishState.ESCAPED) {
                fishToDie.add(fish); // check the state of the fish for if it has escaped or if it has been caught, if so then add it to the arraylist
            }
        }

        for (Fish fish : fishToDie) { // once we have looped through all fish that are active, loop through the arraylist containing the fish that must be removed
            if (fish.getState() == FishState.ESCAPED) {
                escapedFish++;
            }
            removeFish(fish);
        }
        return escapedFish;
    }

    /**
     * Clear all fish from the active fish and active words arraylist, this is 
     * used for when the game is reset so that all fish are cleared and new ones can be spawned
     * 
     * @see updateFish()
     */
    public void clearFish() {
        activeFish.clear(); // clear the active words
        activeWords.clear(); // clear the active fish
    }

    /**
     * Check if a word is already in play or if it is safe to use.
     * 
     * @param word the word to be checked
     * @return true if the word is available, false otherwise
     * @see spawnFish()
     */
    public boolean wordAvaliable(String word) {
        return !activeWords.contains(word); // check if active words has the word if it does then return false, else return true
    }

    /**
     * Find fish will loop through all active fish and check if the word matches any fish in play. 
     * If it does then it will return that fish, otherwise returns null
     * 
     * @param word the word to be checked
     * @return the fish that matches the word, or null if no match is found
     */
    public Fish findFish(String word) {
        for (Fish fishies : activeFish) { // loop through all active fish
            if (word != null && word.equalsIgnoreCase(fishies.getWord())) { // check if the word matches and that the word is not null
                return fishies; // return the fish if matching
            }
        }
        return null; // return null if no match
    }

    /**
     * Catch fish will check all active fish if their word is equal to the input word, if so then it 
     * will change that fish state to CAUGHT, remove that fish and remove that word. It also plays a catching sound
     * 
     * @param typedWord the word input by the player
     * @return the caught fish
     */
    public Fish catchFish(String typedWord) {
       for (int i = 0; i < activeFish.size(); i++) { // loop through active fish
            Fish fish = activeFish.get(i);

            if (fish.getWord().equalsIgnoreCase(typedWord)) { // check if the fish is correct
                fish.changeState(FishState.CAUGHT);

                activeWords.remove(fish.getWord()); // catch and remove the fish
                activeFish.remove(i);
                Screens.SettingsScreen.sfxController.whenCaught(); // play catching sound
                return fish;
            }
        }

        return null;
    }

    
    /**
     * Returns the array of active fish
     * 
     * @see updateFish()
     */
    public ArrayList<Fish> getActiveFish() {
        return activeFish;
    }

    /**
     * Draws all active fish, calls the fish draw method
     * 
     * @param g2d Graphics 2d render
     * @param playerText the word to draw on the fish
     */
    public void drawFish(Graphics2D g2d, String playerText) {
        for(Fish fish : activeFish) {
            fish.draw(g2d,playerText); // loop through active fish and draw the fish
        }
    }

    /**
     * Loads the words from the word files and adds them to their arraylist.
     * It adds each line and trims to remove spaces then checks if the line is empty before adding to arraylist.
     * 
     * @param fileName the name of the file to load words from
     * @param list the arraylist to add the words to
     * @see spawnFish()
     */
    private void loadWordsFromFile(String fileName, ArrayList<String> list) {
        try { // try catch for file not found
            File file = new File(fileName); // create a new file object with the file name
            Scanner scanner = new Scanner(file); // create a new scanner object to read the file

            while (scanner.hasNextLine()) { // loop through each line in the file
                String word = scanner.nextLine().trim(); // read the line and trim it to remove spaces

                if (!word.isEmpty()) { // check if the line is not empty, if it is not empty then add it to the arraylist
                    list.add(word);
                }
            }

            scanner.close(); // close the scanner after reading the file
        } catch (FileNotFoundException e) { // catch the file not found exception and print an error message
            System.out.println("File not Found: " + fileName); // print the error message with the file name that was not found
        }
    }

    /**
     * Get random word will choose a random word from the given arraylist.
     * 
     * @param list the arraylist to choose a random word from
     * @return a random word from the list, or a filler word if the list is
     * @see spawnFish()
     */
    private String getRandomWord(ArrayList<String> list) {
        ArrayList<String> availableWords = new ArrayList<>();

        for (String word : list) {
            if (wordAvaliable(word)) { // add all avaliable words to an arraylist
                availableWords.add(word);
            }
        }

        if (availableWords.isEmpty()) {
            return null;
        }

        return availableWords.get(random.nextInt(availableWords.size())); // return the random non duplicated word

    }

    /**
     * Get a random type using a random number generator, the chances for each type are:
     * Common: 60%
     * Rare: 20%
     * Epic: 15%
     * Legendary: 5%
     * 
     * @return a random FishType based on the defined probabilities
     * @see spawnFish()
     */
    private FishType getRandomType() {
        int roll = random.nextInt(101); // generate a random number between 0 and 100
        FishType type; // initialize the type variable
        if(roll < 10) {
            type = FishType.POWER;
        } else if (roll < 60) { // check if the roll is under 60
            type = FishType.COMMON; // if so then the fish is common
        } else if (roll < 80) { // if the roll is larger then 60 but less than 80
            type = FishType.RARE; // the fish is rare
        } else if (roll < 95) { // if larger than 80 but under 95
            type = FishType.EPIC; // the fish is epic
        } else { // otherwise its legendary
            type = FishType.LEGENDARY;
        }

        return type; // return the type that was chosen
    }

    /**
     * Returns the powerup for the fish based off the image path for the powerup
     * 
     * @param path powerup image path
     * @return the powerup that the image relates to
     */
    private PowerUpType getPowerUp(String path) {
        if(path.equals("DoubleCoinPower.png")) {
            return PowerUpType.DOUBLE_POINT;
        } else if (path.equals("TimeIncreasePower.png")) {
            return PowerUpType.TIME_BOOST;
        } else {
            return PowerUpType.FREEZE;
        }
    }

    /**
     * Get behavior takes the image name and uses that to determine the behavior of the fish.
     * This is done through a switch case which checks the image name and assigns behavior based on that. Although this is a rudementary design 
     * it works for what we need and allows us to have different behaviors without needing more classes.
     * 
     * @param image the name of the image to determine the behavior for
     * @return the FishBehavior associated with the given image name
     * @see spawnFish()
     */
    private FishBehavior getBehavior(String image) {
        FishBehavior behavior; // initialize the behavior variable
        switch(image){ // switch case for each image and assigning behavior
            case"Rare5.png":
                behavior = FishBehavior.CRABLIKE;
                break;
            case "Epic1.png":
                behavior = FishBehavior.WAVE; // for the squid we have it doing a wave pattern
                break;
            case "Epic2.png":
                behavior = FishBehavior.DASH; // for the spearfish we have it doing a dash pattern where it swims much faster
                break;
            case "Legendary1.png":
                behavior = FishBehavior.CRAZY; // for the shark we have it doing a crazy pattern where it moves to set points in the screen quickly
                break;
            case "Legendary2.png":
                behavior = FishBehavior.GHOST; // for the sunfish we have it fading in and out while moving slowly across the screen
                break;
            default:
                behavior = FishBehavior.STRAIGHT; // by default all other fish just move straight accross the screen
                break;
        }

        return behavior; // return the behavior that was chosen
    }

    /**
     * Returns a random fish image based on rarity
     * 
     * @param type rarity of the fish
     * @return the image portion of the string to use for the fishes image
     */
    private String getRandomFishImage(FishType type) {
        switch (type) {
            case COMMON:
                return commonFish[random.nextInt(commonFish.length)];
            case RARE:
                return rareFish[random.nextInt(rareFish.length)];
            case EPIC:
                return epicFish[random.nextInt(epicFish.length)];
            case LEGENDARY:
                return legendaryFish[random.nextInt(legendaryFish.length)];
            case POWER:
                return powerAsset[random.nextInt(powerAsset.length)];
            default:
                return commonFish[0];
        }
    }
}
