package Screens;

/**
 * class to run the game
 * @author Adam, Brayden
 */
public class LaunchGame 
{
    public static void main(String[] args) throws Exception
    {
        ScreenManager sm = new ScreenManager(1000, 640);
        SettingsScreen.AudioController.load("Fishing Game/settingsAssets/gameMusic.wav");
        SettingsScreen.AudioController.setVolume(0.25f);
        SettingsScreen.AudioController.play();
        SettingsScreen.sfxController.load("Fishing Game/settingsAssets/catch.wav");
        /*String us = "Vlad";
        SaveManager sm = new SaveManager(us);
        if(!sm.profileExists(us))
        {
            sm.createNewAccount("braydensrus111");

        }
       //sm.createNewAccount("hunter2");
       SaveManager.DataType[] types = {SaveManager.DataType.AVGWPM};
       int[] data = {100};
        sm.updateUserData(types,data);*/
    }
}
