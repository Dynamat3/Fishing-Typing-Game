package Testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import AccountDetails.Account;

public class AccountTest {

    @Test
    void ConstructorStoresUsernamePasswordAndParentFlag() {
        Account account = new Account("test", "pass123", false);

        assertEquals("test", account.getUsername());
        assertEquals("pass123", account.getPassword());
        assertFalse(account.isParent());
    }

    @Test
    void SetPasswordChangesStoredPassword() {
        Account account = new Account("test", "pass123", false);

        account.setPassword("newPassword");

        assertEquals("newPassword", account.getPassword());
    }

    @Test
    void SetCoinsChangesCoinValue() {
        Account account = new Account("test", "pass123", false);

        account.setCoins(20);

        assertEquals(20, account.getCoins());
    }

    @Test
    void ResetStatsResetsGameplayStatsToZero() {
        Account account = new Account("test", "pass123", false);

        account.setCoins(20);
        account.setAverageWPM(35);
        account.setPeakWPM(50);
        account.setAccuracy(90);
        account.setTotalErrors(4);
        account.setAllTimeHS(1000);
        account.setWordsTyped(60);
        account.setHighestLevelReached(3);
        account.setTimeUpgrades(2);
        account.setHPUpgrades(1);
        account.setLvl1HS(100);
        account.setLvl2HS(200);
        account.setLvl3HS(300);
        account.setInfiniteHS(400);

        account.resetStats();

        assertEquals(0, account.getCoins());
        assertEquals(0, account.getAverageWPM());
        assertEquals(0, account.getPeakWPM());
        assertEquals(0, account.getAccuracy());
        assertEquals(0, account.getTotalErrors());
        assertEquals(0, account.getAllTimeHS());
        assertEquals(0, account.getWordsTyped());
        assertEquals(0, account.getHighestLevelReached());
        assertEquals(0, account.getTimeUpgrades());
        assertEquals(0, account.getHPUpgrades());
        assertEquals(0, account.getLvl1HS());
        assertEquals(0, account.getLvl2HS());
        assertEquals(0, account.getLvl3HS());
        assertEquals(0, account.getInfHS());
    }
}