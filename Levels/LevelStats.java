package Levels;

import java.util.ArrayList;

/**
 * @author Roman Schembri
 * 
 * This class holds all the logic needed for the stats per level per account
 */
public class LevelStats {
    // Needed variables to calculate stats
    private int fishCaught;
    private int fishMissed;
    private int errors;
    private int score;
    private int peakWPM;
    private int wordsTyped;

    private long startTime;
    private long endTime;

    private ArrayList<Long> wordTimes;

    /**
     * Constructor for the Level Stats, when initializing it will get the start time and create the arraylist for the word timings
     */
    public LevelStats() {
        startTime = System.currentTimeMillis();
        wordTimes = new ArrayList<>();
    }

    /**
     * Add to the fish caught variable
     */
    public void addFish() {
        fishCaught++;
    }

    /**
     * Add to the missed fish by the amount specified
     * 
     * @param amount number of fish missed
     */
    public void missFish(int amount) {
        fishMissed += amount;
    }

    /**
     * Add one to the number of errors
     */
    public void addError() {
        errors++;
    }

    /**
     * Add one to the words typed, check the current time in millis
     * and add that time to the word times array, keep only the most recent minute to get the WPM
     */
    public void addWordTyped() {
        wordsTyped++;

        long now = System.currentTimeMillis();
        wordTimes.add(now);

        while (!wordTimes.isEmpty() && now - wordTimes.get(0) > 60000) { // remove if its too old
            wordTimes.remove(0);
        }

        updatePeakWPM(getCurrentWPM()); // update the peak wpm
    }

    /**
     * Add a value to the score
     * 
     * @param points score to add
     */
    public void addScore(int points) {
        score += points;
    }

    /**
     * update the peak wpm based on current wpm
     * 
     * @param currentWPM using the current WPM update the peak if >
     * @see addWordTyped()
     */
    public void updatePeakWPM(int currentWPM) {
        if (currentWPM > peakWPM) { // if the current is greater than the peak then update the peak
            peakWPM = currentWPM;
        }
    }

    /**
     * get the current words per minute
     * 
     * @return current words per minute
     */
    public int getCurrentWPM() {
        long now = System.currentTimeMillis(); // get the current time

        while (!wordTimes.isEmpty() && now - wordTimes.get(0) > 60000) {
            wordTimes.remove(0); // keep the only recent words
        }

        return wordTimes.size(); // return the size of the words time
    }


    /**
     * At the end of the level stop the timer
     */
    public void endLevel() {
        endTime = System.currentTimeMillis();
    }

    /**
     * return the score
     * 
     * @return the score
     */
    public int getScore() {
        return score;
    }

    /**
     * return the errors made
     * 
     * @return errors made
     */
    public int getErrors() {
        return errors;
    }

    /**
     * get the amount of words typed
     * 
     * @return the amount of words typed
     */
    public int getWordsTyped() {
        return wordsTyped;
    }

    /**
     * get the peak WPM
     * 
     * @return peak WPM
     */
    public int getPeakWPM() {
        return peakWPM;
    }

    /**
     * get the accuracy by checking the total fish caught/missed 
     * 
     * @return return the accuracy
     */
    public int getAccuracy() {
        int total = fishCaught + fishMissed;
        if (total == 0) return 0;
        return (int) Math.round((fishCaught * 100.0) / total); // its just 100 * fish caught divided by total fish
    }

    /**
     * return the length of time played in seconds
     * 
     * @return time played
     */
    public int getTimePlayedSeconds() {
        long end = (endTime == 0) ? System.currentTimeMillis() : endTime;
        return (int) ((end - startTime) / 1000);
    }

    /**
     * return the average WPM by calculatin gthe time played and doing words typed per total minutes
     * 
     * @return the average wpm
     */
    public int getAverageWPM() {
        int seconds = getTimePlayedSeconds();
        if (seconds <= 0) return 0;
        double minutes = seconds / 60.0;
        return (int) Math.round(wordsTyped / minutes);
    }
}
