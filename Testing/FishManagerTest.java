package Testing;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.Image;
import java.awt.image.BufferedImage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Fishies.Fish;
import Fishies.FishBehavior;
import Fishies.FishManager;
import Fishies.FishState;
import Fishies.FishType;
import Fishies.PowerUpType;

public class FishManagerTest {

    private FishManager fishManager;

    @BeforeEach
    void setUp() {
        fishManager = new FishManager();
        fishManager.clearFish();
    }

    private Fish makeFish(String word, int x, int y) {
        Image dummyImage = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);

        return new Fish(
            word,
            FishType.COMMON,
            FishState.SWIMMING,
            2,
            dummyImage,
            x,
            y,
            1,
            FishBehavior.STRAIGHT,
            80,
            40,
            PowerUpType.NONE
        );
    }

    @Test
    void WordAvailableReturnsFalseIfWordAlreadyExists() {
        fishManager.activeWords.add("shark");

        boolean result = fishManager.wordAvaliable("shark");

        assertFalse(result);
    }

    @Test
    void FindFishReturnsMatchingFishIgnoringCase() {
        Fish fish = makeFish("Crab", 100, 100);
        fishManager.getActiveFish().add(fish);
        fishManager.activeWords.add("Crab");

        Fish result = fishManager.findFish("crab");

        assertNotNull(result);
        assertSame(fish, result);
    }

    @Test
    void RemoveFishRemovesFishAndWord() {
        Fish fish = makeFish("boat", 100, 100);
        fishManager.getActiveFish().add(fish);
        fishManager.activeWords.add("boat");

        fishManager.removeFish(fish);

        assertFalse(fishManager.getActiveFish().contains(fish));
        assertFalse(fishManager.activeWords.contains("boat"));
    }

    @Test
    void ClearFishEmptiesBothCollections() {
        Fish fish = makeFish("eel", 100, 100);
        fishManager.getActiveFish().add(fish);
        fishManager.activeWords.add("eel");

        fishManager.clearFish();

        assertEquals(0, fishManager.getActiveFish().size());
        assertEquals(0, fishManager.activeWords.size());
    }

    @Test
    void CatchFishMarksCaughtAndRemovesFromCollections() {
        Fish fish = makeFish("boat", 100, 100);
        fishManager.getActiveFish().add(fish);
        fishManager.activeWords.add("boat");

        Fish result = fishManager.catchFish("boat");

        assertNotNull(result);
        assertSame(fish, result);
        assertEquals(FishState.CAUGHT, result.getState());
        assertFalse(fishManager.getActiveFish().contains(fish));
        assertFalse(fishManager.activeWords.contains("boat"));
    }

    @Test
    void UpdateFishMarksEscapedCountsEscapedAndRemovesInactiveFish() {
        Fish outOfBoundsFish = makeFish("escape", 1500, 100);
        Fish caughtFish = makeFish("caught", 100, 100);
        caughtFish.changeState(FishState.CAUGHT);

        fishManager.getActiveFish().add(outOfBoundsFish);
        fishManager.getActiveFish().add(caughtFish);
        fishManager.activeWords.add("escape");
        fishManager.activeWords.add("caught");

        int escapedCount = fishManager.updateFish();

        assertEquals(1, escapedCount);
        assertFalse(fishManager.getActiveFish().contains(outOfBoundsFish));
        assertFalse(fishManager.getActiveFish().contains(caughtFish));
        assertFalse(fishManager.activeWords.contains("escape"));
        assertFalse(fishManager.activeWords.contains("caught"));
    }
}