package Fishies;
/**
 * @author Roman Schembri
 * 
 * This ENUM contains the rarities that fish can have, range from common to legendary as well as powerup.
 */
public enum FishType {
    COMMON(10),
    RARE(20),
    EPIC(30),
    LEGENDARY(40),
    POWER(0);

    private int points;

    /**
     * constructor for the fishtype, it sets the points to the proper values
     * 
     * @param points point value
     */
    FishType(int points) {
        this.points = points;
    }

    /**
     * returns the points per rarity
     * 
     * @return points per rarity
     */
    public int getPoints() {
        return points;
    }
}
