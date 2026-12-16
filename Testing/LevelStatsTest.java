package Testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Levels.LevelStats;

public class LevelStatsTest {

    private LevelStats levelStats;

    @BeforeEach
    void setUp() {
        levelStats = new LevelStats();
    }

    @Test
    void AddFishAndMissFishReturnCorrectAccuracy() {
        levelStats.addFish();
        levelStats.addFish();
        levelStats.addFish();
        levelStats.missFish(1);

        assertEquals(75, levelStats.getAccuracy());
    }

    @Test
    void AddErrorIncrementsErrorCount() {
        levelStats.addError();
        levelStats.addError();

        assertEquals(2, levelStats.getErrors());
    }

    @Test
    void AddScoreIncrementsTotalScore() {
        levelStats.addScore(20);
        levelStats.addScore(50);

        assertEquals(70, levelStats.getScore());
    }

    @Test
    void UpdatePeakWpmOnlyUpdatesWhenHigher() {
        levelStats.updatePeakWPM(40);
        levelStats.updatePeakWPM(20);

        assertEquals(40, levelStats.getPeakWPM());
    }

    @Test
    void GetAccuracyReturnsZeroWhenNoFishCaught() {
        assertEquals(0, levelStats.getAccuracy());
    }

    @Test
    void GetAverageWpmReturnsZeroAtStart() {
        assertEquals(0, levelStats.getAverageWPM());
    }

    @Test
    void EndLevelStopsTimeTracking() throws InterruptedException {
        Thread.sleep(1200);

        levelStats.endLevel();
        int firstTime = levelStats.getTimePlayedSeconds();

        Thread.sleep(1200);

        int secondTime = levelStats.getTimePlayedSeconds();

        assertEquals(firstTime, secondTime);
    }
}