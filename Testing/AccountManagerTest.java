package Testing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import AccountDetails.Account;
import AccountDetails.AccountManager;
import Saves.SaveManager;

public class AccountManagerTest {

    private AccountManager accountManager;

    private static final String createUser = "junitAmCreateUser";
    private static final String changePassUser = "junitAmChangePassUser";
    private static final String saveDataUser = "junitAmSaveDataUser";

    @BeforeEach
    void setUp() throws Exception {
        cleanupUser(createUser);
        cleanupUser(changePassUser);
        cleanupUser(saveDataUser);
        accountManager = new AccountManager();
    }

    @AfterEach
    void tearDown() throws Exception {
        cleanupUser(createUser);
        cleanupUser(changePassUser);
        cleanupUser(saveDataUser);
    }

    private void cleanupUser(String username) throws Exception {
        SaveManager saveManager = new SaveManager(username);
        if (saveManager.profileExists(username)) {
            saveManager.deleteAccount();
        }
    }

    @Test
    void CreateAccountReturnsTrueWhenUsernameDoesNotExist() {
        boolean result = accountManager.createAccount(createUser, "pass123");

        assertTrue(result);
        assertTrue(accountManager.accountExists(createUser));
        assertNotNull(accountManager.loadAccount(createUser));
    }

    @Test
    void CreateAccountReturnsFalseWhenUsernameAlreadyExists() {
        assertTrue(accountManager.createAccount(createUser, "pass123"));

        boolean result = accountManager.createAccount(createUser, "newPass");

        assertFalse(result);
    }

    @Test
    void LoginAcceptsValidCredentialsAndReturnsTrue() {
        accountManager.createAccount(createUser, "pass123");

        boolean result = accountManager.login(createUser, "pass123");

        assertTrue(result);
        assertNotNull(accountManager.getCurrentAccount());
        assertEquals(createUser, accountManager.getCurrentAccount().getUsername());
    }

    @Test
    void LoginDeniesInvalidCredentials() {
        boolean result = accountManager.login("definitelyNotARealUser", "wrongPass");

        assertFalse(result);
        assertNull(accountManager.getCurrentAccount());
    }

    @Test
    void ResetPasswordChangesPasswordToNewPassword() {
        accountManager.createAccount(changePassUser, "oldPass");

        accountManager.resetPassword(changePassUser, "newPass");

        AccountManager reloadedManager = new AccountManager();
        Account reloadedAccount = reloadedManager.loadAccount(changePassUser);

        assertNotNull(reloadedAccount);
        assertEquals("newPass", reloadedAccount.getPassword());
    }

    @Test
    void SaveAccountDataWritesUpdatedDataThroughSaveManager() throws Exception {
        accountManager.createAccount(saveDataUser, "pass123");
        Account account = accountManager.loadAccount(saveDataUser);

        account.setAverageWPM(42);
        account.setPeakWPM(60);
        account.setAccuracy(88);
        account.setTotalErrors(3);
        account.setAllTimeHS(900);
        account.setWordsTyped(55);
        account.setHighestLevelReached(2);
        account.setCoins(25);
        account.setTimeUpgrades(1);
        account.setHPUpgrades(2);
        account.setLvl1HS(100);
        account.setLvl2HS(200);
        account.setLvl3HS(300);
        account.setInfiniteHS(400);

        accountManager.saveAccountData(account);

        SaveManager saveManager = new SaveManager(saveDataUser);

        assertEquals(42, saveManager.getAssociatedData(SaveManager.DataType.AVGWPM));
        assertEquals(60, saveManager.getAssociatedData(SaveManager.DataType.PEAKWPM));
        assertEquals(88, saveManager.getAssociatedData(SaveManager.DataType.ACCURACY));
        assertEquals(3, saveManager.getAssociatedData(SaveManager.DataType.ERRORCOUNT));
        assertEquals(900, saveManager.getAssociatedData(SaveManager.DataType.ALLTIMEHIGHSCORE));
        assertEquals(55, saveManager.getAssociatedData(SaveManager.DataType.WORDSTYPED));
        assertEquals(2, saveManager.getAssociatedData(SaveManager.DataType.HIGHESTLEVELREACHED));
        assertEquals(25, saveManager.getAssociatedData(SaveManager.DataType.COINS));
        assertEquals(1, saveManager.getAssociatedData(SaveManager.DataType.TOTALTIMEUPGRADES));
        assertEquals(2, saveManager.getAssociatedData(SaveManager.DataType.TOTALHPUPGRADES));
        assertEquals(100, saveManager.getAssociatedData(SaveManager.DataType.LEVEL1HIGHSCORE));
        assertEquals(200, saveManager.getAssociatedData(SaveManager.DataType.LEVEL2HIGHSCORE));
        assertEquals(300, saveManager.getAssociatedData(SaveManager.DataType.LEVEL3HIGHSCORE));
        assertEquals(400, saveManager.getAssociatedData(SaveManager.DataType.INFINITEHIGHSCORE));
    }
}