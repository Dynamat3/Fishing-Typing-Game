package Saves;

import static org.junit.jupiter.api.Assertions.*;

import java.io.BufferedReader;
import java.io.FileReader;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SaveManagerTest {

    private static final String dataFile = "Fishing Game/AccountDetails/data.csv";

    private static final String createUser = "junitSmCreateUser";
    private static final String statsUser = "junitSmStatsUser";
    private static final String passUser = "junitSmPassUser";

    @BeforeEach
    void setUp() throws Exception {
        cleanupUser(createUser);
        cleanupUser(statsUser);
        cleanupUser(passUser);
    }

    @AfterEach
    void tearDown() throws Exception {
        cleanupUser(createUser);
        cleanupUser(statsUser);
        cleanupUser(passUser);
    }

    private void cleanupUser(String username) throws Exception {
        SaveManager saveManager = new SaveManager(username);
        if (saveManager.profileExists(username)) {
            saveManager.deleteAccount();
        }
    }

    private String readPasswordFromCsv(String username) throws Exception {
        try (BufferedReader reader = new BufferedReader(new FileReader(dataFile))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length > 1 && parts[0].equals(username)) {
                    return parts[1];
                }
            }
        }
        return null;
    }

    @Test
    void CreateNewAccountCreatesNewProfileWhenUsernameDoesNotExist() throws Exception {
        SaveManager saveManager = new SaveManager(createUser);

        saveManager.createNewAccount("pass123");

        assertTrue(saveManager.profileExists(createUser));
    }

    @Test
    void CreateNewAccountThrowsExceptionWhenUsernameAlreadyExists() throws Exception {
        SaveManager saveManager = new SaveManager(createUser);
        saveManager.createNewAccount("pass123");

        Exception ex = assertThrows(Exception.class, () -> saveManager.createNewAccount("pass123"));
        assertEquals("ERROR: Account with this name already exists", ex.getMessage());
    }

    @Test
    void ProfileExistsReturnsTrueForExistingUsername() throws Exception {
        SaveManager saveManager = new SaveManager(createUser);
        saveManager.createNewAccount("pass123");

        boolean result = saveManager.profileExists(createUser);

        assertTrue(result);
    }

    @Test
    void ProfileExistsReturnsFalseForMissingUsername() throws Exception {
        SaveManager saveManager = new SaveManager("fakeUser");

        boolean result = saveManager.profileExists("fakeUser");

        assertFalse(result);
    }

    @Test
    void GetAssociatedDataReturnsCorrectValueForRequestedField() throws Exception {
        SaveManager saveManager = new SaveManager(statsUser);
        saveManager.createNewAccount("pass123");

        saveManager.updateUserData(
            new SaveManager.DataType[] { SaveManager.DataType.COINS },
            new int[] { 42 }
        );

        int result = saveManager.getAssociatedData(SaveManager.DataType.COINS);

        assertEquals(42, result);
    }

    @Test
    void UpdateUserDataUpdatesTargetedFieldsWithoutCorruptingOtherData() throws Exception {
        SaveManager saveManager = new SaveManager(statsUser);
        saveManager.createNewAccount("pass123");

        saveManager.updateUserData(
            new SaveManager.DataType[] {
                SaveManager.DataType.COINS,
                SaveManager.DataType.ACCURACY
            },
            new int[] { 33, 91 }
        );

        assertEquals(33, saveManager.getAssociatedData(SaveManager.DataType.COINS));
        assertEquals(91, saveManager.getAssociatedData(SaveManager.DataType.ACCURACY));
        assertEquals(0, saveManager.getAssociatedData(SaveManager.DataType.PEAKWPM));
    }

    @Test
    void UpdatePasswordRewritesPasswordInDataCsv() throws Exception {
        SaveManager saveManager = new SaveManager(passUser);
        saveManager.createNewAccount("oldPass");

        saveManager.updatePassword("newPass123");

        assertEquals("newPass123", readPasswordFromCsv(passUser));
    }
}
