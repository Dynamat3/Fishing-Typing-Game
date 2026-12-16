package Fishies;
import java.awt.*;

/**
 * @author Roman Schembri
 * 
 * The fish class is the base class that all fish use, being both power ups and fish. The fish manager spawns these objects
 * which move across the screen following a set behavior based on rarity.
 */
public class Fish {
    // Fish Variables
    private String word;
    private FishType type;
    private FishState state;
    private FishBehavior behavior;
    private float speed;
    private float baseSpeed;
    private PowerUpType powerUp;

    // Drawing Variables
    private Image sprite;
    private int drawWidth;
    private int drawHeight;
    private float x;
    private float y;
    private float baseY;
    private int direction; // -1 left 1 right
    private float alpha = 1.0f; // for ghost fish

    private static final Font font = new Font("Arial", Font.BOLD, 16); // Font

    /**
     * Constructor for the Fish, decides on what makes up the fish
     * 
     * @param word The word that the fish is tied to
     * @param type what rarity the fish is
     * @param state the fishes state
     * @param speed the fishes speed
     * @param sprite the fishes sprite
     * @param x the fishes x location
     * @param y the fish y location
     * @param direction the fishes direction
     * @param behavior the fishes behavior
     * @param drawWidth the width of the fish
     * @param drawHeight the height of the fish
     * @param powerUp what powerup the fish holds
     */
    public Fish(String word, FishType type, FishState state, float speed, Image sprite, int x, int y, int direction, FishBehavior behavior, int drawWidth, int drawHeight, PowerUpType powerUp) {
        this.word = word;
        this.type = type;
        this.state = state;
        this.speed = speed;
        this.baseSpeed = speed;
        this.sprite = sprite;
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.behavior = behavior;
        this.baseY = y;
        this.drawWidth = drawWidth;
        this.drawHeight = drawHeight;
        this.powerUp = powerUp;
    }

    /**
     * returns the word that the fish is tied to
     * 
     * @return the word over the fish
     */
    public String getWord() {
        return word;
    }

    /**
     * Returns the type of fish (the rarity)
     * 
     * @return the rarity of the fish
     */
    public FishType getType() {
        return type;
    }

    /**
     * Returns the speed of the fish
     * 
     * @return the speed of the fish
     */
    public float getSpeed() {
        return speed;
    }

    /**
     * returns the state of the fish
     * 
     * @return the fishes state
     */
    public FishState getState() {
        return state;
    }

    /**
     * returns the behavior of the fish
     * 
     * @return behavior of fish
     */
    public FishBehavior getBehavior() {
        return behavior;
    }

    /**
     * The draw function for the fish, handles what to draw and everything.
     * 
     * @param g2 the graphics 2d render
     * @param playerText the text to draw on the fish
     */
    public void draw(Graphics2D g2,String playerText) {
        if (sprite == null) return; // check if the sprite exists

        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int drawX = Math.round(x); // x and y locations rounded
        int drawY = Math.round(y);

        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha)); // set its alpha for the invisible fishes

        if (direction == 1) { // change the sprite based on direction
            g2.drawImage(sprite, drawX, drawY, drawWidth, drawHeight, null);
        } else {
            g2.drawImage(sprite, drawX + drawWidth, drawY, -drawWidth, drawHeight, null);
        }

        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha));
        g2.setFont(font);
        g2.setColor(Color.BLACK);

        FontMetrics fm = g2.getFontMetrics();
        int textWidth = fm.stringWidth(word);

        int textX = drawX + (drawWidth / 2) - (textWidth / 2); // the text x and y
        int textY = drawY - 10;

        int currentX = textX;
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i); // get the char for the word

            //this part is for the red text depending on what the player has typed so far
            if (i < playerText.length() && playerText.charAt(i) == c) {
                g2.setColor(Color.RED);
            } else {
                g2.setColor(Color.BLACK);
            } // change the color of the letters

            String letter = String.valueOf(c);
            g2.drawString(letter, currentX, textY);
            
            //moving x position forward by width of letter i just drew
            currentX += fm.stringWidth(letter);
        }

        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));
    }

    /**
     * Using the behavior of the fish, swim will dictate how the fish moves, how the x and y are changed mathematically
     */
    public void swim() {
        switch (behavior) {
            case STRAIGHT:
                x += (speed * direction); // swim straight constant speed
                alpha = 1.0f; // ensure fully visible
                break;

            case WAVE:
                x += (speed * direction); // straight constant x
                y = baseY + (float)(Math.sin(x * 0.015) * 40); // up and down sin pattern y
                alpha = 1.0f; // ensure fully visible
                break;

            case CRABLIKE:
                x += (speed * 0.55f * direction) + (float)(Math.sin(x * 0.12f) * 0.8f); // move in short bursts on x
                alpha = 1.0f;
                break;

            case DASH:
                x += (speed * 2) * direction; // move faster on the x
                alpha = 1.0f; // ensure fully visible
                break;

            case CRAZY:
                x += ((Math.random() * 8)) * speed * direction; // move in a very random way on the x 
                //y += (int)((Math.random() * 11)) * speed;
                y = baseY + (float)(Math.sin(x * 0.015) * 40); // strange sin curve to make it hard to type
                alpha = 1.0f; // ensure fully visible
                break;
            
            case GHOST:
                x += (speed * direction * 0.7f); // move slower
                
                float phase = ((float)Math.sin(x * 0.03f) + 1f) / 2f; // go invisible for long periods of time to make hard to type
                alpha = phase * phase * phase;
                break;

            default:
                x += (speed * direction);
                alpha = 1.0f; // ensure fully visible
                break;
        }
    }

    /**
     * update the fish just makes them swim
     * 
     * @see swim()
     */
    public void updateFish() {
        swim();
    }

    /**
     * returns the fishes powerup
     * 
     * @return the power up from the fish
     */
    public PowerUpType getPowerUp() {
        return powerUp;
    }

    /**
     * Change the state of the fish
     * 
     * @param newState the state to change to
     */
    public void changeState(FishState newState) {
        state = newState;
    }

    /**
     * check if the fish is caught
     * 
     * @return if the fish is caught true else false
     */
    public boolean isCaught() {
        return state == FishState.CAUGHT;
    }

    /**
     * return the x position
     * 
     * @return x position of fish
     */
    public float getX() {
        return x;
    }

    /**
     * return y position of fish
     * 
     * @return y position of fish
     */
    public float getY() {
        return y;
    }

    /**
     * return alpha of the fish
     * 
     * @return fishes alpha value
     */
    public float getAlpha() {
        return alpha;
    }

    /**
     * set the speed of the fish to the input value 
     * 
     * @param speed desired speed for the fish
     */
    public void setSpeed(float speed) {
        this.speed = speed;
    }

    /**
     * set the speed back to its base speed
     * 
     * @see Fish()
     */
    public void resetSpeed() {
        this.speed = this.baseSpeed;
    }
}