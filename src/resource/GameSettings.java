package src.resource;

import src.utilz.CustomLogging;

public class GameSettings {

    public static void instantiate() {
        customLogging();
    }

    private static void customLogging() {
        CustomLogging.debug = true;
        CustomLogging.info = true;
        CustomLogging.error = true;
        CustomLogging.warn = true;
        CustomLogging.load = false;
    }
}
